package com.aliexpress.w.library.page.open.fragment;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.core.app.q;
import androidx.lifecycle.d1;
import androidx.lifecycle.e0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.core.common.ContentLoadingFrameLayout;
import com.alibaba.global.payment.ui.widgets.k0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.floor.k;
import com.aliexpress.android.aehome.page.o;
import com.aliexpress.android.aehome.page.p;
import com.aliexpress.w.library.page.common.bean.Navigation;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.bean.OpenWalletSMSPageData;
import com.aliexpress.w.library.page.open.bean.SmsResp;
import com.aliexpress.w.library.page.open.rep.OpenWalletVerifyCodeRepository;
import com.aliexpress.w.library.page.open.source.OpenWalletVerifyDataSource;
import com.aliexpress.w.library.page.open.vm.OpenWalletVerifyCodeModel;
import com.aliexpress.w.library.widget.OpenWalletPageBar;
import com.etao.feimagesearch.model.ModelConstant;
import com.huawei.hms.support.feature.result.CommonConstant;
import hd1.b0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.jvm.internal.SourceDebugExtension;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/w/library/page/open/fragment/OpenWalletVerifySMSCodeFragment;", "Lcom/aliexpress/w/library/page/open/fragment/OpenWalletCommonPageFragment;", "<init>", "()V", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOpenWalletVerifySMSCodeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenWalletVerifySMSCodeFragment.kt\ncom/aliexpress/w/library/page/open/fragment/OpenWalletVerifySMSCodeFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,450:1\n1#2:451\n*E\n"})
public class OpenWalletVerifySMSCodeFragment extends OpenWalletCommonPageFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a y = new a();
    public b0 n;

    @Nullable
    public h o;
    public OpenWalletVerifyCodeModel p;
    public int q;

    @Nullable
    public String r;

    @Nullable
    public OpenWalletSMSPageData w;

    @NotNull
    public final kotlin.e s = kotlin.f.b(new kv1.a<String>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment$resendCodeText$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        public final String invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1949074017")) {
                return (String) iSurgeon.surgeon$dispatch("1949074017", new Object[]{this});
            }
            Context context = this.this$0.getContext();
            kotlin.jvm.internal.i.c(context);
            return context.getResources().getString(2131891575);
        }
    });

    @NotNull
    public final LinkedHashMap t = new LinkedHashMap();

    @NotNull
    public final kotlin.e u = kotlin.f.b(new kv1.a<Integer>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment$tickColor$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Integer m24invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-364088567")) {
                return (Integer) iSurgeon.surgeon$dispatch("-364088567", new Object[]{this});
            }
            Context context = this.this$0.getContext();
            kotlin.jvm.internal.i.c(context);
            return Integer.valueOf(androidx.core.content.res.a.b(context.getResources(), 2131100719, (Resources.Theme) null));
        }
    });

    @NotNull
    public final kotlin.e v = kotlin.f.b(new kv1.a<Integer>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment$resendColor$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Integer m23invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2071817255")) {
                return (Integer) iSurgeon.surgeon$dispatch("2071817255", new Object[]{this});
            }
            Context context = this.this$0.getContext();
            kotlin.jvm.internal.i.c(context);
            return Integer.valueOf(androidx.core.content.res.a.b(context.getResources(), 2131100720, (Resources.Theme) null));
        }
    });

    @Nullable
    public OpenWalletVerifySMSCodeFragment$mErrorAction$1 x = new l<Boolean, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment$mErrorAction$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return kotlin.l.a;
        }

        public final void invoke(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1487241424")) {
                iSurgeon.surgeon$dispatch("-1487241424", new Object[]{this, Boolean.valueOf(z)});
                return;
            }
            OpenWalletSMSPageData openWalletSMSPageDataU3 = this.this$0.u3();
            int riskNum = openWalletSMSPageDataU3 != null ? openWalletSMSPageDataU3.getRiskNum() : 10;
            OpenWalletVerifySMSCodeFragment openWalletVerifySMSCodeFragment = this.this$0;
            if (openWalletVerifySMSCodeFragment.q < riskNum) {
                b0 b0Var = openWalletVerifySMSCodeFragment.n;
                if (b0Var == null) {
                    kotlin.jvm.internal.i.o("mBinding");
                    throw null;
                }
                b0Var.e.setEnabled(z);
                this.this$0.getClass();
                return;
            }
            openWalletVerifySMSCodeFragment.y3(false);
            b0 b0Var2 = this.this$0.n;
            if (b0Var2 == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            b0Var2.e.setEnabled(false);
            OpenWalletVerifySMSCodeFragment openWalletVerifySMSCodeFragment2 = this.this$0;
            b0 b0Var3 = openWalletVerifySMSCodeFragment2.n;
            if (b0Var3 == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            b0Var3.c.setError(openWalletVerifySMSCodeFragment2.getResources().getString(2131886781));
            this.this$0.B3();
        }
    };

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final OpenWalletVerifySMSCodeFragment a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-235863703") ? (OpenWalletVerifySMSCodeFragment) iSurgeon.surgeon$dispatch("-235863703", new Object[]{this}) : new OpenWalletVerifySMSCodeFragment();
        }
    }

    public static void n3(OpenWalletVerifySMSCodeFragment openWalletVerifySMSCodeFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-773480694")) {
            iSurgeon.surgeon$dispatch("-773480694", new Object[]{openWalletVerifySMSCodeFragment, view});
            return;
        }
        kotlin.jvm.internal.i.f(openWalletVerifySMSCodeFragment, "this$0");
        openWalletVerifySMSCodeFragment.E3();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-144180542")) {
            iSurgeon2.surgeon$dispatch("-144180542", new Object[]{openWalletVerifySMSCodeFragment});
            return;
        }
        b0 b0Var = openWalletVerifySMSCodeFragment.n;
        if (b0Var == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        b0Var.c.clearSmsCode();
        OpenWalletVerifyCodeModel openWalletVerifyCodeModel = openWalletVerifySMSCodeFragment.p;
        if (openWalletVerifyCodeModel != null) {
            openWalletVerifyCodeModel.Y0();
        } else {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
    }

    public static void o3(OpenWalletVerifySMSCodeFragment openWalletVerifySMSCodeFragment, com.alibaba.arch.i iVar) {
        OpenWalletData openWalletData;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2061795043")) {
            iSurgeon.surgeon$dispatch("-2061795043", new Object[]{openWalletVerifySMSCodeFragment, iVar});
            return;
        }
        kotlin.jvm.internal.i.f(openWalletVerifySMSCodeFragment, "this$0");
        boolean zA = iVar.a.a();
        String message = null;
        com.alibaba.arch.h hVar = iVar.a;
        if (zA) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "834775921")) {
                iSurgeon2.surgeon$dispatch("834775921", new Object[]{openWalletVerifySMSCodeFragment});
            } else {
                b0 b0Var = openWalletVerifySMSCodeFragment.n;
                if (b0Var == null) {
                    kotlin.jvm.internal.i.o("mBinding");
                    throw null;
                }
                b0Var.b.setEnabled(true);
                h hVar2 = openWalletVerifySMSCodeFragment.o;
                if (hVar2 != null) {
                    hVar2.cancel();
                }
                b0 b0Var2 = openWalletVerifySMSCodeFragment.n;
                if (b0Var2 == null) {
                    kotlin.jvm.internal.i.o("mBinding");
                    throw null;
                }
                b0Var2.b.setText(openWalletVerifySMSCodeFragment.v3());
                b0 b0Var3 = openWalletVerifySMSCodeFragment.n;
                if (b0Var3 == null) {
                    kotlin.jvm.internal.i.o("mBinding");
                    throw null;
                }
                b0Var3.b.setTextColor(openWalletVerifySMSCodeFragment.w3());
            }
            b0 b0Var4 = openWalletVerifySMSCodeFragment.n;
            if (b0Var4 == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            String str = hVar.b;
            if (str == null) {
                Throwable th = hVar.c;
                if (th != null) {
                    message = th.getMessage();
                }
            } else {
                message = str;
            }
            b0Var4.c.setError(message);
            return;
        }
        if (!kotlin.jvm.internal.i.a(hVar, com.alibaba.arch.h.d) || (openWalletData = (OpenWalletData) iVar.b) == null) {
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "715697087")) {
            iSurgeon3.surgeon$dispatch("715697087", new Object[]{openWalletVerifySMSCodeFragment, openWalletData});
            return;
        }
        openWalletVerifySMSCodeFragment.M2(openWalletData);
        int status = openWalletData.getStatus();
        if (status == 1) {
            openWalletVerifySMSCodeFragment.P2(openWalletData.getMessage(), openWalletData.getEvent() == 1);
            return;
        }
        if (status != 2) {
            openWalletVerifySMSCodeFragment.K2().O0().j(openWalletData);
            return;
        }
        openWalletVerifySMSCodeFragment.q++;
        String errorCode = openWalletData.getErrorCode();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(openWalletVerifySMSCodeFragment.t);
        if (errorCode != null) {
            if (errorCode.equals("member_B_phone_otp_invalid")) {
                b0 b0Var5 = openWalletVerifySMSCodeFragment.n;
                if (b0Var5 == null) {
                    kotlin.jvm.internal.i.o("mBinding");
                    throw null;
                }
                b0Var5.c.clearSmsCode();
            }
            linkedHashMap.put("errorCode", errorCode);
        }
        b0 b0Var6 = openWalletVerifySMSCodeFragment.n;
        if (b0Var6 == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        b0Var6.c.setError(openWalletData.getMessage());
        openWalletVerifySMSCodeFragment.C3(linkedHashMap, errorCode);
    }

    public static void p3(OpenWalletVerifySMSCodeFragment openWalletVerifySMSCodeFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1972215959")) {
            iSurgeon.surgeon$dispatch("-1972215959", new Object[]{openWalletVerifySMSCodeFragment, view});
            return;
        }
        kotlin.jvm.internal.i.f(openWalletVerifySMSCodeFragment, "this$0");
        kotlin.jvm.internal.i.e(view, "it");
        openWalletVerifySMSCodeFragment.m3(view);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1617273842")) {
            iSurgeon2.surgeon$dispatch("1617273842", new Object[]{openWalletVerifySMSCodeFragment});
            return;
        }
        openWalletVerifySMSCodeFragment.F3();
        b0 b0Var = openWalletVerifySMSCodeFragment.n;
        if (b0Var == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        b0Var.c.hideSoftKeyboard();
        OpenWalletVerifyCodeModel openWalletVerifyCodeModel = openWalletVerifySMSCodeFragment.p;
        if (openWalletVerifyCodeModel != null) {
            openWalletVerifyCodeModel.W0().m(openWalletVerifySMSCodeFragment.A3());
        } else {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
    }

    public static void q3(OpenWalletVerifySMSCodeFragment openWalletVerifySMSCodeFragment, com.alibaba.arch.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1127227594")) {
            iSurgeon.surgeon$dispatch("1127227594", new Object[]{openWalletVerifySMSCodeFragment, hVar});
            return;
        }
        kotlin.jvm.internal.i.f(openWalletVerifySMSCodeFragment, "this$0");
        if (kotlin.jvm.internal.i.a(hVar, com.alibaba.arch.h.e)) {
            openWalletVerifySMSCodeFragment.showLoading(true);
        } else {
            openWalletVerifySMSCodeFragment.y3(true);
            openWalletVerifySMSCodeFragment.showLoading(false);
        }
    }

    public static void r3(OpenWalletVerifySMSCodeFragment openWalletVerifySMSCodeFragment, com.alibaba.arch.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "897953024")) {
            iSurgeon.surgeon$dispatch("897953024", new Object[]{openWalletVerifySMSCodeFragment, iVar});
            return;
        }
        kotlin.jvm.internal.i.f(openWalletVerifySMSCodeFragment, "this$0");
        if (kotlin.jvm.internal.i.a(iVar.a, com.alibaba.arch.h.d)) {
            SmsResp smsResp = (SmsResp) iVar.b;
            if (smsResp != null) {
                if (smsResp.getCdTime() > 0) {
                    openWalletVerifySMSCodeFragment.z3(smsResp.getCdTime());
                } else {
                    openWalletVerifySMSCodeFragment.z3(60L);
                }
                openWalletVerifySMSCodeFragment.r = smsResp.getSessionId();
                return;
            }
            return;
        }
        com.alibaba.arch.h hVar = iVar.a;
        if (hVar.a()) {
            b0 b0Var = openWalletVerifySMSCodeFragment.n;
            String message = null;
            if (b0Var == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            String str = hVar.b;
            if (str == null) {
                Throwable th = hVar.c;
                if (th != null) {
                    message = th.getMessage();
                }
            } else {
                message = str;
            }
            b0Var.c.setError(message);
        }
    }

    public static final String s3(OpenWalletVerifySMSCodeFragment openWalletVerifySMSCodeFragment, int i) {
        openWalletVerifySMSCodeFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-932319597")) {
            return (String) iSurgeon.surgeon$dispatch("-932319597", new Object[]{openWalletVerifySMSCodeFragment, Integer.valueOf(i)});
        }
        StringBuilder sbA = q.a(i, "（", "s）");
        sbA.append(openWalletVerifySMSCodeFragment.v3());
        return sbA.toString();
    }

    public static final int t3(OpenWalletVerifySMSCodeFragment openWalletVerifySMSCodeFragment) {
        openWalletVerifySMSCodeFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "364512301") ? ((Integer) iSurgeon.surgeon$dispatch("364512301", new Object[]{openWalletVerifySMSCodeFragment})).intValue() : ((Number) openWalletVerifySMSCodeFragment.u.getValue()).intValue();
    }

    @NotNull
    public Map<String, String> A3() {
        String extendInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1508233297")) {
            return (Map) iSurgeon.surgeon$dispatch("1508233297", new Object[]{this});
        }
        OpenWalletSMSPageData openWalletSMSPageData = this.w;
        String phoneAreaCode = openWalletSMSPageData != null ? openWalletSMSPageData.getPhoneAreaCode() : null;
        OpenWalletSMSPageData openWalletSMSPageData2 = this.w;
        String phoneNum = openWalletSMSPageData2 != null ? openWalletSMSPageData2.getPhoneNum() : null;
        OpenWalletSMSPageData openWalletSMSPageData3 = this.w;
        String countryCode = openWalletSMSPageData3 != null ? openWalletSMSPageData3.getCountryCode() : null;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (phoneAreaCode != null && phoneNum != null) {
            Pair pair = new Pair("phonePrefixCode", phoneAreaCode);
            Pair pair2 = new Pair("phone", phoneNum);
            b0 b0Var = this.n;
            if (b0Var == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            Pair pair3 = new Pair("smsCode", b0Var.c.getCode());
            OpenWalletSMSPageData openWalletSMSPageData4 = this.w;
            if (openWalletSMSPageData4 == null || (extendInfo = openWalletSMSPageData4.getExtendInfo()) == null) {
                extendInfo = "";
            }
            String jSONString = new JSONObject(i0.i(new Pair[]{pair, pair2, pair3, new Pair("extendInfo", extendInfo), new Pair("sessionId", this.r)})).toJSONString();
            kotlin.jvm.internal.i.e(jSONString, "JSONObject(\n            …        )).toJSONString()");
            linkedHashMap.put("bizParams", jSONString);
            if (countryCode == null) {
                countryCode = "";
            }
            linkedHashMap.put("walletCountry", countryCode);
            linkedHashMap.put("currentPage", f3());
        }
        String strY2 = Y2();
        linkedHashMap.put("extensions", strY2 != null ? strY2 : "");
        return linkedHashMap;
    }

    public void B3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "213981205")) {
            iSurgeon.surgeon$dispatch("213981205", new Object[]{this});
            return;
        }
        String strJ = ke.i.j(this, getSPM_B(), "client_error_exp", "client_error_exp");
        String page = getPage();
        kotlin.jvm.internal.i.e(strJ, ModelConstant.SPM);
        Map<String, String> kvMap = getKvMap();
        kvMap.put("errorCode", "RETRY_LIMIT");
        kotlin.l lVar = kotlin.l.a;
        gd1.a.b(page, "client_error_exp", strJ, kvMap);
    }

    public void C3(@NotNull LinkedHashMap linkedHashMap, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1359462299")) {
            iSurgeon.surgeon$dispatch("1359462299", new Object[]{this, str, linkedHashMap});
            return;
        }
        OpenWalletSMSPageData openWalletSMSPageData = this.w;
        String str2 = openWalletSMSPageData != null ? Boolean.TRUE.equals(openWalletSMSPageData.getRiskChallenge()) : false ? "page_wallet_risk_otp_challenge_eror" : "page_wallet_activation_otp_error";
        OpenWalletSMSPageData openWalletSMSPageData2 = this.w;
        String strJ = ke.i.j(this, getSPM_B(), str2, openWalletSMSPageData2 != null ? Boolean.TRUE.equals(openWalletSMSPageData2.getRiskChallenge()) : false ? "wallet_risk_otp_challenge_eror_exp" : "Wallet_Activation_OTP_Error_exp");
        String page = getPage();
        kotlin.jvm.internal.i.e(strJ, ModelConstant.SPM);
        Map<String, String> kvMap = getKvMap();
        if (str == null) {
            str = "";
        }
        kvMap.put("errorCode", str);
        kotlin.l lVar = kotlin.l.a;
        gd1.a.b(page, "eror_exp", strJ, kvMap);
        gd1.a.b("OpenWallet", "eror_exp", strJ, h3(linkedHashMap));
    }

    public void D3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2118864324")) {
            iSurgeon.surgeon$dispatch("2118864324", new Object[]{this});
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final void E2(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1150358986")) {
            iSurgeon.surgeon$dispatch("1150358986", new Object[]{this, view});
            return;
        }
        b0 b0VarA = b0.a(view);
        kotlin.jvm.internal.i.e(b0VarA, "bind(root)");
        this.n = b0VarA;
    }

    public void E3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1009046984")) {
            iSurgeon.surgeon$dispatch("1009046984", new Object[]{this});
            return;
        }
        String strJ = ke.i.j(this, getSPM_B(), "page_wallet_activation_otp_resend", "Wallet_Activation_OTP_Page_Resend_click");
        gd1.a.a(getPage(), "Resend_click", strJ, getKvMap());
        gd1.a.a("OpenWallet", "Resend_click", strJ, h3(this.t));
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final int F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1304064072")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1304064072", new Object[]{this})).intValue();
        }
        return 2131560061;
    }

    public void F3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1453040475")) {
            iSurgeon.surgeon$dispatch("-1453040475", new Object[]{this});
            return;
        }
        OpenWalletSMSPageData openWalletSMSPageData = this.w;
        String str = openWalletSMSPageData != null ? Boolean.TRUE.equals(openWalletSMSPageData.getRiskChallenge()) : false ? "page_wallet_risk_otp_challenge_next" : "page_wallet_activation_otp_next";
        OpenWalletSMSPageData openWalletSMSPageData2 = this.w;
        String strJ = ke.i.j(this, getSPM_B(), str, openWalletSMSPageData2 != null ? Boolean.TRUE.equals(openWalletSMSPageData2.getRiskChallenge()) : false ? "wallet_risk_otp_challenge_Next_click" : "Wallet_Activation_OTP_Page_Next_click");
        gd1.a.a(getPage(), "Next_click", strJ, getKvMap());
        gd1.a.a("OpenWallet", "Next_click", strJ, h3(this.t));
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment, com.aliexpress.w.library.page.open.fragment.OpenWalletBaseFragment, com.aliexpress.w.library.page.base.BaseFragment
    public final void H2() {
        String registerBizScene;
        String buttonText;
        String title;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2110274896")) {
            iSurgeon.surgeon$dispatch("-2110274896", new Object[]{this});
            return;
        }
        super.H2();
        if (this.w == null) {
            return;
        }
        this.p = x3();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-665134193")) {
            iSurgeon2.surgeon$dispatch("-665134193", new Object[]{this});
        } else {
            OpenWalletSMSPageData openWalletSMSPageData = this.w;
            if (openWalletSMSPageData != null && (title = openWalletSMSPageData.getTitle()) != null) {
                b0 b0Var = this.n;
                if (b0Var == null) {
                    kotlin.jvm.internal.i.o("mBinding");
                    throw null;
                }
                b0Var.f.setText(title);
            }
            b0 b0Var2 = this.n;
            if (b0Var2 == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            OpenWalletSMSPageData openWalletSMSPageData2 = this.w;
            kotlin.jvm.internal.i.c(openWalletSMSPageData2);
            String subTitle = openWalletSMSPageData2.getSubTitle();
            String str = "";
            if (subTitle == null) {
                subTitle = "";
            }
            b0Var2.g.setText(u1.b.a(subTitle));
            b0 b0Var3 = this.n;
            if (b0Var3 == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            id1.b.a(b0Var3.g, new g(this), 56);
            OpenWalletSMSPageData openWalletSMSPageData3 = this.w;
            if (openWalletSMSPageData3 != null && (buttonText = openWalletSMSPageData3.getButtonText()) != null) {
                b0 b0Var4 = this.n;
                if (b0Var4 == null) {
                    kotlin.jvm.internal.i.o("mBinding");
                    throw null;
                }
                b0Var4.e.setText(buttonText);
            }
            OpenWalletSMSPageData openWalletSMSPageData4 = this.w;
            String phoneAreaCode = openWalletSMSPageData4 != null ? openWalletSMSPageData4.getPhoneAreaCode() : null;
            OpenWalletSMSPageData openWalletSMSPageData5 = this.w;
            String phoneNum = openWalletSMSPageData5 != null ? openWalletSMSPageData5.getPhoneNum() : null;
            OpenWalletSMSPageData openWalletSMSPageData6 = this.w;
            if (openWalletSMSPageData6 != null) {
                openWalletSMSPageData6.getCountryCode();
            }
            if (phoneAreaCode != null && phoneNum != null) {
                b0 b0Var5 = this.n;
                if (b0Var5 == null) {
                    kotlin.jvm.internal.i.o("mBinding");
                    throw null;
                }
                b0Var5.c.clearSmsCode();
                b0 b0Var6 = this.n;
                if (b0Var6 == null) {
                    kotlin.jvm.internal.i.o("mBinding");
                    throw null;
                }
                OpenWalletSMSPageData openWalletSMSPageData7 = this.w;
                b0Var6.c.initCount(openWalletSMSPageData7 != null ? openWalletSMSPageData7.getOtpLength() : 5);
                b0 b0Var7 = this.n;
                if (b0Var7 == null) {
                    kotlin.jvm.internal.i.o("mBinding");
                    throw null;
                }
                b0Var7.c.setErrorAction(this.x);
                b0 b0Var8 = this.n;
                if (b0Var8 == null) {
                    kotlin.jvm.internal.i.o("mBinding");
                    throw null;
                }
                b0Var8.e.setEnabled(false);
                y3(false);
                OpenWalletVerifyCodeModel openWalletVerifyCodeModel = this.p;
                if (openWalletVerifyCodeModel == null) {
                    kotlin.jvm.internal.i.o("mViewModel");
                    throw null;
                }
                e0<Map<String, String>> e0VarV0 = openWalletVerifyCodeModel.V0();
                LinkedHashMap linkedHashMapD = ag0.i.d("phonePrefixCode", phoneAreaCode, "phone", phoneNum);
                Navigation navigationC3 = c3();
                if (navigationC3 != null && (registerBizScene = navigationC3.getRegisterBizScene()) != null) {
                    str = registerBizScene;
                }
                linkedHashMapD.put("bizScene", str);
                e0VarV0.m(linkedHashMapD);
            }
        }
        b0 b0Var9 = this.n;
        if (b0Var9 == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        b0Var9.b.setOnClickListener(new k0(this, 3));
        b0 b0Var10 = this.n;
        if (b0Var10 == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        b0Var10.e.setOnClickListener(new k(this, 5));
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "2056152452")) {
            iSurgeon3.surgeon$dispatch("2056152452", new Object[]{this});
            return;
        }
        OpenWalletVerifyCodeModel openWalletVerifyCodeModel2 = this.p;
        if (openWalletVerifyCodeModel2 == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        openWalletVerifyCodeModel2.U0().f(this, new o(this, 3));
        OpenWalletVerifyCodeModel openWalletVerifyCodeModel3 = this.p;
        if (openWalletVerifyCodeModel3 == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        openWalletVerifyCodeModel3.T0().f(this, new p(this, 4));
        OpenWalletVerifyCodeModel openWalletVerifyCodeModel4 = this.p;
        if (openWalletVerifyCodeModel4 != null) {
            openWalletVerifyCodeModel4.X0().f(this, new com.aliexpress.android.aehome.page.q(this, 3));
        } else {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final Map<String, String> Z2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "710542066") ? (Map) iSurgeon.surgeon$dispatch("710542066", new Object[]{this}) : this.t;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public String a3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-239626505") ? (String) iSurgeon.surgeon$dispatch("-239626505", new Object[]{this}) : "Wallet_Activation_OTP_Page_exp";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final ContentLoadingFrameLayout b3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-598127666")) {
            return (ContentLoadingFrameLayout) iSurgeon.surgeon$dispatch("-598127666", new Object[]{this});
        }
        b0 b0Var = this.n;
        if (b0Var == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        ContentLoadingFrameLayout contentLoadingFrameLayout = b0Var.a;
        kotlin.jvm.internal.i.e(contentLoadingFrameLayout, "mBinding.llLoading");
        return contentLoadingFrameLayout;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public String d3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1386494760") ? (String) iSurgeon.surgeon$dispatch("-1386494760", new Object[]{this}) : "page_wallet_activation_otp";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final OpenWalletPageBar e3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "273828463")) {
            return (OpenWalletPageBar) iSurgeon.surgeon$dispatch("273828463", new Object[]{this});
        }
        b0 b0Var = this.n;
        if (b0Var == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        OpenWalletPageBar openWalletPageBar = b0Var.d;
        kotlin.jvm.internal.i.e(openWalletPageBar, "mBinding.titleBar");
        return openWalletPageBar;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public String f3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2022976048") ? (String) iSurgeon.surgeon$dispatch("-2022976048", new Object[]{this}) : "sms_code_page";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String g3() {
        String countryCode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2073354557")) {
            return (String) iSurgeon.surgeon$dispatch("2073354557", new Object[]{this});
        }
        OpenWalletSMSPageData openWalletSMSPageData = this.w;
        return (openWalletSMSPageData == null || (countryCode = openWalletSMSPageData.getCountryCode()) == null) ? "" : countryCode;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public Map<String, String> getKvMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1217288796") ? (Map) iSurgeon.surgeon$dispatch("-1217288796", new Object[]{this}) : h3(this.t);
    }

    @NotNull
    public String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-401888091")) {
            return (String) iSurgeon.surgeon$dispatch("-401888091", new Object[]{this});
        }
        OpenWalletSMSPageData openWalletSMSPageData = this.w;
        return openWalletSMSPageData != null ? Boolean.TRUE.equals(openWalletSMSPageData.getRiskChallenge()) : false ? "wallet_risk_otp_challenge" : "Wallet_Activation_OTP_Page";
    }

    @NotNull
    public String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-421554349")) {
            return (String) iSurgeon.surgeon$dispatch("-421554349", new Object[]{this});
        }
        OpenWalletSMSPageData openWalletSMSPageData = this.w;
        return openWalletSMSPageData != null ? Boolean.TRUE.equals(openWalletSMSPageData.getRiskChallenge()) : false ? "wallet_risk_otp_challenge" : "wallet_activation_otp";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final boolean i3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-920203663")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-920203663", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void j3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2037286428")) {
            iSurgeon.surgeon$dispatch("-2037286428", new Object[]{this});
            return;
        }
        OpenWalletSMSPageData openWalletSMSPageData = this.w;
        String str = openWalletSMSPageData != null ? Boolean.TRUE.equals(openWalletSMSPageData.getRiskChallenge()) : false ? "page_wallet_risk_otp_challenge_back" : "page_wallet_activation_otp_back";
        OpenWalletSMSPageData openWalletSMSPageData2 = this.w;
        String strJ = ke.i.j(this, getSPM_B(), str, openWalletSMSPageData2 != null ? Boolean.TRUE.equals(openWalletSMSPageData2.getRiskChallenge()) : false ? "Wallet_Risk_OTP_Page_Back_click" : "Wallet_Activation_OTP_Page_Back_click");
        gd1.a.a(getPage(), "Back_click", strJ, getKvMap());
        LinkedHashMap linkedHashMap = this.t;
        gd1.a.a("OpenWallet", "Back_click", strJ, h3(linkedHashMap));
        linkedHashMap.clear();
        b0 b0Var = this.n;
        if (b0Var != null) {
            b0Var.c.hideSoftKeyboard();
        } else {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public void k3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "241832071")) {
            iSurgeon.surgeon$dispatch("241832071", new Object[]{this});
            return;
        }
        OpenWalletSMSPageData openWalletSMSPageData = this.w;
        String str = openWalletSMSPageData != null ? Boolean.TRUE.equals(openWalletSMSPageData.getRiskChallenge()) : false ? "page_wallet_risk_otp_challenge_exit" : "page_wallet_activation_otp_exit";
        OpenWalletSMSPageData openWalletSMSPageData2 = this.w;
        String strJ = ke.i.j(this, getSPM_B(), str, openWalletSMSPageData2 != null ? Boolean.TRUE.equals(openWalletSMSPageData2.getRiskChallenge()) : false ? "Wallet_Risk_OTP_Page_Exit_click" : "Wallet_Activation_OTP_Page_Exit_click");
        gd1.a.a(getPage(), "Exit_click", strJ, getKvMap());
        gd1.a.a("OpenWallet", "Exit_click", strJ, h3(this.t));
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void l3(@NotNull JSONObject jSONObject) {
        String countryCode;
        String phoneAreaCode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1272133995")) {
            iSurgeon.surgeon$dispatch("-1272133995", new Object[]{this, jSONObject});
            return;
        }
        try {
            OpenWalletSMSPageData openWalletSMSPageData = (OpenWalletSMSPageData) JSON.toJavaObject(jSONObject, OpenWalletSMSPageData.class);
            if (openWalletSMSPageData != null) {
                this.w = openWalletSMSPageData;
                String phoneNum = openWalletSMSPageData.getPhoneNum();
                LinkedHashMap linkedHashMap = this.t;
                if (phoneNum != null) {
                    linkedHashMap.put("phoneNum", phoneNum);
                }
                OpenWalletSMSPageData openWalletSMSPageData2 = this.w;
                if (openWalletSMSPageData2 != null && (phoneAreaCode = openWalletSMSPageData2.getPhoneAreaCode()) != null) {
                    linkedHashMap.put("areaCode", phoneAreaCode);
                }
                OpenWalletSMSPageData openWalletSMSPageData3 = this.w;
                if (openWalletSMSPageData3 != null && (countryCode = openWalletSMSPageData3.getCountryCode()) != null) {
                    linkedHashMap.put(CommonConstant.KEY_COUNTRY_CODE, countryCode);
                }
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2062357839")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2062357839", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-247948091")) {
            iSurgeon.surgeon$dispatch("-247948091", new Object[]{this});
            return;
        }
        super.onDestroy();
        h hVar = this.o;
        if (hVar != null) {
            hVar.cancel();
        }
        this.o = null;
        this.x = null;
    }

    @Nullable
    public final OpenWalletSMSPageData u3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-885592773") ? (OpenWalletSMSPageData) iSurgeon.surgeon$dispatch("-885592773", new Object[]{this}) : this.w;
    }

    public final String v3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-411240597") ? (String) iSurgeon.surgeon$dispatch("-411240597", new Object[]{this}) : (String) this.s.getValue();
    }

    public final int w3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "258038283") ? ((Integer) iSurgeon.surgeon$dispatch("258038283", new Object[]{this})).intValue() : ((Number) this.v.getValue()).intValue();
    }

    @NotNull
    public OpenWalletVerifyCodeModel x3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "242039959") ? (OpenWalletVerifyCodeModel) iSurgeon.surgeon$dispatch("242039959", new Object[]{this}) : (OpenWalletVerifyCodeModel) d1.a(this, new le1.f(new OpenWalletVerifyCodeRepository(new OpenWalletVerifyDataSource()))).a(OpenWalletVerifyCodeModel.class);
    }

    public final void y3(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-826348569")) {
            iSurgeon.surgeon$dispatch("-826348569", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (z) {
            b0 b0Var = this.n;
            if (b0Var != null) {
                b0Var.b.setVisibility(0);
                return;
            } else {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
        }
        b0 b0Var2 = this.n;
        if (b0Var2 != null) {
            b0Var2.b.setVisibility(4);
        } else {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
    }

    public final void z3(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1393817225")) {
            iSurgeon.surgeon$dispatch("1393817225", new Object[]{this, Long.valueOf(j)});
            return;
        }
        h hVar = this.o;
        if (hVar != null) {
            hVar.cancel();
        }
        b0 b0Var = this.n;
        if (b0Var == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        b0Var.b.setEnabled(false);
        h hVar2 = new h(this, j * ((long) 1000));
        this.o = hVar2;
        hVar2.start();
    }
}
