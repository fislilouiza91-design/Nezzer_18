package com.aliexpress.sky.user.util;

import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.p0;
import com.alibaba.snsauth.user.bean.SnsAuthInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.bottombar.k0;
import com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment;
import com.aliexpress.sky.user.ui.fragments.SkySnsEmailExistLoginFragmentV2;
import com.aliexpress.sky.user.ui.fragments.relogin.SkyReloginPassFragment;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.text.MessageFormat;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(FragmentManager fragmentManager, String str, SkyBaseTrackFragment skyBaseTrackFragment, int i, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1963612105")) {
            iSurgeon.surgeon$dispatch("-1963612105", new Object[]{fragmentManager, str, skyBaseTrackFragment, Integer.valueOf(i), str2, str3});
        } else {
            b(fragmentManager, str, skyBaseTrackFragment, i, str2, str3, true, false);
        }
    }

    public static void b(FragmentManager fragmentManager, String str, SkyBaseTrackFragment skyBaseTrackFragment, int i, String str2, String str3, boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1539125001")) {
            iSurgeon.surgeon$dispatch("-1539125001", new Object[]{fragmentManager, str, skyBaseTrackFragment, Integer.valueOf(i), str2, str3, Boolean.valueOf(z), Boolean.valueOf(z2)});
            return;
        }
        if (fragmentManager == null || skyBaseTrackFragment.isAdded()) {
            return;
        }
        androidx.fragment.app.b bVar = new androidx.fragment.app.b(fragmentManager);
        if (z) {
            bVar.k(2130772168, 2130772169, 2130772165, 2130772166);
        } else {
            bVar.k(0, 0, 0, 0);
        }
        if (!com.aliexpress.service.utils.x.c(str) && fragmentManager.B(str) != null) {
            bVar.h(fragmentManager.B(str));
        }
        try {
            if (skyBaseTrackFragment.isAdded()) {
                return;
            }
            if (!z2) {
                bVar.g(i, skyBaseTrackFragment, str2, 1);
                bVar.d(str3);
                bVar.o(false);
                return;
            }
            bVar.g(i, skyBaseTrackFragment, str2, 1);
            bVar.d(str3);
            bVar.o(true);
            if (com.alibaba.sky.auth.snsuser.ui.a.a.c()) {
                fragmentManager.x(true);
                fragmentManager.C();
            }
        } catch (Exception e) {
            com.aliexpress.service.utils.l.d("UiUtil", e, new Object[0]);
            dm.j.a("SkyUiUtil_addToBackStack", e);
        }
    }

    public static String c() {
        Locale localeM;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "35261144")) {
            return (String) iSurgeon.surgeon$dispatch("35261144", new Object[]{"membership"});
        }
        q61.b bVarA = com.aliexpress.sky.user.manager.c0.g().a();
        String strA = (bVarA == null || (localeM = bVarA.m()) == null) ? null : k.a(localeM.getLanguage());
        if (TextUtils.isEmpty(strA)) {
            strA = k.a(null);
        }
        try {
            return Uri.parse("https://www.aliexpress.com/p/account-legacy/index.html").buildUpon().appendQueryParameter(CommonConstant.ReqAccessTokenParam.LANGUAGE_LABEL, strA).appendQueryParameter("type", "membership").build().toString();
        } catch (Exception e) {
            e.printStackTrace();
            dm.j.a("SkyUiUtil_buildPrivacyLink", e);
            return "https://www.aliexpress.com/p/account-legacy/index.html?lang=en_US&type=membership";
        }
    }

    public static String d(String str) {
        Locale localeM;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "944135145")) {
            return (String) iSurgeon.surgeon$dispatch("944135145", new Object[]{str});
        }
        q61.b bVarA = com.aliexpress.sky.user.manager.c0.g().a();
        String strA = (bVarA == null || (localeM = bVarA.m()) == null) ? null : k.a(localeM.getLanguage());
        if (TextUtils.isEmpty(str)) {
            str = "US";
        }
        if (TextUtils.isEmpty(strA)) {
            strA = k.a(null);
        }
        try {
            return Uri.parse("https://campaign.aliexpress.com/wow/gcp/app-redirect-terms/index").buildUpon().appendQueryParameter(com.huawei.hms.support.feature.result.CommonConstant.KEY_COUNTRY_CODE, str).appendQueryParameter("locale", strA).appendQueryParameter("_forceUseSystemWebView", "true").build().toString();
        } catch (Exception e) {
            e.printStackTrace();
            dm.j.a("SkyUiUtil_buildPrivacyLinkByCountry", e);
            return "https://campaign.aliexpress.com/wow/gcp/app-redirect-terms/index";
        }
    }

    public static SpannableStringBuilder e(FragmentActivity fragmentActivity, String str, String str2, k0 k0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1392885039")) {
            return (SpannableStringBuilder) iSurgeon.surgeon$dispatch("1392885039", new Object[]{fragmentActivity, str, str2, k0Var});
        }
        if (str == null || str2 == null) {
            return null;
        }
        try {
            String str3 = MessageFormat.format(str, str2);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str3);
            spannableStringBuilder.setSpan(f(fragmentActivity, k0Var), str3.indexOf(str2), str3.indexOf(str2), 34);
            return spannableStringBuilder;
        } catch (Exception e) {
            com.aliexpress.service.utils.l.a("SkyUiUtil", " onBuild Spannable String", new Object[]{str, k0Var});
            dm.j.a("SkyUiUtil_buildSpannableWith1Action", e);
            return null;
        }
    }

    public static ClickableSpan f(FragmentActivity fragmentActivity, View.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1182833754") ? (ClickableSpan) iSurgeon.surgeon$dispatch("-1182833754", new Object[]{fragmentActivity, onClickListener}) : new a0(ContextCompat.b(fragmentActivity, 2131101010), onClickListener);
    }

    public static void g(FragmentActivity fragmentActivity, String str, SnsAuthInfo snsAuthInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1737189535")) {
            iSurgeon.surgeon$dispatch("1737189535", new Object[]{fragmentActivity, str, snsAuthInfo});
            return;
        }
        if (fragmentActivity != null) {
            try {
                if (!fragmentActivity.isFinishing() && !fragmentActivity.isDestroyed() && snsAuthInfo != null && com.aliexpress.service.utils.x.f(snsAuthInfo.email) && com.aliexpress.service.utils.x.f(snsAuthInfo.accessToken) && com.aliexpress.service.utils.x.f(snsAuthInfo.userId) && com.aliexpress.service.utils.x.f(snsAuthInfo.from)) {
                    FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                    if (!supportFragmentManager.I && fragmentActivity.findViewById(2131362911) != null) {
                        SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2 = new SkySnsEmailExistLoginFragmentV2();
                        Bundle bundle = new Bundle();
                        bundle.putString("snsType", snsAuthInfo.from);
                        bundle.putString("snsEmail", snsAuthInfo.email);
                        bundle.putString("snsToken", snsAuthInfo.accessToken);
                        bundle.putString("snsUserId", snsAuthInfo.userId);
                        bundle.putString("snsTokenSecret", snsAuthInfo.snsTokenSecret);
                        bundle.putString("snsFirstName", snsAuthInfo.firstName);
                        bundle.putString("snsLastName", snsAuthInfo.lastName);
                        bundle.putString("snsGender", snsAuthInfo.gender);
                        skySnsEmailExistLoginFragmentV2.setArguments(bundle);
                        b(supportFragmentManager, str, skySnsEmailExistLoginFragmentV2, 2131362911, "SkySnsEmailExistLoginFragmentV2", "", false, true);
                    }
                }
            } catch (Exception e) {
                com.aliexpress.service.utils.l.d("", e, new Object[0]);
                dm.j.a("SkyUiUtil_handleSnsLoginEmailExistNeedPasswordOrCodeVerifyToBind", e);
            }
        }
    }

    public static void h(FragmentActivity fragmentActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-383968468")) {
            iSurgeon.surgeon$dispatch("-383968468", new Object[]{fragmentActivity});
            return;
        }
        if (fragmentActivity == null) {
            return;
        }
        try {
            ((InputMethodManager) fragmentActivity.getSystemService("input_method")).hideSoftInputFromWindow(fragmentActivity.getWindow().getDecorView().getWindowToken(), 2);
        } catch (Exception e) {
            com.aliexpress.service.utils.l.d("SkyUiUtil", e, new Object[0]);
            dm.j.a("SkyUiUtil_hideSoftInput", e);
        }
    }

    public static boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1868622628")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1868622628", new Object[0])).booleanValue();
        }
        return TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
    }

    public static boolean j(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "882959333")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("882959333", new Object[]{str})).booleanValue();
        }
        return com.aliexpress.service.utils.x.d(str) || d0.c(str);
    }

    public static void k(SkyReloginPassFragment skyReloginPassFragment) {
        Fragment fragmentB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-823397768")) {
            iSurgeon.surgeon$dispatch("-823397768", new Object[]{skyReloginPassFragment, "ReloginPassFragment"});
            return;
        }
        if (TextUtils.isEmpty("ReloginPassFragment") || !skyReloginPassFragment.isAdded()) {
            return;
        }
        FragmentManager fragmentManager = skyReloginPassFragment.getFragmentManager();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1658607833")) {
            iSurgeon2.surgeon$dispatch("-1658607833", new Object[]{"ReloginPassFragment", fragmentManager});
            return;
        }
        if (fragmentManager == null || (fragmentB = fragmentManager.B("ReloginPassFragment")) == null) {
            return;
        }
        try {
            androidx.fragment.app.b bVar = new androidx.fragment.app.b(fragmentManager);
            bVar.f(fragmentB);
            bVar.c(new p0.a(fragmentB, 7));
            bVar.o(false);
        } catch (Exception e) {
            e.printStackTrace();
            dm.j.a("SkyUiUtil_reAttach", e);
        }
    }
}
