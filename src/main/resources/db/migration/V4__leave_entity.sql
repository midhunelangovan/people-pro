CREATE TABLE `leave_management`(
     `id`    BIGINT AUTO_INCREMENT,
     `employee_id` BIGINT NOT NULL,
     `leave_type`   VARCHAR(200) NOT NULL,
     `reason`   TEXT,
     `status` VARCHAR(200) NOT NULL,
     `from_date`    TIMESTAMP NOT NULL,
     `to_date`  TIMESTAMP NOT NULL,
     `no_of_days`   BIGINT NOT NULL DEFAULT 1,
     `modified_by` VARCHAR(100),
     `modified_on` TIMESTAMP,
     `comments` TEXT,
      PRIMARY KEY (`id`),
      CONSTRAINT `fk_employee_mapped_with_leave` FOREIGN KEY (`employee_id`) REFERENCES `employee`(`id`)
)
