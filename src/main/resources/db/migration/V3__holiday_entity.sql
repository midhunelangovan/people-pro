CREATE TABLE `holiday`(
    `id`    BIGINT AUTO_INCREMENT  NOT NULL,
    `title` VARCHAR(200),
    `holiday_date`  TIMESTAMP NOT NULL,
    `holiday_type`  BIGINT,
    `description`   TEXT,
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    `modified_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    `created_by` VARCHAR(100) NOT NULL,
    `modified_by` VARCHAR(100) NOT NULL,
    PRIMARY KEY (`id`)
);