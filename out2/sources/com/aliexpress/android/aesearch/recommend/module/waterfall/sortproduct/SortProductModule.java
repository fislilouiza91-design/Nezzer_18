package com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct;

import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.Fragment;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageViewModel;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.facebook.m;
import com.ut.mini.UTPageHitHelper;
import dh0.u;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import kotlin.text.w;
import kv1.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SortProductModule extends ly.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final RcmdTabPageViewModel b;

    @NotNull
    public final com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.viewmodel.a c;

    @NotNull
    public final Handler d;

    public SortProductModule(@NotNull RcmdTabPageViewModel rcmdTabPageViewModel) {
        i.f(rcmdTabPageViewModel, "tabPageViewModel");
        this.b = rcmdTabPageViewModel;
        this.c = new com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.viewmodel.a.C0045a().a();
        this.d = new Handler(Looper.getMainLooper());
    }

    public static void j(SortProductModule sortProductModule, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1235839436")) {
            iSurgeon.surgeon$dispatch("-1235839436", new Object[]{sortProductModule, Integer.valueOf(i)});
            return;
        }
        i.f(sortProductModule, "this$0");
        RcmdTabPageViewModel rcmdTabPageViewModel = sortProductModule.b;
        List<wx.a> listS1 = rcmdTabPageViewModel.s1();
        if (listS1.size() >= i) {
            for (int i2 = 0; i2 < i; i2++) {
                listS1.remove(listS1.size() - 1);
            }
        }
        rcmdTabPageViewModel.W1();
    }

    public static void k(SortProductModule sortProductModule, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1662983211")) {
            iSurgeon.surgeon$dispatch("-1662983211", new Object[]{sortProductModule, list});
            return;
        }
        i.f(sortProductModule, "this$0");
        sortProductModule.n();
        RcmdTabPageViewModel rcmdTabPageViewModel = sortProductModule.b;
        rcmdTabPageViewModel.s1().addAll(list);
        rcmdTabPageViewModel.W1();
    }

    public static final void l(final SortProductModule sortProductModule, final int i) {
        sortProductModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-153983632")) {
            iSurgeon.surgeon$dispatch("-153983632", new Object[]{sortProductModule, Integer.valueOf(i)});
        } else {
            sortProductModule.d.post(new Runnable() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.d
                @Override // java.lang.Runnable
                public final void run() {
                    SortProductModule.j(this.a, i);
                }
            });
        }
    }

    public static final void m(SortProductModule sortProductModule, List list) {
        sortProductModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-301582834")) {
            iSurgeon.surgeon$dispatch("-301582834", new Object[]{sortProductModule, list});
        } else {
            sortProductModule.d.post(new c(sortProductModule, list, 0));
        }
    }

    @Override // ly.a
    public final void d(@NotNull ly.b bVar) {
        JSONObject jSONObjectF;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1382525398")) {
            iSurgeon.surgeon$dispatch("1382525398", new Object[]{this, bVar});
            return;
        }
        fy.a aVar = (fy.a) this.b.y1().getValue();
        if (aVar == null || (jSONObjectF = aVar.f()) == null) {
            return;
        }
        this.c.k(jSONObjectF);
    }

    @Override // ly.a
    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "63442259")) {
            iSurgeon.surgeon$dispatch("63442259", new Object[]{this});
        } else {
            n();
            this.c.c();
        }
    }

    @Override // ly.a
    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1100997673")) {
            iSurgeon.surgeon$dispatch("-1100997673", new Object[]{this});
        } else {
            if (o()) {
                return;
            }
            a.a.c(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.SortProductModule$onResume$2] */
    /* JADX WARN: Type inference failed for: r13v0, types: [com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.SortProductModule$onResume$3] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // ly.a
    public final void g() {
        boolean zU;
        ly.b bVarC;
        ANCContainerView aNCContainerViewB;
        int iFindLastVisibleItemPos;
        String strA;
        String strValueOf;
        JSONObject jSONObjectF;
        Fragment fragmentC;
        Fragment fragmentC2;
        JSONObject jSONObjectF2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1876597008")) {
            iSurgeon.surgeon$dispatch("1876597008", new Object[]{this});
            return;
        }
        a.a.b(this);
        if (o()) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1126610410")) {
            zU = ((Boolean) iSurgeon2.surgeon$dispatch("-1126610410", new Object[]{this})).booleanValue();
        } else {
            String lastCacheKey = UTPageHitHelper.getInstance().getLastCacheKey();
            zU = lastCacheKey == null ? false : w.u(lastCacheKey, "ProductDetailActivity", false);
        }
        if (zU) {
            com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.viewmodel.a aVar = this.c;
            if (!aVar.b() || (bVarC = c()) == null || (aNCContainerViewB = bVarC.b()) == null) {
                return;
            }
            try {
                iFindLastVisibleItemPos = aNCContainerViewB.findLastVisibleItemPos();
            } catch (Exception unused) {
                iFindLastVisibleItemPos = -1;
            }
            RcmdTabPageViewModel rcmdTabPageViewModel = this.b;
            fy.a aVar2 = (fy.a) rcmdTabPageViewModel.y1().getValue();
            if (aVar2 != null && (jSONObjectF2 = aVar2.f()) != null) {
                aVar.k(jSONObjectF2);
            }
            ly.b bVarC2 = c();
            String string = null;
            String strC = ne.a.c((bVarC2 == null || (fragmentC2 = bVarC2.c()) == null) ? null : fragmentC2.getContext());
            String strValueOf2 = InitSecurityBridge.BLANK_STRING;
            if (strC == null) {
                strC = InitSecurityBridge.BLANK_STRING;
            }
            try {
                ly.b bVarC3 = c();
                strA = u.a((bVarC3 == null || (fragmentC = bVarC3.c()) == null) ? null : fragmentC.getContext());
                if (strA == null) {
                    strA = InitSecurityBridge.BLANK_STRING;
                }
            } catch (Exception unused2) {
            }
            try {
                strValueOf = j61.a.b().k() ? String.valueOf(j61.a.b().c().memberSeq) : null;
            } catch (Exception unused3) {
            }
            try {
                strValueOf2 = String.valueOf(wa0.b.b());
            } catch (Exception unused4) {
            }
            String str = strValueOf2;
            fy.a aVar3 = (fy.a) rcmdTabPageViewModel.y1().getValue();
            if (aVar3 != null && (jSONObjectF = aVar3.f()) != null) {
                string = jSONObjectF.getString("tppTrace");
            }
            this.c.f(rcmdTabPageViewModel.s1(), iFindLastVisibleItemPos, strC, strA, strValueOf, str, string, new l<Integer, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.SortProductModule$onResume$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke(((Number) obj).intValue());
                    return kotlin.l.a;
                }

                public final void invoke(int i) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "101973517")) {
                        iSurgeon3.surgeon$dispatch("101973517", new Object[]{this, Integer.valueOf(i)});
                    } else {
                        SortProductModule.l(this.this$0, i);
                    }
                }
            }, new p<List<? extends com.aliexpress.android.aesearch.common.floor.product.d>, Boolean, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.SortProductModule$onResume$3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((List<com.aliexpress.android.aesearch.common.floor.product.d>) obj, ((Boolean) obj2).booleanValue());
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull List<com.aliexpress.android.aesearch.common.floor.product.d> list, boolean z) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-1099702386")) {
                        iSurgeon3.surgeon$dispatch("-1099702386", new Object[]{this, list, Boolean.valueOf(z)});
                    } else {
                        i.f(list, "rankedFloors");
                        SortProductModule.m(this.this$0, list);
                    }
                }
            });
            if (aVar.b()) {
                return;
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-990519976")) {
                iSurgeon3.surgeon$dispatch("-990519976", new Object[]{this});
            } else {
                n();
            }
        }
    }

    public final void n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1299818265")) {
            iSurgeon.surgeon$dispatch("-1299818265", new Object[]{this});
        }
    }

    public final boolean o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "902015731") ? ((Boolean) iSurgeon.surgeon$dispatch("902015731", new Object[]{this})).booleanValue() : t.m(e.q().g(), "KR", true);
    }

    public final void p(@NotNull JSONObject jSONObject) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "397243720")) {
            iSurgeon.surgeon$dispatch("397243720", new Object[]{this, jSONObject});
            return;
        }
        if (o() || (string = jSONObject.getString("actionName")) == null) {
            return;
        }
        String string2 = jSONObject.getString("bizId");
        if (string2 == null) {
            string2 = InitSecurityBridge.BLANK_STRING;
        }
        a aVar = a.a;
        String strA = aVar.a(jSONObject);
        if (strA.length() == 0) {
            return;
        }
        aVar.e(string, string2, strA);
    }

    public final void q(@NotNull JSONObject jSONObject) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-531009235")) {
            iSurgeon.surgeon$dispatch("-531009235", new Object[]{this, jSONObject});
            return;
        }
        if (o() || (string = jSONObject.getString("actionName")) == null) {
            return;
        }
        String string2 = jSONObject.getString("bizId");
        if (string2 == null) {
            string2 = InitSecurityBridge.BLANK_STRING;
        }
        a aVar = a.a;
        String strA = aVar.a(jSONObject);
        if (strA.length() == 0) {
            return;
        }
        aVar.d(string, string2, strA);
    }

    public final void r(@NotNull JSONObject jSONObject, @NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2051121789")) {
            iSurgeon.surgeon$dispatch("2051121789", new Object[]{this, jSONObject, dVar, Integer.valueOf(i)});
            return;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("utLogMap");
        String jSONString = jSONObject2 != null ? jSONObject2.toJSONString() : null;
        String str = InitSecurityBridge.BLANK_STRING;
        if (jSONString == null) {
            jSONString = InitSecurityBridge.BLANK_STRING;
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject("jarvisMap");
        String jSONString2 = jSONObject3 != null ? jSONObject3.toJSONString() : null;
        if (jSONString2 != null) {
            str = jSONString2;
        }
        this.c.e(i, m.c("utlogMap=", jSONString, ",jarvisMap=", str), dVar.h1());
    }

    public final void s(@NotNull JSONObject jSONObject) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-52734650")) {
            iSurgeon.surgeon$dispatch("-52734650", new Object[]{this, jSONObject});
            return;
        }
        if (o() || (string = jSONObject.getString("actionName")) == null) {
            return;
        }
        String string2 = jSONObject.getString("bizId");
        if (string2 == null) {
            string2 = InitSecurityBridge.BLANK_STRING;
        }
        a aVar = a.a;
        String strA = aVar.a(jSONObject);
        if (strA.length() == 0) {
            return;
        }
        aVar.f(string, string2, strA);
    }

    public final void t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-553989320")) {
            iSurgeon.surgeon$dispatch("-553989320", new Object[]{this});
            return;
        }
        com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.viewmodel.a aVar = this.c;
        if (aVar.b()) {
            aVar.g();
        }
    }

    public final void u(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1609155298")) {
            iSurgeon.surgeon$dispatch("-1609155298", new Object[]{this, jSONObject});
        } else {
            this.c.k(jSONObject);
        }
    }
}
