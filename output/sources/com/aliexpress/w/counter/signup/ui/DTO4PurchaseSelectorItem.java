package com.aliexpress.w.counter.signup.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.counter.CounterActivity;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001d\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\b¨\u0006!"}, d2 = {"Lcom/aliexpress/w/counter/signup/ui/DTO4PurchaseSelectorItem;", "Ljava/io/Serializable;", "()V", "bgImgUrl", "", "getBgImgUrl", "()Ljava/lang/String;", "setBgImgUrl", "(Ljava/lang/String;)V", "content", "getContent", "setContent", "desc", "getDesc", "setDesc", "plan", "getPlan", "setPlan", CounterActivity.KEY_PURCHASE_MODE, "getPurchaseMode", "setPurchaseMode", "textColor", "getTextColor", "setTextColor", "tip", "getTip", "setTip", "tipImgUrl", "getTipImgUrl", "setTipImgUrl", "title", "getTitle", "setTitle", "module_counter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DTO4PurchaseSelectorItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String bgImgUrl;

    @Nullable
    private String content;

    @Nullable
    private String desc;

    @Nullable
    private String plan;

    @Nullable
    private String purchaseMode;

    @Nullable
    private String textColor;

    @Nullable
    private String tip;

    @Nullable
    private String tipImgUrl;

    @Nullable
    private String title;

    @Nullable
    public final String getBgImgUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-291677091") ? (String) iSurgeon.surgeon$dispatch("-291677091", new Object[]{this}) : this.bgImgUrl;
    }

    @Nullable
    public final String getContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "710762979") ? (String) iSurgeon.surgeon$dispatch("710762979", new Object[]{this}) : this.content;
    }

    @Nullable
    public final String getDesc() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1707366429") ? (String) iSurgeon.surgeon$dispatch("1707366429", new Object[]{this}) : this.desc;
    }

    @Nullable
    public final String getPlan() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1381869749") ? (String) iSurgeon.surgeon$dispatch("1381869749", new Object[]{this}) : this.plan;
    }

    @Nullable
    public final String getPurchaseMode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1978860720") ? (String) iSurgeon.surgeon$dispatch("-1978860720", new Object[]{this}) : this.purchaseMode;
    }

    @Nullable
    public final String getTextColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1601965920") ? (String) iSurgeon.surgeon$dispatch("1601965920", new Object[]{this}) : this.textColor;
    }

    @Nullable
    public final String getTip() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1168011397") ? (String) iSurgeon.surgeon$dispatch("1168011397", new Object[]{this}) : this.tip;
    }

    @Nullable
    public final String getTipImgUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1981646289") ? (String) iSurgeon.surgeon$dispatch("1981646289", new Object[]{this}) : this.tipImgUrl;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-255089150") ? (String) iSurgeon.surgeon$dispatch("-255089150", new Object[]{this}) : this.title;
    }

    public final void setBgImgUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-334383071")) {
            iSurgeon.surgeon$dispatch("-334383071", new Object[]{this, str});
        } else {
            this.bgImgUrl = str;
        }
    }

    public final void setContent(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1057437709")) {
            iSurgeon.surgeon$dispatch("-1057437709", new Object[]{this, str});
        } else {
            this.content = str;
        }
    }

    public final void setDesc(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1095994977")) {
            iSurgeon.surgeon$dispatch("1095994977", new Object[]{this, str});
        } else {
            this.desc = str;
        }
    }

    public final void setPlan(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-404467511")) {
            iSurgeon.surgeon$dispatch("-404467511", new Object[]{this, str});
        } else {
            this.plan = str;
        }
    }

    public final void setPurchaseMode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-817259122")) {
            iSurgeon.surgeon$dispatch("-817259122", new Object[]{this, str});
        } else {
            this.purchaseMode = str;
        }
    }

    public final void setTextColor(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "451098390")) {
            iSurgeon.surgeon$dispatch("451098390", new Object[]{this, str});
        } else {
            this.textColor = str;
        }
    }

    public final void setTip(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1027804271")) {
            iSurgeon.surgeon$dispatch("-1027804271", new Object[]{this, str});
        } else {
            this.tip = str;
        }
    }

    public final void setTipImgUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-663712059")) {
            iSurgeon.surgeon$dispatch("-663712059", new Object[]{this, str});
        } else {
            this.tipImgUrl = str;
        }
    }

    public final void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1121428812")) {
            iSurgeon.surgeon$dispatch("-1121428812", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }
}
