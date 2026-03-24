ALTER TABLE `department`
    ADD COLUMN `team_lead` BIGINT,
    ADD CONSTRAINT `department_employee_lead_uuihafehgeg`
    FOREIGN KEY  (`team_lead`) REFERENCES `employee`(`id`) ;