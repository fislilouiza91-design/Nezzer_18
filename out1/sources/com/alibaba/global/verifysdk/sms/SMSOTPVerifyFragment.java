package com.alibaba.global.verifysdk.sms;

import android.content.Context;
import android.view.View;
import android.widget.Toast;
import androidx.core.app.q;
import androidx.p002lifecycle.d0;
import androidx.p002lifecycle.f0;
import androidx.p002lifecycle.z0;
import com.alibaba.aliexpresshd.data.model.AgooPushMessageRecallInfo;
import com.alibaba.aliexpresshd.home.manager.k0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.VerifyEntryActivity;
import com.alibaba.global.verifysdk.base.InitData;
import com.alibaba.global.verifysdk.base.SubmitResp;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.home.base.lawfulpermission.ru.RuLawfulBanner;
import com.aliexpress.android.moduleaisku.ui.AISkuNPSuperLinkPropertiesProvider;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import com.aliexpress.android.placeorder.ui.ahe.PlaceOrderAHEAdapterDelegate;
import com.aliexpress.android.placeorder.ui.floors.semiclearance.SemiClearanceHolder;
import com.aliexpress.android.placeorder.ui.floors.semiclearance.SemiClearanceViewModel;
import com.aliexpress.android.placeorder.ui.half.SemiSummaryPageFragment;
import com.aliexpress.module.cart.anc.biz.components.uni_group_promotion.UniGroupPromotionVH;
import com.aliexpress.module.cart.biz.components.beans.product_v2.NNGroupItemVO;
import com.aliexpress.module.shippingmethod.v2.ui.NewShippingFragment;
import com.aliexpress.w.library.page.open.fragment.NameVerifyFragment;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/alibaba/global/verifysdk/sms/SMSOTPVerifyFragment;", "Lcom/alibaba/global/verifysdk/base/a;", "<init>", "()V", "a", "VerifySDK_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSMSOTPVerifyFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SMSOTPVerifyFragment.kt\ncom/alibaba/global/verifysdk/sms/SMSOTPVerifyFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,320:1\n1#2:321\n*E\n"})
public class SMSOTPVerifyFragment extends com.alibaba.global.verifysdk.base.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public static final a f12614n = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public tk.e f12615f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public g f12616g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public SMSVerifyViewModel f12617h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public SMSPageData f12621l;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f12618i = new LinkedHashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final kotlin.e f12619j = kotlin.f.b(new kv1.a<Integer>() { // from class: com.alibaba.global.verifysdk.sms.SMSOTPVerifyFragment$tickColor$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Integer m236invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1647035194")) {
                return (Integer) iSurgeon.surgeon$dispatch("1647035194", new Object[]{this});
            }
            Context context = this.this$0.getContext();
            kotlin.jvm.internal.i.c(context);
            return Integer.valueOf(androidx.core.content.res.a.b(context.getResources(), 2131100398, null));
        }
    });

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final kotlin.e f12620k = kotlin.f.b(new kv1.a<Integer>() { // from class: com.alibaba.global.verifysdk.sms.SMSOTPVerifyFragment$resendColor$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Integer m235invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2026468376")) {
                return (Integer) iSurgeon.surgeon$dispatch("2026468376", new Object[]{this});
            }
            Context context = this.this$0.getContext();
            kotlin.jvm.internal.i.c(context);
            return Integer.valueOf(androidx.core.content.res.a.b(context.getResources(), 2131100398, null));
        }
    });

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public SMSOTPVerifyFragment$mInputAction$1 f12622m = new kv1.l<Integer, kotlin.l>() { // from class: com.alibaba.global.verifysdk.sms.SMSOTPVerifyFragment$mInputAction$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Number) obj).intValue());
            return kotlin.l.a;
        }

        public final void invoke(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "815421970")) {
                iSurgeon.surgeon$dispatch("815421970", new Object[]{this, Integer.valueOf(i10)});
                return;
            }
            boolean z10 = this.this$0.d3() == i10;
            tk.e eVar = this.this$0.f12615f;
            if (eVar != null) {
                eVar.f16220d.setEnabled(z10);
            } else {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
        }
    };

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final SMSOTPVerifyFragment a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1519395607") ? (SMSOTPVerifyFragment) iSurgeon.surgeon$dispatch("-1519395607", new Object[]{this}) : new SMSOTPVerifyFragment();
        }
    }

    public static void Q2(SMSOTPVerifyFragment sMSOTPVerifyFragment, com.alibaba.global.verifysdk.base.e.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1970551122")) {
            iSurgeon.surgeon$dispatch("-1970551122", new Object[]{sMSOTPVerifyFragment, aVar});
            return;
        }
        kotlin.jvm.internal.i.f(sMSOTPVerifyFragment, "this$0");
        String string = null;
        if ("ERROR_TYPE_TOAST".equals(aVar.c())) {
            String strB = aVar.b();
            if (strB == null) {
                Context context = sMSOTPVerifyFragment.getContext();
                if (context != null) {
                    string = context.getString(2131891225);
                }
            } else {
                string = strB;
            }
            Toast.makeText(sMSOTPVerifyFragment.getContext(), string, 0).show();
        } else {
            tk.e eVar = sMSOTPVerifyFragment.f12615f;
            if (eVar == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            eVar.f16218b.clearCode();
            tk.e eVar2 = sMSOTPVerifyFragment.f12615f;
            if (eVar2 == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            eVar2.f16218b.setError(aVar.b());
        }
        lj.f fVar = sk.a.f15916b;
        if (fVar != null) {
            String page = sMSOTPVerifyFragment.getPage();
            Map<String, String> kvMap = sMSOTPVerifyFragment.getKvMap();
            kvMap.put("errorCode", aVar.c());
            kotlin.l lVar = kotlin.l.a;
            fVar.b(page, "error_exp", "otp_challenge_verification.result.0", kvMap);
        }
    }

    public static void R2(SMSOTPVerifyFragment sMSOTPVerifyFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1028539870")) {
            iSurgeon.surgeon$dispatch("-1028539870", new Object[]{sMSOTPVerifyFragment, view});
            return;
        }
        kotlin.jvm.internal.i.f(sMSOTPVerifyFragment, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1380680374")) {
            iSurgeon2.surgeon$dispatch("1380680374", new Object[]{sMSOTPVerifyFragment});
            return;
        }
        lj.f fVar = sk.a.f15916b;
        if (fVar != null) {
            fVar.a(sMSOTPVerifyFragment.getPage(), "Otp_challenge_cancel_click", "otp_challenge_verification.cancel.0", sMSOTPVerifyFragment.getKvMap());
        }
        tk.e eVar = sMSOTPVerifyFragment.f12615f;
        if (eVar == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        eVar.f16218b.hideSoftKeyboard();
        SMSVerifyViewModel sMSVerifyViewModel = sMSOTPVerifyFragment.f12617h;
        if (sMSVerifyViewModel == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        SubmitResp submitRespD = sMSVerifyViewModel.Z0().d();
        if (submitRespD == null || submitRespD.getIdentityResult()) {
            sMSOTPVerifyFragment.K2().onResult(0, null);
        } else {
            sMSOTPVerifyFragment.K2().onResult(100, h0.b(new Pair("error", submitRespD.getErrorCode())));
        }
    }

    public static void S2(SMSOTPVerifyFragment sMSOTPVerifyFragment, SubmitResp submitResp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-5257475")) {
            iSurgeon.surgeon$dispatch("-5257475", new Object[]{sMSOTPVerifyFragment, submitResp});
            return;
        }
        kotlin.jvm.internal.i.f(sMSOTPVerifyFragment, "this$0");
        if (submitResp.getIdentityResult()) {
            SMSPageData sMSPageData = sMSOTPVerifyFragment.f12621l;
            int sendDuration = sMSPageData != null ? sMSPageData.getSendDuration() : 60;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-671889929")) {
                iSurgeon2.surgeon$dispatch("-671889929", new Object[]{sMSOTPVerifyFragment, Integer.valueOf(sendDuration)});
                return;
            }
            g gVar = sMSOTPVerifyFragment.f12616g;
            if (gVar != null) {
                gVar.cancel();
            }
            tk.e eVar = sMSOTPVerifyFragment.f12615f;
            if (eVar == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            eVar.f16217a.setEnabled(false);
            g gVar2 = new g(sMSOTPVerifyFragment, ((long) sendDuration) * 1000);
            sMSOTPVerifyFragment.f12616g = gVar2;
            gVar2.start();
        }
    }

    public static void T2(SMSOTPVerifyFragment sMSOTPVerifyFragment, View view) {
        Map<String, String> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1229520392")) {
            iSurgeon.surgeon$dispatch("1229520392", new Object[]{sMSOTPVerifyFragment, view});
            return;
        }
        kotlin.jvm.internal.i.f(sMSOTPVerifyFragment, "this$0");
        kotlin.jvm.internal.i.e(view, "it");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-61072814")) {
            iSurgeon2.surgeon$dispatch("-61072814", new Object[]{sMSOTPVerifyFragment, view});
        } else {
            view.setClickable(false);
            view.postDelayed(new com.alibaba.aliexpress.android.search.core.ahe.common.a(view, 1), 1000L);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "545632227")) {
            iSurgeon3.surgeon$dispatch("545632227", new Object[]{sMSOTPVerifyFragment});
            return;
        }
        lj.f fVar = sk.a.f15916b;
        if (fVar != null) {
            fVar.a(sMSOTPVerifyFragment.getPage(), "Otp_challenge_verification_click", "otp_challenge_verification.click.0", sMSOTPVerifyFragment.getKvMap());
        }
        tk.e eVar = sMSOTPVerifyFragment.f12615f;
        if (eVar == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        eVar.f16218b.hideSoftKeyboard();
        SMSVerifyViewModel sMSVerifyViewModel = sMSOTPVerifyFragment.f12617h;
        if (sMSVerifyViewModel == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "802358400")) {
            map = (Map) iSurgeon4.surgeon$dispatch("802358400", new Object[]{sMSOTPVerifyFragment});
        } else {
            SMSPageData sMSPageData = sMSOTPVerifyFragment.f12621l;
            String extendInfo = sMSPageData != null ? sMSPageData.getExtendInfo() : null;
            tk.e eVar2 = sMSOTPVerifyFragment.f12615f;
            if (eVar2 == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            String code = eVar2.f16218b.getCode();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (code != null) {
                linkedHashMap.put("currentPage", VerifyEntryActivity.SCENE_SMS);
                linkedHashMap.put("code", code);
                if (extendInfo == null) {
                    extendInfo = CodeInputView.EMPTY_TEXT;
                }
                linkedHashMap.put("extendInfo", extendInfo);
                linkedHashMap.put("token", sMSOTPVerifyFragment.H2());
            }
            map = linkedHashMap;
        }
        sMSVerifyViewModel.d1(map);
    }

    public static void U2(SMSOTPVerifyFragment sMSOTPVerifyFragment, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1807117741")) {
            iSurgeon.surgeon$dispatch("1807117741", new Object[]{sMSOTPVerifyFragment, bool});
            return;
        }
        kotlin.jvm.internal.i.f(sMSOTPVerifyFragment, "this$0");
        kotlin.jvm.internal.i.e(bool, "res");
        if (bool.booleanValue()) {
            tk.e eVar = sMSOTPVerifyFragment.f12615f;
            if (eVar == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            eVar.f16218b.clearCode();
            tk.e eVar2 = sMSOTPVerifyFragment.f12615f;
            if (eVar2 == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            eVar2.f16218b.setEnabled(false);
            tk.e eVar3 = sMSOTPVerifyFragment.f12615f;
            if (eVar3 == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            eVar3.f16220d.setEnabled(false);
            lj.f fVar = sk.a.f15916b;
            if (fVar != null) {
                fVar.b(sMSOTPVerifyFragment.getPage(), "Otp_challenge_result_overlimit_exp", "otp_challenge_verification.result.0", sMSOTPVerifyFragment.getKvMap());
            }
        }
    }

    public static void V2(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1514670637")) {
            iSurgeon.surgeon$dispatch("-1514670637", new Object[]{view});
        } else {
            kotlin.jvm.internal.i.f(view, "$view");
            view.setClickable(true);
        }
    }

    public static void W2(SMSOTPVerifyFragment sMSOTPVerifyFragment, SubmitResp submitResp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "113183999")) {
            iSurgeon.surgeon$dispatch("113183999", new Object[]{sMSOTPVerifyFragment, submitResp});
            return;
        }
        kotlin.jvm.internal.i.f(sMSOTPVerifyFragment, "this$0");
        kotlin.jvm.internal.i.e(submitResp, "res");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "426207247")) {
            iSurgeon2.surgeon$dispatch("426207247", new Object[]{sMSOTPVerifyFragment, submitResp});
            return;
        }
        if (submitResp.getIdentityResult()) {
            lj.f fVar = sk.a.f15916b;
            if (fVar != null) {
                fVar.b(sMSOTPVerifyFragment.getPage(), "Otp_challenge_result_success_exp", "otp_challenge_verification.result.0", sMSOTPVerifyFragment.getKvMap());
            }
            com.alibaba.global.verifysdk.a.InterfaceC0101a interfaceC0101aK2 = sMSOTPVerifyFragment.K2();
            Map<String, String> map = submitResp.toMap();
            map.put("token", submitResp.getBizToken());
            kotlin.l lVar = kotlin.l.a;
            interfaceC0101aK2.onResult(AgooPushMessageRecallInfo.STATUS_DISMISS_BY_SWIPE, map);
        }
    }

    public static void X2(SMSOTPVerifyFragment sMSOTPVerifyFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "810003561")) {
            iSurgeon.surgeon$dispatch("810003561", new Object[]{sMSOTPVerifyFragment, view});
        } else {
            kotlin.jvm.internal.i.f(sMSOTPVerifyFragment, "this$0");
            sMSOTPVerifyFragment.e3();
        }
    }

    public static void Y2(SMSOTPVerifyFragment sMSOTPVerifyFragment, Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1171459493")) {
            iSurgeon.surgeon$dispatch("-1171459493", new Object[]{sMSOTPVerifyFragment, num});
            return;
        }
        kotlin.jvm.internal.i.f(sMSOTPVerifyFragment, "this$0");
        if (num != null && num.intValue() == 2) {
            sMSOTPVerifyFragment.P2();
        } else {
            sMSOTPVerifyFragment.G2();
        }
    }

    public static final int Z2(SMSOTPVerifyFragment sMSOTPVerifyFragment) {
        sMSOTPVerifyFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "884139260") ? ((Integer) iSurgeon.surgeon$dispatch("884139260", new Object[]{sMSOTPVerifyFragment})).intValue() : ((Number) sMSOTPVerifyFragment.f12620k.getValue()).intValue();
    }

    public static final String a3(SMSOTPVerifyFragment sMSOTPVerifyFragment, int i10) {
        sMSOTPVerifyFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1086885054")) {
            return (String) iSurgeon.surgeon$dispatch("-1086885054", new Object[]{sMSOTPVerifyFragment, Integer.valueOf(i10)});
        }
        StringBuilder sbA = q.a(i10, "（", "s）");
        SMSPageData sMSPageData = sMSOTPVerifyFragment.f12621l;
        sbA.append(sMSPageData != null ? sMSPageData.getSendBtnTxt() : null);
        return sbA.toString();
    }

    public static final int b3(SMSOTPVerifyFragment sMSOTPVerifyFragment) {
        sMSOTPVerifyFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-282880162") ? ((Integer) iSurgeon.surgeon$dispatch("-282880162", new Object[]{sMSOTPVerifyFragment})).intValue() : ((Number) sMSOTPVerifyFragment.f12619j.getValue()).intValue();
    }

    @Override // com.alibaba.global.verifysdk.base.a
    public final void E2(@Nullable InitData.Navigation navigation) {
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1784904837")) {
            iSurgeon.surgeon$dispatch("1784904837", new Object[]{this, navigation});
            return;
        }
        if (navigation == null) {
            tk.e eVar = this.f12615f;
            if (eVar != null) {
                eVar.f16219c.b().setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
        }
        tk.e eVar2 = this.f12615f;
        if (eVar2 == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        eVar2.f16219c.b().setVisibility(0);
        if (navigation.getHasClose()) {
            tk.e eVar3 = this.f12615f;
            if (eVar3 == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            eVar3.f16219c.f16224b.setVisibility(0);
        } else {
            tk.e eVar4 = this.f12615f;
            if (eVar4 == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            eVar4.f16219c.f16224b.setVisibility(0);
        }
        tk.e eVar5 = this.f12615f;
        if (eVar5 == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        eVar5.f16219c.f16224b.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.global.verifysdk.sms.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i10) {
                    case 0:
                        SMSOTPVerifyFragment.R2((SMSOTPVerifyFragment) this, view);
                        break;
                    case 1:
                        UniGroupPromotionVH.VH.a0((NNGroupItemVO.ItemActionList) this, view);
                        break;
                    default:
                        SemiClearanceHolder.S((SemiClearanceViewModel) this, view);
                        break;
                }
            }
        });
        String pageTitle = navigation.getPageTitle();
        if (pageTitle != null) {
            tk.e eVar6 = this.f12615f;
            if (eVar6 != null) {
                eVar6.f16219c.f16225c.setText(pageTitle);
            } else {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
        }
    }

    @Override // com.alibaba.global.verifysdk.base.a
    public final void F2(@NotNull View view) {
        String sendBtnTxt;
        String confirmBtnTxt;
        String mainTitle;
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "995793529")) {
            iSurgeon.surgeon$dispatch("995793529", new Object[]{this, view});
            return;
        }
        tk.e eVarA = tk.e.a(view);
        kotlin.jvm.internal.i.e(eVarA, "bind(root)");
        this.f12615f = eVarA;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1165715871")) {
            iSurgeon2.surgeon$dispatch("-1165715871", new Object[]{this});
            return;
        }
        if (this.f12621l == null) {
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        this.f12617h = InstrumentAPI.support(iSurgeon3, "-883816627") ? (SMSVerifyViewModel) iSurgeon3.surgeon$dispatch("-883816627", new Object[]{this}) : (SMSVerifyViewModel) new z0(this, new SMSVerifyViewModel.a(new com.alibaba.global.verifysdk.base.d("mtop.ae.aepay.consumer.identity.sms.sendOTP"), new com.alibaba.global.verifysdk.base.d("mtop.ae.aepay.consumer.identity.sms.verifyOTP"))).a(SMSVerifyViewModel.class);
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "2018489534")) {
            iSurgeon4.surgeon$dispatch("2018489534", new Object[]{this});
        } else {
            SMSPageData sMSPageData = this.f12621l;
            if (sMSPageData != null && (mainTitle = sMSPageData.getMainTitle()) != null) {
                tk.e eVar = this.f12615f;
                if (eVar == null) {
                    kotlin.jvm.internal.i.o("mBinding");
                    throw null;
                }
                eVar.f16221e.setText(mainTitle);
            }
            tk.e eVar2 = this.f12615f;
            if (eVar2 == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            SMSPageData sMSPageData2 = this.f12621l;
            kotlin.jvm.internal.i.c(sMSPageData2);
            String mainHint = sMSPageData2.getMainHint();
            if (mainHint == null) {
                mainHint = CodeInputView.EMPTY_TEXT;
            }
            eVar2.f16222f.setText(u1.b.a(mainHint));
            tk.e eVar3 = this.f12615f;
            if (eVar3 == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            uk.a.a(eVar3.f16222f, new f(this), 24);
            SMSPageData sMSPageData3 = this.f12621l;
            if (sMSPageData3 != null && (confirmBtnTxt = sMSPageData3.getConfirmBtnTxt()) != null) {
                tk.e eVar4 = this.f12615f;
                if (eVar4 == null) {
                    kotlin.jvm.internal.i.o("mBinding");
                    throw null;
                }
                eVar4.f16220d.setText(confirmBtnTxt);
            }
            SMSPageData sMSPageData4 = this.f12621l;
            if (sMSPageData4 != null && (sendBtnTxt = sMSPageData4.getSendBtnTxt()) != null) {
                tk.e eVar5 = this.f12615f;
                if (eVar5 == null) {
                    kotlin.jvm.internal.i.o("mBinding");
                    throw null;
                }
                eVar5.f16217a.setText(sendBtnTxt);
            }
            tk.e eVar6 = this.f12615f;
            if (eVar6 == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            CodeInputView.initCount$default(eVar6.f16218b, d3(), false, 0.0f, 6, null);
            tk.e eVar7 = this.f12615f;
            if (eVar7 == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            eVar7.f16218b.setInputAction(this.f12622m);
            e3();
        }
        tk.e eVar8 = this.f12615f;
        if (eVar8 == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        eVar8.f16217a.setOnClickListener(new av0.c(this, 1));
        tk.e eVar9 = this.f12615f;
        if (eVar9 == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        eVar9.f16220d.setOnClickListener(new av0.d(this, 1));
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "1408759989")) {
            iSurgeon5.surgeon$dispatch("1408759989", new Object[]{this});
            return;
        }
        SMSVerifyViewModel sMSVerifyViewModel = this.f12617h;
        if (sMSVerifyViewModel == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        sMSVerifyViewModel.X0().f(this, new f0() { // from class: com.alibaba.global.verifysdk.sms.b
            @Override // androidx.p002lifecycle.f0
            public final void onChanged(Object obj) {
                switch (i10) {
                    case 0:
                        SMSOTPVerifyFragment.S2((SMSOTPVerifyFragment) this, (SubmitResp) obj);
                        break;
                    case 1:
                        RuLawfulBanner.b((RuLawfulBanner) this, (Boolean) obj);
                        break;
                    default:
                        AISkuPanelViewModel.f1((d0) this, (JSONObject) obj);
                        break;
                }
            }
        });
        SMSVerifyViewModel sMSVerifyViewModel2 = this.f12617h;
        if (sMSVerifyViewModel2 == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        sMSVerifyViewModel2.H0().f(this, new f0() { // from class: com.alibaba.global.verifysdk.sms.c
            @Override // androidx.p002lifecycle.f0
            public final void onChanged(Object obj) {
                switch (i10) {
                    case 0:
                        SMSOTPVerifyFragment.Y2((SMSOTPVerifyFragment) this, (Integer) obj);
                        break;
                    default:
                        AISkuPanelViewModel.p1((d0) this, (JSONObject) obj);
                        break;
                }
            }
        });
        SMSVerifyViewModel sMSVerifyViewModel3 = this.f12617h;
        if (sMSVerifyViewModel3 == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        sMSVerifyViewModel3.Z0().f(this, new f0() { // from class: com.alibaba.global.verifysdk.sms.d
            @Override // androidx.p002lifecycle.f0
            public final void onChanged(Object obj) {
                switch (i10) {
                    case 0:
                        SMSOTPVerifyFragment.W2((SMSOTPVerifyFragment) this, (SubmitResp) obj);
                        break;
                    case 1:
                        AISkuNPSuperLinkPropertiesProvider.AISkuNPAncSuperLinkPropertiesViewHolder.T((AISkuNPSuperLinkPropertiesProvider.AISkuNPAncSuperLinkPropertiesViewHolder) this, (List) obj);
                        break;
                    case 2:
                        NewShippingFragment.I2((NewShippingFragment) this, (Integer) obj);
                        break;
                    default:
                        NameVerifyFragment.n3((NameVerifyFragment.initObserver.1) this, obj);
                        break;
                }
            }
        });
        SMSVerifyViewModel sMSVerifyViewModel4 = this.f12617h;
        if (sMSVerifyViewModel4 == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        sMSVerifyViewModel4.W0().f(this, new f0() { // from class: com.alibaba.global.verifysdk.sms.e
            @Override // androidx.p002lifecycle.f0
            public final void onChanged(Object obj) {
                switch (i10) {
                    case 0:
                        SMSOTPVerifyFragment.Q2((SMSOTPVerifyFragment) this, (com.alibaba.global.verifysdk.base.e.a) obj);
                        break;
                    case 1:
                        SemiSummaryPageFragment.L2((PlaceOrderAHEAdapterDelegate) this, (List) obj);
                        break;
                    default:
                        NameVerifyFragment.p3((NameVerifyFragment.initObserver.2) this, obj);
                        break;
                }
            }
        });
        SMSVerifyViewModel sMSVerifyViewModel5 = this.f12617h;
        if (sMSVerifyViewModel5 != null) {
            sMSVerifyViewModel5.Y0().f(this, new k0(this, 1));
        } else {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
    }

    @Override // com.alibaba.global.verifysdk.base.a
    public final int I2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1723093607")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1723093607", new Object[]{this})).intValue();
        }
        return 2131559616;
    }

    @Override // com.alibaba.global.verifysdk.base.a
    public final void M2(@NotNull JSONObject jSONObject) {
        String countryCode;
        String phoneAreaCode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-959240684")) {
            iSurgeon.surgeon$dispatch("-959240684", new Object[]{this, jSONObject});
            return;
        }
        try {
            SMSPageData sMSPageData = (SMSPageData) JSON.toJavaObject(jSONObject, SMSPageData.class);
            if (sMSPageData != null) {
                this.f12621l = sMSPageData;
                String phoneNum = sMSPageData.getPhoneNum();
                LinkedHashMap linkedHashMap = this.f12618i;
                if (phoneNum != null) {
                    linkedHashMap.put("phoneNum", phoneNum);
                }
                SMSPageData sMSPageData2 = this.f12621l;
                if (sMSPageData2 != null && (phoneAreaCode = sMSPageData2.getPhoneAreaCode()) != null) {
                    linkedHashMap.put("areaCode", phoneAreaCode);
                }
                SMSPageData sMSPageData3 = this.f12621l;
                if (sMSPageData3 != null && (countryCode = sMSPageData3.getCountryCode()) != null) {
                    linkedHashMap.put("countryCode", countryCode);
                }
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    @Nullable
    public final SMSPageData c3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2027005641") ? (SMSPageData) iSurgeon.surgeon$dispatch("-2027005641", new Object[]{this}) : this.f12621l;
    }

    public final int d3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "182928723")) {
            return ((Integer) iSurgeon.surgeon$dispatch("182928723", new Object[]{this})).intValue();
        }
        SMSPageData sMSPageData = this.f12621l;
        if (sMSPageData != null) {
            return sMSPageData.getInputLength();
        }
        return 5;
    }

    public final void e3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1338943027")) {
            iSurgeon.surgeon$dispatch("1338943027", new Object[]{this});
            return;
        }
        tk.e eVar = this.f12615f;
        if (eVar == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        eVar.f16220d.setEnabled(false);
        SMSVerifyViewModel sMSVerifyViewModel = this.f12617h;
        if (sMSVerifyViewModel == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("token", H2());
        sMSVerifyViewModel.a1(linkedHashMap);
    }

    @Override // sk.b
    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-809173418") ? (String) iSurgeon.surgeon$dispatch("-809173418", new Object[]{this}) : "Otp_challenge_verification";
    }

    @Override // com.alibaba.global.verifysdk.base.a, sk.b
    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-162497598") ? (String) iSurgeon.surgeon$dispatch("-162497598", new Object[]{this}) : "otp_challenge_verification";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1031389388")) {
            iSurgeon.surgeon$dispatch("-1031389388", new Object[]{this});
            return;
        }
        super.onDestroy();
        g gVar = this.f12616g;
        if (gVar != null) {
            gVar.cancel();
        }
        this.f12616g = null;
        this.f12622m = null;
    }
}
