package com.aliexpress.module.shippingmethod.v2.engine;

import androidx.p004lifecycle.Lifecycle;
import androidx.p004lifecycle.LiveData;
import androidx.p004lifecycle.d0;
import androidx.p004lifecycle.e0;
import com.alibaba.aliexpress.android.search.recommend.service.CommonRecommendService;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.core.container.vm.j;
import com.aliexpress.module.shippingmethod.v2.ui.ShipTrackingFragment;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@SourceDebugExtension({"SMAP\nShipTrackingMainViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShipTrackingMainViewModel.kt\ncom/aliexpress/module/shippingmethod/v2/engine/ShipTrackingMainViewModel\n+ 2 KTX.kt\ncom/alibaba/kotlin/utils/KTXKt\n*L\n1#1,106:1\n24#2,5:107\n*S KotlinDebug\n*F\n+ 1 ShipTrackingMainViewModel.kt\ncom/aliexpress/module/shippingmethod/v2/engine/ShipTrackingMainViewModel\n*L\n36#1:107,5\n*E\n"})
public final class ShipTrackingMainViewModel extends j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final g f37115o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final e0<com.alibaba.arch.h> f37116p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f37117q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public f71.a f37118r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public String f37119s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f37120t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f37121u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    public final CommonRecommendService f37122v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    public final d0<f71.a> f37123w;

    public ShipTrackingMainViewModel(@NotNull g gVar) {
        e0 e0Var = new e0();
        e0Var.m(gVar);
        super(e0Var);
        this.f37115o = gVar;
        this.f37116p = new e0<>();
        this.f37122v = new CommonRecommendService();
        final d0<f71.a> d0Var = new d0<>();
        d0Var.n(o1(), new com.aliexpress.android.moduleaidetail.ui.event.b(new l<List<? extends IAncItemModel>, kotlin.l>() { // from class: com.aliexpress.module.shippingmethod.v2.engine.ShipTrackingMainViewModel$_rcmdState$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(List<? extends IAncItemModel> list) {
                invoke2(list);
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends IAncItemModel> floors) {
                Object next;
                IDMComponent data;
                Map<String, Object> innerMap;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1676217817")) {
                    iSurgeon.surgeon$dispatch("-1676217817", new Object[]{this, floors});
                    return;
                }
                i.e(floors, "floors");
                Iterator<T> it = floors.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!i.a(((IAncItemModel) next).getFloorName(), "shipping_tracking_more_to_love"));
                f71.a aVar = next instanceof f71.a ? (f71.a) next : null;
                if (aVar != null && (data = aVar.getData()) != null) {
                    ShipTrackingMainViewModel shipTrackingMainViewModel = this.this$0;
                    JSONObject jSONObject = data.getFields().getJSONObject("recommendMap");
                    Object obj = "";
                    if (jSONObject != null && (innerMap = jSONObject.getInnerMap()) != null) {
                        for (Map.Entry<String, Object> entry : innerMap.entrySet()) {
                            String key = entry.getKey();
                            Object value = entry.getValue();
                            if (value != null && (value instanceof String) && i.a(key, "scenario")) {
                                obj = value;
                            }
                        }
                    }
                    shipTrackingMainViewModel.B1((String) obj);
                }
                this.this$0.C1(aVar);
                d0Var.m(this.this$0.u1());
            }
        }, 2));
        this.f37123w = d0Var;
    }

    public static void p1(ShipTrackingMainViewModel$_rcmdState$1$1 shipTrackingMainViewModel$_rcmdState$1$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1131384459")) {
            iSurgeon.surgeon$dispatch("1131384459", new Object[]{shipTrackingMainViewModel$_rcmdState$1$1, obj});
        } else {
            shipTrackingMainViewModel$_rcmdState$1$1.invoke(obj);
        }
    }

    public final void A1(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-222411368")) {
            iSurgeon.surgeon$dispatch("-222411368", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f37117q = z12;
        }
    }

    public final void B1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-83518567")) {
            iSurgeon.surgeon$dispatch("-83518567", new Object[]{this, str});
        } else {
            this.f37119s = str;
        }
    }

    public final void C1(@Nullable f71.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1154788203")) {
            iSurgeon.surgeon$dispatch("-1154788203", new Object[]{this, aVar});
        } else {
            this.f37118r = aVar;
        }
    }

    @Override // com.aliexpress.anc.core.container.vm.j, com.aliexpress.anc.core.container.vm.o
    public final LiveData getState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-570234179") ? (e0) iSurgeon.surgeon$dispatch("-570234179", new Object[]{this}) : this.f37116p;
    }

    public final boolean q1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1801903418") ? ((Boolean) iSurgeon.surgeon$dispatch("1801903418", new Object[]{this})).booleanValue() : this.f37121u;
    }

    public final boolean r1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-951069260") ? ((Boolean) iSurgeon.surgeon$dispatch("-951069260", new Object[]{this})).booleanValue() : this.f37117q;
    }

    @Nullable
    public final com.alibaba.aliexpress.android.search.recommend.service.b s1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1065705538") ? (com.alibaba.aliexpress.android.search.recommend.service.b) iSurgeon.surgeon$dispatch("1065705538", new Object[]{this}) : this.f37122v;
    }

    @NotNull
    public final d0<f71.a> t1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1055896196") ? (d0) iSurgeon.surgeon$dispatch("-1055896196", new Object[]{this}) : this.f37123w;
    }

    @Nullable
    public final f71.a u1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1663059247") ? (f71.a) iSurgeon.surgeon$dispatch("-1663059247", new Object[]{this}) : this.f37118r;
    }

    @NotNull
    public final g v1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1784418716") ? (g) iSurgeon.surgeon$dispatch("-1784418716", new Object[]{this}) : this.f37115o;
    }

    public final void x1(@Nullable ANCContainerView aNCContainerView, @Nullable Lifecycle lifecycle, @Nullable g gVar, @Nullable ShipTrackingFragment shipTrackingFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "717481343")) {
            iSurgeon.surgeon$dispatch("717481343", new Object[]{this, aNCContainerView, lifecycle, gVar, shipTrackingFragment});
            return;
        }
        CommonRecommendService commonRecommendService = this.f37122v;
        if (commonRecommendService == null || this.f37118r == null || this.f37121u) {
            return;
        }
        commonRecommendService.r(this.f37119s, aNCContainerView, lifecycle, gVar, shipTrackingFragment);
        this.f37121u = true;
    }

    public final void y1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "138804482")) {
            iSurgeon.surgeon$dispatch("138804482", new Object[]{this});
        } else {
            this.f37115o.W();
        }
    }

    public final void z1() {
        int length;
        Object obj = Boolean.TRUE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1415092119")) {
            iSurgeon.surgeon$dispatch("-1415092119", new Object[]{this, obj});
            return;
        }
        CommonRecommendService commonRecommendService = this.f37122v;
        if (commonRecommendService != null) {
            try {
                if (!obj.equals(obj) || this.f37120t || this.f37118r == null) {
                    return;
                }
                String strN = ib0.a.c().n("outside_original_url", "");
                int i12 = dn.b.f51405a;
                if (strN != null && (length = strN.length()) != 0) {
                    for (int i13 = 0; i13 < length; i13++) {
                        if (!Character.isWhitespace(strN.charAt(i13))) {
                            commonRecommendService.e(strN);
                            break;
                        }
                    }
                }
                commonRecommendService.b(true);
                this.f37120t = true;
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }
}
