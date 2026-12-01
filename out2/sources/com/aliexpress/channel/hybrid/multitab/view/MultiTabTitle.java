package com.aliexpress.channel.hybrid.multitab.view;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0006\u0010\u0012\u001a\u00020\u0003J\u0006\u0010\u0013\u001a\u00020\u0003R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/aliexpress/channel/hybrid/multitab/view/MultiTabTitle;", "Ljava/io/Serializable;", "title", InitSecurityBridge.BLANK_STRING, "selectedTitle", "titleColor", "selectedTitleColor", "isDarkMode", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "isSelected", "()Z", "setSelected", "(Z)V", "getTitleColor", "()Ljava/lang/String;", "setTitleColor", "(Ljava/lang/String;)V", "getCurTextTitle", "getCurTitleColor", "module-gop-channel_release"}, k = 1, mv = {1, 4, 2})
public final class MultiTabTitle implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final boolean isDarkMode;
    private boolean isSelected;
    private final String selectedTitle;
    private final String selectedTitleColor;
    private final String title;

    @NotNull
    private String titleColor;

    public MultiTabTitle() {
        this(null, null, null, null, false, 31, null);
    }

    @NotNull
    public final String getCurTextTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-647012626")) {
            return (String) iSurgeon.surgeon$dispatch("-647012626", new Object[]{this});
        }
        return this.isSelected ? this.selectedTitle : this.title;
    }

    @NotNull
    public final String getCurTitleColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1262305726")) {
            return (String) iSurgeon.surgeon$dispatch("1262305726", new Object[]{this});
        }
        return this.isSelected ? this.selectedTitleColor : this.titleColor;
    }

    @NotNull
    public final String getTitleColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1755663858") ? (String) iSurgeon.surgeon$dispatch("-1755663858", new Object[]{this}) : this.titleColor;
    }

    public final boolean isSelected() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1852182358") ? ((Boolean) iSurgeon.surgeon$dispatch("1852182358", new Object[]{this})).booleanValue() : this.isSelected;
    }

    public final void setSelected(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-959683586")) {
            iSurgeon.surgeon$dispatch("-959683586", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.isSelected = z;
        }
    }

    public final void setTitleColor(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-700888176")) {
            iSurgeon.surgeon$dispatch("-700888176", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.titleColor = str;
        }
    }

    public MultiTabTitle(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z) {
        i.f(str, "title");
        i.f(str2, "selectedTitle");
        i.f(str3, "titleColor");
        i.f(str4, "selectedTitleColor");
        this.title = str;
        this.selectedTitle = str2;
        this.titleColor = str3;
        this.selectedTitleColor = str4;
        this.isDarkMode = z;
    }

    public /* synthetic */ MultiTabTitle(String str, String str2, String str3, String str4, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? InitSecurityBridge.BLANK_STRING : str, (i & 2) != 0 ? InitSecurityBridge.BLANK_STRING : str2, (i & 4) != 0 ? InitSecurityBridge.BLANK_STRING : str3, (i & 8) != 0 ? InitSecurityBridge.BLANK_STRING : str4, (i & 16) != 0 ? false : z);
    }
}
