package com.aliexpress.module.home.kr.tab.layout.tablayout;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\u0006\u0010\u0012\u001a\u00020\u0003J\u0006\u0010\u0013\u001a\u00020\u0003J\u0006\u0010\u0014\u001a\u00020\u0003J\u0006\u0010\u0015\u001a\u00020\fR\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/aliexpress/module/home/kr/tab/layout/tablayout/UITabBean;", "Ljava/io/Serializable;", "title", "", "selectedTitle", "icon", "selectedIcon", "image", "selectedImage", "lightModeImage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "isSelected", "", "()Z", "setSelected", "(Z)V", "getLightModeImage", "()Ljava/lang/String;", "getIcon", "getImage", "getTextTitle", "isTextType", "biz-home-kr_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class UITabBean implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private final String icon;

    @NotNull
    private final String image;
    private boolean isSelected;

    @NotNull
    private final String lightModeImage;

    @NotNull
    private final String selectedIcon;

    @NotNull
    private final String selectedImage;

    @NotNull
    private final String selectedTitle;

    @NotNull
    private final String title;

    public UITabBean() {
        this(null, null, null, null, null, null, null, SecExceptionCode.SEC_ERROR_INIT_PLUGIN_UPDATED_ERROR, null);
    }

    @NotNull
    public final String getIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-745729369")) {
            return (String) iSurgeon.surgeon$dispatch("-745729369", new Object[]{this});
        }
        return this.isSelected ? this.selectedIcon : this.icon;
    }

    @NotNull
    public final String getImage() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "534454563")) {
            return (String) iSurgeon.surgeon$dispatch("534454563", new Object[]{this});
        }
        return this.isSelected ? this.selectedImage : this.image;
    }

    @NotNull
    public final String getLightModeImage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "364873968") ? (String) iSurgeon.surgeon$dispatch("364873968", new Object[]{this}) : this.lightModeImage;
    }

    @NotNull
    public final String getTextTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2096597619")) {
            return (String) iSurgeon.surgeon$dispatch("2096597619", new Object[]{this});
        }
        return this.isSelected ? this.selectedTitle : this.title;
    }

    public final boolean isSelected() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "670693281") ? ((Boolean) iSurgeon.surgeon$dispatch("670693281", new Object[]{this})).booleanValue() : this.isSelected;
    }

    public final boolean isTextType() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1242842955")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1242842955", new Object[]{this})).booleanValue();
        }
        if (this.isSelected) {
            return !TextUtils.isEmpty(this.selectedTitle);
        }
        return !TextUtils.isEmpty(this.title);
    }

    public final void setSelected(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1795646857")) {
            iSurgeon.surgeon$dispatch("1795646857", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.isSelected = z12;
        }
    }

    public UITabBean(@NotNull String title, @NotNull String selectedTitle, @NotNull String icon, @NotNull String selectedIcon, @NotNull String image, @NotNull String selectedImage, @NotNull String lightModeImage) {
        i.f(title, "title");
        i.f(selectedTitle, "selectedTitle");
        i.f(icon, "icon");
        i.f(selectedIcon, "selectedIcon");
        i.f(image, "image");
        i.f(selectedImage, "selectedImage");
        i.f(lightModeImage, "lightModeImage");
        this.title = title;
        this.selectedTitle = selectedTitle;
        this.icon = icon;
        this.selectedIcon = selectedIcon;
        this.image = image;
        this.selectedImage = selectedImage;
        this.lightModeImage = lightModeImage;
    }

    public /* synthetic */ UITabBean(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? "" : str, (i12 & 2) != 0 ? "" : str2, (i12 & 4) != 0 ? "" : str3, (i12 & 8) != 0 ? "" : str4, (i12 & 16) != 0 ? "" : str5, (i12 & 32) != 0 ? "" : str6, (i12 & 64) != 0 ? "" : str7);
    }
}
