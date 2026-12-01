package com.aliexpress.adc.prefetch.html;

import aa0.x;
import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.api.SnapshotApi;
import com.aliexpress.adc.ssr.chunk.CacheItemType;
import com.aliexpress.adc.ssr.chunk.FCCCacheType;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.adc.utils.w;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.collections.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final j a = new j();

    @NotNull
    public static final AtomicBoolean b = new AtomicBoolean(false);

    @NotNull
    public static final CdnHtmlCache c;

    @NotNull
    public static final f d;

    @NotNull
    public static String e;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final CdnHtmlCache.b a;

        @NotNull
        public final String b;

        @NotNull
        public final FCCCacheType c;

        @Nullable
        public final String d;

        /* JADX INFO: renamed from: com.aliexpress.adc.prefetch.html.j$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0023a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[CacheItemType.values().length];
                try {
                    iArr[CacheItemType.TYPE_CDN_SNP.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[CacheItemType.TYPE_UPDATE_SNP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[CacheItemType.TYPE_PRERENDER_SNP.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[CacheItemType.TYPE_UN_KNOWN.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                a = iArr;
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public a(@NotNull CdnHtmlCache.b bVar) throws NoWhenBranchMatchedException {
            FCCCacheType fCCCacheType;
            this.a = bVar;
            this.b = bVar.b();
            CacheItemType cacheItemTypeA = bVar.a();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1192257197")) {
                fCCCacheType = (FCCCacheType) iSurgeon.surgeon$dispatch("-1192257197", new Object[]{this, cacheItemTypeA});
            } else {
                int i = C0023a.a[cacheItemTypeA.ordinal()];
                if (i == 1) {
                    fCCCacheType = FCCCacheType.CDN_SNAPSHOT;
                } else if (i == 2) {
                    fCCCacheType = FCCCacheType.UPDATE_SNAPSHOT;
                } else if (i == 3) {
                    fCCCacheType = FCCCacheType.PRERENDER_SNAPSHOT;
                } else {
                    if (i != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fCCCacheType = FCCCacheType.TYPE_UN_KNOWN;
                }
            }
            this.c = fCCCacheType;
            this.d = bVar.c();
        }

        @NotNull
        public final FCCCacheType a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1790619862") ? (FCCCacheType) iSurgeon.surgeon$dispatch("1790619862", new Object[]{this}) : this.c;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1822666491") ? (String) iSurgeon.surgeon$dispatch("-1822666491", new Object[]{this}) : this.b;
        }

        @Nullable
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1176981428") ? (String) iSurgeon.surgeon$dispatch("-1176981428", new Object[]{this}) : this.d;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "215577247")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("215577247", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && kotlin.jvm.internal.i.a(this.a, ((a) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-486243242") ? ((Integer) iSurgeon.surgeon$dispatch("-486243242", new Object[]{this})).intValue() : this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-795363730")) {
                return (String) iSurgeon.surgeon$dispatch("-795363730", new Object[]{this});
            }
            return "SnapShotContent(cacheItem=" + this.a + ')';
        }
    }

    static {
        CdnHtmlCache cdnHtmlCache = new CdnHtmlCache();
        c = cdnHtmlCache;
        d = new f(cdnHtmlCache);
        e = InitSecurityBridge.BLANK_STRING;
    }

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "164612718")) {
            iSurgeon.surgeon$dispatch("164612718", new Object[0]);
        } else {
            CdnHtmlCache.f.d();
        }
    }

    public final void b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1241797988")) {
            iSurgeon.surgeon$dispatch("1241797988", new Object[]{this, str});
        } else {
            kotlin.jvm.internal.i.f(str, "source");
            d.e(str);
        }
    }

    @NotNull
    public final Uri c(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-989654295")) {
            return (Uri) iSurgeon.surgeon$dispatch("-989654295", new Object[]{this, uri});
        }
        kotlin.jvm.internal.i.f(uri, "uri");
        return w.f(uri, r.i(new String[]{"adc_strategy"}), i0.k(new Pair[]{new Pair("adc_strategy", SnapshotApi.NAME)}));
    }

    public final boolean d(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1088871290")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1088871290", new Object[]{this, uri})).booleanValue();
        }
        kotlin.jvm.internal.i.f(uri, "uri");
        if (!com.aliexpress.adc.config.e.d.y(uri)) {
            return false;
        }
        f();
        return c.c(uri);
    }

    @Nullable
    public final a e(@NotNull Uri uri) {
        CdnHtmlCache.b bVarD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1023422903")) {
            return (a) iSurgeon.surgeon$dispatch("-1023422903", new Object[]{this, uri});
        }
        kotlin.jvm.internal.i.f(uri, "uri");
        if (!er.a.a.N(uri) || !com.aliexpress.adc.config.e.d.y(uri) || (bVarD = c.d(uri)) == null) {
            return null;
        }
        com.aliexpress.adc.utils.d.e("getSnapshotContent, pageId = " + er.a.m(uri) + ", source = " + bVarD.a().name());
        return new a(bVarD);
    }

    public final synchronized void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "454556639")) {
            iSurgeon.surgeon$dispatch("454556639", new Object[]{this});
            return;
        }
        if (b.compareAndSet(false, true)) {
            com.aliexpress.adc.utils.d.e("HtmlSnapShotManager start init");
            c.k();
        }
    }

    public final void g(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2031410614")) {
            iSurgeon.surgeon$dispatch("-2031410614", new Object[]{this, uri});
        } else {
            kotlin.jvm.internal.i.f(uri, "uri");
            c.l(uri);
        }
    }

    public final void h(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1444840574")) {
            iSurgeon.surgeon$dispatch("-1444840574", new Object[]{this, uri});
        } else {
            kotlin.jvm.internal.i.f(uri, "uri");
            e = CdnHtmlCache.f.a(uri);
        }
    }

    public final void i(@NotNull Uri uri, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1424259161")) {
            iSurgeon.surgeon$dispatch("1424259161", new Object[]{this, uri, str});
        } else {
            d.f(uri, true, str);
        }
    }

    public final void j(@NotNull ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "46460853")) {
            iSurgeon.surgeon$dispatch("46460853", new Object[]{this, arrayList});
            return;
        }
        f fVar = d;
        fVar.i(arrayList);
        if (!com.aliexpress.adc.config.e.d.x()) {
            com.aliexpress.adc.utils.d.e("HtmlSnapShotManager startPrefetchPages enable = false");
            return;
        }
        try {
            a.f();
            fVar.g(arrayList);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void k(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-572268605")) {
            iSurgeon.surgeon$dispatch("-572268605", new Object[]{this, uri});
            return;
        }
        kotlin.jvm.internal.i.f(uri, "uri");
        if (com.aliexpress.adc.config.e.d.A(uri)) {
            d.h(uri);
            return;
        }
        if (com.aliexpress.adc.utils.j.a.f()) {
            com.aliexpress.adc.utils.d.e("HtmlSnapShotManager enableTabCdnPrefetch = false, scene = " + er.a.a.p(uri) + " , uri = " + uri);
        }
    }

    public final void l(@NotNull Uri uri, @NotNull String str, @NotNull CacheItemType cacheItemType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1624006036")) {
            iSurgeon.surgeon$dispatch("-1624006036", new Object[]{this, uri, str, cacheItemType});
            return;
        }
        kotlin.jvm.internal.i.f(cacheItemType, "cacheType");
        String strA = CdnHtmlCache.f.a(uri);
        if (!kotlin.jvm.internal.i.a(strA, e)) {
            c.o(uri, str, cacheItemType, InitSecurityBridge.BLANK_STRING);
            return;
        }
        com.aliexpress.adc.utils.d.e("ignore to write cdn when hashTag changed , cacheKey = " + strA);
        e = InitSecurityBridge.BLANK_STRING;
    }

    public final void m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "23885732")) {
            iSurgeon.surgeon$dispatch("23885732", new Object[]{this});
        } else {
            com.aliexpress.adc.utils.d.e("updateConfig");
            TaskUtil.h(new x(2), "updatePageTimeOut");
        }
    }
}
