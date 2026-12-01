package com.aliexpress.android.moduleaidetail.ui.bottombar;

import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class s {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final s a = new s();

    @Nullable
    public final Drawable a(@NotNull View view, @Nullable String str, @Nullable String str2, @Nullable String str3, boolean z, boolean z2) {
        boolean z3;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon, "-738385427");
        Float fValueOf = Float.valueOf(60.0f);
        if (zSupport) {
            return (Drawable) iSurgeon.surgeon$dispatch("-738385427", new Object[]{this, view, str, str2, str3, Boolean.valueOf(z), Boolean.valueOf(z2), fValueOf});
        }
        kotlin.jvm.internal.i.f(view, "view");
        if (view.getLayoutDirection() == 1) {
            z3 = !z2;
        } else {
            z3 = z2;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1471825623")) {
            return (Drawable) iSurgeon2.surgeon$dispatch("-1471825623", new Object[]{this, str, str2, str3, Boolean.valueOf(z), Boolean.valueOf(z3), fValueOf});
        }
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            int color = Color.parseColor(str);
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{color, (str2 == null || str2.length() == 0) ? color : Color.parseColor(str2)});
            float f = 60.0f * Resources.getSystem().getDisplayMetrics().density;
            if (z) {
                gradientDrawable.setCornerRadii(z3 ? new float[]{f, f, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, f, f} : new float[]{CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, f, f, f, f, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT});
            } else {
                gradientDrawable.setCornerRadius(f);
            }
            if (str3 != null && str3.length() != 0) {
                gradientDrawable.setStroke((int) (Resources.getSystem().getDisplayMetrics().density * 1.0f), Color.parseColor(str3));
            }
            obj = Result.constructor-impl(gradientDrawable);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        return (Drawable) (Result.isFailure-impl(obj) ? null : obj);
    }
}
