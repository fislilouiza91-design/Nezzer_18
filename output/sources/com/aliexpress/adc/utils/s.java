package com.aliexpress.adc.utils;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import androidx.core.view.g2;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.ui.model.bean.AdcStatusBarBean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class s {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final s f15941a = new s();

    @Nullable
    public final String a(@Nullable Context context, @Nullable String str) {
        g2.e bVar;
        g2.e dVar;
        boolean z12 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-728725842")) {
            return (String) iSurgeon.surgeon$dispatch("-728725842", new Object[]{this, context, str});
        }
        int i12 = Build.VERSION.SDK_INT;
        if (i12 < 23) {
            return "<= Android 6.0 not supported";
        }
        if (!(context instanceof Activity)) {
            return "can not get activity";
        }
        Window window = ((Activity) context).getWindow();
        if (window == null) {
            return "cannot get window";
        }
        if (i12 < 35) {
            View decorView = window.getDecorView();
            if (decorView == null) {
                return "can not get decroView";
            }
            if (TextUtils.equals(AdcStatusBarBean.STATUS_BAR_STYLE_DARK, str)) {
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
                return null;
            }
            if (!TextUtils.equals("light", str)) {
                return "scheme invalid";
            }
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
            return null;
        }
        View decorView2 = window.getDecorView();
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 30) {
            dVar = new g2.d(window);
        } else {
            if (i13 >= 26) {
                bVar = new g2.c(window, decorView2);
            } else {
                bVar = i13 >= 23 ? new g2.b(window, decorView2) : new g2.a(window, decorView2);
            }
            dVar = bVar;
        }
        if (!TextUtils.equals(AdcStatusBarBean.STATUS_BAR_STYLE_DARK, str)) {
            if (!TextUtils.equals("light", str)) {
                return "scheme invalid";
            }
            z12 = false;
        }
        dVar.b(z12);
        return null;
    }
}
