package com.aliexpress.adc.webview.base;

import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/aliexpress/adc/webview/base/WebviewFetchType;", InitSecurityBridge.BLANK_STRING, "type", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;II)V", "getType", "()I", "NONE", "PRE_CREATE", "PRE_RENDER", "PRE_LOAD", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum WebviewFetchType {
    NONE(0),
    PRE_CREATE(1),
    PRE_RENDER(2),
    PRE_LOAD(3);

    private final int type;

    WebviewFetchType(int i) {
        this.type = i;
    }

    public final int getType() {
        return this.type;
    }
}
