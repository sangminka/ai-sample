package com.example.demo.reply;

import lombok.Data;

public class ReplyResponse {
    @Data
    public static class Detail {
        private Integer id;
        private String comment;
        private String username;
        private Integer boardId;

        public Detail(Reply reply) {
            this.id = reply.getId();
            this.comment = reply.getComment();
            this.username = reply.getUser().getUsername();
            this.boardId = reply.getBoard().getId();
        }
    }
}
