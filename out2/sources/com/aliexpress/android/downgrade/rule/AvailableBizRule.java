package com.aliexpress.android.downgrade.rule;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R(\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/aliexpress/android/downgrade/rule/AvailableBizRule;", "Ljava/io/Serializable;", "()V", "bizMap", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "getBizMap", "()Ljava/util/Map;", "setBizMap", "(Ljava/util/Map;)V", "ae-android-downgrade_release"}, k = 1, mv = {1, 1, 16})
public final class AvailableBizRule implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private Map<String, String> bizMap;

    @Nullable
    public final Map<String, String> getBizMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2114933907") ? (Map) iSurgeon.surgeon$dispatch("-2114933907", new Object[]{this}) : this.bizMap;
    }

    public final void setBizMap(@Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1672688217")) {
            iSurgeon.surgeon$dispatch("1672688217", new Object[]{this, map});
        } else {
            this.bizMap = map;
        }
    }
}
