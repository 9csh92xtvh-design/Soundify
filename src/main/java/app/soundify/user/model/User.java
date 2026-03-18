package app.courseproject.user.model;

import app.courseproject.playlist.model.Playlist;
import app.courseproject.subscription.model.Subscription;
import app.courseproject.user_song.model.UserSong;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(unique = true, nullable = false)
    private String username;

    private String firstName;

    private String lastName;

    private String profilePictureUrl;

    @Column(unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private UserRole role;

    private boolean active;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @OneToMany(fetch = FetchType.EAGER, mappedBy = "user")
    private Set<UserSong> userSongs;

    @OneToMany(fetch = FetchType.EAGER, mappedBy = "user")
    private Set<Playlist> playlists;

    @ManyToOne
    @JoinColumn(name = "subscription_id")
    private Subscription subscription;
}
