package com.aliexpress.aepageflash.utils;

import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/aliexpress/aepageflash/utils/CallbackErrorCode;", InitSecurityBridge.BLANK_STRING, "errorMsg", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;ILjava/lang/String;)V", "getErrorMsg", "()Ljava/lang/String;", "PAGE_FLASH_DISABLE", "EXACTLY_HOUR", "NOT_WIFI_DISABLE", "BIZ_NOT_READY", "REQUEST_INFO_IS_NULL", "REQUEST_NEED_LOGIN", "REQUEST_IS_RUNNING", "ae_page_flash_release"}, k = 1, mv = {1, 4, 1})
public enum CallbackErrorCode {
    PAGE_FLASH_DISABLE("page flash disable now"),
    EXACTLY_HOUR("it is exactly hour"),
    NOT_WIFI_DISABLE("page flash disable because not wifi"),
    BIZ_NOT_READY("biz not register page flash or biz close the page flash"),
    REQUEST_INFO_IS_NULL("request info must not be null"),
    REQUEST_NEED_LOGIN("request need login but not has login now"),
    REQUEST_IS_RUNNING("there is a request has running already");


    @NotNull
    private final String errorMsg;

    CallbackErrorCode(String str) {
        this.errorMsg = str;
    }

    @NotNull
    public final String getErrorMsg() {
        return this.errorMsg;
    }
}
