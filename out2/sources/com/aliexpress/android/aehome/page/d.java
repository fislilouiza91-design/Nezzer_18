package com.aliexpress.android.aehome.page;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.base.BaseHomeModule;
import com.aliexpress.android.aehome.modules.recommend.RecommendModule;
import com.aliexpress.android.aehome.modules.topBar.ui.TopBarModule;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final LinkedHashMap<String, kv1.a<BaseHomeModule>> a = new LinkedHashMap<>();

    @NotNull
    public final LinkedHashMap<String, BaseHomeModule> b = new LinkedHashMap<>();

    @Nullable
    public com.aliexpress.android.aehome.modules.base.c c;

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1309544067")) {
            iSurgeon.surgeon$dispatch("-1309544067", new Object[]{this});
            return;
        }
        LinkedHashMap<String, BaseHomeModule> linkedHashMap = this.b;
        Collection<BaseHomeModule> collectionValues = linkedHashMap.values();
        kotlin.jvm.internal.i.e(collectionValues, "modules.values");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((BaseHomeModule) it.next()).c();
        }
        linkedHashMap.clear();
        this.c = null;
    }

    public final BaseHomeModule b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-676264352")) {
            return (BaseHomeModule) iSurgeon.surgeon$dispatch("-676264352", new Object[]{this, str});
        }
        LinkedHashMap<String, BaseHomeModule> linkedHashMap = this.b;
        BaseHomeModule baseHomeModule = linkedHashMap.get(str);
        if (baseHomeModule != null) {
            return baseHomeModule;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1700596638")) {
            return (BaseHomeModule) iSurgeon2.surgeon$dispatch("-1700596638", new Object[]{this, str});
        }
        com.aliexpress.android.aehome.modules.base.c cVar = this.c;
        kv1.a<BaseHomeModule> aVar = this.a.get(str);
        if (cVar == null || aVar == null) {
            return null;
        }
        BaseHomeModule baseHomeModule2 = (BaseHomeModule) aVar.invoke();
        baseHomeModule2.b(cVar);
        linkedHashMap.put(str, baseHomeModule2);
        return baseHomeModule2;
    }

    @Nullable
    public final void c(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-453225170")) {
        } else {
            b(str);
        }
    }

    @Nullable
    public final <T extends BaseHomeModule> T d(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "170467274")) {
            return (T) iSurgeon.surgeon$dispatch("170467274", new Object[]{this, str});
        }
        BaseHomeModule baseHomeModule = this.b.get(str);
        if (baseHomeModule instanceof BaseHomeModule) {
            return (T) baseHomeModule;
        }
        return null;
    }

    public final void e(@NotNull sw.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1288093819")) {
            iSurgeon.surgeon$dispatch("1288093819", new Object[]{this, cVar});
            return;
        }
        kotlin.jvm.internal.i.f(cVar, "action");
        if (cVar instanceof sw.c.b) {
            sw.c.b bVar = (sw.c.b) cVar;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1374416225")) {
                iSurgeon2.surgeon$dispatch("1374416225", new Object[]{this, bVar});
                return;
            }
            for (Map.Entry<String, com.aliexpress.android.aehome.modules.base.b> entry : bVar.a().d().entrySet()) {
                String key = entry.getKey();
                com.aliexpress.android.aehome.modules.base.b value = entry.getValue();
                BaseHomeModule baseHomeModuleB = b(key);
                if (baseHomeModuleB != null) {
                    baseHomeModuleB.m(value);
                }
            }
            Iterator<Map.Entry<String, com.aliexpress.android.aehome.modules.base.a>> it = bVar.a().b().entrySet().iterator();
            while (it.hasNext()) {
                com.aliexpress.android.aehome.modules.base.a value2 = it.next().getValue();
                if (value2 instanceof com.aliexpress.android.aehome.modules.topBar.viewmodel.a) {
                    BaseHomeModule baseHomeModuleB2 = b("home.topBar");
                    TopBarModule topBarModule = baseHomeModuleB2 instanceof TopBarModule ? (TopBarModule) baseHomeModuleB2 : null;
                    if (topBarModule != null) {
                        topBarModule.C(((com.aliexpress.android.aehome.modules.topBar.viewmodel.a) value2).c());
                    }
                }
            }
            return;
        }
        if (cVar instanceof sw.c.e) {
            sw.c.e eVar = (sw.c.e) cVar;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "134577697")) {
                iSurgeon3.surgeon$dispatch("134577697", new Object[]{this, eVar});
                return;
            }
            for (Map.Entry<String, com.aliexpress.android.aehome.modules.base.b> entry2 : eVar.a().d().entrySet()) {
                String key2 = entry2.getKey();
                com.aliexpress.android.aehome.modules.base.b value3 = entry2.getValue();
                BaseHomeModule baseHomeModuleB3 = b(key2);
                if (baseHomeModuleB3 != null) {
                    baseHomeModuleB3.m(value3);
                }
            }
            return;
        }
        if (cVar instanceof sw.c.a) {
            sw.c.a aVar = (sw.c.a) cVar;
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-840743935")) {
                iSurgeon4.surgeon$dispatch("-840743935", new Object[]{this, aVar});
                return;
            }
            for (Map.Entry<String, com.aliexpress.android.aehome.modules.base.b> entry3 : aVar.a().d().entrySet()) {
                String key3 = entry3.getKey();
                com.aliexpress.android.aehome.modules.base.b value4 = entry3.getValue();
                BaseHomeModule baseHomeModuleB4 = b(key3);
                if (baseHomeModuleB4 != null) {
                    baseHomeModuleB4.m(value4);
                }
            }
            return;
        }
        if (cVar instanceof sw.c.C0202c) {
            return;
        }
        if (cVar instanceof sw.c.f) {
            sw.c.f fVar = (sw.c.f) cVar;
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-1875991509")) {
                iSurgeon5.surgeon$dispatch("-1875991509", new Object[]{this, fVar});
                return;
            }
            BaseHomeModule baseHomeModuleB5 = b("home.recommend");
            if (baseHomeModuleB5 == null) {
                return;
            }
            baseHomeModuleB5.m(e.a(fVar));
            return;
        }
        if (!(cVar instanceof sw.c.d)) {
            cVar.equals(sw.c.g.a);
            return;
        }
        sw.c.d dVar = (sw.c.d) cVar;
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "1761934115")) {
            iSurgeon6.surgeon$dispatch("1761934115", new Object[]{this, dVar});
            return;
        }
        RecommendModule recommendModule = (RecommendModule) d("home.recommend");
        if (recommendModule == null) {
            return;
        }
        recommendModule.u(dVar.c(), dVar.a(), dVar.b(), dVar.d());
    }

    public final void f(@NotNull com.aliexpress.android.aehome.modules.base.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2133333575")) {
            iSurgeon.surgeon$dispatch("-2133333575", new Object[]{this, cVar});
        } else {
            this.c = cVar;
        }
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-29988008")) {
            iSurgeon.surgeon$dispatch("-29988008", new Object[]{this});
            return;
        }
        Collection<BaseHomeModule> collectionValues = this.b.values();
        kotlin.jvm.internal.i.e(collectionValues, "modules.values");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((BaseHomeModule) it.next()).f();
        }
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-405582737")) {
            iSurgeon.surgeon$dispatch("-405582737", new Object[]{this});
            return;
        }
        Collection<BaseHomeModule> collectionValues = this.b.values();
        kotlin.jvm.internal.i.e(collectionValues, "modules.values");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((BaseHomeModule) it.next()).j();
        }
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1959623544")) {
            iSurgeon.surgeon$dispatch("1959623544", new Object[]{this});
            return;
        }
        Collection<BaseHomeModule> collectionValues = this.b.values();
        kotlin.jvm.internal.i.e(collectionValues, "modules.values");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((BaseHomeModule) it.next()).l();
        }
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1173900173")) {
            iSurgeon.surgeon$dispatch("-1173900173", new Object[]{this});
            return;
        }
        Collection<BaseHomeModule> collectionValues = this.b.values();
        kotlin.jvm.internal.i.e(collectionValues, "modules.values");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((BaseHomeModule) it.next()).p();
        }
    }

    public final void k(@NotNull String str, @NotNull kv1.a<? extends BaseHomeModule> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1407656622")) {
            iSurgeon.surgeon$dispatch("-1407656622", new Object[]{this, str, aVar});
        } else {
            kotlin.jvm.internal.i.f(aVar, "factory");
            this.a.put(str, aVar);
        }
    }
}
