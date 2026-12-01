package com.aliexpress.adc.bridge.error;

import com.ahe.jscore.sdk.tracker.JSCoreExceptionUtils;
import com.alibaba.global.payment.ui.widgets.BottomSectionView;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.module.push.service.subscribe.SubscribeErrorCode;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/aliexpress/adc/bridge/error/ADCErrorType;", "", "errorCode", "", "(Ljava/lang/String;II)V", "getErrorCode", "", "WEBVIEW_LOAD_ERROR", "RANGE_ERROR", "REFERENCE_ERROR", "CONFIG_ERROR", "TYPE_ERROR", "THIRD_PARTY_ERROR", JSCoreExceptionUtils.JS_EXECUTE_ERROR, "FILE_ERROR", SubscribeErrorCode.NETWORK_ERROR, "UI_ERROR", "CLIENT_ERROR", BottomSectionView.NORMAL, "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum ADCErrorType {
    WEBVIEW_LOAD_ERROR(SecExceptionCode.SEC_ERROE_OPENSDK_INVALID_LENGTH),
    RANGE_ERROR(1204),
    REFERENCE_ERROR(1205),
    CONFIG_ERROR(1209),
    TYPE_ERROR(1206),
    THIRD_PARTY_ERROR(SecExceptionCode.SEC_ERROR_SECURITYBODY_INVALID_PARAM),
    JS_EXECUTE_ERROR(SecExceptionCode.SEC_ERROR_SECURITYBODY_INVALID_THREAD),
    FILE_ERROR(1211),
    NETWORK_ERROR(1002),
    UI_ERROR(1212),
    CLIENT_ERROR(SecExceptionCode.SEC_ERROR_SECURITYBODY_INVALID_THREAD),
    OTHERS(SecExceptionCode.SEC_ERROR_SECURITYBODY_INVALID_THREAD);

    private final int errorCode;

    ADCErrorType(int i12) {
        this.errorCode = i12;
    }

    @NotNull
    public final String getErrorCode() {
        return String.valueOf(this.errorCode);
    }
}
