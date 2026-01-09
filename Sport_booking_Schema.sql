CREATE TABLE `Venue`(
    `venue_id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
    `venue_name` VARCHAR(255) NOT NULL,
    `location` VARCHAR(255) NOT NULL,
    `sport_id` BIGINT NOT NULL,
    `isActive` BOOLEAN NOT NULL,
    `capacity` INT NOT NULL
);
ALTER TABLE
    `Venue` ADD INDEX `venue_location_index`(`location`);
ALTER TABLE
    `Venue` ADD INDEX `venue_sport_id_index`(`sport_id`);
CREATE TABLE `Slot`(
    `slot_id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
    `venue_id` BIGINT NOT NULL,
    `start_time` TIMESTAMP NOT NULL,
    `end_time` TIMESTAMP NOT NULL,
    `isBooked` BOOLEAN NOT NULL
);
ALTER TABLE
    `Slot` ADD INDEX `slot_venue_id_index`(`venue_id`);
ALTER TABLE
    `Slot` ADD INDEX `slot_start_time_index`(`start_time`);
ALTER TABLE
    `Slot` ADD INDEX `slot_end_time_index`(`end_time`);
CREATE TABLE `Booking`(
    `booking_id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
    `slot_id` BIGINT NOT NULL,
    `user_id` BIGINT NOT NULL,
    `booking_status` ENUM('') NOT NULL
);
ALTER TABLE
    `Slot` ADD CONSTRAINT `slot_venue_id_foreign` FOREIGN KEY(`venue_id`) REFERENCES `Venue`(`venue_id`);
ALTER TABLE
    `Booking` ADD CONSTRAINT `booking_slot_id_foreign` FOREIGN KEY(`slot_id`) REFERENCES `Slot`(`slot_id`);