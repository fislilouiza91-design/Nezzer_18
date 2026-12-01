package com.aliexpress.android.placeorder.usecase.floors;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.Iterator;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IGalaxyComponent a;

    @NotNull
    public final com.aliexpress.android.placeorder.viewmodel.g b;

    public g(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull com.aliexpress.android.placeorder.viewmodel.g gVar) {
        kotlin.jvm.internal.i.f(iGalaxyComponent, AHEWrapperView.DATA);
        this.a = iGalaxyComponent;
        this.b = gVar;
    }

    public final boolean a(@NotNull e80.a.j jVar) {
        IGalaxyComponent iGalaxyComponent;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-703830591")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-703830591", new Object[]{this, jVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(jVar, "event");
        if (kotlin.jvm.internal.i.a(jVar.c(), "sa_pickup_time_select_event") && jVar.b() == 10092) {
            Object objA = jVar.a();
            Map map = objA instanceof Map ? (Map) objA : null;
            if (map != null) {
                Iterator it = map.entrySet().iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    iGalaxyComponent = this.a;
                    if (!zHasNext) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    iGalaxyComponent.writeFields((String) entry.getKey(), entry.getValue());
                }
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1707085666")) {
                    iSurgeon2.surgeon$dispatch("-1707085666", new Object[]{this, "ShippingPickup"});
                } else {
                    iGalaxyComponent.record();
                    this.b.b().d(new e80.c.a(new f90.a(iGalaxyComponent, "ShippingPickup")));
                }
                return true;
            }
        }
        return false;
    }
}
