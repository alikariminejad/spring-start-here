package org.example.main.proxies;

import org.example.main.model.Comment;

public interface CommentNotificationProxy {
    void sendComment(Comment comment);
}
