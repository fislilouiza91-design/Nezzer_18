package com.aliexpress.adc.ssr.chunk;

import android.text.TextUtils;
import com.ahe.android.hybridengine.q;
import com.alibaba.aliexpresshd.home.ui.b0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.cache.j;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.ssr.StreamingSsrConfig;
import com.aliexpress.adc.utils.l;
import com.aliexpress.adc.utils.v;
import com.aliexpress.android.placeorder.types.DialogData;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sr.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h implements ur.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ur.f a;

    @Nullable
    public final k0.g b;

    @NotNull
    public final String c;

    @NotNull
    public final ChunkCacheItem d;

    @NotNull
    public final b e;

    @NotNull
    public final AtomicBoolean f;

    @NotNull
    public final AtomicBoolean g;

    @NotNull
    public final AtomicBoolean h;

    @NotNull
    public final AtomicBoolean i;

    @NotNull
    public final AtomicBoolean j;

    @Nullable
    public e k;

    @NotNull
    public final AtomicBoolean l;

    @NotNull
    public FCCCacheType m;
    public Long n;
    public final Long o;

    @Nullable
    public String p;

    @Nullable
    public String q;

    public h(@NotNull ur.f fVar, @Nullable k0.g gVar) {
        this.a = fVar;
        this.b = gVar;
        String strD = fVar.d();
        this.c = strD;
        this.d = new ChunkCacheItem(strD);
        this.e = new b();
        this.f = new AtomicBoolean(false);
        this.g = new AtomicBoolean(false);
        this.h = new AtomicBoolean(false);
        this.i = new AtomicBoolean(false);
        this.j = new AtomicBoolean(false);
        this.l = new AtomicBoolean(false);
        this.m = FCCCacheType.NO_CACHE;
        this.n = v.a();
        this.o = v.a();
        this.p = i.a.a(fVar.a());
    }

    public static void d(h hVar) {
        l.a aVarA;
        l.a aVarA2;
        l.a aVarA3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1711824261")) {
            iSurgeon.surgeon$dispatch("-1711824261", new Object[]{hVar});
            return;
        }
        kotlin.jvm.internal.i.f(hVar, "this$0");
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zD = new FirstChunkStorage(hVar.c, hVar.a.a()).d(hVar.d);
        l.a aVarA4 = q.a("updateCache");
        if (aVarA4 == null || (aVarA = aVarA4.a("3-1", "stage")) == null || (aVarA2 = aVarA.a(Boolean.valueOf(zD), "writeStatus")) == null || (aVarA3 = aVarA2.a(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), "costTime")) == null) {
            return;
        }
        aVarA3.d();
    }

    @Override // ur.d
    public final void a(int i, @NotNull String str) {
        l.a aVarA;
        l.a aVarA2;
        l.a aVarA3;
        l.a aVarA4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1207472254")) {
            iSurgeon.surgeon$dispatch("1207472254", new Object[]{this, Integer.valueOf(i), str});
            return;
        }
        if (!this.f.get()) {
            String strB = this.e.b();
            l.a aVarA5 = q.a("getContentIfNotDetectFirstChunk");
            if (aVarA5 != null && (aVarA3 = aVarA5.a(Integer.valueOf(i), "code")) != null && (aVarA4 = aVarA3.a(strB, "content")) != null) {
                aVarA4.d();
            }
        }
        h();
        e(v.a(), "docResponseEndSsr");
        l.a aVarB = new l.a().b("SnapShotChunkProcessor#onFinish");
        if (aVarB == null || (aVarA = aVarB.a(Integer.valueOf(i), "code")) == null || (aVarA2 = aVarA.a(str, "msg")) == null) {
            return;
        }
        aVarA2.d();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // ur.d
    public final boolean b(int i, @Nullable byte[] bArr) throws IOException {
        boolean zBooleanValue;
        l.a aVarA;
        l.a aVarA2;
        e eVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-69766875")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-69766875", new Object[]{this, bArr, Integer.valueOf(i)})).booleanValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "322866376");
        AtomicBoolean atomicBoolean = this.j;
        AtomicBoolean atomicBoolean2 = this.f;
        b bVar = this.e;
        if (zSupport) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("322866376", new Object[]{this})).booleanValue();
        } else if (atomicBoolean2.get() || !this.l.get()) {
            zBooleanValue = false;
        } else {
            l.a aVarA3 = q.a("processInvalidChunk");
            if (aVarA3 != null && (aVarA = aVarA3.a(Boolean.valueOf(bVar.e()), "hashTagIsValid")) != null && (aVarA2 = aVarA.a(Boolean.valueOf(atomicBoolean.get()), "needRenderRefresh")) != null) {
                aVarA2.d();
            }
            if (atomicBoolean.get()) {
                byte[] bytes = "<script>document.getRootNode().activeElement.innerHTML=null;document.head.innerHTML=null</script>".getBytes(kotlin.text.d.b);
                kotlin.jvm.internal.i.e(bytes, "this as java.lang.String).getBytes(charset)");
                e eVar2 = this.k;
                if (eVar2 != null) {
                    eVar2.a(bytes, bytes.length);
                }
                f();
            }
            atomicBoolean2.set(true);
            zBooleanValue = true;
        }
        if (!zBooleanValue) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-246740368")) {
                return ((Boolean) iSurgeon3.surgeon$dispatch("-246740368", new Object[]{this, bArr, Integer.valueOf(i)})).booleanValue();
            }
            if (bArr != null && i > 0) {
                if (!atomicBoolean2.get()) {
                    bVar.f(i, bArr);
                    String strD = bVar.d();
                    if (strD != null) {
                        Long lA = v.a();
                        e(Boolean.TRUE, "firstChunkParsed");
                        e(lA, "firstChunkReceived");
                        long jLongValue = lA.longValue();
                        Long l = this.o;
                        kotlin.jvm.internal.i.e(l, "startRequestTime");
                        e(Long.valueOf(jLongValue - l.longValue()), "chunk1");
                        long jLongValue2 = lA.longValue();
                        Long l2 = this.n;
                        kotlin.jvm.internal.i.e(l2, "startResponseTime");
                        e(Long.valueOf(jLongValue2 - l2.longValue()), "chunk1Delta");
                        if (this.h.get()) {
                            e eVar3 = this.k;
                            if (eVar3 != null) {
                                byte[] bytes2 = strD.getBytes(kotlin.text.d.b);
                                kotlin.jvm.internal.i.e(bytes2, "this as java.lang.String).getBytes(charset)");
                                eVar3.a(bytes2, strD.length());
                            }
                            l.a aVarA4 = q.a("refreshRender");
                            if (aVarA4 != null) {
                                aVarA4.d();
                            }
                        }
                        byte[] bArrC = bVar.c();
                        if (bArrC != null && atomicBoolean.get() && (eVar = this.k) != null) {
                            eVar.a(bArrC, bArrC.length);
                        }
                        if (this.g.get()) {
                            this.d.setContent(strD);
                            j.a.b(2000L, new b0(this, 1));
                        }
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "722239276")) {
                            iSurgeon4.surgeon$dispatch("722239276", new Object[]{this});
                        } else {
                            atomicBoolean2.set(true);
                            bVar.a();
                        }
                    }
                    if (!atomicBoolean.get()) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // ur.d
    public final void c(@NotNull e eVar, @NotNull ur.f fVar) {
        l.a aVarA;
        l.a aVarA2;
        l.a aVarA3;
        l.a aVarA4;
        l.a aVarA5;
        l.a aVarA6;
        l.a aVarA7;
        l.a aVarA8;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-318665344")) {
            iSurgeon.surgeon$dispatch("-318665344", new Object[]{this, eVar, fVar});
            return;
        }
        this.n = v.a();
        l.a aVarA9 = q.a("begin to load first chunk");
        if (aVarA9 != null && (aVarA7 = aVarA9.a("1", "stage")) != null && (aVarA8 = aVarA7.a(Thread.currentThread().getName(), "thread")) != null) {
            aVarA8.d();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-913148935")) {
            ((Boolean) iSurgeon2.surgeon$dispatch("-913148935", new Object[]{this, fVar, eVar})).getClass();
        } else {
            this.k = eVar;
            com.aliexpress.adc.prefetch.html.j jVar = com.aliexpress.adc.prefetch.html.j.a;
            com.aliexpress.adc.prefetch.html.j.a aVarE = jVar.e(fVar.c());
            l.a aVarA10 = q.a("getSnapShotChunk");
            if (aVarA10 != null && (aVarA4 = aVarA10.a("2", "stage")) != null && (aVarA5 = aVarA4.a(this.c, DialogData.ActionBtn.ACTION_URL)) != null) {
                l.a aVarA11 = aVarA5.a(aVarE != null ? aVarE.a() : null, "cacheType");
                if (aVarA11 != null && (aVarA6 = aVarA11.a(String.valueOf(eVar instanceof k.a), "mtopRequest")) != null) {
                    aVarA6.d();
                }
            }
            if (aVarE == null && er.a.a.z(fVar.c()) && com.aliexpress.adc.config.e.d.c("enable_use_direct_snapshot_for_embed", true)) {
                String strH = com.aliexpress.adc.config.d.d.h("prerender_activity_id", "300003448");
                String strG = er.a.g(fVar.c());
                if (strG.length() > 0 && w.u(strH, strG, false)) {
                    aVarE = jVar.e(com.aliexpress.adc.utils.w.a.g(fVar.c(), r.g(new String[]{"adc_scenetype", "embed"})));
                    com.aliexpress.adc.utils.d.e("SnapShotChunkProcessor, embed scene, hit direct snapshot, pageId = " + er.a.m(fVar.c()));
                }
            }
            String strB = aVarE != null ? aVarE.b() : null;
            if (aVarE != null && strB != null && strB.length() != 0) {
                AtomicBoolean atomicBoolean = this.i;
                boolean z = atomicBoolean.get();
                AtomicBoolean atomicBoolean2 = this.j;
                if (!z) {
                    byte[] bytes = strB.getBytes(kotlin.text.d.b);
                    kotlin.jvm.internal.i.e(bytes, "this as java.lang.String).getBytes(charset)");
                    eVar.b();
                    eVar.a(bytes, bytes.length);
                    atomicBoolean2.set(true);
                    this.m = aVarE.a();
                    this.q = aVarE.c();
                }
                l.a aVarA12 = q.a("loadFirstChunk");
                if (aVarA12 != null && (aVarA = aVarA12.a("2-1", "stage")) != null && (aVarA2 = aVarA.a(Boolean.valueOf(atomicBoolean.get()), "dataReturned")) != null && (aVarA3 = aVarA2.a(Boolean.valueOf(atomicBoolean2.get()), "usedCacheChunkFlag")) != null) {
                    aVarA3.d();
                }
            }
        }
        h();
    }

    public final void e(Object obj, String str) {
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-248801110")) {
            iSurgeon.surgeon$dispatch("-248801110", new Object[]{this, str, obj});
            return;
        }
        k0.g gVar = this.b;
        if (gVar == null || (jSONObject = gVar.a) == null) {
            return;
        }
        jSONObject.put(str, obj);
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "15210045")) {
            iSurgeon.surgeon$dispatch("15210045", new Object[]{this});
            return;
        }
        try {
            if (AdcConfigManager.a.e("enable_collect_invalid_replace", true)) {
                e(Boolean.TRUE, "adc_invalid_chunk0");
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1389458059") ? ((Boolean) iSurgeon.surgeon$dispatch("1389458059", new Object[]{this})).booleanValue() : this.j.get();
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2110224381")) {
            iSurgeon.surgeon$dispatch("2110224381", new Object[]{this});
        } else {
            e(Integer.valueOf(this.m.getType()), "firstChunkCacheType");
        }
    }

    @Override // ur.d
    public final void onError(int i, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1893422701")) {
            iSurgeon.surgeon$dispatch("1893422701", new Object[]{this, Integer.valueOf(i), str});
            return;
        }
        ur.d.a.a(this, i, str);
        h();
        e(v.a(), "docResponseEndSsr");
    }

    @Override // ur.d
    public final void onResponse(int i, @Nullable Map<String, ? extends List<String>> map) {
        l.a aVarA;
        l.a aVarA2;
        l.a aVarA3;
        l.a aVarA4;
        l.a aVarA5;
        l.a aVarA6;
        l.a aVarA7;
        b.a aVar = b.d;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2015213661")) {
            iSurgeon.surgeon$dispatch("-2015213661", new Object[]{this, Integer.valueOf(i), map});
            return;
        }
        this.n = v.a();
        l.a aVarA8 = q.a("SnapShotChunkProcessor#onResponse");
        if (aVarA8 != null && (aVarA7 = aVarA8.a(JSON.toJSONString(map), "header")) != null) {
            aVarA7.d();
        }
        try {
            e(aVar.c("eagleeye-traceid", map), "traceId");
            e(aVar.c("x-protocol", map), "connectType");
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        e(v.a(), "docResponseStart");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2064201361")) {
            iSurgeon2.surgeon$dispatch("-2064201361", new Object[]{this, Integer.valueOf(i), map});
        } else {
            this.i.set(true);
            AtomicBoolean atomicBoolean = this.l;
            if (i != 200) {
                e(String.valueOf(i), "whiteResponseCode");
                atomicBoolean.set(true);
            } else {
                String str = this.c;
                b bVar = this.e;
                ChunkCacheItem chunkCacheItemG = bVar.g(str, i, map);
                if (chunkCacheItemG != null) {
                    String version = chunkCacheItemG.getVersion();
                    ChunkCacheItem chunkCacheItem = this.d;
                    chunkCacheItem.setVersion(version);
                    chunkCacheItem.setExpiredTime(chunkCacheItemG.getExpiredTime());
                    chunkCacheItem.setCacheKey(chunkCacheItemG.getCacheKey());
                    ur.f fVar = this.a;
                    if (fVar.e()) {
                        this.p = "mock_" + UUID.randomUUID();
                    }
                    boolean z = this.j.get();
                    AtomicBoolean atomicBoolean2 = this.h;
                    if (z && !TextUtils.isEmpty(chunkCacheItem.getVersion()) && !kotlin.jvm.internal.i.a(chunkCacheItem.getVersion(), this.p)) {
                        atomicBoolean2.set(true);
                        FCCCacheType fCCCacheType = this.m;
                        if (fCCCacheType == FCCCacheType.CDN_SNAPSHOT) {
                            this.m = FCCCacheType.CDN_SNAPSHOT_NOT_MATCH;
                        } else if (fCCCacheType == FCCCacheType.UPDATE_SNAPSHOT) {
                            this.m = FCCCacheType.UPDATE_SNAPSHOT_NOT_MATCH;
                        } else if (fCCCacheType == FCCCacheType.PRERENDER_SNAPSHOT) {
                            this.m = FCCCacheType.PRERENDER_SNAPSHOT_NOT_MATCH;
                        }
                        com.aliexpress.adc.utils.d.e("first chunk not match， responseVersion = " + chunkCacheItem.getVersion() + ", cacheVersion = " + this.p);
                        if (this.m == FCCCacheType.CDN_SNAPSHOT_NOT_MATCH && com.aliexpress.adc.config.e.d.c("enable_ssr_snapshot_report_chunk_not_match", true)) {
                            com.aliexpress.adc.monitor.i.a.c(er.a.m(fVar.c()), this.q, aVar.c("eagleeye-traceid", map), this.p, chunkCacheItem.getVersion());
                        }
                    }
                    AtomicBoolean atomicBoolean3 = this.g;
                    atomicBoolean3.set(true);
                    if (StreamingSsrConfig.a.d()) {
                        atomicBoolean.set(bVar.e());
                    }
                    l.a aVarA9 = q.a("processHeader");
                    if (aVarA9 != null && (aVarA3 = aVarA9.a(Boolean.valueOf(bVar.e()), "isInvalidChunk")) != null && (aVarA4 = aVarA3.a(chunkCacheItem.getVersion(), "netHashTag")) != null && (aVarA5 = aVarA4.a(Boolean.valueOf(atomicBoolean3.get()), "needUpdateCache")) != null && (aVarA6 = aVarA5.a(Boolean.valueOf(atomicBoolean2.get()), "needRefreshRender")) != null) {
                        aVarA6.d();
                    }
                    if (atomicBoolean2.get()) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "1472301763")) {
                            iSurgeon3.surgeon$dispatch("1472301763", new Object[]{this});
                        } else {
                            byte[] bytes = "<script>document.getRootNode().activeElement.innerHTML=null;document.head.innerHTML=null</script>".getBytes(kotlin.text.d.b);
                            kotlin.jvm.internal.i.e(bytes, "this as java.lang.String).getBytes(charset)");
                            e eVar = this.k;
                            if (eVar != null) {
                                eVar.a(bytes, bytes.length);
                            }
                            f();
                        }
                        com.aliexpress.adc.config.e eVar2 = com.aliexpress.adc.config.e.d;
                        if (eVar2.c("enable_remove_not_match", true)) {
                            com.aliexpress.adc.prefetch.html.j.a.g(fVar.c());
                        }
                        if (eVar2.c("enable_ignore_write_snapshot", false)) {
                            l.a aVarA10 = q.a("clearCache");
                            if (aVarA10 != null && (aVarA = aVarA10.a(chunkCacheItem.getVersion(), "netHashTag")) != null && (aVarA2 = aVarA.a(this.p, "cacheKey")) != null) {
                                aVarA2.d();
                            }
                            com.aliexpress.adc.prefetch.html.j jVar = com.aliexpress.adc.prefetch.html.j.a;
                            jVar.h(fVar.c());
                            jVar.g(fVar.c());
                        }
                    }
                }
            }
        }
        h();
    }
}
