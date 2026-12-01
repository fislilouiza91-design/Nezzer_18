package com.aliexpress.module.push.service.subscribe;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/aliexpress/module/push/service/subscribe/SubscribeErrorCode;", "", "()V", SubscribeErrorCode.INVALID_PARAMS, "", SubscribeErrorCode.NETWORK_ERROR, SubscribeErrorCode.NOTIFICATION_DISABLE, "module-push-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SubscribeErrorCode {

    @NotNull
    public static final SubscribeErrorCode INSTANCE = new SubscribeErrorCode();

    @NotNull
    public static final String INVALID_PARAMS = "INVALID_PARAMS";

    @NotNull
    public static final String NETWORK_ERROR = "NETWORK_ERROR";

    @NotNull
    public static final String NOTIFICATION_DISABLE = "NOTIFICATION_DISABLE";

    private SubscribeErrorCode() {
    }
}
