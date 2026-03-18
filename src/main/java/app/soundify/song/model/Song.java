package app.courseproject.song.model;

import app.courseproject.playlist.model.Playlist;
import app.courseproject.playlist_song.model.PlaylistSong;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Song {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String artist;

    private String album;

    private String genre;

    @Column(nullable = false)
    private LocalDateTime addedAt;

    private String addedBy;

    @OneToMany(mappedBy = "song")
    private Set<PlaylistSong> playlistSongs;
}
