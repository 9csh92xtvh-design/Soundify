package app.courseproject.user.server;

import app.courseproject.playlist.model.Playlist;
import app.courseproject.playlist.server.PlaylistService;
import app.courseproject.security.UserData;
import app.courseproject.subscription.model.Subscription;
import app.courseproject.subscription.server.SubscriptionService;
import app.courseproject.user.model.User;
import app.courseproject.user.model.UserRole;
import app.courseproject.user.repository.UserRepository;
import app.courseproject.web.dto.EditProfileDto;
import app.courseproject.web.dto.RegisterRequestDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Set;

@Slf4j
@Service
public class UserService implements UserDetailsService {
    private final UserRepository userRepository;

    private final SubscriptionService subscriptionService;
    private final PlaylistService playlistService;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, SubscriptionService subscriptionService, PlaylistService playlistService, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.subscriptionService = subscriptionService;
        this.playlistService = playlistService;
        this.passwordEncoder = passwordEncoder;
    }

    public User edit(String username, EditProfileDto editProfileDto) {

        User user = userRepository.findByUsername(username).orElseThrow();

        user.setFirstName(editProfileDto.getFirstName());
        user.setLastName(editProfileDto.getLastName());
        user.setEmail(editProfileDto.getEmail());
        user.setProfilePictureUrl(editProfileDto.getProfilePictureUrl());

        return userRepository.save(user);
    }

    public User register(RegisterRequestDto userRegister) {

        if (!userRegister.getPassword().equals(userRegister.getConfirmPassword())) {
            throw new PasswordDoesNotMatch("Passwords do not match.");
        }

        Optional<User> userFindByUsername = userRepository.findByUsername(userRegister.getUsername());
        if (userFindByUsername.isPresent()) {
            throw new UserAlreadyExistException("User with this username already exists.");
        }

        User user = User.builder()
                .username(userRegister.getUsername())
                .password(passwordEncoder.encode(userRegister.getPassword()))
                .email(userRegister.getEmail())
                .role(UserRole.USER)
                .active(true)
                .build();

        user = userRepository.save(user);

        Set<Playlist> defaultPlaylist = playlistService.createDefaultPlaylist(user);
        Subscription defaultSubscription = subscriptionService.createDefaultSubscription(user);

        user.setPlaylists(defaultPlaylist);
        user.setSubscription(defaultSubscription);

        log.info("New user profile was registered in the system for user [%s]".formatted(userRegister.getUsername()));
        return user;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User with username " + username + " not found."));

        return new UserData(user.getId(), username, user.getPassword(), user.getRole(), user.isActive());
    }
}
