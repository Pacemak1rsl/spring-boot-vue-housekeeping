SET NAMES utf8mb4;

INSERT INTO admin_user
    (id, username, password, nickname, avatar, phone, status, last_login_time, create_time, update_time, deleted)
VALUES
    (1, 'admin', '123456', '系统管理员', 'https://images.unsplash.com/photo-1560250097-0b93528c311a?auto=format&fit=crop&w=240&q=80', '13800000000', 'normal', '2026-04-29 09:00:00', '2026-04-01 08:00:00', '2026-04-29 09:00:00', 0),
    (2, 'ops01', '123456', '运营管理员', 'https://images.unsplash.com/photo-1557862921-37829c790f19?auto=format&fit=crop&w=240&q=80', '13800000009', 'normal', '2026-04-28 10:00:00', '2026-04-10 08:00:00', '2026-04-28 10:00:00', 0);

INSERT INTO system_config
    (id, config_key, config_value, config_group, description, create_time, update_time, deleted)
VALUES
    (1, 'platform_name', '小羊驼本地生活服务平台', 'basic', '平台名称', '2026-04-01 08:00:00', '2026-04-01 08:00:00', 0),
    (2, 'platform_logo', 'https://dummyimage.com/320x120/eaf1ff/2f6bff&text=%E5%B0%8F%E7%BE%8A%E9%A9%BC', 'basic', '平台 Logo', '2026-04-01 08:00:00', '2026-04-01 08:00:00', 0),
    (3, 'customer_service_phone', '400-808-2026', 'basic', '客服电话', '2026-04-01 08:00:00', '2026-04-01 08:00:00', 0),
    (4, 'default_city', '广州', 'basic', '默认城市', '2026-04-01 08:00:00', '2026-04-01 08:00:00', 0),
    (5, 'order_auto_cancel_minutes', '30', 'switch', '订单自动取消时间', '2026-04-01 08:00:00', '2026-04-01 08:00:00', 0),
    (6, 'merchant_audit_enabled', 'true', 'switch', '商家审核开关', '2026-04-01 08:00:00', '2026-04-01 08:00:00', 0),
    (7, 'service_audit_enabled', 'true', 'switch', '服务审核开关', '2026-04-01 08:00:00', '2026-04-01 08:00:00', 0),
    (8, 'wechat_pay_enabled', 'true', 'third_party', '微信支付开关', '2026-04-01 08:00:00', '2026-04-01 08:00:00', 0),
    (9, 'map_api_key', 'mock-map-key', 'third_party', '地图 API Key', '2026-04-01 08:00:00', '2026-04-01 08:00:00', 0),
    (10, 'sms_enabled', 'true', 'third_party', '短信开关', '2026-04-01 08:00:00', '2026-04-01 08:00:00', 0),
    (11, 'service_agreement', '用户使用平台服务前，请认真阅读服务协议。', 'policy', '服务协议', '2026-04-01 08:00:00', '2026-04-01 08:00:00', 0),
    (12, 'privacy_policy', '平台将按照隐私政策收集和保护用户信息。', 'policy', '隐私政策', '2026-04-01 08:00:00', '2026-04-01 08:00:00', 0),
    (13, 'payment_config_placeholder', '预留微信支付和支付宝配置', 'third_party', '支付配置占位', '2026-04-01 08:00:00', '2026-04-01 08:00:00', 0),
    (14, 'map_config_placeholder', '预留高德地图和腾讯地图配置', 'third_party', '地图配置占位', '2026-04-01 08:00:00', '2026-04-01 08:00:00', 0),
    (15, 'sms_config_placeholder', '预留短信供应商配置', 'third_party', '短信配置占位', '2026-04-01 08:00:00', '2026-04-01 08:00:00', 0);

INSERT INTO notice
    (id, title, content, position, status, publish_time, create_time, update_time, deleted)
VALUES
    (1, '五一服务高峰提醒', '请商家提前安排节假日排班，确保订单及时处理。', 'merchant', 'enabled', '2026-04-26 10:00:00', '2026-04-26 10:00:00', '2026-04-26 10:00:00', 0),
    (2, '平台保洁焕新活动上线', '平台满减活动已开启，用户端首页同步展示。', 'all', 'enabled', '2026-04-25 12:30:00', '2026-04-25 12:30:00', '2026-04-25 12:30:00', 0),
    (3, '用户端隐私政策更新通知', '隐私政策已更新，请相关用户和商家注意查看。', 'user', 'disabled', '2026-04-18 09:00:00', '2026-04-18 09:00:00', '2026-04-18 09:00:00', 0);

INSERT INTO banner
    (id, title, image, link_url, sort, status, create_time, update_time, deleted)
VALUES
    (1, '一站式到家服务', 'https://images.unsplash.com/photo-1520607162513-77705c0f0d4a?auto=format&fit=crop&w=1400&q=80', '/services', 1, 'enabled', '2026-04-01 08:00:00', '2026-04-01 08:00:00', 0),
    (2, '认证商家安心下单', 'https://images.unsplash.com/photo-1600880292203-757bb62b4baf?auto=format&fit=crop&w=1400&q=80', '/shops', 2, 'enabled', '2026-04-01 08:00:00', '2026-04-01 08:00:00', 0),
    (3, '母婴陪护专场', 'https://images.unsplash.com/photo-1516574187841-cb9cc2ca948b?auto=format&fit=crop&w=1400&q=80', '/category/maternity', 3, 'disabled', '2026-04-01 08:00:00', '2026-04-01 08:00:00', 0);

INSERT INTO operation_log
    (id, operator_id, operator_role, operator_name, module, operation, content, ip, result, create_time)
VALUES
    (1, 1, 'ADMIN', 'admin', '登录', '管理员登录', '管理员登录后台', '127.0.0.1', 'success', '2026-04-26 09:00:00'),
    (2, 1, 'ADMIN', 'admin', '商家审核', '审核通过', '审核通过 蓝鲸家电清洗', '127.0.0.1', 'success', '2026-04-25 16:10:00'),
    (3, 1, 'ADMIN', 'admin', '服务审核', '审核驳回', '驳回 管道快速疏通', '127.0.0.1', 'success', '2026-04-24 18:20:00'),
    (4, 1, 'ADMIN', 'admin', '用户管理', '禁用用户', '禁用用户 体验用户', '127.0.0.1', 'success', '2026-04-23 14:00:00'),
    (5, 1, 'ADMIN', 'admin', '系统配置', '更新配置', '更新订单自动取消时间', '127.0.0.1', 'success', '2026-04-22 09:40:00');

INSERT INTO refund_record
    (id, order_id, order_no, user_id, merchant_id, refund_amount, refund_reason, refund_status, handle_remark, create_time, update_time, deleted)
VALUES
    (1, 106, 'MO202604220006', 2, 101, 12500.00, '用户申请退款', 'pending', '等待管理员处理', '2026-04-25 09:00:00', '2026-04-25 09:00:00', 0),
    (2, 107, 'MO202604210007', 1, 101, 158.00, '服务异常退款', 'refunded', '管理员已退款', '2026-04-22 09:30:00', '2026-04-22 10:18:00', 0);
