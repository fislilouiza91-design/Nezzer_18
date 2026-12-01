package com.aliexpress.adc.prefetch.html;

import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.sky.auth.user.pojo.PopularEmailSuffix;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nCsrHtmlCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CsrHtmlCache.kt\ncom/aliexpress/adc/prefetch/html/CsrHtmlCache\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,200:1\n1855#2,2:201\n1855#2,2:203\n*S KotlinDebug\n*F\n+ 1 CsrHtmlCache.kt\ncom/aliexpress/adc/prefetch/html/CsrHtmlCache\n*L\n73#1:201,2\n179#1:203,2\n*E\n"})
public final class CsrHtmlCache {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a e = new a();

    @NotNull
    public final kotlin.e a = kotlin.f.b(new kv1.a<ab0.c>() { // from class: com.aliexpress.adc.prefetch.html.CsrHtmlCache$spKvCache$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final ab0.c m32invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1327815343") ? (ab0.c) iSurgeon.surgeon$dispatch("1327815343", new Object[]{this}) : new ab0.c(com.aidc.immortal.a.a, "adc_csr_snapshot_cache");
        }
    });

    @NotNull
    public final kotlin.e b = kotlin.f.b(new kv1.a<com.aliexpress.adc.cache.h>() { // from class: com.aliexpress.adc.prefetch.html.CsrHtmlCache$diskCache$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final com.aliexpress.adc.cache.h m31invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1770279098") ? (com.aliexpress.adc.cache.h) iSurgeon.surgeon$dispatch("1770279098", new Object[]{this}) : new com.aliexpress.adc.cache.h("adc_csr_snapshot_disk", 20971520L);
        }
    });

    @NotNull
    public final ConcurrentHashMap<String, b> c = new ConcurrentHashMap<>();

    @NotNull
    public final CopyOnWriteArrayList<String> d = new CopyOnWriteArrayList<>();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a(@NotNull Uri uri) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1129565550")) {
                return (String) iSurgeon.surgeon$dispatch("-1129565550", new Object[]{this, uri});
            }
            kotlin.jvm.internal.i.f(uri, "uri");
            String host = uri.getHost();
            String str = InitSecurityBridge.BLANK_STRING;
            if (host == null) {
                host = InitSecurityBridge.BLANK_STRING;
            }
            String path = uri.getPath();
            if (path == null) {
                path = InitSecurityBridge.BLANK_STRING;
            }
            String strJ = er.a.a.j(uri);
            if (strJ != null) {
                str = strJ;
            }
            StringBuilder sb = new StringBuilder("csr_snapshot_" + host + path + '_' + str);
            try {
                sb.append("_" + tg0.e.q().g() + '_' + tg0.i.e().getAppLanguage() + '_' + bb0.b.j().getAppCurrencyCode());
                Result.constructor-impl(sb);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
            String string = sb.toString();
            kotlin.jvm.internal.i.e(string, "cacheKeyBuilder.toString()");
            return string;
        }

        public final boolean b(long j, long j2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1023177909")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1023177909", new Object[]{this, Long.valueOf(j), Long.valueOf(j2)})).booleanValue();
            }
            return System.currentTimeMillis() - j > j2 * 1000;
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;
        public final long b;
        public final long c;

        public b(@NotNull String str, long j, long j2) {
            this.a = str;
            this.b = j;
            this.c = j2;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2006311337") ? (String) iSurgeon.surgeon$dispatch("-2006311337", new Object[]{this}) : this.a;
        }

        public final boolean b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "465365756")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("465365756", new Object[]{this})).booleanValue();
            }
            return (TextUtils.isEmpty(this.a) || CsrHtmlCache.e.b(this.b, this.c)) ? false : true;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1159689055")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1159689055", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.i.a(this.a, bVar.a) && this.b == bVar.b && this.c == bVar.c;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-835460520")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-835460520", new Object[]{this})).intValue();
            }
            int iHashCode = this.a.hashCode() * 31;
            long j = this.b;
            int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.c;
            return i + ((int) (j2 ^ (j2 >>> 32)));
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-478946132")) {
                return (String) iSurgeon.surgeon$dispatch("-478946132", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("HtmlCacheItem(html=");
            sb.append(this.a);
            sb.append(", loadTime=");
            sb.append(this.b);
            sb.append(", expireTime=");
            return androidx.appcompat.view.menu.a.b(sb, this.c, ')');
        }
    }

    public static void a(Uri uri, CsrHtmlCache csrHtmlCache) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1581352774")) {
            iSurgeon.surgeon$dispatch("1581352774", new Object[]{uri, csrHtmlCache});
            return;
        }
        kotlin.jvm.internal.i.f(csrHtmlCache, "this$0");
        String strA = e.a(uri);
        csrHtmlCache.c.remove(strA);
        csrHtmlCache.j(strA);
        com.aliexpress.adc.utils.d.e("CsrHtmlCache remove " + strA);
    }

    public final boolean b(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-807558818")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-807558818", new Object[]{this, uri})).booleanValue();
        }
        kotlin.jvm.internal.i.f(uri, "uri");
        b bVar = this.c.get(e.a(uri));
        return bVar != null && bVar.b();
    }

    @Nullable
    public final b c(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-461134715")) {
            return (b) iSurgeon.surgeon$dispatch("-461134715", new Object[]{this, uri});
        }
        kotlin.jvm.internal.i.f(uri, "uri");
        b bVar = null;
        try {
            b bVar2 = this.c.get(e.a(uri));
            if (bVar2 != null && bVar2.b()) {
                bVar = bVar2;
            }
            Result.constructor-impl(kotlin.l.a);
            return bVar;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return bVar;
        }
    }

    public final com.aliexpress.adc.cache.h d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "868258722") ? (com.aliexpress.adc.cache.h) iSurgeon.surgeon$dispatch("868258722", new Object[]{this}) : (com.aliexpress.adc.cache.h) this.b.getValue();
    }

    public final String e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1027997331") ? (String) iSurgeon.surgeon$dispatch("-1027997331", new Object[]{this, str}) : android.taobao.windvane.embed.a.c("expire-", str);
    }

    public final CopyOnWriteArrayList<String> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-306477463")) {
            return (CopyOnWriteArrayList) iSurgeon.surgeon$dispatch("-306477463", new Object[]{this});
        }
        CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        try {
            String string = g().getString("adc_csr_snapshot_page_ids", null);
            Result.constructor-impl(Boolean.valueOf(copyOnWriteArrayList.addAll(string != null ? w.M(string, new String[]{","}, 0, 6) : new ArrayList<>())));
            return copyOnWriteArrayList;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return copyOnWriteArrayList;
        }
    }

    public final ab0.c g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "550523527") ? (ab0.c) iSurgeon.surgeon$dispatch("550523527", new Object[]{this}) : (ab0.c) this.a.getValue();
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "15215638")) {
            iSurgeon.surgeon$dispatch("15215638", new Object[]{this});
            return;
        }
        try {
            com.aliexpress.adc.utils.d.e("CsrHtmlCache start init");
            com.aliexpress.adc.utils.l.b bVar = new com.aliexpress.adc.utils.l.b();
            bVar.f("init CsrHtmlCache");
            CopyOnWriteArrayList<String> copyOnWriteArrayList = this.d;
            copyOnWriteArrayList.addAll(f());
            for (String str : copyOnWriteArrayList) {
                long j = g().getLong(str, -1L);
                ab0.c cVarG = g();
                kotlin.jvm.internal.i.e(str, "key");
                long j2 = cVarG.getLong(e(str), 86400L);
                if (j <= 0 || e.b(j, j2)) {
                    copyOnWriteArrayList.remove(str);
                    j(str);
                } else {
                    byte[] bArrA = d().a(str);
                    if (bArrA != null) {
                        this.c.put(str, new b(new String(bArrA, kotlin.text.d.b), j, j2));
                        com.aliexpress.adc.utils.d.e("CsrHtmlCache load " + str);
                    } else {
                        copyOnWriteArrayList.remove(str);
                    }
                }
            }
            com.aliexpress.adc.utils.d.e("CsrHtmlCache end init, size: " + copyOnWriteArrayList.size());
            bVar.g("readAll key, size: " + copyOnWriteArrayList.size());
            bVar.d();
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void i(@NotNull final Uri uri) {
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2089634213")) {
            iSurgeon.surgeon$dispatch("2089634213", new Object[]{this, uri});
        } else {
            com.aliexpress.adc.cache.j.a.c(new Runnable() { // from class: com.aliexpress.adc.prefetch.html.g
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i) {
                        case 0:
                            CsrHtmlCache.a((Uri) uri, (CsrHtmlCache) this);
                            break;
                        default:
                            SkyLoginOrRegisterFragment.b.a((SkyLoginOrRegisterFragment) uri, (PopularEmailSuffix) this);
                            break;
                    }
                }
            });
        }
    }

    public final void j(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1837050163")) {
            iSurgeon.surgeon$dispatch("-1837050163", new Object[]{this, str});
            return;
        }
        try {
            d().h(str);
            g().d(str);
            g().d(e(str));
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void k(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-766480423")) {
            iSurgeon.surgeon$dispatch("-766480423", new Object[]{this, str});
            return;
        }
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList<String> copyOnWriteArrayList = this.d;
        for (String str2 : copyOnWriteArrayList) {
            if (!kotlin.jvm.internal.i.a(str, str2)) {
                kotlin.jvm.internal.i.e(str2, "key");
                arrayList.add(str2);
            }
        }
        copyOnWriteArrayList.clear();
        copyOnWriteArrayList.addAll(arrayList);
    }

    public final void l(@NotNull Uri uri, @NotNull String str, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1375555996")) {
            iSurgeon.surgeon$dispatch("1375555996", new Object[]{this, uri, str, Long.valueOf(j)});
            return;
        }
        try {
            String strA = e.a(uri);
            long j2 = j > 0 ? j : 86400L;
            b bVar = new b(str, System.currentTimeMillis(), j2);
            ConcurrentHashMap<String, b> concurrentHashMap = this.c;
            concurrentHashMap.put(strA, bVar);
            g().putLong(strA, System.currentTimeMillis());
            g().putLong(e(strA), j2);
            com.aliexpress.adc.cache.h hVarD = d();
            byte[] bytes = str.getBytes(kotlin.text.d.b);
            kotlin.jvm.internal.i.e(bytes, "this as java.lang.String).getBytes(charset)");
            hVarD.g(strA, bytes);
            k(strA);
            CopyOnWriteArrayList<String> copyOnWriteArrayList = this.d;
            copyOnWriteArrayList.add(strA);
            if (copyOnWriteArrayList.size() > 50) {
                String strRemove = copyOnWriteArrayList.remove(0);
                concurrentHashMap.remove(strRemove);
                kotlin.jvm.internal.i.e(strRemove, "oldestKey");
                j(strRemove);
            }
            g().putString("adc_csr_snapshot_page_ids", y.N(copyOnWriteArrayList, ",", (String) null, (String) null, (kv1.l) null, 62));
            com.aliexpress.adc.utils.d.e("CsrHtmlCache save " + strA + ", expireTime=" + j2 + 's');
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
