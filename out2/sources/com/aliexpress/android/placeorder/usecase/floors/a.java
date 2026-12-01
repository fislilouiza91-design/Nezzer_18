package com.aliexpress.android.placeorder.usecase.floors;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.types.clearance.AsyncTrigger;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IGalaxyComponent a;

    @NotNull
    public final com.aliexpress.android.placeorder.viewmodel.g b;

    public a(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull com.aliexpress.android.placeorder.viewmodel.g gVar) {
        kotlin.jvm.internal.i.f(iGalaxyComponent, AHEWrapperView.DATA);
        this.a = iGalaxyComponent;
        this.b = gVar;
    }

    public final void a(int i) {
        Object obj;
        AsyncTrigger asyncTrigger;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-971521156")) {
            iSurgeon.surgeon$dispatch("-971521156", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        com.aliexpress.android.placeorder.viewmodel.g gVar = this.b;
        IGalaxyComponent iGalaxyComponent = this.a;
        if (i == -1) {
            iGalaxyComponent.record();
            gVar.b().d(new e80.c.a(new f90.a(iGalaxyComponent, "clearance.edit")));
            return;
        }
        JSONObject fields = iGalaxyComponent.getFields();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-950956960")) {
            asyncTrigger = (AsyncTrigger) iSurgeon2.surgeon$dispatch("-950956960", new Object[]{this, fields});
        } else {
            JSONObject jSONObject = fields != null ? fields.getJSONObject("asyncTrigger") : null;
            if (jSONObject == null) {
                asyncTrigger = null;
            } else {
                try {
                    obj = Result.constructor-impl((AsyncTrigger) JSON.toJavaObject(jSONObject, AsyncTrigger.class));
                } catch (Throwable th) {
                    obj = Result.constructor-impl(kotlin.g.a(th));
                }
                asyncTrigger = (AsyncTrigger) (Result.isFailure-impl(obj) ? null : obj);
            }
        }
        if (asyncTrigger != null && asyncTrigger.isRetainCouponTrigger()) {
            iGalaxyComponent.record();
            iGalaxyComponent.writeFields("actionType", asyncTrigger.actionType);
            gVar.b().d(new e80.c.a(new f90.a(iGalaxyComponent, "clearance.retain")));
        }
    }
}
