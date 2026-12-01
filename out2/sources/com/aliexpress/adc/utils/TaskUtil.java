package com.aliexpress.adc.utils;

import aa0.u0;
import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.adc.ui.impl.page.AdcPageFragment;
import com.aliexpress.module.cart.anc.biz.ANCCartFragment;
import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import com.aliexpress.module.home.kr.tab.KRHomeViewPagerFragment;
import kotlin.jvm.JvmStatic;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.b1;
import kotlinx.coroutines.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class TaskUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final TaskUtil a = new TaskUtil();

    @NotNull
    public static final Handler b = new Handler(Looper.getMainLooper());

    @NotNull
    public static final kotlin.e c = kotlin.f.b(new kv1.a<com.aliexpress.adc.bridge.thread.b>() { // from class: com.aliexpress.adc.utils.TaskUtil$ioExecutor$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final com.aliexpress.adc.bridge.thread.b m50invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-144151344") ? (com.aliexpress.adc.bridge.thread.b) iSurgeon.surgeon$dispatch("-144151344", new Object[]{this}) : new com.aliexpress.adc.bridge.thread.b();
        }
    });

    public static final class a<T> implements d61.f.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ AdcSafeTask a;

        public a(AdcSafeTask adcSafeTask) {
            this.a = adcSafeTask;
        }

        public final Object run(d61.f.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1070651031")) {
                return (Void) iSurgeon.surgeon$dispatch("1070651031", new Object[]{this, bVar});
            }
            this.a.run();
            return null;
        }
    }

    public static final class b extends com.aliexpress.adc.monitor.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ AdcSafeTask b;

        public b(AdcSafeTask adcSafeTask) {
            this.b = adcSafeTask;
        }

        @Override // com.aliexpress.adc.monitor.b
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1679470591")) {
                iSurgeon.surgeon$dispatch("-1679470591", new Object[]{this});
            } else {
                this.b.run();
            }
        }
    }

    public static void a(AdcSafeTask adcSafeTask) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "212987740")) {
            iSurgeon.surgeon$dispatch("212987740", new Object[]{adcSafeTask});
        } else {
            adcSafeTask.run();
        }
    }

    public static void b(AdcSafeTask adcSafeTask) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1007730738")) {
            iSurgeon.surgeon$dispatch("1007730738", new Object[]{adcSafeTask});
        } else {
            adcSafeTask.run();
        }
    }

    public static final com.aliexpress.adc.bridge.thread.b c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2069172582") ? (com.aliexpress.adc.bridge.thread.b) iSurgeon.surgeon$dispatch("-2069172582", new Object[]{a}) : (com.aliexpress.adc.bridge.thread.b) c.getValue();
    }

    @JvmStatic
    public static final void f(@NotNull Runnable runnable, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1324125293")) {
            iSurgeon.surgeon$dispatch("-1324125293", new Object[]{runnable, str});
            return;
        }
        TaskUtil taskUtil = a;
        AdcSafeTask adcSafeTask = new AdcSafeTask(runnable, taskUtil.e(str), false, null);
        if (taskUtil.d()) {
            com.aliexpress.adc.bridge.thread.d.a.b(adcSafeTask);
        } else {
            d61.e.b().b(new a(adcSafeTask));
        }
    }

    @JvmStatic
    public static final void h(@NotNull Runnable runnable, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "302227822")) {
            iSurgeon.surgeon$dispatch("302227822", new Object[]{runnable, str});
            return;
        }
        kotlin.jvm.internal.i.f(runnable, "runnable");
        kotlin.jvm.internal.i.f(str, "tag");
        TaskUtil taskUtil = a;
        AdcSafeTask adcSafeTask = new AdcSafeTask(runnable, taskUtil.e(str), false, null);
        if (taskUtil.d()) {
            com.aliexpress.adc.bridge.thread.d.a.c(adcSafeTask);
        } else {
            ((com.alibaba.arch.e) hh0.a.d.a()).b.execute(adcSafeTask);
        }
    }

    @JvmStatic
    public static final void j(@NotNull Runnable runnable, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1448582199")) {
            iSurgeon.surgeon$dispatch("1448582199", new Object[]{runnable, str});
        } else {
            com.aliexpress.adc.monitor.h.a.a(new b(new AdcSafeTask(runnable, str, false, null)));
        }
    }

    @JvmStatic
    public static final void l(@NotNull Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2047343320")) {
            iSurgeon.surgeon$dispatch("2047343320", new Object[]{runnable});
        } else {
            m(runnable, b, null);
        }
    }

    @JvmStatic
    public static final void m(@NotNull Runnable runnable, @Nullable Handler handler, @Nullable String str) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-697743918")) {
            iSurgeon.surgeon$dispatch("-697743918", new Object[]{runnable, handler, str});
            return;
        }
        if (str == null || TextUtils.isEmpty(str)) {
            str = "runOnMainThread";
        }
        AdcSafeTask adcSafeTask = new AdcSafeTask(runnable, str, true, null);
        if (kotlin.jvm.internal.i.a(Looper.getMainLooper(), Looper.myLooper())) {
            adcSafeTask.run();
            return;
        }
        if (handler == null) {
            handler = b;
        }
        handler.postAtFrontOfQueue(new t(adcSafeTask, i));
    }

    @JvmStatic
    public static final void n(@Nullable String str, @NotNull Runnable runnable, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "172286434")) {
            iSurgeon.surgeon$dispatch("172286434", new Object[]{str, runnable, Long.valueOf(j)});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = "TaskUtil";
        }
        new Handler(Looper.getMainLooper()).postDelayed(new AdcSafeTask(runnable, str, true, null), j);
    }

    @JvmStatic
    public static final void o(@NotNull u0 u0Var, @Nullable Handler handler, @NotNull AdcPageFragment.d dVar) {
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1848713011")) {
            iSurgeon.surgeon$dispatch("-1848713011", new Object[]{u0Var, handler, "pageLoad", dVar});
            return;
        }
        final AdcSafeTask adcSafeTask = new AdcSafeTask(u0Var, TextUtils.isEmpty("pageLoad") ? "runOnMainThread" : "pageLoad", true, dVar);
        if (kotlin.jvm.internal.i.a(Looper.getMainLooper(), Looper.myLooper())) {
            adcSafeTask.run();
            return;
        }
        if (handler == null) {
            handler = b;
        }
        handler.postAtFrontOfQueue(new Runnable() { // from class: com.aliexpress.adc.utils.u
            @Override // java.lang.Runnable
            public final void run() {
                switch (i) {
                    case 0:
                        TaskUtil.a((AdcSafeTask) adcSafeTask);
                        break;
                    case 1:
                        ANCCartFragment.N2((ANCCartFragment) adcSafeTask);
                        break;
                    case 2:
                        MMYYInputEditText.focusDownRunnable.2.a((MMYYInputEditText) adcSafeTask);
                        break;
                    case 3:
                        KRHomeViewPagerFragment.I2((KRHomeViewPagerFragment) adcSafeTask);
                        break;
                    case 4:
                        tq0.g.b((Activity) adcSafeTask);
                        break;
                    default:
                        ((com.google.firebase.installations.a) adcSafeTask).c();
                        break;
                }
            }
        });
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-33118203") ? ((Boolean) iSurgeon.surgeon$dispatch("-33118203", new Object[]{this})).booleanValue() : AdcConfigManager.a.e("enable_new_thread_pool", true);
    }

    public final String e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1206597215")) {
            return (String) iSurgeon.surgeon$dispatch("-1206597215", new Object[]{this, str});
        }
        return (kotlin.jvm.internal.i.a(str, "manifest#update") || kotlin.jvm.internal.i.a(str, ManifestProperty.FetchType.DEFAULT)) ? kotlin.b.b(new Throwable()).concat("\n") : str;
    }

    public final void g(@NotNull Runnable runnable, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1282390715")) {
            iSurgeon.surgeon$dispatch("1282390715", new Object[]{this, runnable, str});
            return;
        }
        kotlin.jvm.internal.i.f(str, "tag");
        if (kotlin.jvm.internal.i.a(Looper.getMainLooper(), Looper.myLooper())) {
            h(runnable, str);
        } else {
            new AdcSafeTask(runnable, str, false, null).run();
        }
    }

    public final void i(@NotNull Runnable runnable, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-929508679")) {
            iSurgeon.surgeon$dispatch("-929508679", new Object[]{this, runnable, str});
            return;
        }
        AdcSafeTask adcSafeTask = new AdcSafeTask(runnable, str.concat("Coroutine"), false, null);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1912577665") ? ((Boolean) iSurgeon2.surgeon$dispatch("1912577665", new Object[]{this})).booleanValue() : AdcConfigManager.a.e("enable_use_io_opt", false)) {
            kotlinx.coroutines.f.a(b1.a, (z) null, (CoroutineStart) null, new TaskUtil$runIOTask$1(adcSafeTask, null), 3);
        } else {
            h(runnable, str);
        }
    }
}
