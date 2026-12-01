package com.aliexpress.adc.manifest.provider.cache;

import ab0.c;
import com.aidc.immortal.a;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.adc.cache.h;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.adc.utils.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.y;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nManifestCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ManifestCache.kt\ncom/aliexpress/adc/manifest/provider/cache/ManifestCache\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,280:1\n1855#2,2:281\n1855#2,2:283\n*S KotlinDebug\n*F\n+ 1 ManifestCache.kt\ncom/aliexpress/adc/manifest/provider/cache/ManifestCache\n*L\n125#1:281,2\n250#1:283,2\n*E\n"})
public final class ManifestCache {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a e = new a();

    @NotNull
    public static final ConcurrentHashMap<String, Long> f = new ConcurrentHashMap<>();

    @NotNull
    public final e a = f.b(new kv1.a<c>() { // from class: com.aliexpress.adc.manifest.provider.cache.ManifestCache$spKvCache$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final c m21invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-697566559") ? (c) iSurgeon.surgeon$dispatch("-697566559", new Object[]{this}) : new c(a.a, "adc_manifest_cache");
        }
    });

    @NotNull
    public final e b = f.b(new kv1.a<h>() { // from class: com.aliexpress.adc.manifest.provider.cache.ManifestCache$coreDiskCache$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final h m20invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-627909719") ? (h) iSurgeon.surgeon$dispatch("-627909719", new Object[]{this}) : new h("adc_manifest_cache", 10485760L);
        }
    });

    @NotNull
    public final ConcurrentHashMap<String, b> c = new ConcurrentHashMap<>();

    @NotNull
    public final CopyOnWriteArrayList<String> d = new CopyOnWriteArrayList<>();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final boolean a(a aVar, long j, String str) {
            boolean z;
            aVar.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1547691814")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1547691814", new Object[]{aVar, Long.valueOf(j), str})).booleanValue();
            }
            ConcurrentHashMap<String, Long> concurrentHashMap = ManifestCache.f;
            if (!concurrentHashMap.isEmpty()) {
                Long l = concurrentHashMap.get(str);
                if (str.length() > 0 && l != null) {
                    z = l.longValue() * ((long) SecExceptionCode.SEC_ERROR_ATLAS_ENC) >= j;
                    if (z) {
                        d.o("ManifestCache isCacheForceTimeout = true, solution = ".concat(str));
                    }
                    return z;
                }
                Long l2 = concurrentHashMap.get(ManifestProperty.FetchType.DEFAULT);
                if (l2 != null) {
                    z = l2.longValue() * ((long) SecExceptionCode.SEC_ERROR_ATLAS_ENC) > j;
                    if (z) {
                        d.o("ManifestCache isCacheForceTimeout = true, solution = ".concat(str));
                    }
                    return z;
                }
            }
            return false;
        }

        @NotNull
        public final String b(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-846931121")) {
                return (String) iSurgeon.surgeon$dispatch("-846931121", new Object[]{this, str});
            }
            i.f(str, "solution");
            StringBuilder sb = new StringBuilder(str);
            try {
                sb.append("-" + tg0.e.q().g() + '-' + tg0.i.e().getAppLanguage() + '-' + bb0.b.j().getAppCurrencyCode());
                Result.constructor-impl(sb);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
            String string = sb.toString();
            i.e(string, "cacheKeyBuilder.toString()");
            return string;
        }

        public final synchronized void c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1911423337")) {
                iSurgeon.surgeon$dispatch("1911423337", new Object[]{this});
                return;
            }
            try {
                ManifestCache.f.clear();
                List<String> listJ = com.aliexpress.adc.config.c.d.j("assets_manifest_force_time_out", EmptyList.INSTANCE);
                if (!listJ.isEmpty()) {
                    Iterator<String> it = listJ.iterator();
                    while (it.hasNext()) {
                        List listM = w.M(it.next(), new String[]{":"}, 0, 6);
                        if (listM.size() == 2) {
                            String str = (String) listM.get(0);
                            long j = Long.parseLong((String) listM.get(1));
                            if (str.length() > 0 && j > 0) {
                                ManifestCache.f.put(str, Long.valueOf(j));
                            }
                        }
                    }
                }
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final JSONObject a;
        public final long b;

        public b(long j, @NotNull JSONObject jSONObject) {
            this.a = jSONObject;
            this.b = j;
        }

        public final long a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1428483967") ? ((Long) iSurgeon.surgeon$dispatch("1428483967", new Object[]{this})).longValue() : this.b;
        }

        @NotNull
        public final JSONObject b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1310372913") ? (JSONObject) iSurgeon.surgeon$dispatch("-1310372913", new Object[]{this}) : this.a;
        }

        public final boolean c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1475083322")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1475083322", new Object[]{this})).booleanValue();
            }
            return System.currentTimeMillis() - this.b < ((long) this.a.getIntValue("maxAge")) * 1000;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1337516311")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1337516311", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return i.a(this.a, bVar.a) && this.b == bVar.b;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-859839794")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-859839794", new Object[]{this})).intValue();
            }
            int iHashCode = this.a.hashCode() * 31;
            long j = this.b;
            return iHashCode + ((int) (j ^ (j >>> 32)));
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-374991114")) {
                return (String) iSurgeon.surgeon$dispatch("-374991114", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("ManifestCacheItem(manifest=");
            sb.append(this.a);
            sb.append(", loadTime=");
            return androidx.appcompat.view.menu.a.b(sb, this.b, ')');
        }
    }

    public final boolean a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "142314857")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("142314857", new Object[]{this, str})).booleanValue();
        }
        i.f(str, "solution");
        a aVar = e;
        b bVar = this.c.get(aVar.b(str));
        return (bVar == null || !bVar.c() || a.a(aVar, bVar.a(), str)) ? false : true;
    }

    @Nullable
    public final b b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2099456851")) {
            return (b) iSurgeon.surgeon$dispatch("2099456851", new Object[]{this, str});
        }
        i.f(str, "solution");
        try {
            a aVar = e;
            b bVar = this.c.get(aVar.b(str));
            if (bVar != null && bVar.c() && !a.a(aVar, bVar.a(), str)) {
                return bVar;
            }
            Result.constructor-impl(l.a);
            return null;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return null;
        }
    }

    public final h c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2037108433") ? (h) iSurgeon.surgeon$dispatch("2037108433", new Object[]{this}) : (h) this.b.getValue();
    }

    public final CopyOnWriteArrayList<String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2068269257")) {
            return (CopyOnWriteArrayList) iSurgeon.surgeon$dispatch("-2068269257", new Object[]{this});
        }
        CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        try {
            String string = e().getString("adc_manifest_cache_keys", null);
            Result.constructor-impl(Boolean.valueOf(copyOnWriteArrayList.addAll(string != null ? w.M(string, new String[]{","}, 0, 6) : new ArrayList<>())));
            return copyOnWriteArrayList;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return copyOnWriteArrayList;
        }
    }

    public final c e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-199045127") ? (c) iSurgeon.surgeon$dispatch("-199045127", new Object[]{this}) : (c) this.a.getValue();
    }

    public final void f() {
        byte[] bArrA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1909069192")) {
            iSurgeon.surgeon$dispatch("1909069192", new Object[]{this});
            return;
        }
        try {
            d.o("ManifestCache start init");
            com.aliexpress.adc.utils.l.b bVar = new com.aliexpress.adc.utils.l.b();
            bVar.f("init ManifestCache");
            CopyOnWriteArrayList<String> copyOnWriteArrayList = this.d;
            copyOnWriteArrayList.addAll(d());
            for (String str : copyOnWriteArrayList) {
                long j = e().getLong(str, -1L);
                if (j > 0) {
                    i.e(str, "key");
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-497174614")) {
                        bArrA = (byte[]) iSurgeon2.surgeon$dispatch("-497174614", new Object[]{this, str});
                    } else {
                        try {
                            bArrA = c().a(str);
                        } catch (Throwable th) {
                            Result.constructor-impl(g.a(th));
                            bArrA = null;
                        }
                    }
                    if (bArrA != null) {
                        JSONObject object = JSON.parseObject(new String(bArrA, kotlin.text.d.b));
                        i.e(object, "parseObject(manifestJson)");
                        b bVar2 = new b(j, object);
                        if (bVar2.c()) {
                            this.c.put(str, bVar2);
                            d.o("load " + str);
                        } else {
                            copyOnWriteArrayList.remove(str);
                            g(str);
                        }
                    } else {
                        copyOnWriteArrayList.remove(str);
                    }
                } else {
                    copyOnWriteArrayList.remove(str);
                    i.e(str, "key");
                    g(str);
                }
            }
            e.c();
            d.o("ManifestCache end init");
            bVar.g("readAll key, size: " + copyOnWriteArrayList.size());
            bVar.d();
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
    }

    public final void g(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1851259547")) {
            iSurgeon.surgeon$dispatch("1851259547", new Object[]{this, str});
            return;
        }
        try {
            Result.constructor-impl(Boolean.valueOf(c().h(str)));
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1503276839")) {
            iSurgeon.surgeon$dispatch("1503276839", new Object[]{this, str});
            return;
        }
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList<String> copyOnWriteArrayList = this.d;
        for (String str2 : copyOnWriteArrayList) {
            if (!i.a(str, str2)) {
                i.e(str2, "key");
                arrayList.add(str2);
            }
        }
        copyOnWriteArrayList.clear();
        copyOnWriteArrayList.addAll(arrayList);
    }

    public final void i(@NotNull JSONObject jSONObject, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2075891573")) {
            iSurgeon.surgeon$dispatch("-2075891573", new Object[]{this, str, jSONObject});
            return;
        }
        i.f(str, "solution");
        try {
            String strB = e.b(str);
            b bVar = new b(System.currentTimeMillis(), jSONObject);
            ConcurrentHashMap<String, b> concurrentHashMap = this.c;
            concurrentHashMap.put(strB, bVar);
            e().putLong(strB, System.currentTimeMillis());
            String jSONString = jSONObject.toJSONString();
            i.e(jSONString, "manifestObj.toJSONString()");
            j(strB, jSONString);
            h(strB);
            CopyOnWriteArrayList<String> copyOnWriteArrayList = this.d;
            copyOnWriteArrayList.add(strB);
            if (copyOnWriteArrayList.size() > 20) {
                String strRemove = copyOnWriteArrayList.remove(0);
                concurrentHashMap.remove(strRemove);
                e().d(strRemove);
                i.e(strRemove, "oldestKey");
                g(strRemove);
            }
            e().putString("adc_manifest_cache_keys", y.N(copyOnWriteArrayList, ",", (String) null, (String) null, (kv1.l) null, 62));
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void j(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1758421470")) {
            iSurgeon.surgeon$dispatch("1758421470", new Object[]{this, str, str2});
            return;
        }
        try {
            byte[] bytes = str2.getBytes(kotlin.text.d.b);
            i.e(bytes, "this as java.lang.String).getBytes(charset)");
            Result.constructor-impl(Boolean.valueOf(c().g(str, bytes)));
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }
}
