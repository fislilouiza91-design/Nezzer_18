package com.aliexpress.adc.ssr.chunk;

import aa0.g0;
import android.net.Uri;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.adc.cache.j;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g implements ur.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a f = new a();

    @NotNull
    public static final ConcurrentHashMap<String, String> g = new ConcurrentHashMap<>();

    @NotNull
    public final ur.f a;

    @NotNull
    public final String b;
    public boolean c;
    public boolean d = true;

    @NotNull
    public final ByteArrayOutputStream e = new ByteArrayOutputStream();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final String a(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "169452334")) {
                return (String) iSurgeon.surgeon$dispatch("169452334", new Object[]{this, str});
            }
            kotlin.jvm.internal.i.f(str, "pageId");
            return g.g.get(str);
        }
    }

    public g(@NotNull ur.f fVar) {
        this.a = fVar;
        this.b = fVar.d();
    }

    public static void d(g gVar, ChunkCacheItem chunkCacheItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "231282884")) {
            iSurgeon.surgeon$dispatch("231282884", new Object[]{gVar, chunkCacheItem});
            return;
        }
        kotlin.jvm.internal.i.f(gVar, "this$0");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strA = gVar.a.a();
        if (strA.length() == 0) {
            strA = com.aliexpress.adc.ssr.chunk.a.a.a(gVar.b);
        }
        d.a.d(strA, chunkCacheItem.getCacheKey());
        i.a.c(strA, chunkCacheItem.getVersion());
        com.aliexpress.adc.utils.d.p("PreRenderProcessor processHeader, fccKey = " + chunkCacheItem.getCacheKey() + ", hashTag = " + chunkCacheItem.getVersion() + " , costTime = " + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public static void e(g gVar, int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "844163811")) {
            iSurgeon.surgeon$dispatch("844163811", new Object[]{gVar, Integer.valueOf(i), str});
            return;
        }
        kotlin.jvm.internal.i.f(gVar, "this$0");
        HashMap map = new HashMap();
        map.put(DialogData.ActionBtn.ACTION_URL, gVar.b);
        map.put(INoCaptchaComponent.status, "false");
        map.put("failType", String.valueOf(i));
        map.put("isForegroundApp", String.valueOf(com.aliexpress.framework.base.g.g().j()));
        map.put("errorMsg", str);
        ke.i.v("ADCPreRenderHitStatus", "container_pha", map);
    }

    @Override // ur.d
    public final void a(int i, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-585392050")) {
            iSurgeon.surgeon$dispatch("-585392050", new Object[]{this, Integer.valueOf(i), str});
            return;
        }
        com.aliexpress.adc.utils.d.p("PreRenderProcessor onFinish , code = " + i + ", msg = " + str);
        if (this.c && this.d) {
            byte[] byteArray = this.e.toByteArray();
            kotlin.jvm.internal.i.e(byteArray, "byteArrayOutputStream.toByteArray()");
            String str2 = new String(byteArray, kotlin.text.d.b);
            if (str2.length() > 0 && w.u(str2, "stream-end", false)) {
                ConcurrentHashMap<String, String> concurrentHashMap = g;
                Uri uri = Uri.parse(this.b);
                kotlin.jvm.internal.i.e(uri, "parse(url)");
                concurrentHashMap.put(er.a.m(uri), str2);
                com.aliexpress.adc.utils.d.p("PreRenderProcessor onFinish, save data success");
            }
            f();
        }
    }

    @Override // ur.d
    public final boolean b(int i, @Nullable byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "872424277")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("872424277", new Object[]{this, bArr, Integer.valueOf(i)})).booleanValue();
        }
        try {
            if (this.d && bArr != null) {
                this.e.write(bArr);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        return false;
    }

    @Override // ur.d
    public final void c(@NotNull e eVar, @NotNull ur.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2054945712")) {
            iSurgeon.surgeon$dispatch("2054945712", new Object[]{this, eVar, fVar});
        } else {
            com.aliexpress.adc.utils.d.p("PreRenderProcessor onRequest");
            this.d = com.aliexpress.adc.config.d.d.c("enable_save_html_cache", true);
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1251736863")) {
            iSurgeon.surgeon$dispatch("-1251736863", new Object[]{this});
            return;
        }
        if (this.d) {
            try {
                wy1.d.c(this.e);
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }

    @Override // ur.d
    public final void onError(final int i, @NotNull final String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2043736931")) {
            iSurgeon.surgeon$dispatch("-2043736931", new Object[]{this, Integer.valueOf(i), str});
            return;
        }
        com.aliexpress.adc.utils.d.p("PreRenderProcessor onError , code = " + i + ", msg = " + str);
        f();
        if (com.aliexpress.adc.config.d.d.c("enable_retry_prerender_when_error", true)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pageUrl", this.b);
            EventCenter.b().d(EventBean.build(EventType.build("adc_prerender_error_event", 267399184), jSONObject));
        }
        TaskUtil.j(new Runnable() { // from class: com.aliexpress.adc.ssr.chunk.f
            @Override // java.lang.Runnable
            public final void run() {
                g.e(this.a, i, str);
            }
        }, "reportRenderHitStatus");
    }

    @Override // ur.d
    public final void onResponse(int i, @Nullable Map<String, ? extends List<String>> map) {
        ChunkCacheItem chunkCacheItemG;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1657405997")) {
            iSurgeon.surgeon$dispatch("-1657405997", new Object[]{this, Integer.valueOf(i), map});
            return;
        }
        com.aliexpress.adc.utils.d.p("PreRenderProcessor onResponse , code = " + i);
        this.c = i == 200;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1570055487")) {
            iSurgeon2.surgeon$dispatch("1570055487", new Object[]{this, Integer.valueOf(i), map});
        } else if (i == 200 && (chunkCacheItemG = new b().g(this.b, i, map)) != null) {
            j.a.b(2000L, new g0(this, chunkCacheItemG, 1));
        }
    }
}
