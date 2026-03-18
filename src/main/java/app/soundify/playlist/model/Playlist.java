package app.courseproject.playlist.model;

import app.courseproject.playlist_song.model.PlaylistSong;
import app.courseproject.user.model.User;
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
public class Playlist {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    @Column(unique = true, nullable = false)
    private String name;

    @Column(nullable = false)
    private boolean status;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    //TODO: Sorting system
    @OneToMany(mappedBy = "playlist")
    private Set<PlaylistSong> playlistSongs;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
