package com.aliexpress.android.placeorder.types;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/aliexpress/android/placeorder/types/FlipperItem;", "Ljava/io/Serializable;", "()V", "action", InitSecurityBridge.BLANK_STRING, "getAction", "()Ljava/lang/String;", "setAction", "(Ljava/lang/String;)V", "content", "getContent", "setContent", "contentColor", "getContentColor", "setContentColor", "dmContentColor", "getDmContentColor", "setDmContentColor", "dmIcon", "getDmIcon", "setDmIcon", AEDetailRichTextBannerItem.TYPE_ICON, "getIcon", "setIcon", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FlipperItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JSONField(alternateNames = {"actionTarget"}, name = "actionUrl")
    @Nullable
    private String action;

    @Nullable
    private String content;

    @Nullable
    private String contentColor;

    @Nullable
    private String dmContentColor;

    @Nullable
    private String dmIcon;

    @Nullable
    private String icon;

    @Nullable
    public final String getAction() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-588512751") ? (String) iSurgeon.surgeon$dispatch("-588512751", new Object[]{this}) : this.action;
    }

    @Nullable
    public final String getContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1097910452") ? (String) iSurgeon.surgeon$dispatch("1097910452", new Object[]{this}) : this.content;
    }

    @Nullable
    public final String getContentColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1019167813") ? (String) iSurgeon.surgeon$dispatch("1019167813", new Object[]{this}) : this.contentColor;
    }

    @Nullable
    public final String getDmContentColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1292365038") ? (String) iSurgeon.surgeon$dispatch("1292365038", new Object[]{this}) : this.dmContentColor;
    }

    @Nullable
    public final String getDmIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-85039491") ? (String) iSurgeon.surgeon$dispatch("-85039491", new Object[]{this}) : this.dmIcon;
    }

    @Nullable
    public final String getIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-303954732") ? (String) iSurgeon.surgeon$dispatch("-303954732", new Object[]{this}) : this.icon;
    }

    public final void setAction(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1835849197")) {
            iSurgeon.surgeon$dispatch("1835849197", new Object[]{this, str});
        } else {
            this.action = str;
        }
    }

    public final void setContent(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1940767934")) {
            iSurgeon.surgeon$dispatch("-1940767934", new Object[]{this, str});
        } else {
            this.content = str;
        }
    }

    public final void setContentColor(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1927312185")) {
            iSurgeon.surgeon$dispatch("1927312185", new Object[]{this, str});
        } else {
            this.contentColor = str;
        }
    }

    public final void setDmContentColor(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2003463504")) {
            iSurgeon.surgeon$dispatch("-2003463504", new Object[]{this, str});
        } else {
            this.dmContentColor = str;
        }
    }

    public final void setDmIcon(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "263651073")) {
            iSurgeon.surgeon$dispatch("263651073", new Object[]{this, str});
        } else {
            this.dmIcon = str;
        }
    }

    public final void setIcon(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1125418870")) {
            iSurgeon.surgeon$dispatch("-1125418870", new Object[]{this, str});
        } else {
            this.icon = str;
        }
    }
}
