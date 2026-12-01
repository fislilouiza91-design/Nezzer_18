package com.aliexpress.module.placeorder.biz.components_v2.pay_after_delivery.data;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0006\"\u0004\b\u001b\u0010\b¨\u0006\u001c"}, d2 = {"Lcom/aliexpress/module/placeorder/biz/components_v2/pay_after_delivery/data/PayAfterDeliveryBean;", "Ljava/io/Serializable;", "()V", "content", "", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "contentIcon", "getContentIcon", "setContentIcon", "descIcon", "getDescIcon", "setDescIcon", "descUrl", "getDescUrl", "setDescUrl", "radioSelected", "", "getRadioSelected", "()Ljava/lang/Boolean;", "setRadioSelected", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "title", "getTitle", "setTitle", "biz-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PayAfterDeliveryBean implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String content;

    @Nullable
    private String contentIcon;

    @Nullable
    private String descIcon;

    @Nullable
    private String descUrl;

    @Nullable
    private Boolean radioSelected;

    @Nullable
    private String title;

    @Nullable
    public final String getContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "794091315") ? (String) iSurgeon.surgeon$dispatch("794091315", new Object[]{this}) : this.content;
    }

    @Nullable
    public final String getContentIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2125813068") ? (String) iSurgeon.surgeon$dispatch("2125813068", new Object[]{this}) : this.contentIcon;
    }

    @Nullable
    public final String getDescIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "662861286") ? (String) iSurgeon.surgeon$dispatch("662861286", new Object[]{this}) : this.descIcon;
    }

    @Nullable
    public final String getDescUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1094016856") ? (String) iSurgeon.surgeon$dispatch("1094016856", new Object[]{this}) : this.descUrl;
    }

    @Nullable
    public final Boolean getRadioSelected() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-531862163") ? (Boolean) iSurgeon.surgeon$dispatch("-531862163", new Object[]{this}) : this.radioSelected;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1323157678") ? (String) iSurgeon.surgeon$dispatch("-1323157678", new Object[]{this}) : this.title;
    }

    public final void setContent(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1525740707")) {
            iSurgeon.surgeon$dispatch("1525740707", new Object[]{this, str});
        } else {
            this.content = str;
        }
    }

    public final void setContentIcon(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-824255574")) {
            iSurgeon.surgeon$dispatch("-824255574", new Object[]{this, str});
        } else {
            this.contentIcon = str;
        }
    }

    public final void setDescIcon(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-808464456")) {
            iSurgeon.surgeon$dispatch("-808464456", new Object[]{this, str});
        } else {
            this.descIcon = str;
        }
    }

    public final void setDescUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2061469410")) {
            iSurgeon.surgeon$dispatch("-2061469410", new Object[]{this, str});
        } else {
            this.descUrl = str;
        }
    }

    public final void setRadioSelected(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1605847249")) {
            iSurgeon.surgeon$dispatch("1605847249", new Object[]{this, bool});
        } else {
            this.radioSelected = bool;
        }
    }

    public final void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "128185188")) {
            iSurgeon.surgeon$dispatch("128185188", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }
}
