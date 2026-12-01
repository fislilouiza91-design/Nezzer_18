package com.alibaba.global.verifysdk.password;

import android.view.View;
import androidx.appcompat.widget.m;
import androidx.p002lifecycle.d0;
import androidx.p002lifecycle.f0;
import androidx.p002lifecycle.z0;
import aq0.a0;
import com.alibaba.aliexpresshd.data.model.AgooPushMessageRecallInfo;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.VerifyEntryActivity;
import com.alibaba.global.verifysdk.base.InitData;
import com.alibaba.global.verifysdk.base.SubmitResp;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.widget.summary.SummaryInfoLayout;
import com.aliexpress.android.aeaicart.viewmodel.ahe.CartAheAdapterDelegate;
import com.aliexpress.android.moduleaisku.ui.AISkuNPANCShippingVH;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.android.placeorder.types.PageConfig;
import com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import com.aliexpress.module.imagesearchv2.ImageSearchSimilarV3Activity;
import com.aliexpress.module.mytrace.RecentlyViewedFragment;
import com.aliexpress.module.placeorder.biz.ui.half.PlaceOrderHalfScreenActivity;
import com.aliexpress.module.shippingmethod.v2.engine.ShipIShipTrackingEngine;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/alibaba/global/verifysdk/password/f;", "Lcom/alibaba/global/verifysdk/base/a;", "<init>", "()V", "a", "VerifySDK_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPasswordVerifyFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PasswordVerifyFragment.kt\ncom/alibaba/global/verifysdk/password/PasswordVerifyFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,211:1\n1#2:212\n*E\n"})
public final class f extends com.alibaba.global.verifysdk.base.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public static final a f12603l = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public tk.d f12605g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PasswordViewModel f12606h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public PasswordVerifyData f12608j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f12604f = 6;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final io.reactivex.disposables.a f12607i = new io.reactivex.disposables.a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final String f12609k = "pw_challenge_verification";

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final f a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1073066319") ? (f) iSurgeon.surgeon$dispatch("1073066319", new Object[]{this}) : new f();
        }
    }

    public static void Q2(f fVar, Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1208447223")) {
            iSurgeon.surgeon$dispatch("1208447223", new Object[]{fVar, num});
            return;
        }
        kotlin.jvm.internal.i.f(fVar, "this$0");
        if (num != null && num.intValue() == 2) {
            fVar.P2();
        } else {
            fVar.G2();
        }
    }

    public static void R2(f fVar, com.alibaba.global.verifysdk.base.e.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-596386004")) {
            iSurgeon.surgeon$dispatch("-596386004", new Object[]{fVar, aVar});
            return;
        }
        kotlin.jvm.internal.i.f(fVar, "this$0");
        tk.d dVar = fVar.f12605g;
        if (dVar == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        dVar.f16212a.clearCode();
        tk.d dVar2 = fVar.f12605g;
        if (dVar2 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        dVar2.f16212a.setError(aVar.b());
        lj.f fVar2 = sk.a.f15916b;
        if (fVar2 != null) {
            String page = fVar.getPage();
            String strB = a0.b(new StringBuilder(), fVar.f12609k, ".result.0");
            Map<String, String> kvMap = fVar.getKvMap();
            kvMap.put("errorCode", aVar.a());
            kotlin.l lVar = kotlin.l.a;
            fVar2.b(page, "PW_challenge_result_failure_exp", strB, kvMap);
        }
    }

    public static void S2(f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-381576011")) {
            iSurgeon.surgeon$dispatch("-381576011", new Object[]{fVar});
            return;
        }
        kotlin.jvm.internal.i.f(fVar, "this$0");
        tk.d dVar = fVar.f12605g;
        if (dVar != null) {
            dVar.f16212a.showSoftKeyboard();
        } else {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
    }

    public static void T2(f fVar, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1966955473")) {
            iSurgeon.surgeon$dispatch("1966955473", new Object[]{fVar, bool});
            return;
        }
        kotlin.jvm.internal.i.f(fVar, "this$0");
        kotlin.jvm.internal.i.e(bool, "res");
        if (bool.booleanValue()) {
            tk.d dVar = fVar.f12605g;
            if (dVar == null) {
                kotlin.jvm.internal.i.o("binding");
                throw null;
            }
            dVar.f16212a.clearCode();
            tk.d dVar2 = fVar.f12605g;
            if (dVar2 == null) {
                kotlin.jvm.internal.i.o("binding");
                throw null;
            }
            dVar2.f16212a.setEnabled(false);
            lj.f fVar2 = sk.a.f15916b;
            if (fVar2 != null) {
                fVar2.b(fVar.getPage(), "PW_challenge_result_overlimit_exp", a0.b(new StringBuilder(), fVar.f12609k, ".result.0"), fVar.getKvMap());
            }
        }
    }

    public static void U2(f fVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1652584923")) {
            iSurgeon.surgeon$dispatch("-1652584923", new Object[]{fVar, view});
            return;
        }
        kotlin.jvm.internal.i.f(fVar, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "696487403")) {
            iSurgeon2.surgeon$dispatch("696487403", new Object[]{fVar});
            return;
        }
        lj.f fVar2 = sk.a.f15916b;
        if (fVar2 != null) {
            fVar2.a(fVar.getPage(), "PW_challenge_cancel_click", a0.b(new StringBuilder(), fVar.f12609k, ".cancel.0"), fVar.getKvMap());
        }
        tk.d dVar = fVar.f12605g;
        if (dVar == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        dVar.f16212a.hideSoftKeyboard();
        PasswordViewModel passwordViewModel = fVar.f12606h;
        if (passwordViewModel == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        SubmitResp submitRespD = passwordViewModel.W0().d();
        if (submitRespD == null || submitRespD.getIdentityResult()) {
            fVar.K2().onResult(0, null);
            return;
        }
        com.alibaba.global.verifysdk.a.InterfaceC0101a interfaceC0101aK2 = fVar.K2();
        Map<String, String> map = submitRespD.toMap();
        map.put("error", submitRespD.getErrorCode());
        kotlin.l lVar = kotlin.l.a;
        interfaceC0101aK2.onResult(100, map);
    }

    public static void V2(f fVar, SubmitResp submitResp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1277875137")) {
            iSurgeon.surgeon$dispatch("1277875137", new Object[]{fVar, submitResp});
            return;
        }
        kotlin.jvm.internal.i.f(fVar, "this$0");
        kotlin.jvm.internal.i.e(submitResp, "it");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "419308858")) {
            iSurgeon2.surgeon$dispatch("419308858", new Object[]{fVar, submitResp});
            return;
        }
        if (submitResp.getIdentityResult()) {
            lj.f fVar2 = sk.a.f15916b;
            if (fVar2 != null) {
                fVar2.b(fVar.getPage(), "PW_challenge_result_success_exp", a0.b(new StringBuilder(), fVar.f12609k, ".result.0"), fVar.getKvMap());
            }
            com.alibaba.global.verifysdk.a.InterfaceC0101a interfaceC0101aK2 = fVar.K2();
            Map<String, String> map = submitResp.toMap();
            map.put("token", submitResp.getBizToken());
            kotlin.l lVar = kotlin.l.a;
            interfaceC0101aK2.onResult(AgooPushMessageRecallInfo.STATUS_DISMISS_BY_SWIPE, map);
        }
    }

    public static final void W2(f fVar) {
        fVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1520977395")) {
            iSurgeon.surgeon$dispatch("-1520977395", new Object[]{fVar});
            return;
        }
        lj.f fVar2 = sk.a.f15916b;
        if (fVar2 != null) {
            fVar2.a(fVar.getPage(), "PW_challenge_verification_click", a0.b(new StringBuilder(), fVar.f12609k, ".click.0"), fVar.getKvMap());
        }
        tk.d dVar = fVar.f12605g;
        if (dVar == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        String code = dVar.f16212a.getCode();
        if (code == null || code.length() == 0) {
            return;
        }
        PasswordVerifyData passwordVerifyData = fVar.f12608j;
        String publicKey = passwordVerifyData != null ? passwordVerifyData.getPublicKey() : null;
        if (publicKey == null || publicKey.length() == 0) {
            return;
        }
        PasswordViewModel passwordViewModel = fVar.f12606h;
        if (passwordViewModel == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        PasswordVerifyData passwordVerifyData2 = fVar.f12608j;
        String publicKey2 = passwordVerifyData2 != null ? passwordVerifyData2.getPublicKey() : null;
        kotlin.jvm.internal.i.c(publicKey2);
        Pair pair = new Pair("currentPage", VerifyEntryActivity.SCENE_PWD);
        PasswordVerifyData passwordVerifyData3 = fVar.f12608j;
        Pair pair2 = new Pair("extendInfo", passwordVerifyData3 != null ? passwordVerifyData3.getExtendInfo() : null);
        PasswordVerifyData passwordVerifyData4 = fVar.f12608j;
        passwordViewModel.Y0(code, publicKey2, i0.i(new Pair[]{pair, pair2, new Pair("items", passwordVerifyData4 != null ? passwordVerifyData4.getItems() : null), new Pair("token", fVar.H2())}));
    }

    @Override // com.alibaba.global.verifysdk.base.a
    public final void E2(@Nullable InitData.Navigation navigation) {
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2049228230")) {
            iSurgeon.surgeon$dispatch("-2049228230", new Object[]{this, navigation});
            return;
        }
        if (navigation == null) {
            tk.d dVar = this.f12605g;
            if (dVar != null) {
                dVar.f16214c.b().setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.i.o("binding");
                throw null;
            }
        }
        tk.d dVar2 = this.f12605g;
        if (dVar2 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        dVar2.f16214c.b().setVisibility(0);
        if (navigation.getHasClose()) {
            tk.d dVar3 = this.f12605g;
            if (dVar3 == null) {
                kotlin.jvm.internal.i.o("binding");
                throw null;
            }
            dVar3.f16214c.f16224b.setVisibility(0);
        } else {
            tk.d dVar4 = this.f12605g;
            if (dVar4 == null) {
                kotlin.jvm.internal.i.o("binding");
                throw null;
            }
            dVar4.f16214c.f16224b.setVisibility(0);
        }
        tk.d dVar5 = this.f12605g;
        if (dVar5 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        dVar5.f16214c.f16224b.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.global.verifysdk.password.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i10) {
                    case 0:
                        f.U2((f) this, view);
                        break;
                    case 1:
                        RecentlyViewedFragment recentlyViewedFragment = (RecentlyViewedFragment) this;
                        recentlyViewedFragment.F = true;
                        recentlyViewedFragment.n.setExpanded(true);
                        recentlyViewedFragment.D.setImageResource(2131232185);
                        com.aliexpress.module.mytrace.e eVar = recentlyViewedFragment.G;
                        if (eVar != null) {
                            eVar.d();
                        }
                        break;
                    case 2:
                        ImageSearchSimilarV3Activity.n((ImageSearchSimilarV3Activity) this, view);
                        break;
                    case 3:
                        SummaryInfoLayout.a((SummaryInfoLayout) this, view);
                        break;
                    default:
                        PlaceOrderHalfScreenActivity.O((PlaceOrderHalfScreenActivity) this, view);
                        break;
                }
            }
        });
        String pageTitle = navigation.getPageTitle();
        if (pageTitle != null) {
            tk.d dVar6 = this.f12605g;
            if (dVar6 != null) {
                dVar6.f16214c.f16225c.setText(pageTitle);
            } else {
                kotlin.jvm.internal.i.o("binding");
                throw null;
            }
        }
    }

    @Override // com.alibaba.global.verifysdk.base.a
    public final void F2(@NotNull View view) {
        String mainHint;
        String btmHint;
        String mainTitle;
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1959393582")) {
            iSurgeon.surgeon$dispatch("1959393582", new Object[]{this, view});
            return;
        }
        tk.d dVarA = tk.d.a(view);
        kotlin.jvm.internal.i.e(dVarA, "bind(root)");
        this.f12605g = dVarA;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-900861492")) {
            iSurgeon2.surgeon$dispatch("-900861492", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        this.f12606h = InstrumentAPI.support(iSurgeon3, "-448102604") ? (PasswordViewModel) iSurgeon3.surgeon$dispatch("-448102604", new Object[]{this}) : (PasswordViewModel) new z0(this, new l(new com.alibaba.global.verifysdk.base.d("mtop.ae.aepay.consumer.identity.identityCode.verify"))).a(PasswordViewModel.class);
        PasswordVerifyData passwordVerifyData = this.f12608j;
        if (passwordVerifyData != null && (mainTitle = passwordVerifyData.getMainTitle()) != null) {
            tk.d dVar = this.f12605g;
            if (dVar == null) {
                kotlin.jvm.internal.i.o("binding");
                throw null;
            }
            dVar.f16216e.setText(mainTitle);
        }
        tk.d dVar2 = this.f12605g;
        if (dVar2 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        PasswordVerifyData passwordVerifyData2 = this.f12608j;
        String str = CodeInputView.EMPTY_TEXT;
        if (passwordVerifyData2 == null || (mainHint = passwordVerifyData2.getMainHint()) == null) {
            mainHint = CodeInputView.EMPTY_TEXT;
        }
        dVar2.f16215d.setText(u1.b.a(mainHint));
        tk.d dVar3 = this.f12605g;
        if (dVar3 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        uk.a.a(dVar3.f16215d, new g(), 24);
        PasswordVerifyData passwordVerifyData3 = this.f12608j;
        final int inputLength = passwordVerifyData3 != null ? passwordVerifyData3.getInputLength() : this.f12604f;
        tk.d dVar4 = this.f12605g;
        if (dVar4 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        CodeInputView.initCount$default(dVar4.f16212a, inputLength, true, 0.0f, 4, null);
        tk.d dVar5 = this.f12605g;
        if (dVar5 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        dVar5.f16212a.setInputAction(new kv1.l<Integer, kotlin.l>() { // from class: com.alibaba.global.verifysdk.password.PasswordVerifyFragment$initData$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).intValue());
                return kotlin.l.a;
            }

            public final void invoke(int i11) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-212083994")) {
                    iSurgeon4.surgeon$dispatch("-212083994", new Object[]{this, Integer.valueOf(i11)});
                } else if (inputLength == i11) {
                    f.W2(this);
                }
            }
        });
        tk.d dVar6 = this.f12605g;
        if (dVar6 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        dVar6.f16212a.postDelayed(new m(this, 1), 300L);
        tk.d dVar7 = this.f12605g;
        if (dVar7 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        PasswordVerifyData passwordVerifyData4 = this.f12608j;
        if (passwordVerifyData4 != null && (btmHint = passwordVerifyData4.getBtmHint()) != null) {
            str = btmHint;
        }
        dVar7.f16213b.setText(u1.b.a(str));
        tk.d dVar8 = this.f12605g;
        if (dVar8 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        uk.a.a(dVar8.f16213b, new h(this), 24);
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1602201248")) {
            iSurgeon4.surgeon$dispatch("1602201248", new Object[]{this});
            return;
        }
        PasswordViewModel passwordViewModel = this.f12606h;
        if (passwordViewModel == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        passwordViewModel.H0().f(this, new f0() { // from class: com.alibaba.global.verifysdk.password.b
            @Override // androidx.p002lifecycle.f0
            public final void onChanged(Object obj) {
                switch (i10) {
                    case 0:
                        f.Q2((f) this, (Integer) obj);
                        break;
                    default:
                        com.aliexpress.android.placeorder.ui.half.PlaceOrderHalfScreenActivity.v((com.aliexpress.android.placeorder.ui.half.PlaceOrderHalfScreenActivity) this, (PageConfig) obj);
                        break;
                }
            }
        });
        PasswordViewModel passwordViewModel2 = this.f12606h;
        if (passwordViewModel2 == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        passwordViewModel2.W0().f(this, new f0() { // from class: com.alibaba.global.verifysdk.password.c
            @Override // androidx.p002lifecycle.f0
            public final void onChanged(Object obj) {
                switch (i10) {
                    case 0:
                        f.V2((f) this, (SubmitResp) obj);
                        break;
                    case 1:
                        AISkuNPANCShippingVH.T((AISkuNPANCShippingVH) this, (SelectedShippingInfo) obj);
                        break;
                    default:
                        tu.g.i((CartAheAdapterDelegate) this, (List) obj);
                        break;
                }
            }
        });
        PasswordViewModel passwordViewModel3 = this.f12606h;
        if (passwordViewModel3 == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        passwordViewModel3.U0().f(this, new f0() { // from class: com.alibaba.global.verifysdk.password.d
            @Override // androidx.p002lifecycle.f0
            public final void onChanged(Object obj) {
                switch (i10) {
                    case 0:
                        f.R2((f) this, (com.alibaba.global.verifysdk.base.e.a) obj);
                        break;
                    case 1:
                        com.aliexpress.android.placeorder.ui.half.PlaceOrderHalfScreenActivity.s((com.aliexpress.android.placeorder.ui.half.PlaceOrderHalfScreenActivity) this, (DialogData) obj);
                        break;
                    default:
                        ShipIShipTrackingEngine.d((ShipIShipTrackingEngine) this, (List) obj);
                        break;
                }
            }
        });
        PasswordViewModel passwordViewModel4 = this.f12606h;
        if (passwordViewModel4 != null) {
            passwordViewModel4.V0().f(this, new f0() { // from class: com.alibaba.global.verifysdk.password.e
                @Override // androidx.p002lifecycle.f0
                public final void onChanged(Object obj) {
                    switch (i10) {
                        case 0:
                            f.T2((f) this, (Boolean) obj);
                            break;
                        case 1:
                            AISkuPanelViewModel.N0((d0) this, (JSONObject) obj);
                            break;
                        case 2:
                            com.aliexpress.android.placeorder.ui.half.PlaceOrderHalfScreenActivity.r((com.aliexpress.android.placeorder.ui.half.PlaceOrderHalfScreenActivity) this, (PlaceOrderViewModel.b) obj);
                            break;
                        default:
                            ShipIShipTrackingEngine.f((ShipIShipTrackingEngine) this, (HashMap) obj);
                            break;
                    }
                }
            });
        } else {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
    }

    @Override // com.alibaba.global.verifysdk.base.a
    public final int I2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2144975644")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2144975644", new Object[]{this})).intValue();
        }
        return 2131559615;
    }

    @Override // com.alibaba.global.verifysdk.base.a
    public final void M2(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1339521663")) {
            iSurgeon.surgeon$dispatch("1339521663", new Object[]{this, jSONObject});
            return;
        }
        try {
            PasswordVerifyData passwordVerifyData = (PasswordVerifyData) JSON.toJavaObject(jSONObject, PasswordVerifyData.class);
            if (passwordVerifyData != null) {
                this.f12608j = passwordVerifyData;
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    @Override // sk.b
    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1182278593") ? (String) iSurgeon.surgeon$dispatch("1182278593", new Object[]{this}) : "PW_challenge_verification";
    }

    @Override // com.alibaba.global.verifysdk.base.a, sk.b
    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1442972599") ? (String) iSurgeon.surgeon$dispatch("1442972599", new Object[]{this}) : this.f12609k;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1410838231")) {
            iSurgeon.surgeon$dispatch("-1410838231", new Object[]{this});
        } else {
            super.onDestroy();
            this.f12607i.d();
        }
    }
}
