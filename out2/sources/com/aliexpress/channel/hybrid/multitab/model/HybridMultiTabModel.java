package com.aliexpress.channel.hybrid.multitab.model;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010!\u001a\u00020\"R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001a\u0010\u0018\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001a\u0010\u001b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001a\u0010\u001e\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\b¨\u0006#"}, d2 = {"Lcom/aliexpress/channel/hybrid/multitab/model/HybridMultiTabModel;", "Ljava/io/Serializable;", "()V", "backgroundColor", InitSecurityBridge.BLANK_STRING, "getBackgroundColor", "()Ljava/lang/String;", "setBackgroundColor", "(Ljava/lang/String;)V", "backgroundImg", "getBackgroundImg", "setBackgroundImg", "code", "getCode", "setCode", "darkMode", "getDarkMode", "setDarkMode", "selectedTextColor", "getSelectedTextColor", "setSelectedTextColor", "sg_search_params", "getSg_search_params", "setSg_search_params", "textColor", "getTextColor", "setTextColor", "title", "getTitle", "setTitle", DialogData.ActionBtn.ACTION_URL, "getUrl", "setUrl", "isDarkIcon", InitSecurityBridge.BLANK_STRING, "module-gop-channel_release"}, k = 1, mv = {1, 4, 2})
public final class HybridMultiTabModel implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private String title = InitSecurityBridge.BLANK_STRING;

    @NotNull
    private String url = InitSecurityBridge.BLANK_STRING;

    @Nullable
    private String darkMode = InitSecurityBridge.BLANK_STRING;

    @NotNull
    private String textColor = InitSecurityBridge.BLANK_STRING;

    @NotNull
    private String selectedTextColor = InitSecurityBridge.BLANK_STRING;

    @Nullable
    private String backgroundImg = InitSecurityBridge.BLANK_STRING;

    @Nullable
    private String backgroundColor = InitSecurityBridge.BLANK_STRING;

    @NotNull
    private String code = InitSecurityBridge.BLANK_STRING;

    @Nullable
    private String sg_search_params = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public final String getBackgroundColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1360145037") ? (String) iSurgeon.surgeon$dispatch("1360145037", new Object[]{this}) : this.backgroundColor;
    }

    @Nullable
    public final String getBackgroundImg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1187295571") ? (String) iSurgeon.surgeon$dispatch("-1187295571", new Object[]{this}) : this.backgroundImg;
    }

    @NotNull
    public final String getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1056795371") ? (String) iSurgeon.surgeon$dispatch("1056795371", new Object[]{this}) : this.code;
    }

    @Nullable
    public final String getDarkMode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1575059383") ? (String) iSurgeon.surgeon$dispatch("1575059383", new Object[]{this}) : this.darkMode;
    }

    @NotNull
    public final String getSelectedTextColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1142007635") ? (String) iSurgeon.surgeon$dispatch("1142007635", new Object[]{this}) : this.selectedTextColor;
    }

    @Nullable
    public final String getSg_search_params() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "931644752") ? (String) iSurgeon.surgeon$dispatch("931644752", new Object[]{this}) : this.sg_search_params;
    }

    @NotNull
    public final String getTextColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1848148690") ? (String) iSurgeon.surgeon$dispatch("-1848148690", new Object[]{this}) : this.textColor;
    }

    @NotNull
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "917646032") ? (String) iSurgeon.surgeon$dispatch("917646032", new Object[]{this}) : this.title;
    }

    @NotNull
    public final String getUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1474110375") ? (String) iSurgeon.surgeon$dispatch("1474110375", new Object[]{this}) : this.url;
    }

    public final boolean isDarkIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1308670595") ? ((Boolean) iSurgeon.surgeon$dispatch("-1308670595", new Object[]{this})).booleanValue() : i.a(this.darkMode, "true");
    }

    public final void setBackgroundColor(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-503363447")) {
            iSurgeon.surgeon$dispatch("-503363447", new Object[]{this, str});
        } else {
            this.backgroundColor = str;
        }
    }

    public final void setBackgroundImg(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-20120727")) {
            iSurgeon.surgeon$dispatch("-20120727", new Object[]{this, str});
        } else {
            this.backgroundImg = str;
        }
    }

    public final void setCode(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1891838637")) {
            iSurgeon.surgeon$dispatch("-1891838637", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.code = str;
        }
    }

    public final void setDarkMode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1699872775")) {
            iSurgeon.surgeon$dispatch("1699872775", new Object[]{this, str});
        } else {
            this.darkMode = str;
        }
    }

    public final void setSelectedTextColor(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2053493123")) {
            iSurgeon.surgeon$dispatch("2053493123", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.selectedTextColor = str;
        }
    }

    public final void setSg_search_params(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1939388814")) {
            iSurgeon.surgeon$dispatch("1939388814", new Object[]{this, str});
        } else {
            this.sg_search_params = str;
        }
    }

    public final void setTextColor(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "871727880")) {
            iSurgeon.surgeon$dispatch("871727880", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.textColor = str;
        }
    }

    public final void setTitle(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "873623462")) {
            iSurgeon.surgeon$dispatch("873623462", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.title = str;
        }
    }

    public final void setUrl(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-128670545")) {
            iSurgeon.surgeon$dispatch("-128670545", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.url = str;
        }
    }
}
