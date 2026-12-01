package com.aliexpress.android.aesearch.srp.module.waterfall.product;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.module.ahe.CategoryAheDispatchEventHandler;
import com.aliexpress.android.aesearch.common.ahe.handler.e;
import com.aliexpress.android.aesearch.common.ahe.widget.AEUGCPlayerLayoutViewV2;
import com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder;
import com.aliexpress.android.aesearch.common.floor.product.d;
import com.aliexpress.android.placeorder.types.DialogData;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.p;
import kv1.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/waterfall/product/SrpItemAHEFloorHolder;", "Lcom/aliexpress/android/aesearch/common/floor/product/ItemAHEFloorHolder;", "Lxx/b;", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class SrpItemAHEFloorHolder extends ItemAHEFloorHolder implements xx.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final /* synthetic */ int j = 0;

    public static final void v0(final SrpItemAHEFloorHolder srpItemAHEFloorHolder, com.aliexpress.android.aesearch.srp.module.performance.a aVar, final d dVar) {
        srpItemAHEFloorHolder.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-716173679")) {
            iSurgeon.surgeon$dispatch("-716173679", new Object[]{srpItemAHEFloorHolder, aVar, dVar});
            return;
        }
        e eVarC = aVar.c();
        eVarC.Q(srpItemAHEFloorHolder.b0());
        eVarC.S(srpItemAHEFloorHolder.a0().r());
        eVarC.R(srpItemAHEFloorHolder.a0().q());
        eVarC.B(srpItemAHEFloorHolder.a0().e());
        eVarC.N(new p<String, String, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.product.SrpItemAHEFloorHolder$applyPreRenderCallbacks$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((String) obj, (String) obj2);
                return l.a;
            }

            public final void invoke(@NotNull String str, @NotNull String str2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1621470658")) {
                    iSurgeon2.surgeon$dispatch("1621470658", new Object[]{this, str, str2});
                    return;
                }
                i.f(str, "name");
                i.f(str2, "type");
                if (dVar.Y0()) {
                    SrpItemAHEFloorHolder srpItemAHEFloorHolder2 = srpItemAHEFloorHolder;
                    d dVar2 = dVar;
                    int i = SrpItemAHEFloorHolder.j;
                    srpItemAHEFloorHolder2.t0(dVar2, str, str2);
                }
            }
        });
        eVarC.y(new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.product.SrpItemAHEFloorHolder$applyPreRenderCallbacks$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m561invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m561invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1921917683")) {
                    iSurgeon2.surgeon$dispatch("-1921917683", new Object[]{this});
                    return;
                }
                SrpItemAHEFloorHolder srpItemAHEFloorHolder2 = this.this$0;
                int i = SrpItemAHEFloorHolder.j;
                srpItemAHEFloorHolder2.l0();
                dVar.b1().clear();
            }
        });
        eVarC.C(new q<String, JSONObject, Integer, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.product.SrpItemAHEFloorHolder$applyPreRenderCallbacks$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                invoke((String) obj, (JSONObject) obj2, ((Number) obj3).intValue());
                return l.a;
            }

            public final void invoke(@Nullable String str, @NotNull JSONObject jSONObject, int i) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1830473271")) {
                    iSurgeon2.surgeon$dispatch("-1830473271", new Object[]{this, str, jSONObject, Integer.valueOf(i)});
                    return;
                }
                i.f(jSONObject, "extInfo");
                SrpItemAHEFloorHolder srpItemAHEFloorHolder2 = this.this$0;
                int i2 = SrpItemAHEFloorHolder.j;
                q<String, JSONObject, wx.a, l> qVarF = srpItemAHEFloorHolder2.a0().f();
                if (qVarF != null) {
                    qVarF.invoke(str, jSONObject, dVar);
                }
            }
        });
        eVarC.E(new p<String, JSONObject, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.product.SrpItemAHEFloorHolder$applyPreRenderCallbacks$4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((String) obj, (JSONObject) obj2);
                return l.a;
            }

            public final void invoke(@NotNull String str, @NotNull JSONObject jSONObject) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "424989883")) {
                    iSurgeon2.surgeon$dispatch("424989883", new Object[]{this, str, jSONObject});
                    return;
                }
                i.f(str, DialogData.ActionBtn.ACTION_URL);
                i.f(jSONObject, "imageData");
                SrpItemAHEFloorHolder srpItemAHEFloorHolder2 = this.this$0;
                int i = SrpItemAHEFloorHolder.j;
                p<String, JSONObject, l> pVarG = srpItemAHEFloorHolder2.a0().g();
                if (pVarG != null) {
                    pVarG.invoke(str, jSONObject);
                }
            }
        });
        eVarC.M(new kv1.l<JSONObject, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.product.SrpItemAHEFloorHolder$applyPreRenderCallbacks$5
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((JSONObject) obj);
                return l.a;
            }

            public final void invoke(@NotNull JSONObject jSONObject) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1781218054")) {
                    iSurgeon2.surgeon$dispatch("1781218054", new Object[]{this, jSONObject});
                    return;
                }
                i.f(jSONObject, CategoryAheDispatchEventHandler.KEY_EVENT_PARAMS);
                SrpItemAHEFloorHolder srpItemAHEFloorHolder2 = this.this$0;
                int i = SrpItemAHEFloorHolder.j;
                p<JSONObject, d, l> pVarH = srpItemAHEFloorHolder2.a0().h();
                if (pVarH != null) {
                    pVarH.invoke(jSONObject, dVar);
                }
            }
        });
        eVarC.O(new kv1.l<JSONObject, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.product.SrpItemAHEFloorHolder$applyPreRenderCallbacks$6
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((JSONObject) obj);
                return l.a;
            }

            public final void invoke(@NotNull JSONObject jSONObject) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "80477575")) {
                    iSurgeon2.surgeon$dispatch("80477575", new Object[]{this, jSONObject});
                    return;
                }
                i.f(jSONObject, CategoryAheDispatchEventHandler.KEY_EVENT_PARAMS);
                SrpItemAHEFloorHolder srpItemAHEFloorHolder2 = this.this$0;
                int i = SrpItemAHEFloorHolder.j;
                p<JSONObject, d, l> pVarO = srpItemAHEFloorHolder2.a0().o();
                if (pVarO != null) {
                    pVarO.invoke(jSONObject, dVar);
                }
            }
        });
        eVarC.H(new kv1.l<JSONObject, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.product.SrpItemAHEFloorHolder$applyPreRenderCallbacks$7
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((JSONObject) obj);
                return l.a;
            }

            public final void invoke(@NotNull JSONObject jSONObject) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1620262904")) {
                    iSurgeon2.surgeon$dispatch("-1620262904", new Object[]{this, jSONObject});
                    return;
                }
                i.f(jSONObject, CategoryAheDispatchEventHandler.KEY_EVENT_PARAMS);
                SrpItemAHEFloorHolder srpItemAHEFloorHolder2 = this.this$0;
                int i = SrpItemAHEFloorHolder.j;
                p<JSONObject, d, l> pVarL = srpItemAHEFloorHolder2.a0().l();
                if (pVarL != null) {
                    pVarL.invoke(jSONObject, dVar);
                }
            }
        });
        eVarC.I(new kv1.l<JSONObject, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.product.SrpItemAHEFloorHolder$applyPreRenderCallbacks$8
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((JSONObject) obj);
                return l.a;
            }

            public final void invoke(@NotNull JSONObject jSONObject) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "973963913")) {
                    iSurgeon2.surgeon$dispatch("973963913", new Object[]{this, jSONObject});
                    return;
                }
                i.f(jSONObject, CategoryAheDispatchEventHandler.KEY_EVENT_PARAMS);
                SrpItemAHEFloorHolder srpItemAHEFloorHolder2 = this.this$0;
                int i = SrpItemAHEFloorHolder.j;
                p<JSONObject, d, l> pVarN = srpItemAHEFloorHolder2.a0().n();
                if (pVarN != null) {
                    pVarN.invoke(jSONObject, dVar);
                }
            }
        });
        eVarC.F(new kv1.l<String, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.product.SrpItemAHEFloorHolder$applyPreRenderCallbacks$9
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return l.a;
            }

            public final void invoke(@Nullable String str) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-2101776656")) {
                    iSurgeon2.surgeon$dispatch("-2101776656", new Object[]{this, str});
                    return;
                }
                SrpItemAHEFloorHolder srpItemAHEFloorHolder2 = this.this$0;
                int i = SrpItemAHEFloorHolder.j;
                p<String, d, l> pVarI = srpItemAHEFloorHolder2.a0().i();
                if (pVarI != null) {
                    pVarI.invoke(str, dVar);
                }
            }
        });
        eVarC.G(new kv1.l<String, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.product.SrpItemAHEFloorHolder$applyPreRenderCallbacks$10
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return l.a;
            }

            public final void invoke(@Nullable String str) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "685739140")) {
                    iSurgeon2.surgeon$dispatch("685739140", new Object[]{this, str});
                    return;
                }
                SrpItemAHEFloorHolder srpItemAHEFloorHolder2 = this.this$0;
                int i = SrpItemAHEFloorHolder.j;
                p<String, d, l> pVarK = srpItemAHEFloorHolder2.a0().k();
                if (pVarK != null) {
                    pVarK.invoke(str, dVar);
                }
            }
        });
        eVarC.P(new kv1.l<String, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.product.SrpItemAHEFloorHolder$applyPreRenderCallbacks$11
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return l.a;
            }

            public final void invoke(@Nullable String str) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "697055267")) {
                    iSurgeon2.surgeon$dispatch("697055267", new Object[]{this, str});
                    return;
                }
                SrpItemAHEFloorHolder srpItemAHEFloorHolder2 = this.this$0;
                int i = SrpItemAHEFloorHolder.j;
                p<String, d, l> pVarP = srpItemAHEFloorHolder2.a0().p();
                if (pVarP != null) {
                    pVarP.invoke(str, dVar);
                }
            }
        });
        srpItemAHEFloorHolder.r0(eVarC);
    }

    public static final void w0(SrpItemAHEFloorHolder srpItemAHEFloorHolder, com.aliexpress.android.aesearch.srp.module.performance.a aVar) {
        srpItemAHEFloorHolder.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1659597641")) {
            iSurgeon.surgeon$dispatch("-1659597641", new Object[]{srpItemAHEFloorHolder, aVar});
            return;
        }
        View viewB = aVar.b();
        srpItemAHEFloorHolder.b0().removeAllViews();
        ViewParent parent = viewB.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(viewB);
        }
        srpItemAHEFloorHolder.b0().addView(viewB, 0);
        srpItemAHEFloorHolder.x0(viewB, aVar.c().v());
        srpItemAHEFloorHolder.p0(viewB);
        srpItemAHEFloorHolder.b0().setVisibility(0);
    }

    @Override // com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder, com.aliexpress.anc.core.container.vh.ANCHolder
    /* JADX INFO: renamed from: g0 */
    public final void onBind(@Nullable final d dVar) {
        p<Integer, kv1.l<? super com.aliexpress.android.aesearch.srp.module.performance.a, l>, l> pVarY;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1713673089")) {
            iSurgeon.surgeon$dispatch("-1713673089", new Object[]{this, dVar});
            return;
        }
        if (dVar == null) {
            return;
        }
        try {
            l0();
            dVar.b1().clear();
            for (int childCount = b0().getChildCount() - 1; -1 < childCount; childCount--) {
                if (i.a(b0().getChildAt(childCount).getTag(), "addcart_overlay")) {
                    b0().removeViewAt(childCount);
                }
            }
            if (c0() == null) {
                b0().setVisibility(8);
                return;
            }
            V(dVar.o1());
            com.aliexpress.android.aesearch.common.floor.product.a aVarA0 = a0();
            a aVar = aVarA0 instanceof a ? (a) aVarA0 : null;
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            if (aVar != null && (pVarY = aVar.y()) != null) {
                pVarY.invoke(Integer.valueOf(dVar.g1()), new kv1.l<com.aliexpress.android.aesearch.srp.module.performance.a, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.product.SrpItemAHEFloorHolder.onBind.2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((com.aliexpress.android.aesearch.srp.module.performance.a) obj);
                        return l.a;
                    }

                    public final void invoke(@NotNull com.aliexpress.android.aesearch.srp.module.performance.a aVar2) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1502855127")) {
                            iSurgeon2.surgeon$dispatch("-1502855127", new Object[]{this, aVar2});
                            return;
                        }
                        i.f(aVar2, "result");
                        SrpItemAHEFloorHolder.v0(SrpItemAHEFloorHolder.this, aVar2, dVar);
                        SrpItemAHEFloorHolder.w0(SrpItemAHEFloorHolder.this, aVar2);
                        dVar.x1();
                        SrpItemAHEFloorHolder.this.s0(dVar);
                        JSONObject jSONObjectC1 = dVar.c1();
                        if (jSONObjectC1 != null) {
                            p<JSONObject, String, l> pVarJ = SrpItemAHEFloorHolder.this.a0().j();
                            if (pVarJ != null) {
                                pVarJ.invoke(jSONObjectC1, dVar.h1());
                            }
                        } else {
                            p<String, Integer, l> pVarM = SrpItemAHEFloorHolder.this.a0().m();
                            if (pVarM != null) {
                                pVarM.invoke(dVar.h1(), Integer.valueOf(dVar.f1()));
                            }
                        }
                        SrpItemAHEFloorHolder.this.y0(aVar2.a());
                        booleanRef.element = true;
                    }
                });
            }
            if (booleanRef.element) {
                return;
            }
            super.onBind(dVar);
        } catch (Exception unused) {
            b0().setVisibility(8);
        }
    }

    @Override // com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder
    public void k0(@NotNull JSONObject jSONObject, @NotNull d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1522353339")) {
            iSurgeon.surgeon$dispatch("-1522353339", new Object[]{this, dVar, jSONObject});
            return;
        }
        i.f(dVar, "viewModel");
        i.f(jSONObject, "initData");
        super.k0(jSONObject, dVar);
        y0(jSONObject);
    }

    public final void x0(View view, com.aliexpress.android.aesearch.common.ahe.widget.player.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-889771627")) {
            iSurgeon.surgeon$dispatch("-889771627", new Object[]{this, view, dVar});
            return;
        }
        if (view instanceof AEUGCPlayerLayoutViewV2) {
            AEUGCPlayerLayoutViewV2 aEUGCPlayerLayoutViewV2 = (AEUGCPlayerLayoutViewV2) view;
            aEUGCPlayerLayoutViewV2.setPlaybackHost(dVar);
            if (dVar == null || !aEUGCPlayerLayoutViewV2.isAttachedToWindow() || aEUGCPlayerLayoutViewV2.getVisibility() == 8) {
                return;
            }
            dVar.c(aEUGCPlayerLayoutViewV2);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                i.e(childAt, "view.getChildAt(index)");
                x0(childAt, dVar);
            }
        }
    }

    public final void y0(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-691010846")) {
            iSurgeon.surgeon$dispatch("-691010846", new Object[]{this, jSONObject, "sea"});
        } else {
            xx.b.a.b(this, jSONObject, "sea");
        }
    }
}
