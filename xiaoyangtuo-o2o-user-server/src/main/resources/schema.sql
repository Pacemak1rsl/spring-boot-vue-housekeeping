SET NAMES utf8mb4;

DROP TABLE IF EXISTS chat_message;
DROP TABLE IF EXISTS finance_record;
DROP TABLE IF EXISTS user_coupon;
DROP TABLE IF EXISTS coupon;
DROP TABLE IF EXISTS review;
DROP TABLE IF EXISTS payment_record;
DROP TABLE IF EXISTS order_option;
DROP TABLE IF EXISTS orders;
DROP TABLE IF EXISTS service_option_config;
DROP TABLE IF EXISTS service_item;
DROP TABLE IF EXISTS service_category;
DROP TABLE IF EXISTS shop;
DROP TABLE IF EXISTS merchant;
DROP TABLE IF EXISTS user_address;
DROP TABLE IF EXISTS `user`;

CREATE TABLE `user` (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    password VARCHAR(255) NOT NULL,
    avatar VARCHAR(255) DEFAULT NULL,
    gender VARCHAR(20) DEFAULT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'normal',
    last_login_time DATETIME DEFAULT NULL,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT NOT NULL DEFAULT 0,
    UNIQUE KEY uk_user_phone (phone),
    KEY idx_user_phone (phone)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE user_address (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    contact_name VARCHAR(50) NOT NULL,
    contact_phone VARCHAR(20) NOT NULL,
    area VARCHAR(100) NOT NULL,
    detail VARCHAR(255) NOT NULL,
    door_no VARCHAR(100) DEFAULT NULL,
    longitude DECIMAL(10,6) DEFAULT NULL,
    latitude DECIMAL(10,6) DEFAULT NULL,
    is_default TINYINT NOT NULL DEFAULT 0,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT NOT NULL DEFAULT 0,
    KEY idx_user_address_user_id (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE merchant (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    account VARCHAR(50) NOT NULL,
    password VARCHAR(255) NOT NULL,
    merchant_name VARCHAR(100) NOT NULL,
    contact_name VARCHAR(50) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    avatar VARCHAR(255) DEFAULT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'normal',
    audit_status VARCHAR(20) NOT NULL DEFAULT 'approved',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE shop (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    merchant_id BIGINT NOT NULL,
    shop_name VARCHAR(100) NOT NULL,
    logo VARCHAR(255) DEFAULT NULL,
    cover VARCHAR(255) DEFAULT NULL,
    description TEXT,
    phone VARCHAR(20) DEFAULT NULL,
    address VARCHAR(255) DEFAULT NULL,
    longitude DECIMAL(10,6) DEFAULT NULL,
    latitude DECIMAL(10,6) DEFAULT NULL,
    service_area VARCHAR(255) DEFAULT NULL,
    business_hours VARCHAR(100) DEFAULT NULL,
    main_services VARCHAR(255) DEFAULT NULL,
    score DECIMAL(3,1) NOT NULL DEFAULT 5.0,
    status VARCHAR(20) NOT NULL DEFAULT 'open',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE service_category (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL,
    code VARCHAR(50) NOT NULL,
    icon VARCHAR(255) DEFAULT NULL,
    image VARCHAR(255) DEFAULT NULL,
    description VARCHAR(255) DEFAULT NULL,
    sort INT NOT NULL DEFAULT 0,
    status VARCHAR(20) NOT NULL DEFAULT 'enabled',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE service_item (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    merchant_id BIGINT NOT NULL,
    shop_id BIGINT NOT NULL,
    category_id BIGINT NOT NULL,
    category_name VARCHAR(50) NOT NULL,
    category_type VARCHAR(50) NOT NULL,
    name VARCHAR(100) NOT NULL,
    cover_image VARCHAR(255) DEFAULT NULL,
    price DECIMAL(10,2) NOT NULL,
    original_price DECIMAL(10,2) DEFAULT NULL,
    duration VARCHAR(50) DEFAULT NULL,
    service_area VARCHAR(255) DEFAULT NULL,
    description VARCHAR(500) DEFAULT NULL,
    detail TEXT,
    tags VARCHAR(255) DEFAULT NULL,
    score DECIMAL(3,1) NOT NULL DEFAULT 5.0,
    sales INT NOT NULL DEFAULT 0,
    distance DECIMAL(10,2) DEFAULT 0.00,
    review_status VARCHAR(30) NOT NULL DEFAULT 'approved',
    sale_status VARCHAR(30) NOT NULL DEFAULT 'online',
    reject_reason VARCHAR(255) DEFAULT NULL,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT NOT NULL DEFAULT 0,
    KEY idx_service_item_category_id (category_id),
    KEY idx_service_item_shop_id (shop_id),
    KEY idx_service_item_merchant_id (merchant_id),
    KEY idx_service_item_review_status (review_status),
    KEY idx_service_item_sale_status (sale_status),
    KEY idx_service_item_name (name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE service_option_config (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    service_id BIGINT NOT NULL,
    category_type VARCHAR(50) NOT NULL,
    option_key VARCHAR(50) NOT NULL,
    option_label VARCHAR(100) NOT NULL,
    option_type VARCHAR(30) NOT NULL,
    option_values TEXT,
    required TINYINT NOT NULL DEFAULT 0,
    sort INT NOT NULL DEFAULT 0,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE orders (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    order_no VARCHAR(50) NOT NULL,
    user_id BIGINT NOT NULL,
    merchant_id BIGINT NOT NULL,
    shop_id BIGINT NOT NULL,
    service_id BIGINT NOT NULL,
    service_name VARCHAR(100) NOT NULL,
    service_image VARCHAR(255) DEFAULT NULL,
    service_category VARCHAR(50) NOT NULL,
    user_name VARCHAR(50) NOT NULL,
    user_phone VARCHAR(20) NOT NULL,
    service_address VARCHAR(255) NOT NULL,
    longitude DECIMAL(10,6) DEFAULT NULL,
    latitude DECIMAL(10,6) DEFAULT NULL,
    appointment_time DATETIME NOT NULL,
    remark VARCHAR(500) DEFAULT NULL,
    amount DECIMAL(10,2) NOT NULL,
    coupon_amount DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    platform_discount DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    user_coupon_id BIGINT DEFAULT NULL,
    pay_amount DECIMAL(10,2) NOT NULL,
    pay_type VARCHAR(30) DEFAULT NULL,
    pay_status VARCHAR(30) NOT NULL DEFAULT 'unpaid',
    order_status VARCHAR(30) NOT NULL DEFAULT 'pending_payment',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    pay_time DATETIME DEFAULT NULL,
    accept_time DATETIME DEFAULT NULL,
    finish_time DATETIME DEFAULT NULL,
    cancel_time DATETIME DEFAULT NULL,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT NOT NULL DEFAULT 0,
    UNIQUE KEY uk_orders_order_no (order_no),
    KEY idx_orders_user_id (user_id),
    KEY idx_orders_merchant_id (merchant_id),
    KEY idx_orders_shop_id (shop_id),
    KEY idx_orders_service_id (service_id),
    KEY idx_orders_order_status (order_status),
    KEY idx_orders_pay_status (pay_status),
    KEY idx_orders_create_time (create_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE order_option (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    order_id BIGINT NOT NULL,
    option_key VARCHAR(50) NOT NULL,
    option_label VARCHAR(100) NOT NULL,
    option_value VARCHAR(255) DEFAULT NULL,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE payment_record (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    order_id BIGINT NOT NULL,
    order_no VARCHAR(50) NOT NULL,
    user_id BIGINT NOT NULL,
    merchant_id BIGINT NOT NULL,
    pay_no VARCHAR(50) NOT NULL,
    pay_type VARCHAR(30) NOT NULL,
    pay_amount DECIMAL(10,2) NOT NULL,
    pay_status VARCHAR(30) NOT NULL,
    transaction_id VARCHAR(100) DEFAULT NULL,
    pay_time DATETIME DEFAULT NULL,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE review (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    order_id BIGINT NOT NULL,
    order_no VARCHAR(50) NOT NULL,
    user_id BIGINT NOT NULL,
    merchant_id BIGINT NOT NULL,
    shop_id BIGINT NOT NULL,
    service_id BIGINT NOT NULL,
    service_name VARCHAR(100) NOT NULL,
    user_name VARCHAR(50) NOT NULL,
    score INT NOT NULL,
    attitude_score INT NOT NULL,
    quality_score INT NOT NULL,
    punctual_score INT NOT NULL,
    content TEXT,
    anonymous TINYINT NOT NULL DEFAULT 0,
    reply TEXT,
    reply_time DATETIME DEFAULT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'normal',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT NOT NULL DEFAULT 0,
    KEY idx_review_user_id (user_id),
    KEY idx_review_service_id (service_id),
    KEY idx_review_shop_id (shop_id),
    KEY idx_review_merchant_id (merchant_id),
    KEY idx_review_order_id (order_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE coupon (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    creator_type VARCHAR(30) NOT NULL,
    creator_id BIGINT DEFAULT NULL,
    name VARCHAR(100) NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    condition_amount DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    apply_category VARCHAR(50) DEFAULT 'all',
    apply_service_ids VARCHAR(255) DEFAULT NULL,
    start_time DATETIME NOT NULL,
    end_time DATETIME NOT NULL,
    total_count INT NOT NULL DEFAULT 0,
    received_count INT NOT NULL DEFAULT 0,
    used_count INT NOT NULL DEFAULT 0,
    status VARCHAR(20) NOT NULL DEFAULT 'enabled',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT NOT NULL DEFAULT 0,
    KEY idx_coupon_status (status),
    KEY idx_coupon_start_time (start_time),
    KEY idx_coupon_end_time (end_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE user_coupon (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    coupon_id BIGINT NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'unused',
    receive_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    use_time DATETIME DEFAULT NULL,
    order_id BIGINT DEFAULT NULL,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT NOT NULL DEFAULT 0,
    KEY idx_user_coupon_user_id (user_id),
    KEY idx_user_coupon_coupon_id (coupon_id),
    KEY idx_user_coupon_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE finance_record (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    order_id BIGINT NOT NULL,
    order_no VARCHAR(50) NOT NULL,
    user_id BIGINT NOT NULL,
    merchant_id BIGINT NOT NULL,
    shop_id BIGINT NOT NULL,
    service_name VARCHAR(100) NOT NULL,
    pay_amount DECIMAL(10,2) NOT NULL,
    coupon_amount DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    platform_discount DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    actual_amount DECIMAL(10,2) NOT NULL,
    platform_fee DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    merchant_amount DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    pay_type VARCHAR(30) NOT NULL,
    finance_type VARCHAR(30) NOT NULL,
    status VARCHAR(20) NOT NULL,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE chat_message (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    merchant_id BIGINT NOT NULL,
    shop_id BIGINT NOT NULL,
    from_role VARCHAR(20) NOT NULL,
    content VARCHAR(1000) NOT NULL,
    read_status TINYINT NOT NULL DEFAULT 0,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT NOT NULL DEFAULT 0,
    KEY idx_chat_message_user_id (user_id),
    KEY idx_chat_message_merchant_id (merchant_id),
    KEY idx_chat_message_shop_id (shop_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
