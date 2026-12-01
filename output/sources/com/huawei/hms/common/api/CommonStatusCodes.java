package com.huawei.hms.common.api;

import androidx.appcompat.view.menu.c;
import com.aliexpress.framework.pojo.MailingAddress;
import com.aliexpress.module.push.service.subscribe.SubscribeErrorCode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class CommonStatusCodes {
    public static final int API_NOT_CONNECTED = 17;
    public static final int CANCELED = 16;
    public static final int DEVELOPER_ERROR = 10;
    public static final int ERROR = 13;
    public static final int INTERNAL_ERROR = 8;
    public static final int INTERRUPTED = 14;
    public static final int INVALID_ACCOUNT = 5;
    public static final int NETWORK_ERROR = 7;
    public static final int RESOLUTION_REQUIRED = 6;

    @Deprecated
    public static final int SERVICE_DISABLED = 3;

    @Deprecated
    public static final int SERVICE_VERSION_UPDATE_REQUIRED = 2;
    public static final int SIGN_IN_REQUIRED = 4;
    public static final int SUCCESS = 0;
    public static final int SUCCESS_CACHE = -1;
    public static final int TIMEOUT = 15;

    public static String getStatusCodeString(int i12) {
        if (i12 == -1) {
            return "SUCCESS_CACHE";
        }
        if (i12 == 0) {
            return "SUCCESS";
        }
        if (i12 == 10) {
            return "DEVELOPER_ERROR";
        }
        if (i12 == 9004) {
            return "DEAD_CLIENT";
        }
        switch (i12) {
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return SubscribeErrorCode.NETWORK_ERROR;
            case 8:
                return "INTERNAL_ERROR";
            default:
                switch (i12) {
                    case 13:
                        return MailingAddress.ADDRESS_STATUS_ERROR;
                    case 14:
                        return "INTERRUPTED";
                    case 15:
                        return "TIMEOUT";
                    case 16:
                        return "CANCELED";
                    case 17:
                        return "API_NOT_CONNECTED";
                    default:
                        return c.a(i12, "unknown status code: ");
                }
        }
    }
}
