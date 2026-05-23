package com.xiaoyangtuo.o2o.common;

import java.math.BigDecimal;
import java.util.List;

public final class Constants {

    private Constants() {
    }

    public static final String ROLE_USER = "USER";
    public static final String ROLE_MERCHANT = "MERCHANT";
    public static final String ROLE_ADMIN = "ADMIN";

    public static final String ADMIN_STATUS_NORMAL = "normal";
    public static final String ADMIN_STATUS_DISABLED = "disabled";

    public static final String USER_STATUS_NORMAL = "normal";
    public static final String USER_STATUS_DISABLED = "disabled";

    public static final String MERCHANT_STATUS_NORMAL = "normal";
    public static final String MERCHANT_STATUS_DISABLED = "disabled";
    public static final String MERCHANT_AUDIT_PENDING = "pending";
    public static final String MERCHANT_AUDIT_APPROVED = "approved";
    public static final String MERCHANT_AUDIT_REJECTED = "rejected";
    public static final String AUDIT_PENDING = "pending";
    public static final String AUDIT_APPROVED = "approved";
    public static final String AUDIT_REJECTED = "rejected";

    public static final String CATEGORY_ENABLED = "enabled";
    public static final String CATEGORY_DISABLED = "disabled";
    public static final String MERCHANT_APPLY_PENDING = "pending";
    public static final String MERCHANT_APPLY_APPROVED = "approved";
    public static final String MERCHANT_APPLY_REJECTED = "rejected";

    public static final String SHOP_STATUS_OPEN = "open";
    public static final String SHOP_STATUS_CLOSED = "closed";
    public static final String SHOP_STATUS_DISABLED = "disabled";

    public static final String SERVICE_REVIEW_DRAFT = "draft";
    public static final String SERVICE_REVIEW_PENDING = "pending_review";
    public static final String SERVICE_REVIEW_APPROVED = "approved";
    public static final String SERVICE_REVIEW_REJECTED = "rejected";
    public static final String SERVICE_SALE_ONLINE = "online";
    public static final String SERVICE_SALE_OFFLINE = "offline";

    public static final String ORDER_PENDING_PAYMENT = "pending_payment";
    public static final String ORDER_PENDING_ACCEPT = "pending_accept";
    public static final String ORDER_IN_SERVICE = "in_service";
    public static final String ORDER_PENDING_REVIEW = "pending_review";
    public static final String ORDER_REVIEWED = "reviewed";
    public static final String ORDER_CANCELED = "canceled";
    public static final String ORDER_REFUNDING = "refunding";
    public static final String ORDER_REFUNDED = "refunded";

    public static final String PAY_UNPAID = "unpaid";
    public static final String PAY_PAID = "paid";
    public static final String PAY_REFUNDING = "refunding";
    public static final String PAY_REFUNDED = "refunded";
    public static final String PAY_FAILED = "failed";

    public static final String REVIEW_STATUS_NORMAL = "normal";
    public static final String REVIEW_STATUS_HIDDEN = "hidden";

    public static final String COUPON_ENABLED = "enabled";
    public static final String COUPON_DISABLED = "disabled";

    public static final String COUPON_UNUSED = "unused";
    public static final String COUPON_USED = "used";
    public static final String COUPON_EXPIRED = "expired";
    public static final String COUPON_STATUS_ENABLED = "enabled";
    public static final String COUPON_STATUS_DISABLED = "disabled";
    public static final String COUPON_STATUS_EXPIRED = "expired";
    public static final String COUPON_CREATOR_PLATFORM = "platform";
    public static final String COUPON_CREATOR_MERCHANT = "merchant";

    public static final String CHAT_ROLE_USER = "user";
    public static final String CHAT_ROLE_MERCHANT = "merchant";

    public static final String NOTICE_POSITION_USER = "user";
    public static final String NOTICE_POSITION_MERCHANT = "merchant";
    public static final String NOTICE_POSITION_ALL = "all";
    public static final String NOTICE_STATUS_ENABLED = "enabled";
    public static final String NOTICE_STATUS_DISABLED = "disabled";

    public static final String BANNER_STATUS_ENABLED = "enabled";
    public static final String BANNER_STATUS_DISABLED = "disabled";

    public static final String CONFIG_GROUP_BASIC = "basic";
    public static final String CONFIG_GROUP_POLICY = "policy";
    public static final String CONFIG_GROUP_THIRD_PARTY = "third_party";
    public static final String CONFIG_GROUP_SWITCH = "switch";

    public static final String LOG_RESULT_SUCCESS = "success";
    public static final String LOG_RESULT_FAILED = "failed";

    public static final String REFUND_STATUS_PENDING = "pending";
    public static final String REFUND_STATUS_APPROVED = "approved";
    public static final String REFUND_STATUS_REJECTED = "rejected";
    public static final String REFUND_STATUS_REFUNDED = "refunded";

    public static final String FINANCE_TYPE_PAYMENT = "payment";
    public static final String FINANCE_TYPE_REFUND = "refund";
    public static final String FINANCE_TYPE_SETTLEMENT = "settlement";
    public static final String FINANCE_STATUS_NORMAL = "normal";
    public static final String FINANCE_STATUS_CANCELED = "canceled";

    public static final String SMS_SCENE_LOGIN = "login";
    public static final String SMS_SCENE_REGISTER = "register";
    public static final String SMS_FIXED_CODE = "123456";

    public static final BigDecimal DEFAULT_PLATFORM_FEE_RATE = new BigDecimal("0.10");

    public static final List<String> PUBLIC_GET_PATTERNS = List.of(
            "/api/user/categories",
            "/api/user/services",
            "/api/user/shops",
            "/api/user/recommend/services",
            "/api/user/home",
            "/api/common/map"
    );
}
