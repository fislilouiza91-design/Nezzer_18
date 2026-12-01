package com.aliexpress.module.global.payment.wallet.utils;

import android.content.Context;
import android.os.IBinder;
import android.view.inputmethod.InputMethodManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import kotlin.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f31071a = new b();

    public final void a(@NotNull Context context, @NotNull IBinder iBinder) {
        Object objM197constructorimpl;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1355016577")) {
            ((Boolean) iSurgeon.surgeon$dispatch("1355016577", new Object[]{this, context, iBinder})).getClass();
            return;
        }
        try {
            Object systemService = context.getSystemService("input_method");
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            objM197constructorimpl = Result.m197constructorimpl(Boolean.valueOf(inputMethodManager != null ? inputMethodManager.hideSoftInputFromWindow(iBinder, 0) : false));
        } catch (Throwable th2) {
            objM197constructorimpl = Result.m197constructorimpl(g.a(th2));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m203isFailureimpl(objM197constructorimpl)) {
            objM197constructorimpl = bool;
        }
        ((Boolean) objM197constructorimpl).getClass();
    }
}
