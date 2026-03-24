CREATE TABLE `audit`(
    `id` BIGINT AUTO_INCREMENT,
     `entity_id`        BIGINT,
     `entity_name`      VARCHAR(200),
     `entity_action`    VARCHAR(200),
     `old_value`          TEXT,
     `new_value`          TEXT,
     `user_id`          BIGINT,
     `created_date`     TIMESTAMP,
     `modified_date`     TIMESTAMP,
      PRIMARY KEY (`id`)
)
