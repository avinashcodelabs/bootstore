create table tags
(
    id   INT auto_increment primary key,
    name varchar(255) not null
);

CREATE TABLE user_tags
(
    user_id BIGINT NOT NULL,
    tag_id INT NOT NULL,
    PRIMARY KEY (user_id,tag_id),
    FOREIGN KEY (user_id) references users(id) ON DELETE cascade,
    FOREIGN KEY (tag_id) references tags(id) ON DELETE cascade
)