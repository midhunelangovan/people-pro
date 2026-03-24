CREATE TABLE `holiday`(
    `id`    BIGINT AUTO_INCREMENT  NOT NULL,
    `title` VARCHAR(200),
    `holiday_date`  TIMESTAMP NOT NULL,
    `holiday_type`  BIGINT,
    `description`   TEXT,
    PRIMARY KEY (`id`)
);