package app.courseproject.user_song.repository;

import app.courseproject.user_song.model.UserSong;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface UserSongsRepository extends JpaRepository<UserSong, UUID> {
}