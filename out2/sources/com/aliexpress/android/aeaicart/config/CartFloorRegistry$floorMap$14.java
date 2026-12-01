package com.aliexpress.android.aeaicart.config;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.viewmodel.floor.f;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.order.ui.OrderSearchActivity;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.i;
import kv1.p;
import lu.b;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class CartFloorRegistry$floorMap$14 extends FunctionReferenceImpl implements p<IGalaxyComponent, b, f> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final CartFloorRegistry$floorMap$14 INSTANCE = new CartFloorRegistry$floorMap$14();

    public CartFloorRegistry$floorMap$14() {
        super(2, f.class, "<init>", "<init>(Lcom/aliexpress/android/galaxy/common/model/IGalaxyComponent;Lcom/aliexpress/android/aeaicart/types/page/PageSharedData;)V", 0);
    }

    @NotNull
    public final f invoke(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull b bVar) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1516529873")) {
            return (f) iSurgeon.surgeon$dispatch("1516529873", new Object[]{this, iGalaxyComponent, bVar});
        }
        i.f(iGalaxyComponent, "p0");
        i.f(bVar, "p1");
        f fVar = new f(iGalaxyComponent, bVar);
        try {
            JSONObject fields = iGalaxyComponent.getFields();
            obj = Result.constructor-impl(fields != null ? fields.toJSONString() : null);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        fVar.f = (String) obj;
        fVar.g = true;
        JSONObject fields2 = iGalaxyComponent.getFields();
        if (i.a(fields2 != null ? fields2.getString("scene") : null, OrderSearchActivity.CLICK_CONTROL_SPM)) {
            Map<String, Object> mapI = bVar.i();
            boolean z = (mapI != null ? mapI.get("searchKeywords") : null) instanceof String;
        }
        return fVar;
    }
}
