package com.alibaba.global.payment.sdk.util;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    public static final int a(@NotNull Context context, float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1528123088")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1528123088", new Object[]{context, Float.valueOf(f10)})).intValue();
        }
        kotlin.jvm.internal.i.f(context, "context");
        try {
            return (int) ((f10 * context.getResources().getDisplayMetrics().density) + 0.5f);
        } catch (Exception unused) {
            return (int) (f10 + 0.5f);
        }
    }

    @JvmStatic
    public static final int b(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1564899574")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1564899574", new Object[]{context})).intValue();
        }
        kotlin.jvm.internal.i.f(context, "context");
        Object systemService = context.getSystemService("window");
        kotlin.jvm.internal.i.d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    @JvmStatic
    public static final int c(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "241691289")) {
            return ((Integer) iSurgeon.surgeon$dispatch("241691289", new Object[]{context})).intValue();
        }
        kotlin.jvm.internal.i.f(context, "context");
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    @JvmStatic
    public static final void d(@Nullable Activity activity, @NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "821691746")) {
            iSurgeon.surgeon$dispatch("821691746", new Object[]{activity, view, Boolean.TRUE});
            return;
        }
        kotlin.jvm.internal.i.f(view, "anyView");
        if (activity != null) {
            try {
                if (!activity.isFinishing()) {
                    Object systemService = activity.getSystemService("input_method");
                    kotlin.jvm.internal.i.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                    ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0);
                }
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
                return;
            }
        }
        Result.constructor-impl(kotlin.l.a);
    }

    @JvmStatic
    public static final boolean e(@NotNull Context context) {
        Configuration configuration;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "721734647")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("721734647", new Object[]{context})).booleanValue();
        }
        kotlin.jvm.internal.i.f(context, "context");
        Resources resources = context.getResources();
        return (resources == null || (configuration = resources.getConfiguration()) == null || configuration.getLayoutDirection() != 1) ? false : true;
    }
}
