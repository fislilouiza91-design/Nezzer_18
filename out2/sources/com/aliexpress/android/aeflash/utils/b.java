package com.aliexpress.android.aeflash.utils;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.AESreFlash;
import kotlin.Result;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final Handler a = new Handler(Looper.getMainLooper());

    public static void a(kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1762238266")) {
            iSurgeon.surgeon$dispatch("1762238266", new Object[]{aVar});
        } else {
            kotlin.jvm.internal.i.f(aVar, "$function");
            aVar.invoke();
        }
    }

    @NotNull
    public static final Handler b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-439173881") ? (Handler) iSurgeon.surgeon$dispatch("-439173881", new Object[0]) : a;
    }

    public static final void c(@NotNull kv1.a<l> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1127958629")) {
            iSurgeon.surgeon$dispatch("-1127958629", new Object[]{aVar});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, "function");
        boolean zE = AESreFlash.f.a().e();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-259717137")) {
            iSurgeon2.surgeon$dispatch("-259717137", new Object[]{Boolean.valueOf(zE), aVar});
        } else if (zE) {
            aVar.invoke();
        }
    }

    public static final void d(@NotNull kv1.a<l> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-138545745")) {
            iSurgeon.surgeon$dispatch("-138545745", new Object[]{aVar});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, "function");
        if (kotlin.jvm.internal.i.a(Looper.myLooper(), Looper.getMainLooper())) {
            aVar.invoke();
        } else {
            a.post(new com.alibaba.global.payment.ui.viewmodel.l(aVar, 1));
        }
    }

    @Nullable
    public static final Bitmap e(@NotNull Drawable drawable) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1468501330")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("1468501330", new Object[]{drawable});
        }
        kotlin.jvm.internal.i.f(drawable, "<this>");
        try {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth != 0 && intrinsicHeight != 0) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
                drawable.draw(canvas);
                obj = Result.constructor-impl(bitmapCreateBitmap);
                return (Bitmap) (Result.isFailure-impl(obj) ? null : obj);
            }
            return null;
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
