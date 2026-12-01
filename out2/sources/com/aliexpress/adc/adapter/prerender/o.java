package com.aliexpress.adc.adapter.prerender;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.adc.webview.base.prerender.PreRenderCallback;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.module.addon.anc.biz.components.recommend.ANCRecommendListPage;
import com.aliexpress.module.addon.anc.biz.components.recommend.grid.SearchGridAdapter;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nPreRenderSchedule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreRenderSchedule.kt\ncom/aliexpress/adc/adapter/prerender/PreRenderSchedule\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,161:1\n1855#2,2:162\n215#3,2:164\n*S KotlinDebug\n*F\n+ 1 PreRenderSchedule.kt\ncom/aliexpress/adc/adapter/prerender/PreRenderSchedule\n*L\n126#1:162,2\n136#1:164,2\n*E\n"})
public final class o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final f.a a;

    @Nullable
    public final pp.h.b e;

    @NotNull
    public final AtomicBoolean b = new AtomicBoolean(false);

    @NotNull
    public final AtomicBoolean c = new AtomicBoolean(false);

    @NotNull
    public final CopyOnWriteArrayList<a> d = new CopyOnWriteArrayList<>();

    @NotNull
    public final AtomicBoolean f = new AtomicBoolean(false);

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final f.b b;

        @Nullable
        public final JSONObject c;
        public final long d;

        public a(@NotNull String str, @NotNull f.b bVar, @Nullable JSONObject jSONObject, long j) {
            kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
            this.a = str;
            this.b = bVar;
            this.c = jSONObject;
            this.d = j;
        }

        @NotNull
        public final PreRenderCallback a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1072010071") ? (PreRenderCallback) iSurgeon.surgeon$dispatch("1072010071", new Object[]{this}) : this.b;
        }

        @Nullable
        public final JSONObject b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "294587700") ? (JSONObject) iSurgeon.surgeon$dispatch("294587700", new Object[]{this}) : this.c;
        }

        public final long c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1070254854") ? ((Long) iSurgeon.surgeon$dispatch("1070254854", new Object[]{this})).longValue() : this.d;
        }

        @NotNull
        public final String d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1300353518") ? (String) iSurgeon.surgeon$dispatch("1300353518", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1572404596")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1572404596", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if (kotlin.jvm.internal.i.a(this.a, aVar.a) && this.b.equals(aVar.b) && this.c.equals(aVar.c) && this.d == aVar.d) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "744590915")) {
                return ((Integer) iSurgeon.surgeon$dispatch("744590915", new Object[]{this})).intValue();
            }
            int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
            long j = this.d;
            return iHashCode + ((int) (j ^ (j >>> 32)));
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-388226015")) {
                return (String) iSurgeon.surgeon$dispatch("-388226015", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("PreRenderTask(url=");
            sb.append(this.a);
            sb.append(", callBack=");
            sb.append(this.b);
            sb.append(", param=");
            sb.append(this.c);
            sb.append(", startTime=");
            return androidx.appcompat.view.menu.a.b(sb, this.d, ')');
        }
    }

    public o(@NotNull f.a aVar) {
        this.a = aVar;
        cr.d dVar = cr.d.a;
        dVar.b();
        dVar.d(new p(this));
        android.taobao.windvane.extra.uc.o.b().h(new l(this));
        if (com.aliexpress.adc.config.d.d.c("enable_white_cookie", false)) {
            this.e = new pp.h.b();
            ag0.e.e.d(new n(this));
        }
    }

    public static void a(a aVar, o oVar) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-442089315")) {
            iSurgeon.surgeon$dispatch("-442089315", new Object[]{aVar, oVar});
            return;
        }
        kotlin.jvm.internal.i.f(oVar, "this$0");
        try {
            LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("injectJs", com.aliexpress.adc.adapter.prerender.a.a.b(aVar.d())), new Pair("timeout", String.valueOf(com.aliexpress.adc.config.d.d.e(7200000, "default_prerender_period")))});
            JSONObject jSONObjectB = aVar.b();
            if (jSONObjectB != null) {
                for (Map.Entry entry : jSONObjectB.entrySet()) {
                    if (entry.getValue() != null) {
                        Object key = entry.getKey();
                        kotlin.jvm.internal.i.e(key, "it.key");
                        linkedHashMapK.put(key, entry.getValue().toString());
                    }
                }
            }
            obj = Result.constructor-impl(Boolean.valueOf(oVar.a.f(aVar.d(), com.aidc.immortal.a.a, aVar.a(), linkedHashMapK, System.currentTimeMillis() - aVar.c())));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            try {
                j.f(14, "report_" + th2.getMessage(), null, false);
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th3) {
                Result.constructor-impl(kotlin.g.a(th3));
            }
        }
    }

    public final void b(@NotNull a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1146159272")) {
            iSurgeon.surgeon$dispatch("-1146159272", new Object[]{this, aVar});
        } else {
            this.d.add(aVar);
            c();
        }
    }

    public final synchronized void c() {
        final int i = 0;
        synchronized (this) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-275910640")) {
                iSurgeon.surgeon$dispatch("-275910640", new Object[]{this});
                return;
            }
            if (this.d.isEmpty()) {
                return;
            }
            if (this.b.get() && this.c.get() && !this.f.get()) {
                for (final a aVar : this.d) {
                    TaskUtil.l(new Runnable() { // from class: com.aliexpress.adc.adapter.prerender.k
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i) {
                                case 0:
                                    o.a((o.a) aVar, (o) this);
                                    break;
                                default:
                                    ANCRecommendListPage.e((ANCRecommendListPage) aVar, (SearchGridAdapter.a) this);
                                    break;
                            }
                        }
                    });
                }
                this.d.clear();
            }
        }
    }
}
