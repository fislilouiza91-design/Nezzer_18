package com.aliexpress.adc.prefetch.html;

import aa0.z0;
import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.adc.ssr.chunk.CacheItemType;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nCdnHtmlCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CdnHtmlCache.kt\ncom/aliexpress/adc/prefetch/html/CdnHtmlCache\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,355:1\n1855#2,2:356\n1855#2,2:358\n*S KotlinDebug\n*F\n+ 1 CdnHtmlCache.kt\ncom/aliexpress/adc/prefetch/html/CdnHtmlCache\n*L\n168#1:356,2\n313#1:358,2\n*E\n"})
public final class CdnHtmlCache {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a f = new a();

    @NotNull
    public static final ConcurrentHashMap<String, Long> g = new ConcurrentHashMap<>();

    @NotNull
    public final kotlin.e a = kotlin.f.b(new kv1.a<ab0.c>() { // from class: com.aliexpress.adc.prefetch.html.CdnHtmlCache$spKvCache$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final ab0.c m30invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1504270886") ? (ab0.c) iSurgeon.surgeon$dispatch("-1504270886", new Object[]{this}) : new ab0.c(com.aidc.immortal.a.a, "adc_downgrade_prefetch");
        }
    });

    @NotNull
    public final kotlin.e b = kotlin.f.b(new kv1.a<com.aliexpress.adc.cache.h>() { // from class: com.aliexpress.adc.prefetch.html.CdnHtmlCache$coreDiskCache$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final com.aliexpress.adc.cache.h m28invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1182478768") ? (com.aliexpress.adc.cache.h) iSurgeon.surgeon$dispatch("-1182478768", new Object[]{this}) : new com.aliexpress.adc.cache.h("adc_downgrade_prefetch", 20971520L);
        }
    });

    @NotNull
    public final kotlin.e c = kotlin.f.b(new kv1.a<com.aliexpress.adc.cache.h>() { // from class: com.aliexpress.adc.prefetch.html.CdnHtmlCache$otherDiskCache$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final com.aliexpress.adc.cache.h m29invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2049131583") ? (com.aliexpress.adc.cache.h) iSurgeon.surgeon$dispatch("-2049131583", new Object[]{this}) : new com.aliexpress.adc.cache.h("adc_downgrade_prefetch_other", 20971520L);
        }
    });

    @NotNull
    public final ConcurrentHashMap<String, b> d = new ConcurrentHashMap<>();

    @NotNull
    public final CopyOnWriteArrayList<String> e = new CopyOnWriteArrayList<>();

    @SourceDebugExtension({"SMAP\nCdnHtmlCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CdnHtmlCache.kt\ncom/aliexpress/adc/prefetch/html/CdnHtmlCache$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,355:1\n1855#2,2:356\n*S KotlinDebug\n*F\n+ 1 CdnHtmlCache.kt\ncom/aliexpress/adc/prefetch/html/CdnHtmlCache$Companion\n*L\n82#1:356,2\n*E\n"})
    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a(@NotNull Uri uri) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1986318521")) {
                return (String) iSurgeon.surgeon$dispatch("-1986318521", new Object[]{this, uri});
            }
            kotlin.jvm.internal.i.f(uri, "uri");
            StringBuilder sb = new StringBuilder(er.a.m(uri));
            er.a aVar = er.a.a;
            String strP = aVar.p(uri);
            if (strP.length() > 0) {
                sb.append("-".concat(strP));
            }
            sb.append("-snapshot");
            try {
                sb.append("-" + tg0.e.q().g() + '-' + tg0.i.e().getAppLanguage() + '-' + bb0.b.j().getAppCurrencyCode());
                Result.constructor-impl(sb);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
            String strH = aVar.h(uri);
            if (strH.length() > 0) {
                sb.append("-".concat(strH));
            }
            String string = sb.toString();
            kotlin.jvm.internal.i.e(string, "cacheKeyBuilder.toString()");
            return string;
        }

        /* JADX WARN: Code duplicated, block: B:21:0x007b  */
        /* JADX WARN: Code duplicated, block: B:22:0x007d  */
        /* JADX WARN: Code duplicated, block: B:24:0x0087  */
        /* JADX WARN: Code duplicated, block: B:31:0x00a0  */
        /* JADX WARN: Code duplicated, block: B:33:0x00ad  */
        public final boolean b(long j, @Nullable Uri uri) {
            String strG;
            Long l;
            boolean zBooleanValue;
            ConcurrentHashMap<String, Long> concurrentHashMap;
            Long l2;
            Long l3;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "684103111")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("684103111", new Object[]{this, Long.valueOf(j), uri})).booleanValue();
            }
            if (System.currentTimeMillis() - j <= com.aliexpress.adc.config.e.d.f()) {
                if (uri != null) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1083494252")) {
                        zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1083494252", new Object[]{this, Long.valueOf(j), uri})).booleanValue();
                    } else {
                        String strM = er.a.m(uri);
                        if (strM.length() > 0) {
                            ConcurrentHashMap<String, Long> concurrentHashMap2 = CdnHtmlCache.g;
                            if (!concurrentHashMap2.containsKey(strM) || (l3 = concurrentHashMap2.get(strM)) == null || l3.longValue() < j) {
                                strG = er.a.g(uri);
                                if (strG.length() > 0) {
                                    concurrentHashMap = CdnHtmlCache.g;
                                    if (concurrentHashMap.containsKey(strG) || (l2 = concurrentHashMap.get(strG)) == null || l2.longValue() < j) {
                                        l = CdnHtmlCache.g.get(ManifestProperty.FetchType.DEFAULT);
                                        if (l != null || l.longValue() < j) {
                                            zBooleanValue = false;
                                        } else {
                                            zBooleanValue = true;
                                        }
                                    } else {
                                        zBooleanValue = true;
                                    }
                                } else {
                                    l = CdnHtmlCache.g.get(ManifestProperty.FetchType.DEFAULT);
                                    if (l != null) {
                                    }
                                    zBooleanValue = false;
                                }
                            } else {
                                zBooleanValue = true;
                            }
                        } else {
                            strG = er.a.g(uri);
                            if (strG.length() > 0) {
                                concurrentHashMap = CdnHtmlCache.g;
                                if (concurrentHashMap.containsKey(strG)) {
                                    l = CdnHtmlCache.g.get(ManifestProperty.FetchType.DEFAULT);
                                    if (l != null) {
                                    }
                                    zBooleanValue = false;
                                } else {
                                    l = CdnHtmlCache.g.get(ManifestProperty.FetchType.DEFAULT);
                                    if (l != null) {
                                    }
                                    zBooleanValue = false;
                                }
                            } else {
                                l = CdnHtmlCache.g.get(ManifestProperty.FetchType.DEFAULT);
                                if (l != null) {
                                }
                                zBooleanValue = false;
                            }
                        }
                    }
                    if (zBooleanValue) {
                    }
                }
                return false;
            }
            return true;
        }

        public final boolean c(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "183626111")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("183626111", new Object[]{this, str})).booleanValue();
            }
            kotlin.jvm.internal.i.f(str, "key");
            Iterator<T> it = com.aliexpress.adc.config.e.d.C().iterator();
            while (it.hasNext()) {
                if (w.u(str, (String) it.next(), false)) {
                    return true;
                }
            }
            return false;
        }

        public final synchronized void d() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "50519706")) {
                iSurgeon.surgeon$dispatch("50519706", new Object[]{this});
                return;
            }
            CdnHtmlCache.g.clear();
            try {
                List<String> listJ = com.aliexpress.adc.config.e.d.j("snapshot_cache_effect_config", EmptyList.INSTANCE);
                if (!listJ.isEmpty()) {
                    Iterator<String> it = listJ.iterator();
                    while (it.hasNext()) {
                        List listM = w.M(it.next(), new String[]{":"}, 0, 6);
                        if (listM.size() == 2) {
                            String str = (String) listM.get(0);
                            long j = Long.parseLong((String) listM.get(1));
                            if (j > 0) {
                                CdnHtmlCache.g.put(str, Long.valueOf(j));
                            }
                        }
                    }
                }
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final CacheItemType b;
        public final long c;

        @Nullable
        public final String d;

        public b(@NotNull String str, @NotNull CacheItemType cacheItemType, long j, @Nullable String str2) {
            kotlin.jvm.internal.i.f(str, "html");
            kotlin.jvm.internal.i.f(cacheItemType, "cacheItemType");
            this.a = str;
            this.b = cacheItemType;
            this.c = j;
            this.d = str2;
        }

        @NotNull
        public final CacheItemType a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2106074561") ? (CacheItemType) iSurgeon.surgeon$dispatch("2106074561", new Object[]{this}) : this.b;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-874320638") ? (String) iSurgeon.surgeon$dispatch("-874320638", new Object[]{this}) : this.a;
        }

        @Nullable
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1304325247") ? (String) iSurgeon.surgeon$dispatch("1304325247", new Object[]{this}) : this.d;
        }

        public final boolean d(@NotNull Uri uri) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1473918978")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1473918978", new Object[]{this, uri})).booleanValue();
            }
            kotlin.jvm.internal.i.f(uri, "uri");
            return (TextUtils.isEmpty(this.a) || CdnHtmlCache.f.b(this.c, uri)) ? false : true;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-27698356")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-27698356", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.i.a(this.a, bVar.a) && this.b == bVar.b && this.c == bVar.c && kotlin.jvm.internal.i.a(this.d, bVar.d);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-876779773")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-876779773", new Object[]{this})).intValue();
            }
            int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
            long j = this.c;
            int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
            String str = this.d;
            return i + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "253027169")) {
                return (String) iSurgeon.surgeon$dispatch("253027169", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("HtmlCacheItem(html=");
            sb.append(this.a);
            sb.append(", cacheItemType=");
            sb.append(this.b);
            sb.append(", loadTime=");
            sb.append(this.c);
            sb.append(", traceId=");
            return z0.b(sb, this.d, ')');
        }
    }

    public static void a(Uri uri, CdnHtmlCache cdnHtmlCache) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-854062426")) {
            iSurgeon.surgeon$dispatch("-854062426", new Object[]{uri, cdnHtmlCache});
            return;
        }
        kotlin.jvm.internal.i.f(uri, "$uri");
        kotlin.jvm.internal.i.f(cdnHtmlCache, "this$0");
        String strA = f.a(uri);
        cdnHtmlCache.d.remove(strA);
        cdnHtmlCache.m(strA);
        cdnHtmlCache.j().d(strA);
        cdnHtmlCache.j().d(cdnHtmlCache.f(strA));
        cdnHtmlCache.j().d(cdnHtmlCache.e(strA));
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-431319492")) {
            iSurgeon.surgeon$dispatch("-431319492", new Object[]{this});
            return;
        }
        this.d.clear();
        this.e.clear();
        j().b();
        g().b();
        i().b();
    }

    public final boolean c(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-848878071")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-848878071", new Object[]{this, uri})).booleanValue();
        }
        kotlin.jvm.internal.i.f(uri, "uri");
        b bVar = this.d.get(f.a(uri));
        return bVar != null && bVar.d(uri);
    }

    @Nullable
    public final b d(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-279782757")) {
            return (b) iSurgeon.surgeon$dispatch("-279782757", new Object[]{this, uri});
        }
        kotlin.jvm.internal.i.f(uri, "uri");
        b bVar = null;
        try {
            b bVar2 = this.d.get(f.a(uri));
            if (bVar2 != null && bVar2.d(uri)) {
                bVar = bVar2;
            }
            Result.constructor-impl(kotlin.l.a);
            return bVar;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return bVar;
        }
    }

    public final String e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-693064048") ? (String) iSurgeon.surgeon$dispatch("-693064048", new Object[]{this, str}) : android.taobao.windvane.embed.a.c("traceId-", str);
    }

    public final String f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1067185974") ? (String) iSurgeon.surgeon$dispatch("1067185974", new Object[]{this, str}) : android.taobao.windvane.embed.a.c("type-", str);
    }

    public final com.aliexpress.adc.cache.h g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1495889224") ? (com.aliexpress.adc.cache.h) iSurgeon.surgeon$dispatch("-1495889224", new Object[]{this}) : (com.aliexpress.adc.cache.h) this.b.getValue();
    }

    public final CopyOnWriteArrayList<String> h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1480338526")) {
            return (CopyOnWriteArrayList) iSurgeon.surgeon$dispatch("1480338526", new Object[]{this});
        }
        CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        try {
            String string = j().getString("adc_cdn_prefetch_page_ids", null);
            Result.constructor-impl(Boolean.valueOf(copyOnWriteArrayList.addAll(string != null ? w.M(string, new String[]{","}, 0, 6) : new ArrayList<>())));
            return copyOnWriteArrayList;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return copyOnWriteArrayList;
        }
    }

    public final com.aliexpress.adc.cache.h i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-446647925") ? (com.aliexpress.adc.cache.h) iSurgeon.surgeon$dispatch("-446647925", new Object[]{this}) : (com.aliexpress.adc.cache.h) this.c.getValue();
    }

    public final ab0.c j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2024236558") ? (ab0.c) iSurgeon.surgeon$dispatch("-2024236558", new Object[]{this}) : (ab0.c) this.a.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0123 A[Catch: all -> 0x0119, TryCatch #0 {all -> 0x0119, blocks: (B:6:0x0019, B:8:0x002e, B:9:0x0039, B:11:0x003f, B:15:0x005a, B:17:0x0060, B:19:0x006d, B:30:0x009e, B:32:0x00d7, B:40:0x00fd, B:34:0x00ea, B:37:0x00f4, B:43:0x011b, B:28:0x0095, B:44:0x0123, B:46:0x0134, B:21:0x007b, B:23:0x0081, B:26:0x008c), top: B:50:0x0019, inners: #1 }] */
    public final void k() {
        char c = 0;
        char c2 = 1;
        a aVar = f;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "935531905")) {
            iSurgeon.surgeon$dispatch("935531905", new Object[]{this});
            return;
        }
        try {
            com.aliexpress.adc.utils.d.e("CdnHtmlCache start init");
            com.aliexpress.adc.utils.l.b bVar = new com.aliexpress.adc.utils.l.b();
            bVar.f("init DowngradeCache");
            aVar.d();
            CopyOnWriteArrayList<String> copyOnWriteArrayList = this.e;
            copyOnWriteArrayList.addAll(h());
            for (String str : copyOnWriteArrayList) {
                long j = j().getLong(str, -1L);
                if (j > 0) {
                    byte[] bArrA = null;
                    if (aVar.b(j, null)) {
                        copyOnWriteArrayList.remove(str);
                        kotlin.jvm.internal.i.e(str, "key");
                        m(str);
                    } else {
                        kotlin.jvm.internal.i.e(str, "key");
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1827830767")) {
                            Object[] objArr = new Object[2];
                            objArr[c] = this;
                            objArr[c2] = str;
                            bArrA = (byte[]) iSurgeon2.surgeon$dispatch("-1827830767", objArr);
                        } else {
                            try {
                                bArrA = aVar.c(str) ? g().a(str) : i().a(str);
                            } catch (Throwable th) {
                                Result.constructor-impl(kotlin.g.a(th));
                            }
                        }
                        if (bArrA != null) {
                            String str2 = new String(bArrA, kotlin.text.d.b);
                            ab0.c cVarJ = j();
                            String strF = f(str);
                            CacheItemType cacheItemType = CacheItemType.TYPE_UN_KNOWN;
                            int i = cVarJ.getInt(strF, cacheItemType.getType());
                            String string = j().getString(e(str), InitSecurityBridge.BLANK_STRING);
                            ConcurrentHashMap<String, b> concurrentHashMap = this.d;
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "1443113160")) {
                                cacheItemType = (CacheItemType) iSurgeon3.surgeon$dispatch("1443113160", new Object[]{this, Integer.valueOf(i)});
                            } else {
                                CacheItemType cacheItemType2 = CacheItemType.TYPE_CDN_SNP;
                                if (i == cacheItemType2.getType()) {
                                    cacheItemType = cacheItemType2;
                                } else {
                                    cacheItemType2 = CacheItemType.TYPE_UPDATE_SNP;
                                    if (i == cacheItemType2.getType()) {
                                        cacheItemType = cacheItemType2;
                                    }
                                }
                            }
                            concurrentHashMap.put(str, new b(str2, cacheItemType, j, string));
                            com.aliexpress.adc.utils.d.e("load " + str);
                        } else {
                            copyOnWriteArrayList.remove(str);
                        }
                    }
                } else {
                    copyOnWriteArrayList.remove(str);
                    kotlin.jvm.internal.i.e(str, "key");
                    m(str);
                }
                c = 0;
                c2 = 1;
            }
            com.aliexpress.adc.utils.d.e("CdnHtmlCache end init");
            bVar.g("readAll key, size: " + copyOnWriteArrayList.size());
            bVar.d();
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public final void l(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "808737370")) {
            iSurgeon.surgeon$dispatch("808737370", new Object[]{this, uri});
        } else {
            kotlin.jvm.internal.i.f(uri, "uri");
            com.aliexpress.adc.cache.j.a.c(new com.aliexpress.adc.prefetch.html.a(uri, this, 0));
        }
    }

    public final void m(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1304016574")) {
            iSurgeon.surgeon$dispatch("-1304016574", new Object[]{this, str});
            return;
        }
        try {
            g().h(str);
            Result.constructor-impl(Boolean.valueOf(i().h(str)));
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void n(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "172620686")) {
            iSurgeon.surgeon$dispatch("172620686", new Object[]{this, str});
            return;
        }
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList<String> copyOnWriteArrayList = this.e;
        for (String str2 : copyOnWriteArrayList) {
            if (!kotlin.jvm.internal.i.a(str, str2)) {
                kotlin.jvm.internal.i.e(str2, "key");
                arrayList.add(str2);
            }
        }
        copyOnWriteArrayList.clear();
        copyOnWriteArrayList.addAll(arrayList);
    }

    public final void o(@NotNull Uri uri, @NotNull String str, @NotNull CacheItemType cacheItemType, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "491432292")) {
            iSurgeon.surgeon$dispatch("491432292", new Object[]{this, uri, str, cacheItemType, str2});
            return;
        }
        kotlin.jvm.internal.i.f(uri, "uri");
        kotlin.jvm.internal.i.f(str, "html");
        kotlin.jvm.internal.i.f(cacheItemType, "cacheType");
        try {
            String strA = f.a(uri);
            b bVar = new b(str, cacheItemType, System.currentTimeMillis(), str2);
            ConcurrentHashMap<String, b> concurrentHashMap = this.d;
            concurrentHashMap.put(strA, bVar);
            j().putLong(strA, System.currentTimeMillis());
            j().putInt(f(strA), cacheItemType.getType());
            j().putString(e(strA), str2);
            p(strA, str);
            n(strA);
            CopyOnWriteArrayList<String> copyOnWriteArrayList = this.e;
            copyOnWriteArrayList.add(strA);
            if (copyOnWriteArrayList.size() > com.aliexpress.adc.config.e.d.e(50, "cdn_html_prefetch_save_max_count")) {
                String strRemove = copyOnWriteArrayList.remove(0);
                concurrentHashMap.remove(strRemove);
                j().d(strRemove);
                ab0.c cVarJ = j();
                kotlin.jvm.internal.i.e(strRemove, "oldestKey");
                cVarJ.d(f(strRemove));
                j().d(e(strRemove));
                m(strRemove);
            }
            j().putString("adc_cdn_prefetch_page_ids", y.N(copyOnWriteArrayList, ",", (String) null, (String) null, (kv1.l) null, 62));
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void p(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1899070085")) {
            iSurgeon.surgeon$dispatch("1899070085", new Object[]{this, str, str2});
            return;
        }
        try {
            byte[] bytes = str2.getBytes(kotlin.text.d.b);
            kotlin.jvm.internal.i.e(bytes, "this as java.lang.String).getBytes(charset)");
            Result.constructor-impl(Boolean.valueOf(f.c(str) ? g().g(str, bytes) : i().g(str, bytes)));
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
