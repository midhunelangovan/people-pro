CREATE TABLE  `users`(
    `id`   BIGINT AUTO_INCREMENT,
    `email` VARCHAR(100) NOT NULL,
    `password` TEXT NOT NULL,
    `role`  VARCHAR(100) NOT NULL,
    `employee_id` BIGINT,
    `is_active` BIT DEFAULT FALSE,
    `last_login_at` TIMESTAMP,
    `created_at`   TIMESTAMP NOT NULL,
    `modified_at` TIMESTAMP,
    PRIMARY KEY (`id`),
    CONSTRAINT `users_email_unique_key_vqibiqbiq` UNIQUE KEY (`email`),
    CONSTRAINT `fk_employee_auqnvoqndnvabiqb` FOREIGN KEY (`employee_id`) REFERENCES `employee`(`id`)
)
