package com.aliexpress.sky.user.ui.fragments;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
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
import androidx.credentials.d1;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import aq0.a0;
import bn0.q;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.ui.viewholder2.x0;
import com.alibaba.sky.auth.snsuser.bean.LoginErrorInfo;
import com.alibaba.sky.auth.snsuser.bean.SnsLoginInfo;
import com.alibaba.sky.auth.user.pojo.LoginConfigs;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.cart.widget.p;
import com.aliexpress.service.utils.x;
import com.aliexpress.sky.user.manager.SkyConfigManager;
import com.aliexpress.sky.user.manager.c0;
import com.aliexpress.sky.user.pojo.CountryInfo;
import com.aliexpress.sky.user.ui.fragments.SkyLoginRegisterGuideFragmentV3;
import com.aliexpress.sky.user.util.DefaultSnsContextProvider;
import com.aliexpress.sky.user.util.b0;
import com.aliexpress.sky.user.util.y;
import com.aliexpress.sky.user.widgets.SkyRegisterCountryCodeViewV2;
import com.aliexpress.sky.user.widgets.SkySnsGuideView;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.l;
import kotlin.text.s;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q61.h;
import s61.i;
import s61.j;
import ug0.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/sky/user/ui/fragments/SkyLoginRegisterGuideFragmentV3;", "Lcom/aliexpress/sky/user/ui/fragments/SkyLoginRegisterGuideBaseFragment;", "<init>", "()V", "a", "b", "SkyUser_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSkyLoginRegisterGuideFragmentV3.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SkyLoginRegisterGuideFragmentV3.kt\ncom/aliexpress/sky/user/ui/fragments/SkyLoginRegisterGuideFragmentV3\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,776:1\n1864#2,3:777\n1#3:780\n*S KotlinDebug\n*F\n+ 1 SkyLoginRegisterGuideFragmentV3.kt\ncom/aliexpress/sky/user/ui/fragments/SkyLoginRegisterGuideFragmentV3\n*L\n493#1:777,3\n*E\n"})
public final class SkyLoginRegisterGuideFragmentV3 extends SkyLoginRegisterGuideBaseFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public TextView A;

    @Nullable
    public SkyRegisterCountryCodeViewV2 B;

    @Nullable
    public TextView C;

    @Nullable
    public LinearLayout D;

    @Nullable
    public SkySnsGuideView E;

    @Nullable
    public SkySnsGuideView F;

    @Nullable
    public SkySnsGuideView G;

    @Nullable
    public LinearLayout H;

    @Nullable
    public LinearLayout I;

    @Nullable
    public LinearLayout J;

    @Nullable
    public RelativeLayout K;

    @Nullable
    public j M;

    @Nullable
    public i N;

    @Nullable
    public a n;

    @Nullable
    public FrameLayout o;

    @Nullable
    public AppCompatTextView p;

    @Nullable
    public AppCompatTextView q;

    @Nullable
    public FrameLayout r;

    @Nullable
    public RemoteImageView s;

    @Nullable
    public RemoteImageView t;

    @Nullable
    public ImageView u;

    @Nullable
    public TextView v;

    @Nullable
    public LinearLayout w;

    @Nullable
    public TextView x;

    @Nullable
    public TextView y;

    @Nullable
    public LinearLayout z;

    @NotNull
    public final String k = "SkyLoginRegisterGuideFragmentV3";
    public final int l = 1002;

    @NotNull
    public String m = "";

    @NotNull
    public String L = "";

    @NotNull
    public final e O = new e();

    @NotNull
    public final com.aliexpress.anc.recyclerview.a P = new com.aliexpress.anc.recyclerview.a(this, 4);

    public final class a implements z0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public static void a(SkyLoginRegisterGuideFragmentV3 skyLoginRegisterGuideFragmentV3, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1177077826")) {
                iSurgeon.surgeon$dispatch("1177077826", new Object[]{str, skyLoginRegisterGuideFragmentV3});
            } else {
                if (TextUtils.isEmpty(str) || !w.u(str, "AEMemberTermAndConditionsWebVCUserConfirmed", false)) {
                    return;
                }
                z0.d.c().f(skyLoginRegisterGuideFragmentV3.n);
                SkyLoginRegisterGuideFragmentV3.c3(skyLoginRegisterGuideFragmentV3, str);
            }
        }

        @Nullable
        public final z0.c onEvent(int i, @NotNull z0.a aVar, @NotNull Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "251217396")) {
                return (z0.c) iSurgeon.surgeon$dispatch("251217396", new Object[]{this, Integer.valueOf(i), aVar, objArr});
            }
            if (i != 3005) {
                return null;
            }
            Object obj = objArr[0];
            if (!(obj instanceof String)) {
                return null;
            }
            kotlin.jvm.internal.i.d(obj, "null cannot be cast to non-null type kotlin.String");
            final String str = (String) obj;
            final SkyLoginRegisterGuideFragmentV3 skyLoginRegisterGuideFragmentV3 = SkyLoginRegisterGuideFragmentV3.this;
            skyLoginRegisterGuideFragmentV3.a.post(new Runnable() { // from class: s61.h
                @Override // java.lang.Runnable
                public final void run() {
                    SkyLoginRegisterGuideFragmentV3.a.a(skyLoginRegisterGuideFragmentV3, str);
                }
            });
            return null;
        }
    }

    public interface b {
        void onLoginConfigUpdated(@Nullable LoginConfigs loginConfigs);

        void onLoginRegisterGuideCloseBtnClick();

        void onLoginRegisterGuideRegisterBtnClick();

        void onLoginRegisterGuideSnsLoginSuccess(@NotNull SnsLoginInfo snsLoginInfo);
    }

    public static final class c extends te.d<Bitmap> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c(Context context) {
            super(context);
        }

        public final void c(Object obj) {
            l lVar;
            Bitmap bitmap = (Bitmap) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2017497128")) {
                iSurgeon.surgeon$dispatch("2017497128", new Object[]{this, bitmap});
                return;
            }
            SkyLoginRegisterGuideFragmentV3 skyLoginRegisterGuideFragmentV3 = SkyLoginRegisterGuideFragmentV3.this;
            if (skyLoginRegisterGuideFragmentV3.isAdded()) {
                try {
                    int i = com.aliexpress.service.utils.a.i(getContext());
                    RemoteImageView remoteImageView = skyLoginRegisterGuideFragmentV3.t;
                    if (remoteImageView != null) {
                        remoteImageView.setImageBitmap(com.aliexpress.sky.user.util.j.a(bitmap, i));
                        lVar = l.a;
                    } else {
                        lVar = null;
                    }
                    Result.constructor-impl(lVar);
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
            }
        }
    }

    public static final class d extends te.d<Bitmap> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d(Context context) {
            super(context);
        }

        public final void c(Object obj) {
            l lVar;
            Bitmap bitmap = (Bitmap) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2090497111")) {
                iSurgeon.surgeon$dispatch("-2090497111", new Object[]{this, bitmap});
                return;
            }
            SkyLoginRegisterGuideFragmentV3 skyLoginRegisterGuideFragmentV3 = SkyLoginRegisterGuideFragmentV3.this;
            if (skyLoginRegisterGuideFragmentV3.isAdded()) {
                try {
                    int i = com.aliexpress.service.utils.a.i(getContext()) - com.aliexpress.service.utils.a.a(getContext(), 32.0f);
                    RemoteImageView remoteImageView = skyLoginRegisterGuideFragmentV3.s;
                    if (remoteImageView != null) {
                        remoteImageView.setImageBitmap(com.aliexpress.sky.user.util.j.a(bitmap, i));
                        lVar = l.a;
                    } else {
                        lVar = null;
                    }
                    Result.constructor-impl(lVar);
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
            }
        }
    }

    public static final class e implements SkySnsGuideView.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public e() {
        }

        @Override // com.aliexpress.sky.user.widgets.SkySnsGuideView.a
        public final void a(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1619421370")) {
                iSurgeon.surgeon$dispatch("-1619421370", new Object[]{this, str});
                return;
            }
            kotlin.jvm.internal.i.f(str, "snsAuthType");
            z0.d dVarC = z0.d.c();
            SkyLoginRegisterGuideFragmentV3 skyLoginRegisterGuideFragmentV3 = SkyLoginRegisterGuideFragmentV3.this;
            dVarC.f(skyLoginRegisterGuideFragmentV3.n);
            skyLoginRegisterGuideFragmentV3.m = str;
            HashMap mapB = k.b("SnsType", str);
            q61.g gVarF = c0.g().f();
            if (gVarF != null) {
                gVarF.l(skyLoginRegisterGuideFragmentV3.getPage(), mapB);
            }
            r61.b.p(str, skyLoginRegisterGuideFragmentV3.getPage());
            r61.b.q(str, skyLoginRegisterGuideFragmentV3.getPage());
            r61.b.f(skyLoginRegisterGuideFragmentV3, skyLoginRegisterGuideFragmentV3.getPage(), skyLoginRegisterGuideFragmentV3.getSPM_B(), str);
            FragmentActivity activity = skyLoginRegisterGuideFragmentV3.getActivity();
            if (activity == null || SkyLoginRegisterGuideFragmentV3.b3(skyLoginRegisterGuideFragmentV3)) {
                return;
            }
            skyLoginRegisterGuideFragmentV3.m3(activity, str);
        }
    }

    public static final class f implements tl.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String b;

        public f(String str) {
            this.b = str;
        }

        public final void a(@NotNull LoginErrorInfo loginErrorInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "466695173")) {
                iSurgeon.surgeon$dispatch("466695173", new Object[]{this, loginErrorInfo});
                return;
            }
            kotlin.jvm.internal.i.f(loginErrorInfo, "loginErrorInfo");
            SkyLoginRegisterGuideFragmentV3 skyLoginRegisterGuideFragmentV3 = SkyLoginRegisterGuideFragmentV3.this;
            com.aliexpress.service.utils.l.e(skyLoginRegisterGuideFragmentV3.k, "SnsAuth Failed, Type: " + this.b, new Object[0]);
            y.f(skyLoginRegisterGuideFragmentV3.getActivity(), loginErrorInfo, "SkyLoginRegisterGuideFragment", "LoginRegisterGuide");
        }

        public final void b(@NotNull SnsLoginInfo snsLoginInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-416439295")) {
                iSurgeon.surgeon$dispatch("-416439295", new Object[]{this, snsLoginInfo});
                return;
            }
            kotlin.jvm.internal.i.f(snsLoginInfo, "loginInfo");
            SkyLoginRegisterGuideFragmentV3 skyLoginRegisterGuideFragmentV3 = SkyLoginRegisterGuideFragmentV3.this;
            String str = skyLoginRegisterGuideFragmentV3.k;
            StringBuilder sb = new StringBuilder("SnsAuthType: ");
            String str2 = this.b;
            sb.append(str2);
            sb.append("onLoginSuccess, Info: ");
            sb.append(snsLoginInfo);
            com.aliexpress.service.utils.l.a(str, sb.toString(), new Object[0]);
            b bVarQ2 = skyLoginRegisterGuideFragmentV3.Q2();
            if (bVarQ2 != null) {
                bVarQ2.onLoginRegisterGuideSnsLoginSuccess(snsLoginInfo);
            }
            Context context = skyLoginRegisterGuideFragmentV3.getContext();
            kotlin.jvm.internal.i.c(context);
            context.getSharedPreferences("SnsTypeStorage", 0).edit().putString("lastLoginSnsType", str2).apply();
        }

        public final void onLoginCancel() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1603260705")) {
                iSurgeon.surgeon$dispatch("1603260705", new Object[]{this});
            } else {
                com.aliexpress.service.utils.l.a("SnsFragment", a0.b(new StringBuilder(), this.b, "onLoginCancel"), new Object[0]);
            }
        }
    }

    public static final class g implements zl.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public g() {
        }

        public final void a(@Nullable LoginConfigs loginConfigs) {
            LoginConfigs.NewbieBenefits newbieBenefits;
            LoginConfigs.NewbieBenefits newbieBenefits2;
            b bVarQ2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1930201374")) {
                iSurgeon.surgeon$dispatch("-1930201374", new Object[]{this, loginConfigs});
                return;
            }
            SkyLoginRegisterGuideFragmentV3 skyLoginRegisterGuideFragmentV3 = SkyLoginRegisterGuideFragmentV3.this;
            if (skyLoginRegisterGuideFragmentV3.isAdded()) {
                String image = null;
                if ((loginConfigs != null ? loginConfigs.newbieBenefits : null) != null && (bVarQ2 = skyLoginRegisterGuideFragmentV3.Q2()) != null) {
                    bVarQ2.onLoginConfigUpdated(loginConfigs);
                }
                if (SkyLoginRegisterGuideFragmentV3.a3(skyLoginRegisterGuideFragmentV3, loginConfigs)) {
                    SkyLoginRegisterGuideFragmentV3.Z2(skyLoginRegisterGuideFragmentV3, loginConfigs);
                } else {
                    if (TextUtils.isEmpty((loginConfigs == null || (newbieBenefits2 = loginConfigs.newbieBenefits) == null) ? null : newbieBenefits2.getHeaderImage())) {
                        if (loginConfigs != null && (newbieBenefits = loginConfigs.newbieBenefits) != null) {
                            image = newbieBenefits.getImage();
                        }
                        if (TextUtils.isEmpty(image)) {
                            FrameLayout frameLayout = skyLoginRegisterGuideFragmentV3.r;
                            if (frameLayout != null) {
                                frameLayout.setVisibility(8);
                            }
                            FrameLayout frameLayout2 = skyLoginRegisterGuideFragmentV3.o;
                            if (frameLayout2 != null) {
                                frameLayout2.setVisibility(0);
                            }
                            RemoteImageView remoteImageView = skyLoginRegisterGuideFragmentV3.s;
                            if (remoteImageView != null) {
                                remoteImageView.setVisibility(8);
                            }
                        } else {
                            skyLoginRegisterGuideFragmentV3.j3(loginConfigs);
                        }
                    } else {
                        skyLoginRegisterGuideFragmentV3.h3(loginConfigs);
                    }
                }
                SkyLoginRegisterGuideFragmentV3.d3(skyLoginRegisterGuideFragmentV3, loginConfigs);
            }
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2045010257")) {
                iSurgeon.surgeon$dispatch("2045010257", new Object[]{this});
            }
        }
    }

    public static void T2(SkyLoginRegisterGuideFragmentV3 skyLoginRegisterGuideFragmentV3, LoginConfigs loginConfigs) {
        LoginConfigs.NewbieBenefits newbieBenefits;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1893956949")) {
            iSurgeon.surgeon$dispatch("1893956949", new Object[]{skyLoginRegisterGuideFragmentV3, loginConfigs});
            return;
        }
        kotlin.jvm.internal.i.f(skyLoginRegisterGuideFragmentV3, "this$0");
        RelativeLayout relativeLayout = skyLoginRegisterGuideFragmentV3.K;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        if (TextUtils.isEmpty((loginConfigs == null || (newbieBenefits = loginConfigs.newbieBenefits) == null) ? null : newbieBenefits.getHeaderImage())) {
            skyLoginRegisterGuideFragmentV3.j3(loginConfigs);
        } else {
            skyLoginRegisterGuideFragmentV3.h3(loginConfigs);
        }
    }

    public static void U2(SkyLoginRegisterGuideFragmentV3 skyLoginRegisterGuideFragmentV3, View view) {
        LinearLayout linearLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "178652383")) {
            iSurgeon.surgeon$dispatch("178652383", new Object[]{skyLoginRegisterGuideFragmentV3, view});
            return;
        }
        HashMap map = new HashMap();
        String selectedCountryCode = skyLoginRegisterGuideFragmentV3.getSelectedCountryCode();
        kotlin.jvm.internal.i.e(selectedCountryCode, "selectedCountryCode");
        map.put("countryIn", selectedCountryCode);
        String page = skyLoginRegisterGuideFragmentV3.getPage();
        if (page != null) {
            r61.b.g(skyLoginRegisterGuideFragmentV3, page, skyLoginRegisterGuideFragmentV3.getSPM_B(), skyLoginRegisterGuideFragmentV3.getSelectedCountryCode());
        }
        q61.f fVarE = c0.g().e();
        if (fVarE != null) {
            String selectedCountryCode2 = skyLoginRegisterGuideFragmentV3.getSelectedCountryCode();
            kotlin.jvm.internal.i.e(selectedCountryCode2, "selectedCountryCode");
            fVarE.d(skyLoginRegisterGuideFragmentV3, skyLoginRegisterGuideFragmentV3.l, selectedCountryCode2);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "165907160")) {
                iSurgeon2.surgeon$dispatch("165907160", new Object[]{skyLoginRegisterGuideFragmentV3});
            } else {
                if (Build.VERSION.SDK_INT < 23 || (linearLayout = skyLoginRegisterGuideFragmentV3.H) == null) {
                    return;
                }
                p.b(linearLayout, new ColorDrawable(Color.parseColor("#66000000")));
            }
        }
    }

    public static void V2(SkyLoginRegisterGuideFragmentV3 skyLoginRegisterGuideFragmentV3, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1261836930")) {
            iSurgeon.surgeon$dispatch("-1261836930", new Object[]{skyLoginRegisterGuideFragmentV3, view});
        } else {
            skyLoginRegisterGuideFragmentV3.l3();
        }
    }

    public static void W2(SkyLoginRegisterGuideFragmentV3 skyLoginRegisterGuideFragmentV3, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "887436282")) {
            iSurgeon.surgeon$dispatch("887436282", new Object[]{skyLoginRegisterGuideFragmentV3, view});
        } else {
            skyLoginRegisterGuideFragmentV3.k3();
        }
    }

    public static void X2(SkyLoginRegisterGuideFragmentV3 skyLoginRegisterGuideFragmentV3, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-820082435")) {
            iSurgeon.surgeon$dispatch("-820082435", new Object[]{skyLoginRegisterGuideFragmentV3, view});
        } else {
            skyLoginRegisterGuideFragmentV3.l3();
        }
    }

    public static void Y2(SkyLoginRegisterGuideFragmentV3 skyLoginRegisterGuideFragmentV3, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "445681787")) {
            iSurgeon.surgeon$dispatch("445681787", new Object[]{skyLoginRegisterGuideFragmentV3, view});
        } else {
            skyLoginRegisterGuideFragmentV3.k3();
        }
    }

    public static final void Z2(SkyLoginRegisterGuideFragmentV3 skyLoginRegisterGuideFragmentV3, LoginConfigs loginConfigs) {
        LoginConfigs.NewbieBenefits newbieBenefits;
        LoginConfigs.CustomFields customFields;
        LoginConfigs.NewbieBenefits newbieBenefits2;
        LoginConfigs.CustomFields customFields2;
        String aheVersion;
        LoginConfigs.NewbieBenefits newbieBenefits3;
        LoginConfigs.CustomFields customFields3;
        skyLoginRegisterGuideFragmentV3.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-599468874")) {
            iSurgeon.surgeon$dispatch("-599468874", new Object[]{skyLoginRegisterGuideFragmentV3, loginConfigs});
            return;
        }
        try {
            FrameLayout frameLayout = skyLoginRegisterGuideFragmentV3.r;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            FrameLayout frameLayout2 = skyLoginRegisterGuideFragmentV3.o;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
            RemoteImageView remoteImageView = skyLoginRegisterGuideFragmentV3.s;
            if (remoteImageView != null) {
                remoteImageView.setVisibility(8);
            }
            String aheName = (loginConfigs == null || (newbieBenefits3 = loginConfigs.newbieBenefits) == null || (customFields3 = newbieBenefits3.getCustomFields()) == null) ? null : customFields3.getAheName();
            Long lI = (loginConfigs == null || (newbieBenefits2 = loginConfigs.newbieBenefits) == null || (customFields2 = newbieBenefits2.getCustomFields()) == null || (aheVersion = customFields2.getAheVersion()) == null) ? null : s.i(aheVersion);
            String aheUrl = (loginConfigs == null || (newbieBenefits = loginConfigs.newbieBenefits) == null || (customFields = newbieBenefits.getCustomFields()) == null) ? null : customFields.getAheUrl();
            JSONObject object = JSON.parseObject(JSON.toJSONString(loginConfigs != null ? loginConfigs.newbieBenefits : null));
            if (lI == null) {
                skyLoginRegisterGuideFragmentV3.i3(loginConfigs);
                return;
            }
            i iVar = new i(skyLoginRegisterGuideFragmentV3, loginConfigs);
            skyLoginRegisterGuideFragmentV3.N = iVar;
            String str = aheUrl;
            Long l = lI;
            String str2 = aheName;
            try {
                j jVar = new j(skyLoginRegisterGuideFragmentV3, loginConfigs, str2, l, str, object);
                skyLoginRegisterGuideFragmentV3.M = jVar;
                com.aliexpress.sky.user.manager.i.a.d(com.aidc.immortal.a.a, str2, l, str, object, jVar, iVar);
            } catch (Exception e2) {
                e = e2;
                skyLoginRegisterGuideFragmentV3 = skyLoginRegisterGuideFragmentV3;
                loginConfigs = loginConfigs;
                skyLoginRegisterGuideFragmentV3.i3(loginConfigs);
                dm.j.a("GuideFragment_initAHEUI", e);
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public static final boolean a3(SkyLoginRegisterGuideFragmentV3 skyLoginRegisterGuideFragmentV3, LoginConfigs loginConfigs) {
        LoginConfigs.NewbieBenefits newbieBenefits;
        LoginConfigs.CustomFields customFields;
        LoginConfigs.CustomFields customFields2;
        LoginConfigs.CustomFields customFields3;
        skyLoginRegisterGuideFragmentV3.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-934611616")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-934611616", new Object[]{skyLoginRegisterGuideFragmentV3, loginConfigs})).booleanValue();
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

    public static final boolean b3(SkyLoginRegisterGuideFragmentV3 skyLoginRegisterGuideFragmentV3) {
        PackageManager packageManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1714077404")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1714077404", new Object[]{skyLoginRegisterGuideFragmentV3})).booleanValue();
        }
        try {
            q61.b bVarA = c0.g().a();
            String selectedCountryCode = skyLoginRegisterGuideFragmentV3.getSelectedCountryCode();
            kotlin.jvm.internal.i.e(selectedCountryCode, "selectedCountryCode");
            String strB = com.aliexpress.sky.user.util.b.b();
            String language = bVarA.m().getLanguage();
            if (!TextUtils.isEmpty(selectedCountryCode) && !TextUtils.isEmpty(strB)) {
                kotlin.jvm.internal.i.e(strB, "orangeCountry");
                if (w.u(strB, selectedCountryCode, false)) {
                    z0.d.c().a(skyLoginRegisterGuideFragmentV3.n);
                    String str = "https://www.aliexpress.com/p/app-register-terms-conditions/index.html?countryCode=" + selectedCountryCode + "&locale=" + com.aliexpress.sky.user.util.k.a(language);
                    h hVarH = c0.g().h();
                    if (hVarH != null) {
                        hVarH.k(skyLoginRegisterGuideFragmentV3.getActivity(), str);
                    } else {
                        Intent intent = new Intent();
                        intent.setAction(CommonConstant.ACTION.HWID_SCHEME_URL);
                        intent.setData(Uri.parse(str));
                        FragmentActivity activity = skyLoginRegisterGuideFragmentV3.getActivity();
                        if (((activity == null || (packageManager = activity.getPackageManager()) == null) ? null : intent.resolveActivity(packageManager)) != null) {
                            skyLoginRegisterGuideFragmentV3.startActivity(intent);
                        }
                    }
                    return true;
                }
            }
        } catch (Exception e2) {
            dm.j.a("NavToAgreement_Error", e2);
        }
        return false;
    }

    public static final void c3(SkyLoginRegisterGuideFragmentV3 skyLoginRegisterGuideFragmentV3, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1703993420")) {
            iSurgeon.surgeon$dispatch("-1703993420", new Object[]{skyLoginRegisterGuideFragmentV3, str});
            return;
        }
        FragmentActivity activity = skyLoginRegisterGuideFragmentV3.getActivity();
        if (activity != null) {
            skyLoginRegisterGuideFragmentV3.m3(activity, skyLoginRegisterGuideFragmentV3.m);
            x61.c.a.b(str);
        }
    }

    public static final void d3(SkyLoginRegisterGuideFragmentV3 skyLoginRegisterGuideFragmentV3, LoginConfigs loginConfigs) {
        LoginConfigs.ExtendConfig extendConfig;
        skyLoginRegisterGuideFragmentV3.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1447303851")) {
            iSurgeon.surgeon$dispatch("1447303851", new Object[]{skyLoginRegisterGuideFragmentV3, loginConfigs});
            return;
        }
        if (loginConfigs == null || (extendConfig = loginConfigs.extendConfig) == null) {
            return;
        }
        if (TextUtils.isEmpty(extendConfig.notice)) {
            LinearLayout linearLayout = skyLoginRegisterGuideFragmentV3.z;
            if (linearLayout == null) {
                return;
            }
            linearLayout.setVisibility(8);
            return;
        }
        LinearLayout linearLayout2 = skyLoginRegisterGuideFragmentV3.z;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
        TextView textView = skyLoginRegisterGuideFragmentV3.A;
        if (textView == null) {
            return;
        }
        textView.setText(extendConfig.notice);
    }

    public static final void e3(SkyLoginRegisterGuideFragmentV3 skyLoginRegisterGuideFragmentV3, String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "29495858")) {
            iSurgeon.surgeon$dispatch("29495858", new Object[]{skyLoginRegisterGuideFragmentV3, str, str2, str3});
            return;
        }
        if (str == null || w.E(str) || str3 == null || w.E(str3)) {
            return;
        }
        if (!kotlin.jvm.internal.i.a(str2, "KR") && str.equals("KR")) {
            ke.i.t(skyLoginRegisterGuideFragmentV3.getPage(), "other_country_change_to_kr", d1.c("preCountry", str));
        }
        if (!kotlin.jvm.internal.i.a(str2, "JP") && str.equals("JP")) {
            ke.i.t(skyLoginRegisterGuideFragmentV3.getPage(), "other_country_change_to_jp", d1.c("preCountry", str));
        }
        skyLoginRegisterGuideFragmentV3.setSelectedCountryCode(str);
        skyLoginRegisterGuideFragmentV3.n3();
        SkyRegisterCountryCodeViewV2 skyRegisterCountryCodeViewV2 = skyLoginRegisterGuideFragmentV3.B;
        if (skyRegisterCountryCodeViewV2 != null) {
            skyRegisterCountryCodeViewV2.setCountryInfo(str, str3);
        }
        skyLoginRegisterGuideFragmentV3.S2(skyLoginRegisterGuideFragmentV3.C);
        String selectedCountryCode = skyLoginRegisterGuideFragmentV3.getSelectedCountryCode();
        kotlin.jvm.internal.i.e(selectedCountryCode, "selectedCountryCode");
        HashMap map = new HashMap();
        map.put("countryIn", str2 == null ? "" : str2);
        map.put("countryOut", selectedCountryCode);
        r61.b.c(skyLoginRegisterGuideFragmentV3.getPage(), str2, selectedCountryCode);
    }

    @Nullable
    public final n61.c f3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1979079629") ? (n61.c) iSurgeon.surgeon$dispatch("-1979079629", new Object[]{this}) : this.N;
    }

    @Nullable
    public final n61.b g3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1720869215") ? (n61.b) iSurgeon.surgeon$dispatch("-1720869215", new Object[]{this}) : this.M;
    }

    public final void h3(LoginConfigs loginConfigs) {
        LoginConfigs.NewbieBenefits newbieBenefits;
        LoginConfigs.NewbieBenefits newbieBenefits2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1160805013")) {
            iSurgeon.surgeon$dispatch("1160805013", new Object[]{this, loginConfigs});
            return;
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        FrameLayout frameLayout2 = this.o;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
        RemoteImageView remoteImageView = this.s;
        if (remoteImageView != null) {
            remoteImageView.setVisibility(8);
        }
        te.g gVarN = te.g.n();
        c cVar = new c(getContext());
        RequestParams requestParamsP = RequestParams.p();
        String houyiTrack = null;
        String headerImage = (loginConfigs == null || (newbieBenefits2 = loginConfigs.newbieBenefits) == null) ? null : newbieBenefits2.getHeaderImage();
        if (headerImage == null) {
            headerImage = "";
        }
        gVarN.q(cVar, requestParamsP.O0(headerImage).e(true));
        String strJ = ke.i.j(this, "Login_Register", "newUserBenefits", "");
        HashMap map = new HashMap();
        if (loginConfigs != null && (newbieBenefits = loginConfigs.newbieBenefits) != null) {
            houyiTrack = newbieBenefits.getHouyiTrack();
        }
        map.put("houyiTrack", houyiTrack != null ? houyiTrack : "");
        com.aliexpress.sky.user.util.c0.g(getPage(), "Event_EmbededCell_Exposure", strJ, map);
    }

    public final void i3(LoginConfigs loginConfigs) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "213426621")) {
            iSurgeon.surgeon$dispatch("213426621", new Object[]{this, loginConfigs});
        } else if (isAdded() && isAlive()) {
            this.a.post(new com.aliexpress.w.library.widget.d(this, loginConfigs, 1));
        }
    }

    public final void j3(LoginConfigs loginConfigs) {
        LoginConfigs.NewbieBenefits newbieBenefits;
        LoginConfigs.NewbieBenefits newbieBenefits2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1342248844")) {
            iSurgeon.surgeon$dispatch("-1342248844", new Object[]{this, loginConfigs});
            return;
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        FrameLayout frameLayout2 = this.o;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        RemoteImageView remoteImageView = this.s;
        if (remoteImageView != null) {
            remoteImageView.setVisibility(0);
        }
        te.g gVarN = te.g.n();
        d dVar = new d(getContext());
        RequestParams requestParamsP = RequestParams.p();
        String houyiTrack = null;
        String image = (loginConfigs == null || (newbieBenefits2 = loginConfigs.newbieBenefits) == null) ? null : newbieBenefits2.getImage();
        if (image == null) {
            image = "";
        }
        gVarN.q(dVar, requestParamsP.O0(image).e(true));
        String strJ = ke.i.j(this, "Login_Register", "newUserBenefits", "");
        HashMap map = new HashMap();
        if (loginConfigs != null && (newbieBenefits = loginConfigs.newbieBenefits) != null) {
            houyiTrack = newbieBenefits.getHouyiTrack();
        }
        map.put("houyiTrack", houyiTrack != null ? houyiTrack : "");
        com.aliexpress.sky.user.util.c0.g(getPage(), "Event_EmbededCell_Exposure", strJ, map);
    }

    public final void k3() {
        FragmentManager supportFragmentManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "416947882")) {
            iSurgeon.surgeon$dispatch("416947882", new Object[]{this});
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
        b bVarQ2 = Q2();
        if (bVarQ2 != null) {
            bVarQ2.onLoginRegisterGuideCloseBtnClick();
        }
    }

    public final void l3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1046785031")) {
            iSurgeon.surgeon$dispatch("1046785031", new Object[]{this});
            return;
        }
        z0.d.c().f(this.n);
        r61.b.d(this, getPage(), getSPM_B());
        b bVarQ2 = Q2();
        if (bVarQ2 != null) {
            bVarQ2.onLoginRegisterGuideRegisterBtnClick();
        }
    }

    public final void m3(FragmentActivity fragmentActivity, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "872840425")) {
            iSurgeon.surgeon$dispatch("872840425", new Object[]{this, str, fragmentActivity});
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
        pl.a.h().z(fragmentActivity, str, map, new DefaultSnsContextProvider(getPage()), new f(str));
    }

    public final void n3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1443083532")) {
            iSurgeon.surgeon$dispatch("-1443083532", new Object[]{this});
            return;
        }
        try {
            SkyConfigManager.l().q(false, getSelectedCountryCode(), new g());
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // s61.e
    public final void onActivityCreated(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2089223944")) {
            iSurgeon.surgeon$dispatch("2089223944", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1454745184")) {
            iSurgeon2.surgeon$dispatch("1454745184", new Object[]{this});
        } else {
            LinearLayout linearLayout = this.I;
            if (linearLayout != null) {
                linearLayout.setOnClickListener(new com.aliexpress.component.ahe.view.widgets.i(this, 3));
            }
            LinearLayout linearLayout2 = this.J;
            if (linearLayout2 != null) {
                linearLayout2.setOnClickListener(new l70.b(this, 1));
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-793512150")) {
            iSurgeon3.surgeon$dispatch("-793512150", new Object[]{this});
        } else {
            if (isEnableSelectedCountry()) {
                SkyRegisterCountryCodeViewV2 skyRegisterCountryCodeViewV2 = this.B;
                if (skyRegisterCountryCodeViewV2 != null) {
                    skyRegisterCountryCodeViewV2.setOnCountryClicked(this.P);
                }
                SkyRegisterCountryCodeViewV2 skyRegisterCountryCodeViewV3 = this.B;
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
                SkyRegisterCountryCodeViewV2 skyRegisterCountryCodeViewV4 = this.B;
                if (skyRegisterCountryCodeViewV4 != null) {
                    skyRegisterCountryCodeViewV4.setVisibility(8);
                }
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1826942506")) {
                iSurgeon4.surgeon$dispatch("-1826942506", new Object[]{this});
            } else {
                List<String> listS = SkyConfigManager.l().s(SkyConfigManager.l().o());
                kotlin.jvm.internal.i.e(listS, "getInstance().getValidOn…getInstance().snsConfigs)");
                if (listS.isEmpty()) {
                    LinearLayout linearLayout3 = this.D;
                    if (linearLayout3 != null) {
                        linearLayout3.setVisibility(8);
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.E);
                    arrayList.add(this.F);
                    arrayList.add(this.G);
                    LinearLayout linearLayout4 = this.D;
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
                                skySnsGuideView.setSnsNameColorful(str);
                            }
                            if (skySnsGuideView != null) {
                                skySnsGuideView.setSnsClickListener(this.O);
                            }
                        } else if (skySnsGuideView != null) {
                            skySnsGuideView.setVisibility(8);
                        }
                        i = i2;
                    }
                }
            }
            TextView textView = this.x;
            if (textView != null) {
                textView.setOnClickListener(new x0(this, 7));
            }
            TextView textView2 = this.y;
            if (textView2 != null) {
                textView2.setOnClickListener(new q(this, 4));
            }
            S2(this.C);
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-299290327")) {
            iSurgeon5.surgeon$dispatch("-299290327", new Object[]{this});
        } else if (kotlin.jvm.internal.i.a(getSelectedCountryCode(), "KR")) {
            ImageView imageView = this.u;
            if (imageView != null) {
                imageView.setImageDrawable(getResources().getDrawable(2131234048));
            }
            TextView textView3 = this.v;
            if (textView3 != null) {
                textView3.setTextColor(getResources().getColor(2131101002));
            }
            LinearLayout linearLayout5 = this.w;
            if (linearLayout5 != null) {
                linearLayout5.setBackgroundColor(getResources().getColor(2131101003));
            }
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "-1209443568")) {
            iSurgeon6.surgeon$dispatch("-1209443568", new Object[]{this});
        } else if (kotlin.jvm.internal.i.a(getSelectedCountryCode(), "SA")) {
            TextView textView4 = this.x;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
            TextView textView5 = this.y;
            if (textView5 != null) {
                textView5.setVisibility(0);
            }
        }
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "1626264598")) {
            iSurgeon7.surgeon$dispatch("1626264598", new Object[]{this});
        } else {
            int iB = oi.d.b(getActivity());
            FrameLayout frameLayout = this.o;
            ViewGroup.LayoutParams layoutParams = frameLayout != null ? frameLayout.getLayoutParams() : null;
            if (layoutParams != null) {
                layoutParams.height = m.c(getHostActivity(), 77.0f) + iB;
            }
            FrameLayout frameLayout2 = this.o;
            ViewGroup.LayoutParams layoutParams2 = frameLayout2 != null ? frameLayout2.getLayoutParams() : null;
            kotlin.jvm.internal.i.d(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = -1;
            FrameLayout frameLayout3 = this.o;
            if (frameLayout3 != null) {
                frameLayout3.setPadding(0, iB, 0, 0);
            }
            if (b0.i()) {
                AppCompatTextView appCompatTextView = this.p;
                if (appCompatTextView != null) {
                    appCompatTextView.setText(2131888393);
                }
                AppCompatTextView appCompatTextView2 = this.q;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setText(2131888393);
                }
            }
        }
        n3();
    }

    public final void onActivityResult(int i, int i2, @Nullable Intent intent) {
        LinearLayout linearLayout;
        CountryInfo countryInfoF;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-389952906")) {
            iSurgeon.surgeon$dispatch("-389952906", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), intent});
            return;
        }
        super.onActivityResult(i, i2, intent);
        if (i == this.l) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1601716008")) {
                iSurgeon2.surgeon$dispatch("1601716008", new Object[]{this});
            } else if (Build.VERSION.SDK_INT >= 23 && (linearLayout = this.H) != null) {
                linearLayout.setForeground(null);
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "117417254")) {
                iSurgeon3.surgeon$dispatch("117417254", new Object[]{this, Integer.valueOf(i2), intent});
                return;
            }
            q61.f fVarE = c0.g().e();
            if (fVarE == null || (countryInfoF = fVarE.f(i2, intent)) == null || TextUtils.isEmpty(countryInfoF.countryCode) || TextUtils.isEmpty(getSelectedCountryCode())) {
                return;
            }
            com.aliexpress.sky.user.ui.relocate.a aVar = com.aliexpress.sky.user.ui.relocate.a.a;
            Context context = getContext();
            FragmentManager childFragmentManager = getChildFragmentManager();
            kotlin.jvm.internal.i.e(childFragmentManager, "childFragmentManager");
            String str = countryInfoF.countryCode;
            kotlin.jvm.internal.i.e(str, "countryItem.countryCode");
            aVar.b(context, childFragmentManager, str, new s61.k(this));
        }
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyLoginRegisterGuideBaseFragment, com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment, com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment, s61.e
    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "320872843")) {
            iSurgeon.surgeon$dispatch("320872843", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        try {
            Bundle arguments = getArguments();
            String string = arguments != null ? arguments.getString("source") : null;
            if (string == null) {
                string = "";
            }
            this.L = string;
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("source", this.L);
        com.aliexpress.sky.user.util.c0.h(getPage(), "register_login_guide_exp", linkedHashMap);
    }

    @Override // s61.e
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "601297177")) {
            return (View) iSurgeon.surgeon$dispatch("601297177", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        this.n = new a();
        View viewInflate = layoutInflater.inflate(2131560776, viewGroup, false);
        this.o = (FrameLayout) viewInflate.findViewById(2131366891);
        this.p = viewInflate.findViewById(2131362286);
        this.q = viewInflate.findViewById(2131363662);
        this.r = (FrameLayout) viewInflate.findViewById(2131366897);
        this.s = viewInflate.findViewById(2131365567);
        this.t = viewInflate.findViewById(2131365568);
        this.u = (ImageView) viewInflate.findViewById(2131362287);
        this.v = (TextView) viewInflate.findViewById(2131362289);
        this.w = (LinearLayout) viewInflate.findViewById(2131362288);
        this.x = (TextView) viewInflate.findViewById(2131367600);
        this.y = (TextView) viewInflate.findViewById(2131367601);
        this.z = (LinearLayout) viewInflate.findViewById(2131365217);
        this.A = (TextView) viewInflate.findViewById(2131365218);
        this.B = (SkyRegisterCountryCodeViewV2) viewInflate.findViewById(2131366499);
        this.C = (TextView) viewInflate.findViewById(2131367819);
        this.D = (LinearLayout) viewInflate.findViewById(2131364861);
        this.E = (SkySnsGuideView) viewInflate.findViewById(2131366505);
        this.F = (SkySnsGuideView) viewInflate.findViewById(2131366506);
        this.G = (SkySnsGuideView) viewInflate.findViewById(2131366507);
        this.H = (LinearLayout) viewInflate.findViewById(2131365959);
        this.I = (LinearLayout) viewInflate.findViewById(2131366894);
        this.J = (LinearLayout) viewInflate.findViewById(2131366893);
        this.K = (RelativeLayout) viewInflate.findViewById(2131362123);
        return viewInflate;
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final void onDestroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "288693158")) {
            iSurgeon.surgeon$dispatch("288693158", new Object[]{this});
        } else {
            super.onDestroyView();
            z0.d.c().f(this.n);
        }
    }
}
