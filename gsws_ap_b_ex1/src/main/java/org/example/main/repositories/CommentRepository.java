package org.example.main.repositories;

import org.example.main.model.Comment;

public interface CommentRepository {
    void storeComment(Comment comment);
}
