package com.aliexpress.android.moduleaisku.viewmodel;

import android.app.Activity;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventMode;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.moduleaisku.data.bottombar.AISkuBottomBarButtons;
import com.aliexpress.android.moduleaisku.data.bottombar.AISkuBottomBarData;
import com.aliexpress.android.moduleaisku.data.bottombar.AISkuBottomBarRight;
import com.aliexpress.android.moduleaisku.legacy.detail.data.kerneldata.GalaxyAmount;
import com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail.GalaxySKUPrice;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUInfo;
import com.aliexpress.android.moduleaisku.usecase.p001bottombar.AISkuAddToShopcartResultPdpExtend;
import com.aliexpress.android.moduleaisku.usecase.p001bottombar.AISkuBuyNowScene;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.module.product.service.pojo.BottomBarBtnInfo;
import com.aliexpress.module.product.service.pojo.CalculateFreightResult;
import com.aliexpress.module.product.service.pojo.ProductUltronDetail;
import com.aliexpress.module.product.service.pojo.ShippingSelected;
import com.aliexpress.module.shopcart.service.pojo.AddToShopcartResult;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.task.task.BusinessResult;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AISkuGalaxyBottomBarVMV2 extends com.aliexpress.android.moduleaisku.viewmodel.q0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final androidx.lifecycle.d0<com.aliexpress.android.moduleaisku.ui.component.bottombar.e> A;

    @NotNull
    public final IGalaxyComponent d;

    @NotNull
    public final LiveData<GalaxySKUInfo> e;

    @Nullable
    public final AISkuBottomBarData f;

    @NotNull
    public final androidx.lifecycle.d0<com.alibaba.arch.i<Boolean>> g;

    @NotNull
    public final androidx.lifecycle.d0<Boolean> h;

    @NotNull
    public final androidx.lifecycle.e0<Boolean> i;

    @NotNull
    public final n2<List<String>> j;

    @NotNull
    public final q70.h k;

    @NotNull
    public final q70.c l;

    @NotNull
    public final androidx.lifecycle.d0<String> m;

    @NotNull
    public final androidx.lifecycle.e0<Integer> n;

    @NotNull
    public final androidx.lifecycle.d0<com.alibaba.arch.i<AISkuAddToShopcartResultPdpExtend>> o;

    @NotNull
    public final n2<String> p;

    @NotNull
    public final i70.c.a q;

    @NotNull
    public final androidx.lifecycle.d0<Integer> r;

    @NotNull
    public final LiveData<String> s;

    @NotNull
    public final androidx.lifecycle.d0<SelectedShippingInfo> t;

    @NotNull
    public final q70.a u;

    @NotNull
    public final androidx.lifecycle.e0<String> v;

    @NotNull
    public final androidx.lifecycle.d0<com.alibaba.arch.i<JSONObject>> w;

    @NotNull
    public final androidx.lifecycle.e0<String> x;

    @NotNull
    public final androidx.lifecycle.d0<Boolean> y;
    public int z;

    public static final class a<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final a a = new a();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1227475078")) {
                iSurgeon.surgeon$dispatch("1227475078", new Object[]{this, t});
            }
        }
    }

    public static final class a0<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final a0 a = new a0();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1231656218")) {
                iSurgeon.surgeon$dispatch("1231656218", new Object[]{this, t});
            }
        }
    }

    public static final class b<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final b a = new b();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-956201849")) {
                iSurgeon.surgeon$dispatch("-956201849", new Object[]{this, t});
            }
        }
    }

    public static final class b0<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final b0 a = new b0();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-952020709")) {
                iSurgeon.surgeon$dispatch("-952020709", new Object[]{this, t});
            }
        }
    }

    public static final class c<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final c a = new c();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1155088520")) {
                iSurgeon.surgeon$dispatch("1155088520", new Object[]{this, t});
            }
        }
    }

    public static final class c0<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final c0 a = new c0();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "194751927")) {
                iSurgeon.surgeon$dispatch("194751927", new Object[]{this, t});
            }
        }
    }

    public static final class d<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final d a = new d();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1028588407")) {
                iSurgeon.surgeon$dispatch("-1028588407", new Object[]{this, t});
            }
        }
    }

    public static final class d0<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final d0 a = new d0();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "452669659")) {
                iSurgeon.surgeon$dispatch("452669659", new Object[]{this, t});
            }
        }
    }

    public static final class e<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final e a = new e();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-169506445")) {
                iSurgeon.surgeon$dispatch("-169506445", new Object[]{this, t});
            }
        }
    }

    public static final class e0<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final e0 a = new e0();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-564276936")) {
                iSurgeon.surgeon$dispatch("-564276936", new Object[]{this, t});
            }
        }
    }

    public static final class f<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final f a = new f();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "268503058")) {
                iSurgeon.surgeon$dispatch("268503058", new Object[]{this, t});
            }
        }
    }

    public static final class f0<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final f0 a = new f0();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1547013433")) {
                iSurgeon.surgeon$dispatch("1547013433", new Object[]{this, t});
            }
        }
    }

    public static final class g<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final g a = new g();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-470767823")) {
                iSurgeon.surgeon$dispatch("-470767823", new Object[]{this, t});
            }
        }
    }

    public static final class g0<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final g0 a = new g0();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-253433973")) {
                iSurgeon.surgeon$dispatch("-253433973", new Object[]{this, t});
            }
        }
    }

    public static final class h<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final h a = new h();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1640522546")) {
                iSurgeon.surgeon$dispatch("1640522546", new Object[]{this, t});
            }
        }
    }

    public static final class h0<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final h0 a = new h0();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-726345551")) {
                iSurgeon.surgeon$dispatch("-726345551", new Object[]{this, t});
            }
        }
    }

    public static final class i<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final i a = new i();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-543154381")) {
                iSurgeon.surgeon$dispatch("-543154381", new Object[]{this, t});
            }
        }
    }

    public static final class i0<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final i0 a = new i0();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1384944818")) {
                iSurgeon.surgeon$dispatch("1384944818", new Object[]{this, t});
            }
        }
    }

    public static final class j<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final j a = new j();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "71122863")) {
                iSurgeon.surgeon$dispatch("71122863", new Object[]{this, t});
            }
        }
    }

    public static final class j0<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final j0 a = new j0();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-798732109")) {
                iSurgeon.surgeon$dispatch("-798732109", new Object[]{this, t});
            }
        }
    }

    public static final class k<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final k a = new k();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2112554064")) {
                iSurgeon.surgeon$dispatch("-2112554064", new Object[]{this, t});
            }
        }
    }

    public static final class k0<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final k0 a = new k0();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "418147898")) {
                iSurgeon.surgeon$dispatch("418147898", new Object[]{this, t});
            }
        }
    }

    public static final class l<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final l a = new l();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1263695")) {
                iSurgeon.surgeon$dispatch("-1263695", new Object[]{this, t});
            }
        }
    }

    public static final class l0<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final l0 a = new l0();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-895373241")) {
                iSurgeon.surgeon$dispatch("-895373241", new Object[]{this, t});
            }
        }
    }

    public static final class m<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final m a = new m();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-250427228")) {
                iSurgeon.surgeon$dispatch("-250427228", new Object[]{this, t});
            }
        }
    }

    public static final class m0<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final m0 a = new m0();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1215917128")) {
                iSurgeon.surgeon$dispatch("1215917128", new Object[]{this, t});
            }
        }
    }

    public static final class n<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final n a = new n();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1860863141")) {
                iSurgeon.surgeon$dispatch("1860863141", new Object[]{this, t});
            }
        }
    }

    public static final class n0<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final n0 a = new n0();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-967759799")) {
                iSurgeon.surgeon$dispatch("-967759799", new Object[]{this, t});
            }
        }
    }

    public static final class o<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final o a = new o();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-322813786")) {
                iSurgeon.surgeon$dispatch("-322813786", new Object[]{this, t});
            }
        }
    }

    public static final class o0<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final o0 a = new o0();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1143530570")) {
                iSurgeon.surgeon$dispatch("1143530570", new Object[]{this, t});
            }
        }
    }

    public static final class p<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final p a = new p();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1788476583")) {
                iSurgeon.surgeon$dispatch("1788476583", new Object[]{this, t});
            }
        }
    }

    public static final class p0<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final p0 a = new p0();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1040146357")) {
                iSurgeon.surgeon$dispatch("-1040146357", new Object[]{this, t});
            }
        }
    }

    public static final class q<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final q a = new q();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1488953720")) {
                iSurgeon.surgeon$dispatch("-1488953720", new Object[]{this, t});
            }
        }
    }

    public static final class q0<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final q0 a = new q0();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1071144012")) {
                iSurgeon.surgeon$dispatch("1071144012", new Object[]{this, t});
            }
        }
    }

    public static final class r<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final r a = new r();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "622336649")) {
                iSurgeon.surgeon$dispatch("622336649", new Object[]{this, t});
            }
        }
    }

    public static final class r0<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final r0 a = new r0();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1112532915")) {
                iSurgeon.surgeon$dispatch("-1112532915", new Object[]{this, t});
            }
        }
    }

    public static final class s<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final s a = new s();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1561340278")) {
                iSurgeon.surgeon$dispatch("-1561340278", new Object[]{this, t});
            }
        }
    }

    public static final class s0<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final s0 a = new s0();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-3624419")) {
                iSurgeon.surgeon$dispatch("-3624419", new Object[]{this, t});
            }
        }
    }

    public static final class t<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final t a = new t();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "549950091")) {
                iSurgeon.surgeon$dispatch("549950091", new Object[]{this, t});
            }
        }
    }

    public static final class t0<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final t0 a = new t0();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "805800638")) {
                iSurgeon.surgeon$dispatch("805800638", new Object[]{this, t});
            }
        }
    }

    public static final class u<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final u a = new u();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "906567358")) {
                iSurgeon.surgeon$dispatch("906567358", new Object[]{this, t});
            }
        }
    }

    public static final class v<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final v a = new v();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1277109569")) {
                iSurgeon.surgeon$dispatch("-1277109569", new Object[]{this, t});
            }
        }
    }

    public static final class w<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final w a = new w();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "834180800")) {
                iSurgeon.surgeon$dispatch("834180800", new Object[]{this, t});
            }
        }
    }

    public static final class x<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final x a = new x();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1349496127")) {
                iSurgeon.surgeon$dispatch("-1349496127", new Object[]{this, t});
            }
        }
    }

    public static final class y<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final y a = new y();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1304042776")) {
                iSurgeon.surgeon$dispatch("1304042776", new Object[]{this, t});
            }
        }
    }

    public static final class z<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final z a = new z();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-879634151")) {
                iSurgeon.surgeon$dispatch("-879634151", new Object[]{this, t});
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AISkuGalaxyBottomBarVMV2(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull final AISkuPanelViewModel aISkuPanelViewModel) {
        Object obj;
        Object obj2;
        Object obj3;
        Object objD;
        Object objD2;
        Object objD3;
        Object objD4;
        Object objD5;
        Object objD6;
        JSONObject jSONObject;
        Object objD7;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        super(iGalaxyComponent, aISkuPanelViewModel);
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "skuViewModel");
        this.d = iGalaxyComponent;
        this.e = aISkuPanelViewModel.Q2();
        try {
            aISkuPanelViewModel.I3(iGalaxyComponent.getFields());
            AISkuBottomBarData aISkuBottomBarData = new AISkuBottomBarData();
            JSONObject fields = iGalaxyComponent.getFields();
            aISkuBottomBarData.bottomBarType = fields != null ? fields.getString("bottomBarType") : null;
            JSONObject fields2 = iGalaxyComponent.getFields();
            aISkuBottomBarData.setRight((fields2 == null || (jSONObject3 = fields2.getJSONObject("right")) == null) ? null : (AISkuBottomBarRight) jSONObject3.toJavaObject(AISkuBottomBarRight.class));
            obj = Result.constructor-impl(aISkuBottomBarData);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        this.f = (AISkuBottomBarData) (Result.isFailure-impl(obj) ? null : obj);
        this.g = aISkuPanelViewModel.m3();
        this.h = aISkuPanelViewModel.n3();
        this.i = aISkuPanelViewModel.M2();
        this.j = aISkuPanelViewModel.V1();
        this.k = aISkuPanelViewModel.N2();
        this.l = aISkuPanelViewModel.U1();
        this.m = aISkuPanelViewModel.F2();
        this.n = aISkuPanelViewModel.T2();
        this.o = aISkuPanelViewModel.H1();
        this.p = new n2<>();
        this.q = aISkuPanelViewModel.D2();
        this.r = aISkuPanelViewModel.H2();
        this.s = aISkuPanelViewModel.Y2();
        this.t = aISkuPanelViewModel.B2();
        this.u = aISkuPanelViewModel.K1();
        this.v = aISkuPanelViewModel.w2();
        this.w = aISkuPanelViewModel.S1();
        this.x = aISkuPanelViewModel.Y1();
        aISkuPanelViewModel.U2();
        aISkuPanelViewModel.J1();
        this.y = aISkuPanelViewModel.K2();
        final androidx.lifecycle.d0<com.aliexpress.android.moduleaisku.ui.component.bottombar.e> d0Var = new androidx.lifecycle.d0<>();
        try {
            androidx.lifecycle.e0<JSONObject> e0VarO2 = aISkuPanelViewModel.o2();
            if (!(e0VarO2 instanceof androidx.lifecycle.d0) || e0VarO2.e()) {
                objD7 = e0VarO2.d();
            } else {
                LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
                Object obj4 = linkedHashMap.get(JSONObject.class);
                if (obj4 == null) {
                    obj4 = e.a;
                    linkedHashMap.put(JSONObject.class, obj4);
                }
                androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj4;
                e0VarO2.g(f0Var);
                objD7 = e0VarO2.d();
                e0VarO2.k(f0Var);
            }
            JSONObject jSONObject4 = (JSONObject) objD7;
            obj2 = Result.constructor-impl((jSONObject4 == null || (jSONObject2 = jSONObject4.getJSONObject("footRibbonInfo")) == null) ? null : (ProductUltronDetail.RibbonInfo) jSONObject2.toJavaObject(ProductUltronDetail.RibbonInfo.class));
        } catch (Throwable th2) {
            obj2 = Result.constructor-impl(kotlin.g.a(th2));
        }
        final ProductUltronDetail.RibbonInfo ribbonInfo = (ProductUltronDetail.RibbonInfo) (Result.isFailure-impl(obj2) ? null : obj2);
        try {
            androidx.lifecycle.e0<JSONObject> e0VarO3 = aISkuPanelViewModel.o2();
            if (!(e0VarO3 instanceof androidx.lifecycle.d0) || e0VarO3.e()) {
                objD6 = e0VarO3.d();
            } else {
                LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
                Object obj5 = linkedHashMap2.get(JSONObject.class);
                if (obj5 == null) {
                    obj5 = f.a;
                    linkedHashMap2.put(JSONObject.class, obj5);
                }
                androidx.lifecycle.f0 f0Var2 = (androidx.lifecycle.f0) obj5;
                e0VarO3.g(f0Var2);
                objD6 = e0VarO3.d();
                e0VarO3.k(f0Var2);
            }
            JSONObject jSONObject5 = (JSONObject) objD6;
            obj3 = Result.constructor-impl((jSONObject5 == null || (jSONObject = jSONObject5.getJSONObject("remindMeInfo")) == null) ? null : (ProductUltronDetail.AppRemindMeInfo) jSONObject.toJavaObject(ProductUltronDetail.AppRemindMeInfo.class));
        } catch (Throwable th3) {
            obj3 = Result.constructor-impl(kotlin.g.a(th3));
        }
        final ProductUltronDetail.AppRemindMeInfo appRemindMeInfo = (ProductUltronDetail.AppRemindMeInfo) (Result.isFailure-impl(obj3) ? null : obj3);
        com.aliexpress.android.moduleaisku.ui.component.bottombar.d dVar = com.aliexpress.android.moduleaisku.ui.component.bottombar.d.a;
        androidx.lifecycle.e0<String> e0VarN2 = aISkuPanelViewModel.n2();
        if (!(e0VarN2 instanceof androidx.lifecycle.d0) || e0VarN2.e()) {
            objD = e0VarN2.d();
        } else {
            LinkedHashMap linkedHashMap3 = com.alibaba.arch.lifecycle.d.a;
            Object obj6 = linkedHashMap3.get(String.class);
            if (obj6 == null) {
                obj6 = a.a;
                linkedHashMap3.put(String.class, obj6);
            }
            androidx.lifecycle.f0 f0Var3 = (androidx.lifecycle.f0) obj6;
            objD = android.taobao.windvane.extra.uc.v.a(e0VarN2, f0Var3, f0Var3);
        }
        String str = (String) objD;
        String strX = aISkuPanelViewModel.D2().x();
        com.aliexpress.android.moduleaisku.util.z zVar = com.aliexpress.android.moduleaisku.util.z.a;
        androidx.lifecycle.e0<JSONObject> e0VarO4 = aISkuPanelViewModel.o2();
        if (!(e0VarO4 instanceof androidx.lifecycle.d0) || e0VarO4.e()) {
            objD2 = e0VarO4.d();
        } else {
            LinkedHashMap linkedHashMap4 = com.alibaba.arch.lifecycle.d.a;
            Object obj7 = linkedHashMap4.get(JSONObject.class);
            if (obj7 == null) {
                obj7 = b.a;
                linkedHashMap4.put(JSONObject.class, obj7);
            }
            androidx.lifecycle.f0 f0Var4 = (androidx.lifecycle.f0) obj7;
            objD2 = android.taobao.windvane.extra.uc.v.a(e0VarO4, f0Var4, f0Var4);
        }
        final String strA = dVar.a(str, strX, zVar.c0((JSONObject) objD2), zVar.F());
        com.aliexpress.android.moduleaisku.ui.component.bottombar.o oVar = com.aliexpress.android.moduleaisku.ui.component.bottombar.o.a;
        AISkuBottomBarData aISkuBottomBarData2 = this.f;
        String strO = this.q.o();
        androidx.lifecycle.e0<JSONObject> e0VarO5 = aISkuPanelViewModel.o2();
        if (!(e0VarO5 instanceof androidx.lifecycle.d0) || e0VarO5.e()) {
            objD3 = e0VarO5.d();
        } else {
            LinkedHashMap linkedHashMap5 = com.alibaba.arch.lifecycle.d.a;
            Object obj8 = linkedHashMap5.get(JSONObject.class);
            if (obj8 == null) {
                obj8 = c.a;
                linkedHashMap5.put(JSONObject.class, obj8);
            }
            androidx.lifecycle.f0 f0Var5 = (androidx.lifecycle.f0) obj8;
            objD3 = android.taobao.windvane.extra.uc.v.a(e0VarO5, f0Var5, f0Var5);
        }
        JSONObject jSONObject6 = (JSONObject) objD3;
        String string = jSONObject6 != null ? jSONObject6.getString("customScene") : null;
        boolean zO3 = aISkuPanelViewModel.o3();
        com.aliexpress.android.moduleaisku.util.w wVar = new com.aliexpress.android.moduleaisku.util.w(aISkuPanelViewModel, 1);
        androidx.lifecycle.e0<JSONObject> e0VarO6 = aISkuPanelViewModel.o2();
        if (!(e0VarO6 instanceof androidx.lifecycle.d0) || e0VarO6.e()) {
            objD4 = e0VarO6.d();
        } else {
            LinkedHashMap linkedHashMap6 = com.alibaba.arch.lifecycle.d.a;
            Object obj9 = linkedHashMap6.get(JSONObject.class);
            if (obj9 == null) {
                d dVar2 = d.a;
                linkedHashMap6.put(JSONObject.class, dVar2);
                obj9 = dVar2;
            }
            androidx.lifecycle.f0 f0Var6 = (androidx.lifecycle.f0) obj9;
            objD4 = android.taobao.windvane.extra.uc.v.a(e0VarO6, f0Var6, f0Var6);
        }
        d0Var.m(oVar.d(strA, aISkuBottomBarData2, ribbonInfo, appRemindMeInfo, strO, string, zO3, wVar, (JSONObject) objD4));
        d0Var.n(this.g, new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaisku.viewmodel.m
            public final void onChanged(Object obj10) {
                androidx.lifecycle.d0 d0Var2 = d0Var;
                ProductUltronDetail.RibbonInfo ribbonInfo2 = ribbonInfo;
                ProductUltronDetail.AppRemindMeInfo appRemindMeInfo2 = appRemindMeInfo;
                AISkuGalaxyBottomBarVMV2.V0(d0Var2, strA, this, ribbonInfo2, appRemindMeInfo2, aISkuPanelViewModel, (com.alibaba.arch.i) obj10);
            }
        });
        d0Var.n(this.h, new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaisku.viewmodel.n
            public final void onChanged(Object obj10) {
                AISkuGalaxyBottomBarVMV2.P0(d0Var, this, (Boolean) obj10);
            }
        });
        d0Var.n(this.i, new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaisku.viewmodel.o
            public final void onChanged(Object obj10) {
                AISkuGalaxyBottomBarVMV2.T0(d0Var, this, (Boolean) obj10);
            }
        });
        kotlin.l lVar = kotlin.l.a;
        this.A = d0Var;
        androidx.lifecycle.e0<Boolean> e0VarM2 = N0().m2();
        if (d0Var.e()) {
            objD5 = d0Var.d();
        } else {
            LinkedHashMap linkedHashMap7 = com.alibaba.arch.lifecycle.d.a;
            Object obj10 = linkedHashMap7.get(com.aliexpress.android.moduleaisku.ui.component.bottombar.e.class);
            if (obj10 == null) {
                obj10 = s0.a;
                linkedHashMap7.put(com.aliexpress.android.moduleaisku.ui.component.bottombar.e.class, obj10);
            }
            androidx.lifecycle.f0 f0Var7 = (androidx.lifecycle.f0) obj10;
            objD5 = aq0.a0.a(d0Var, f0Var7, f0Var7);
        }
        com.aliexpress.android.moduleaisku.ui.component.bottombar.e eVar = (com.aliexpress.android.moduleaisku.ui.component.bottombar.e) objD5;
        e0VarM2.m(Boolean.valueOf(!kotlin.jvm.internal.i.a(eVar != null ? eVar.c() : null, oVar.f())));
    }

    public static void O0(AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV2, androidx.lifecycle.d0 d0Var, com.alibaba.arch.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-142567582")) {
            iSurgeon.surgeon$dispatch("-142567582", new Object[]{aISkuGalaxyBottomBarVMV2, d0Var, iVar});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuGalaxyBottomBarVMV2, "this$0");
        kotlin.jvm.internal.i.f(d0Var, "$this_apply");
        aISkuGalaxyBottomBarVMV2.g.m(iVar);
        d0Var.o(d0Var);
    }

    public static void P0(androidx.lifecycle.d0 d0Var, AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV2, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2006505060")) {
            iSurgeon.surgeon$dispatch("-2006505060", new Object[]{d0Var, aISkuGalaxyBottomBarVMV2, bool});
        } else {
            kotlin.jvm.internal.i.f(aISkuGalaxyBottomBarVMV2, "this$0");
            d0Var.m(aISkuGalaxyBottomBarVMV2.f1(bool != null ? bool.booleanValue() : false));
        }
    }

    public static void S0(androidx.lifecycle.d0 d0Var, kv1.a aVar, com.alibaba.arch.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1452190214")) {
            iSurgeon.surgeon$dispatch("1452190214", new Object[]{d0Var, aVar, iVar});
            return;
        }
        kotlin.jvm.internal.i.f(d0Var, "$this_apply");
        d0Var.m(iVar);
        d0Var.o(d0Var);
        try {
            Result.constructor-impl(aVar.invoke());
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static void T0(androidx.lifecycle.d0 d0Var, AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV2, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2016025949")) {
            iSurgeon.surgeon$dispatch("2016025949", new Object[]{d0Var, aISkuGalaxyBottomBarVMV2, bool});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuGalaxyBottomBarVMV2, "this$0");
        if (kotlin.jvm.internal.i.a(bool, Boolean.TRUE)) {
            d0Var.m(aISkuGalaxyBottomBarVMV2.f1(true));
        }
    }

    public static void U0(AISkuGalaxyBottomBarVMV2$buyNowClick$1$1 aISkuGalaxyBottomBarVMV2$buyNowClick$1$1, BusinessResult businessResult) {
        Object obj;
        Object obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "6216710")) {
            iSurgeon.surgeon$dispatch("6216710", new Object[]{aISkuGalaxyBottomBarVMV2$buyNowClick$1$1, businessResult});
            return;
        }
        Integer numValueOf = businessResult != null ? Integer.valueOf(businessResult.mResultCode) : null;
        if (numValueOf == null || numValueOf.intValue() != 0) {
            aISkuGalaxyBottomBarVMV2$buyNowClick$1$1.invoke(Boolean.FALSE);
            return;
        }
        try {
            Object data = businessResult.getData();
            JSONObject jSONObject = data instanceof JSONObject ? (JSONObject) data : null;
            obj = Result.constructor-impl(jSONObject != null ? jSONObject.getString("success") : null);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        String str = (String) obj;
        try {
            Object data2 = businessResult.getData();
            JSONObject jSONObject2 = data2 instanceof JSONObject ? (JSONObject) data2 : null;
            obj2 = Result.constructor-impl(jSONObject2 != null ? jSONObject2.getString("errorList") : null);
        } catch (Throwable th2) {
            obj2 = Result.constructor-impl(kotlin.g.a(th2));
        }
        String str2 = (String) (Result.isFailure-impl(obj2) ? null : obj2);
        if (str != null && str.equals("true") && (str2 == null || str2.length() == 0)) {
            aISkuGalaxyBottomBarVMV2$buyNowClick$1$1.invoke(Boolean.TRUE);
        } else {
            aISkuGalaxyBottomBarVMV2$buyNowClick$1$1.invoke(Boolean.FALSE);
        }
    }

    public static void V0(androidx.lifecycle.d0 d0Var, String str, AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV2, ProductUltronDetail.RibbonInfo ribbonInfo, ProductUltronDetail.AppRemindMeInfo appRemindMeInfo, AISkuPanelViewModel aISkuPanelViewModel, com.alibaba.arch.i iVar) {
        Object objD;
        Object objD2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1339703817")) {
            iSurgeon.surgeon$dispatch("1339703817", new Object[]{d0Var, str, aISkuGalaxyBottomBarVMV2, ribbonInfo, appRemindMeInfo, aISkuPanelViewModel, iVar});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuGalaxyBottomBarVMV2, "this$0");
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "$skuViewModel");
        com.aliexpress.android.moduleaisku.ui.component.bottombar.o oVar = com.aliexpress.android.moduleaisku.ui.component.bottombar.o.a;
        String strO = aISkuGalaxyBottomBarVMV2.q.o();
        androidx.lifecycle.e0<JSONObject> e0VarO2 = aISkuPanelViewModel.o2();
        if (!(e0VarO2 instanceof androidx.lifecycle.d0) || e0VarO2.e()) {
            objD = e0VarO2.d();
        } else {
            LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
            Object obj = linkedHashMap.get(JSONObject.class);
            if (obj == null) {
                obj = com.aliexpress.android.moduleaisku.viewmodel.s.a;
                linkedHashMap.put(JSONObject.class, obj);
            }
            androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
            objD = android.taobao.windvane.extra.uc.v.a(e0VarO2, f0Var, f0Var);
        }
        JSONObject jSONObject = (JSONObject) objD;
        String string = jSONObject != null ? jSONObject.getString("customScene") : null;
        boolean zO3 = aISkuPanelViewModel.o3();
        com.aliexpress.android.moduleaisku.util.w wVar = new com.aliexpress.android.moduleaisku.util.w(aISkuPanelViewModel, 1);
        androidx.lifecycle.e0<JSONObject> e0VarO3 = aISkuPanelViewModel.o2();
        if (!(e0VarO3 instanceof androidx.lifecycle.d0) || e0VarO3.e()) {
            objD2 = e0VarO3.d();
        } else {
            LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
            Object obj2 = linkedHashMap2.get(JSONObject.class);
            if (obj2 == null) {
                obj2 = com.aliexpress.android.moduleaisku.viewmodel.t.a;
                linkedHashMap2.put(JSONObject.class, obj2);
            }
            androidx.lifecycle.f0 f0Var2 = (androidx.lifecycle.f0) obj2;
            objD2 = android.taobao.windvane.extra.uc.v.a(e0VarO3, f0Var2, f0Var2);
        }
        d0Var.m(oVar.d(str, aISkuGalaxyBottomBarVMV2.f, ribbonInfo, appRemindMeInfo, strO, string, zO3, wVar, (JSONObject) objD2));
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0130  */
    /* JADX WARN: Code duplicated, block: B:78:0x019c  */
    public static final q70.e W0(AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV2, GalaxySKUInfo galaxySKUInfo, int i2, String str) {
        Object objD;
        Object objD2;
        Object objD3;
        Object objD4;
        String string;
        String str2;
        String str3;
        androidx.lifecycle.e0<JSONObject> e0VarO2;
        Object objD5;
        aISkuGalaxyBottomBarVMV2.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2057143222")) {
            return (q70.e) iSurgeon.surgeon$dispatch("2057143222", new Object[]{aISkuGalaxyBottomBarVMV2, galaxySKUInfo, Integer.valueOf(i2), AISkuBuyNowScene.SCENE_SKU_BUY_NOW_CLICK, str});
        }
        androidx.lifecycle.d0<String> d0Var = aISkuGalaxyBottomBarVMV2.m;
        if (!(d0Var != null) || d0Var.e()) {
            objD = d0Var.d();
        } else {
            LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
            Object obj = linkedHashMap.get(String.class);
            if (obj == null) {
                obj = com.aliexpress.android.moduleaisku.viewmodel.c0.a;
                linkedHashMap.put(String.class, obj);
            }
            androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
            objD = aq0.a0.a(d0Var, f0Var, f0Var);
        }
        String str4 = (String) objD;
        i70.c.a aVar = aISkuGalaxyBottomBarVMV2.q;
        boolean zY = aVar.Y();
        LiveData<String> liveData = aISkuGalaxyBottomBarVMV2.s;
        if (!(liveData instanceof androidx.lifecycle.d0) || liveData.e()) {
            objD2 = liveData.d();
        } else {
            LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
            Object obj2 = linkedHashMap2.get(String.class);
            if (obj2 == null) {
                obj2 = com.aliexpress.android.moduleaisku.viewmodel.d0.a;
                linkedHashMap2.put(String.class, obj2);
            }
            androidx.lifecycle.f0 f0Var2 = (androidx.lifecycle.f0) obj2;
            objD2 = bc0.c.a(liveData, f0Var2, f0Var2);
        }
        String str5 = (String) objD2;
        com.aliexpress.android.moduleaisku.util.m mVar = com.aliexpress.android.moduleaisku.util.m.a;
        androidx.lifecycle.d0<SelectedShippingInfo> d0Var2 = aISkuGalaxyBottomBarVMV2.t;
        if (!(d0Var2 != null) || d0Var2.e()) {
            objD3 = d0Var2.d();
        } else {
            LinkedHashMap linkedHashMap3 = com.alibaba.arch.lifecycle.d.a;
            Object obj3 = linkedHashMap3.get(SelectedShippingInfo.class);
            if (obj3 == null) {
                obj3 = com.aliexpress.android.moduleaisku.viewmodel.e0.a;
                linkedHashMap3.put(SelectedShippingInfo.class, obj3);
            }
            androidx.lifecycle.f0 f0Var3 = (androidx.lifecycle.f0) obj3;
            objD3 = aq0.a0.a(d0Var2, f0Var3, f0Var3);
        }
        String strA = mVar.a(str4, galaxySKUInfo, (SelectedShippingInfo) objD3, aVar.k(), aISkuGalaxyBottomBarVMV2.N0().f2());
        com.aliexpress.android.moduleaisku.util.r rVar = com.aliexpress.android.moduleaisku.util.r.a;
        if (d0Var2 == null || d0Var2.e()) {
            objD4 = d0Var2.d();
        } else {
            LinkedHashMap linkedHashMap4 = com.alibaba.arch.lifecycle.d.a;
            Object obj4 = linkedHashMap4.get(SelectedShippingInfo.class);
            if (obj4 == null) {
                obj4 = com.aliexpress.android.moduleaisku.viewmodel.f0.a;
                linkedHashMap4.put(SelectedShippingInfo.class, obj4);
            }
            androidx.lifecycle.f0 f0Var4 = (androidx.lifecycle.f0) obj4;
            objD4 = aq0.a0.a(d0Var2, f0Var4, f0Var4);
        }
        SelectedShippingInfo selectedShippingInfo = (SelectedShippingInfo) objD4;
        String strK = aVar.k();
        AISkuPanelViewModel aISkuPanelViewModelN0 = aISkuGalaxyBottomBarVMV2.N0();
        if (aISkuPanelViewModelN0 == null || (e0VarO2 = aISkuPanelViewModelN0.o2()) == null) {
            string = null;
        } else {
            if (!(e0VarO2 instanceof androidx.lifecycle.d0) || e0VarO2.e()) {
                objD5 = e0VarO2.d();
            } else {
                LinkedHashMap linkedHashMap5 = com.alibaba.arch.lifecycle.d.a;
                Object obj5 = linkedHashMap5.get(JSONObject.class);
                if (obj5 == null) {
                    obj5 = com.aliexpress.android.moduleaisku.viewmodel.g0.a;
                    linkedHashMap5.put(JSONObject.class, obj5);
                }
                androidx.lifecycle.f0 f0Var5 = (androidx.lifecycle.f0) obj5;
                objD5 = android.taobao.windvane.extra.uc.v.a(e0VarO2, f0Var5, f0Var5);
            }
            JSONObject jSONObject = (JSONObject) objD5;
            if (jSONObject != null) {
                string = jSONObject.getString("buriedData");
            } else {
                string = null;
            }
        }
        String strA2 = rVar.a(str4, galaxySKUInfo, selectedShippingInfo, strK, string);
        Map<String, String> mapI1 = aISkuGalaxyBottomBarVMV2.i1(galaxySKUInfo);
        String strX = aVar.x();
        if (!kotlin.jvm.internal.i.a(strX, "from_buy_now")) {
            if (kotlin.jvm.internal.i.a(strX, "from_detail")) {
                str3 = "skuClick";
            } else {
                str2 = null;
            }
            q70.d dVarA2 = aISkuGalaxyBottomBarVMV2.N0().a2();
            String skuAttr = galaxySKUInfo.getSkuAttr();
            long skuId = galaxySKUInfo.getSkuId();
            String strValueOf = String.valueOf(i2);
            String strH = aVar.h();
            String strH2 = aVar.H();
            String strI = aVar.I();
            String strA3 = aVar.a();
            String strR = aVar.R();
            boolean zC1 = aISkuGalaxyBottomBarVMV2.N0().C1();
            JSONObject jSONObject2 = (JSONObject) aISkuGalaxyBottomBarVMV2.N0().o2().d();
            return dVarA2.a(str4, zY, skuAttr, skuId, strValueOf, str5, null, mapI1, strH, strH2, strI, strA3, strR, strA, strA2, zC1, null, str2, jSONObject2 != null ? jSONObject2.getJSONObject("bottomBarExtraInfo") : null, AISkuBuyNowScene.SCENE_SKU_BUY_NOW_CLICK, str);
        }
        str3 = "pdpBuyNow";
        str2 = str3;
        q70.d dVarA3 = aISkuGalaxyBottomBarVMV2.N0().a2();
        String skuAttr2 = galaxySKUInfo.getSkuAttr();
        long skuId2 = galaxySKUInfo.getSkuId();
        String strValueOf2 = String.valueOf(i2);
        String strH3 = aVar.h();
        String strH4 = aVar.H();
        String strI2 = aVar.I();
        String strA4 = aVar.a();
        String strR2 = aVar.R();
        boolean zC2 = aISkuGalaxyBottomBarVMV2.N0().C1();
        JSONObject jSONObject3 = (JSONObject) aISkuGalaxyBottomBarVMV2.N0().o2().d();
        return dVarA3.a(str4, zY, skuAttr2, skuId2, strValueOf2, str5, null, mapI1, strH3, strH4, strI2, strA4, strR2, strA, strA2, zC2, null, str2, jSONObject3 != null ? jSONObject3.getJSONObject("bottomBarExtraInfo") : null, AISkuBuyNowScene.SCENE_SKU_BUY_NOW_CLICK, str);
    }

    public static final void X0(AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV2, Map map, com.alibaba.arch.i iVar) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1790895963")) {
            iSurgeon.surgeon$dispatch("1790895963", new Object[]{aISkuGalaxyBottomBarVMV2, map, iVar});
            return;
        }
        if (kotlin.jvm.internal.i.a(map.get("detailDealToast"), "true") && kotlin.jvm.internal.i.a(iVar.a, com.alibaba.arch.h.d) && (obj = iVar.b) != null) {
            AISkuAddToShopcartResultPdpExtend aISkuAddToShopcartResultPdpExtend = (AISkuAddToShopcartResultPdpExtend) obj;
            if (((AddToShopcartResult) aISkuAddToShopcartResultPdpExtend).isSuccess || !TextUtils.isEmpty(((AddToShopcartResult) aISkuAddToShopcartResultPdpExtend).cartId)) {
                aISkuGalaxyBottomBarVMV2.p.m(((AddToShopcartResult) aISkuAddToShopcartResultPdpExtend).describe);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0057  */
    public final boolean A1() {
        String string;
        androidx.lifecycle.e0<JSONObject> e0VarO2;
        Object objD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1889513518")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1889513518", new Object[]{this})).booleanValue();
        }
        AISkuPanelViewModel aISkuPanelViewModelN0 = N0();
        if (aISkuPanelViewModelN0 == null || (e0VarO2 = aISkuPanelViewModelN0.o2()) == null) {
            string = null;
        } else {
            if (!(e0VarO2 instanceof androidx.lifecycle.d0) || e0VarO2.e()) {
                objD = e0VarO2.d();
            } else {
                LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
                Object obj = linkedHashMap.get(JSONObject.class);
                if (obj == null) {
                    obj = g0.a;
                    linkedHashMap.put(JSONObject.class, obj);
                }
                androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
                objD = android.taobao.windvane.extra.uc.v.a(e0VarO2, f0Var, f0Var);
            }
            JSONObject jSONObject = (JSONObject) objD;
            if (jSONObject != null) {
                string = jSONObject.getString("customScene");
            } else {
                string = null;
            }
        }
        return kotlin.jvm.internal.i.a(string, "AEMart");
    }

    public final boolean B1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-669692717") ? ((Boolean) iSurgeon.surgeon$dispatch("-669692717", new Object[]{this})).booleanValue() : kotlin.jvm.internal.i.a(this.q.o(), "cart");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bc  */
    public final boolean C1() {
        String string;
        boolean zBooleanValue;
        Object objD;
        Object objD2;
        GalaxyAmount originPrice;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "276271766")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("276271766", new Object[]{this})).booleanValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1196008316")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1196008316", new Object[]{this})).booleanValue();
        } else {
            androidx.lifecycle.e0<JSONObject> e0VarO2 = N0().o2();
            String string2 = null;
            if (e0VarO2 == null) {
                string = null;
            } else {
                if (!(e0VarO2 instanceof androidx.lifecycle.d0) || e0VarO2.e()) {
                    objD2 = e0VarO2.d();
                } else {
                    LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
                    Object obj = linkedHashMap.get(JSONObject.class);
                    if (obj == null) {
                        obj = com.aliexpress.android.moduleaisku.viewmodel.i0.a;
                        linkedHashMap.put(JSONObject.class, obj);
                    }
                    androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
                    objD2 = android.taobao.windvane.extra.uc.v.a(e0VarO2, f0Var, f0Var);
                }
                JSONObject jSONObject = (JSONObject) objD2;
                if (jSONObject != null) {
                    string = jSONObject.getString("customScene");
                } else {
                    string = null;
                }
            }
            if (kotlin.jvm.internal.i.a(string, "nnChannel")) {
                androidx.lifecycle.e0<JSONObject> e0VarO3 = N0().o2();
                if (e0VarO3 != null) {
                    if (!(e0VarO3 instanceof androidx.lifecycle.d0) || e0VarO3.e()) {
                        objD = e0VarO3.d();
                    } else {
                        LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
                        Object obj2 = linkedHashMap2.get(JSONObject.class);
                        if (obj2 == null) {
                            obj2 = com.aliexpress.android.moduleaisku.viewmodel.j0.a;
                            linkedHashMap2.put(JSONObject.class, obj2);
                        }
                        androidx.lifecycle.f0 f0Var2 = (androidx.lifecycle.f0) obj2;
                        objD = android.taobao.windvane.extra.uc.v.a(e0VarO3, f0Var2, f0Var2);
                    }
                    JSONObject jSONObject2 = (JSONObject) objD;
                    if (jSONObject2 != null) {
                        string2 = jSONObject2.getString("subScene");
                    }
                }
                if (kotlin.jvm.internal.i.a(string2, "freeGift")) {
                    zBooleanValue = true;
                } else {
                    zBooleanValue = false;
                }
            } else {
                zBooleanValue = false;
            }
        }
        if (zBooleanValue) {
            GalaxySKUInfo galaxySKUInfo = (GalaxySKUInfo) this.e.d();
            if (((galaxySKUInfo == null || (originPrice = galaxySKUInfo.getOriginPrice()) == null) ? -1.0d : originPrice.value) == 0.0d) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0058  */
    /* JADX WARN: Code duplicated, block: B:41:0x0099  */
    public final boolean D1() {
        String string;
        String string2;
        androidx.lifecycle.e0<JSONObject> e0VarO2;
        Object objD;
        androidx.lifecycle.e0<JSONObject> e0VarO3;
        Object objD2;
        androidx.lifecycle.e0<JSONObject> e0VarO4;
        Object objD3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1362159624")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1362159624", new Object[]{this})).booleanValue();
        }
        AISkuPanelViewModel aISkuPanelViewModelN0 = N0();
        String string3 = null;
        if (aISkuPanelViewModelN0 == null || (e0VarO4 = aISkuPanelViewModelN0.o2()) == null) {
            string = null;
        } else {
            if (!(e0VarO4 instanceof androidx.lifecycle.d0) || e0VarO4.e()) {
                objD3 = e0VarO4.d();
            } else {
                LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
                Object obj = linkedHashMap.get(JSONObject.class);
                if (obj == null) {
                    obj = h0.a;
                    linkedHashMap.put(JSONObject.class, obj);
                }
                androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
                objD3 = android.taobao.windvane.extra.uc.v.a(e0VarO4, f0Var, f0Var);
            }
            JSONObject jSONObject = (JSONObject) objD3;
            if (jSONObject != null) {
                string = jSONObject.getString("customScene");
            } else {
                string = null;
            }
        }
        if (!kotlin.jvm.internal.i.a(string, "nnChannel")) {
            AISkuPanelViewModel aISkuPanelViewModelN1 = N0();
            if (aISkuPanelViewModelN1 == null || (e0VarO3 = aISkuPanelViewModelN1.o2()) == null) {
                string2 = null;
            } else {
                if (!(e0VarO3 instanceof androidx.lifecycle.d0) || e0VarO3.e()) {
                    objD2 = e0VarO3.d();
                } else {
                    LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
                    Object obj2 = linkedHashMap2.get(JSONObject.class);
                    if (obj2 == null) {
                        obj2 = i0.a;
                        linkedHashMap2.put(JSONObject.class, obj2);
                    }
                    androidx.lifecycle.f0 f0Var2 = (androidx.lifecycle.f0) obj2;
                    objD2 = android.taobao.windvane.extra.uc.v.a(e0VarO3, f0Var2, f0Var2);
                }
                JSONObject jSONObject2 = (JSONObject) objD2;
                if (jSONObject2 != null) {
                    string2 = jSONObject2.getString("customScene");
                } else {
                    string2 = null;
                }
            }
            if (!kotlin.jvm.internal.i.a(string2, "fullDiscount")) {
                AISkuPanelViewModel aISkuPanelViewModelN2 = N0();
                if (aISkuPanelViewModelN2 != null && (e0VarO2 = aISkuPanelViewModelN2.o2()) != null) {
                    if (!(e0VarO2 instanceof androidx.lifecycle.d0) || e0VarO2.e()) {
                        objD = e0VarO2.d();
                    } else {
                        LinkedHashMap linkedHashMap3 = com.alibaba.arch.lifecycle.d.a;
                        Object obj3 = linkedHashMap3.get(JSONObject.class);
                        if (obj3 == null) {
                            obj3 = j0.a;
                            linkedHashMap3.put(JSONObject.class, obj3);
                        }
                        androidx.lifecycle.f0 f0Var3 = (androidx.lifecycle.f0) obj3;
                        objD = android.taobao.windvane.extra.uc.v.a(e0VarO2, f0Var3, f0Var3);
                    }
                    JSONObject jSONObject3 = (JSONObject) objD;
                    if (jSONObject3 != null) {
                        string3 = jSONObject3.getString("customScene");
                    }
                }
                if (!kotlin.jvm.internal.i.a(string3, "addToCartSendMessage")) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean E1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-117401338") ? ((Boolean) iSurgeon.surgeon$dispatch("-117401338", new Object[]{this})).booleanValue() : kotlin.jvm.internal.i.a(this.q.o(), "nnchannel");
    }

    public final boolean F1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "689369989") ? ((Boolean) iSurgeon.surgeon$dispatch("689369989", new Object[]{this})).booleanValue() : kotlin.jvm.internal.i.a(this.q.S(), "socialShare");
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0057  */
    public final boolean G1() {
        String string;
        androidx.lifecycle.e0<JSONObject> e0VarO2;
        Object objD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1002108101")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1002108101", new Object[]{this})).booleanValue();
        }
        AISkuPanelViewModel aISkuPanelViewModelN0 = N0();
        if (aISkuPanelViewModelN0 == null || (e0VarO2 = aISkuPanelViewModelN0.o2()) == null) {
            string = null;
        } else {
            if (!(e0VarO2 instanceof androidx.lifecycle.d0) || e0VarO2.e()) {
                objD = e0VarO2.d();
            } else {
                LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
                Object obj = linkedHashMap.get(JSONObject.class);
                if (obj == null) {
                    obj = k0.a;
                    linkedHashMap.put(JSONObject.class, obj);
                }
                androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
                objD = android.taobao.windvane.extra.uc.v.a(e0VarO2, f0Var, f0Var);
            }
            JSONObject jSONObject = (JSONObject) objD;
            if (jSONObject != null) {
                string = jSONObject.getString("customScene");
            } else {
                string = null;
            }
        }
        return kotlin.jvm.internal.i.a(string, "prime");
    }

    public final boolean H1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "189929470")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("189929470", new Object[]{this})).booleanValue();
        }
        i70.c.a aVar = this.q;
        return kotlin.jvm.internal.i.a(aVar.o(), "switchsku") || kotlin.jvm.internal.i.a(aVar.v(), "handleOutside");
    }

    public final void I1(@Nullable String str) {
        Object objD;
        Object objD2;
        Object objD3;
        Object objD4;
        Object objD5;
        Map<String, String> mapE1;
        Object obj;
        Object objD6;
        Object objD7;
        String strE;
        androidx.lifecycle.e0<JSONObject> e0VarO2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1736908948")) {
            iSurgeon.surgeon$dispatch("1736908948", new Object[]{this, str});
            return;
        }
        xm.a aVar = new xm.a();
        if (TextUtils.isEmpty(str)) {
            aVar.a = "SwitchSkuByPanel";
        } else {
            aVar.a = str;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        androidx.lifecycle.d0<String> d0Var = this.m;
        if (!(d0Var != null) || d0Var.e()) {
            objD = d0Var.d();
        } else {
            LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
            Object obj2 = linkedHashMap2.get(String.class);
            if (obj2 == null) {
                obj2 = l0.a;
                linkedHashMap2.put(String.class, obj2);
            }
            androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj2;
            objD = aq0.a0.a(d0Var, f0Var, f0Var);
        }
        linkedHashMap.put("productId", objD);
        LiveData<GalaxySKUInfo> liveData = this.e;
        boolean z2 = liveData instanceof androidx.lifecycle.d0;
        if (!z2 || liveData.e()) {
            objD2 = liveData.d();
        } else {
            LinkedHashMap linkedHashMap3 = com.alibaba.arch.lifecycle.d.a;
            Object obj3 = linkedHashMap3.get(GalaxySKUInfo.class);
            if (obj3 == null) {
                obj3 = m0.a;
                linkedHashMap3.put(GalaxySKUInfo.class, obj3);
            }
            androidx.lifecycle.f0 f0Var2 = (androidx.lifecycle.f0) obj3;
            objD2 = bc0.c.a(liveData, f0Var2, f0Var2);
        }
        GalaxySKUInfo galaxySKUInfo = (GalaxySKUInfo) objD2;
        String string = null;
        String strB = galaxySKUInfo != null ? com.aliexpress.android.moduleaisku.ui.t.b(galaxySKUInfo) : null;
        linkedHashMap.put("skuId", strB);
        androidx.lifecycle.d0<Integer> d0Var2 = this.r;
        if (d0Var2 == null || d0Var2.e()) {
            objD3 = d0Var2.d();
        } else {
            LinkedHashMap linkedHashMap4 = com.alibaba.arch.lifecycle.d.a;
            Object obj4 = linkedHashMap4.get(Integer.class);
            if (obj4 == null) {
                obj4 = n0.a;
                linkedHashMap4.put(Integer.class, obj4);
            }
            androidx.lifecycle.f0 f0Var3 = (androidx.lifecycle.f0) obj4;
            objD3 = aq0.a0.a(d0Var2, f0Var3, f0Var3);
        }
        Integer num = (Integer) objD3;
        int iIntValue = num != null ? num.intValue() : 1;
        linkedHashMap.put("quantity", String.valueOf(iIntValue));
        i70.c.a aVar2 = this.q;
        linkedHashMap.put("eventId", aVar2.n());
        linkedHashMap.put("business", aVar2.g());
        LiveData<String> liveData2 = this.s;
        if (!(liveData2 instanceof androidx.lifecycle.d0) || liveData2.e()) {
            objD4 = liveData2.d();
        } else {
            LinkedHashMap linkedHashMap5 = com.alibaba.arch.lifecycle.d.a;
            Object obj5 = linkedHashMap5.get(String.class);
            if (obj5 == null) {
                obj5 = o0.a;
                linkedHashMap5.put(String.class, obj5);
            }
            androidx.lifecycle.f0 f0Var4 = (androidx.lifecycle.f0) obj5;
            objD4 = bc0.c.a(liveData2, f0Var4, f0Var4);
        }
        linkedHashMap.put("logisticService", objD4);
        AISkuPanelViewModel aISkuPanelViewModelN0 = N0();
        if (aISkuPanelViewModelN0 != null && (e0VarO2 = aISkuPanelViewModelN0.o2()) != null && (jSONObject = (JSONObject) e0VarO2.d()) != null && (jSONObject2 = jSONObject.getJSONObject("pdpCartSkuParams")) != null && (jSONObject3 = jSONObject2.getJSONObject(strB)) != null) {
            string = jSONObject3.getString("customizeInfoId");
        }
        linkedHashMap.put("customizeInfoId", string);
        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
        linkedHashMap6.put("spm-pre", N0().i3());
        linkedHashMap6.put("spm-url", N0().j3());
        linkedHashMap6.put("sourceType", N0().D2().R());
        linkedHashMap6.put("sourceChannel", N0().D2().h());
        linkedHashMap.put("addSourceChannel", JSON.toJSONString(linkedHashMap6));
        i70.c.a aVarD2 = N0().D2();
        if (aVarD2 != null && (strE = aVarD2.e()) != null) {
            linkedHashMap.put("backInfo", strE);
        }
        if (kotlin.jvm.internal.i.a(aVar2.n(), "2198")) {
            LiveData<GalaxySKUPrice> liveDataC2 = N0().C2();
            if (!(liveDataC2 instanceof androidx.lifecycle.d0) || liveDataC2.e()) {
                objD6 = liveDataC2.d();
            } else {
                LinkedHashMap linkedHashMap7 = com.alibaba.arch.lifecycle.d.a;
                Object obj6 = linkedHashMap7.get(GalaxySKUPrice.class);
                if (obj6 == null) {
                    obj6 = p0.a;
                    linkedHashMap7.put(GalaxySKUPrice.class, obj6);
                }
                androidx.lifecycle.f0 f0Var5 = (androidx.lifecycle.f0) obj6;
                objD6 = bc0.c.a(liveDataC2, f0Var5, f0Var5);
            }
            linkedHashMap.put("skuPrice", objD6);
            androidx.lifecycle.d0<CalculateFreightResult.FreightItem> d0VarR2 = N0().R2();
            if (d0VarR2 == null || d0VarR2.e()) {
                objD7 = d0VarR2.d();
            } else {
                LinkedHashMap linkedHashMap8 = com.alibaba.arch.lifecycle.d.a;
                Object obj7 = linkedHashMap8.get(CalculateFreightResult.FreightItem.class);
                if (obj7 == null) {
                    obj7 = q0.a;
                    linkedHashMap8.put(CalculateFreightResult.FreightItem.class, obj7);
                }
                androidx.lifecycle.f0 f0Var6 = (androidx.lifecycle.f0) obj7;
                objD7 = aq0.a0.a(d0VarR2, f0Var6, f0Var6);
            }
            linkedHashMap.put("shippingSelected", new ShippingSelected((CalculateFreightResult.FreightItem) objD7, iIntValue));
            linkedHashMap.put("selectedPropIds", N0().h2());
        }
        if (!z2 || liveData.e()) {
            objD5 = liveData.d();
        } else {
            LinkedHashMap linkedHashMap9 = com.alibaba.arch.lifecycle.d.a;
            Object obj8 = linkedHashMap9.get(GalaxySKUInfo.class);
            if (obj8 == null) {
                obj8 = r0.a;
                linkedHashMap9.put(GalaxySKUInfo.class, obj8);
            }
            androidx.lifecycle.f0 f0Var7 = (androidx.lifecycle.f0) obj8;
            objD5 = bc0.c.a(liveData, f0Var7, f0Var7);
        }
        GalaxySKUInfo galaxySKUInfo2 = (GalaxySKUInfo) objD5;
        if (galaxySKUInfo2 != null && (mapE1 = N0().E1(galaxySKUInfo2)) != null) {
            try {
                linkedHashMap.put("carAdditionalInfo4BuyNow", JSON.toJSONString(mapE1));
                obj = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                th2.printStackTrace();
            }
            Result.box-impl(obj);
        }
        aVar.b = linkedHashMap;
        vm.e.a().e(aVar, EventMode.BROADCAST);
        com.aliexpress.android.moduleaisku.util.k.a.a(linkedHashMap, "SwitchSkuByPanel");
        EventCenter.b().d(EventBean.build(EventType.build("updateSKUFromCollectCard", 2198), linkedHashMap));
    }

    public final void J1(JSONObject jSONObject, JSONObject jSONObject2, long j2) {
        String string;
        JSONObject jSONObject3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "514999186")) {
            iSurgeon.surgeon$dispatch("514999186", new Object[]{this, jSONObject, jSONObject2, Long.valueOf(j2)});
            return;
        }
        if (jSONObject2 == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-671525688")) {
            string = (String) iSurgeon2.surgeon$dispatch("-671525688", new Object[]{this, jSONObject2, Long.valueOf(j2)});
        } else {
            JSONObject jSONObject4 = jSONObject2.getJSONObject("pdpBuySkuParams");
            string = (jSONObject4 == null || (jSONObject3 = jSONObject4.getJSONObject(String.valueOf(j2))) == null) ? null : jSONObject3.getString("customizeInfoId");
        }
        jSONObject.put("customizeInfoId", string);
    }

    public final void K1(int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "648918011")) {
            iSurgeon.surgeon$dispatch("648918011", new Object[]{this, Integer.valueOf(i2)});
        } else {
            this.z = i2;
        }
    }

    public final void L1() {
        Object objD;
        AISkuBottomBarRight right;
        List<AISkuBottomBarButtons> buttons;
        Object next;
        AISkuBottomBarButtons.ExtraMap extraMap;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1017367200")) {
            iSurgeon.surgeon$dispatch("1017367200", new Object[]{this});
            return;
        }
        com.alibaba.arch.i iVar = new com.alibaba.arch.i(com.alibaba.arch.h.e, Boolean.TRUE);
        final androidx.lifecycle.d0<com.alibaba.arch.i<Boolean>> d0Var = this.g;
        d0Var.m(iVar);
        ProductUltronDetail.AppRemindMeInfo appRemindMeInfo = null;
        AISkuBottomBarData aISkuBottomBarData = this.f;
        if (aISkuBottomBarData != null && (right = aISkuBottomBarData.getRight()) != null && (buttons = right.getButtons()) != null) {
            Iterator<T> it = buttons.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                AISkuBottomBarButtons aISkuBottomBarButtons = (AISkuBottomBarButtons) next;
                if (kotlin.jvm.internal.i.a(aISkuBottomBarButtons.type, "remindMe")) {
                    AISkuBottomBarButtons.ExtraMap extraMap2 = aISkuBottomBarButtons.extraMap;
                    if ((extraMap2 != null ? extraMap2.remindMeInfo : null) != null) {
                        break;
                    }
                }
            }
            AISkuBottomBarButtons aISkuBottomBarButtons2 = (AISkuBottomBarButtons) next;
            if (aISkuBottomBarButtons2 != null && (extraMap = aISkuBottomBarButtons2.extraMap) != null) {
                appRemindMeInfo = extraMap.remindMeInfo;
            }
        }
        androidx.lifecycle.d0<String> d0Var2 = this.m;
        if (d0Var2 == null || d0Var2.e()) {
            objD = d0Var2.d();
        } else {
            LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
            Object obj = linkedHashMap.get(String.class);
            if (obj == null) {
                obj = t0.a;
                linkedHashMap.put(String.class, obj);
            }
            androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
            objD = aq0.a0.a(d0Var2, f0Var, f0Var);
        }
        d0Var.n(this.k.a((String) objD, appRemindMeInfo), new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaisku.viewmodel.r
            public final void onChanged(Object obj2) {
                AISkuGalaxyBottomBarVMV2.O0(this, d0Var, (com.alibaba.arch.i) obj2);
            }
        });
    }

    public final void Y0() {
        Object objD;
        Object objD2;
        Object objD3;
        androidx.lifecycle.e0<JSONObject> e0VarO2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "200167982")) {
            iSurgeon.surgeon$dispatch("200167982", new Object[]{this});
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        androidx.lifecycle.d0<String> d0Var = this.m;
        if (d0Var == null || d0Var.e()) {
            objD = d0Var.d();
        } else {
            LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
            Object obj = linkedHashMap2.get(String.class);
            if (obj == null) {
                obj = g.a;
                linkedHashMap2.put(String.class, obj);
            }
            androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
            objD = aq0.a0.a(d0Var, f0Var, f0Var);
        }
        linkedHashMap.put("productId", objD);
        LiveData<GalaxySKUInfo> liveData = this.e;
        if (!(liveData instanceof androidx.lifecycle.d0) || liveData.e()) {
            objD2 = liveData.d();
        } else {
            LinkedHashMap linkedHashMap3 = com.alibaba.arch.lifecycle.d.a;
            Object obj2 = linkedHashMap3.get(GalaxySKUInfo.class);
            if (obj2 == null) {
                obj2 = h.a;
                linkedHashMap3.put(GalaxySKUInfo.class, obj2);
            }
            androidx.lifecycle.f0 f0Var2 = (androidx.lifecycle.f0) obj2;
            objD2 = bc0.c.a(liveData, f0Var2, f0Var2);
        }
        GalaxySKUInfo galaxySKUInfo = (GalaxySKUInfo) objD2;
        String string = null;
        String strB = galaxySKUInfo != null ? com.aliexpress.android.moduleaisku.ui.t.b(galaxySKUInfo) : null;
        linkedHashMap.put("skuId", strB);
        androidx.lifecycle.d0<Integer> d0Var2 = this.r;
        if (d0Var2 == null || d0Var2.e()) {
            objD3 = d0Var2.d();
        } else {
            LinkedHashMap linkedHashMap4 = com.alibaba.arch.lifecycle.d.a;
            Object obj3 = linkedHashMap4.get(Integer.class);
            if (obj3 == null) {
                obj3 = i.a;
                linkedHashMap4.put(Integer.class, obj3);
            }
            androidx.lifecycle.f0 f0Var3 = (androidx.lifecycle.f0) obj3;
            objD3 = aq0.a0.a(d0Var2, f0Var3, f0Var3);
        }
        Integer num = (Integer) objD3;
        linkedHashMap.put("quantity", String.valueOf(num != null ? num.intValue() : 1));
        AISkuPanelViewModel aISkuPanelViewModelN0 = N0();
        if (aISkuPanelViewModelN0 != null && (e0VarO2 = aISkuPanelViewModelN0.o2()) != null && (jSONObject = (JSONObject) e0VarO2.d()) != null && (jSONObject2 = jSONObject.getJSONObject("pdpCartSkuParams")) != null && (jSONObject3 = jSONObject2.getJSONObject(strB)) != null) {
            string = jSONObject3.getString("customizeInfoId");
        }
        linkedHashMap.put("customizeInfoId", string);
        EventCenter.b().d(EventBean.build(EventType.build("sku_info_exchanged", 2194), linkedHashMap));
    }

    public final void Z0() {
        Object objD;
        Object objD2;
        Object objD3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1981622414")) {
            iSurgeon.surgeon$dispatch("-1981622414", new Object[]{this});
            return;
        }
        xm.a aVar = new xm.a();
        aVar.a = "AEDetailNPieceAddedToCart";
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        i70.c.a aVar2 = this.q;
        linkedHashMap.put("eventId", aVar2.n());
        androidx.lifecycle.d0<String> d0Var = this.m;
        if (d0Var == null || d0Var.e()) {
            objD = d0Var.d();
        } else {
            LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
            Object obj = linkedHashMap2.get(String.class);
            if (obj == null) {
                obj = j.a;
                linkedHashMap2.put(String.class, obj);
            }
            androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
            objD = aq0.a0.a(d0Var, f0Var, f0Var);
        }
        linkedHashMap.put("productId", objD);
        LiveData<GalaxySKUInfo> liveData = this.e;
        if (!(liveData instanceof androidx.lifecycle.d0) || liveData.e()) {
            objD2 = liveData.d();
        } else {
            LinkedHashMap linkedHashMap3 = com.alibaba.arch.lifecycle.d.a;
            Object obj2 = linkedHashMap3.get(GalaxySKUInfo.class);
            if (obj2 == null) {
                obj2 = k.a;
                linkedHashMap3.put(GalaxySKUInfo.class, obj2);
            }
            androidx.lifecycle.f0 f0Var2 = (androidx.lifecycle.f0) obj2;
            objD2 = bc0.c.a(liveData, f0Var2, f0Var2);
        }
        GalaxySKUInfo galaxySKUInfo = (GalaxySKUInfo) objD2;
        linkedHashMap.put("skuId", galaxySKUInfo != null ? com.aliexpress.android.moduleaisku.ui.t.b(galaxySKUInfo) : null);
        androidx.lifecycle.d0<Integer> d0Var2 = this.r;
        if (d0Var2 == null || d0Var2.e()) {
            objD3 = d0Var2.d();
        } else {
            LinkedHashMap linkedHashMap4 = com.alibaba.arch.lifecycle.d.a;
            Object obj3 = linkedHashMap4.get(Integer.class);
            if (obj3 == null) {
                obj3 = l.a;
                linkedHashMap4.put(Integer.class, obj3);
            }
            androidx.lifecycle.f0 f0Var3 = (androidx.lifecycle.f0) obj3;
            objD3 = aq0.a0.a(d0Var2, f0Var3, f0Var3);
        }
        Integer num = (Integer) objD3;
        linkedHashMap.put("quantity", String.valueOf(num != null ? num.intValue() : 1));
        String strG = aVar2.g();
        if (strG == null) {
            strG = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMap.put("business", strG);
        if (C1()) {
            linkedHashMap.put("isFreeGift", "true");
        }
        if (!TextUtils.isEmpty(aVar2.r()) && com.aliexpress.android.moduleaisku.util.z.a.a()) {
            linkedHashMap.put("fromPageHash", aVar2.r());
        }
        aVar.b = linkedHashMap;
        vm.e.a().e(aVar, EventMode.BROADCAST);
        com.aliexpress.android.moduleaisku.util.k.a.a(linkedHashMap, "AEDetailNPieceAddedToCart");
        String str = (String) linkedHashMap.get("fromPageHash");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1894165950")) {
            iSurgeon2.surgeon$dispatch("1894165950", new Object[]{this, str});
            return;
        }
        try {
            if (kotlin.collections.y.A(kotlin.collections.r.g(new String[]{"570", "571", "572", "573", "574"}), aVar2.R()) && TextUtils.isEmpty(str)) {
                ke.i.u("Page_Detail_NNChannelUTOutput", kotlin.collections.i0.e());
            }
            Result.constructor-impl(aVar2);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004f  */
    public final void a1(@NotNull Activity activity) {
        String str;
        Object objD;
        Object objD2;
        Object objD3;
        AISkuBottomBarRight right;
        List<AISkuBottomBarButtons> buttons;
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2100020379")) {
            iSurgeon.surgeon$dispatch("-2100020379", new Object[]{this, activity});
            return;
        }
        AISkuBottomBarData aISkuBottomBarData = this.f;
        if (aISkuBottomBarData == null || (right = aISkuBottomBarData.getRight()) == null || (buttons = right.getButtons()) == null) {
            str = null;
        } else {
            Iterator<T> it = buttons.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!kotlin.jvm.internal.i.a(((AISkuBottomBarButtons) next).type, "addToCart"));
            AISkuBottomBarButtons aISkuBottomBarButtons = (AISkuBottomBarButtons) next;
            if (aISkuBottomBarButtons != null) {
                str = ((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons).actionTarget;
            } else {
                str = null;
            }
        }
        if (str != null) {
            StringBuilder sbB = android.taobao.windvane.extra.uc.v.b(str, "&productId=");
            androidx.lifecycle.d0<String> d0Var = this.m;
            if (d0Var == null || d0Var.e()) {
                objD = d0Var.d();
            } else {
                LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
                Object obj = linkedHashMap.get(String.class);
                if (obj == null) {
                    obj = com.aliexpress.android.moduleaisku.viewmodel.u.a;
                    linkedHashMap.put(String.class, obj);
                }
                androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
                objD = aq0.a0.a(d0Var, f0Var, f0Var);
            }
            sbB.append((String) objD);
            sbB.append("&skuId=");
            LiveData<GalaxySKUInfo> liveData = this.e;
            if (!(liveData instanceof androidx.lifecycle.d0) || liveData.e()) {
                objD2 = liveData.d();
            } else {
                LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
                Object obj2 = linkedHashMap2.get(GalaxySKUInfo.class);
                if (obj2 == null) {
                    obj2 = com.aliexpress.android.moduleaisku.viewmodel.v.a;
                    linkedHashMap2.put(GalaxySKUInfo.class, obj2);
                }
                androidx.lifecycle.f0 f0Var2 = (androidx.lifecycle.f0) obj2;
                objD2 = bc0.c.a(liveData, f0Var2, f0Var2);
            }
            GalaxySKUInfo galaxySKUInfo = (GalaxySKUInfo) objD2;
            sbB.append(galaxySKUInfo != null ? com.aliexpress.android.moduleaisku.ui.t.b(galaxySKUInfo) : null);
            sbB.append("&quantity=");
            androidx.lifecycle.d0<Integer> d0Var2 = this.r;
            if (d0Var2 == null || d0Var2.e()) {
                objD3 = d0Var2.d();
            } else {
                LinkedHashMap linkedHashMap3 = com.alibaba.arch.lifecycle.d.a;
                Object obj3 = linkedHashMap3.get(Integer.class);
                if (obj3 == null) {
                    obj3 = com.aliexpress.android.moduleaisku.viewmodel.w.a;
                    linkedHashMap3.put(Integer.class, obj3);
                }
                androidx.lifecycle.f0 f0Var3 = (androidx.lifecycle.f0) obj3;
                objD3 = aq0.a0.a(d0Var2, f0Var3, f0Var3);
            }
            Integer num = (Integer) objD3;
            sbB.append(num != null ? num.intValue() : 1);
            String string = sbB.toString();
            if (C1()) {
                string = android.taobao.windvane.jsbridge.api.d.b(string, "&isFreeGift=true");
            }
            i70.c.a aVar = this.q;
            String strG = aVar.g();
            if (strG != null && strG.length() > 0) {
                StringBuilder sbB2 = android.taobao.windvane.extra.uc.v.b(string, "&business=");
                sbB2.append(aVar.g());
                string = sbB2.toString();
            }
            Nav.d(activity).z(string);
        }
    }

    public final void b1() {
        Object objD;
        Object objD2;
        Object objD3;
        androidx.lifecycle.e0<JSONObject> e0VarO2;
        Object objD4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1404776871")) {
            iSurgeon.surgeon$dispatch("1404776871", new Object[]{this});
            return;
        }
        xm.a aVar = new xm.a();
        aVar.a = "AEDetailNPieceAddedToCart";
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        androidx.lifecycle.d0<String> d0Var = this.m;
        if (d0Var == null || d0Var.e()) {
            objD = d0Var.d();
        } else {
            LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
            Object obj = linkedHashMap2.get(String.class);
            if (obj == null) {
                obj = m.a;
                linkedHashMap2.put(String.class, obj);
            }
            androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
            objD = aq0.a0.a(d0Var, f0Var, f0Var);
        }
        linkedHashMap.put("productId", objD);
        LiveData<GalaxySKUInfo> liveData = this.e;
        if (!(liveData instanceof androidx.lifecycle.d0) || liveData.e()) {
            objD2 = liveData.d();
        } else {
            LinkedHashMap linkedHashMap3 = com.alibaba.arch.lifecycle.d.a;
            Object obj2 = linkedHashMap3.get(GalaxySKUInfo.class);
            if (obj2 == null) {
                obj2 = n.a;
                linkedHashMap3.put(GalaxySKUInfo.class, obj2);
            }
            androidx.lifecycle.f0 f0Var2 = (androidx.lifecycle.f0) obj2;
            objD2 = bc0.c.a(liveData, f0Var2, f0Var2);
        }
        GalaxySKUInfo galaxySKUInfo = (GalaxySKUInfo) objD2;
        String string = null;
        linkedHashMap.put("skuId", galaxySKUInfo != null ? com.aliexpress.android.moduleaisku.ui.t.b(galaxySKUInfo) : null);
        androidx.lifecycle.d0<Integer> d0Var2 = this.r;
        if (d0Var2 == null || d0Var2.e()) {
            objD3 = d0Var2.d();
        } else {
            LinkedHashMap linkedHashMap4 = com.alibaba.arch.lifecycle.d.a;
            Object obj3 = linkedHashMap4.get(Integer.class);
            if (obj3 == null) {
                obj3 = o.a;
                linkedHashMap4.put(Integer.class, obj3);
            }
            androidx.lifecycle.f0 f0Var3 = (androidx.lifecycle.f0) obj3;
            objD3 = aq0.a0.a(d0Var2, f0Var3, f0Var3);
        }
        Integer num = (Integer) objD3;
        linkedHashMap.put("quantity", String.valueOf(num != null ? num.intValue() : 1));
        AISkuPanelViewModel aISkuPanelViewModelN0 = N0();
        if (aISkuPanelViewModelN0 != null && (e0VarO2 = aISkuPanelViewModelN0.o2()) != null) {
            if (!(e0VarO2 instanceof androidx.lifecycle.d0) || e0VarO2.e()) {
                objD4 = e0VarO2.d();
            } else {
                LinkedHashMap linkedHashMap5 = com.alibaba.arch.lifecycle.d.a;
                Object obj4 = linkedHashMap5.get(JSONObject.class);
                if (obj4 == null) {
                    obj4 = p.a;
                    linkedHashMap5.put(JSONObject.class, obj4);
                }
                androidx.lifecycle.f0 f0Var4 = (androidx.lifecycle.f0) obj4;
                objD4 = android.taobao.windvane.extra.uc.v.a(e0VarO2, f0Var4, f0Var4);
            }
            JSONObject jSONObject = (JSONObject) objD4;
            if (jSONObject != null) {
                string = jSONObject.getString("customScene");
            }
        }
        if (string == null) {
            string = "AEMart";
        }
        linkedHashMap.put("business", string);
        i70.c.a aVar2 = this.q;
        if (!TextUtils.isEmpty(aVar2.r())) {
            linkedHashMap.put("fromPageHash", aVar2.r());
        }
        aVar.b = linkedHashMap;
        vm.e.a().e(aVar, EventMode.BROADCAST);
        com.aliexpress.android.moduleaisku.util.k.a.a(linkedHashMap, "AEDetailNPieceAddedToCart");
    }

    public final void c1(long j2) throws JSONException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "534274795")) {
            iSurgeon.surgeon$dispatch("534274795", new Object[]{this, Long.valueOf(j2)});
            return;
        }
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        jSONObject.put("userTextType", "StockNotEnough");
        i70.k.b("SKU", "AddCart", System.currentTimeMillis() - j2, (String) N0().k3().d(), null, jSONObject, 16);
    }

    /* JADX WARN: Code duplicated, block: B:119:0x021f  */
    /* JADX WARN: Code duplicated, block: B:163:0x02e2  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void d1(@Nullable Activity activity) throws JSONException {
        Object objD;
        Object objD2;
        Object objD3;
        Object objD4;
        Object objD5;
        String string;
        String string2;
        String selectedShippingCode;
        Map map;
        androidx.lifecycle.e0<JSONObject> e0VarO2;
        Object objD6;
        String selectedShippingCode2;
        Object objD7;
        Map map2;
        androidx.lifecycle.e0<JSONObject> e0VarO3;
        Object objD8;
        androidx.lifecycle.e0<JSONObject> e0VarO4;
        Object objD9;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1727856489")) {
            iSurgeon.surgeon$dispatch("-1727856489", new Object[]{this, activity});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LiveData<GalaxySKUInfo> liveData = this.e;
        if (!(liveData instanceof androidx.lifecycle.d0) || liveData.e()) {
            objD = liveData.d();
        } else {
            LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
            Object obj = linkedHashMap.get(GalaxySKUInfo.class);
            if (obj == null) {
                obj = q.a;
                linkedHashMap.put(GalaxySKUInfo.class, obj);
            }
            androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
            objD = bc0.c.a(liveData, f0Var, f0Var);
        }
        GalaxySKUInfo galaxySKUInfo = (GalaxySKUInfo) objD;
        androidx.lifecycle.e0<Integer> e0Var = this.n;
        if (!(e0Var instanceof androidx.lifecycle.d0) || e0Var.e()) {
            objD2 = e0Var.d();
        } else {
            LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
            Object obj2 = linkedHashMap2.get(Integer.class);
            if (obj2 == null) {
                obj2 = r.a;
                linkedHashMap2.put(Integer.class, obj2);
            }
            androidx.lifecycle.f0 f0Var2 = (androidx.lifecycle.f0) obj2;
            objD2 = android.taobao.windvane.extra.uc.v.a(e0Var, f0Var2, f0Var2);
        }
        Integer num = (Integer) objD2;
        androidx.lifecycle.d0<Integer> d0Var = this.r;
        if (d0Var == null || d0Var.e()) {
            objD3 = d0Var.d();
        } else {
            LinkedHashMap linkedHashMap3 = com.alibaba.arch.lifecycle.d.a;
            Object obj3 = linkedHashMap3.get(Integer.class);
            if (obj3 == null) {
                obj3 = s.a;
                linkedHashMap3.put(Integer.class, obj3);
            }
            androidx.lifecycle.f0 f0Var3 = (androidx.lifecycle.f0) obj3;
            objD3 = aq0.a0.a(d0Var, f0Var3, f0Var3);
        }
        Integer num2 = (Integer) objD3;
        int iIntValue = num2 != null ? num2.intValue() : 1;
        Integer num3 = (Integer) N0().x2().d();
        com.aliexpress.android.moduleaisku.util.o oVar = com.aliexpress.android.moduleaisku.util.o.a;
        androidx.lifecycle.d0<com.alibaba.arch.i<AISkuAddToShopcartResultPdpExtend>> d0Var2 = this.o;
        String string3 = null;
        if (galaxySKUInfo == null) {
            oVar.h("SKU_INFO_IS_NULL");
            String string4 = com.aidc.immortal.a.a.getString(2131887544);
            com.alibaba.arch.h hVar = com.alibaba.arch.h.d;
            d0Var2.m(new com.alibaba.arch.i(com.alibaba.arch.h.a.a(string4, (Throwable) null), (Object) null));
            return;
        }
        if (num == null || num.intValue() <= 0) {
            oVar.h("SKU_SOLD_OUT");
            N0().k3().m(com.aliexpress.android.moduleaisku.util.j.a(com.aidc.immortal.a.a.getString(2131887565), 0));
            c1(jCurrentTimeMillis);
            return;
        }
        if (!galaxySKUInfo.getSalable()) {
            AISkuPanelViewModel aISkuPanelViewModelN0 = N0();
            if (aISkuPanelViewModelN0 != null && (e0VarO4 = aISkuPanelViewModelN0.o2()) != null) {
                if (!(e0VarO4 instanceof androidx.lifecycle.d0) || e0VarO4.e()) {
                    objD9 = e0VarO4.d();
                } else {
                    LinkedHashMap linkedHashMap4 = com.alibaba.arch.lifecycle.d.a;
                    Object obj4 = linkedHashMap4.get(JSONObject.class);
                    if (obj4 == null) {
                        obj4 = t.a;
                        linkedHashMap4.put(JSONObject.class, obj4);
                    }
                    androidx.lifecycle.f0 f0Var4 = (androidx.lifecycle.f0) obj4;
                    objD9 = android.taobao.windvane.extra.uc.v.a(e0VarO4, f0Var4, f0Var4);
                }
                JSONObject jSONObject2 = (JSONObject) objD9;
                if (jSONObject2 != null && (jSONObject = jSONObject2.getJSONObject("i18n")) != null) {
                    string3 = jSONObject.getString("sku_out_of_stock");
                }
            }
            if (string3 == null || string3.length() <= 0) {
                return;
            }
            N0().k3().m(string3);
            c1(jCurrentTimeMillis);
            return;
        }
        if (num3 != null && iIntValue > num3.intValue()) {
            String strA = com.aliexpress.android.moduleaisku.util.j.a(com.aidc.immortal.a.a.getString(2131890940), num3);
            if (strA.length() > 0) {
                N0().k3().m(strA);
                c1(jCurrentTimeMillis);
                return;
            }
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-509196699")) {
            iSurgeon2.surgeon$dispatch("-509196699", new Object[]{this, galaxySKUInfo, activity});
            return;
        }
        androidx.lifecycle.d0<String> d0Var3 = this.m;
        if (!(d0Var3 != null) || d0Var3.e()) {
            objD4 = d0Var3.d();
        } else {
            LinkedHashMap linkedHashMap5 = com.alibaba.arch.lifecycle.d.a;
            Object obj5 = linkedHashMap5.get(String.class);
            if (obj5 == null) {
                obj5 = com.aliexpress.android.moduleaisku.viewmodel.x.a;
                linkedHashMap5.put(String.class, obj5);
            }
            androidx.lifecycle.f0 f0Var5 = (androidx.lifecycle.f0) obj5;
            objD4 = aq0.a0.a(d0Var3, f0Var5, f0Var5);
        }
        String str = (String) objD4;
        LiveData<String> liveData2 = this.s;
        if (!(liveData2 instanceof androidx.lifecycle.d0) || liveData2.e()) {
            objD5 = liveData2.d();
        } else {
            LinkedHashMap linkedHashMap6 = com.alibaba.arch.lifecycle.d.a;
            Object obj6 = linkedHashMap6.get(String.class);
            if (obj6 == null) {
                obj6 = com.aliexpress.android.moduleaisku.viewmodel.y.a;
                linkedHashMap6.put(String.class, obj6);
            }
            androidx.lifecycle.f0 f0Var6 = (androidx.lifecycle.f0) obj6;
            objD5 = bc0.c.a(liveData2, f0Var6, f0Var6);
        }
        String str2 = (String) objD5;
        d0Var2.m(new com.alibaba.arch.i(com.alibaba.arch.h.e, (Object) null));
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new LinkedHashMap();
        AISkuPanelViewModel aISkuPanelViewModelN1 = N0();
        if (aISkuPanelViewModelN1 == null || (e0VarO3 = aISkuPanelViewModelN1.o2()) == null) {
            string = null;
        } else {
            if (!(e0VarO3 instanceof androidx.lifecycle.d0) || e0VarO3.e()) {
                objD8 = e0VarO3.d();
            } else {
                LinkedHashMap linkedHashMap7 = com.alibaba.arch.lifecycle.d.a;
                Object obj7 = linkedHashMap7.get(JSONObject.class);
                if (obj7 == null) {
                    obj7 = com.aliexpress.android.moduleaisku.viewmodel.z.a;
                    linkedHashMap7.put(JSONObject.class, obj7);
                }
                androidx.lifecycle.f0 f0Var7 = (androidx.lifecycle.f0) obj7;
                objD8 = android.taobao.windvane.extra.uc.v.a(e0VarO3, f0Var7, f0Var7);
            }
            JSONObject jSONObject3 = (JSONObject) objD8;
            if (jSONObject3 != null) {
                string = jSONObject3.getString("customScene");
            } else {
                string = null;
            }
        }
        boolean zA = kotlin.jvm.internal.i.a(string, "choiceTab");
        androidx.lifecycle.d0<SelectedShippingInfo> d0Var4 = this.t;
        i70.c.a aVar = this.q;
        if (zA) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "2039960785")) {
                map2 = (Map) iSurgeon3.surgeon$dispatch("2039960785", new Object[]{this, galaxySKUInfo});
            } else {
                LinkedHashMap linkedHashMapC = androidx.credentials.d1.c("siteType", "choiceTab");
                String strG = aVar.g();
                if (strG == null) {
                    strG = InitSecurityBridge.BLANK_STRING;
                }
                linkedHashMapC.put("business", strG);
                SelectedShippingInfo selectedShippingInfo = (SelectedShippingInfo) d0Var4.d();
                if (selectedShippingInfo == null || (selectedShippingCode2 = selectedShippingInfo.getSelectedShippingCode()) == null) {
                    selectedShippingCode2 = InitSecurityBridge.BLANK_STRING;
                }
                linkedHashMapC.put("fulfillmentservice", selectedShippingCode2);
                androidx.lifecycle.e0<String> e0Var2 = this.v;
                if (!(e0Var2 instanceof androidx.lifecycle.d0) || e0Var2.e()) {
                    objD7 = e0Var2.d();
                } else {
                    LinkedHashMap linkedHashMap8 = com.alibaba.arch.lifecycle.d.a;
                    Object obj8 = linkedHashMap8.get(String.class);
                    if (obj8 == null) {
                        obj8 = com.aliexpress.android.moduleaisku.viewmodel.h0.a;
                        linkedHashMap8.put(String.class, obj8);
                    }
                    androidx.lifecycle.f0 f0Var8 = (androidx.lifecycle.f0) obj8;
                    objD7 = android.taobao.windvane.extra.uc.v.a(e0Var2, f0Var8, f0Var8);
                }
                String str3 = (String) objD7;
                if (str3 == null) {
                    str3 = InitSecurityBridge.BLANK_STRING;
                }
                linkedHashMapC.put("carAdditionalInfo", str3);
                g1(galaxySKUInfo, linkedHashMapC);
                map2 = linkedHashMapC;
            }
            objectRef.element = map2;
        } else {
            AISkuPanelViewModel aISkuPanelViewModelN2 = N0();
            if (aISkuPanelViewModelN2 == null || (e0VarO2 = aISkuPanelViewModelN2.o2()) == null) {
                string2 = null;
            } else {
                if (!(e0VarO2 instanceof androidx.lifecycle.d0) || e0VarO2.e()) {
                    objD6 = e0VarO2.d();
                } else {
                    LinkedHashMap linkedHashMap9 = com.alibaba.arch.lifecycle.d.a;
                    Object obj9 = linkedHashMap9.get(JSONObject.class);
                    if (obj9 == null) {
                        obj9 = com.aliexpress.android.moduleaisku.viewmodel.a0.a;
                        linkedHashMap9.put(JSONObject.class, obj9);
                    }
                    androidx.lifecycle.f0 f0Var9 = (androidx.lifecycle.f0) obj9;
                    objD6 = android.taobao.windvane.extra.uc.v.a(e0VarO2, f0Var9, f0Var9);
                }
                JSONObject jSONObject4 = (JSONObject) objD6;
                if (jSONObject4 != null) {
                    string2 = jSONObject4.getString("customScene");
                } else {
                    string2 = null;
                }
            }
            if (kotlin.jvm.internal.i.a(string2, "AEMart")) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "782835736")) {
                    map = (Map) iSurgeon4.surgeon$dispatch("782835736", new Object[]{this, galaxySKUInfo});
                } else {
                    LinkedHashMap linkedHashMap10 = new LinkedHashMap();
                    String strG2 = aVar.g();
                    if (strG2 == null) {
                        strG2 = InitSecurityBridge.BLANK_STRING;
                    }
                    linkedHashMap10.put("business", strG2);
                    SelectedShippingInfo selectedShippingInfo2 = (SelectedShippingInfo) d0Var4.d();
                    if (selectedShippingInfo2 == null || (selectedShippingCode = selectedShippingInfo2.getSelectedShippingCode()) == null) {
                        selectedShippingCode = InitSecurityBridge.BLANK_STRING;
                    }
                    linkedHashMap10.put("fulfillmentservice", selectedShippingCode);
                    g1(galaxySKUInfo, linkedHashMap10);
                    map = linkedHashMap10;
                }
                objectRef.element = map;
            } else {
                objectRef.element = i1(galaxySKUInfo);
            }
        }
        Map map3 = (Map) objectRef.element;
        String strR = N0().D2().R();
        if (strR == null) {
            strR = InitSecurityBridge.BLANK_STRING;
        }
        map3.put("sourceType", strR);
        Map map4 = (Map) objectRef.element;
        String strH = N0().D2().h();
        if (strH == null) {
            strH = InitSecurityBridge.BLANK_STRING;
        }
        map4.put("sourceChannel", strH);
        ((Map) objectRef.element).put("fromMergeOrder", String.valueOf(kotlin.jvm.internal.i.a(N0().D2().o(), "mergeorder")));
        ((Map) objectRef.element).put("addCartMutely", String.valueOf(N0().D2().b()));
        Map map5 = (Map) objectRef.element;
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-1556355551")) {
            iSurgeon5.surgeon$dispatch("-1556355551", new Object[]{this, map5});
        } else if (com.aliexpress.android.moduleaisku.util.z.a.e1() && ((N0().o3() || kotlin.jvm.internal.i.a(aVar.P(), "true")) && !com.aliexpress.android.moduleaisku.util.t.a.h((JSONObject) N0().o2().d()))) {
            map5.put("detailDealToast", "true");
        }
        h1(false, new AISkuGalaxyBottomBarVMV2$addToCart$1(this, str, galaxySKUInfo, str2, objectRef, activity));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v7, types: [com.aliexpress.android.moduleaisku.viewmodel.AISkuGalaxyBottomBarVMV2$buyNowClick$1$1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void e1(@Nullable final String str, final boolean z2) {
        Object objD;
        Object objD2;
        Object objD3;
        AISkuBottomBarButtons.ExtraMap extraMap;
        JSONObject jSONObject;
        String string;
        AISkuBottomBarRight right;
        List<AISkuBottomBarButtons> buttons;
        androidx.lifecycle.e0<JSONObject> e0VarO2;
        Object objD4;
        JSONObject jSONObject2;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1017531715")) {
            iSurgeon.surgeon$dispatch("-1017531715", new Object[]{this, Boolean.valueOf(z2), str});
            return;
        }
        LiveData<GalaxySKUInfo> liveData = this.e;
        if (!(liveData instanceof androidx.lifecycle.d0) || liveData.e()) {
            objD = liveData.d();
        } else {
            LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
            Object obj5 = linkedHashMap.get(GalaxySKUInfo.class);
            if (obj5 == null) {
                obj4 = obj5;
                u uVar = u.a;
                linkedHashMap.put(GalaxySKUInfo.class, uVar);
                obj4 = uVar;
            }
            obj4 = obj5;
            androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj4;
            objD = bc0.c.a(liveData, f0Var, f0Var);
        }
        final GalaxySKUInfo galaxySKUInfo = (GalaxySKUInfo) objD;
        com.aliexpress.android.moduleaisku.util.o oVar = com.aliexpress.android.moduleaisku.util.o.a;
        i70.c.a aVar = this.q;
        if (galaxySKUInfo == null) {
            oVar.i("SKU_INFO_IS_NULL", aVar.x());
            N0().k3().m(com.aidc.immortal.a.a.getString(2131887544));
            return;
        }
        androidx.lifecycle.d0<Integer> d0Var = this.r;
        if (!(d0Var != null) || d0Var.e()) {
            objD2 = d0Var.d();
        } else {
            LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
            Object obj6 = linkedHashMap2.get(Integer.class);
            if (obj6 == null) {
                obj3 = obj6;
                v vVar = v.a;
                linkedHashMap2.put(Integer.class, vVar);
                obj3 = vVar;
            }
            obj3 = obj6;
            androidx.lifecycle.f0 f0Var2 = (androidx.lifecycle.f0) obj3;
            objD2 = aq0.a0.a(d0Var, f0Var2, f0Var2);
        }
        Integer num = (Integer) objD2;
        final int iIntValue = num != null ? num.intValue() : 1;
        androidx.lifecycle.e0<Integer> e0Var = this.n;
        if (!(e0Var instanceof androidx.lifecycle.d0) || e0Var.e()) {
            objD3 = e0Var.d();
        } else {
            LinkedHashMap linkedHashMap3 = com.alibaba.arch.lifecycle.d.a;
            Object obj7 = linkedHashMap3.get(Integer.class);
            if (obj7 == null) {
                obj2 = obj7;
                w wVar = w.a;
                linkedHashMap3.put(Integer.class, wVar);
                obj2 = wVar;
            }
            obj2 = obj7;
            androidx.lifecycle.f0 f0Var3 = (androidx.lifecycle.f0) obj2;
            objD3 = android.taobao.windvane.extra.uc.v.a(e0Var, f0Var3, f0Var3);
        }
        Integer num2 = (Integer) objD3;
        int iIntValue2 = num2 != null ? num2.intValue() : galaxySKUInfo.getStock();
        Integer num3 = (Integer) N0().x2().d();
        if (iIntValue > iIntValue2) {
            oVar.i("SKU_SOLD_OUT", aVar.x());
            N0().k3().m(com.aliexpress.android.moduleaisku.util.j.a(com.aidc.immortal.a.a.getString(2131887565), Integer.valueOf(iIntValue2)));
            return;
        }
        AISkuBottomBarButtons aISkuBottomBarButtons = null;
        string = null;
        string = null;
        string = null;
        String string2 = null;
        Object obj8 = null;
        aISkuBottomBarButtons = null;
        aISkuBottomBarButtons = null;
        if (!galaxySKUInfo.getSalable()) {
            AISkuPanelViewModel aISkuPanelViewModelN0 = N0();
            if (aISkuPanelViewModelN0 != null && (e0VarO2 = aISkuPanelViewModelN0.o2()) != null) {
                if (!(e0VarO2 instanceof androidx.lifecycle.d0) || e0VarO2.e()) {
                    objD4 = e0VarO2.d();
                } else {
                    LinkedHashMap linkedHashMap4 = com.alibaba.arch.lifecycle.d.a;
                    Object obj9 = linkedHashMap4.get(JSONObject.class);
                    if (obj9 == null) {
                        obj = obj9;
                        x xVar = x.a;
                        linkedHashMap4.put(JSONObject.class, xVar);
                        obj = xVar;
                    }
                    obj = obj9;
                    androidx.lifecycle.f0 f0Var4 = (androidx.lifecycle.f0) obj;
                    objD4 = android.taobao.windvane.extra.uc.v.a(e0VarO2, f0Var4, f0Var4);
                }
                JSONObject jSONObject3 = (JSONObject) objD4;
                if (jSONObject3 != null && (jSONObject2 = jSONObject3.getJSONObject("i18n")) != null) {
                    string2 = jSONObject2.getString("sku_out_of_stock");
                }
            }
            if (string2 == null || string2.length() <= 0) {
                return;
            }
            N0().k3().m(string2);
            return;
        }
        if (num3 != null && iIntValue > num3.intValue()) {
            String strA = com.aliexpress.android.moduleaisku.util.j.a(com.aidc.immortal.a.a.getString(2131890940), num3);
            if (strA.length() > 0) {
                N0().k3().m(strA);
                return;
            }
            return;
        }
        AISkuBottomBarData aISkuBottomBarData = this.f;
        if (aISkuBottomBarData != null && (right = aISkuBottomBarData.getRight()) != null && (buttons = right.getButtons()) != null) {
            for (Object obj10 : buttons) {
                if (kotlin.jvm.internal.i.a(((AISkuBottomBarButtons) obj10).type, "buyNow")) {
                    obj8 = obj10;
                    break;
                }
            }
            aISkuBottomBarButtons = (AISkuBottomBarButtons) obj8;
        }
        if (com.aliexpress.android.moduleaisku.util.t.a.i(aISkuBottomBarButtons) && aISkuBottomBarButtons != null && (extraMap = aISkuBottomBarButtons.extraMap) != null && (jSONObject = extraMap.followStoreInfo) != null && (string = jSONObject.getString("companyId")) != null) {
            final ?? r5 = new kv1.l<Boolean, kotlin.l>() { // from class: com.aliexpress.android.moduleaisku.viewmodel.AISkuGalaxyBottomBarVMV2$buyNowClick$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public static final class a<T> implements androidx.lifecycle.f0<T> {
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;
                    public static final a a = new a();

                    public final void onChanged(@Nullable T t) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "393923178")) {
                            iSurgeon.surgeon$dispatch("393923178", new Object[]{this, t});
                        }
                    }
                }

                {
                    super(1);
                }

                public final void invoke(boolean z3) {
                    Object objD5;
                    JSONObject jSONObject4;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "958976873")) {
                        iSurgeon2.surgeon$dispatch("958976873", new Object[]{this, Boolean.valueOf(z3)});
                        return;
                    }
                    if (z3) {
                        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
                        androidx.lifecycle.e0<JSONObject> e0VarO3 = this.this$0.N0().o2();
                        if (!(e0VarO3 instanceof androidx.lifecycle.d0) || e0VarO3.e()) {
                            objD5 = e0VarO3.d();
                        } else {
                            LinkedHashMap linkedHashMap5 = com.alibaba.arch.lifecycle.d.a;
                            Object obj11 = linkedHashMap5.get(JSONObject.class);
                            if (obj11 == null) {
                                obj11 = a.a;
                                linkedHashMap5.put(JSONObject.class, obj11);
                            }
                            androidx.lifecycle.f0 f0Var5 = (androidx.lifecycle.f0) obj11;
                            objD5 = android.taobao.windvane.extra.uc.v.a(e0VarO3, f0Var5, f0Var5);
                        }
                        JSONObject jSONObject5 = (JSONObject) objD5;
                        ToastUtil.b(baseInitApplication, 1, (jSONObject5 == null || (jSONObject4 = jSONObject5.getJSONObject("i18n")) == null) ? null : jSONObject4.getString("follow_success_tips"));
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj11) {
                    invoke(((Boolean) obj11).booleanValue());
                    return kotlin.l.a;
                }
            };
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1595538025")) {
                iSurgeon2.surgeon$dispatch("1595538025", new Object[]{this, string, r5});
            } else {
                hc.f.d().k(new f70.c(string)).j(true).h(new b61.b() { // from class: com.aliexpress.android.moduleaisku.viewmodel.q
                    public final void onBusinessResult(BusinessResult businessResult) {
                        AISkuGalaxyBottomBarVMV2.U0(r5, businessResult);
                    }
                }, true).f().u();
            }
        }
        h1(true, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaisku.viewmodel.AISkuGalaxyBottomBarVMV2$buyNowClick$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m823invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m823invoke() {
                JSONObject jSONObject4;
                JSONObject jSONObject5;
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "2075664343")) {
                    iSurgeon3.surgeon$dispatch("2075664343", new Object[]{this});
                    return;
                }
                q70.e eVarW0 = AISkuGalaxyBottomBarVMV2.W0(this.this$0, galaxySKUInfo, iIntValue, str);
                String strA2 = eVarW0.a();
                if (!z2) {
                    this.this$0.q1().m(q70.e.c(eVarW0, strA2, 2));
                    return;
                }
                JSONObject jSONObject6 = (JSONObject) this.this$0.N0().o2().d();
                String string3 = null;
                String string4 = (jSONObject6 == null || (jSONObject5 = jSONObject6.getJSONObject("bottomBarExtraInfo")) == null) ? null : jSONObject5.getString("shareGroup");
                JSONObject jSONObject7 = (JSONObject) this.this$0.N0().o2().d();
                if (jSONObject7 != null && (jSONObject4 = jSONObject7.getJSONObject("bottomBarExtraInfo")) != null) {
                    string3 = jSONObject4.getString("shareGroupCode");
                }
                if (string4 != null && string4.length() > 0) {
                    strA2 = com.aliexpress.framework.base.a.a(strA2, "&shareGroup=", string4);
                }
                if (string3 != null && string3.length() > 0) {
                    strA2 = com.aliexpress.framework.base.a.a(strA2, "&shareGroupCode=", string3);
                }
                this.this$0.q1().m(eVarW0.b(strA2, true));
            }
        });
    }

    public final com.aliexpress.android.moduleaisku.ui.component.bottombar.e f1(boolean z2) {
        Object obj;
        Object obj2;
        Object objD;
        Object objD2;
        Object objD3;
        Object objD4;
        Object objD5;
        JSONObject jSONObject;
        Object objD6;
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1046721745")) {
            return (com.aliexpress.android.moduleaisku.ui.component.bottombar.e) iSurgeon.surgeon$dispatch("1046721745", new Object[]{this, Boolean.valueOf(z2)});
        }
        try {
            androidx.lifecycle.e0<JSONObject> e0VarO2 = N0().o2();
            if (!(e0VarO2 instanceof androidx.lifecycle.d0) || e0VarO2.e()) {
                objD6 = e0VarO2.d();
            } else {
                LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
                Object obj3 = linkedHashMap.get(JSONObject.class);
                if (obj3 == null) {
                    obj3 = d0.a;
                    linkedHashMap.put(JSONObject.class, obj3);
                }
                androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj3;
                e0VarO2.g(f0Var);
                objD6 = e0VarO2.d();
                e0VarO2.k(f0Var);
            }
            JSONObject jSONObject3 = (JSONObject) objD6;
            obj = Result.constructor-impl((jSONObject3 == null || (jSONObject2 = jSONObject3.getJSONObject("footRibbonInfo")) == null) ? null : (ProductUltronDetail.RibbonInfo) jSONObject2.toJavaObject(ProductUltronDetail.RibbonInfo.class));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        ProductUltronDetail.RibbonInfo ribbonInfo = (ProductUltronDetail.RibbonInfo) obj;
        try {
            androidx.lifecycle.e0<JSONObject> e0VarO3 = N0().o2();
            if (!(e0VarO3 instanceof androidx.lifecycle.d0) || e0VarO3.e()) {
                objD5 = e0VarO3.d();
            } else {
                LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
                Object obj4 = linkedHashMap2.get(JSONObject.class);
                if (obj4 == null) {
                    obj4 = c0.a;
                    linkedHashMap2.put(JSONObject.class, obj4);
                }
                androidx.lifecycle.f0 f0Var2 = (androidx.lifecycle.f0) obj4;
                e0VarO3.g(f0Var2);
                objD5 = e0VarO3.d();
                e0VarO3.k(f0Var2);
            }
            JSONObject jSONObject4 = (JSONObject) objD5;
            obj2 = Result.constructor-impl((jSONObject4 == null || (jSONObject = jSONObject4.getJSONObject("remindMeInfo")) == null) ? null : (ProductUltronDetail.AppRemindMeInfo) jSONObject.toJavaObject(ProductUltronDetail.AppRemindMeInfo.class));
        } catch (Throwable th2) {
            obj2 = Result.constructor-impl(kotlin.g.a(th2));
        }
        if (Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        ProductUltronDetail.AppRemindMeInfo appRemindMeInfo = (ProductUltronDetail.AppRemindMeInfo) obj2;
        if (appRemindMeInfo != null) {
            appRemindMeInfo.remindMe = z2;
        }
        com.aliexpress.android.moduleaisku.ui.component.bottombar.d dVar = com.aliexpress.android.moduleaisku.ui.component.bottombar.d.a;
        androidx.lifecycle.e0<String> e0VarN2 = N0().n2();
        if (!(e0VarN2 instanceof androidx.lifecycle.d0) || e0VarN2.e()) {
            objD = e0VarN2.d();
        } else {
            LinkedHashMap linkedHashMap3 = com.alibaba.arch.lifecycle.d.a;
            Object obj5 = linkedHashMap3.get(String.class);
            if (obj5 == null) {
                obj5 = y.a;
                linkedHashMap3.put(String.class, obj5);
            }
            androidx.lifecycle.f0 f0Var3 = (androidx.lifecycle.f0) obj5;
            objD = android.taobao.windvane.extra.uc.v.a(e0VarN2, f0Var3, f0Var3);
        }
        String str = (String) objD;
        i70.c.a aVar = this.q;
        String strX = aVar.x();
        com.aliexpress.android.moduleaisku.util.z zVar = com.aliexpress.android.moduleaisku.util.z.a;
        androidx.lifecycle.e0<JSONObject> e0VarO4 = N0().o2();
        if (!(e0VarO4 instanceof androidx.lifecycle.d0) || e0VarO4.e()) {
            objD2 = e0VarO4.d();
        } else {
            LinkedHashMap linkedHashMap4 = com.alibaba.arch.lifecycle.d.a;
            Object obj6 = linkedHashMap4.get(JSONObject.class);
            if (obj6 == null) {
                obj6 = z.a;
                linkedHashMap4.put(JSONObject.class, obj6);
            }
            androidx.lifecycle.f0 f0Var4 = (androidx.lifecycle.f0) obj6;
            objD2 = android.taobao.windvane.extra.uc.v.a(e0VarO4, f0Var4, f0Var4);
        }
        String strA = dVar.a(str, strX, zVar.c0((JSONObject) objD2), zVar.F());
        com.aliexpress.android.moduleaisku.ui.component.bottombar.o oVar = com.aliexpress.android.moduleaisku.ui.component.bottombar.o.a;
        String strO = aVar.o();
        androidx.lifecycle.e0<JSONObject> e0VarO5 = N0().o2();
        if (!(e0VarO5 instanceof androidx.lifecycle.d0) || e0VarO5.e()) {
            objD3 = e0VarO5.d();
        } else {
            LinkedHashMap linkedHashMap5 = com.alibaba.arch.lifecycle.d.a;
            Object obj7 = linkedHashMap5.get(JSONObject.class);
            if (obj7 == null) {
                obj7 = a0.a;
                linkedHashMap5.put(JSONObject.class, obj7);
            }
            androidx.lifecycle.f0 f0Var5 = (androidx.lifecycle.f0) obj7;
            objD3 = android.taobao.windvane.extra.uc.v.a(e0VarO5, f0Var5, f0Var5);
        }
        JSONObject jSONObject5 = (JSONObject) objD3;
        String string = jSONObject5 != null ? jSONObject5.getString("customScene") : null;
        boolean zO3 = N0().o3();
        androidx.lifecycle.e0<JSONObject> e0VarO6 = N0().o2();
        if (!(e0VarO6 instanceof androidx.lifecycle.d0) || e0VarO6.e()) {
            objD4 = e0VarO6.d();
        } else {
            LinkedHashMap linkedHashMap6 = com.alibaba.arch.lifecycle.d.a;
            Object obj8 = linkedHashMap6.get(JSONObject.class);
            if (obj8 == null) {
                obj8 = b0.a;
                linkedHashMap6.put(JSONObject.class, obj8);
            }
            androidx.lifecycle.f0 f0Var6 = (androidx.lifecycle.f0) obj8;
            objD4 = android.taobao.windvane.extra.uc.v.a(e0VarO6, f0Var6, f0Var6);
        }
        return oVar.d(strA, this.f, ribbonInfo, appRemindMeInfo, strO, string, zO3, null, (JSONObject) objD4);
    }

    public final void g1(GalaxySKUInfo galaxySKUInfo, LinkedHashMap linkedHashMap) {
        JSONObject jSONObject;
        AISkuBottomBarButtons.ExtraMap extraMap;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-317946828")) {
            iSurgeon.surgeon$dispatch("-317946828", new Object[]{this, galaxySKUInfo, linkedHashMap});
            return;
        }
        try {
            JSONObject jSONObject2 = (JSONObject) N0().o2().d();
            String string = null;
            JSONObject jSONObject3 = jSONObject2 != null ? jSONObject2.getJSONObject("pdpBuyParams") : null;
            if (jSONObject3 == null) {
                jSONObject3 = new JSONObject();
            }
            J1(jSONObject3, (JSONObject) N0().o2().d(), galaxySKUInfo.getSkuId());
            String jSONString = jSONObject3.toJSONString();
            kotlin.jvm.internal.i.e(jSONString, "pdpBuyParams.toJSONString()");
            linkedHashMap.put("pdpBuyParams", jSONString);
            AISkuBottomBarButtons aISkuBottomBarButtonsM1 = m1();
            JSONObject jSONObject4 = (aISkuBottomBarButtonsM1 == null || (extraMap = aISkuBottomBarButtonsM1.extraMap) == null) ? null : extraMap.pdpCartParams;
            if (jSONObject4 == null) {
                jSONObject4 = new JSONObject();
            }
            JSONObject jSONObject5 = (JSONObject) N0().o2().d();
            long skuId = galaxySKUInfo.getSkuId();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1386839298")) {
                iSurgeon2.surgeon$dispatch("1386839298", new Object[]{this, jSONObject4, jSONObject5, Long.valueOf(skuId)});
            } else if (jSONObject5 != null) {
                JSONObject jSONObject6 = jSONObject5.getJSONObject("pdpCartSkuParams");
                if (jSONObject6 != null && (jSONObject = jSONObject6.getJSONObject(String.valueOf(skuId))) != null) {
                    string = jSONObject.getString("customizeInfoId");
                }
                jSONObject4.put("customizeInfoId", string);
            }
            String jSONString2 = jSONObject4.toJSONString();
            kotlin.jvm.internal.i.e(jSONString2, "pdpCartParams.toJSONString()");
            linkedHashMap.put("pdpCartParams", jSONString2);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @NotNull
    public final IGalaxyComponent getComponent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-145938371") ? (IGalaxyComponent) iSurgeon.surgeon$dispatch("-145938371", new Object[]{this}) : this.d;
    }

    public final void h1(boolean z2, final kv1.a<kotlin.l> aVar) {
        AISkuBottomBarButtons aISkuBottomBarButtonsM1;
        String autoCollectCouponsParams;
        AISkuBottomBarRight right;
        List<AISkuBottomBarButtons> buttons;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1890372155")) {
            iSurgeon.surgeon$dispatch("1890372155", new Object[]{this, Boolean.valueOf(z2), aVar});
            return;
        }
        if (z2) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1181838353")) {
                aISkuBottomBarButtonsM1 = (AISkuBottomBarButtons) iSurgeon2.surgeon$dispatch("1181838353", new Object[]{this});
            } else {
                aISkuBottomBarButtonsM1 = null;
                Object obj = null;
                aISkuBottomBarButtonsM1 = null;
                aISkuBottomBarButtonsM1 = null;
                AISkuBottomBarData aISkuBottomBarData = this.f;
                if (aISkuBottomBarData != null && (right = aISkuBottomBarData.getRight()) != null && (buttons = right.getButtons()) != null) {
                    for (Object obj2 : buttons) {
                        if (kotlin.jvm.internal.i.a(((AISkuBottomBarButtons) obj2).type, "buyNow")) {
                            obj = obj2;
                            break;
                        }
                    }
                    aISkuBottomBarButtonsM1 = (AISkuBottomBarButtons) obj;
                }
            }
        } else {
            aISkuBottomBarButtonsM1 = m1();
        }
        if (aISkuBottomBarButtonsM1 != null && aISkuBottomBarButtonsM1.isNeedAutoCollectCoupons() && (autoCollectCouponsParams = aISkuBottomBarButtonsM1.getAutoCollectCouponsParams()) != null && (!kotlin.text.w.E(autoCollectCouponsParams))) {
            LiveData<com.alibaba.arch.i<JSONObject>> liveDataA = this.l.a(autoCollectCouponsParams);
            final androidx.lifecycle.d0<com.alibaba.arch.i<JSONObject>> d0Var = this.w;
            d0Var.n(liveDataA, new androidx.lifecycle.f0(d0Var, aVar) { // from class: com.aliexpress.android.moduleaisku.viewmodel.p
                public final /* synthetic */ androidx.lifecycle.d0 a;
                public final /* synthetic */ Lambda b;

                {
                    this.b = (Lambda) aVar;
                }

                public final void onChanged(Object obj3) {
                    AISkuGalaxyBottomBarVMV2.S0(this.a, this.b, (com.alibaba.arch.i) obj3);
                }
            });
        } else {
            try {
                Result.constructor-impl(aVar.invoke());
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }

    public final Map<String, String> i1(GalaxySKUInfo galaxySKUInfo) {
        Object objD;
        String selectedShippingCode;
        Object objD2;
        GalaxyAmount displayPrice;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-497024816")) {
            return (Map) iSurgeon.surgeon$dispatch("-497024816", new Object[]{this, galaxySKUInfo});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        androidx.lifecycle.e0<String> e0Var = this.v;
        if (!(e0Var instanceof androidx.lifecycle.d0) || e0Var.e()) {
            objD = e0Var.d();
        } else {
            LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
            Object obj = linkedHashMap2.get(String.class);
            if (obj == null) {
                obj = e0.a;
                linkedHashMap2.put(String.class, obj);
            }
            androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
            objD = android.taobao.windvane.extra.uc.v.a(e0Var, f0Var, f0Var);
        }
        String str2 = (String) objD;
        String str3 = InitSecurityBridge.BLANK_STRING;
        if (str2 == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMap.put("carAdditionalInfo", str2);
        SelectedShippingInfo selectedShippingInfo = (SelectedShippingInfo) this.t.d();
        if (selectedShippingInfo == null || (selectedShippingCode = selectedShippingInfo.getSelectedShippingCode()) == null) {
            selectedShippingCode = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMap.put("fulfillmentservice", selectedShippingCode);
        com.aliexpress.android.moduleaisku.util.t tVar = com.aliexpress.android.moduleaisku.util.t.a;
        AISkuBottomBarData aISkuBottomBarData = this.f;
        String string = null;
        boolean zM = tVar.m(aISkuBottomBarData != null ? aISkuBottomBarData.bottomBarType : null);
        i70.c.a aVar = this.q;
        if (!zM && !aVar.c()) {
            if (tVar.l(aISkuBottomBarData != null ? aISkuBottomBarData.bottomBarType : null)) {
                linkedHashMap.put("siteType", "choicePdp");
            }
        } else if (N0().o3()) {
            linkedHashMap.put("siteType", "islandPdp");
        } else {
            linkedHashMap.put("siteType", "island");
        }
        String strG = aVar.g();
        if (strG != null) {
            str3 = strG;
        }
        linkedHashMap.put("business", str3);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("spm-pre", N0().i3());
        linkedHashMap3.put("spm-url", N0().j3());
        String jSONString = JSON.toJSONString(linkedHashMap3);
        kotlin.jvm.internal.i.e(jSONString, "addSourceChannelStr");
        linkedHashMap.put("addSourceChannel", jSONString);
        g1(galaxySKUInfo, linkedHashMap);
        com.aliexpress.android.moduleaisku.util.o oVar = com.aliexpress.android.moduleaisku.util.o.a;
        LiveData<GalaxySKUInfo> liveData = this.e;
        if (!(liveData instanceof androidx.lifecycle.d0) || liveData.e()) {
            objD2 = liveData.d();
        } else {
            LinkedHashMap linkedHashMap4 = com.alibaba.arch.lifecycle.d.a;
            Object obj2 = linkedHashMap4.get(GalaxySKUInfo.class);
            if (obj2 == null) {
                obj2 = f0.a;
                linkedHashMap4.put(GalaxySKUInfo.class, obj2);
            }
            androidx.lifecycle.f0 f0Var2 = (androidx.lifecycle.f0) obj2;
            objD2 = bc0.c.a(liveData, f0Var2, f0Var2);
        }
        GalaxySKUInfo galaxySKUInfo2 = (GalaxySKUInfo) objD2;
        if (galaxySKUInfo2 != null && (displayPrice = galaxySKUInfo2.getDisplayPrice()) != null && (str = displayPrice.amountCent) != null) {
            string = str.toString();
        }
        oVar.b(galaxySKUInfo.getSkuId(), string, linkedHashMap);
        return linkedHashMap;
    }

    @NotNull
    public final androidx.lifecycle.d0<com.alibaba.arch.i<AISkuAddToShopcartResultPdpExtend>> j1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-837664666") ? (androidx.lifecycle.d0) iSurgeon.surgeon$dispatch("-837664666", new Object[]{this}) : this.o;
    }

    @Nullable
    public final AISkuBottomBarButtons m1() {
        AISkuBottomBarRight right;
        List<AISkuBottomBarButtons> buttons;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "564382185")) {
            return (AISkuBottomBarButtons) iSurgeon.surgeon$dispatch("564382185", new Object[]{this});
        }
        Object obj = null;
        AISkuBottomBarData aISkuBottomBarData = this.f;
        if (aISkuBottomBarData == null || (right = aISkuBottomBarData.getRight()) == null || (buttons = right.getButtons()) == null) {
            return null;
        }
        for (Object obj2 : buttons) {
            if (kotlin.jvm.internal.i.a(((AISkuBottomBarButtons) obj2).type, "addToCart")) {
                obj = obj2;
                break;
            }
        }
        return (AISkuBottomBarButtons) obj;
    }

    @NotNull
    public final q70.a n1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-236577439") ? (q70.a) iSurgeon.surgeon$dispatch("-236577439", new Object[]{this}) : this.u;
    }

    @Nullable
    public final AISkuBottomBarData o1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "344254972") ? (AISkuBottomBarData) iSurgeon.surgeon$dispatch("344254972", new Object[]{this}) : this.f;
    }

    @NotNull
    public final n2<List<String>> p1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-809882370") ? (n2) iSurgeon.surgeon$dispatch("-809882370", new Object[]{this}) : this.j;
    }

    @NotNull
    public final androidx.lifecycle.e0<String> q1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-69184596") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("-69184596", new Object[]{this}) : this.x;
    }

    public final int r1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-424388625") ? ((Integer) iSurgeon.surgeon$dispatch("-424388625", new Object[]{this})).intValue() : this.z;
    }

    @NotNull
    public final i70.c.a s1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1892974143") ? (i70.c.a) iSurgeon.surgeon$dispatch("1892974143", new Object[]{this}) : this.q;
    }

    @NotNull
    public final androidx.lifecycle.d0<Integer> t1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2078407201") ? (androidx.lifecycle.d0) iSurgeon.surgeon$dispatch("-2078407201", new Object[]{this}) : this.r;
    }

    @NotNull
    public final androidx.lifecycle.d0<Boolean> u1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-951316123") ? (androidx.lifecycle.d0) iSurgeon.surgeon$dispatch("-951316123", new Object[]{this}) : this.y;
    }

    @NotNull
    public final LiveData<GalaxySKUInfo> v1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-286958826") ? (LiveData) iSurgeon.surgeon$dispatch("-286958826", new Object[]{this}) : this.e;
    }

    @NotNull
    public final androidx.lifecycle.e0<Integer> x1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "104934373") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("104934373", new Object[]{this}) : this.n;
    }

    @NotNull
    public final n2<String> y1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-655679856") ? (n2) iSurgeon.surgeon$dispatch("-655679856", new Object[]{this}) : this.p;
    }

    @NotNull
    public final androidx.lifecycle.d0<com.aliexpress.android.moduleaisku.ui.component.bottombar.e> z1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-847185476") ? (androidx.lifecycle.d0) iSurgeon.surgeon$dispatch("-847185476", new Object[]{this}) : this.A;
    }
}
