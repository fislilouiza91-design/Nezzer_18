package com.aliexpress.sky.user.ui.fragments.cpf;

import aj1.j;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.taobao.windvane.jsbridge.api.c;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import bm.g0;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmOceanServerHeaderException;
import com.alibaba.aliexpress.painter.util.k;
import com.alibaba.global.payment.ui.widgets.h;
import com.alibaba.sky.auth.snsuser.bean.CpfInfo;
import com.alibaba.sky.auth.user.pojo.CheckComplianceRuleResult;
import com.alibaba.sky.auth.user.pojo.CpfVerifyRequestParams;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.auth.user.pojo.RegisterCheckRules;
import com.alibaba.sky.auth.user.pojo.ReloginConfig;
import com.alibaba.sky.auth.user.pojo.SafeAuthLoginInfo;
import com.alibaba.sky.auth.user.pojo.UserInfo;
import com.alibaba.sky.util.d;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.topBar.ui.g;
import com.aliexpress.android.order.ui.v;
import com.aliexpress.android.order.ui.w;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment;
import com.aliexpress.sky.user.util.c0;
import com.aliexpress.sky.user.util.d0;
import com.aliexpress.sky.user.util.x;
import com.aliexpress.sky.user.util.z;
import com.aliexpress.sky.user.widgets.SkyEditText;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import d61.e;
import d61.f;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yl.n0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/sky/user/ui/fragments/cpf/SkyCpfVerifyFragment;", "Lcom/aliexpress/sky/user/ui/fragments/SkyBaseTrackFragment;", "<init>", "()V", "a", "SkyUser_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSkyCpfVerifyFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SkyCpfVerifyFragment.kt\ncom/aliexpress/sky/user/ui/fragments/cpf/SkyCpfVerifyFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,571:1\n1#2:572\n*E\n"})
public final class SkyCpfVerifyFragment extends SkyBaseTrackFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a x = new a();

    @Nullable
    public CpfVerifyRequestParams i;
    public LinearLayout k;
    public SkyEditText l;
    public TextView m;
    public RelativeLayout n;
    public TextView o;
    public ProgressBar p;
    public TextView q;

    @Nullable
    public LoginInfo r;

    @Nullable
    public CpfInfo s;

    @Nullable
    public ImageView t;

    @Nullable
    public TextView u;

    @Nullable
    public LinearLayout v;
    public final String h = "SkyCpfVerifyFragment";

    @NotNull
    public String j = "";

    @NotNull
    public final SkyCpfVerifyFragment$broadcastReceiver$1 w = new BroadcastReceiver() { // from class: com.aliexpress.sky.user.ui.fragments.cpf.SkyCpfVerifyFragment$broadcastReceiver$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.content.BroadcastReceiver
        public void onReceive(@NotNull Context context, @NotNull Intent intent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1351251466")) {
                iSurgeon.surgeon$dispatch("-1351251466", new Object[]{this, context, intent});
                return;
            }
            i.f(context, "context");
            i.f(intent, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
            if (i.a(intent.getAction(), "BROADCAST_SNS_SUCCESS_TO_CPF")) {
                SkyCpfVerifyFragment skyCpfVerifyFragment = this.this$0;
                String str = skyCpfVerifyFragment.h;
                FragmentActivity activity = skyCpfVerifyFragment.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }
        }
    };

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final SkyCpfVerifyFragment a(@Nullable CpfVerifyRequestParams cpfVerifyRequestParams) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1558015692")) {
                return (SkyCpfVerifyFragment) iSurgeon.surgeon$dispatch("1558015692", new Object[]{this, cpfVerifyRequestParams});
            }
            SkyCpfVerifyFragment skyCpfVerifyFragment = new SkyCpfVerifyFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("verifyCPFIntentParam", cpfVerifyRequestParams);
            skyCpfVerifyFragment.setArguments(bundle);
            return skyCpfVerifyFragment;
        }
    }

    public static final class b implements SkyEditText.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // com.aliexpress.sky.user.widgets.SkyEditText.b
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "382527263")) {
                iSurgeon.surgeon$dispatch("382527263", new Object[]{this});
            } else {
                SkyCpfVerifyFragment.this.e3();
            }
        }

        @Override // com.aliexpress.sky.user.widgets.SkyEditText.b
        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1225352442")) {
                iSurgeon.surgeon$dispatch("-1225352442", new Object[]{this});
            } else {
                SkyCpfVerifyFragment.Y2(SkyCpfVerifyFragment.this);
            }
        }

        @Override // com.aliexpress.sky.user.widgets.SkyEditText.b
        public final void c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "311100458")) {
                iSurgeon.surgeon$dispatch("311100458", new Object[]{this});
                return;
            }
            TextView textView = SkyCpfVerifyFragment.this.m;
            if (textView != null) {
                textView.setVisibility(8);
            } else {
                i.o("tv_password_check_status_tips");
                throw null;
            }
        }
    }

    public static void O2(SkyCpfVerifyFragment skyCpfVerifyFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1310528766")) {
            iSurgeon.surgeon$dispatch("-1310528766", new Object[]{skyCpfVerifyFragment, view});
            return;
        }
        FragmentActivity activity = skyCpfVerifyFragment.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    public static void P2(SkyCpfVerifyFragment skyCpfVerifyFragment, GdmOceanServerHeaderException gdmOceanServerHeaderException) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2000650216")) {
            iSurgeon.surgeon$dispatch("-2000650216", new Object[]{skyCpfVerifyFragment, gdmOceanServerHeaderException});
        } else {
            j.f(skyCpfVerifyFragment.getPage(), "AEMember_CPFRegister_CPFFailed", new HashMap());
            skyCpfVerifyFragment.b3(gdmOceanServerHeaderException.getMessage());
        }
    }

    public static void Q2(SkyCpfVerifyFragment skyCpfVerifyFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-142332511")) {
            iSurgeon.surgeon$dispatch("-142332511", new Object[]{skyCpfVerifyFragment, view});
            return;
        }
        c0.n(skyCpfVerifyFragment.getPage(), "AEMember_CPFRegister_CPFCheck_Clk", ke.i.j(skyCpfVerifyFragment, skyCpfVerifyFragment.getSPM_B(), "cpfcheck", ""), new HashMap());
        SkyEditText skyEditText = skyCpfVerifyFragment.l;
        if (skyEditText == null) {
            i.o("verify_cpf_et");
            throw null;
        }
        int length = t.p(t.p(skyEditText.getText(), ".", ""), "-", "").length();
        if (length > 0 && length != 11 && length != 14) {
            skyCpfVerifyFragment.b3(skyCpfVerifyFragment.getResources().getString(2131886363));
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "547178117")) {
            iSurgeon2.surgeon$dispatch("547178117", new Object[]{skyCpfVerifyFragment});
            return;
        }
        TextView textView = skyCpfVerifyFragment.o;
        if (textView == null) {
            i.o("verification_action_text");
            throw null;
        }
        textView.setVisibility(8);
        ProgressBar progressBar = skyCpfVerifyFragment.p;
        if (progressBar == null) {
            i.o("pb_register_progressbar");
            throw null;
        }
        progressBar.setVisibility(0);
        TextView textView2 = skyCpfVerifyFragment.q;
        if (textView2 == null) {
            i.o("loading_tv");
            throw null;
        }
        textView2.setVisibility(0);
        SkyEditText skyEditText2 = skyCpfVerifyFragment.l;
        if (skyEditText2 == null) {
            i.o("verify_cpf_et");
            throw null;
        }
        skyCpfVerifyFragment.j = t.p(t.p(skyEditText2.getText(), "-", ""), ".", "");
        e.b().b(new com.alibaba.global.payment.ui.widgets.j(skyCpfVerifyFragment));
    }

    public static Object R2(SkyCpfVerifyFragment skyCpfVerifyFragment, f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1114892789")) {
            return iSurgeon.surgeon$dispatch("-1114892789", new Object[]{skyCpfVerifyFragment, eVar});
        }
        Handler handler = skyCpfVerifyFragment.a;
        g0 g0Var = new g0();
        CpfVerifyRequestParams cpfVerifyRequestParams = skyCpfVerifyFragment.i;
        if (cpfVerifyRequestParams != null) {
            g0Var.g(cpfVerifyRequestParams.getEmail());
            g0Var.h(cpfVerifyRequestParams.getPassword());
            g0Var.j(cpfVerifyRequestParams.getSafeTicket());
            g0Var.i();
            g0Var.e(skyCpfVerifyFragment.getSelectedCountryCode());
            g0Var.k(cpfVerifyRequestParams.getVerificationSafeTicket());
            g0Var.l();
            g0Var.d(cpfVerifyRequestParams.getComplianceSafeTicket());
            g0Var.c();
            g0Var.b(cpfVerifyRequestParams.getComplianceRuleId());
            g0Var.f(ne.a.c(skyCpfVerifyFragment.getContext()));
        }
        try {
            return Boolean.valueOf(handler.post(new w((SafeAuthLoginInfo) g0Var.request(), skyCpfVerifyFragment, 1)));
        } catch (Exception e) {
            handler.post(new com.aliexpress.sky.user.ui.fragments.cpf.a(e, skyCpfVerifyFragment, 0));
            dm.j.a("SkyCpfVerifyFragment_DoEmailRegister_Error2", e);
            return l.a;
        }
    }

    public static void S2(SkyCpfVerifyFragment skyCpfVerifyFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1816242275")) {
            iSurgeon.surgeon$dispatch("1816242275", new Object[]{skyCpfVerifyFragment, view});
            return;
        }
        SkyEditText skyEditText = skyCpfVerifyFragment.l;
        if (skyEditText == null) {
            i.o("verify_cpf_et");
            throw null;
        }
        skyEditText.clearFocus();
        skyCpfVerifyFragment.c3();
        SkyEditText skyEditText2 = skyCpfVerifyFragment.l;
        if (skyEditText2 == null) {
            i.o("verify_cpf_et");
            throw null;
        }
        int length = t.p(t.p(skyEditText2.getText(), ".", ""), "-", "").length();
        if (length <= 0 || length == 11 || length == 14) {
            return;
        }
        skyCpfVerifyFragment.b3(skyCpfVerifyFragment.getResources().getString(2131886363));
    }

    public static void T2(CheckComplianceRuleResult checkComplianceRuleResult, SkyCpfVerifyFragment skyCpfVerifyFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1535817351")) {
            iSurgeon.surgeon$dispatch("-1535817351", new Object[]{checkComplianceRuleResult, skyCpfVerifyFragment});
            return;
        }
        if (checkComplianceRuleResult != null) {
            Integer code = checkComplianceRuleResult.getCode();
            if ((code == null || code.intValue() != 10) && !i.a(checkComplianceRuleResult.getSuccess(), Boolean.TRUE)) {
                c0.e(skyCpfVerifyFragment.getPage(), "AEMember_CPFRegister_CPFFailed", new HashMap());
                skyCpfVerifyFragment.b3(checkComplianceRuleResult.getCodeInfo());
                return;
            }
            HashMap map = new HashMap();
            map.put("deviceid", ne.a.c(com.aidc.immortal.a.a));
            CpfVerifyRequestParams cpfVerifyRequestParams = skyCpfVerifyFragment.i;
            map.put("registerType", cpfVerifyRequestParams != null ? cpfVerifyRequestParams.getRegisterFrom() : null);
            c0.e(skyCpfVerifyFragment.getPage(), "AEMember_CPFRegister_CPFSuccess", map);
            CpfVerifyRequestParams cpfVerifyRequestParams2 = skyCpfVerifyFragment.i;
            if (cpfVerifyRequestParams2 != null) {
                cpfVerifyRequestParams2.setComplianceSafeTicket(checkComplianceRuleResult.getReturnObject());
            }
            CpfVerifyRequestParams cpfVerifyRequestParams3 = skyCpfVerifyFragment.i;
            if (cpfVerifyRequestParams3 != null) {
                cpfVerifyRequestParams3.setComplianceRuleId(skyCpfVerifyFragment.j);
            }
            CpfVerifyRequestParams cpfVerifyRequestParams4 = skyCpfVerifyFragment.i;
            if (cpfVerifyRequestParams4 != null) {
                cpfVerifyRequestParams4.setComplianceRuleType("CPF");
            }
            CpfVerifyRequestParams cpfVerifyRequestParams5 = skyCpfVerifyFragment.i;
            if (t.m(cpfVerifyRequestParams5 != null ? cpfVerifyRequestParams5.getRegisterFrom() : null, "sns", false)) {
                CpfInfo cpfInfo = new CpfInfo();
                skyCpfVerifyFragment.s = cpfInfo;
                cpfInfo.complianceRuleId = skyCpfVerifyFragment.j;
                cpfInfo.complianceRuleType = "CPF";
                cpfInfo.complianceSafeTicket = checkComplianceRuleResult.getReturnObject();
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-2119122654")) {
                    iSurgeon2.surgeon$dispatch("-2119122654", new Object[]{skyCpfVerifyFragment});
                } else {
                    Intent intentB = c.b("BROADCAST_CPF_TO_SNS");
                    Bundle bundle = new Bundle();
                    bundle.putSerializable("bundle_key_cpf_info", skyCpfVerifyFragment.s);
                    intentB.putExtras(bundle);
                    Context context = skyCpfVerifyFragment.getContext();
                    if (context != null) {
                        l2.a.b(context).d(intentB);
                    }
                }
            }
            CpfVerifyRequestParams cpfVerifyRequestParams6 = skyCpfVerifyFragment.i;
            if (t.m(cpfVerifyRequestParams6 != null ? cpfVerifyRequestParams6.getRegisterFrom() : null, "email", false)) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "856922662")) {
                    iSurgeon3.surgeon$dispatch("856922662", new Object[]{skyCpfVerifyFragment});
                } else {
                    e.b().b(new g(skyCpfVerifyFragment, 4));
                }
            }
            CpfVerifyRequestParams cpfVerifyRequestParams7 = skyCpfVerifyFragment.i;
            if (t.m(cpfVerifyRequestParams7 != null ? cpfVerifyRequestParams7.getRegisterFrom() : null, "phone", false)) {
                CpfVerifyRequestParams cpfVerifyRequestParams8 = skyCpfVerifyFragment.i;
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "47054251")) {
                    iSurgeon4.surgeon$dispatch("47054251", new Object[]{skyCpfVerifyFragment, cpfVerifyRequestParams8});
                    return;
                }
                EventCenter.b().d(EventBean.build(EventType.build("RegisterPhoneVerifyCPf", 1003), cpfVerifyRequestParams8));
                FragmentActivity activity = skyCpfVerifyFragment.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }
        }
    }

    public static void U2(SkyCpfVerifyFragment skyCpfVerifyFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "293950614")) {
            iSurgeon.surgeon$dispatch("293950614", new Object[]{skyCpfVerifyFragment});
        } else {
            j.f(skyCpfVerifyFragment.getPage(), "AEMember_CPFRegister_CPFFailed", new HashMap());
            skyCpfVerifyFragment.b3(com.aidc.immortal.a.a.getString(2131890993));
        }
    }

    public static void V2(Exception exc, SkyCpfVerifyFragment skyCpfVerifyFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1645747147")) {
            iSurgeon.surgeon$dispatch("1645747147", new Object[]{exc, skyCpfVerifyFragment});
        } else if (exc instanceof GdmOceanServerHeaderException) {
            skyCpfVerifyFragment.Z2(((GdmOceanServerHeaderException) exc).code, exc.getMessage());
        } else {
            skyCpfVerifyFragment.Z2(null, skyCpfVerifyFragment.getResources().getString(2131886159));
        }
    }

    public static Boolean W2(SkyCpfVerifyFragment skyCpfVerifyFragment, f.e eVar) {
        boolean zPost;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1370520318")) {
            return (Boolean) iSurgeon.surgeon$dispatch("1370520318", new Object[]{skyCpfVerifyFragment, eVar});
        }
        Handler handler = skyCpfVerifyFragment.a;
        bm.g gVar = new bm.g();
        gVar.b(skyCpfVerifyFragment.j);
        gVar.c("CPF");
        try {
            zPost = handler.post(new com.aliexpress.module.placeorder.service.internal.preload.b((CheckComplianceRuleResult) gVar.request(), skyCpfVerifyFragment, 2));
        } catch (Exception unused) {
            zPost = handler.post(new v(skyCpfVerifyFragment, 2));
        } catch (GdmOceanServerHeaderException e) {
            zPost = handler.post(new com.aliexpress.module.home.homev3.view.manager.e(skyCpfVerifyFragment, e, 2));
        }
        return Boolean.valueOf(zPost);
    }

    public static void X2(SafeAuthLoginInfo safeAuthLoginInfo, SkyCpfVerifyFragment skyCpfVerifyFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-246971146")) {
            iSurgeon.surgeon$dispatch("-246971146", new Object[]{safeAuthLoginInfo, skyCpfVerifyFragment});
            return;
        }
        if (safeAuthLoginInfo != null) {
            try {
                if (!com.alibaba.sky.util.e.a(safeAuthLoginInfo.accessToken)) {
                    skyCpfVerifyFragment.Z2(null, null);
                    return;
                }
                safeAuthLoginInfo.isRegister = true;
                ql.a.e().q(safeAuthLoginInfo);
                HashMap map = new HashMap();
                map.put("memberid", String.valueOf(safeAuthLoginInfo.accountInfo.memberSeq));
                String strC = ne.a.c(com.aidc.immortal.a.a);
                i.e(strC, "getWdmDeviceId(ApplicationContext.getContext())");
                map.put("deviceid", strC);
                c0.e(skyCpfVerifyFragment.getPage(), "AEMember_Email_Register_Success", map);
                UserInfo userInfo = safeAuthLoginInfo.accountInfo;
                if (userInfo == null) {
                    n0.i().k(new HashMap(), new com.aliexpress.sky.user.ui.fragments.cpf.b(skyCpfVerifyFragment));
                    return;
                }
                userInfo.isRegister = true;
                ql.a.e().y(userInfo);
                skyCpfVerifyFragment.d3(userInfo);
                skyCpfVerifyFragment.r = ql.a.e().g();
                skyCpfVerifyFragment.f3();
            } catch (Exception e) {
                if (e instanceof GdmOceanServerHeaderException) {
                    skyCpfVerifyFragment.Z2(e.code, e.getMessage());
                } else {
                    skyCpfVerifyFragment.Z2(null, skyCpfVerifyFragment.getResources().getString(2131886159));
                }
                dm.j.a("SkyCpfVerifyFragment_DoEmailRegister_Error", e);
            }
        }
    }

    public static final void Y2(SkyCpfVerifyFragment skyCpfVerifyFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-256102302")) {
            iSurgeon.surgeon$dispatch("-256102302", new Object[]{skyCpfVerifyFragment});
            return;
        }
        RelativeLayout relativeLayout = skyCpfVerifyFragment.n;
        if (relativeLayout == null) {
            i.o("rl_create_account_action");
            throw null;
        }
        relativeLayout.setEnabled(true);
        RelativeLayout relativeLayout2 = skyCpfVerifyFragment.n;
        if (relativeLayout2 == null) {
            i.o("rl_create_account_action");
            throw null;
        }
        relativeLayout2.setBackground(skyCpfVerifyFragment.getResources().getDrawable(2131234173));
        TextView textView = skyCpfVerifyFragment.o;
        if (textView != null) {
            textView.setTextColor(skyCpfVerifyFragment.getResources().getColor(2131101012));
        } else {
            i.o("verification_action_text");
            throw null;
        }
    }

    public final void Z2(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "873156057")) {
            iSurgeon.surgeon$dispatch("873156057", new Object[]{this, str, str2});
            return;
        }
        if (isAdded()) {
            a3();
            if (str2 != null) {
                G2(str2);
            } else {
                F2(2131890993, 0);
            }
        }
    }

    public final void a3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-467070449")) {
            iSurgeon.surgeon$dispatch("-467070449", new Object[]{this});
            return;
        }
        TextView textView = this.o;
        if (textView == null) {
            i.o("verification_action_text");
            throw null;
        }
        textView.setVisibility(0);
        ProgressBar progressBar = this.p;
        if (progressBar == null) {
            i.o("pb_register_progressbar");
            throw null;
        }
        progressBar.setVisibility(8);
        TextView textView2 = this.q;
        if (textView2 != null) {
            textView2.setVisibility(8);
        } else {
            i.o("loading_tv");
            throw null;
        }
    }

    public final void b3(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "781455036")) {
            iSurgeon.surgeon$dispatch("781455036", new Object[]{this, str});
            return;
        }
        a3();
        TextView textView = this.m;
        if (textView == null) {
            i.o("tv_password_check_status_tips");
            throw null;
        }
        textView.setVisibility(0);
        TextView textView2 = this.m;
        if (textView2 == null) {
            i.o("tv_password_check_status_tips");
            throw null;
        }
        textView2.setText(str);
        SkyEditText skyEditText = this.l;
        if (skyEditText != null) {
            skyEditText.onWarning();
        } else {
            i.o("verify_cpf_et");
            throw null;
        }
    }

    public final void c3() {
        String str = this.h;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1048341461")) {
            iSurgeon.surgeon$dispatch("1048341461", new Object[]{this});
            return;
        }
        try {
            SkyEditText skyEditText = this.l;
            if (skyEditText != null) {
                d0.b(skyEditText.getEditText(), str);
            } else {
                i.o("verify_cpf_et");
                throw null;
            }
        } catch (Exception e) {
            k.c(str, e.getMessage(), new Object[0]);
            dm.j.a("SkyCpfVerifyFragment_HideSoftInputKeyBoard_Error", e);
        }
    }

    public final void d3(UserInfo userInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1260301895")) {
            iSurgeon.surgeon$dispatch("-1260301895", new Object[]{this, userInfo});
            return;
        }
        ReloginConfig reloginConfig = new ReloginConfig();
        reloginConfig.loginType = 0;
        reloginConfig.firstName = userInfo.firstName;
        reloginConfig.lastName = userInfo.lastName;
        reloginConfig.accountName = userInfo.email;
        reloginConfig.portraitUrl = userInfo.portraitUrl;
        reloginConfig.mobileNum = userInfo.loginMobile;
        reloginConfig.userId = userInfo.memberSeq;
        ql.a.e().v(reloginConfig);
    }

    public final void e3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1005129853")) {
            iSurgeon.surgeon$dispatch("-1005129853", new Object[]{this});
            return;
        }
        RelativeLayout relativeLayout = this.n;
        if (relativeLayout == null) {
            i.o("rl_create_account_action");
            throw null;
        }
        relativeLayout.setEnabled(false);
        RelativeLayout relativeLayout2 = this.n;
        if (relativeLayout2 == null) {
            i.o("rl_create_account_action");
            throw null;
        }
        relativeLayout2.setBackground(getResources().getDrawable(2131234148));
        TextView textView = this.o;
        if (textView != null) {
            textView.setTextColor(getResources().getColor(2131101013));
        } else {
            i.o("verification_action_text");
            throw null;
        }
    }

    public final void f3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-931283993")) {
            iSurgeon.surgeon$dispatch("-931283993", new Object[]{this});
            return;
        }
        if (isAdded()) {
            Serializable serializable = this.r;
            if (serializable != null) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-573255312")) {
                    iSurgeon2.surgeon$dispatch("-573255312", new Object[]{this, serializable});
                } else {
                    Intent intentB = c.b("BROADCAST_REGISTER_EMAIL_CPF_VERIFY_REGISTER_SUCCESS");
                    Bundle bundle = new Bundle();
                    bundle.putSerializable("bundle_key_login_info", serializable);
                    intentB.putExtras(bundle);
                    Context context = getContext();
                    if (context != null) {
                        l2.a.b(context).d(intentB);
                    }
                }
            }
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1706311467") ? (String) iSurgeon.surgeon$dispatch("1706311467", new Object[]{this}) : "CPFRegister";
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "508122509") ? (String) iSurgeon.surgeon$dispatch("508122509", new Object[]{this}) : "cpfregister";
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "150898569")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("150898569", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment, com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment, s61.e
    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "207864831")) {
            iSurgeon.surgeon$dispatch("207864831", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        this.i = new CpfVerifyRequestParams();
        Bundle arguments = getArguments();
        if (arguments != null) {
            CpfVerifyRequestParams serializable = arguments.getSerializable("verifyCPFIntentParam");
            i.d(serializable, "null cannot be cast to non-null type com.alibaba.sky.auth.user.pojo.CpfVerifyRequestParams");
            CpfVerifyRequestParams cpfVerifyRequestParams = serializable;
            CpfVerifyRequestParams cpfVerifyRequestParams2 = this.i;
            if (cpfVerifyRequestParams2 != null) {
                cpfVerifyRequestParams2.setEmail(cpfVerifyRequestParams.getEmail());
                cpfVerifyRequestParams2.setPassword(cpfVerifyRequestParams.getPassword());
                cpfVerifyRequestParams2.setSafeTicket(cpfVerifyRequestParams.getSafeTicket());
                cpfVerifyRequestParams2.setRegisterType(cpfVerifyRequestParams.getRegisterType());
                cpfVerifyRequestParams2.setCountryCode(cpfVerifyRequestParams.getCountryCode());
                cpfVerifyRequestParams2.setVerificationSafeTicket(cpfVerifyRequestParams.getVerificationSafeTicket());
                cpfVerifyRequestParams2.setVerificationSafeTicketType(cpfVerifyRequestParams.getVerificationSafeTicketType());
                cpfVerifyRequestParams2.setRegisterFrom(cpfVerifyRequestParams.getRegisterFrom());
            }
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("BROADCAST_SNS_SUCCESS_TO_CPF");
        intentFilter.addAction("BROADCAST_PHONE_VERIFY_FINISHED");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            l2.a.b(activity).c(this.w, intentFilter);
        }
    }

    @Override // s61.e
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "132824613")) {
            return (View) iSurgeon.surgeon$dispatch("132824613", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        i.f(layoutInflater, "inflater");
        return layoutInflater.inflate(2131560772, viewGroup, false);
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment, com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment, s61.e
    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2135559935")) {
            iSurgeon.surgeon$dispatch("2135559935", new Object[]{this});
            return;
        }
        super.onDestroy();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            l2.a.b(activity).e(this.w);
        }
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-879847293")) {
            iSurgeon.surgeon$dispatch("-879847293", new Object[]{this});
        } else {
            super.onPause();
            c3();
        }
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        SharedPreferences sharedPreferences;
        Application application;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-575413736")) {
            iSurgeon.surgeon$dispatch("-575413736", new Object[]{this, view, bundle});
            return;
        }
        i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
        super.onViewCreated(view, bundle);
        c0.g(getPage(), "AEMember_CPFRegister_CPFpage_Exp", ke.i.j(this, getSPM_B(), "cpfverifyexp", ""), new HashMap());
        FragmentActivity activity = getActivity();
        if (activity == null || (application = activity.getApplication()) == null) {
            sharedPreferences = null;
        } else {
            Context context = getContext();
            sharedPreferences = application.getSharedPreferences(context != null ? context.getPackageName() : null, 0);
        }
        RegisterCheckRules registerCheckRules = (RegisterCheckRules) d.a(RegisterCheckRules.class, sharedPreferences != null ? sharedPreferences.getString("registerCheckRules", "") : null);
        View viewFindViewById = view.findViewById(2131368270);
        i.e(viewFindViewById, "view.findViewById(R.id.verify_cpf_et)");
        this.l = (SkyEditText) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131367688);
        i.e(viewFindViewById2, "view.findViewById(R.id.t…ssword_check_status_tips)");
        this.m = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(2131368267);
        i.e(viewFindViewById3, "view.findViewById(R.id.verification_action_text)");
        this.o = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(2131365367);
        i.e(viewFindViewById4, "view.findViewById(R.id.pb_register_progressbar)");
        this.p = (ProgressBar) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(2131364920);
        i.e(viewFindViewById5, "view.findViewById(R.id.loading_tv)");
        this.q = (TextView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(2131366894);
        i.e(viewFindViewById6, "view.findViewById(R.id.top_bar_back_btn_v2)");
        this.k = (LinearLayout) viewFindViewById6;
        view.findViewById(2131366900);
        SkyEditText skyEditText = this.l;
        if (skyEditText == null) {
            i.o("verify_cpf_et");
            throw null;
        }
        String string = getResources().getString(2131886361);
        i.e(string, "resources.getString(R.string.Verify_CPF)");
        skyEditText.setHint(string);
        SkyEditText skyEditText2 = this.l;
        if (skyEditText2 == null) {
            i.o("verify_cpf_et");
            throw null;
        }
        skyEditText2.setInputType(3);
        View viewFindViewById7 = view.findViewById(2131365932);
        i.e(viewFindViewById7, "view.findViewById(R.id.rl_create_account_action)");
        this.n = (RelativeLayout) viewFindViewById7;
        view.setOnClickListener(new com.aliexpress.android.tracking.ui.dialog.a(this, 1));
        e3();
        SkyEditText skyEditText3 = this.l;
        if (skyEditText3 == null) {
            i.o("verify_cpf_et");
            throw null;
        }
        skyEditText3.setInputListener(new b());
        LinearLayout linearLayout = this.k;
        if (linearLayout == null) {
            i.o("mBackBtnUs");
            throw null;
        }
        linearLayout.setOnClickListener(new h(this, 6));
        RelativeLayout relativeLayout = this.n;
        if (relativeLayout == null) {
            i.o("rl_create_account_action");
            throw null;
        }
        relativeLayout.setOnClickListener(new com.alibaba.aliexpress.android.search.core.loadmore.a(this, 6));
        if (registerCheckRules != null) {
            SkyEditText skyEditText4 = this.l;
            if (skyEditText4 == null) {
                i.o("verify_cpf_et");
                throw null;
            }
            EditText editText = skyEditText4.getEditText();
            RegisterCheckRules.ReturnObject returnObject = registerCheckRules.getReturnObject();
            List<? extends RegisterCheckRules.ShowRules> showRules = returnObject != null ? returnObject.getShowRules() : null;
            i.f(editText, "editText");
            z zVar = new z();
            zVar.c = "";
            zVar.a = editText;
            zVar.b = showRules;
            editText.removeTextChangedListener(zVar);
            editText.addTextChangedListener(zVar);
        }
        this.t = (ImageView) view.findViewById(2131362287);
        this.u = (TextView) view.findViewById(2131362289);
        this.v = (LinearLayout) view.findViewById(2131362288);
        if ("KR".equals(tg0.e.q().g())) {
            TextView textView = this.u;
            if (textView != null) {
                textView.setTextColor(getResources().getColor(2131101002));
            }
            ImageView imageView = this.t;
            if (imageView != null) {
                imageView.setImageDrawable(getResources().getDrawable(2131234048));
            }
            LinearLayout linearLayout2 = this.v;
            if (linearLayout2 != null) {
                linearLayout2.setBackgroundColor(getResources().getColor(2131101003));
            }
        }
        x.c(view);
    }
}
