package org.unknown.split.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.unknown.split.user.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}