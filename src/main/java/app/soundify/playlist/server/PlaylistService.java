package app.courseproject.playlist.server;

import app.courseproject.playlist.model.Playlist;
import app.courseproject.playlist.repository.PlaylistRepository;
import app.courseproject.user.model.User;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class PlaylistService {

    private final PlaylistRepository playlistRepository;

    public PlaylistService(PlaylistRepository playlistRepository) {
        this.playlistRepository = playlistRepository;
    }

    public Set<Playlist> createDefaultPlaylist(User user) {
        Playlist playlist = Playlist.builder()
                .name("Liked songs")
                .status(true)
                .user(user)
                .build();

        playlist = playlistRepository.save(playlist);
        Set<Playlist> playlists = new HashSet<>();
        playlists.add(playlist);
        return playlists;
    }
}
