package com.aliexpress.android.placeorder.usecase.half;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.repo.q;
import com.aliexpress.android.placeorder.types.RenderParams;
import com.aliexpress.android.placeorder.types.half.SemiRenderSource;
import com.aliexpress.android.placeorder.viewmodel.half.SemiRenderViewModel$loadSemi$1;
import com.taobao.tao.log.TLog;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.y;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final q a;

    @NotNull
    public final com.aliexpress.android.placeorder.usecase.d b;

    @NotNull
    public final kv1.a<Boolean> c;

    public e(q qVar, com.aliexpress.android.placeorder.usecase.d dVar) {
        SemiRenderUseCase$1 semiRenderUseCase$1 = new kv1.a<Boolean>() { // from class: com.aliexpress.android.placeorder.usecase.half.SemiRenderUseCase$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Boolean m934invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1347995668") ? (Boolean) iSurgeon.surgeon$dispatch("1347995668", new Object[]{this}) : Boolean.valueOf(b80.c.a.b());
            }
        };
        kotlin.jvm.internal.i.f(dVar, "parseIntentUseCase");
        kotlin.jvm.internal.i.f(semiRenderUseCase$1, "enableSemiDisplay");
        this.a = qVar;
        this.b = dVar;
        this.c = semiRenderUseCase$1;
    }

    public final void a(@NotNull Map map, @NotNull String str, @NotNull SemiRenderViewModel$loadSemi$1 semiRenderViewModel$loadSemi$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2003141695")) {
            iSurgeon.surgeon$dispatch("-2003141695", new Object[]{this, map, str, semiRenderViewModel$loadSemi$1});
            return;
        }
        kotlin.jvm.internal.i.f(map, "routeParams");
        kotlin.jvm.internal.i.f(str, "contextID");
        RenderParams renderParamsB = this.b.b(str, map);
        RenderParams renderParamsCopy = renderParamsB.copy((32751 & 1) != 0 ? renderParamsB.shippingAddressId : null, (32751 & 2) != 0 ? renderParamsB.orderFrom : null, (32751 & 4) != 0 ? renderParamsB.items : null, (32751 & 8) != 0 ? renderParamsB.semiDisplay : true, (32751 & 16) != 0 ? renderParamsB.requestWithStream : false, (32751 & 32) != 0 ? renderParamsB.shippingMethodType : null, (32751 & 64) != 0 ? renderParamsB.pageId : null, (32751 & 128) != 0 ? renderParamsB.stepMode : null, (32751 & 256) != 0 ? renderParamsB.bundleId : null, (32751 & 512) != 0 ? renderParamsB.bundleItemsJsonStr : null, (32751 & 1024) != 0 ? renderParamsB.needSemiDisplay : true, (32751 & 2048) != 0 ? renderParamsB.enablePreloadFromCart : false, (32751 & 4096) != 0 ? renderParamsB.enablePreloadFromDetail : false, (32751 & 8192) != 0 ? renderParamsB.enablePreloadSemi : false, (32751 & 16384) != 0 ? renderParamsB.ext : null);
        boolean zBooleanValue = ((Boolean) this.c.invoke()).booleanValue();
        b("stage=FETCH_START enabled=" + zBooleanValue + " contextID=" + str + " routeKeys=" + y.d0(map.keySet()));
        if (!zBooleanValue) {
            b("stage=GATE result=SKIP reason=enableSemiDisplay_false");
            semiRenderViewModel$loadSemi$1.invoke((Object) null);
        } else {
            JSONObject jSONObjectA = this.a.a(renderParamsCopy);
            b("stage=FETCH_RESULT result=".concat(jSONObjectA == null ? "MISS" : "HIT"));
            semiRenderViewModel$loadSemi$1.invoke(jSONObjectA != null ? new f80.c(jSONObjectA, SemiRenderSource.CACHE) : null);
        }
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "323830982")) {
            iSurgeon.surgeon$dispatch("323830982", new Object[]{this, str});
            return;
        }
        try {
            TLog.logi("SemiPrefetch", str);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
