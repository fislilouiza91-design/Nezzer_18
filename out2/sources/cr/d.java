package cr;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nHomeLaunchScheduler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeLaunchScheduler.kt\ncom/aliexpress/adc/prefetch/HomeLaunchScheduler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,110:1\n1855#2,2:111\n*S KotlinDebug\n*F\n+ 1 HomeLaunchScheduler.kt\ncom/aliexpress/adc/prefetch/HomeLaunchScheduler\n*L\n83#1:111,2\n*E\n"})
public final class d implements com.aliexpress.service.eventcenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final d a = new d();

    @NotNull
    public static final CopyOnWriteArrayList<a> b = new CopyOnWriteArrayList<>();

    @NotNull
    public static final AtomicBoolean c = new AtomicBoolean(false);

    @NotNull
    public static final AtomicBoolean d = new AtomicBoolean(false);

    public interface a {
        void a(boolean z);
    }

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1414471283")) {
            iSurgeon.surgeon$dispatch("-1414471283", new Object[0]);
            return;
        }
        try {
            AtomicBoolean atomicBoolean = c;
            if (!atomicBoolean.get()) {
                atomicBoolean.set(true);
                a.c(false);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-914222683")) {
            iSurgeon.surgeon$dispatch("-914222683", new Object[]{this});
        } else if (d.compareAndSet(false, true)) {
            EventCenter.b().e(this, new EventType[]{EventType.build("home_event_ui_render_callback_delay_1000ms", SecExceptionCode.SEC_ERROR_ATLAS_ENC_DATA_FILE_MISMATCH)});
            EventCenter.b().e(this, new EventType[]{EventType.build("home_event_ui_interactive_no_delay", 100)});
            new Handler(Looper.getMainLooper()).postDelayed(new com.aliexpress.module.home.kr.tab.b(1), AdcConfigManager.a.f(2500, "prerender_delay_time"));
        }
    }

    public final void c(boolean z) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1262180913")) {
            iSurgeon.surgeon$dispatch("-1262180913", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        CopyOnWriteArrayList<a> copyOnWriteArrayList = b;
        Iterator<a> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            try {
                it.next().a(z);
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                com.aliexpress.adc.utils.d.k(th2);
            }
        }
        copyOnWriteArrayList.clear();
    }

    public final void d(@NotNull a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "289269274")) {
            iSurgeon.surgeon$dispatch("289269274", new Object[]{this, aVar});
            return;
        }
        if (c.get()) {
            aVar.a(true);
            return;
        }
        CopyOnWriteArrayList<a> copyOnWriteArrayList = b;
        if (copyOnWriteArrayList.contains(aVar)) {
            return;
        }
        copyOnWriteArrayList.add(aVar);
    }

    public void onEventHandler(@Nullable EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-756381324")) {
            iSurgeon.surgeon$dispatch("-756381324", new Object[]{this, eventBean});
            return;
        }
        boolean zEquals = "home_event_ui_render_callback_delay_1000ms".equals(eventBean != null ? eventBean.getEventName() : null);
        AtomicBoolean atomicBoolean = c;
        if (zEquals) {
            com.aliexpress.adc.utils.d.z("schedule home delay 1s");
            if (atomicBoolean.get()) {
                return;
            }
            atomicBoolean.set(true);
            c(true);
            return;
        }
        if ("home_event_ui_interactive_no_delay".equals(eventBean != null ? eventBean.getEventName() : null)) {
            com.aliexpress.adc.utils.d.z("schedule home no delay");
            if (atomicBoolean.get()) {
                return;
            }
            atomicBoolean.set(true);
            c(true);
        }
    }
}
