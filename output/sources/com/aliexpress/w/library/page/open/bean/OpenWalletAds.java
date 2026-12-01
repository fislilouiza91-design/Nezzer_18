package com.aliexpress.w.library.page.open.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/aliexpress/w/library/page/open/bean/OpenWalletAds;", "Ljava/io/Serializable;", "()V", "desc", "", "getDesc", "()Ljava/lang/String;", "setDesc", "(Ljava/lang/String;)V", "mainImage", "getMainImage", "setMainImage", "mainText", "getMainText", "setMainText", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class OpenWalletAds implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String desc;

    @Nullable
    private String mainImage;

    @Nullable
    private String mainText;

    @Nullable
    public final String getDesc() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "501035988") ? (String) iSurgeon.surgeon$dispatch("501035988", new Object[]{this}) : this.desc;
    }

    @Nullable
    public final String getMainImage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1313181451") ? (String) iSurgeon.surgeon$dispatch("-1313181451", new Object[]{this}) : this.mainImage;
    }

    @Nullable
    public final String getMainText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "775497545") ? (String) iSurgeon.surgeon$dispatch("775497545", new Object[]{this}) : this.mainText;
    }

    public final void setDesc(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1940510326")) {
            iSurgeon.surgeon$dispatch("-1940510326", new Object[]{this, str});
        } else {
            this.desc = str;
        }
    }

    public final void setMainImage(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "275843105")) {
            iSurgeon.surgeon$dispatch("275843105", new Object[]{this, str});
        } else {
            this.mainImage = str;
        }
    }

    public final void setMainText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1611707723")) {
            iSurgeon.surgeon$dispatch("-1611707723", new Object[]{this, str});
        } else {
            this.mainText = str;
        }
    }
}
