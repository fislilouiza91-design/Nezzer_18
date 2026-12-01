package com.aliexpress.component.monitor;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.j0;
import androidx.lifecycle.w;
import cd0.e;
import cd0.j;
import com.aidc.immortal.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.api.PerformanceApi;
import com.aliexpress.android.aesearch.category.module.categorynav.d;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.service.utils.l;
import com.taobao.monitor.impl.util.ProcessUtils;
import com.taobao.monitor.impl.util.TimeUtils;
import com.taobao.monitor.logger.IDataLogger;
import d61.f;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.io.b;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/aliexpress/component/monitor/PLogger;", "Lcom/taobao/monitor/logger/IDataLogger;", "Landroidx/lifecycle/w;", "Lcom/aliexpress/service/utils/l$a;", "<init>", "()V", "Lkotlin/l;", "onMoveToBackground", "component-monitor_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PLogger implements IDataLogger, w, l.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final PLogger a;

    @NotNull
    public static final AtomicReference<List<String>> b;

    static {
        PLogger pLogger = new PLogger();
        a = pLogger;
        AtomicReference<List<String>> atomicReference = new AtomicReference<>(d.b());
        b = atomicReference;
        List<String> list = atomicReference.get();
        if (list != null) {
            list.add("\n# Launch Session: " + pLogger.j() + '\n');
        }
        if (pLogger.k()) {
            new Handler(Looper.getMainLooper()).post(new e(0));
        }
    }

    private PLogger() {
    }

    public static void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-424279404")) {
            iSurgeon.surgeon$dispatch("-424279404", new Object[0]);
        } else {
            j0.i.f.a(a);
        }
    }

    public static kotlin.l h(List list, f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-669070983")) {
            return (kotlin.l) iSurgeon.surgeon$dispatch("-669070983", new Object[]{list, eVar});
        }
        BaseInitApplication baseInitApplication = a.a;
        if (baseInitApplication != null) {
            try {
                File file = new File(baseInitApplication.getExternalFilesDir(PerformanceApi.NAME), "PerfLog.txt");
                if (file.length() <= 1048576 || file.delete()) {
                    file.getAbsolutePath();
                    file.length();
                    FileOutputStream fileOutputStreamL = a.l(file);
                    try {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            String str = (String) it.next();
                            Charset charset = kotlin.text.d.b;
                            if (str == null) {
                                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                            }
                            byte[] bytes = str.getBytes(charset);
                            i.e(bytes, "(this as java.lang.String).getBytes(charset)");
                            fileOutputStreamL.write(bytes);
                        }
                        kotlin.l lVar = kotlin.l.a;
                        b.a(fileOutputStreamL, (Throwable) null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            b.a(fileOutputStreamL, th);
                            throw th2;
                        }
                    }
                }
            } catch (Exception e) {
                i.l(e, "onSaveToFile");
            }
        }
        return kotlin.l.a;
    }

    public final void a(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-192828882")) {
            iSurgeon.surgeon$dispatch("-192828882", new Object[]{this, str, str2, str3});
            return;
        }
        log(str, ((Object) str) + ": prefix: " + ((Object) str2) + "; json: " + ((Object) str3), new Object[0]);
    }

    public final void b(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1519296401")) {
            iSurgeon.surgeon$dispatch("-1519296401", new Object[]{this, str, str2});
            return;
        }
        log(str, ((Object) str) + ": " + ((Object) str2), new Object[0]);
    }

    public final void c(@Nullable String str, @Nullable String str2, @Nullable Throwable th, @NotNull Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "323100011")) {
            iSurgeon.surgeon$dispatch("323100011", new Object[]{this, str, str2, th, objArr});
        } else {
            i.f(objArr, "p3");
        }
    }

    public final void d(@Nullable String str, @Nullable String str2, @NotNull Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-110810833")) {
            iSurgeon.surgeon$dispatch("-110810833", new Object[]{this, str, str2, objArr});
        } else {
            i.f(objArr, "p2");
        }
    }

    public final void e(@Nullable String str, @Nullable String str2, @NotNull Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "169539056")) {
            iSurgeon.surgeon$dispatch("169539056", new Object[]{this, str, str2, objArr});
        } else {
            i.f(objArr, "p2");
        }
    }

    public final void f(@Nullable String str, @Nullable Throwable th, @NotNull Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "130790323")) {
            iSurgeon.surgeon$dispatch("130790323", new Object[]{this, str, th, objArr});
        } else {
            i.f(objArr, "p2");
        }
    }

    public final void i(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1760441912")) {
            iSurgeon.surgeon$dispatch("1760441912", new Object[]{this, list});
        } else {
            if (list.isEmpty()) {
                return;
            }
            d61.e.b().b(new cd0.f(list));
        }
    }

    public final long j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "291864176")) {
            return ((Long) iSurgeon.surgeon$dispatch("291864176", new Object[]{this})).longValue();
        }
        if (Build.VERSION.SDK_INT >= 24) {
            return Process.getStartUptimeMillis();
        }
        long processStartSystemTime = ProcessUtils.getProcessStartSystemTime();
        return processStartSystemTime != -1 ? TimeUtils.currentTimeMillis() - (System.currentTimeMillis() - processStartSystemTime) : TimeUtils.currentTimeMillis() - Process.getElapsedCpuTime();
    }

    public final boolean k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1649959775") ? ((Boolean) iSurgeon.surgeon$dispatch("1649959775", new Object[]{this})).booleanValue() : j.a.a();
    }

    public final FileOutputStream l(File file) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-566966144")) {
            return (FileOutputStream) iSurgeon.surgeon$dispatch("-566966144", new Object[]{this, file, Boolean.TRUE});
        }
        if (!file.exists()) {
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                throw new IOException("File '" + file + "' could not be created");
            }
        } else {
            if (file.isDirectory()) {
                throw new IOException("File '" + file + "' exists but is a directory");
            }
            if (!file.canWrite()) {
                throw new IOException("File '" + file + "' cannot be written to");
            }
        }
        return new FileOutputStream(file, true);
    }

    public final void log(@Nullable String str, @Nullable String str2, @NotNull Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "6532943")) {
            iSurgeon.surgeon$dispatch("6532943", new Object[]{this, str, str2, objArr});
        }
        i.f(objArr, "objects");
        if (k() && str != null) {
            int iHashCode = str.hashCode();
            PLogger pLogger = a;
            switch (iHashCode) {
                case -1662335451:
                    str.equals("ApplicationLowMemory");
                    break;
                case -576362441:
                    if (str.equals("TBRestSender")) {
                        pLogger.m(objArr);
                        break;
                    }
                    break;
                case -160309761:
                    if (str.equals("Route.TimeTracer")) {
                        pLogger.m(objArr);
                        break;
                    }
                    break;
                case 3292:
                    str.equals("gc");
                    break;
                case 83514081:
                    if (str.equals("AbstractDataCollector")) {
                        pLogger.m(objArr);
                        break;
                    }
                    break;
                case 362807002:
                    str.equals("FragmentLifecycle");
                    break;
                case 2083611867:
                    str.equals("ActivityLifeCycle");
                    break;
            }
        }
    }

    public final void m(Object[] objArr) {
        String strA;
        List<String> andSet;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1572070556")) {
            iSurgeon.surgeon$dispatch("1572070556", new Object[]{this, objArr});
            return;
        }
        PLogger pLogger = a;
        pLogger.getClass();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-251727851")) {
            strA = (String) iSurgeon2.surgeon$dispatch("-251727851", new Object[]{pLogger, objArr});
        } else {
            StringBuilder sb = new StringBuilder(String.valueOf(System.currentTimeMillis()));
            int length = objArr.length;
            int i = 0;
            while (i < length) {
                Object obj = objArr[i];
                i++;
                if (obj != null) {
                    sb.append("->");
                    sb.append(obj.toString());
                }
            }
            strA = gk.b.a(sb, "\n", "builder.toString()");
        }
        AtomicReference<List<String>> atomicReference = b;
        List<String> list = atomicReference.get();
        if (list != null) {
            list.add(strA);
        }
        List<String> list2 = atomicReference.get();
        if ((list2 != null ? list2.size() : 0) <= 200 || (andSet = atomicReference.getAndSet(Collections.synchronizedList(new ArrayList()))) == null) {
            return;
        }
        pLogger.i(andSet);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onMoveToBackground() {
        List<String> andSet;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-230591009")) {
            iSurgeon.surgeon$dispatch("-230591009", new Object[]{this});
            return;
        }
        if (k()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1917191134")) {
                iSurgeon2.surgeon$dispatch("-1917191134", new Object[]{this});
            } else if (k() && (andSet = b.getAndSet(new ArrayList())) != null) {
                a.i(andSet);
            }
        }
    }

    public final void v(@Nullable String str, @Nullable String str2, @NotNull Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "640519873")) {
            iSurgeon.surgeon$dispatch("640519873", new Object[]{this, str, str2, objArr});
        } else {
            i.f(objArr, "p2");
        }
    }

    public final void w(@Nullable String str, @Nullable String str2, @NotNull Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "920869762")) {
            iSurgeon.surgeon$dispatch("920869762", new Object[]{this, str, str2, objArr});
            return;
        }
        i.f(objArr, "obj");
        log(str, ((Object) str) + ": " + ((Object) str2), new Object[0]);
    }

    public final void d(@Nullable String str, @Nullable String str2, @Nullable Throwable th, @NotNull Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2015687613")) {
            iSurgeon.surgeon$dispatch("2015687613", new Object[]{this, str, str2, th, objArr});
        } else {
            i.f(objArr, "p3");
        }
    }

    public final void e(@Nullable String str, @Nullable String str2, @Nullable Throwable th, @NotNull Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "894351244")) {
            iSurgeon.surgeon$dispatch("894351244", new Object[]{this, str, str2, th, objArr});
        } else {
            i.f(objArr, "p3");
        }
    }

    public final void i(@Nullable String str, @Nullable String str2, @NotNull Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1290938612")) {
            iSurgeon.surgeon$dispatch("1290938612", new Object[]{this, str, str2, objArr});
            return;
        }
        i.f(objArr, "objs");
        log(str, ((Object) str) + ": " + ((Object) str2), new Object[0]);
    }
}
