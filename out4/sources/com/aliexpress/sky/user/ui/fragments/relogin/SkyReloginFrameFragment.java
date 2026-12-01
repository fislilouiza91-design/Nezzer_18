package com.aliexpress.sky.user.ui.fragments.relogin;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.t;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.b;
import com.alibaba.aliexpress.android.search.core.pop.feedback.m;
import com.alibaba.global.payment.ui.widgets.s;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.auth.user.pojo.ReloginConfig;
import com.alibaba.sky.auth.user.pojo.inputparams.SMSCodeVerificationParam;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.manager.SkyConfigManager;
import com.aliexpress.sky.user.ui.SkyShellActivity;
import com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment;
import com.aliexpress.sky.user.ui.fragments.base.SkySnsFragment;
import com.aliexpress.sky.user.ui.fragments.login.SkySMSLoginVerifyFragment;
import com.aliexpress.sky.user.util.b0;
import com.aliexpress.sky.user.util.c0;
import com.aliexpress.sky.user.util.x;
import com.aliexpress.sky.user.widgets.SkyFakeActionBar;
import oi.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SkyReloginFrameFragment extends SkyBaseTrackFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public SkyReloginSnsFragment h;
    public SkyShellActivity i;
    public TextView j;
    public ReloginConfig k;
    public LinearLayout l;
    public SkyFakeActionBar m;
    public int n = 0;

    public interface a extends u61.a {
        void onSwitchToLogin();
    }

    public static SkyReloginFrameFragment O2(Bundle bundle, SkyShellActivity skyShellActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1710013328")) {
            return (SkyReloginFrameFragment) iSurgeon.surgeon$dispatch("-1710013328", new Object[]{bundle, skyShellActivity});
        }
        SkyReloginFrameFragment skyReloginFrameFragment = new SkyReloginFrameFragment();
        skyReloginFrameFragment.setArguments(bundle);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "390551114")) {
            iSurgeon2.surgeon$dispatch("390551114", new Object[]{skyReloginFrameFragment, skyShellActivity});
            return skyReloginFrameFragment;
        }
        skyReloginFrameFragment.i = skyShellActivity;
        return skyReloginFrameFragment;
    }

    public final void P2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1094997101")) {
            iSurgeon.surgeon$dispatch("1094997101", new Object[]{this});
        } else {
            getChildFragmentManager().Q();
        }
    }

    public final void Q2(SMSCodeVerificationParam sMSCodeVerificationParam) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1274754163")) {
            iSurgeon.surgeon$dispatch("-1274754163", new Object[]{this, sMSCodeVerificationParam});
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable("phoneVerifyCodeParamsKey", sMSCodeVerificationParam);
        SkySMSLoginVerifyFragment skySMSLoginVerifyFragmentR2 = SkySMSLoginVerifyFragment.R2(bundle, this);
        if (isAdded()) {
            b0.a(getChildFragmentManager(), "ReloginSMSCodeReqFragment", skySMSLoginVerifyFragmentR2, 2131362917, "SkySMSLoginVerifyFragment", "codeVerify");
        }
    }

    public final void R2(LoginInfo loginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-311402238")) {
            iSurgeon.surgeon$dispatch("-311402238", new Object[]{this, loginInfo});
            return;
        }
        SkyShellActivity skyShellActivity = this.i;
        if (skyShellActivity != null) {
            skyShellActivity.onLoginFragmentAliLoginSuccess(loginInfo, "mobile");
        }
    }

    public final void S2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1276951508")) {
            iSurgeon.surgeon$dispatch("-1276951508", new Object[]{this});
            return;
        }
        SkyShellActivity skyShellActivity = this.i;
        if (skyShellActivity != null) {
            skyShellActivity.onSwitchToLogin();
        }
    }

    public final void T2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1068024968")) {
            iSurgeon.surgeon$dispatch("-1068024968", new Object[]{this});
            return;
        }
        ReloginConfig reloginConfig = this.k;
        if (reloginConfig == null || reloginConfig.loginType != 1 || !SkyConfigManager.l().u()) {
            this.j.setVisibility(8);
        } else {
            this.j.setVisibility(0);
            this.j.setOnClickListener(new m(this, 7));
        }
    }

    public final void U2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2065238943")) {
            iSurgeon.surgeon$dispatch("-2065238943", new Object[]{this, str});
            return;
        }
        SkyShellActivity skyShellActivity = this.i;
        if (skyShellActivity != null) {
            skyShellActivity.onLoginFragmentRegisterBtnClick();
        }
    }

    public final void V2(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "142852264")) {
            iSurgeon.surgeon$dispatch("142852264", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        this.k.loginType = i;
        T2();
        FragmentManager childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        b bVar = new b(childFragmentManager);
        Bundle bundle = new Bundle();
        bundle.putSerializable("relogin_key", this.k);
        if (i != 0 && i != 1) {
            if (i == 2) {
                SkyReloginSMSCodeReqFragment skyReloginSMSCodeReqFragmentQ2 = (SkyReloginSMSCodeReqFragment) childFragmentManager.B("ReloginSMSCodeReqFragment");
                if (skyReloginSMSCodeReqFragmentQ2 == null) {
                    skyReloginSMSCodeReqFragmentQ2 = SkyReloginSMSCodeReqFragment.Q2(bundle, this);
                }
                bVar.j(2131362917, skyReloginSMSCodeReqFragmentQ2, "ReloginSMSCodeReqFragment");
                bVar.p();
                return;
            }
            if (i == 3) {
                SkyReloginSnsFragment skyReloginSnsFragmentP2 = (SkyReloginSnsFragment) childFragmentManager.B("ReloginSnsFragment");
                if (skyReloginSnsFragmentP2 == null) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    skyReloginSnsFragmentP2 = SkyReloginSnsFragment.P2(bundle, InstrumentAPI.support(iSurgeon2, "-1845240514") ? (tl.b) iSurgeon2.surgeon$dispatch("-1845240514", new Object[]{this}) : new com.aliexpress.sky.user.ui.fragments.relogin.a(this));
                }
                this.h = skyReloginSnsFragmentP2;
                bVar.j(2131362917, skyReloginSnsFragmentP2, "ReloginSnsFragment");
                bVar.p();
                if (TextUtils.isEmpty(this.k.snsType)) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-1956154483")) {
                        iSurgeon3.surgeon$dispatch("-1956154483", new Object[]{this});
                        return;
                    }
                    FragmentManager childFragmentManager2 = getChildFragmentManager();
                    b bVarA = t.a(childFragmentManager2, childFragmentManager2);
                    if (((SkySnsFragment) childFragmentManager2.B("SnsFragment")) == null) {
                        String page = getPage();
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        bVarA.j(2131362920, SkySnsFragment.R2(page, InstrumentAPI.support(iSurgeon4, "-1845240514") ? (tl.b) iSurgeon4.surgeon$dispatch("-1845240514", new Object[]{this}) : new com.aliexpress.sky.user.ui.fragments.relogin.a(this)), "SnsFragment");
                        bVarA.o(true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i != 4) {
                SkyReloginPassFragment skyReloginPassFragmentD3 = (SkyReloginPassFragment) childFragmentManager.B("ReloginPassFragment");
                if (skyReloginPassFragmentD3 == null) {
                    skyReloginPassFragmentD3 = SkyReloginPassFragment.d3(bundle, this.i);
                }
                bVar.j(2131362917, skyReloginPassFragmentD3, "ReloginPassFragment");
                bVar.p();
                return;
            }
        }
        SkyReloginPassFragment skyReloginPassFragmentD4 = (SkyReloginPassFragment) childFragmentManager.B("ReloginPassFragment");
        if (skyReloginPassFragmentD4 == null) {
            skyReloginPassFragmentD4 = SkyReloginPassFragment.d3(bundle, this.i);
        }
        bVar.j(2131362917, skyReloginPassFragmentD4, "ReloginPassFragment");
        bVar.p();
    }

    public final void W2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1964633873")) {
            iSurgeon.surgeon$dispatch("-1964633873", new Object[]{this});
        } else {
            getChildFragmentManager().P();
            V2(1);
        }
    }

    public final void X2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-970210183")) {
            iSurgeon.surgeon$dispatch("-970210183", new Object[]{this});
        } else {
            getChildFragmentManager().P();
            V2(1);
        }
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-361526515") ? (String) iSurgeon.surgeon$dispatch("-361526515", new Object[]{this}) : "Relogin";
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "829654507") ? (String) iSurgeon.surgeon$dispatch("829654507", new Object[]{this}) : "relogin";
    }

    @Override // s61.e
    public final void onActivityCreated(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1168936970")) {
            iSurgeon.surgeon$dispatch("-1168936970", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        if (this.k == null) {
            c0.f("RELOGIN_EMPTY_ACCOUNT", null);
            ReloginConfig reloginConfig = new ReloginConfig();
            this.k = reloginConfig;
            reloginConfig.loginType = 0;
        }
        T2();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-125594233")) {
            iSurgeon2.surgeon$dispatch("-125594233", new Object[]{this});
        } else if (getActivity() != null && this.i != null) {
            this.m.setTitle(2131891103);
            this.m.setVisibility(0);
            if (this.n == 0) {
                this.m.setIcon(2131234241);
                this.m.setUpClickListener(new com.aliexpress.sky.user.ui.newloginandregister.view.a(this));
            } else {
                this.m.setIcon(2131234236);
                this.m.setUpClickListener(new SkyFakeActionBar.c() { // from class: v61.a
                    @Override // com.aliexpress.sky.user.widgets.SkyFakeActionBar.c
                    public final void a() {
                        SkyShellActivity skyShellActivity = this.a.i;
                        if (skyShellActivity != null) {
                            skyShellActivity.onLoginFragmentBackBtnClick();
                        }
                    }
                });
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1680155912")) {
            iSurgeon3.surgeon$dispatch("-1680155912", new Object[]{this});
        } else {
            LinearLayout linearLayout = this.l;
            if (linearLayout != null) {
                ((TextView) linearLayout.findViewById(2131368075)).setOnClickListener(new s(this, 7));
            }
        }
        V2(this.k.loginType);
    }

    public final void onActivityResult(int i, int i2, Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1403734244")) {
            iSurgeon.surgeon$dispatch("1403734244", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), intent});
            return;
        }
        super.onActivityResult(i, i2, intent);
        Fragment fragmentB = getChildFragmentManager().B("ReloginPassFragment");
        if (fragmentB != null && fragmentB.isVisible() && fragmentB.isAdded()) {
            fragmentB.onActivityResult(i, i2, intent);
        }
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment, com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment, s61.e
    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-37530403")) {
            iSurgeon.surgeon$dispatch("-37530403", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        ReloginConfig reloginConfigI = (arguments == null || !(arguments.getSerializable("relogin_key") instanceof ReloginConfig)) ? null : (ReloginConfig) arguments.getSerializable("relogin_key");
        if (reloginConfigI == null) {
            reloginConfigI = ql.a.e().i();
        }
        this.k = reloginConfigI;
        if (getActivity().getSupportFragmentManager().D() <= 0) {
            this.n = 0;
        } else {
            this.n = 1;
        }
    }

    @Override // s61.e
    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1496676729")) {
            return (View) iSurgeon.surgeon$dispatch("-1496676729", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        super.onCreateView(layoutInflater, viewGroup, bundle);
        return layoutInflater.inflate(2131560779, (ViewGroup) null);
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1242350689")) {
            iSurgeon.surgeon$dispatch("1242350689", new Object[]{this});
            return;
        }
        super.onPause();
        if (getActivity() != null) {
            x.i(getActivity(), true);
        }
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1505952198")) {
            iSurgeon.surgeon$dispatch("1505952198", new Object[]{this});
            return;
        }
        super.onResume();
        if (getActivity() != null) {
            x.i(getActivity(), false);
        }
    }

    public final void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "793131254")) {
            iSurgeon.surgeon$dispatch("793131254", new Object[]{this, view, bundle});
            return;
        }
        super.onViewCreated(view, bundle);
        SkyFakeActionBar skyFakeActionBar = (SkyFakeActionBar) view.findViewById(2131363351);
        this.m = skyFakeActionBar;
        if (skyFakeActionBar != null && getActivity() != null) {
            int iB = d.b(getActivity());
            SkyFakeActionBar skyFakeActionBar2 = this.m;
            skyFakeActionBar2.setPadding(skyFakeActionBar2.getPaddingLeft(), iB, this.m.getPaddingRight(), this.m.getPaddingBottom());
            this.m.setBackgroundColor(ContextCompat.b(getActivity(), 2131101048));
        }
        this.j = (TextView) view.findViewById(2131368035);
        this.l = (LinearLayout) view.findViewById(2131366422);
        View viewFindViewById = view.findViewById(2131364806);
        if (viewFindViewById != null) {
            x.c(viewFindViewById);
        }
    }
}
