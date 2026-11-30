package com.leonardo.socialmedia.adapters.persistence;

import com.leonardo.socialmedia.domain.models.Post;
import org.springframework.data.repository.CrudRepository;

public interface IPostRepoJpa extends CrudRepository<Post, Long> {
}
