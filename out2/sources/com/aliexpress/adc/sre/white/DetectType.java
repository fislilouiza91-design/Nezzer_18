package com.aliexpress.adc.sre.white;

import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/aliexpress/adc/sre/white/DetectType;", InitSecurityBridge.BLANK_STRING, "msg", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;ILjava/lang/String;)V", "getMsg", "()Ljava/lang/String;", "TYPE_CV", "TYPE_JS", "TYPE_ALL", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum DetectType {
    TYPE_CV("CV"),
    TYPE_JS("JS"),
    TYPE_ALL("ALL");


    @NotNull
    private final String msg;

    DetectType(String str) {
        this.msg = str;
    }

    @NotNull
    public final String getMsg() {
        return this.msg;
    }
}
