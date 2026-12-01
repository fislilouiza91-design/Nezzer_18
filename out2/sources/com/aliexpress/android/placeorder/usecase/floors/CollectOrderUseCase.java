package com.aliexpress.android.placeorder.usecase.floors;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CollectOrderUseCase {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IGalaxyComponent a;

    @NotNull
    public final com.aliexpress.android.placeorder.viewmodel.g b;

    public CollectOrderUseCase(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull com.aliexpress.android.placeorder.viewmodel.g gVar) {
        kotlin.jvm.internal.i.f(iGalaxyComponent, AHEWrapperView.DATA);
        this.a = iGalaxyComponent;
        this.b = gVar;
    }

    public final void a(@Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1950937470")) {
            iSurgeon.surgeon$dispatch("-1950937470", new Object[]{this, jSONObject, jSONObject2});
        } else {
            if (jSONObject == null) {
                return;
            }
            final JSONArray jSONArray = new JSONArray();
            jSONArray.add(jSONObject2);
            b("AddRecmdItem2Order", new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.placeorder.usecase.floors.CollectOrderUseCase$addOn$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m922invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m922invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1870720057")) {
                        iSurgeon2.surgeon$dispatch("-1870720057", new Object[]{this});
                    } else {
                        this.this$0.a.writeFields("collectItems", jSONArray);
                    }
                }
            });
            c();
        }
    }

    public final void b(String str, kv1.a<kotlin.l> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1538847648")) {
            iSurgeon.surgeon$dispatch("-1538847648", new Object[]{this, str, aVar});
            return;
        }
        IGalaxyComponent iGalaxyComponent = this.a;
        iGalaxyComponent.record();
        aVar.invoke();
        this.b.b().d(new e80.c.a(new f90.a(iGalaxyComponent, str)));
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2041926929")) {
            iSurgeon.surgeon$dispatch("2041926929", new Object[]{this});
            return;
        }
        ke.f fVarE = this.b.e();
        if (fVarE == null) {
            return;
        }
        ke.i.E(fVarE.getPage(), "collect_add_click", ke.i.j(fVarE, fVarE.getSPM_B(), "collect_add_click", (String) null), (Map) null);
    }

    public final void d(@Nullable final JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1976405941")) {
            iSurgeon.surgeon$dispatch("1976405941", new Object[]{this, jSONArray});
        } else {
            if (jSONArray.isEmpty()) {
                return;
            }
            b("collect_order.select", new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.placeorder.usecase.floors.CollectOrderUseCase$selectOn$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m923invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m923invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-813367748")) {
                        iSurgeon2.surgeon$dispatch("-813367748", new Object[]{this});
                    } else {
                        this.this$0.a.writeFields("collectItems", jSONArray);
                    }
                }
            });
            c();
        }
    }
}
