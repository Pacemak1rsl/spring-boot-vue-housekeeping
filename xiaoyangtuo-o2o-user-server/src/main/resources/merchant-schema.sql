SET NAMES utf8mb4;

DROP TABLE IF EXISTS merchant_apply;

ALTER TABLE merchant
    ADD COLUMN last_login_time DATETIME DEFAULT NULL AFTER audit_status;

ALTER TABLE service_item
    ADD COLUMN process_text TEXT DEFAULT NULL AFTER detail,
    ADD COLUMN guarantee_text TEXT DEFAULT NULL AFTER process_text,
    ADD COLUMN precautions_text TEXT DEFAULT NULL AFTER guarantee_text;

ALTER TABLE coupon
    ADD COLUMN instruction TEXT DEFAULT NULL AFTER status;

CREATE TABLE merchant_apply (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    account VARCHAR(50) NOT NULL,
    password VARCHAR(255) NOT NULL,
    shop_name VARCHAR(100) NOT NULL,
    contact_name VARCHAR(50) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    main_services VARCHAR(255) DEFAULT NULL,
    shop_address VARCHAR(255) DEFAULT NULL,
    service_area VARCHAR(255) DEFAULT NULL,
    business_hours VARCHAR(100) DEFAULT NULL,
    description TEXT,
    license_image VARCHAR(255) DEFAULT NULL,
    id_card_image VARCHAR(255) DEFAULT NULL,
    cover_image VARCHAR(255) DEFAULT NULL,
    apply_status VARCHAR(20) NOT NULL DEFAULT 'pending',
    reject_reason VARCHAR(255) DEFAULT NULL,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT NOT NULL DEFAULT 0,
    KEY idx_merchant_apply_account (account),
    KEY idx_merchant_apply_status (apply_status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
