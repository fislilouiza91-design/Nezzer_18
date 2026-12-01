package com.aliexpress.aepageflash.model;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R>\u0010\u0003\u001a&\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0004j\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u0001`\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/aliexpress/aepageflash/model/PageFlashExtParam;", "Ljava/io/Serializable;", "()V", "customParam", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "Lkotlin/collections/HashMap;", "getCustomParam", "()Ljava/util/HashMap;", "setCustomParam", "(Ljava/util/HashMap;)V", "fromType", "getFromType", "()Ljava/lang/String;", "setFromType", "(Ljava/lang/String;)V", "ae_page_flash_release"}, k = 1, mv = {1, 4, 1})
public final class PageFlashExtParam implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private HashMap<String, Object> customParam;

    @Nullable
    private String fromType;

    @Nullable
    public final HashMap<String, Object> getCustomParam() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1015323847") ? (HashMap) iSurgeon.surgeon$dispatch("-1015323847", new Object[]{this}) : this.customParam;
    }

    @Nullable
    public final String getFromType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1243458572") ? (String) iSurgeon.surgeon$dispatch("1243458572", new Object[]{this}) : this.fromType;
    }

    public final void setCustomParam(@Nullable HashMap<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1933886225")) {
            iSurgeon.surgeon$dispatch("1933886225", new Object[]{this, map});
        } else {
            this.customParam = map;
        }
    }

    public final void setFromType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "10182226")) {
            iSurgeon.surgeon$dispatch("10182226", new Object[]{this, str});
        } else {
            this.fromType = str;
        }
    }
}
