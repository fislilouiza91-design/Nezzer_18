package com.aliexpress.aepageflash.model;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R*\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/aliexpress/aepageflash/model/LocalWebData;", InitSecurityBridge.BLANK_STRING, "fromTag", InitSecurityBridge.BLANK_STRING, "customData", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;Ljava/util/Map;)V", "getCustomData", "()Ljava/util/Map;", "setCustomData", "(Ljava/util/Map;)V", "getFromTag", "()Ljava/lang/String;", "ae_page_flash_release"}, k = 1, mv = {1, 4, 1})
public final class LocalWebData {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private Map<String, ? extends Object> customData;

    @Nullable
    private final String fromTag;

    public LocalWebData(@Nullable String str, @Nullable Map<String, ? extends Object> map) {
        this.fromTag = str;
        this.customData = map;
    }

    @Nullable
    public final Map<String, Object> getCustomData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1151151646") ? (Map) iSurgeon.surgeon$dispatch("-1151151646", new Object[]{this}) : this.customData;
    }

    @Nullable
    public final String getFromTag() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1491437650") ? (String) iSurgeon.surgeon$dispatch("-1491437650", new Object[]{this}) : this.fromTag;
    }

    public final void setCustomData(@Nullable Map<String, ? extends Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1549634428")) {
            iSurgeon.surgeon$dispatch("-1549634428", new Object[]{this, map});
        } else {
            this.customData = map;
        }
    }

    public /* synthetic */ LocalWebData(String str, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : map);
    }
}
