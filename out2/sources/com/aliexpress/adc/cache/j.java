package com.aliexpress.adc.cache;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.TaskUtil;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final j a = new j();

    @NotNull
    public static final HandlerThread b;

    @Nullable
    public static Handler c;

    public static final class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Runnable a;

        public a(@NotNull Runnable runnable) {
            this.a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1813068013")) {
                iSurgeon.surgeon$dispatch("-1813068013", new Object[]{this});
                return;
            }
            try {
                this.a.run();
                obj = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                com.aliexpress.adc.utils.d.h("ResourceSaveHandler error: " + th2);
            }
        }
    }

    static {
        HandlerThread handlerThread = new HandlerThread("ResourceCache");
        b = handlerThread;
        try {
            handlerThread.start();
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final Handler a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1512412116")) {
            return (Handler) iSurgeon.surgeon$dispatch("-1512412116", new Object[]{this});
        }
        Handler handler = c;
        if (handler != null) {
            return handler;
        }
        try {
            Looper looper = b.getLooper();
            if (looper == null) {
                return null;
            }
            Handler handler2 = new Handler(looper);
            c = handler2;
            return handler2;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void b(long j, @NotNull Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1925517789")) {
            iSurgeon.surgeon$dispatch("1925517789", new Object[]{this, runnable, Long.valueOf(j)});
            return;
        }
        Handler handlerA = a();
        if (handlerA != null) {
            handlerA.postDelayed(new a(runnable), j);
        } else {
            TaskUtil.h(runnable, "resource-save");
        }
    }

    public final void c(@NotNull Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1323360825")) {
            iSurgeon.surgeon$dispatch("-1323360825", new Object[]{this, runnable});
            return;
        }
        Handler handlerA = a();
        if (handlerA != null) {
            handlerA.post(new a(runnable));
        } else {
            TaskUtil.h(runnable, "resource-save");
        }
    }
}
