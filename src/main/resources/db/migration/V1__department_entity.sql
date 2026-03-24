CREATE TABLE `department`(
    `id` BIGINT NOT NULL AUTO_INCREMENT,
    `name`  VARCHAR(100)    NOT NULL,
    `description`   TEXT,
    `no_of_team_members` BIGINT DEFAULT 0,
     PRIMARY KEY (`id`),
     UNIQUE KEY `unique_key_department_entity` (`name`)
)