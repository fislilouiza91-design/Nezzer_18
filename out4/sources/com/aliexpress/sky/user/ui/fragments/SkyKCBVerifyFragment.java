package com.aliexpress.sky.user.ui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.module.service.IAdcService;
import com.aliexpress.module.home.debug.k;
import com.aliexpress.sky.user.util.c0;
import com.aliexpress.sky.user.util.x;
import com.aliexpress.sky.user.widgets.web.SkyWebViewToOtherAppFragment;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import dm.j;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ug0.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/sky/user/ui/fragments/SkyKCBVerifyFragment;", "Lcom/aliexpress/sky/user/ui/fragments/SkyBaseTrackFragment;", "<init>", "()V", "a", "SkyUser_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SkyKCBVerifyFragment extends SkyBaseTrackFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a j = new a();

    @Nullable
    public static SkyKCBVerifyFragment k;
    public LinearLayout h;

    @NotNull
    public final String i = "https://www.aliexpress.com/p/kcb-verify/index.html?_addShare=no";

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final SkyKCBVerifyFragment a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "43337576")) {
                return (SkyKCBVerifyFragment) iSurgeon.surgeon$dispatch("43337576", new Object[]{this});
            }
            if (SkyKCBVerifyFragment.k == null) {
                SkyKCBVerifyFragment.k = new SkyKCBVerifyFragment();
            }
            SkyKCBVerifyFragment skyKCBVerifyFragment = SkyKCBVerifyFragment.k;
            i.d(skyKCBVerifyFragment, "null cannot be cast to non-null type com.aliexpress.sky.user.ui.fragments.SkyKCBVerifyFragment");
            return skyKCBVerifyFragment;
        }
    }

    public static void O2(SkyKCBVerifyFragment skyKCBVerifyFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-373424668")) {
            iSurgeon.surgeon$dispatch("-373424668", new Object[]{skyKCBVerifyFragment, view});
        } else {
            skyKCBVerifyFragment.getHostActivity().onBackPressed();
        }
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1516447697") ? (String) iSurgeon.surgeon$dispatch("-1516447697", new Object[]{this}) : "KRKCB";
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-613163767") ? (String) iSurgeon.surgeon$dispatch("-613163767", new Object[]{this}) : "kcb";
    }

    @Override // s61.e
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1649467351")) {
            return (View) iSurgeon.surgeon$dispatch("-1649467351", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        i.f(layoutInflater, "inflater");
        return layoutInflater.inflate(2131560791, (ViewGroup) null);
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        Object obj;
        Fragment skyWebViewToOtherAppFragment;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1653094764")) {
            iSurgeon.surgeon$dispatch("-1653094764", new Object[]{this, view, bundle});
            return;
        }
        i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
        super.onViewCreated(view, bundle);
        c0.g(getPage(), "AEMember_KR_KCB_Exp", ke.i.j(this, getSPM_B(), "kcbexp", ""), new HashMap());
        View viewFindViewById = view.findViewById(2131366892);
        i.e(viewFindViewById, "view.findViewById(R.id.top_bar_back_btn)");
        this.h = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131368543);
        i.e(viewFindViewById2, "view.findViewById(R.id.web_container)");
        LinearLayout linearLayout = this.h;
        if (linearLayout == null) {
            i.o("top_bar_back_btn");
            throw null;
        }
        linearLayout.setOnClickListener(new k(this, 3));
        try {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                int iB = oi.d.b(activity);
                View viewFindViewById3 = view.findViewById(2131366891);
                if (viewFindViewById3 != null) {
                    ViewGroup.LayoutParams layoutParams = viewFindViewById3.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = m.c(activity, 44.0f) + iB;
                    }
                    viewFindViewById3.setPadding(0, iB, 0, 0);
                }
            }
            x.c(view);
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            j.a("SkyKCBVerifyFragment_edgeToEdge_error", th2);
        }
        IAdcService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IAdcService.class);
        boolean config = serviceInstance != null ? serviceInstance.getConfig("kcb_verify_use_adc", true) : false;
        String str = this.i;
        if (config) {
            skyWebViewToOtherAppFragment = serviceInstance != null ? serviceInstance.getFragment(str, (JSONObject) null) : null;
            Objects.toString(skyWebViewToOtherAppFragment);
            if (skyWebViewToOtherAppFragment == null) {
                skyWebViewToOtherAppFragment = new SkyWebViewToOtherAppFragment();
                skyWebViewToOtherAppFragment.N2(str);
            }
        } else {
            skyWebViewToOtherAppFragment = new SkyWebViewToOtherAppFragment();
            skyWebViewToOtherAppFragment.N2(str);
        }
        try {
            FragmentManager childFragmentManager = getChildFragmentManager();
            childFragmentManager.getClass();
            androidx.fragment.app.b bVar = new androidx.fragment.app.b(childFragmentManager);
            bVar.j(2131368543, skyWebViewToOtherAppFragment, (String) null);
            bVar.o(true);
        } catch (Exception e) {
            if (e.getMessage() != null) {
                j.a("SkyKCBVerifyFragment_onViewCreated_error", e);
            }
        }
    }
}
