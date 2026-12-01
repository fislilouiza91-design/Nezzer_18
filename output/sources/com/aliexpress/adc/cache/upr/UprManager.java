package com.aliexpress.adc.cache.upr;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.cache.h;
import com.aliexpress.adc.cache.upr.config.UprPageInfoFetcherV2;
import com.aliexpress.adc.cache.upr.config.b;
import com.aliexpress.adc.manifest.provider.c;
import com.aliexpress.adc.utils.TaskUtil;
import gq.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.y;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nUprManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UprManager.kt\ncom/aliexpress/adc/cache/upr/UprManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,144:1\n1855#2,2:145\n1855#2:147\n1855#2,2:148\n1856#2:150\n*S KotlinDebug\n*F\n+ 1 UprManager.kt\ncom/aliexpress/adc/cache/upr/UprManager\n*L\n91#1:145,2\n132#1:147\n134#1:148,2\n132#1:150\n*E\n"})
public final class UprManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final UprManager f15452a = new UprManager();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final e f15453b = f.b(new kv1.a<h>() { // from class: com.aliexpress.adc.cache.upr.UprManager$mResourceCache$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kv1.a
        @NotNull
        public final h invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "724276016") ? (h) iSurgeon.surgeon$dispatch("724276016", new Object[]{this}) : new h("adc_upr_cache", 157286400L);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final e f15454c = f.b(new kv1.a<gq.a>() { // from class: com.aliexpress.adc.cache.upr.UprManager$uprDownloadManager$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kv1.a
        @NotNull
        public final a invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "19565873") ? (a) iSurgeon.surgeon$dispatch("19565873", new Object[]{this}) : new a(UprManager.f15452a.g());
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final CopyOnWriteArrayList<a> f15455d = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final AtomicBoolean f15456e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final e f15457f = f.b(new kv1.a<UprPageInfoFetcherV2>() { // from class: com.aliexpress.adc.cache.upr.UprManager$mCurrentUprPageConfig$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kv1.a
        @NotNull
        public final UprPageInfoFetcherV2 invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "542020828") ? (UprPageInfoFetcherV2) iSurgeon.surgeon$dispatch("542020828", new Object[]{this}) : new UprPageInfoFetcherV2(UprManager.f15452a.j());
        }
    });

    public interface a {
        void onComplete();
    }

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1150586504")) {
            iSurgeon.surgeon$dispatch("-1150586504", new Object[0]);
        } else {
            f15452a.j().g();
        }
    }

    public static void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1799485045")) {
            iSurgeon.surgeon$dispatch("1799485045", new Object[0]);
            return;
        }
        UprManager uprManager = f15452a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        (InstrumentAPI.support(iSurgeon2, "-1141003641") ? (b) iSurgeon2.surgeon$dispatch("-1141003641", new Object[]{uprManager}) : (b) f15457f.getValue()).init();
        uprManager.j().d();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1548406312")) {
            iSurgeon3.surgeon$dispatch("1548406312", new Object[]{uprManager});
            return;
        }
        CopyOnWriteArrayList<a> copyOnWriteArrayList = f15455d;
        Iterator<a> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            it.next().onComplete();
        }
        copyOnWriteArrayList.clear();
    }

    public final void c(@NotNull a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1744597180")) {
            iSurgeon.surgeon$dispatch("1744597180", new Object[]{this, aVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1878605512") ? ((Boolean) iSurgeon2.surgeon$dispatch("-1878605512", new Object[]{this})).booleanValue() : f15456e.get()) {
            aVar.onComplete();
            return;
        }
        CopyOnWriteArrayList<a> copyOnWriteArrayList = f15455d;
        if (copyOnWriteArrayList.contains(aVar)) {
            return;
        }
        copyOnWriteArrayList.add(aVar);
    }

    public final void d(@NotNull HashSet<String> hashSet) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "23182170")) {
            iSurgeon.surgeon$dispatch("23182170", new Object[]{this, hashSet});
        } else {
            j().c("jsServicePath", y.i0(hashSet));
        }
    }

    public final void e(@NotNull String url, @NotNull c.a.C0152a c0152a) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1370143481")) {
            iSurgeon.surgeon$dispatch("1370143481", new Object[]{this, url, c0152a});
        } else {
            i.f(url, "url");
            j().b(url, c0152a);
        }
    }

    public final void f(@NotNull String source, @NotNull List resourceList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "59604954")) {
            iSurgeon.surgeon$dispatch("59604954", new Object[]{this, resourceList, source});
            return;
        }
        i.f(resourceList, "resourceList");
        i.f(source, "source");
        if (resourceList.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = resourceList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (com.aliexpress.adc.utils.h.e(str)) {
                Iterator<T> it2 = com.aliexpress.adc.utils.h.a(str).iterator();
                while (it2.hasNext()) {
                    arrayList.add((String) it2.next());
                }
            } else {
                arrayList.add(str);
            }
        }
        j().c(source, arrayList);
    }

    public final h g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1087237830") ? (h) iSurgeon.surgeon$dispatch("-1087237830", new Object[]{this}) : (h) f15453b.getValue();
    }

    @Nullable
    public final b h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1193877813")) {
            return (b) iSurgeon.surgeon$dispatch("-1193877813", new Object[]{this});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon2, "-1141003641") ? (b) iSurgeon2.surgeon$dispatch("-1141003641", new Object[]{this}) : (b) f15457f.getValue();
    }

    @NotNull
    public final com.aliexpress.adc.cache.c i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1922645301") ? (com.aliexpress.adc.cache.c) iSurgeon.surgeon$dispatch("-1922645301", new Object[]{this}) : g();
    }

    public final gq.a j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-840626693") ? (gq.a) iSurgeon.surgeon$dispatch("-840626693", new Object[]{this}) : (gq.a) f15454c.getValue();
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-869140328")) {
            iSurgeon.surgeon$dispatch("-869140328", new Object[]{this});
        } else {
            g().f();
        }
    }

    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1304341630")) {
            iSurgeon.surgeon$dispatch("1304341630", new Object[]{this});
        } else if (f15456e.compareAndSet(false, true)) {
            TaskUtil.f15914a.g(new fq.c(), "upr_init");
        }
    }

    public final void m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-383197862")) {
            iSurgeon.surgeon$dispatch("-383197862", new Object[]{this});
        } else {
            TaskUtil.f15914a.i(new fq.b(), "upr_retry_download");
        }
    }
}
