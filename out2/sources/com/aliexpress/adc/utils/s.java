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

    @NotNull
    public static final s a = new s();

    @Nullable
    public final String a(@Nullable Context context, @Nullable String str) {
        g2.d bVar;
        g2.d dVar;
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-728725842")) {
            return (String) iSurgeon.surgeon$dispatch("-728725842", new Object[]{this, context, str});
        }
        int i = Build.VERSION.SDK_INT;
        if (i < 23) {
            return "<= Android 6.0 not supported";
        }
        if (!(context instanceof Activity)) {
            return "can not get activity";
        }
        Window window = ((Activity) context).getWindow();
        if (window == null) {
            return "cannot get window";
        }
        if (i < 35) {
            View decorView = window.getDecorView();
            if (decorView == null) {
                return "can not get decroView";
            }
            if (TextUtils.equals(AdcStatusBarBean.STATUS_BAR_STYLE_DARK, str)) {
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
                return null;
            }
            if (!TextUtils.equals(AdcStatusBarBean.STATUS_BAR_STYLE_LIGHT, str)) {
                return "scheme invalid";
            }
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
            return null;
        }
        View decorView2 = window.getDecorView();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            dVar = new g2.d(window);
        } else {
            if (i2 >= 26) {
                bVar = new g2.c(window, decorView2);
            } else {
                bVar = i2 >= 23 ? new g2.b(window, decorView2) : new g2.a(window, decorView2);
            }
            dVar = bVar;
        }
        if (!TextUtils.equals(AdcStatusBarBean.STATUS_BAR_STYLE_DARK, str)) {
            if (!TextUtils.equals(AdcStatusBarBean.STATUS_BAR_STYLE_LIGHT, str)) {
                return "scheme invalid";
            }
            z = false;
        }
        dVar.b(z);
        return null;
    }
}
