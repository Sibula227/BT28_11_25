package com.yourorg.videosite.repository;
import com.yourorg.videosite.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, String> {
}
