package com.aliexpress.component.monitor.blockcanary;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Printer;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.monitor.blockcanary.LooperMonitor;
import com.facebook.appevents.ml.ModelManager;
import dd0.b;
import dd0.c;
import dd0.f;
import dd0.h;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class LooperMonitor implements Printer {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static boolean b;
    public static long c;
    public static long d;
    public static long e;
    public static long f;

    @Nullable
    public static Printer g;

    @Nullable
    public static String i;

    @NotNull
    public static final h k;

    @NotNull
    public static final f l;

    @Nullable
    public static HandlerThread m;

    @Nullable
    public static Handler n;

    @NotNull
    public static final LooperMonitor a = new LooperMonitor();

    @NotNull
    public static final Object h = new Object();

    @NotNull
    public static SamplerType j = SamplerType.JANK;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/component/monitor/blockcanary/LooperMonitor$SamplerType;", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;I)V", "APM", "JANK", "component-monitor_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum SamplerType {
        APM,
        JANK
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [dd0.f] */
    static {
        h hVar = new h();
        hVar.b = -1L;
        k = hVar;
        final int i2 = 0;
        l = new Runnable() { // from class: dd0.f
            @Override // java.lang.Runnable
            public final void run() {
                switch (i2) {
                    case 0:
                        LooperMonitor.a();
                        break;
                    default:
                        if (!dh1.a.b(ModelManager.class)) {
                            try {
                                wg1.e.a();
                            } catch (Throwable th) {
                                dh1.a.a(ModelManager.class, th);
                            }
                            break;
                        }
                        break;
                }
            }
        };
    }

    public static void a() {
        Handler handler;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1060833163")) {
            iSurgeon.surgeon$dispatch("1060833163", new Object[0]);
            return;
        }
        b.a aVar = b.a;
        boolean zH = aVar.a().h();
        LooperMonitor looperMonitor = a;
        if (zH) {
            if (aVar.a().a()) {
                looperMonitor.println("block msg: " + ((Object) i) + ", total cost: " + (d - c) + "ms, thread cost: " + (f - e) + "ms");
            }
            SamplerType samplerType = j;
            SamplerType samplerType2 = SamplerType.JANK;
            h hVar = k;
            if (samplerType != samplerType2 || aVar.a().d()) {
                hVar.a();
            } else {
                hVar.a();
            }
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "487242345")) {
            iSurgeon2.surgeon$dispatch("487242345", new Object[]{looperMonitor});
        } else {
            if (!aVar.a().b() || (handler = n) == null) {
                return;
            }
            handler.postAtTime(l, h, looperMonitor.b());
        }
    }

    public final long b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1699030432")) {
            return ((Long) iSurgeon.surgeon$dispatch("-1699030432", new Object[]{this})).longValue();
        }
        SamplerType samplerType = j;
        SamplerType samplerType2 = SamplerType.APM;
        b.a aVar = b.a;
        return SystemClock.uptimeMillis() + (samplerType == samplerType2 ? aVar.a().e() : aVar.a().f());
    }

    @NotNull
    public final SamplerType c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "657775506") ? (SamplerType) iSurgeon.surgeon$dispatch("657775506", new Object[]{this}) : j;
    }

    public final void d() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1623813448")) {
            iSurgeon.surgeon$dispatch("1623813448", new Object[]{this});
            return;
        }
        if (b.a.a().g()) {
            Printer printer = null;
            try {
                if (m == null) {
                    HandlerThread handlerThread = new HandlerThread("BlockHandlerThread");
                    handlerThread.start();
                    m = handlerThread;
                }
                HandlerThread handlerThread2 = m;
                n = new Handler(handlerThread2 == null ? null : handlerThread2.getLooper());
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                th2.printStackTrace();
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1625068243")) {
                printer = (Printer) iSurgeon2.surgeon$dispatch("1625068243", new Object[]{this});
            } else {
                Looper mainLooper = Looper.getMainLooper();
                try {
                    Field declaredField = Looper.class.getDeclaredField("mLogging");
                    declaredField.setAccessible(true);
                    Object obj2 = declaredField.get(mainLooper);
                    if (obj2 instanceof Printer) {
                        printer = (Printer) obj2;
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            g = printer;
            Looper.getMainLooper().setMessageLogging(this);
        }
    }

    public final void e(@NotNull c.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1508496505")) {
            iSurgeon.surgeon$dispatch("-1508496505", new Object[]{this, aVar});
        } else {
            k.c(aVar);
        }
    }

    public final void f(@NotNull SamplerType samplerType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1365365473")) {
            iSurgeon.surgeon$dispatch("1365365473", new Object[]{this, samplerType});
        } else {
            i.f(samplerType, "type");
            j = samplerType;
        }
    }

    @Override // android.util.Printer
    public final void println(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-778989715")) {
            iSurgeon.surgeon$dispatch("-778989715", new Object[]{this, str});
            return;
        }
        i.f(str, "msg");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        i = str;
        char cCharAt = str.charAt(0);
        Object obj = h;
        if (cCharAt == '>') {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "80074499")) {
                iSurgeon2.surgeon$dispatch("80074499", new Object[]{this, Long.valueOf(jCurrentTimeMillis), Long.valueOf(jCurrentThreadTimeMillis)});
            } else {
                b = true;
                c = jCurrentTimeMillis;
                e = jCurrentThreadTimeMillis;
                k.b();
                Handler handler = n;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(obj);
                }
                Handler handler2 = n;
                if (handler2 != null) {
                    handler2.postAtTime(l, obj, b());
                }
            }
        } else if (str.charAt(0) == '<') {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1152122927")) {
                iSurgeon3.surgeon$dispatch("-1152122927", new Object[]{this, Long.valueOf(jCurrentTimeMillis), Long.valueOf(jCurrentThreadTimeMillis)});
            } else if (b) {
                b = false;
                d = jCurrentTimeMillis;
                f = jCurrentThreadTimeMillis;
                Handler handler3 = n;
                if (handler3 != null) {
                    handler3.removeCallbacksAndMessages(obj);
                }
            }
        }
        Printer printer = g;
        if (printer == null) {
            return;
        }
        printer.println(str);
    }
}
