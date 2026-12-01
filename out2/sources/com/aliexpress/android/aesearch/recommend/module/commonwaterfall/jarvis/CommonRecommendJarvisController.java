package com.aliexpress.android.aesearch.recommend.module.commonwaterfall.jarvis;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.floor.product.d;
import com.aliexpress.android.aesearch.recommend.module.jarvis.usecase.JarvisRequestUseCase;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import oy.j;
import sy.c;
import sy.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CommonRecommendJarvisController {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final JarvisRequestUseCase a;

    @NotNull
    public final com.aliexpress.android.aesearch.recommend.module.jarvis.usecase.a b;

    @NotNull
    public final kv1.a<Long> c;
    public volatile long d;

    @Nullable
    public d e;

    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.recommend.module.commonwaterfall.jarvis.CommonRecommendJarvisController$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements kv1.a<Long> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Long m416invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "936651938") ? (Long) iSurgeon.surgeon$dispatch("936651938", new Object[]{this}) : Long.valueOf(System.currentTimeMillis());
        }
    }

    public CommonRecommendJarvisController(JarvisRequestUseCase jarvisRequestUseCase) {
        com.aliexpress.android.aesearch.recommend.module.jarvis.usecase.a aVar = new com.aliexpress.android.aesearch.recommend.module.jarvis.usecase.a(null);
        AnonymousClass1 anonymousClass1 = AnonymousClass1.INSTANCE;
        i.f(anonymousClass1, "clock");
        this.a = jarvisRequestUseCase;
        this.b = aVar;
        this.c = anonymousClass1;
    }

    public static final void a(CommonRecommendJarvisController commonRecommendJarvisController, d dVar, JSONObject jSONObject, e eVar) {
        commonRecommendJarvisController.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "387290018")) {
            iSurgeon.surgeon$dispatch("387290018", new Object[]{commonRecommendJarvisController, dVar, jSONObject, eVar});
        } else {
            commonRecommendJarvisController.b.e(new c(eVar.a(), eVar.d(), eVar.c(), jSONObject.getJSONObject("utLogMap"), eVar.a().getBooleanValue("animate"), eVar.a().getLongValue("delayedExposureTime"), ((Number) commonRecommendJarvisController.c.invoke()).longValue(), dVar.f1(), jSONObject.getJSONObject("cardStatus")));
            commonRecommendJarvisController.e = dVar;
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1973882341")) {
            iSurgeon.surgeon$dispatch("1973882341", new Object[]{this});
            return;
        }
        this.d++;
        this.b.a();
        this.e = null;
    }

    @Nullable
    public final a c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1346705761")) {
            return (a) iSurgeon.surgeon$dispatch("1346705761", new Object[]{this});
        }
        com.aliexpress.android.aesearch.recommend.module.jarvis.usecase.a aVar = this.b;
        if (aVar.c()) {
            boolean zD = aVar.d(((Number) this.c.invoke()).longValue());
            c cVarB = aVar.b();
            d dVar = this.e;
            this.e = null;
            if (zD && cVarB != null && dVar != null) {
                return new a(dVar, cVarB);
            }
        }
        return null;
    }

    public final void d(@NotNull d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-89848600")) {
            iSurgeon.surgeon$dispatch("-89848600", new Object[]{this, dVar});
        } else if (this.e == dVar) {
            b();
        }
    }

    public final void e(@NotNull final JSONObject jSONObject, @NotNull final d dVar, @NotNull oy.d dVar2, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "511866147")) {
            iSurgeon.surgeon$dispatch("511866147", new Object[]{this, jSONObject, dVar, dVar2, str});
            return;
        }
        i.f(str, "scenario");
        String strH1 = dVar.h1();
        JSONObject jSONObjectY0 = dVar.y0();
        if (jSONObjectY0 == null) {
            return;
        }
        int iF1 = dVar.f1();
        if (this.a.g(iF1, strH1, str, dVar2.c())) {
            final long j = this.d;
            this.b.a();
            this.e = null;
            this.a.c(strH1);
            this.a.b(new sy.b(strH1, iF1, dVar2.c(), str, jSONObjectY0, jSONObject.getJSONObject("utLogMap")), new l<e, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.commonwaterfall.jarvis.CommonRecommendJarvisController$trigger$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((e) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@Nullable e eVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1042213788")) {
                        iSurgeon2.surgeon$dispatch("-1042213788", new Object[]{this, eVar});
                    } else {
                        if (eVar == null || this.this$0.d != j) {
                            return;
                        }
                        CommonRecommendJarvisController.a(this.this$0, dVar, jSONObject, eVar);
                    }
                }
            });
        }
    }

    @NotNull
    public final j f(@NotNull j jVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "216873892")) {
            return (j) iSurgeon.surgeon$dispatch("216873892", new Object[]{this, jVar});
        }
        i.f(jVar, "signals");
        JSONObject jSONObjectA = this.a.a();
        String jSONString = jSONObjectA != null ? jSONObjectA.toJSONString() : null;
        if (jSONString == null) {
            jSONString = InitSecurityBridge.BLANK_STRING;
        }
        return j.a(jVar, jSONString);
    }
}
