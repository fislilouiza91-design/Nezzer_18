package com.aliexpress.module.update.service.constants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface UpdateConstants {
    public static final String APP_STORE_PREFIX = "market://details?id=";
    public static final int BUSINESS_ID = 2002;
    public static final String KEY_SOURCE_APP = "traffic_src_app";
    public static final String PPC_DYNAMIC_ROUTE_SOURCE_TYPE_DEEPLINK = "deeplink";
    public static final String PPC_DYNAMIC_ROUTE_SOURCE_TYPE_FACEBOOK_DDL = "facebook_ddl";
    public static final String PREFERENCE_KEY_AE_DEEP_LINK_AFFILIATE = "affiliateParameter";
    public static final String PRODUCT = "buyerAndroidClient";
    public static final String SP_NAME = "update_info";
    public static final String TRAFFIC_AIDL_INSTALL_REFERRER = "traffic_aidl_install_referrer";
    public static final String TRAFFIC_AIDL_INSTALL_REFERRER_RECEIVED = "traffic_aidl_install_referrer_received";
    public static final String TRAFFIC_BROADCAST_INSTALL_REFERRER = "traffic_broadcast_install_referrer";
    public static final String TRAFFIC_BROADCAST_INSTALL_REFERRER_RECEIVED = "traffic_broadcast_install_referrer_received";

    public interface SP_KEY {
        public static final String UPDATE_METHOD = "update_method";
        public static final String UPDATE_REMIND_TIME = "last_update_remind_time";
        public static final String VERSION_CODE = "v_c";
    }

    public interface TRACK {
        public static final String ID_APP_UPDATE_CONFIG = "AppUpdateConfig";
        public static final String ID_DIALOG_ACTION = "UpdateDialogAction";
        public static final String PARAM_DO_UPDATE = "doUpdate";
        public static final String PARAM_UPDATE_METHOD = "updateMethod";
        public static final String PARAM_UPDATE_MODE = "updateMode";
        public static final String PARAM_UPDATE_TYPE = "updateType";
    }
}
