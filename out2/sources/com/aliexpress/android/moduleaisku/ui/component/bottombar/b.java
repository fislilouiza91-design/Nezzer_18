package com.aliexpress.android.moduleaisku.ui.component.bottombar;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.app.AEApp;
import com.aliexpress.module.launcher.BaseInitApplication;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AEApp a;
    public final boolean b;
    public final boolean c;

    @Nullable
    public final int[] d;
    public final int e;

    public b(@NotNull AEApp aEApp, boolean z, boolean z2, @Nullable int[] iArr, int i) {
        kotlin.jvm.internal.i.f(aEApp, "context");
        this.a = aEApp;
        this.b = z;
        this.c = z2;
        this.d = iArr;
        this.e = i;
    }

    @Nullable
    public final Drawable a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-263026125")) {
            return (Drawable) iSurgeon.surgeon$dispatch("-263026125", new Object[]{this});
        }
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, this.d);
        boolean zD = z.a.d();
        BaseInitApplication baseInitApplication = this.a;
        float fC = (zD ? ug0.m.c(baseInitApplication, 6.0f) : ug0.m.c(baseInitApplication, 60.0f)) * 1.0f;
        if (!this.b) {
            gradientDrawable.setCornerRadius(fC);
        } else if (this.c) {
            gradientDrawable.setCornerRadii(new float[]{fC, fC, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, fC, fC});
        } else {
            gradientDrawable.setCornerRadii(new float[]{CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, fC, fC, fC, fC, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT});
        }
        int i = this.e;
        if (i != -1) {
            gradientDrawable.setStroke(ug0.m.c(baseInitApplication, 1.0f), i);
        }
        return gradientDrawable;
    }
}
