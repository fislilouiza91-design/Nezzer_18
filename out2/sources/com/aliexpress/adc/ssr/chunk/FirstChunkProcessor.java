package com.aliexpress.adc.ssr.chunk;

import android.text.TextUtils;
import com.ahe.android.hybridengine.q;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.cache.j;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.adc.ssr.StreamingSsrConfig;
import com.aliexpress.adc.utils.l;
import com.aliexpress.adc.utils.v;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class FirstChunkProcessor implements ur.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ur.f a;

    @Nullable
    public final k0.g b;

    @NotNull
    public final String c;

    @NotNull
    public final ChunkCacheItem d;

    @Nullable
    public ChunkCacheItem e;

    @NotNull
    public final b f;

    @NotNull
    public final AtomicBoolean g;

    @NotNull
    public final AtomicBoolean h;

    @NotNull
    public final AtomicBoolean i;

    @NotNull
    public final AtomicBoolean j;

    @NotNull
    public final AtomicBoolean k;

    @Nullable
    public e l;

    @NotNull
    public final kotlin.e m;

    @NotNull
    public final AtomicBoolean n;

    @NotNull
    public FCCCacheType o;
    public Long p;
    public final Long q;

    public FirstChunkProcessor(@NotNull ur.f fVar, @Nullable k0.g gVar) {
        this.a = fVar;
        this.b = gVar;
        String strD = fVar.d();
        this.c = strD;
        this.d = new ChunkCacheItem(strD);
        this.f = new b();
        this.g = new AtomicBoolean(false);
        this.h = new AtomicBoolean(false);
        this.i = new AtomicBoolean(false);
        this.j = new AtomicBoolean(false);
        this.k = new AtomicBoolean(false);
        this.m = kotlin.f.b(new kv1.a<FirstChunkStorage>() { // from class: com.aliexpress.adc.ssr.chunk.FirstChunkProcessor$storage$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final FirstChunkStorage m40invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1978209912")) {
                    return (FirstChunkStorage) iSurgeon.surgeon$dispatch("1978209912", new Object[]{this});
                }
                FirstChunkProcessor firstChunkProcessor = this.this$0;
                return new FirstChunkStorage(firstChunkProcessor.c, firstChunkProcessor.a.a());
            }
        });
        this.n = new AtomicBoolean(false);
        this.o = FCCCacheType.NO_CACHE;
        this.p = v.a();
        this.q = v.a();
    }

    public static void d(FirstChunkProcessor firstChunkProcessor) {
        l.a aVarA;
        l.a aVarA2;
        l.a aVarA3;
        l.a aVarA4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "473608591")) {
            iSurgeon.surgeon$dispatch("473608591", new Object[]{firstChunkProcessor});
            return;
        }
        kotlin.jvm.internal.i.f(firstChunkProcessor, "this$0");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zD = (InstrumentAPI.support(iSurgeon2, "-859160992") ? (FirstChunkStorage) iSurgeon2.surgeon$dispatch("-859160992", new Object[]{firstChunkProcessor}) : (FirstChunkStorage) firstChunkProcessor.m.getValue()).d(firstChunkProcessor.d);
        l.a aVarA5 = q.a("firstChunkCache");
        if (aVarA5 == null || (aVarA = aVarA5.a(ManifestProperty.FetchType.UPDATE, "action")) == null || (aVarA2 = aVarA.a("3-1", "stage")) == null || (aVarA3 = aVarA2.a(Boolean.valueOf(zD), "writeStatus")) == null || (aVarA4 = aVarA3.a(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), "costTime")) == null) {
            return;
        }
        aVarA4.d();
    }

    @Override // ur.d
    public final void a(int i, @NotNull String str) {
        l.a aVarA;
        l.a aVarA2;
        l.a aVarA3;
        l.a aVarA4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1009303894")) {
            iSurgeon.surgeon$dispatch("1009303894", new Object[]{this, Integer.valueOf(i), str});
            return;
        }
        if (!this.g.get()) {
            String strB = this.f.b();
            l.a aVarA5 = q.a("getContentIfNotDetectFirstChunk");
            if (aVarA5 != null && (aVarA3 = aVarA5.a(Integer.valueOf(i), "code")) != null && (aVarA4 = aVarA3.a(strB, "content")) != null) {
                aVarA4.d();
            }
        }
        h();
        e(v.a(), "docResponseEndSsr");
        l.a aVarB = new l.a().b("FirstChunkProcessor#onFinish");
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
        if (InstrumentAPI.support(iSurgeon, "-253929651")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-253929651", new Object[]{this, bArr, Integer.valueOf(i)})).booleanValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-1397156448");
        AtomicBoolean atomicBoolean = this.k;
        AtomicBoolean atomicBoolean2 = this.g;
        b bVar = this.f;
        if (zSupport) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1397156448", new Object[]{this})).booleanValue();
        } else if (atomicBoolean2.get() || !this.n.get()) {
            zBooleanValue = false;
        } else {
            l.a aVarA3 = q.a("processInvalidChunk");
            if (aVarA3 != null && (aVarA = aVarA3.a(Boolean.valueOf(bVar.e()), "hashTagIsValid")) != null && (aVarA2 = aVarA.a(Boolean.valueOf(atomicBoolean.get()), "needRenderRefresh")) != null) {
                aVarA2.d();
            }
            if (atomicBoolean.get()) {
                byte[] bytes = "<script>document.getRootNode().activeElement.innerHTML=null;document.head.innerHTML=null</script>".getBytes(kotlin.text.d.b);
                kotlin.jvm.internal.i.e(bytes, "this as java.lang.String).getBytes(charset)");
                e eVar2 = this.l;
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
            if (InstrumentAPI.support(iSurgeon3, "-970627256")) {
                return ((Boolean) iSurgeon3.surgeon$dispatch("-970627256", new Object[]{this, bArr, Integer.valueOf(i)})).booleanValue();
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
                        Long l = this.q;
                        kotlin.jvm.internal.i.e(l, "startRequestTime");
                        e(Long.valueOf(jLongValue - l.longValue()), "chunk1");
                        long jLongValue2 = lA.longValue();
                        Long l2 = this.p;
                        kotlin.jvm.internal.i.e(l2, "startResponseTime");
                        e(Long.valueOf(jLongValue2 - l2.longValue()), "chunk1Delta");
                        if (this.i.get()) {
                            e eVar3 = this.l;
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
                        if (bArrC != null && atomicBoolean.get() && (eVar = this.l) != null) {
                            eVar.a(bArrC, bArrC.length);
                        }
                        if (this.h.get()) {
                            this.d.setContent(strD);
                            j.a.b(1000L, new androidx.activity.i(this, 2));
                        }
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "-164529324")) {
                            iSurgeon4.surgeon$dispatch("-164529324", new Object[]{this});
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
        String content;
        String cacheKey;
        l.a aVarA;
        l.a aVarA2;
        l.a aVarA3;
        l.a aVarA4;
        l.a aVarA5;
        l.a aVarA6;
        l.a aVarA7;
        l.a aVarA8;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "383886760")) {
            iSurgeon.surgeon$dispatch("383886760", new Object[]{this, eVar, fVar});
            return;
        }
        this.p = v.a();
        l.a aVarA9 = q.a("begin to load first chunk");
        if (aVarA9 != null && (aVarA7 = aVarA9.a("1", "stage")) != null && (aVarA8 = aVarA7.a(Thread.currentThread().getName(), "thread")) != null) {
            aVarA8.d();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "71513297")) {
            ((Boolean) iSurgeon2.surgeon$dispatch("71513297", new Object[]{this, fVar, eVar})).getClass();
        } else {
            this.l = eVar;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1924116672")) {
                content = (String) iSurgeon3.surgeon$dispatch("1924116672", new Object[]{this});
            } else {
                ISurgeon iSurgeon4 = $surgeonFlag;
                ChunkCacheItem chunkCacheItemC = (InstrumentAPI.support(iSurgeon4, "-859160992") ? (FirstChunkStorage) iSurgeon4.surgeon$dispatch("-859160992", new Object[]{this}) : (FirstChunkStorage) this.m.getValue()).c();
                this.e = chunkCacheItemC;
                content = (chunkCacheItemC == null || chunkCacheItemC.isExpired() || !chunkCacheItemC.isValid()) ? null : chunkCacheItemC.getContent();
            }
            l.a aVarA10 = q.a("firstChunkCache");
            if (aVarA10 != null && (aVarA4 = aVarA10.a("read", "action")) != null && (aVarA5 = aVarA4.a("2", "stage")) != null) {
                ChunkCacheItem chunkCacheItem = this.e;
                l.a aVarA11 = aVarA5.a(chunkCacheItem != null ? Boolean.valueOf(chunkCacheItem.isValid()) : "false", "isValid");
                if (aVarA11 != null && (aVarA6 = aVarA11.a(this.c, DialogData.ActionBtn.ACTION_URL)) != null) {
                    aVarA6.d();
                }
            }
            ChunkCacheItem chunkCacheItem2 = this.e;
            if (chunkCacheItem2 == null || (cacheKey = chunkCacheItem2.getCacheKey()) == null) {
                cacheKey = InitSecurityBridge.BLANK_STRING;
            }
            if (cacheKey.length() > 0) {
                fVar.b().put("x-fcc-key", cacheKey);
            }
            if (content != null) {
                AtomicBoolean atomicBoolean = this.j;
                boolean z = atomicBoolean.get();
                AtomicBoolean atomicBoolean2 = this.k;
                if (!z) {
                    byte[] bytes = content.getBytes(kotlin.text.d.b);
                    kotlin.jvm.internal.i.e(bytes, "this as java.lang.String).getBytes(charset)");
                    eVar.b();
                    eVar.a(bytes, bytes.length);
                    atomicBoolean2.set(true);
                    this.o = FCCCacheType.DISK_CACHE;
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
        if (InstrumentAPI.support(iSurgeon, "1086038226")) {
            iSurgeon.surgeon$dispatch("1086038226", new Object[]{this, str, obj});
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
        if (InstrumentAPI.support(iSurgeon, "-168952731")) {
            iSurgeon.surgeon$dispatch("-168952731", new Object[]{this});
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
        return InstrumentAPI.support(iSurgeon, "-24620701") ? ((Boolean) iSurgeon.surgeon$dispatch("-24620701", new Object[]{this})).booleanValue() : this.k.get();
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "878165134")) {
            iSurgeon.surgeon$dispatch("878165134", new Object[]{this});
        } else {
            e(Integer.valueOf(this.o.getType()), "firstChunkCacheType");
        }
    }

    @Override // ur.d
    public final void onError(int i, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1609935509")) {
            iSurgeon.surgeon$dispatch("1609935509", new Object[]{this, Integer.valueOf(i), str});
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
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1996266443")) {
            iSurgeon.surgeon$dispatch("1996266443", new Object[]{this, Integer.valueOf(i), map});
            return;
        }
        this.p = v.a();
        l.a aVarA6 = q.a("FirstChunkProcessor#onResponse");
        if (aVarA6 != null && (aVarA5 = aVarA6.a(JSON.toJSONString(map), "header")) != null) {
            aVarA5.d();
        }
        try {
            b.a aVar = b.d;
            e(aVar.c("eagleeye-traceid", map), "traceId");
            e(aVar.c("x-protocol", map), "connectType");
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        e(v.a(), "docResponseStart");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "769532999")) {
            iSurgeon2.surgeon$dispatch("769532999", new Object[]{this, Integer.valueOf(i), map});
            return;
        }
        this.j.set(true);
        AtomicBoolean atomicBoolean = this.n;
        if (i != 200) {
            e(String.valueOf(i), "whiteResponseCode");
            atomicBoolean.set(true);
            return;
        }
        String str = this.c;
        b bVar = this.f;
        ChunkCacheItem chunkCacheItemG = bVar.g(str, i, map);
        if (chunkCacheItemG == null) {
            return;
        }
        String version = chunkCacheItemG.getVersion();
        ChunkCacheItem chunkCacheItem = this.d;
        chunkCacheItem.setVersion(version);
        chunkCacheItem.setExpiredTime(chunkCacheItemG.getExpiredTime());
        chunkCacheItem.setCacheKey(chunkCacheItemG.getCacheKey());
        boolean z = this.k.get();
        AtomicBoolean atomicBoolean2 = this.i;
        if (z && !TextUtils.isEmpty(chunkCacheItem.getVersion())) {
            String version2 = chunkCacheItem.getVersion();
            ChunkCacheItem chunkCacheItem2 = this.e;
            if (!kotlin.jvm.internal.i.a(version2, chunkCacheItem2 != null ? chunkCacheItem2.getVersion() : null)) {
                atomicBoolean2.set(true);
                this.o = FCCCacheType.DISK_CACHE_NOT_MATCH;
            }
        }
        AtomicBoolean atomicBoolean3 = this.h;
        atomicBoolean3.set(true);
        if (StreamingSsrConfig.a.d()) {
            atomicBoolean.set(bVar.e());
        }
        l.a aVarA7 = q.a("processHeader");
        if (aVarA7 != null && (aVarA = aVarA7.a(Boolean.valueOf(bVar.e()), "isInvalidChunk")) != null) {
            ChunkCacheItem chunkCacheItem3 = this.e;
            l.a aVarA8 = aVarA.a(chunkCacheItem3 != null ? chunkCacheItem3.getVersion() : null, "cacheHashTag");
            if (aVarA8 != null) {
                ChunkCacheItem chunkCacheItem4 = this.e;
                l.a aVarA9 = aVarA8.a(chunkCacheItem4 != null ? chunkCacheItem4.getCacheKey() : null, "cacheKey");
                if (aVarA9 != null && (aVarA2 = aVarA9.a(chunkCacheItem.getVersion(), "netHashTag")) != null && (aVarA3 = aVarA2.a(Boolean.valueOf(atomicBoolean3.get()), "needUpdateCache")) != null && (aVarA4 = aVarA3.a(Boolean.valueOf(atomicBoolean2.get()), "needRefreshRender")) != null) {
                    aVarA4.d();
                }
            }
        }
        if (atomicBoolean2.get()) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1381919643")) {
                iSurgeon3.surgeon$dispatch("1381919643", new Object[]{this});
            } else {
                byte[] bytes = "<script>document.getRootNode().activeElement.innerHTML=null;document.head.innerHTML=null</script>".getBytes(kotlin.text.d.b);
                kotlin.jvm.internal.i.e(bytes, "this as java.lang.String).getBytes(charset)");
                e eVar = this.l;
                if (eVar != null) {
                    eVar.a(bytes, bytes.length);
                }
                f();
            }
        }
        h();
    }
}
