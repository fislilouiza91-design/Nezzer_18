package com.aliexpress.module.navigation.network;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\u0004H\u0007R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/aliexpress/module/navigation/network/InnerNetworkDetectorResult;", "Ljava/io/Serializable;", "()V", "content", "", "getContent", "()Ljava/lang/Boolean;", "setContent", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "isInnerNetwork", "module-navigation_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class InnerNetworkDetectorResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private Boolean content;

    @Nullable
    public final Boolean getContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-207300804") ? (Boolean) iSurgeon.surgeon$dispatch("-207300804", new Object[]{this}) : this.content;
    }

    @JSONField(deserialize = false, serialize = false)
    public final boolean isInnerNetwork() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1469979556")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1469979556", new Object[]{this})).booleanValue();
        }
        Boolean bool = this.content;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final void setContent(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1982873630")) {
            iSurgeon.surgeon$dispatch("-1982873630", new Object[]{this, bool});
        } else {
            this.content = bool;
        }
    }
}
