package com.aliexpress.android.aeaicart.viewmodel.floor;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.scene.CartScene;
import com.aliexpress.android.aeaicart.types.summary.SummarySelectAll;
import com.aliexpress.android.aeaicart.usecase.CartSummaryUseCase;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CartSummaryModel extends com.aliexpress.android.aeaicart.viewmodel.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final String f;

    @Nullable
    public final String g;

    @Nullable
    public final String h;
    public final boolean i;
    public final int j;
    public final boolean k;

    @Nullable
    public String l;

    @Nullable
    public final String m;

    @Nullable
    public final String n;

    @Nullable
    public final JSONObject o;

    @Nullable
    public final SummarySelectAll p;

    @Nullable
    public final String q;

    @Nullable
    public final String r;

    @NotNull
    public final kotlin.e s;

    public CartSummaryModel(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull final lu.b bVar) {
        super(iGalaxyComponent, bVar);
        this.s = kotlin.f.b(new kv1.a<CartSummaryUseCase>() { // from class: com.aliexpress.android.aeaicart.viewmodel.floor.CartSummaryModel$useCase$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final CartSummaryUseCase m142invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1266372576")) {
                    return (CartSummaryUseCase) iSurgeon.surgeon$dispatch("1266372576", new Object[]{this});
                }
                lu.b bVar2 = bVar;
                if (bVar2 != null) {
                    return new CartSummaryUseCase(this.getData(), bVar2);
                }
                return null;
            }
        });
        JSONObject fields = getData().getFields();
        if (fields != null) {
            fields.getString("title");
        }
        this.f = fields != null ? fields.getString("checkoutText") : null;
        this.g = fields != null ? fields.getString("checkoutTip") : null;
        this.h = fields != null ? fields.getString("checkoutTipType") : null;
        Boolean bool = fields != null ? fields.getBoolean("hideSelectAll") : null;
        this.i = bool == null ? false : bool.booleanValue();
        this.j = fields != null ? fields.getIntValue("selectItemNum") : 0;
        Boolean bool2 = fields != null ? fields.getBoolean("splitOrder") : null;
        this.k = bool2 != null ? bool2.booleanValue() : false;
        this.l = fields != null ? fields.getString("dialogVO") : null;
        this.m = fields != null ? fields.getString("checkoutColor") : null;
        this.n = fields != null ? fields.getString("checkoutWaitingTip") : null;
        this.o = fields != null ? fields.getJSONObject("cartFusionVO") : null;
        if (fields != null && fields.containsKey("selectAll")) {
            this.p = SummarySelectAll.INSTANCE.a(fields.getJSONObject("selectAll"));
        }
        JSONObject jSONObject = fields != null ? fields.getJSONObject("checkoutModel") : null;
        this.q = jSONObject != null ? jSONObject.getString("commonTextTags") : null;
        this.r = jSONObject != null ? jSONObject.getString("type") : null;
        if (kotlin.jvm.internal.i.a(getData().getCompName(), "app_cart_summary_component")) {
            bVar.B(getData());
        } else if (bVar.m() == null) {
            bVar.B(getData());
        }
    }

    @Nullable
    public final JSONObject b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-502220074") ? (JSONObject) iSurgeon.surgeon$dispatch("-502220074", new Object[]{this}) : this.o;
    }

    @Nullable
    public final String c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1610060262") ? (String) iSurgeon.surgeon$dispatch("1610060262", new Object[]{this}) : this.m;
    }

    @Nullable
    public final String d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1714632512") ? (String) iSurgeon.surgeon$dispatch("1714632512", new Object[]{this}) : this.f;
    }

    @Nullable
    public final String e1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-801110754") ? (String) iSurgeon.surgeon$dispatch("-801110754", new Object[]{this}) : this.g;
    }

    @Nullable
    public final String f1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "300873208") ? (String) iSurgeon.surgeon$dispatch("300873208", new Object[]{this}) : this.h;
    }

    @Nullable
    public final String g1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1156352863") ? (String) iSurgeon.surgeon$dispatch("-1156352863", new Object[]{this}) : this.n;
    }

    @Nullable
    public final String h1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1426461114") ? (String) iSurgeon.surgeon$dispatch("1426461114", new Object[]{this}) : this.l;
    }

    public final boolean i1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1841020392") ? ((Boolean) iSurgeon.surgeon$dispatch("-1841020392", new Object[]{this})).booleanValue() : this.i;
    }

    @Nullable
    public final CartScene j1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "709743741")) {
            return (CartScene) iSurgeon.surgeon$dispatch("709743741", new Object[]{this});
        }
        lu.b bVarU0 = U0();
        if (bVarU0 != null) {
            return bVarU0.l();
        }
        return null;
    }

    @Nullable
    public final SummarySelectAll m1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-480400721") ? (SummarySelectAll) iSurgeon.surgeon$dispatch("-480400721", new Object[]{this}) : this.p;
    }

    public final int n1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-576238957") ? ((Integer) iSurgeon.surgeon$dispatch("-576238957", new Object[]{this})).intValue() : this.j;
    }

    public final boolean o1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "161479811") ? ((Boolean) iSurgeon.surgeon$dispatch("161479811", new Object[]{this})).booleanValue() : this.k;
    }

    @Nullable
    public final String p1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1689748619") ? (String) iSurgeon.surgeon$dispatch("1689748619", new Object[]{this}) : this.q;
    }

    @Nullable
    public final String q1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-745827969") ? (String) iSurgeon.surgeon$dispatch("-745827969", new Object[]{this}) : this.r;
    }

    public final boolean r1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "588696275")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("588696275", new Object[]{this})).booleanValue();
        }
        return this.j > 0;
    }

    @Nullable
    public final CartSummaryUseCase s1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-722156344") ? (CartSummaryUseCase) iSurgeon.surgeon$dispatch("-722156344", new Object[]{this}) : (CartSummaryUseCase) this.s.getValue();
    }

    public final void t1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1349656324")) {
            iSurgeon.surgeon$dispatch("-1349656324", new Object[]{this, null});
        } else {
            this.l = null;
        }
    }
}
