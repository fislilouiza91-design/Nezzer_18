package com.aliexpress.android.order.types;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/aliexpress/android/order/types/OrderOpenPageInfo;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "pageURL", "Ljava/lang/String;", "getPageURL", "()Ljava/lang/String;", "setPageURL", "(Ljava/lang/String;)V", InitSecurityBridge.BLANK_STRING, "autoOpen", "Z", "getAutoOpen", "()Z", "setAutoOpen", "(Z)V", "Companion", "a", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@JSONType(asm = false)
public final class OrderOpenPageInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 1;

    @JSONField(name = "autoOpen")
    private boolean autoOpen;

    @JSONField(name = "pageURL")
    @Nullable
    private String pageURL;

    public final boolean getAutoOpen() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1230240109") ? ((Boolean) iSurgeon.surgeon$dispatch("1230240109", new Object[]{this})).booleanValue() : this.autoOpen;
    }

    @Nullable
    public final String getPageURL() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "771074392") ? (String) iSurgeon.surgeon$dispatch("771074392", new Object[]{this}) : this.pageURL;
    }

    public final void setAutoOpen(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "393535895")) {
            iSurgeon.surgeon$dispatch("393535895", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.autoOpen = z;
        }
    }

    public final void setPageURL(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "812216094")) {
            iSurgeon.surgeon$dispatch("812216094", new Object[]{this, str});
        } else {
            this.pageURL = str;
        }
    }
}
