package com.leonardo.socialmedia.adapters.persistence;

import com.leonardo.socialmedia.domain.models.User;
import org.springframework.data.repository.CrudRepository;

public interface IUserRepoJpa extends CrudRepository<User, Long> {
}
