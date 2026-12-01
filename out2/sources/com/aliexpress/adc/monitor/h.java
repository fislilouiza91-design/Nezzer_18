package com.aliexpress.adc.monitor;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final h a = new h();

    @NotNull
    public static final HandlerThread b;

    @Nullable
    public static Handler c;

    static {
        HandlerThread handlerThread = new HandlerThread("AdcReportExecutor");
        b = handlerThread;
        try {
            handlerThread.start();
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void a(@NotNull b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "292362635")) {
            iSurgeon.surgeon$dispatch("292362635", new Object[]{this, bVar});
        } else {
            b().post(bVar);
        }
    }

    public final Handler b() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "156358406")) {
            return (Handler) iSurgeon.surgeon$dispatch("156358406", new Object[]{this});
        }
        Handler handler = c;
        if (handler != null) {
            return handler;
        }
        try {
            Looper looper = b.getLooper();
            if (looper == null) {
                return new Handler(Looper.getMainLooper());
            }
            Handler handler2 = new Handler(looper);
            c = handler2;
            obj = Result.constructor-impl(handler2);
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            Handler handler3 = (Handler) obj;
            return handler3 == null ? new Handler(Looper.getMainLooper()) : handler3;
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void c(@NotNull hs.c.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1635420818")) {
            iSurgeon.surgeon$dispatch("1635420818", new Object[]{this, aVar, 3500L});
            return;
        }
        b bVar = new b();
        bVar.a = aVar;
        b().postDelayed(bVar, 3500L);
    }
}
