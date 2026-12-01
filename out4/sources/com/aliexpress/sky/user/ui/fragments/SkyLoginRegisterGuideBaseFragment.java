package com.aliexpress.sky.user.ui.fragments;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.l;
import com.aliexpress.sky.user.manager.c0;
import com.aliexpress.sky.user.util.b0;
import com.aliexpress.sky.user.util.x;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import java.text.MessageFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q61.g;
import q61.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/sky/user/ui/fragments/SkyLoginRegisterGuideBaseFragment;", "Lcom/aliexpress/sky/user/ui/fragments/SkyBaseTrackFragment;", "", "<init>", "()V", "SkyUser_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class SkyLoginRegisterGuideBaseFragment extends SkyBaseTrackFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String h;

    @Nullable
    public String i;

    @Nullable
    public SkyLoginRegisterGuideFragmentV3.b j;

    public static final class a extends ClickableSpan {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String b;

        public a(String str) {
            this.b = str;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-536451122")) {
                iSurgeon.surgeon$dispatch("-536451122", new Object[]{this, view});
                return;
            }
            i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
            g gVarF = c0.g().f();
            SkyLoginRegisterGuideBaseFragment skyLoginRegisterGuideBaseFragment = SkyLoginRegisterGuideBaseFragment.this;
            if (gVarF != null) {
                gVarF.i(skyLoginRegisterGuideBaseFragment.getPage(), "Agreement_Click");
            }
            r61.b.a(skyLoginRegisterGuideBaseFragment, skyLoginRegisterGuideBaseFragment.getPage(), skyLoginRegisterGuideBaseFragment.getSPM_B());
            Activity activity = skyLoginRegisterGuideBaseFragment.getActivity();
            if (activity != null) {
                h hVarH = c0.g().h();
                String str = this.b;
                if (hVarH != null) {
                    hVarH.k(activity, str);
                    return;
                }
                Intent intentB = android.taobao.windvane.jsbridge.api.c.b(CommonConstant.ACTION.HWID_SCHEME_URL);
                intentB.setData(Uri.parse(str));
                if (intentB.resolveActivity(activity.getPackageManager()) != null) {
                    skyLoginRegisterGuideBaseFragment.startActivity(intentB);
                }
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public final void updateDrawState(@NotNull TextPaint textPaint) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-573742935")) {
                iSurgeon.surgeon$dispatch("-573742935", new Object[]{this, textPaint});
                return;
            }
            i.f(textPaint, "ds");
            textPaint.setColor(SkyLoginRegisterGuideBaseFragment.this.getResources().getColor(2131101000));
            textPaint.setUnderlineText(true);
        }
    }

    public static final class b extends ClickableSpan {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String b;

        public b(String str) {
            this.b = str;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1748412333")) {
                iSurgeon.surgeon$dispatch("1748412333", new Object[]{this, view});
                return;
            }
            i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
            SkyLoginRegisterGuideBaseFragment skyLoginRegisterGuideBaseFragment = SkyLoginRegisterGuideBaseFragment.this;
            r61.b.a(skyLoginRegisterGuideBaseFragment, skyLoginRegisterGuideBaseFragment.getPage(), skyLoginRegisterGuideBaseFragment.getSPM_B());
            FragmentActivity activity = skyLoginRegisterGuideBaseFragment.getActivity();
            if (activity != null) {
                Nav.d(activity).z(this.b);
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public final void updateDrawState(@NotNull TextPaint textPaint) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2020483882")) {
                iSurgeon.surgeon$dispatch("2020483882", new Object[]{this, textPaint});
                return;
            }
            i.f(textPaint, "ds");
            textPaint.setColor(SkyLoginRegisterGuideBaseFragment.this.getResources().getColor(2131101000));
            textPaint.setUnderlineText(true);
        }
    }

    @Nullable
    public final String O2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2014022109") ? (String) iSurgeon.surgeon$dispatch("2014022109", new Object[]{this}) : this.h;
    }

    @Nullable
    public final String P2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1733410386") ? (String) iSurgeon.surgeon$dispatch("1733410386", new Object[]{this}) : this.i;
    }

    @Nullable
    public final SkyLoginRegisterGuideFragmentV3.b Q2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1241395206") ? (SkyLoginRegisterGuideFragmentV3.b) iSurgeon.surgeon$dispatch("-1241395206", new Object[]{this}) : this.j;
    }

    public final boolean R2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1733783717")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1733783717", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void S2(@Nullable TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1942654462")) {
            iSurgeon.surgeon$dispatch("1942654462", new Object[]{this, textView});
            return;
        }
        if (textView == null) {
            return;
        }
        q61.b bVarA = c0.g().a();
        if (bVarA != null) {
            i.e(bVarA.getCountryCode(), "proxy.countryCode");
            bVarA.m();
        }
        String string = getString(2131889136);
        i.e(string, "getString(R.string.login…tering_for_an_aliexpress)");
        String string2 = getString(2131889137);
        i.e(string2, "getString(R.string.login…tal_membership_agreement)");
        String string3 = getString(2131889138);
        i.e(string3, "getString(R.string.loginportal_privacypolicy)");
        String strC = b0.c();
        i.e(strC, "buildPrivacyLink(SkyUserConstants.MEMBERSHIP)");
        String strD = b0.d(getSelectedCountryCode());
        i.e(strD, "buildPrivacyLinkByCountry(selectedCountryCode)");
        String str = MessageFormat.format(string, string2, string3);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        i.e(str, "agreement");
        int iC = w.C(str, string2, 0, false, 6);
        spannableStringBuilder.setSpan(new a(strC), iC, string2.length() + iC, 34);
        int iC2 = w.C(str, string3, 0, false, 6);
        spannableStringBuilder.setSpan(new b(strD), iC2, string3.length() + iC2, 34);
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    @NotNull
    public String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "851084043") ? (String) iSurgeon.surgeon$dispatch("851084043", new Object[]{this}) : "LoginRegisterGuide";
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    @Nullable
    public String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-234123859") ? (String) iSurgeon.surgeon$dispatch("-234123859", new Object[]{this}) : "loginregisterguide";
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-747307095")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-747307095", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public void onAttach(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1894493340")) {
            iSurgeon.surgeon$dispatch("1894493340", new Object[]{this, context});
            return;
        }
        i.f(context, "context");
        super.onAttach(context);
        this.j = context instanceof SkyLoginRegisterGuideFragmentV3.b ? (SkyLoginRegisterGuideFragmentV3.b) context : null;
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment, com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment, s61.e
    public void onCreate(@Nullable Bundle bundle) {
        Intent intent;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-126323681")) {
            iSurgeon.surgeon$dispatch("-126323681", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        l.e("signin", "onCreate " + this, new Object[0]);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "783400779")) {
            iSurgeon2.surgeon$dispatch("783400779", new Object[]{this});
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity == null || (intent = activity.getIntent()) == null) {
            return;
        }
        this.h = intent.getStringExtra("invitationCode");
        this.i = intent.getStringExtra("invitationScenario");
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2000539080")) {
            iSurgeon.surgeon$dispatch("-2000539080", new Object[]{this, view, bundle});
            return;
        }
        i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
        super.onViewCreated(view, bundle);
        x.c(view);
    }
}
