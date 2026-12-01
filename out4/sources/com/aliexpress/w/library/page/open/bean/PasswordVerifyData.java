package com.aliexpress.w.library.page.open.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.huawei.hms.support.feature.result.CommonConstant;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/aliexpress/w/library/page/open/bean/PasswordVerifyData;", "Ljava/io/Serializable;", "()V", CommonConstant.KEY_COUNTRY_CODE, "", "getCountryCode", "()Ljava/lang/String;", "setCountryCode", "(Ljava/lang/String;)V", "extendInfo", "getExtendInfo", "setExtendInfo", FirebaseAnalytics.Param.ITEMS, "getItems", "setItems", "linkUrl", "getLinkUrl", "setLinkUrl", "publicKey", "getPublicKey", "setPublicKey", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PasswordVerifyData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String countryCode;

    @Nullable
    private String extendInfo;

    @Nullable
    private String items;

    @Nullable
    private String linkUrl;

    @Nullable
    private String publicKey;

    @Nullable
    public final String getCountryCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1461737063") ? (String) iSurgeon.surgeon$dispatch("1461737063", new Object[]{this}) : this.countryCode;
    }

    @Nullable
    public final String getExtendInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1694121958") ? (String) iSurgeon.surgeon$dispatch("-1694121958", new Object[]{this}) : this.extendInfo;
    }

    @Nullable
    public final String getItems() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-484598332") ? (String) iSurgeon.surgeon$dispatch("-484598332", new Object[]{this}) : this.items;
    }

    @Nullable
    public final String getLinkUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "356217433") ? (String) iSurgeon.surgeon$dispatch("356217433", new Object[]{this}) : this.linkUrl;
    }

    @Nullable
    public final String getPublicKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1290368582") ? (String) iSurgeon.surgeon$dispatch("-1290368582", new Object[]{this}) : this.publicKey;
    }

    public final void setCountryCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "64224751")) {
            iSurgeon.surgeon$dispatch("64224751", new Object[]{this, str});
        } else {
            this.countryCode = str;
        }
    }

    public final void setExtendInfo(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1206910724")) {
            iSurgeon.surgeon$dispatch("1206910724", new Object[]{this, str});
        } else {
            this.extendInfo = str;
        }
    }

    public final void setItems(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "353721138")) {
            iSurgeon.surgeon$dispatch("353721138", new Object[]{this, str});
        } else {
            this.items = str;
        }
    }

    public final void setLinkUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "836552253")) {
            iSurgeon.surgeon$dispatch("836552253", new Object[]{this, str});
        } else {
            this.linkUrl = str;
        }
    }

    public final void setPublicKey(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "983042044")) {
            iSurgeon.surgeon$dispatch("983042044", new Object[]{this, str});
        } else {
            this.publicKey = str;
        }
    }
}
