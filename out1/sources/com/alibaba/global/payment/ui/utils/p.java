package com.alibaba.global.payment.ui.utils;

import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.alibaba.aliexpresshd.home.ui.y;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.jvm.JvmStatic;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final p f11361a = new p();

    public static void a(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "309265829")) {
            iSurgeon.surgeon$dispatch("309265829", new Object[]{view});
            return;
        }
        view.requestFocus();
        Object systemService = view.getContext().getSystemService("input_method");
        kotlin.jvm.internal.i.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).showSoftInput(view, 1);
    }

    @JvmStatic
    @NotNull
    public static final Map<String, String> b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1898304448")) {
            return (Map) iSurgeon.surgeon$dispatch("-1898304448", new Object[]{str});
        }
        Uri uri = Uri.parse(str);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (uri != null) {
            String string = uri.toString();
            kotlin.jvm.internal.i.e(string, "uri.toString()");
            if (t.t(string, "http", false)) {
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                kotlin.jvm.internal.i.e(queryParameterNames, "uri.getQueryParameterNames()");
                for (String str2 : queryParameterNames) {
                    String queryParameter = uri.getQueryParameter(str2);
                    if (!TextUtils.isEmpty(queryParameter) && !kotlin.jvm.internal.i.a(queryParameter, "null")) {
                        kotlin.jvm.internal.i.c(queryParameter);
                        linkedHashMap.put(str2, queryParameter);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public final void c(@Nullable View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "712363329")) {
            iSurgeon.surgeon$dispatch("712363329", new Object[]{this, view});
            return;
        }
        if (view == null) {
            return;
        }
        try {
            Object systemService = view.getContext().getSystemService("input_method");
            kotlin.jvm.internal.i.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            Result.constructor-impl(Boolean.valueOf(((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0)));
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public final void d(@Nullable View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1414518822")) {
            iSurgeon.surgeon$dispatch("1414518822", new Object[]{this, view});
        } else {
            if (view == null) {
                return;
            }
            try {
                Result.constructor-impl(Boolean.valueOf(view.post(new y(view, 1))));
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
        }
    }
}
