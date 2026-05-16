CREATE TABLE likes
(
    date    datetime NULL,
    post_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    CONSTRAINT pk_likes PRIMARY KEY (post_id, user_id)
);

CREATE TABLE post
(
    id         BIGINT AUTO_INCREMENT NOT NULL,
    user_id    BIGINT NULL,
    title      VARCHAR(255) NULL,
    content    VARCHAR(255) NULL,
    created_at datetime NULL,
    CONSTRAINT pk_post PRIMARY KEY (id)
);

CREATE TABLE reply
(
    id      BIGINT AUTO_INCREMENT NOT NULL,
    post_id BIGINT NULL,
    user_id BIGINT NULL,
    title   VARCHAR(255) NULL,
    content VARCHAR(255) NULL,
    CONSTRAINT pk_reply PRIMARY KEY (id)
);

CREATE TABLE t_post_tag
(
    post BIGINT NOT NULL,
    tag  BIGINT NOT NULL,
    CONSTRAINT pk_t_post_tag PRIMARY KEY (post, tag)
);

CREATE TABLE tag
(
    id  BIGINT AUTO_INCREMENT NOT NULL,
    tag VARCHAR(255) NULL,
    CONSTRAINT pk_tag PRIMARY KEY (id)
);

CREATE TABLE user
(
    id        BIGINT AUTO_INCREMENT NOT NULL,
    user_name VARCHAR(255) NULL,
    email     VARCHAR(255) NULL,
    password  VARCHAR(255) NULL,
    CONSTRAINT pk_user PRIMARY KEY (id)
);

CREATE TABLE user_role
(
    id        BIGINT AUTO_INCREMENT NOT NULL,
    role_name VARCHAR(255) NOT NULL,
    user_id   BIGINT NULL,
    CONSTRAINT pk_user_role PRIMARY KEY (id)
);

ALTER TABLE likes
    ADD CONSTRAINT FK_LIKES_ON_POST FOREIGN KEY (post_id) REFERENCES post (id);

ALTER TABLE likes
    ADD CONSTRAINT FK_LIKES_ON_USER FOREIGN KEY (user_id) REFERENCES user (id);

ALTER TABLE post
    ADD CONSTRAINT FK_POST_ON_USER FOREIGN KEY (user_id) REFERENCES user (id);

ALTER TABLE reply
    ADD CONSTRAINT FK_REPLY_ON_POST FOREIGN KEY (post_id) REFERENCES post (id);

ALTER TABLE reply
    ADD CONSTRAINT FK_REPLY_ON_USER FOREIGN KEY (user_id) REFERENCES user (id);

ALTER TABLE user_role
    ADD CONSTRAINT FK_USER_ROLE_ON_USER FOREIGN KEY (user_id) REFERENCES user (id);

ALTER TABLE t_post_tag
    ADD CONSTRAINT fk_tpostag_on_post_entity FOREIGN KEY (post) REFERENCES post (id);

ALTER TABLE t_post_tag
    ADD CONSTRAINT fk_tpostag_on_tag_entity FOREIGN KEY (tag) REFERENCES tag (id);