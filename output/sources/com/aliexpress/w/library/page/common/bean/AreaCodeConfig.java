package com.aliexpress.w.library.page.common.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R(\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/aliexpress/w/library/page/common/bean/AreaCodeConfig;", "Ljava/io/Serializable;", "()V", "maxLen", "", "getMaxLen", "()I", "setMaxLen", "(I)V", "minLen", "getMinLen", "setMinLen", "phonePlaceHolder", "", "getPhonePlaceHolder", "()Ljava/lang/String;", "setPhonePlaceHolder", "(Ljava/lang/String;)V", "separatorMap", "", "getSeparatorMap", "()Ljava/util/Map;", "setSeparatorMap", "(Ljava/util/Map;)V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AreaCodeConfig implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private int maxLen;
    private int minLen;

    @Nullable
    private String phonePlaceHolder;

    @Nullable
    private Map<String, String> separatorMap;

    public final int getMaxLen() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-929882481") ? ((Integer) iSurgeon.surgeon$dispatch("-929882481", new Object[]{this})).intValue() : this.maxLen;
    }

    public final int getMinLen() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-157403907") ? ((Integer) iSurgeon.surgeon$dispatch("-157403907", new Object[]{this})).intValue() : this.minLen;
    }

    @Nullable
    public final String getPhonePlaceHolder() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1332715192") ? (String) iSurgeon.surgeon$dispatch("1332715192", new Object[]{this}) : this.phonePlaceHolder;
    }

    @Nullable
    public final Map<String, String> getSeparatorMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2042629013") ? (Map) iSurgeon.surgeon$dispatch("-2042629013", new Object[]{this}) : this.separatorMap;
    }

    public final void setMaxLen(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2012575219")) {
            iSurgeon.surgeon$dispatch("2012575219", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.maxLen = i12;
        }
    }

    public final void setMinLen(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "189607237")) {
            iSurgeon.surgeon$dispatch("189607237", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.minLen = i12;
        }
    }

    public final void setPhonePlaceHolder(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1487670566")) {
            iSurgeon.surgeon$dispatch("1487670566", new Object[]{this, str});
        } else {
            this.phonePlaceHolder = str;
        }
    }

    public final void setSeparatorMap(@Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "530386971")) {
            iSurgeon.surgeon$dispatch("530386971", new Object[]{this, map});
        } else {
            this.separatorMap = map;
        }
    }
}
