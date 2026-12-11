package kh.edu.restfulapi.repository;

import kh.edu.restfulapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    boolean existsByUsername (String username);

    Optional<User> findByUsername (String username);

    List<User> findByFullnameStartsWithIgnoreCase (String fullname);

    List<User> findByFullnameContainsIgnoreCase (String fullname);
}
