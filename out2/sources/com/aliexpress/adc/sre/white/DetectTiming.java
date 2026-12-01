package com.aliexpress.adc.sre.white;

import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/aliexpress/adc/sre/white/DetectTiming;", InitSecurityBridge.BLANK_STRING, "msg", InitSecurityBridge.BLANK_STRING, "code", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;ILjava/lang/String;I)V", "getCode", "()I", "getMsg", "()Ljava/lang/String;", "TIME_ON_ENTER_DELAY", "TIME_ON_PAGE_RENDER_END", "TIME_ON_PAGE_DISAPPEAR", "TIME_ON_USR_INTERACT", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum DetectTiming {
    TIME_ON_ENTER_DELAY("TIME_ON_ENTER_DELAY", 1),
    TIME_ON_PAGE_RENDER_END("TIME_ON_PAGE_RENDER_END", 2),
    TIME_ON_PAGE_DISAPPEAR("TIME_ON_PAGE_DISAPPEAR", 4),
    TIME_ON_USR_INTERACT("TIME_ON_USER_INTERACT", 8);

    private final int code;

    @NotNull
    private final String msg;

    DetectTiming(String str, int i) {
        this.msg = str;
        this.code = i;
    }

    public final int getCode() {
        return this.code;
    }

    @NotNull
    public final String getMsg() {
        return this.msg;
    }
}
