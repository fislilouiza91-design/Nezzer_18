package com.aliexpress.adc.ssr.debug;

import android.net.Uri;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.ssr.chunk.b;
import com.aliexpress.adc.utils.v;
import com.aliexpress.android.placeorder.types.DialogData;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import k0.g;
import kotlin.Result;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ur.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SSRTransferDebug implements d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public a a;

    @NotNull
    public final e b = f.b(new kv1.a<ByteArrayOutputStream>() { // from class: com.aliexpress.adc.ssr.debug.SSRTransferDebug$byteArrayOutputStream$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final ByteArrayOutputStream m43invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1851102369") ? (ByteArrayOutputStream) iSurgeon.surgeon$dispatch("1851102369", new Object[]{this}) : new ByteArrayOutputStream();
        }
    });

    @Nullable
    public g c;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public Long a;

        @NotNull
        public JSONObject b;

        @Nullable
        public String c;

        @Nullable
        public Long d;

        @Nullable
        public Long e;

        @Nullable
        public Long f;

        @Nullable
        public Long g;

        @Nullable
        public Long h;

        @Nullable
        public g i;
        public Long j;

        public final void a(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "538234674")) {
                iSurgeon.surgeon$dispatch("538234674", new Object[]{this, str});
                return;
            }
            try {
                Long lA = v.a();
                boolean zEquals = str.equals("chunk2");
                JSONObject jSONObject = this.b;
                Object objPut = null;
                if (zEquals) {
                    Long l = this.d;
                    if (l != null) {
                        jSONObject.put(str.concat("Delta"), Long.valueOf(lA.longValue() - l.longValue()));
                        long jLongValue = lA.longValue();
                        Long l2 = this.j;
                        i.e(l2, "requestTime");
                        jSONObject.put(str, Long.valueOf(jLongValue - l2.longValue()));
                        this.f = Long.valueOf(System.currentTimeMillis());
                        objPut = l.a;
                    }
                } else if (str.equals("chunk3")) {
                    Long l3 = this.e;
                    if (l3 != null) {
                        jSONObject.put(str.concat("Delta"), Long.valueOf(lA.longValue() - l3.longValue()));
                        long jLongValue2 = lA.longValue();
                        Long l4 = this.j;
                        i.e(l4, "requestTime");
                        jSONObject.put(str, Long.valueOf(jLongValue2 - l4.longValue()));
                        this.g = Long.valueOf(System.currentTimeMillis());
                        objPut = l.a;
                    }
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    i.e(lA, "currentTime");
                    objPut = jSONObject.put(str, Long.valueOf(jCurrentTimeMillis - lA.longValue()));
                }
                Result.constructor-impl(objPut);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1186740794")) {
                iSurgeon.surgeon$dispatch("-1186740794", new Object[]{this});
            } else {
                this.j = v.a();
            }
        }

        public final void c(@Nullable Map<String, ? extends List<String>> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "814605931")) {
                iSurgeon.surgeon$dispatch("814605931", new Object[]{this, map});
                return;
            }
            d(map);
            try {
                d(map);
                JSONObject jSONObject = this.b;
                long jCurrentTimeMillis = System.currentTimeMillis();
                Long l = this.a;
                i.e(l, "startTime");
                jSONObject.put("adc_response", Long.valueOf(jCurrentTimeMillis - l.longValue()));
                System.currentTimeMillis();
                this.h = Long.valueOf(System.currentTimeMillis());
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }

        public final void d(Map<String, ? extends List<String>> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-250581821")) {
                iSurgeon.surgeon$dispatch("-250581821", new Object[]{this, map});
                return;
            }
            try {
                String strC = b.d.c("eagleeye-traceid", map);
                Result.constructor-impl(strC != null ? this.b.put("traceId", strC) : null);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }

        public final void e() {
            char c;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1489235150")) {
                iSurgeon.surgeon$dispatch("1489235150", new Object[]{this});
                return;
            }
            Long l = this.g;
            Long l2 = this.f;
            Long l3 = this.d;
            Long l4 = this.e;
            Long l5 = this.h;
            JSONObject jSONObject = this.b;
            if (l == null || l2 == null || l3 == null || l4 == null || l5 == null) {
                c = 0;
                com.aliexpress.adc.utils.d.l("gap: " + l2 + ':' + l + ':' + l3 + ':' + l4 + ':' + l5);
            } else {
                c = 0;
                if (l.longValue() >= l2.longValue()) {
                    jSONObject.put("gapChunk2Chunk3", Long.valueOf(l4.longValue() - l2.longValue()));
                    jSONObject.put("flag", 1);
                    jSONObject.put("totalChunkTime", Long.valueOf(l.longValue() - l5.longValue()));
                } else if (l.longValue() < l2.longValue()) {
                    jSONObject.put("gapChunk2Chunk3", Long.valueOf(l2.longValue() - l4.longValue()));
                    jSONObject.put("totalChunkTime", Long.valueOf(l2.longValue() - l5.longValue()));
                    jSONObject.put("flag", 0);
                }
                jSONObject.put("transChunk3Start", l4);
                jSONObject.put("transChunk3End", l);
                jSONObject.put("transChunk2Start", l3);
                jSONObject.put("transChunk2End", l2);
                jSONObject.put("totalTimeEnd", Long.valueOf(System.currentTimeMillis() - l5.longValue()));
            }
            g gVar = this.i;
            if (gVar != null) {
                gVar.a.putAll(jSONObject);
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "544560269")) {
                Object[] objArr = new Object[1];
                objArr[c] = this;
                iSurgeon2.surgeon$dispatch("544560269", objArr);
            } else {
                com.aliexpress.adc.utils.d.A("gap: " + this.c + ": " + jSONObject.toJSONString());
            }
        }

        public final void f() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "842535613")) {
                iSurgeon.surgeon$dispatch("842535613", new Object[]{this});
            } else if (this.d == null) {
                this.d = Long.valueOf(System.currentTimeMillis());
            }
        }

        public final void g() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-964918850")) {
                iSurgeon.surgeon$dispatch("-964918850", new Object[]{this});
            } else if (this.e == null) {
                this.e = Long.valueOf(System.currentTimeMillis());
            }
        }

        public final void h(@Nullable g gVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1571512368")) {
                iSurgeon.surgeon$dispatch("1571512368", new Object[]{this, gVar});
            } else {
                this.i = gVar;
            }
        }
    }

    @Override // ur.d
    public final void a(int i, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-391666331")) {
            iSurgeon.surgeon$dispatch("-391666331", new Object[]{this, Integer.valueOf(i), str});
            return;
        }
        a aVar = this.a;
        if (aVar != null) {
            aVar.e();
        }
    }

    @Override // ur.d
    public final boolean b(int i, @Nullable byte[] bArr) throws IOException {
        a aVar;
        a aVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "31745694")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("31745694", new Object[]{this, bArr, Integer.valueOf(i)})).booleanValue();
        }
        if (this.a != null && bArr != null && i > 0) {
            d().write(bArr);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "974505519")) {
                iSurgeon2.surgeon$dispatch("974505519", new Object[]{this});
            } else {
                try {
                    byte[] byteArray = d().toByteArray();
                    i.e(byteArray, "byteArrayOutputStream.toByteArray()");
                    String str = new String(byteArray, kotlin.text.d.b);
                    if (w.u(str, "window.__PERFORMANCE__ = window.__PERFORMANCE__.concat([[\"clientChunk2RenderStart\", Date.now()]]);", false) && (aVar2 = this.a) != null) {
                        aVar2.f();
                    }
                    if (w.u(str, "window.__clientChunk2RenderEnd__ = Date.now();", false)) {
                        d().reset();
                        a aVar3 = this.a;
                        if (aVar3 != null) {
                            aVar3.a("chunk2");
                        }
                    }
                    if (w.u(str, "window.__PERFORMANCE__ = window.__PERFORMANCE__.concat([[\"clientChunk3RenderStart\", Date.now()]]);", false) && (aVar = this.a) != null) {
                        aVar.g();
                    }
                    if (w.u(str, "window.__clientChunk3RenderEnd__ = Date.now();", false)) {
                        d().reset();
                        a aVar4 = this.a;
                        if (aVar4 != null) {
                            aVar4.a("chunk3");
                        }
                    }
                    Result.constructor-impl(l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
            }
        }
        return false;
    }

    @Override // ur.d
    public final void c(@NotNull com.aliexpress.adc.ssr.chunk.e eVar, @NotNull ur.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1016600007")) {
            iSurgeon.surgeon$dispatch("-1016600007", new Object[]{this, eVar, fVar});
            return;
        }
        if (this.a == null) {
            String strD = fVar.d();
            i.f(strD, DialogData.ActionBtn.ACTION_URL);
            a aVar = new a();
            aVar.a = v.a();
            JSONObject jSONObject = new JSONObject();
            aVar.b = jSONObject;
            aVar.j = v.a();
            try {
                Uri uri = Uri.parse(strD);
                i.e(uri, "parse(url)");
                String strM = er.a.m(uri);
                aVar.c = strM;
                Result.constructor-impl(jSONObject.put("pageId", strM));
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
            aVar.h(this.c);
            aVar.b();
            this.a = aVar;
        }
    }

    public final ByteArrayOutputStream d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1911830023") ? (ByteArrayOutputStream) iSurgeon.surgeon$dispatch("-1911830023", new Object[]{this}) : (ByteArrayOutputStream) this.b.getValue();
    }

    public final void e(@Nullable g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "177357545")) {
            iSurgeon.surgeon$dispatch("177357545", new Object[]{this, gVar});
        } else {
            this.c = gVar;
        }
    }

    @Override // ur.d
    public final void onError(int i, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1760393050")) {
            iSurgeon.surgeon$dispatch("-1760393050", new Object[]{this, Integer.valueOf(i), str});
        } else {
            d.a.a(this, i, str);
        }
    }

    @Override // ur.d
    public final void onResponse(int i, @Nullable Map<String, ? extends List<String>> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1374062116")) {
            iSurgeon.surgeon$dispatch("-1374062116", new Object[]{this, Integer.valueOf(i), map});
            return;
        }
        if (i != 200) {
            this.a = null;
            return;
        }
        a aVar = this.a;
        if (aVar != null) {
            aVar.c(map);
        }
    }
}
