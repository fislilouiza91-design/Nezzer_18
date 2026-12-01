package sp;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.adapter.inject.ReactPreInjectServiceImpl;
import com.aliexpress.adc.cache.upr.UprManager;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.android.aeaicart.usecase.g;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nReactPageInjector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReactPageInjector.kt\ncom/aliexpress/adc/adapter/inject/preload/react/ReactPageInjector\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,96:1\n215#2,2:97\n*S KotlinDebug\n*F\n+ 1 ReactPageInjector.kt\ncom/aliexpress/adc/adapter/inject/preload/react/ReactPageInjector\n*L\n86#1:97,2\n*E\n"})
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ConcurrentHashMap<String, e.a> a = new ConcurrentHashMap<>();

    @NotNull
    public final e b = new e();

    public static final class a implements UprManager.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ ReactPreInjectServiceImpl.a a;
        public final /* synthetic */ d b;

        public a(ReactPreInjectServiceImpl.a aVar, d dVar) {
            this.a = aVar;
            this.b = dVar;
        }

        public static void a(ReactPreInjectServiceImpl.a aVar, d dVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-87399184")) {
                iSurgeon.surgeon$dispatch("-87399184", new Object[]{aVar, dVar});
                return;
            }
            i.f(dVar, "this$0");
            if (aVar.a()) {
                com.aliexpress.adc.cache.upr.config.c cVarB = aVar.b();
                String strA = cVarB.a();
                com.aliexpress.adc.utils.d.A("preload inject : " + strA);
                dVar.a.put(strA, dVar.b.a(cVarB, null));
            }
        }

        @Override // com.aliexpress.adc.cache.upr.UprManager.a
        public final void onComplete() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "549594029")) {
                iSurgeon.surgeon$dispatch("549594029", new Object[]{this});
            } else {
                TaskUtil.h(new g(this.a, this.b, 2), "preload");
            }
        }
    }

    public static void a(d dVar, com.aliexpress.adc.cache.upr.config.c cVar, rp.e eVar, ReactPreInjectServiceImpl.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "37951568")) {
            iSurgeon.surgeon$dispatch("37951568", new Object[]{dVar, cVar, eVar, bVar});
            return;
        }
        i.f(dVar, "this$0");
        i.f(eVar, "$jsServiceInfoBean");
        bVar.a(dVar.b.a(cVar, eVar));
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1419415215") ? ((Boolean) iSurgeon.surgeon$dispatch("-1419415215", new Object[]{this})).booleanValue() : AdcConfigManager.a.e("enable_react_preload", true);
    }

    public final int c() {
        int iF = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-113240579")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-113240579", new Object[]{this})).intValue();
        }
        Iterator<Map.Entry<String, e.a>> it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            iF += it.next().getValue().f();
        }
        return iF;
    }

    @NotNull
    public final e.a d(@NotNull com.aliexpress.adc.cache.upr.config.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-283448348")) {
            return (e.a) iSurgeon.surgeon$dispatch("-283448348", new Object[]{this, cVar});
        }
        i.f(cVar, "requestPage");
        String strA = cVar.a();
        ConcurrentHashMap<String, e.a> concurrentHashMap = this.a;
        e.a aVar = concurrentHashMap.get(strA);
        concurrentHashMap.remove(strA);
        if (concurrentHashMap.size() > 5) {
            concurrentHashMap.clear();
        }
        if (aVar != null) {
            return aVar;
        }
        e.a aVar2 = new e.a();
        aVar2.k(this.b.b(cVar));
        return aVar2;
    }

    public final void e(@NotNull final com.aliexpress.adc.cache.upr.config.c cVar, @NotNull final rp.e eVar, @NotNull final ReactPreInjectServiceImpl.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-632573618")) {
            iSurgeon.surgeon$dispatch("-632573618", new Object[]{this, cVar, eVar, bVar});
        } else {
            i.f(eVar, "jsServiceInfoBean");
            TaskUtil.l(new Runnable() { // from class: sp.c
                @Override // java.lang.Runnable
                public final void run() {
                    ReactPreInjectServiceImpl.b bVar2 = bVar;
                    d.a(this.a, cVar, eVar, bVar2);
                }
            });
        }
    }

    public final void f(@NotNull ReactPreInjectServiceImpl.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1559046857")) {
            iSurgeon.surgeon$dispatch("1559046857", new Object[]{this, aVar});
        } else {
            UprManager.a.c(new a(aVar, this));
        }
    }
}
