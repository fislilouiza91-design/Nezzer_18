package com.aliexpress.sky.user.ui.passkey;

import aa0.b0;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.k;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.ui.widgets.d1;
import com.alibaba.sky.auth.user.pojo.LoginConfigs;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.cart.widget.p;
import com.aliexpress.service.utils.x;
import com.aliexpress.sky.user.manager.SkyConfigManager;
import com.aliexpress.sky.user.manager.c0;
import com.aliexpress.sky.user.manager.z;
import com.aliexpress.sky.user.pojo.CountryInfo;
import com.aliexpress.sky.user.ui.fragments.SkyLoginRegisterGuideBaseFragment;
import com.aliexpress.sky.user.ui.fragments.SkyLoginRegisterGuideFragmentV3;
import com.aliexpress.sky.user.util.DefaultSnsContextProvider;
import com.aliexpress.sky.user.widgets.SkyRegisterCountryCodeViewV2;
import com.aliexpress.sky.user.widgets.SkySnsGuideView;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.taobao.agoo.control.data.RegisterDO;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import dm.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.s;
import kotlin.text.w;
import o61.h0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q61.f;
import q61.g;
import ug0.m;
import z0.c;
import z0.d;
import z61.h;
import z61.i;
import z61.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/sky/user/ui/passkey/SkyPasskeyCreateAccountFragment;", "Lcom/aliexpress/sky/user/ui/fragments/SkyLoginRegisterGuideBaseFragment;", "<init>", "()V", "a", "SkyUser_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSkyPasskeyCreateAccountFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SkyPasskeyCreateAccountFragment.kt\ncom/aliexpress/sky/user/ui/passkey/SkyPasskeyCreateAccountFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,882:1\n1864#2,3:883\n1#3:886\n*S KotlinDebug\n*F\n+ 1 SkyPasskeyCreateAccountFragment.kt\ncom/aliexpress/sky/user/ui/passkey/SkyPasskeyCreateAccountFragment\n*L\n567#1:883,3\n*E\n"})
public final class SkyPasskeyCreateAccountFragment extends SkyLoginRegisterGuideBaseFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public LinearLayout A;

    @Nullable
    public TextView B;

    @Nullable
    public TextView C;

    @Nullable
    public LinearLayout D;

    @Nullable
    public TextView E;

    @Nullable
    public SkyRegisterCountryCodeViewV2 F;

    @Nullable
    public TextView G;

    @Nullable
    public LinearLayout H;

    @Nullable
    public SkySnsGuideView I;

    @Nullable
    public SkySnsGuideView J;

    @Nullable
    public SkySnsGuideView K;

    @Nullable
    public LinearLayout L;

    @Nullable
    public LinearLayout M;

    @Nullable
    public LinearLayout N;

    @Nullable
    public CardView O;

    @Nullable
    public com.aliexpress.sky.user.ui.passkey.a Q;

    @Nullable
    public com.aliexpress.sky.user.ui.passkey.a.InterfaceC0008a m;

    @Nullable
    public i n;

    @Nullable
    public h o;
    public boolean q;

    @Nullable
    public a r;

    @Nullable
    public FrameLayout s;

    @Nullable
    public AppCompatTextView t;

    @Nullable
    public AppCompatTextView u;

    @Nullable
    public FrameLayout v;

    @Nullable
    public RelativeLayout w;

    @Nullable
    public RemoteImageView x;

    @Nullable
    public ImageView y;

    @Nullable
    public TextView z;

    @NotNull
    public final String k = "SkyPasskeyCreateAccountFragment";
    public final int l = 1002;

    @NotNull
    public String p = "";

    @NotNull
    public String P = "";

    @NotNull
    public final b R = new b();

    @NotNull
    public final d1 S = new d1(this, 4);

    public final class a implements z0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public static void a(SkyPasskeyCreateAccountFragment skyPasskeyCreateAccountFragment, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1986691392")) {
                iSurgeon.surgeon$dispatch("1986691392", new Object[]{str, skyPasskeyCreateAccountFragment});
            } else {
                if (TextUtils.isEmpty(str) || !w.u(str, "AEMemberTermAndConditionsWebVCUserConfirmed", false)) {
                    return;
                }
                d.c().f(skyPasskeyCreateAccountFragment.r);
                SkyPasskeyCreateAccountFragment.b3(skyPasskeyCreateAccountFragment, str);
            }
        }

        @Nullable
        public final c onEvent(int i, @NotNull z0.a aVar, @NotNull Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1433870155")) {
                return (c) iSurgeon.surgeon$dispatch("-1433870155", new Object[]{this, Integer.valueOf(i), aVar, objArr});
            }
            if (i != 3005) {
                return null;
            }
            Object obj = objArr[0];
            if (!(obj instanceof String)) {
                return null;
            }
            kotlin.jvm.internal.i.d(obj, "null cannot be cast to non-null type kotlin.String");
            SkyPasskeyCreateAccountFragment skyPasskeyCreateAccountFragment = SkyPasskeyCreateAccountFragment.this;
            skyPasskeyCreateAccountFragment.a.post(new com.aliexpress.adc.ssr.chunk.c(2, (String) obj, skyPasskeyCreateAccountFragment));
            return null;
        }
    }

    public static final class b implements SkySnsGuideView.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // com.aliexpress.sky.user.widgets.SkySnsGuideView.a
        public final void a(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1638843995")) {
                iSurgeon.surgeon$dispatch("-1638843995", new Object[]{this, str});
                return;
            }
            kotlin.jvm.internal.i.f(str, "snsAuthType");
            SkyPasskeyCreateAccountFragment skyPasskeyCreateAccountFragment = SkyPasskeyCreateAccountFragment.this;
            skyPasskeyCreateAccountFragment.q = true;
            d.c().f(skyPasskeyCreateAccountFragment.r);
            skyPasskeyCreateAccountFragment.p = str;
            HashMap mapB = k.b("SnsType", str);
            g gVarF = c0.g().f();
            if (gVarF != null) {
                gVarF.l(skyPasskeyCreateAccountFragment.getPage(), mapB);
            }
            r61.b.p(str, skyPasskeyCreateAccountFragment.getPage());
            r61.b.q(str, skyPasskeyCreateAccountFragment.getPage());
            r61.b.f(skyPasskeyCreateAccountFragment, skyPasskeyCreateAccountFragment.getPage(), skyPasskeyCreateAccountFragment.getSPM_B(), str);
            FragmentActivity activity = skyPasskeyCreateAccountFragment.getActivity();
            if (activity == null || skyPasskeyCreateAccountFragment.i3()) {
                return;
            }
            skyPasskeyCreateAccountFragment.k3(activity, str);
        }
    }

    public static void T2(SkyPasskeyCreateAccountFragment skyPasskeyCreateAccountFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-67615877")) {
            iSurgeon.surgeon$dispatch("-67615877", new Object[]{skyPasskeyCreateAccountFragment, view});
        } else {
            skyPasskeyCreateAccountFragment.j3();
        }
    }

    public static void U2(SkyPasskeyCreateAccountFragment skyPasskeyCreateAccountFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1539102615")) {
            iSurgeon.surgeon$dispatch("1539102615", new Object[]{skyPasskeyCreateAccountFragment, view});
        } else {
            skyPasskeyCreateAccountFragment.j3();
        }
    }

    public static void V2(SkyPasskeyCreateAccountFragment skyPasskeyCreateAccountFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1037906884")) {
            iSurgeon.surgeon$dispatch("-1037906884", new Object[]{skyPasskeyCreateAccountFragment, view});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-932745562")) {
            iSurgeon2.surgeon$dispatch("-932745562", new Object[]{skyPasskeyCreateAccountFragment});
            return;
        }
        d.c().f(skyPasskeyCreateAccountFragment.r);
        r61.b.d(skyPasskeyCreateAccountFragment, skyPasskeyCreateAccountFragment.getPage(), skyPasskeyCreateAccountFragment.getSPM_B());
        SkyLoginRegisterGuideFragmentV3.b bVarQ2 = skyPasskeyCreateAccountFragment.Q2();
        if (bVarQ2 != null) {
            bVarQ2.onLoginRegisterGuideRegisterBtnClick();
        }
    }

    public static void W2(SkyPasskeyCreateAccountFragment skyPasskeyCreateAccountFragment, View view) {
        LinearLayout linearLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1063583376")) {
            iSurgeon.surgeon$dispatch("-1063583376", new Object[]{skyPasskeyCreateAccountFragment, view});
            return;
        }
        HashMap map = new HashMap();
        String selectedCountryCode = skyPasskeyCreateAccountFragment.getSelectedCountryCode();
        kotlin.jvm.internal.i.e(selectedCountryCode, "selectedCountryCode");
        map.put("countryIn", selectedCountryCode);
        String page = skyPasskeyCreateAccountFragment.getPage();
        if (page != null) {
            r61.b.g(skyPasskeyCreateAccountFragment, page, skyPasskeyCreateAccountFragment.getSPM_B(), skyPasskeyCreateAccountFragment.getSelectedCountryCode());
        }
        f fVarE = c0.g().e();
        if (fVarE != null) {
            String selectedCountryCode2 = skyPasskeyCreateAccountFragment.getSelectedCountryCode();
            kotlin.jvm.internal.i.e(selectedCountryCode2, "selectedCountryCode");
            fVarE.d(skyPasskeyCreateAccountFragment, skyPasskeyCreateAccountFragment.l, selectedCountryCode2);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "611181721")) {
                iSurgeon2.surgeon$dispatch("611181721", new Object[]{skyPasskeyCreateAccountFragment});
            } else {
                if (Build.VERSION.SDK_INT < 23 || (linearLayout = skyPasskeyCreateAccountFragment.L) == null) {
                    return;
                }
                p.b(linearLayout, new ColorDrawable(Color.parseColor("#66000000")));
            }
        }
    }

    public static void X2(SkyPasskeyCreateAccountFragment skyPasskeyCreateAccountFragment, LoginConfigs loginConfigs) {
        LoginConfigs.NewbieBenefits newbieBenefits;
        LoginConfigs.NewbieBenefits newbieBenefits2;
        LoginConfigs.NewbieBenefits newbieBenefits3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-104331666")) {
            iSurgeon.surgeon$dispatch("-104331666", new Object[]{skyPasskeyCreateAccountFragment, loginConfigs});
            return;
        }
        kotlin.jvm.internal.i.f(skyPasskeyCreateAccountFragment, "this$0");
        if (skyPasskeyCreateAccountFragment.isAdded() && skyPasskeyCreateAccountFragment.isAlive()) {
            RelativeLayout relativeLayout = skyPasskeyCreateAccountFragment.w;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            String houyiTrack = null;
            if (TextUtils.isEmpty((loginConfigs == null || (newbieBenefits3 = loginConfigs.newbieBenefits) == null) ? null : newbieBenefits3.getHeaderImage())) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-845601362")) {
                    iSurgeon2.surgeon$dispatch("-845601362", new Object[]{skyPasskeyCreateAccountFragment});
                    return;
                }
                FrameLayout frameLayout = skyPasskeyCreateAccountFragment.v;
                if (frameLayout != null) {
                    frameLayout.setVisibility(8);
                }
                FrameLayout frameLayout2 = skyPasskeyCreateAccountFragment.s;
                if (frameLayout2 == null) {
                    return;
                }
                frameLayout2.setVisibility(0);
                return;
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1349781802")) {
                iSurgeon3.surgeon$dispatch("-1349781802", new Object[]{skyPasskeyCreateAccountFragment, loginConfigs});
                return;
            }
            FrameLayout frameLayout3 = skyPasskeyCreateAccountFragment.v;
            if (frameLayout3 != null) {
                frameLayout3.setVisibility(0);
            }
            FrameLayout frameLayout4 = skyPasskeyCreateAccountFragment.s;
            if (frameLayout4 != null) {
                frameLayout4.setVisibility(8);
            }
            try {
                CardView cardView = skyPasskeyCreateAccountFragment.O;
                ViewGroup.LayoutParams layoutParams = cardView != null ? cardView.getLayoutParams() : null;
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    if (skyPasskeyCreateAccountFragment.isAdded() && skyPasskeyCreateAccountFragment.isAlive()) {
                        marginLayoutParams.topMargin = -m.c(com.aidc.immortal.a.a, 20.0f);
                        CardView cardView2 = skyPasskeyCreateAccountFragment.O;
                        if (cardView2 != null) {
                            cardView2.requestLayout();
                        }
                    }
                    return;
                }
            } catch (Exception e) {
                j.a("initFullScreenUI", e);
            }
            te.g gVarN = te.g.n();
            z61.j jVar = new z61.j(skyPasskeyCreateAccountFragment, skyPasskeyCreateAccountFragment.getContext());
            RequestParams requestParamsP = RequestParams.p();
            String headerImage = (loginConfigs == null || (newbieBenefits2 = loginConfigs.newbieBenefits) == null) ? null : newbieBenefits2.getHeaderImage();
            if (headerImage == null) {
                headerImage = "";
            }
            gVarN.q(jVar, requestParamsP.O0(headerImage).e(true));
            String strJ = ke.i.j(skyPasskeyCreateAccountFragment, "Login_Register", "newUserBenefits", "");
            HashMap map = new HashMap();
            if (loginConfigs != null && (newbieBenefits = loginConfigs.newbieBenefits) != null) {
                houyiTrack = newbieBenefits.getHouyiTrack();
            }
            map.put("houyiTrack", houyiTrack != null ? houyiTrack : "");
            com.aliexpress.sky.user.util.c0.g(skyPasskeyCreateAccountFragment.getPage(), "Event_EmbededCell_Exposure", strJ, map);
        }
    }

    public static void Y2(SkyPasskeyCreateAccountFragment skyPasskeyCreateAccountFragment, View view) {
        com.aliexpress.sky.user.ui.passkey.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2008197891")) {
            iSurgeon.surgeon$dispatch("-2008197891", new Object[]{skyPasskeyCreateAccountFragment, view});
            return;
        }
        com.aliexpress.sky.user.util.c0.o(skyPasskeyCreateAccountFragment.getPage(), "passkey_register_button_clk", null);
        skyPasskeyCreateAccountFragment.q = false;
        if (skyPasskeyCreateAccountFragment.i3() || (aVar = skyPasskeyCreateAccountFragment.Q) == null) {
            return;
        }
        aVar.h();
    }

    public static final void Z2(SkyPasskeyCreateAccountFragment skyPasskeyCreateAccountFragment, LoginConfigs loginConfigs) {
        LoginConfigs.NewbieBenefits newbieBenefits;
        LoginConfigs.CustomFields customFields;
        LoginConfigs.NewbieBenefits newbieBenefits2;
        LoginConfigs.CustomFields customFields2;
        String aheVersion;
        LoginConfigs.NewbieBenefits newbieBenefits3;
        LoginConfigs.CustomFields customFields3;
        skyPasskeyCreateAccountFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2018103403")) {
            iSurgeon.surgeon$dispatch("-2018103403", new Object[]{skyPasskeyCreateAccountFragment, loginConfigs});
            return;
        }
        try {
            FrameLayout frameLayout = skyPasskeyCreateAccountFragment.v;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            FrameLayout frameLayout2 = skyPasskeyCreateAccountFragment.s;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
            String aheName = (loginConfigs == null || (newbieBenefits3 = loginConfigs.newbieBenefits) == null || (customFields3 = newbieBenefits3.getCustomFields()) == null) ? null : customFields3.getAheName();
            Long lI = (loginConfigs == null || (newbieBenefits2 = loginConfigs.newbieBenefits) == null || (customFields2 = newbieBenefits2.getCustomFields()) == null || (aheVersion = customFields2.getAheVersion()) == null) ? null : s.i(aheVersion);
            String aheUrl = (loginConfigs == null || (newbieBenefits = loginConfigs.newbieBenefits) == null || (customFields = newbieBenefits.getCustomFields()) == null) ? null : customFields.getAheUrl();
            JSONObject object = JSON.parseObject(JSON.toJSONString(loginConfigs != null ? loginConfigs.newbieBenefits : null));
            if (lI == null) {
                skyPasskeyCreateAccountFragment.h3(loginConfigs);
                return;
            }
            h hVar = new h(skyPasskeyCreateAccountFragment, loginConfigs);
            skyPasskeyCreateAccountFragment.o = hVar;
            String str = aheUrl;
            Long l = lI;
            String str2 = aheName;
            try {
                i iVar = new i(skyPasskeyCreateAccountFragment, loginConfigs, str2, l, str, object);
                skyPasskeyCreateAccountFragment.n = iVar;
                com.aliexpress.sky.user.manager.i.a.d(com.aidc.immortal.a.a, str2, l, str, object, iVar, hVar);
            } catch (Exception e) {
                e = e;
                skyPasskeyCreateAccountFragment = skyPasskeyCreateAccountFragment;
                loginConfigs = loginConfigs;
                skyPasskeyCreateAccountFragment.h3(loginConfigs);
                j.a("initAHEUI", e);
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public static final boolean a3(SkyPasskeyCreateAccountFragment skyPasskeyCreateAccountFragment, LoginConfigs loginConfigs) {
        LoginConfigs.NewbieBenefits newbieBenefits;
        LoginConfigs.CustomFields customFields;
        LoginConfigs.CustomFields customFields2;
        LoginConfigs.CustomFields customFields3;
        skyPasskeyCreateAccountFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "849768865")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("849768865", new Object[]{skyPasskeyCreateAccountFragment, loginConfigs})).booleanValue();
        }
        if (loginConfigs != null && (newbieBenefits = loginConfigs.newbieBenefits) != null && newbieBenefits.getCustomFields() != null) {
            LoginConfigs.NewbieBenefits newbieBenefits2 = loginConfigs.newbieBenefits;
            if (x.f((newbieBenefits2 == null || (customFields3 = newbieBenefits2.getCustomFields()) == null) ? null : customFields3.getAheName())) {
                LoginConfigs.NewbieBenefits newbieBenefits3 = loginConfigs.newbieBenefits;
                if (x.f((newbieBenefits3 == null || (customFields2 = newbieBenefits3.getCustomFields()) == null) ? null : customFields2.getAheVersion())) {
                    LoginConfigs.NewbieBenefits newbieBenefits4 = loginConfigs.newbieBenefits;
                    if (x.f((newbieBenefits4 == null || (customFields = newbieBenefits4.getCustomFields()) == null) ? null : customFields.getAheUrl())) {
                        LoginConfigs.NewbieBenefits newbieBenefits5 = loginConfigs.newbieBenefits;
                        if (x.f(newbieBenefits5 != null ? newbieBenefits5.getHeaderImage() : null)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final void b3(SkyPasskeyCreateAccountFragment skyPasskeyCreateAccountFragment, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "803793717")) {
            iSurgeon.surgeon$dispatch("803793717", new Object[]{skyPasskeyCreateAccountFragment, str});
            return;
        }
        FragmentActivity activity = skyPasskeyCreateAccountFragment.getActivity();
        if (activity != null) {
            if (skyPasskeyCreateAccountFragment.q) {
                skyPasskeyCreateAccountFragment.k3(activity, skyPasskeyCreateAccountFragment.p);
            } else {
                com.aliexpress.sky.user.ui.passkey.a aVar = skyPasskeyCreateAccountFragment.Q;
                if (aVar != null) {
                    aVar.h();
                }
            }
            x61.c.a.b(str);
        }
    }

    public static final void c3(SkyPasskeyCreateAccountFragment skyPasskeyCreateAccountFragment, LoginConfigs loginConfigs) {
        LoginConfigs.ExtendConfig extendConfig;
        skyPasskeyCreateAccountFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "419306412")) {
            iSurgeon.surgeon$dispatch("419306412", new Object[]{skyPasskeyCreateAccountFragment, loginConfigs});
            return;
        }
        if (loginConfigs == null || (extendConfig = loginConfigs.extendConfig) == null) {
            return;
        }
        if (TextUtils.isEmpty(extendConfig.notice)) {
            LinearLayout linearLayout = skyPasskeyCreateAccountFragment.D;
            if (linearLayout == null) {
                return;
            }
            linearLayout.setVisibility(8);
            return;
        }
        LinearLayout linearLayout2 = skyPasskeyCreateAccountFragment.D;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
        TextView textView = skyPasskeyCreateAccountFragment.E;
        if (textView == null) {
            return;
        }
        textView.setText(extendConfig.notice);
    }

    public static final void d3(SkyPasskeyCreateAccountFragment skyPasskeyCreateAccountFragment, String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-922056525")) {
            iSurgeon.surgeon$dispatch("-922056525", new Object[]{skyPasskeyCreateAccountFragment, str, str2, str3});
            return;
        }
        if (str == null || w.E(str) || str3 == null || w.E(str3)) {
            return;
        }
        if (!kotlin.jvm.internal.i.a(str2, "KR") && str.equals("KR")) {
            ke.i.t(skyPasskeyCreateAccountFragment.getPage(), "other_country_change_to_kr", androidx.credentials.d1.c("preCountry", str));
        }
        if (!kotlin.jvm.internal.i.a(str2, "JP") && str.equals("JP")) {
            ke.i.t(skyPasskeyCreateAccountFragment.getPage(), "other_country_change_to_jp", androidx.credentials.d1.c("preCountry", str));
        }
        skyPasskeyCreateAccountFragment.setSelectedCountryCode(str);
        skyPasskeyCreateAccountFragment.l3();
        SkyRegisterCountryCodeViewV2 skyRegisterCountryCodeViewV2 = skyPasskeyCreateAccountFragment.F;
        if (skyRegisterCountryCodeViewV2 != null) {
            skyRegisterCountryCodeViewV2.setCountryInfo(str, str3);
        }
        skyPasskeyCreateAccountFragment.S2(skyPasskeyCreateAccountFragment.G);
        String selectedCountryCode = skyPasskeyCreateAccountFragment.getSelectedCountryCode();
        kotlin.jvm.internal.i.e(selectedCountryCode, "selectedCountryCode");
        HashMap map = new HashMap();
        map.put("countryIn", str2 == null ? "" : str2);
        map.put("countryOut", selectedCountryCode);
        r61.b.c(skyPasskeyCreateAccountFragment.getPage(), str2, selectedCountryCode);
    }

    @Nullable
    public final n61.c e3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-762848878") ? (n61.c) iSurgeon.surgeon$dispatch("-762848878", new Object[]{this}) : this.o;
    }

    @Nullable
    public final n61.b f3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1154222016") ? (n61.b) iSurgeon.surgeon$dispatch("-1154222016", new Object[]{this}) : this.n;
    }

    @NotNull
    public final String g3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1167274367") ? (String) iSurgeon.surgeon$dispatch("-1167274367", new Object[]{this}) : this.k;
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyLoginRegisterGuideBaseFragment, com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "539363390") ? (String) iSurgeon.surgeon$dispatch("539363390", new Object[]{this}) : "passkey_register";
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyLoginRegisterGuideBaseFragment, com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1307529510") ? (String) iSurgeon.surgeon$dispatch("-1307529510", new Object[]{this}) : "passkeyregister";
    }

    public final void h3(LoginConfigs loginConfigs) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1481964251")) {
            iSurgeon.surgeon$dispatch("-1481964251", new Object[]{this, loginConfigs});
        } else if (isAdded() && isAlive()) {
            this.a.post(new nr0.c(this, loginConfigs, 1));
        }
    }

    public final boolean i3() {
        PackageManager packageManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-811621189")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-811621189", new Object[]{this})).booleanValue();
        }
        try {
            q61.b bVarA = c0.g().a();
            String selectedCountryCode = getSelectedCountryCode();
            kotlin.jvm.internal.i.e(selectedCountryCode, "selectedCountryCode");
            String strB = com.aliexpress.sky.user.util.b.b();
            String language = bVarA.m().getLanguage();
            if (!TextUtils.isEmpty(selectedCountryCode) && !TextUtils.isEmpty(strB)) {
                kotlin.jvm.internal.i.e(strB, "orangeCountry");
                if (w.u(strB, selectedCountryCode, false)) {
                    d.c().a(this.r);
                    String str = "https://www.aliexpress.com/p/app-register-terms-conditions/index.html?countryCode=" + selectedCountryCode + "&locale=" + com.aliexpress.sky.user.util.k.a(language);
                    q61.h hVarH = c0.g().h();
                    if (hVarH != null) {
                        hVarH.k(getActivity(), str);
                    } else {
                        Intent intent = new Intent();
                        intent.setAction(CommonConstant.ACTION.HWID_SCHEME_URL);
                        intent.setData(Uri.parse(str));
                        FragmentActivity activity = getActivity();
                        if (((activity == null || (packageManager = activity.getPackageManager()) == null) ? null : intent.resolveActivity(packageManager)) != null) {
                            startActivity(intent);
                        }
                    }
                    return true;
                }
            }
        } catch (Exception e) {
            j.a("NavToAgreement_Error", e);
        }
        return false;
    }

    public final void j3() {
        FragmentManager supportFragmentManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1582399723")) {
            iSurgeon.surgeon$dispatch("1582399723", new Object[]{this});
            return;
        }
        if (R2()) {
            FragmentActivity activity = getActivity();
            if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) {
                return;
            }
            supportFragmentManager.Q();
            return;
        }
        String page = getPage();
        if (page != null) {
            r61.b.e(this, page, getSPM_B());
        }
        SkyLoginRegisterGuideFragmentV3.b bVarQ2 = Q2();
        if (bVarQ2 != null) {
            bVarQ2.onLoginRegisterGuideCloseBtnClick();
        }
    }

    public final void k3(FragmentActivity fragmentActivity, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-646170168")) {
            iSurgeon.surgeon$dispatch("-646170168", new Object[]{this, str, fragmentActivity});
            return;
        }
        q61.k kVarJ = c0.g().j();
        HashMap map = new HashMap();
        if (kotlin.jvm.internal.i.a(str, "instagram") && kVarJ != null && kVarJ.o() != null && kVarJ.o().containsKey("forceShowEnglish")) {
            map.put("forceShowEnglish", (String) kVarJ.o().get("forceShowEnglish"));
        }
        String selectedCountryCode = getSelectedCountryCode();
        kotlin.jvm.internal.i.e(selectedCountryCode, "selectedCountryCode");
        if (!TextUtils.isEmpty(O2())) {
            map.put("invitationCode", O2());
        }
        if (!TextUtils.isEmpty(P2())) {
            map.put("invitationScenario", P2());
        }
        if (!TextUtils.isEmpty(selectedCountryCode)) {
            map.put(com.huawei.hms.support.feature.result.CommonConstant.KEY_COUNTRY_CODE, selectedCountryCode);
        }
        pl.a.h().z(fragmentActivity, str, map, new DefaultSnsContextProvider(getPage()), new l(this, str));
    }

    public final void l3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "750080949")) {
            iSurgeon.surgeon$dispatch("750080949", new Object[]{this});
            return;
        }
        try {
            SkyConfigManager.l().q(false, getSelectedCountryCode(), new z61.m(this));
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyLoginRegisterGuideBaseFragment, com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-650896682")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-650896682", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // s61.e
    public final void onActivityCreated(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1773753433")) {
            iSurgeon.surgeon$dispatch("-1773753433", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        this.Q = new com.aliexpress.sky.user.ui.passkey.a(this, null, this.m);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-308774913")) {
            iSurgeon2.surgeon$dispatch("-308774913", new Object[]{this});
        } else {
            LinearLayout linearLayout = this.M;
            if (linearLayout != null) {
                linearLayout.setOnClickListener(new com.alibaba.aliexpress.android.search.widget.b(this, 6));
            }
            LinearLayout linearLayout2 = this.N;
            if (linearLayout2 != null) {
                linearLayout2.setOnClickListener(new b0(this, 4));
            }
            TextView textView = this.B;
            if (textView != null) {
                textView.setOnClickListener(new com.aliexpress.module.cart.dynamic_island.d(this, 2));
            }
            TextView textView2 = this.C;
            if (textView2 != null) {
                textView2.setOnClickListener(new com.aliexpress.android.order.ui.widget.s(this, 5));
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1782157239")) {
            iSurgeon3.surgeon$dispatch("-1782157239", new Object[]{this});
        } else {
            if (isEnableSelectedCountry()) {
                SkyRegisterCountryCodeViewV2 skyRegisterCountryCodeViewV2 = this.F;
                if (skyRegisterCountryCodeViewV2 != null) {
                    skyRegisterCountryCodeViewV2.setOnCountryClicked(this.S);
                }
                SkyRegisterCountryCodeViewV2 skyRegisterCountryCodeViewV3 = this.F;
                if (skyRegisterCountryCodeViewV3 != null) {
                    String selectedCountryCode = getSelectedCountryCode();
                    kotlin.jvm.internal.i.e(selectedCountryCode, "selectedCountryCode");
                    skyRegisterCountryCodeViewV3.setCountryCode(selectedCountryCode);
                }
                HashMap map = new HashMap();
                String selectedCountryCode2 = getSelectedCountryCode();
                kotlin.jvm.internal.i.e(selectedCountryCode2, "selectedCountryCode");
                map.put("countryIn", selectedCountryCode2);
                com.aliexpress.sky.user.util.c0.h(getPage(), "Country_Selection_Exposure", map);
            } else {
                SkyRegisterCountryCodeViewV2 skyRegisterCountryCodeViewV4 = this.F;
                if (skyRegisterCountryCodeViewV4 != null) {
                    skyRegisterCountryCodeViewV4.setVisibility(8);
                }
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "332927063")) {
                iSurgeon4.surgeon$dispatch("332927063", new Object[]{this});
            } else {
                List<String> listS = SkyConfigManager.l().s(SkyConfigManager.l().o());
                kotlin.jvm.internal.i.e(listS, "getInstance().getValidOn…getInstance().snsConfigs)");
                if (listS.isEmpty()) {
                    LinearLayout linearLayout3 = this.H;
                    if (linearLayout3 != null) {
                        linearLayout3.setVisibility(8);
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.I);
                    arrayList.add(this.J);
                    arrayList.add(this.K);
                    LinearLayout linearLayout4 = this.H;
                    if (linearLayout4 != null) {
                        linearLayout4.setVisibility(0);
                    }
                    int i = 0;
                    for (Object obj : arrayList) {
                        int i2 = i + 1;
                        if (i < 0) {
                            r.l();
                            throw null;
                        }
                        SkySnsGuideView skySnsGuideView = (SkySnsGuideView) obj;
                        if (listS.size() > i) {
                            if (skySnsGuideView != null) {
                                skySnsGuideView.setVisibility(0);
                            }
                            if (skySnsGuideView != null) {
                                String str = listS.get(i);
                                kotlin.jvm.internal.i.e(str, "snsList[index]");
                                skySnsGuideView.setSnsName(str);
                            }
                            if (skySnsGuideView != null) {
                                skySnsGuideView.setSnsClickListener(this.R);
                            }
                        } else if (skySnsGuideView != null) {
                            skySnsGuideView.setVisibility(8);
                        }
                        i = i2;
                    }
                }
            }
            if (com.aliexpress.sky.user.manager.b0.e().b(getSelectedCountryCode())) {
                TextView textView3 = this.B;
                if (textView3 != null) {
                    textView3.setText(com.aidc.immortal.a.a.getString(2131887081));
                }
            } else {
                TextView textView4 = this.B;
                if (textView4 != null) {
                    textView4.setText(com.aidc.immortal.a.a.getString(2131887080));
                }
            }
            S2(this.G);
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "1860579242")) {
            iSurgeon5.surgeon$dispatch("1860579242", new Object[]{this});
        } else if (kotlin.jvm.internal.i.a(getSelectedCountryCode(), "KR")) {
            ImageView imageView = this.y;
            if (imageView != null) {
                imageView.setImageDrawable(getResources().getDrawable(2131234048));
            }
            TextView textView5 = this.z;
            if (textView5 != null) {
                textView5.setTextColor(getResources().getColor(2131101002));
            }
            LinearLayout linearLayout5 = this.A;
            if (linearLayout5 != null) {
                linearLayout5.setBackgroundColor(getResources().getColor(2131101003));
            }
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "726106485")) {
            iSurgeon6.surgeon$dispatch("726106485", new Object[]{this});
        } else {
            int iB = oi.d.b(getActivity());
            FrameLayout frameLayout = this.s;
            ViewGroup.LayoutParams layoutParams = frameLayout != null ? frameLayout.getLayoutParams() : null;
            if (layoutParams != null) {
                layoutParams.height = m.c(getHostActivity(), 77.0f) + iB;
            }
            FrameLayout frameLayout2 = this.s;
            ViewGroup.LayoutParams layoutParams2 = frameLayout2 != null ? frameLayout2.getLayoutParams() : null;
            kotlin.jvm.internal.i.d(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = -1;
            FrameLayout frameLayout3 = this.s;
            if (frameLayout3 != null) {
                frameLayout3.setPadding(0, iB, 0, 0);
            }
            if (com.aliexpress.sky.user.util.b0.i()) {
                AppCompatTextView appCompatTextView = this.t;
                if (appCompatTextView != null) {
                    appCompatTextView.setText(2131888393);
                }
                AppCompatTextView appCompatTextView2 = this.u;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setText(2131888393);
                }
            }
        }
        l3();
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "-1504333287")) {
            iSurgeon7.surgeon$dispatch("-1504333287", new Object[]{this});
            return;
        }
        this.q = false;
        if (z.a.l() == 2 && h0.a.c() && !kotlin.jvm.internal.i.a(getSelectedCountryCode(), "KR")) {
            com.aliexpress.sky.user.util.c0.o(getPage(), "passkey_register_pop_auto", null);
            com.aliexpress.sky.user.ui.passkey.a aVar = this.Q;
            if (aVar != null) {
                aVar.h();
            }
        }
    }

    public final void onActivityResult(int i, int i2, @Nullable Intent intent) {
        LinearLayout linearLayout;
        CountryInfo countryInfoF;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-801817643")) {
            iSurgeon.surgeon$dispatch("-801817643", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), intent});
            return;
        }
        super.onActivityResult(i, i2, intent);
        if (i == this.l) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1774641785")) {
                iSurgeon2.surgeon$dispatch("-1774641785", new Object[]{this});
            } else if (Build.VERSION.SDK_INT >= 23 && (linearLayout = this.L) != null) {
                linearLayout.setForeground(null);
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1916120251")) {
                iSurgeon3.surgeon$dispatch("-1916120251", new Object[]{this, Integer.valueOf(i2), intent});
                return;
            }
            f fVarE = c0.g().e();
            if (fVarE == null || (countryInfoF = fVarE.f(i2, intent)) == null || TextUtils.isEmpty(countryInfoF.countryCode) || TextUtils.isEmpty(getSelectedCountryCode())) {
                return;
            }
            com.aliexpress.sky.user.ui.relocate.a aVar = com.aliexpress.sky.user.ui.relocate.a.a;
            Context context = getContext();
            FragmentManager childFragmentManager = getChildFragmentManager();
            kotlin.jvm.internal.i.e(childFragmentManager, "childFragmentManager");
            String str = countryInfoF.countryCode;
            kotlin.jvm.internal.i.e(str, "countryItem.countryCode");
            aVar.b(context, childFragmentManager, str, new z61.k(this));
        }
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyLoginRegisterGuideBaseFragment
    public final void onAttach(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1044861129")) {
            iSurgeon.surgeon$dispatch("1044861129", new Object[]{this, context});
            return;
        }
        kotlin.jvm.internal.i.f(context, "context");
        super.onAttach(context);
        this.m = context instanceof com.aliexpress.sky.user.ui.passkey.a.InterfaceC0008a ? (com.aliexpress.sky.user.ui.passkey.a.InterfaceC0008a) context : null;
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyLoginRegisterGuideBaseFragment, com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment, com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment, s61.e
    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-877003252")) {
            iSurgeon.surgeon$dispatch("-877003252", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        try {
            Bundle arguments = getArguments();
            String string = arguments != null ? arguments.getString("source") : null;
            if (string == null) {
                string = RegisterDO.JSON_CMD_REGISTER;
            }
            this.P = string;
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                arguments2.getString("isNeedLanding");
            }
            Bundle arguments3 = getArguments();
            String string2 = arguments3 != null ? arguments3.getString("source") : null;
            if (string2 == null) {
                string2 = "";
            }
            this.P = string2;
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("source", this.P);
        com.aliexpress.sky.user.util.c0.h(getPage(), "passkey_register_exp", linkedHashMap);
    }

    @Override // s61.e
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1035365896")) {
            return (View) iSurgeon.surgeon$dispatch("-1035365896", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        this.r = new a();
        View viewInflate = layoutInflater.inflate(2131560777, viewGroup, false);
        this.s = (FrameLayout) viewInflate.findViewById(2131366891);
        this.t = viewInflate.findViewById(2131362286);
        this.u = viewInflate.findViewById(2131363662);
        this.v = (FrameLayout) viewInflate.findViewById(2131366897);
        this.w = (RelativeLayout) viewInflate.findViewById(2131362123);
        this.x = viewInflate.findViewById(2131365568);
        this.y = (ImageView) viewInflate.findViewById(2131362287);
        this.z = (TextView) viewInflate.findViewById(2131362289);
        this.A = (LinearLayout) viewInflate.findViewById(2131362288);
        this.B = (TextView) viewInflate.findViewById(2131367600);
        this.C = (TextView) viewInflate.findViewById(2131367246);
        this.D = (LinearLayout) viewInflate.findViewById(2131365217);
        this.E = (TextView) viewInflate.findViewById(2131365218);
        this.F = (SkyRegisterCountryCodeViewV2) viewInflate.findViewById(2131366499);
        this.G = (TextView) viewInflate.findViewById(2131367819);
        this.H = (LinearLayout) viewInflate.findViewById(2131364861);
        this.I = (SkySnsGuideView) viewInflate.findViewById(2131366505);
        this.J = (SkySnsGuideView) viewInflate.findViewById(2131366506);
        this.K = (SkySnsGuideView) viewInflate.findViewById(2131366507);
        this.L = (LinearLayout) viewInflate.findViewById(2131365959);
        this.M = (LinearLayout) viewInflate.findViewById(2131366894);
        this.N = (LinearLayout) viewInflate.findViewById(2131366893);
        this.O = viewInflate.findViewById(2131362607);
        return viewInflate;
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment, com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment, s61.e
    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1333764684")) {
            iSurgeon.surgeon$dispatch("1333764684", new Object[]{this});
            return;
        }
        super.onDestroy();
        com.aliexpress.sky.user.ui.passkey.a aVar = this.Q;
        if (aVar != null) {
            aVar.c();
        }
        this.Q = null;
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final void onDestroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1454144999")) {
            iSurgeon.surgeon$dispatch("1454144999", new Object[]{this});
        } else {
            super.onDestroyView();
            d.c().f(this.r);
        }
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyLoginRegisterGuideBaseFragment
    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "586155301")) {
            iSurgeon.surgeon$dispatch("586155301", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
        super.onViewCreated(view, bundle);
        com.aliexpress.sky.user.util.x.c(view);
    }
}
