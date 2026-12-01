package rp;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.adapter.inject.RaxPreInjectServiceImpl;
import com.aliexpress.adc.cache.upr.UprManager;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.utils.TaskUtil;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nUprPageInjector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UprPageInjector.kt\ncom/aliexpress/adc/adapter/inject/preload/UprPageInjector\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,110:1\n215#2,2:111\n*S KotlinDebug\n*F\n+ 1 UprPageInjector.kt\ncom/aliexpress/adc/adapter/inject/preload/UprPageInjector\n*L\n41#1:111,2\n*E\n"})
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ConcurrentHashMap<String, k.a> a = new ConcurrentHashMap<>();

    @NotNull
    public final k b = new k();

    public static final class a implements UprManager.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ RaxPreInjectServiceImpl.a a;
        public final /* synthetic */ j b;

        public a(RaxPreInjectServiceImpl.a aVar, j jVar) {
            this.a = aVar;
            this.b = jVar;
        }

        public static void a(RaxPreInjectServiceImpl.a aVar, j jVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2056582839")) {
                iSurgeon.surgeon$dispatch("2056582839", new Object[]{aVar, jVar});
                return;
            }
            kotlin.jvm.internal.i.f(jVar, "this$0");
            if (aVar.a()) {
                com.aliexpress.adc.cache.upr.config.c cVarB = aVar.b();
                String strA = cVarB.a();
                com.aliexpress.adc.utils.d.A("preload inject : " + strA);
                jVar.a.put(strA, jVar.b.a(cVarB, null));
            }
        }

        @Override // com.aliexpress.adc.cache.upr.UprManager.a
        public final void onComplete() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1037772070")) {
                iSurgeon.surgeon$dispatch("1037772070", new Object[]{this});
            } else {
                TaskUtil.h(new com.aliexpress.android.aeaicart.ui.f(this.a, this.b, 2), "inject");
            }
        }
    }

    public static void a(j jVar, com.aliexpress.adc.cache.upr.config.c cVar, e eVar, RaxPreInjectServiceImpl.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "317329272")) {
            iSurgeon.surgeon$dispatch("317329272", new Object[]{jVar, cVar, eVar, bVar});
            return;
        }
        kotlin.jvm.internal.i.f(jVar, "this$0");
        kotlin.jvm.internal.i.f(eVar, "$jsServiceInfoBean");
        bVar.a(jVar.b.a(cVar, eVar));
    }

    public final boolean b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1311984322")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1311984322", new Object[]{this, str})).booleanValue();
        }
        kotlin.jvm.internal.i.f(str, "manifestPresetKey");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1561380803")) {
            return ((Boolean) iSurgeon2.surgeon$dispatch("-1561380803", new Object[]{this, str})).booleanValue();
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon3, "2049749079") ? ((Boolean) iSurgeon3.surgeon$dispatch("2049749079", new Object[]{this})).booleanValue() : AdcConfigManager.a.e("enable_UPR_preload", true);
    }

    public final int c() {
        int iE = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1473601418")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1473601418", new Object[]{this})).intValue();
        }
        Iterator<Map.Entry<String, k.a>> it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            iE += it.next().getValue().e();
        }
        return iE;
    }

    @NotNull
    public final k.a d(@NotNull com.aliexpress.adc.cache.upr.config.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1741194395")) {
            return (k.a) iSurgeon.surgeon$dispatch("1741194395", new Object[]{this, cVar});
        }
        kotlin.jvm.internal.i.f(cVar, "requestPage");
        String strA = cVar.a();
        ConcurrentHashMap<String, k.a> concurrentHashMap = this.a;
        k.a aVar = concurrentHashMap.get(strA);
        concurrentHashMap.remove(strA);
        if (concurrentHashMap.size() > 5) {
            concurrentHashMap.clear();
        }
        if (aVar != null) {
            return aVar;
        }
        k.a aVar2 = new k.a();
        aVar2.j(this.b.b(cVar));
        return aVar2;
    }

    public final void e(@NotNull final com.aliexpress.adc.cache.upr.config.c cVar, @NotNull final e eVar, @NotNull final RaxPreInjectServiceImpl.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1732032899")) {
            iSurgeon.surgeon$dispatch("-1732032899", new Object[]{this, cVar, eVar, bVar});
        } else {
            kotlin.jvm.internal.i.f(eVar, "jsServiceInfoBean");
            TaskUtil.l(new Runnable() { // from class: rp.i
                @Override // java.lang.Runnable
                public final void run() {
                    RaxPreInjectServiceImpl.b bVar2 = bVar;
                    j.a(this.a, cVar, eVar, bVar2);
                }
            });
        }
    }

    public final void f(@NotNull RaxPreInjectServiceImpl.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-106620070")) {
            iSurgeon.surgeon$dispatch("-106620070", new Object[]{this, aVar});
        } else {
            UprManager.a.c(new a(aVar, this));
        }
    }
}
