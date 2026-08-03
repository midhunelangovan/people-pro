CREATE TABLE `employee`(
    `id`  BIGINT NOT NULL AUTO_INCREMENT,
    `first_name` VARCHAR(50) NOT NULL,
    `department_id` BIGINT,
    `last_name` VARCHAR(50),
    `email` VARCHAR(50),
    `is_team_lead` BIT NOT NULL DEFAULT FALSE,
    `mobile_number`  VARCHAR(20),
    `designation`    VARCHAR(30),
    `status` VARCHAR(50),
    `join_date` TIMESTAMP,
    `reporting_to_id`  BIGINT,
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    `modified_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    `created_by` VARCHAR(100) NOT NULL,
    `modified_by` VARCHAR(100) NOT NULL,
    PRIMARY KEY (`id`),
    CONSTRAINT `unique_email_employee` UNIQUE KEY (`email`),
    CONSTRAINT `fk_ukieusyhdbjebfwubiwbfi`  FOREIGN KEY (`department_id`)
        REFERENCES `department` (`id`),
    CONSTRAINT `fk_ukieusyhdbjebfw_employee_reporting_to` FOREIGN KEY (`reporting_to_id`)
        REFERENCES `employee` (`id`)
);