package com.aliexpress.w.library.page.bonus.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lcom/aliexpress/w/library/page/bonus/bean/FilterItem;", "Ljava/io/Serializable;", "()V", "displayText", "", "getDisplayText", "()Ljava/lang/String;", "setDisplayText", "(Ljava/lang/String;)V", "key", "getKey", "setKey", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FilterItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String displayText;

    @Nullable
    private String key;

    @Nullable
    public final String getDisplayText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "745273417") ? (String) iSurgeon.surgeon$dispatch("745273417", new Object[]{this}) : this.displayText;
    }

    @Nullable
    public final String getKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1357345639") ? (String) iSurgeon.surgeon$dispatch("-1357345639", new Object[]{this}) : this.key;
    }

    public final void setDisplayText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-671311795")) {
            iSurgeon.surgeon$dispatch("-671311795", new Object[]{this, str});
        } else {
            this.displayText = str;
        }
    }

    public final void setKey(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2004461059")) {
            iSurgeon.surgeon$dispatch("-2004461059", new Object[]{this, str});
        } else {
            this.key = str;
        }
    }
}
