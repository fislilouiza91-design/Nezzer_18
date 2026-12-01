package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.sky.auth.user.bean.VerificationCodeInfo;
import com.alibaba.sky.auth.user.pojo.EmailVerifyRequestParams;
import com.alibaba.sky.auth.user.pojo.LoginConfigs;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.auth.user.pojo.PhoneLoginInputParams;
import com.alibaba.sky.auth.user.pojo.PhoneLoginResult;
import com.alibaba.sky.auth.user.pojo.PhoneRegisterParamsCheckInputParams;
import com.alibaba.sky.auth.user.pojo.PhoneVerifyCodeParams;
import com.alibaba.sky.auth.user.pojo.PopularEmailSuffix;
import com.alibaba.sky.auth.user.pojo.RegisterCheckRules;
import com.alibaba.sky.auth.user.pojo.RegisterValidatorList;
import com.alibaba.sky.auth.user.pojo.SaasInfo;
import com.alibaba.sky.auth.user.pojo.inputparams.SMSCodeRequestParam;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.sky.user.manager.SkyConfigManager;
import com.aliexpress.sky.user.pojo.CountryInfo;
import com.aliexpress.sky.user.pojo.CountryItem;
import com.aliexpress.sky.user.ui.SkyVerifyActivity;
import com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment;
import com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment;
import com.aliexpress.sky.user.ui.passkey.MoreWaysToLoginDialog;
import com.aliexpress.sky.user.util.AEWVPasskey;
import com.aliexpress.sky.user.widgets.ChooseLocationDialogFragment;
import com.aliexpress.sky.user.widgets.EmailAutoCompleteEditText;
import com.aliexpress.sky.user.widgets.SkyEditTextForEmailOrPhone;
import com.aliexpress.sky.user.widgets.SkyEditTextForPassword;
import com.aliexpress.sky.user.widgets.SkyPasswordCheckTipText;
import com.aliexpress.sky.user.widgets.SkyRegisterCountryCodeViewV3;
import com.aliexpress.sky.user.widgets.SkySnsGuideView;
import com.alipay.android.phone.mobilesdk.socketcraft.framing.CloseFrame;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.huawei.hms.common.internal.RequestManager;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.lazada.msg.ui.data.model.CardType;
import com.taobao.android.abilitykit.AKAbilityErrorCode;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import com.taobao.dp.http.ResCode;
import com.taobao.orange.OrangeConfig;
import java.io.Serializable;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Properties;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/aliexpress/sky/user/ui/newloginandregister/view/SkyLoginOrRegisterFragment;", "Lcom/aliexpress/sky/user/ui/fragments/SkyBaseTrackFragment;", "Landroid/widget/AdapterView$OnItemSelectedListener;", "", "<init>", "()V", "a", "SkyUser_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSkyLoginOrRegisterFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SkyLoginOrRegisterFragment.kt\ncom/aliexpress/sky/user/ui/newloginandregister/view/SkyLoginOrRegisterFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,2999:1\n1#2:3000\n1864#3,3:3001\n107#4:3004\n79#4,22:3005\n107#4:3027\n79#4,22:3028\n107#4:3050\n79#4,22:3051\n*S KotlinDebug\n*F\n+ 1 SkyLoginOrRegisterFragment.kt\ncom/aliexpress/sky/user/ui/newloginandregister/view/SkyLoginOrRegisterFragment\n*L\n2424#1:3001,3\n894#1:3004\n894#1:3005,22\n1050#1:3027\n1050#1:3028,22\n1051#1:3050\n1051#1:3051,22\n*E\n"})
public final class SkyLoginOrRegisterFragment extends SkyBaseTrackFragment implements AdapterView.OnItemSelectedListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public PhoneVerifyCodeParams A;

    @NotNull
    public final SkyLoginOrRegisterFragment$broadcastReceiver$1 A1;

    @NotNull
    public String B;

    @NotNull
    public final f B1;

    @NotNull
    public String C;

    @Nullable
    public AppCompatSpinner C0;

    @NotNull
    public final com.aliexpress.android.aeaicart.ui.floor.k C1;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;

    @NotNull
    public String I;
    public boolean J;

    @Nullable
    public LinearLayout K;

    @Nullable
    public ImageView L;

    @Nullable
    public TextView M;

    @Nullable
    public LinearLayout N;

    @Nullable
    public TextView O;

    @Nullable
    public TextView P;

    @Nullable
    public SkyRegisterCountryCodeViewV3 Q;

    @Nullable
    public SkyRegisterCountryCodeViewV3 R;

    @Nullable
    public EmailAutoCompleteEditText R0;

    @Nullable
    public SkyEditTextForEmailOrPhone S;

    @Nullable
    public TextView S0;

    @Nullable
    public SkyEditTextForPassword T;

    @Nullable
    public LinearLayout T0;

    @Nullable
    public LinearLayout U0;

    @Nullable
    public View V;

    @Nullable
    public LinearLayout V0;

    @Nullable
    public View W;

    @Nullable
    public View W0;

    @Nullable
    public TextView X;

    @Nullable
    public TextView X0;

    @Nullable
    public LinearLayout Y;

    @Nullable
    public TextView Y0;

    @Nullable
    public AppCompatTextView Z;

    @Nullable
    public TextView Z0;

    @Nullable
    public TextView a1;

    @Nullable
    public LinearLayout b1;

    @Nullable
    public AppCompatSpinner c0;

    @Nullable
    public TextView c1;

    @Nullable
    public RelativeLayout d1;

    @Nullable
    public RelativeLayout e1;

    @Nullable
    public TextView f1;

    @Nullable
    public CheckBox g1;
    public boolean h;

    @Nullable
    public ProgressBar h1;
    public boolean i;

    @Nullable
    public FrameLayout i1;
    public boolean j;

    @Nullable
    public ConstraintLayout j1;
    public boolean k;

    @Nullable
    public LinearLayout k1;

    @Nullable
    public RemoteImageView l1;

    @Nullable
    public LinearLayout m1;

    @Nullable
    public TextView n1;

    @Nullable
    public TextView o1;

    @Nullable
    public LinearLayout p1;

    @Nullable
    public SkySnsGuideView q1;

    @NotNull
    public final Pattern r;

    @Nullable
    public SkySnsGuideView r1;
    public final int s;

    @Nullable
    public SkySnsGuideView s1;

    @Nullable
    public y61.c t;

    @Nullable
    public SkySnsGuideView t1;

    @NotNull
    public final Handler u;

    @Nullable
    public SkySnsGuideView u1;

    @Nullable
    public m61.d v;

    @Nullable
    public a v1;
    public int w;
    public final boolean w1;

    @Nullable
    public CountryItem x;

    @Nullable
    public com.aliexpress.sky.user.ui.passkey.a.InterfaceC0008a x1;

    @Nullable
    public b71.a y;

    @NotNull
    public final ArrayList<SkyPasswordCheckTipText> y1;

    @NotNull
    public String z;

    @NotNull
    public final w z1;
    public boolean l = true;

    @NotNull
    public final String m = "https://accounts.aliexpress.com/user/company/forget_password_input_email.htm?isBuyer=true";

    @NotNull
    public String n = "";

    @NotNull
    public String o = "";

    @NotNull
    public ArrayList<String> p = kotlin.collections.r.c(new String[]{"@gmail.com", "@hotmail.com", "@yahoo.com", "@outlook.com"});
    public final String q = "SkyLoginOrRegisterFragment";

    public final class a implements z0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public static void a(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, Object[] objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-691665752")) {
                iSurgeon.surgeon$dispatch("-691665752", new Object[]{skyLoginOrRegisterFragment, objArr});
                return;
            }
            y61.c cVar = skyLoginOrRegisterFragment.t;
            if (cVar != null) {
                Object obj = objArr[0];
                kotlin.jvm.internal.i.d(obj, "null cannot be cast to non-null type kotlin.String");
                cVar.j((String) obj);
            }
        }

        @Nullable
        public final z0.c onEvent(int i, @NotNull z0.a aVar, @NotNull Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "711896459")) {
                return (z0.c) iSurgeon.surgeon$dispatch("711896459", new Object[]{this, Integer.valueOf(i), aVar, objArr});
            }
            if (i != 3005 || !(objArr[0] instanceof String)) {
                return null;
            }
            SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = SkyLoginOrRegisterFragment.this;
            skyLoginOrRegisterFragment.a.post(new z(skyLoginOrRegisterFragment, objArr, 0));
            return null;
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public static void a(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, PopularEmailSuffix popularEmailSuffix) {
            List list;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-885402498")) {
                iSurgeon.surgeon$dispatch("-885402498", new Object[]{skyLoginOrRegisterFragment, popularEmailSuffix});
                return;
            }
            kotlin.jvm.internal.i.f(skyLoginOrRegisterFragment, "this$0");
            if (!skyLoginOrRegisterFragment.isAdded() || (list = popularEmailSuffix.popularEmailSuffixes) == null || list.size() <= 0) {
                return;
            }
            ArrayList<String> arrayList = new ArrayList<>();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                arrayList.add("@" + ((String) list.get(i)));
            }
            if (arrayList.size() > 0) {
                skyLoginOrRegisterFragment.X3(arrayList);
                EmailAutoCompleteEditText emailAutoCompleteEditText = skyLoginOrRegisterFragment.R0;
                if (emailAutoCompleteEditText != null) {
                    emailAutoCompleteEditText.refreshData(skyLoginOrRegisterFragment.w3());
                }
            }
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1611859217")) {
                iSurgeon.surgeon$dispatch("-1611859217", new Object[]{this});
            }
        }

        public final void c(@Nullable PopularEmailSuffix popularEmailSuffix) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1128054611")) {
                iSurgeon.surgeon$dispatch("1128054611", new Object[]{this, popularEmailSuffix});
            } else {
                SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = SkyLoginOrRegisterFragment.this;
                skyLoginOrRegisterFragment.a.post(new com.aliexpress.adc.prefetch.html.g(skyLoginOrRegisterFragment, popularEmailSuffix, 1));
            }
        }
    }

    public static final class c implements ViewTreeObserver.OnPreDrawListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1558707256")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1558707256", new Object[]{this})).booleanValue();
            }
            SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = SkyLoginOrRegisterFragment.this;
            SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone = skyLoginOrRegisterFragment.S;
            if (skyEditTextForEmailOrPhone != null) {
                skyEditTextForEmailOrPhone.getViewTreeObserver().removeOnPreDrawListener(this);
                AppCompatAutoCompleteTextView appCompatAutoCompleteTextView = skyLoginOrRegisterFragment.R0;
                if (appCompatAutoCompleteTextView != null) {
                    appCompatAutoCompleteTextView.setDropDownWidth(skyEditTextForEmailOrPhone.getWidth());
                }
            }
            return true;
        }
    }

    public static final class d extends ClickableSpan {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String b;

        public d(String str) {
            this.b = str;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2021143118")) {
                iSurgeon.surgeon$dispatch("2021143118", new Object[]{this, view});
                return;
            }
            kotlin.jvm.internal.i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
            q61.g gVarF = com.aliexpress.sky.user.manager.c0.g().f();
            SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = SkyLoginOrRegisterFragment.this;
            if (gVarF != null) {
                gVarF.i(skyLoginOrRegisterFragment.getPage(), "Agreement_Click");
            }
            Activity activity = skyLoginOrRegisterFragment.getActivity();
            if (activity != null) {
                q61.h hVarH = com.aliexpress.sky.user.manager.c0.g().h();
                String str = this.b;
                if (hVarH != null) {
                    hVarH.k(activity, str);
                    return;
                }
                Intent intentB = android.taobao.windvane.jsbridge.api.c.b(CommonConstant.ACTION.HWID_SCHEME_URL);
                intentB.setData(Uri.parse(str));
                if (intentB.resolveActivity(activity.getPackageManager()) != null) {
                    skyLoginOrRegisterFragment.startActivity(intentB);
                }
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public final void updateDrawState(@NotNull TextPaint textPaint) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "888710697")) {
                iSurgeon.surgeon$dispatch("888710697", new Object[]{this, textPaint});
                return;
            }
            kotlin.jvm.internal.i.f(textPaint, "ds");
            SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = SkyLoginOrRegisterFragment.this;
            if (skyLoginOrRegisterFragment.i) {
                textPaint.setColor(skyLoginOrRegisterFragment.getResources().getColor(2131101000));
                textPaint.setUnderlineText(true);
            } else {
                textPaint.setColor(skyLoginOrRegisterFragment.getResources().getColor(2131101014));
                textPaint.setUnderlineText(false);
            }
        }
    }

    public static final class e extends ClickableSpan {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String b;

        public e(String str) {
            this.b = str;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "11039277")) {
                iSurgeon.surgeon$dispatch("11039277", new Object[]{this, view});
                return;
            }
            kotlin.jvm.internal.i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
            FragmentActivity activity = SkyLoginOrRegisterFragment.this.getActivity();
            if (activity != null) {
                Nav.d(activity).z(this.b);
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public final void updateDrawState(@NotNull TextPaint textPaint) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-812029782")) {
                iSurgeon.surgeon$dispatch("-812029782", new Object[]{this, textPaint});
                return;
            }
            kotlin.jvm.internal.i.f(textPaint, "ds");
            SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = SkyLoginOrRegisterFragment.this;
            if (skyLoginOrRegisterFragment.i) {
                textPaint.setColor(skyLoginOrRegisterFragment.getResources().getColor(2131101000));
                textPaint.setUnderlineText(true);
            } else {
                textPaint.setColor(skyLoginOrRegisterFragment.getResources().getColor(2131101014));
                textPaint.setUnderlineText(false);
            }
        }
    }

    public static final class f implements SkySnsGuideView.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public f() {
        }

        @Override // com.aliexpress.sky.user.widgets.SkySnsGuideView.a
        public final void a(@NotNull String str) {
            y61.c cVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-752618097")) {
                iSurgeon.surgeon$dispatch("-752618097", new Object[]{this, str});
                return;
            }
            kotlin.jvm.internal.i.f(str, "snsName");
            z0.d dVarC = z0.d.c();
            SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = SkyLoginOrRegisterFragment.this;
            dVarC.f(skyLoginOrRegisterFragment.v1);
            if (skyLoginOrRegisterFragment.getActivity() == null || (cVar = skyLoginOrRegisterFragment.t) == null) {
                return;
            }
            cVar.l(str);
        }
    }

    public static final class g implements zl.j<RegisterCheckRules> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public g() {
        }

        public static void a(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, RegisterCheckRules registerCheckRules) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1987522606")) {
                iSurgeon.surgeon$dispatch("1987522606", new Object[]{skyLoginOrRegisterFragment, registerCheckRules});
            } else {
                kotlin.jvm.internal.i.f(skyLoginOrRegisterFragment, "this$0");
                SkyLoginOrRegisterFragment.j3(skyLoginOrRegisterFragment, registerCheckRules);
            }
        }

        public final void onFailed(int i, @NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-378378867")) {
                iSurgeon.surgeon$dispatch("-378378867", new Object[]{this, Integer.valueOf(i), str});
            } else {
                kotlin.jvm.internal.i.f(str, "errMsg");
            }
        }

        public final void onSuccess(Object obj) {
            RegisterCheckRules registerCheckRules = (RegisterCheckRules) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-178974906")) {
                iSurgeon.surgeon$dispatch("-178974906", new Object[]{this, registerCheckRules});
            } else {
                SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = SkyLoginOrRegisterFragment.this;
                skyLoginOrRegisterFragment.a.post(new aa0.g0(skyLoginOrRegisterFragment, registerCheckRules, 4));
            }
        }
    }

    public static final class h implements SkyBusinessFragment.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String b;

        public h(String str) {
            this.b = str;
        }

        @Override // com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment.b
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "431443077")) {
                iSurgeon.surgeon$dispatch("431443077", new Object[]{this});
            } else {
                SkyLoginOrRegisterFragment.this.H2(this.b);
            }
        }

        @Override // com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment.b
        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-64332599")) {
                iSurgeon.surgeon$dispatch("-64332599", new Object[]{this});
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.aliexpress.sky.user.ui.newloginandregister.view.w] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment$broadcastReceiver$1] */
    public SkyLoginOrRegisterFragment() {
        Pattern patternCompile = Pattern.compile("[0-9]*");
        kotlin.jvm.internal.i.e(patternCompile, "compile(\"[0-9]*\")");
        this.r = patternCompile;
        this.s = 1002;
        this.u = new Handler(Looper.getMainLooper());
        this.z = "";
        this.B = "";
        this.C = "";
        this.D = true;
        this.F = true;
        this.I = "";
        this.w1 = com.aliexpress.sky.user.util.b.e();
        this.y1 = new ArrayList<>();
        this.z1 = new com.aliexpress.service.eventcenter.a() { // from class: com.aliexpress.sky.user.ui.newloginandregister.view.w
            public final void onEventHandler(EventBean eventBean) {
                SkyLoginOrRegisterFragment.c3(this.a, eventBean);
            }
        };
        this.A1 = new BroadcastReceiver() { // from class: com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment$broadcastReceiver$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.content.BroadcastReceiver
            public void onReceive(@NotNull Context context, @NotNull Intent intent) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1742995533")) {
                    iSurgeon.surgeon$dispatch("-1742995533", new Object[]{this, context, intent});
                    return;
                }
                kotlin.jvm.internal.i.f(context, "context");
                kotlin.jvm.internal.i.f(intent, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
                if ("BROADCAST_REGISTER_EMAIL_CPF_VERIFY_REGISTER_SUCCESS".equals(intent.getAction())) {
                    try {
                        LoginInfo serializableExtra = intent.getSerializableExtra("bundle_key_login_info");
                        kotlin.jvm.internal.i.d(serializableExtra, "null cannot be cast to non-null type com.alibaba.sky.auth.user.pojo.LoginInfo");
                        SkyLoginOrRegisterFragment.k3(this.this$0, serializableExtra, false);
                    } catch (Exception e2) {
                        if (e2.getMessage() != null) {
                            String str = this.this$0.q;
                        }
                        dm.j.a("SkyLoginOrRegisterFragment_OnReceive_Error", e2);
                    }
                }
            }
        };
        this.B1 = new f();
        this.C1 = new com.aliexpress.android.aeaicart.ui.floor.k(this, 4);
    }

    public static void O2(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1697692240")) {
            iSurgeon.surgeon$dispatch("-1697692240", new Object[]{skyLoginOrRegisterFragment, view});
            return;
        }
        SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone = skyLoginOrRegisterFragment.S;
        String strValueOf = String.valueOf(skyEditTextForEmailOrPhone != null ? skyEditTextForEmailOrPhone.getText() : null);
        int length = strValueOf.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = kotlin.jvm.internal.i.h(strValueOf.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        String str = skyLoginOrRegisterFragment.E3(strValueOf.subSequence(i, length + 1).toString()) ? "mobile" : "email";
        FragmentActivity activity = skyLoginOrRegisterFragment.getActivity();
        if (activity != null) {
            new MoreWaysToLoginDialog(activity, str, new v0(skyLoginOrRegisterFragment)).show(activity.getSupportFragmentManager(), "trouble_more_ways_login_dialog");
        }
    }

    public static void P2(DialogInterface dialogInterface, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "221655846")) {
            iSurgeon.surgeon$dispatch("221655846", new Object[]{dialogInterface, Integer.valueOf(i)});
        } else if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
    }

    public static void Q2(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-795084819")) {
            iSurgeon.surgeon$dispatch("-795084819", new Object[]{skyLoginOrRegisterFragment, view});
        } else {
            com.aliexpress.sky.user.util.c0.n(skyLoginOrRegisterFragment.getPage(), "AEMember_signin_phone_sms_clk", ke.i.j(skyLoginOrRegisterFragment, skyLoginOrRegisterFragment.getSPM_B(), "smssignin", ""), null);
            skyLoginOrRegisterFragment.d4("PhoneSMSLogin", skyLoginOrRegisterFragment.k);
        }
    }

    public static void R2(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "612913878")) {
            iSurgeon.surgeon$dispatch("612913878", new Object[]{skyLoginOrRegisterFragment, view});
            return;
        }
        y61.c cVar = skyLoginOrRegisterFragment.t;
        if (cVar != null) {
            cVar.m(skyLoginOrRegisterFragment.o, true);
        }
    }

    public static void S2(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1743700503")) {
            iSurgeon.surgeon$dispatch("1743700503", new Object[]{skyLoginOrRegisterFragment, view});
            return;
        }
        SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone = skyLoginOrRegisterFragment.S;
        if (skyEditTextForEmailOrPhone != null) {
            skyEditTextForEmailOrPhone.clearFocus();
        }
        SkyEditTextForPassword skyEditTextForPassword = skyLoginOrRegisterFragment.T;
        if (skyEditTextForPassword != null) {
            skyEditTextForPassword.clearFocus();
        }
    }

    public static void T2(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, View view) {
        LinearLayout linearLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1340027798")) {
            iSurgeon.surgeon$dispatch("-1340027798", new Object[]{skyLoginOrRegisterFragment, view});
            return;
        }
        com.aliexpress.sky.user.util.c0.n(skyLoginOrRegisterFragment.getPage(), "AEMember_register_signin_location_clk", ke.i.j(skyLoginOrRegisterFragment, skyLoginOrRegisterFragment.getSPM_B(), FirebaseAnalytics.Param.LOCATION, ""), null);
        q61.f fVarE = com.aliexpress.sky.user.manager.c0.g().e();
        if (fVarE != null) {
            String selectedCountryCode = skyLoginOrRegisterFragment.getSelectedCountryCode();
            kotlin.jvm.internal.i.e(selectedCountryCode, "selectedCountryCode");
            fVarE.d(skyLoginOrRegisterFragment, skyLoginOrRegisterFragment.s, selectedCountryCode);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1665148049")) {
            iSurgeon2.surgeon$dispatch("-1665148049", new Object[]{skyLoginOrRegisterFragment});
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 23 && (linearLayout = skyLoginOrRegisterFragment.K) != null) {
                com.aliexpress.module.cart.widget.p.b(linearLayout, new ColorDrawable(Color.parseColor("#B3191919")));
            }
        } catch (Exception e2) {
            dm.j.a("SkyLoginOrRegisterFragment_ShowDimForeground_Error", e2);
        }
    }

    public static void U2(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1932956234")) {
            iSurgeon.surgeon$dispatch("1932956234", new Object[]{skyLoginOrRegisterFragment, view});
            return;
        }
        SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone = skyLoginOrRegisterFragment.S;
        String strValueOf = String.valueOf(skyEditTextForEmailOrPhone != null ? skyEditTextForEmailOrPhone.getText() : null);
        int length = strValueOf.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = kotlin.jvm.internal.i.h(strValueOf.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        skyLoginOrRegisterFragment.o = ah1.e.c(length, 1, i, strValueOf);
        SkyEditTextForPassword skyEditTextForPassword = skyLoginOrRegisterFragment.T;
        String strValueOf2 = String.valueOf(skyEditTextForPassword != null ? skyEditTextForPassword.getText() : null);
        int length2 = strValueOf2.length() - 1;
        int i2 = 0;
        boolean z3 = false;
        while (i2 <= length2) {
            boolean z4 = kotlin.jvm.internal.i.h(strValueOf2.charAt(!z3 ? i2 : length2), 32) <= 0;
            if (z3) {
                if (!z4) {
                    break;
                } else {
                    length2--;
                }
            } else if (z4) {
                i2++;
            } else {
                z3 = true;
            }
        }
        skyLoginOrRegisterFragment.n = ah1.e.c(length2, 1, i2, strValueOf2);
        if (!skyLoginOrRegisterFragment.D) {
            skyLoginOrRegisterFragment.M3();
            if (skyLoginOrRegisterFragment.E) {
                SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone2 = skyLoginOrRegisterFragment.S;
                if (skyLoginOrRegisterFragment.E3(skyEditTextForEmailOrPhone2 != null ? skyEditTextForEmailOrPhone2.getText() : null)) {
                    com.aliexpress.sky.user.util.c0.n(skyLoginOrRegisterFragment.getPage(), "AEMember_register_phone_register_clk", ke.i.j(skyLoginOrRegisterFragment, skyLoginOrRegisterFragment.getSPM_B(), "button", ""), null);
                } else {
                    com.aliexpress.sky.user.util.c0.n(skyLoginOrRegisterFragment.getPage(), "AEMember_register_email_register_clk", ke.i.j(skyLoginOrRegisterFragment, skyLoginOrRegisterFragment.getSPM_B(), "button", ""), null);
                }
                yl.i1 i1VarA = yl.i1.b.a();
                if (i1VarA != null) {
                    String selectedCountryCode = skyLoginOrRegisterFragment.getSelectedCountryCode();
                    kotlin.jvm.internal.i.e(selectedCountryCode, "selectedCountryCode");
                    SkyEditTextForPassword skyEditTextForPassword2 = skyLoginOrRegisterFragment.T;
                    i1VarA.d(selectedCountryCode, skyEditTextForPassword2 != null ? skyEditTextForPassword2.getText() : null, new o0(skyLoginOrRegisterFragment));
                    return;
                }
                return;
            }
            SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone3 = skyLoginOrRegisterFragment.S;
            if (!skyLoginOrRegisterFragment.E3(skyEditTextForEmailOrPhone3 != null ? skyEditTextForEmailOrPhone3.getText() : null)) {
                com.aliexpress.sky.user.util.c0.n(skyLoginOrRegisterFragment.getPage(), "AEMember_signin_email_signin_clk", ke.i.j(skyLoginOrRegisterFragment, skyLoginOrRegisterFragment.getSPM_B(), "button", ""), null);
                SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone4 = skyLoginOrRegisterFragment.S;
                String text = skyEditTextForEmailOrPhone4 != null ? skyEditTextForEmailOrPhone4.getText() : null;
                SkyEditTextForPassword skyEditTextForPassword3 = skyLoginOrRegisterFragment.T;
                String text2 = skyEditTextForPassword3 != null ? skyEditTextForPassword3.getText() : null;
                pl.a.h().p(text, text2, "", "", ne.a.c(skyLoginOrRegisterFragment.getActivity()), new s0(skyLoginOrRegisterFragment, text, text2));
                return;
            }
            com.aliexpress.sky.user.util.c0.n(skyLoginOrRegisterFragment.getPage(), "AEMember_signin_phone_signin_clk", ke.i.j(skyLoginOrRegisterFragment, skyLoginOrRegisterFragment.getSPM_B(), "button", ""), null);
            PhoneLoginInputParams phoneLoginInputParams = new PhoneLoginInputParams();
            CountryItem countryItem = skyLoginOrRegisterFragment.x;
            if (com.aliexpress.service.utils.x.c(countryItem != null ? countryItem.countryNumber : null)) {
                SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone5 = skyLoginOrRegisterFragment.S;
                phoneLoginInputParams.loginAccount = skyEditTextForEmailOrPhone5 != null ? skyEditTextForEmailOrPhone5.getText() : null;
            } else {
                StringBuilder sb = new StringBuilder();
                CountryItem countryItem2 = skyLoginOrRegisterFragment.x;
                sb.append(countryItem2 != null ? countryItem2.countryNumber : null);
                sb.append('-');
                SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone6 = skyLoginOrRegisterFragment.S;
                sb.append(skyEditTextForEmailOrPhone6 != null ? skyEditTextForEmailOrPhone6.getText() : null);
                phoneLoginInputParams.loginAccount = sb.toString();
            }
            SkyEditTextForPassword skyEditTextForPassword4 = skyLoginOrRegisterFragment.T;
            phoneLoginInputParams.password = skyEditTextForPassword4 != null ? skyEditTextForPassword4.getText() : null;
            phoneLoginInputParams.ncToken = "";
            phoneLoginInputParams.ncSessionId = "";
            phoneLoginInputParams.ncSig = "";
            pl.a.h().s(skyLoginOrRegisterFragment.getContext(), phoneLoginInputParams, new q0(skyLoginOrRegisterFragment, phoneLoginInputParams));
            return;
        }
        y61.c cVar = skyLoginOrRegisterFragment.t;
        if (cVar != null && cVar.e()) {
            skyLoginOrRegisterFragment.k = false;
            y61.c cVar2 = skyLoginOrRegisterFragment.t;
            if (cVar2 != null) {
                cVar2.k(skyLoginOrRegisterFragment, skyLoginOrRegisterFragment.getSPM_B(), skyLoginOrRegisterFragment.getPage());
                return;
            }
            return;
        }
        skyLoginOrRegisterFragment.k = true;
        String strJ = ke.i.j(skyLoginOrRegisterFragment, skyLoginOrRegisterFragment.getSPM_B(), "button", "");
        HashMap map = new HashMap();
        SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone7 = skyLoginOrRegisterFragment.S;
        if (skyLoginOrRegisterFragment.E3(skyEditTextForEmailOrPhone7 != null ? skyEditTextForEmailOrPhone7.getText() : null)) {
            map.put("type", "phone");
        } else {
            SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone8 = skyLoginOrRegisterFragment.S;
            if (com.aliexpress.service.utils.x.d(skyEditTextForEmailOrPhone8 != null ? skyEditTextForEmailOrPhone8.getText() : null)) {
                map.put("type", "email");
            } else {
                map.put("type", "other");
            }
        }
        com.aliexpress.sky.user.util.c0.n(skyLoginOrRegisterFragment.getPage(), "AEMember_register_signin_continue_clk", strJ, map);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1880154126")) {
            iSurgeon2.surgeon$dispatch("1880154126", new Object[]{skyLoginOrRegisterFragment});
            return;
        }
        skyLoginOrRegisterFragment.M3();
        SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone9 = skyLoginOrRegisterFragment.S;
        if (!skyLoginOrRegisterFragment.E3(skyEditTextForEmailOrPhone9 != null ? skyEditTextForEmailOrPhone9.getText() : null)) {
            SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone10 = skyLoginOrRegisterFragment.S;
            if (!com.aliexpress.service.utils.x.d(skyEditTextForEmailOrPhone10 != null ? skyEditTextForEmailOrPhone10.getText() : null)) {
                skyLoginOrRegisterFragment.K3();
                return;
            }
        } else if (!com.aliexpress.sky.user.manager.b0.e().b(skyLoginOrRegisterFragment.getSelectedCountryCode())) {
            skyLoginOrRegisterFragment.K3();
            return;
        }
        SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone11 = skyLoginOrRegisterFragment.S;
        String text3 = skyEditTextForEmailOrPhone11 != null ? skyEditTextForEmailOrPhone11.getText() : null;
        SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone12 = skyLoginOrRegisterFragment.S;
        if (skyLoginOrRegisterFragment.E3(skyEditTextForEmailOrPhone12 != null ? skyEditTextForEmailOrPhone12.getText() : null)) {
            StringBuilder sb2 = new StringBuilder();
            CountryItem countryItem3 = skyLoginOrRegisterFragment.x;
            sb2.append(countryItem3 != null ? countryItem3.countryNumber : null);
            sb2.append('-');
            sb2.append(text3);
            text3 = sb2.toString();
        }
        yl.d.c().f(text3, new d0(skyLoginOrRegisterFragment));
    }

    public static void V2(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, CompoundButton compoundButton, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-844628026")) {
            iSurgeon.surgeon$dispatch("-844628026", new Object[]{skyLoginOrRegisterFragment, compoundButton, Boolean.valueOf(z)});
            return;
        }
        m61.d dVar = skyLoginOrRegisterFragment.v;
        if (dVar != null) {
            dVar.onSmsRadioClicked(z);
        }
    }

    public static void W2(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1023264023")) {
            iSurgeon.surgeon$dispatch("-1023264023", new Object[]{skyLoginOrRegisterFragment, view});
            return;
        }
        m61.d dVar = skyLoginOrRegisterFragment.v;
        if (dVar != null) {
            dVar.onLoginRegisterCloseBtnClick();
        }
    }

    public static void X2(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "324727616")) {
            iSurgeon.surgeon$dispatch("324727616", new Object[]{skyLoginOrRegisterFragment, view});
        } else {
            skyLoginOrRegisterFragment.a4();
        }
    }

    public static void Y2(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1238309227")) {
            iSurgeon.surgeon$dispatch("1238309227", new Object[]{skyLoginOrRegisterFragment, view});
            return;
        }
        try {
            ForgetPasswordV2Fragment forgetPasswordV2Fragment = new ForgetPasswordV2Fragment();
            forgetPasswordV2Fragment.O2(new t0(skyLoginOrRegisterFragment, forgetPasswordV2Fragment));
            FragmentManager parentFragmentManager = skyLoginOrRegisterFragment.getParentFragmentManager();
            if (parentFragmentManager != null) {
                com.aliexpress.sky.user.util.c0.o(skyLoginOrRegisterFragment.getPage(), "trouble_signning_in_clk", null);
                forgetPasswordV2Fragment.show(parentFragmentManager, ForgetPasswordV2Fragment.i.a());
            }
        } catch (Exception e2) {
            dm.j.a("SkyLoginOrRegisterFragment_Click_Error", e2);
        }
    }

    public static void Z2(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-566905615")) {
            iSurgeon.surgeon$dispatch("-566905615", new Object[]{skyLoginOrRegisterFragment, view});
            return;
        }
        CheckBox checkBox = skyLoginOrRegisterFragment.g1;
        boolean zIsChecked = checkBox != null ? checkBox.isChecked() : false;
        CheckBox checkBox2 = skyLoginOrRegisterFragment.g1;
        if (checkBox2 == null) {
            return;
        }
        checkBox2.setChecked(!zIsChecked);
    }

    public static void a3(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1420480168")) {
            iSurgeon.surgeon$dispatch("-1420480168", new Object[]{skyLoginOrRegisterFragment, view});
            return;
        }
        m61.d dVar = skyLoginOrRegisterFragment.v;
        if (dVar != null) {
            dVar.onLoginRegisterCloseBtnClick();
        }
    }

    public static void b3(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2140916648")) {
            iSurgeon.surgeon$dispatch("2140916648", new Object[]{skyLoginOrRegisterFragment, view});
            return;
        }
        m61.d dVar = skyLoginOrRegisterFragment.v;
        if (dVar != null) {
            dVar.onLoginRegisterCloseBtnClick();
        }
    }

    public static void c3(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, EventBean eventBean) {
        m61.d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "13071084")) {
            iSurgeon.surgeon$dispatch("13071084", new Object[]{skyLoginOrRegisterFragment, eventBean});
            return;
        }
        EventType eventType = eventBean.eventType;
        if (eventType == null || !eventType.name.equals("RegisterVerifyEvent")) {
            return;
        }
        int i = eventBean.eventType.id;
        if (i == 10000) {
            String string = eventBean.getObject().toString();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "237680878")) {
                iSurgeon2.surgeon$dispatch("237680878", new Object[]{skyLoginOrRegisterFragment, string});
                return;
            } else {
                pl.a.h().d(skyLoginOrRegisterFragment.o, skyLoginOrRegisterFragment.n, skyLoginOrRegisterFragment.getSelectedCountryCode(), skyLoginOrRegisterFragment.C, skyLoginOrRegisterFragment.B, string, new HashMap(), new b0(skyLoginOrRegisterFragment));
                return;
            }
        }
        if (i == 10001) {
            String string2 = eventBean.getObject().toString();
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-711018044")) {
                iSurgeon3.surgeon$dispatch("-711018044", new Object[]{skyLoginOrRegisterFragment, string2});
                return;
            }
            pl.a aVarH = pl.a.h();
            String str = skyLoginOrRegisterFragment.o;
            String strC = ne.a.c(skyLoginOrRegisterFragment.getActivity());
            a0 a0Var = new a0(skyLoginOrRegisterFragment);
            y61.c cVar = skyLoginOrRegisterFragment.t;
            aVarH.q(str, "", string2, strC, a0Var, cVar != null ? cVar.g() : null);
            return;
        }
        if (i == 1004) {
            m61.d dVar2 = skyLoginOrRegisterFragment.v;
            if (dVar2 != null) {
                Object object = eventBean.getObject();
                kotlin.jvm.internal.i.d(object, "null cannot be cast to non-null type com.alibaba.sky.auth.user.pojo.LoginInfo");
                dVar2.onPhoneRegisterSuccess((LoginInfo) object);
                return;
            }
            return;
        }
        if (i != 1005 || (dVar = skyLoginOrRegisterFragment.v) == null) {
            return;
        }
        Object object2 = eventBean.getObject();
        kotlin.jvm.internal.i.d(object2, "null cannot be cast to non-null type com.alibaba.sky.auth.user.pojo.LoginInfo");
        dVar.onSmsLoginVerifySuccess((LoginInfo) object2);
    }

    public static void d3(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1676099737")) {
            iSurgeon.surgeon$dispatch("-1676099737", new Object[]{skyLoginOrRegisterFragment, view});
        } else {
            skyLoginOrRegisterFragment.a4();
        }
    }

    public static void e3(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1925871444")) {
            iSurgeon.surgeon$dispatch("-1925871444", new Object[]{skyLoginOrRegisterFragment, view});
            return;
        }
        try {
            if (skyLoginOrRegisterFragment.J) {
                return;
            }
            skyLoginOrRegisterFragment.J = true;
            SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone = skyLoginOrRegisterFragment.S;
            if (skyLoginOrRegisterFragment.E3(skyEditTextForEmailOrPhone != null ? skyEditTextForEmailOrPhone.getText() : null)) {
                com.aliexpress.sky.user.util.c0.n(skyLoginOrRegisterFragment.getPage(), "AEMember_signin_phone_forgotpassword_clk", ke.i.j(skyLoginOrRegisterFragment, skyLoginOrRegisterFragment.getSPM_B(), "forgotpassword", ""), null);
            } else {
                com.aliexpress.sky.user.util.c0.n(skyLoginOrRegisterFragment.getPage(), "AEMember_signin_email_forgotpassword_clk", ke.i.j(skyLoginOrRegisterFragment, skyLoginOrRegisterFragment.getSPM_B(), "forgotpassword", ""), null);
            }
            pl.a.h().l(new u0(skyLoginOrRegisterFragment));
        } catch (Exception e2) {
            skyLoginOrRegisterFragment.J = false;
            com.aliexpress.service.utils.l.d("", e2, new Object[0]);
            dm.j.a("SkyLoginOrRegisterFragment_Error", e2);
        }
    }

    public static final void f3(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, int i, String str, VerificationCodeInfo verificationCodeInfo, Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1076591761")) {
            iSurgeon.surgeon$dispatch("1076591761", new Object[]{skyLoginOrRegisterFragment, Integer.valueOf(i), str, verificationCodeInfo, serializable});
        }
        SkyEditTextForPassword skyEditTextForPassword = skyLoginOrRegisterFragment.T;
        if (skyEditTextForPassword != null) {
            skyEditTextForPassword.onWarning();
        }
        switch (i) {
            case AKAbilityErrorCode.ABILITY_ERROR_INPUT_ERROR /* 10002 */:
                skyLoginOrRegisterFragment.F2(2131890963, 1);
                break;
            case CardType.SINGLE_GOOD /* 10003 */:
                String string = skyLoginOrRegisterFragment.getString(2131890968);
                kotlin.jvm.internal.i.e(string, "getString(R.string.skyus…count_password_incorrect)");
                skyLoginOrRegisterFragment.b4(string, false, true);
                break;
            case 10004:
            case AKAbilityErrorCode.ABILITY_ERROR_CODE_TOAST_ERROR /* 10005 */:
            default:
                skyLoginOrRegisterFragment.F2(2131890993, 1);
                break;
            case 10006:
                skyLoginOrRegisterFragment.F2(2131890992, 1);
                break;
            case 10007:
                com.aliexpress.sky.user.util.h.f(skyLoginOrRegisterFragment.getActivity(), str);
                break;
            case 10008:
                com.aliexpress.sky.user.util.h.f(skyLoginOrRegisterFragment.getActivity(), str);
                break;
            case 10009:
                skyLoginOrRegisterFragment.F2(2131891106, 1);
                break;
            case 10010:
                skyLoginOrRegisterFragment.F2(2131890963, 1);
                break;
            case 10011:
                skyLoginOrRegisterFragment.K2(2131890971, 2131890972, new i0());
                break;
            case RequestManager.NOTIFY_CONNECT_FAILED /* 10012 */:
                skyLoginOrRegisterFragment.Z3(str);
                break;
            case 10013:
                com.aliexpress.sky.user.util.h.f(skyLoginOrRegisterFragment.getActivity(), str);
                break;
            case AKAbilityErrorCode.ABILITY_ERROR_CODE_SEND_MSG_ABILITY_ERROR /* 10014 */:
                skyLoginOrRegisterFragment.b4(str, false, true);
                break;
            case AKAbilityErrorCode.ABILITY_ERROR_CODE_INVALID_PARAM_ERROR /* 10015 */:
                if (skyLoginOrRegisterFragment.getActivity() != null) {
                    FragmentActivity activity = skyLoginOrRegisterFragment.getActivity();
                    if ((activity != null ? activity.getSupportFragmentManager() : null) != null) {
                        FragmentActivity activity2 = skyLoginOrRegisterFragment.getActivity();
                        com.aliexpress.sky.user.util.v.b(activity2 != null ? activity2.getSupportFragmentManager() : null);
                    }
                }
                break;
        }
    }

    public static final void g3(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, Integer num, String str, VerificationCodeInfo verificationCodeInfo, Serializable serializable) {
        skyLoginOrRegisterFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "87864687")) {
            iSurgeon.surgeon$dispatch("87864687", new Object[]{skyLoginOrRegisterFragment, num, str, verificationCodeInfo, serializable});
        }
        if (skyLoginOrRegisterFragment.isAdded()) {
            if (num.intValue() < 2000 || num.intValue() > 2099) {
                if (60000 != num.intValue() && 3003 != num.intValue()) {
                    skyLoginOrRegisterFragment.F2(2131891060, 1);
                }
                int iIntValue = num.intValue();
                if (iIntValue == 3000 || iIntValue == 3001) {
                    return;
                }
                if (iIntValue == 3003) {
                    if (str != null) {
                        skyLoginOrRegisterFragment.B = str;
                    }
                    skyLoginOrRegisterFragment.d4("EmailRegister", skyLoginOrRegisterFragment.k);
                    return;
                } else if (iIntValue == 60000) {
                    com.aliexpress.sky.user.util.v.c(skyLoginOrRegisterFragment.getActivity(), SaasInfo.from(str).getErrMsg(), new j0(), SaasInfo.from(str).getCountryCode(), skyLoginOrRegisterFragment.getPage());
                    return;
                } else {
                    if (str != null) {
                        skyLoginOrRegisterFragment.B3(str);
                        return;
                    }
                    return;
                }
            }
            int iIntValue2 = num.intValue();
            if (iIntValue2 == 2012) {
                if (str != null) {
                    skyLoginOrRegisterFragment.B3(str);
                    return;
                }
                return;
            }
            if (iIntValue2 == 2013) {
                if (str != null) {
                    skyLoginOrRegisterFragment.B3(str);
                    return;
                }
                return;
            }
            if (iIntValue2 == 2027) {
                if (str != null) {
                    skyLoginOrRegisterFragment.B3(str);
                    return;
                }
                return;
            }
            if (iIntValue2 == 2030) {
                if (str != null) {
                    skyLoginOrRegisterFragment.B3(str);
                    return;
                }
                return;
            }
            if (iIntValue2 == 2099) {
                if (str != null) {
                    skyLoginOrRegisterFragment.B3(str);
                    return;
                }
                return;
            }
            switch (iIntValue2) {
                case 2000:
                    if (str != null) {
                        skyLoginOrRegisterFragment.B3(str);
                    }
                    break;
                case 2001:
                    if (str != null) {
                        skyLoginOrRegisterFragment.B3(str);
                    }
                    break;
                case 2002:
                    if (str != null) {
                        skyLoginOrRegisterFragment.B3(str);
                    }
                    break;
                case CommonConstant.RETCODE.INTERFACE_PARAMS_ERROR /* 2003 */:
                    if (str != null) {
                        skyLoginOrRegisterFragment.B3(str);
                    }
                    break;
                case 2004:
                    if (str != null) {
                        skyLoginOrRegisterFragment.B3(str);
                    }
                    break;
                case 2005:
                    if (str != null) {
                        skyLoginOrRegisterFragment.B3(str);
                    }
                    break;
                case 2006:
                    if (str != null) {
                        skyLoginOrRegisterFragment.B3(str);
                    }
                    break;
                case CommonConstant.RETCODE.SIGN_IN_NETWORK_UNDER_CONTROLED /* 2007 */:
                    if (str != null) {
                        skyLoginOrRegisterFragment.B3(str);
                    }
                    break;
                case CommonConstant.RETCODE.INVALID_AT_ERROR /* 2008 */:
                    if (str != null) {
                        skyLoginOrRegisterFragment.B3(str);
                    }
                    break;
                case CommonConstant.RETCODE.SIGN_IN_AUTH_SERVER_FAILED /* 2009 */:
                    if (str != null) {
                        skyLoginOrRegisterFragment.B3(str);
                    }
                    break;
                case CommonConstant.RETCODE.CLEAR_ACCESSTOKEN_FAIL_NOT_MATCH /* 2010 */:
                    if (str != null) {
                        skyLoginOrRegisterFragment.B3(str);
                    }
                    break;
                default:
                    if (str != null) {
                        skyLoginOrRegisterFragment.B3(str);
                    }
                    break;
            }
        }
    }

    public static final void h3(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, Integer num, String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-997876720")) {
            iSurgeon.surgeon$dispatch("-997876720", new Object[]{skyLoginOrRegisterFragment, num, str, Boolean.valueOf(z)});
            return;
        }
        if (num.intValue() == 10008 || num.intValue() == 10007) {
            if (str != null) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "362223497")) {
                    iSurgeon2.surgeon$dispatch("362223497", new Object[]{skyLoginOrRegisterFragment, str});
                } else {
                    EventCenter.b().d(EventBean.build(EventType.build("RegisterVerifyEvent", CloseFrame.NO_UTF8), str));
                }
            }
        } else if (num.intValue() == 10015) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1535119616")) {
                iSurgeon3.surgeon$dispatch("1535119616", new Object[]{skyLoginOrRegisterFragment});
            } else {
                EventCenter.b().d(EventBean.build(EventType.build("RegisterVerifyEvent", CloseFrame.POLICY_VALIDATION), (Object) null));
            }
        } else if (str != null) {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1332976786")) {
                iSurgeon4.surgeon$dispatch("-1332976786", new Object[]{skyLoginOrRegisterFragment, str});
            } else {
                EventCenter.b().d(EventBean.build(EventType.build("RegisterVerifyEvent", 1001), str));
            }
        }
        HashMap map = new HashMap();
        map.put("errCode", String.valueOf(num));
        if (str != null) {
            map.put("errMsg", str);
        }
        if (z) {
            com.aliexpress.sky.user.util.c0.f("signin_email_verifycode_fail", map);
        } else {
            com.aliexpress.sky.user.util.c0.e(skyLoginOrRegisterFragment.getPage(), "AEMember_register_email_verifyemail_clk_failed", map);
            com.aliexpress.sky.user.util.c0.e(skyLoginOrRegisterFragment.getPage(), "AEMember_register_email_failed", map);
        }
    }

    public static final void i3(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, int i, String str, PhoneLoginResult phoneLoginResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1117636267")) {
            iSurgeon.surgeon$dispatch("-1117636267", new Object[]{skyLoginOrRegisterFragment, Integer.valueOf(i), str, phoneLoginResult});
            return;
        }
        if (phoneLoginResult == null) {
            if (com.aliexpress.service.utils.x.c(str)) {
                str = skyLoginOrRegisterFragment.getString(2131890993);
            }
            ToastUtil.b(com.aidc.immortal.a.a, 0, str);
            return;
        }
        int i2 = phoneLoginResult.code;
        if (i2 == 110) {
            com.aliexpress.sky.user.util.h.f(skyLoginOrRegisterFragment.getActivity(), phoneLoginResult.returnObject.stolenReopenLink);
            return;
        }
        if (i2 == 111 || i2 == 113) {
            com.aliexpress.sky.user.util.h.f(skyLoginOrRegisterFragment.getActivity(), phoneLoginResult.returnObject.rubbishReopenLink);
            return;
        }
        if (i2 == 60000) {
            com.aliexpress.service.utils.l.e("ReloginPassFragment", "onLoginFailed errcode == 60000, account across saas access", new Object[0]);
            com.aliexpress.sky.user.util.v.c(skyLoginOrRegisterFragment.getActivity(), SaasInfo.from(phoneLoginResult.codeInfo).getErrMsg(), new k0(), SaasInfo.from(phoneLoginResult.codeInfo).getCountryCode(), skyLoginOrRegisterFragment.getPage());
            return;
        }
        if (i2 == 60002) {
            if (skyLoginOrRegisterFragment.getActivity() != null) {
                FragmentActivity activity = skyLoginOrRegisterFragment.getActivity();
                if ((activity != null ? activity.getSupportFragmentManager() : null) != null) {
                    FragmentActivity activity2 = skyLoginOrRegisterFragment.getActivity();
                    com.aliexpress.sky.user.util.v.b(activity2 != null ? activity2.getSupportFragmentManager() : null);
                    return;
                }
                return;
            }
            return;
        }
        if (i2 == 700005) {
            skyLoginOrRegisterFragment.Z3(str);
        } else {
            if (TextUtils.isEmpty(phoneLoginResult.codeInfo)) {
                return;
            }
            String string = phoneLoginResult.codeInfo;
            if (com.aliexpress.service.utils.x.c(string)) {
                string = skyLoginOrRegisterFragment.getString(2131890993);
            }
            skyLoginOrRegisterFragment.b4(string, true, true);
        }
    }

    public static final void j3(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, RegisterCheckRules registerCheckRules) {
        skyLoginOrRegisterFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1010493481")) {
            iSurgeon.surgeon$dispatch("1010493481", new Object[]{skyLoginOrRegisterFragment, registerCheckRules});
            return;
        }
        FragmentActivity activity = skyLoginOrRegisterFragment.getActivity();
        if (activity != null) {
            SharedPreferences sharedPreferences = activity.getApplication().getSharedPreferences(com.aidc.immortal.a.a.getPackageName(), 0);
            if (registerCheckRules == null) {
                sharedPreferences.edit().putString("registerCheckRules", "").commit();
            } else {
                sharedPreferences.edit().putString("registerCheckRules", com.alibaba.sky.util.d.b(registerCheckRules)).commit();
            }
        }
    }

    public static final void k3(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, LoginInfo loginInfo, boolean z) {
        skyLoginOrRegisterFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2041734011")) {
            iSurgeon.surgeon$dispatch("2041734011", new Object[]{skyLoginOrRegisterFragment, loginInfo, Boolean.valueOf(z)});
            return;
        }
        if (z) {
            ke.i.d("signin_email_verifycode_success", (Properties) null);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1180388512")) {
                iSurgeon2.surgeon$dispatch("-1180388512", new Object[]{skyLoginOrRegisterFragment});
            } else {
                EventCenter.b().d(EventBean.build(EventType.build("RegisterVerifyEvent", CloseFrame.ABNORMAL_CLOSE), (Object) null));
            }
        } else {
            com.aliexpress.sky.user.util.c0.e(skyLoginOrRegisterFragment.getPage(), "AEMember_register_email_verifyemail_clk_success", null);
            com.aliexpress.sky.user.util.c0.e(skyLoginOrRegisterFragment.getPage(), "AEMember_register_email_success", null);
            q61.c cVarB = com.aliexpress.sky.user.manager.c0.g().b();
            if (cVarB != null) {
                cVarB.n(loginInfo);
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1099775080")) {
                iSurgeon3.surgeon$dispatch("1099775080", new Object[]{skyLoginOrRegisterFragment});
            } else {
                EventCenter.b().d(EventBean.build(EventType.build("RegisterVerifyEvent", 1002), (Object) null));
            }
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "481123003")) {
            iSurgeon4.surgeon$dispatch("481123003", new Object[]{skyLoginOrRegisterFragment, loginInfo});
            return;
        }
        m61.d dVar = skyLoginOrRegisterFragment.v;
        if (dVar != null) {
            dVar.onRegisterEmailFragmentRegisterSuccess(loginInfo);
        }
    }

    public static final void l3(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, LoginConfigs loginConfigs) {
        LoginConfigs.ExtendConfig extendConfig;
        skyLoginOrRegisterFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1057603070")) {
            iSurgeon.surgeon$dispatch("-1057603070", new Object[]{skyLoginOrRegisterFragment, loginConfigs});
            return;
        }
        if (loginConfigs == null || (extendConfig = loginConfigs.extendConfig) == null) {
            return;
        }
        if (TextUtils.isEmpty(extendConfig.notice)) {
            LinearLayout linearLayout = skyLoginOrRegisterFragment.m1;
            if (linearLayout == null) {
                return;
            }
            linearLayout.setVisibility(8);
            return;
        }
        LinearLayout linearLayout2 = skyLoginOrRegisterFragment.m1;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
        TextView textView = skyLoginOrRegisterFragment.n1;
        if (textView == null) {
            return;
        }
        textView.setText(extendConfig.notice);
    }

    public static final void m3(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-908894209")) {
            iSurgeon.surgeon$dispatch("-908894209", new Object[]{skyLoginOrRegisterFragment, str, str2});
            return;
        }
        if (str == null || kotlin.text.w.E(str) || !skyLoginOrRegisterFragment.isAlive()) {
            return;
        }
        if (!kotlin.jvm.internal.i.a(skyLoginOrRegisterFragment.getSelectedCountryCode(), "KR") && str.equals("KR")) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("preCountry", skyLoginOrRegisterFragment.getSelectedCountryCode());
            ke.i.t(skyLoginOrRegisterFragment.getPage(), "other_country_change_to_kr", linkedHashMap);
        }
        if (!kotlin.jvm.internal.i.a(skyLoginOrRegisterFragment.getSelectedCountryCode(), "JP") && str.equals("JP")) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("preCountry", skyLoginOrRegisterFragment.getSelectedCountryCode());
            ke.i.t(skyLoginOrRegisterFragment.getPage(), "other_country_change_to_jp", linkedHashMap2);
        }
        skyLoginOrRegisterFragment.setSelectedCountryCode(str);
        skyLoginOrRegisterFragment.G3(skyLoginOrRegisterFragment.O);
        EmailAutoCompleteEditText emailAutoCompleteEditText = skyLoginOrRegisterFragment.R0;
        if (emailAutoCompleteEditText != null) {
            emailAutoCompleteEditText.setCountryCode(skyLoginOrRegisterFragment.getSelectedCountryCode());
        }
        SkyRegisterCountryCodeViewV3 skyRegisterCountryCodeViewV3 = skyLoginOrRegisterFragment.Q;
        if (skyRegisterCountryCodeViewV3 != null) {
            skyRegisterCountryCodeViewV3.setCountryInfo(str, str2);
        }
        SkyRegisterCountryCodeViewV3 skyRegisterCountryCodeViewV4 = skyLoginOrRegisterFragment.R;
        if (skyRegisterCountryCodeViewV4 != null) {
            skyRegisterCountryCodeViewV4.setCountryInfo(str, str2);
        }
        if (kotlin.jvm.internal.i.a(skyLoginOrRegisterFragment.z, skyLoginOrRegisterFragment.getSelectedCountryCode())) {
            return;
        }
        SkyConfigManager.l().q(true, skyLoginOrRegisterFragment.getSelectedCountryCode(), new z0(skyLoginOrRegisterFragment));
        if (skyLoginOrRegisterFragment.isAdded()) {
            skyLoginOrRegisterFragment.o3();
        }
    }

    @NotNull
    public final ke.f A3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "628384711") ? (ke.f) iSurgeon.surgeon$dispatch("628384711", new Object[]{this}) : this;
    }

    public final void B3(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1187761390")) {
            iSurgeon.surgeon$dispatch("1187761390", new Object[]{this, str});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2040308914")) {
            iSurgeon2.surgeon$dispatch("2040308914", new Object[]{this, str});
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            String string = getString(2131890950);
            kotlin.jvm.internal.i.e(string, "getString(R.string.skyau…log_positive_button_text)");
            if (com.aliexpress.service.utils.x.c(str)) {
                str = getString(2131890993);
                kotlin.jvm.internal.i.e(str, "getString(R.string.skyus…_server_or_network_error)");
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
            builder.setTitle("");
            builder.setMessage(str);
            builder.setCancelable(true);
            builder.setPositiveButton(string, new x());
            AlertDialog alertDialogCreate = builder.create();
            alertDialogCreate.setCanceledOnTouchOutside(true);
            try {
                alertDialogCreate.show();
            } catch (Exception e2) {
                dm.j.a("SkyLoginOrRegisterFragment_ShowRegisterFailedDialog_Error", e2);
            }
        }
    }

    public final void C3(LoginConfigs loginConfigs) {
        Resources resources;
        String string;
        SkyEditTextForPassword skyEditTextForPassword;
        ViewTreeObserver viewTreeObserver;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1372863699")) {
            iSurgeon.surgeon$dispatch("1372863699", new Object[]{this, loginConfigs});
            return;
        }
        TextView textView = this.X0;
        if (textView != null) {
            textView.setVisibility(8);
        }
        g4(true);
        SkyRegisterCountryCodeViewV3 skyRegisterCountryCodeViewV3 = this.Q;
        View.OnClickListener onClickListener = this.C1;
        if (skyRegisterCountryCodeViewV3 != null) {
            skyRegisterCountryCodeViewV3.setOnCountryClicked(onClickListener);
        }
        SkyRegisterCountryCodeViewV3 skyRegisterCountryCodeViewV4 = this.Q;
        if (skyRegisterCountryCodeViewV4 != null) {
            String selectedCountryCode = getSelectedCountryCode();
            kotlin.jvm.internal.i.e(selectedCountryCode, "selectedCountryCode");
            skyRegisterCountryCodeViewV4.setCountryCode(selectedCountryCode);
        }
        SkyRegisterCountryCodeViewV3 skyRegisterCountryCodeViewV5 = this.R;
        if (skyRegisterCountryCodeViewV5 != null) {
            skyRegisterCountryCodeViewV5.setOnCountryClicked(onClickListener);
        }
        SkyRegisterCountryCodeViewV3 skyRegisterCountryCodeViewV6 = this.R;
        if (skyRegisterCountryCodeViewV6 != null) {
            String selectedCountryCode2 = getSelectedCountryCode();
            kotlin.jvm.internal.i.e(selectedCountryCode2, "selectedCountryCode");
            skyRegisterCountryCodeViewV6.setCountryCode(selectedCountryCode2);
        }
        V3();
        SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone = this.S;
        if (skyEditTextForEmailOrPhone != null && (viewTreeObserver = skyEditTextForEmailOrPhone.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnPreDrawListener(new c());
        }
        SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone2 = this.S;
        if (skyEditTextForEmailOrPhone2 != null) {
            skyEditTextForEmailOrPhone2.setRegisterOrLoginType(SkyEditTextForEmailOrPhone.INSTANCE.a());
        }
        EmailAutoCompleteEditText emailAutoCompleteEditText = this.R0;
        if (emailAutoCompleteEditText != null) {
            emailAutoCompleteEditText.setCountryCode(getSelectedCountryCode());
        }
        SkyEditTextForPassword skyEditTextForPassword2 = this.T;
        if (skyEditTextForPassword2 != null) {
            skyEditTextForPassword2.setVisibility(8);
        }
        SkyEditTextForPassword skyEditTextForPassword3 = this.T;
        String str = "";
        if (skyEditTextForPassword3 != null) {
            skyEditTextForPassword3.setText("");
        }
        Context context = getContext();
        if (context != null && (resources = context.getResources()) != null && (string = resources.getString(2131886449)) != null && (skyEditTextForPassword = this.T) != null) {
            skyEditTextForPassword.setHint(string);
        }
        TextView textView2 = this.a1;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        LinearLayout linearLayout = this.b1;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        LinearLayout linearLayout2 = this.b1;
        if (linearLayout2 != null) {
            linearLayout2.removeAllViews();
        }
        RelativeLayout relativeLayout = this.d1;
        if (relativeLayout != null) {
            relativeLayout.setEnabled(false);
        }
        if (this.i) {
            RelativeLayout relativeLayout2 = this.d1;
            if (relativeLayout2 != null) {
                relativeLayout2.setBackgroundResource(2131234162);
            }
        } else {
            RelativeLayout relativeLayout3 = this.d1;
            if (relativeLayout3 != null) {
                relativeLayout3.setBackgroundResource(2131234175);
            }
        }
        TextView textView3 = this.c1;
        if (textView3 != null) {
            textView3.setText(com.aidc.immortal.a.a.getString(2131886904));
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2128840101")) {
            iSurgeon2.surgeon$dispatch("2128840101", new Object[]{this});
        } else {
            TextView textView4 = this.c1;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            ProgressBar progressBar = this.h1;
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "380886922")) {
            iSurgeon3.surgeon$dispatch("380886922", new Object[]{this, loginConfigs});
        } else {
            try {
                if (loginConfigs == null) {
                    SkyConfigManager.l().q(false, getSelectedCountryCode(), new x0(this));
                } else {
                    LoginConfigs.NewbieBenefits newbieBenefits = loginConfigs.newbieBenefits;
                    if (TextUtils.isEmpty(newbieBenefits != null ? newbieBenefits.getImage() : null)) {
                        RemoteImageView remoteImageView = this.l1;
                        if (remoteImageView != null) {
                            remoteImageView.setVisibility(8);
                        }
                    } else {
                        RemoteImageView remoteImageView2 = this.l1;
                        if (remoteImageView2 != null) {
                            remoteImageView2.setVisibility(0);
                        }
                        te.g gVarN = te.g.n();
                        y0 y0Var = new y0(this, getContext());
                        RequestParams requestParamsP = RequestParams.p();
                        LoginConfigs.NewbieBenefits newbieBenefits2 = loginConfigs.newbieBenefits;
                        String image = newbieBenefits2 != null ? newbieBenefits2.getImage() : null;
                        if (image == null) {
                            image = "";
                        }
                        gVarN.q(y0Var, requestParamsP.O0(image).e(true));
                        String strJ = ke.i.j(this, "Login_Register", "newUserBenefits", "");
                        HashMap map = new HashMap();
                        LoginConfigs.NewbieBenefits newbieBenefits3 = loginConfigs.newbieBenefits;
                        String houyiTrack = newbieBenefits3 != null ? newbieBenefits3.getHouyiTrack() : null;
                        if (houyiTrack != null) {
                            str = houyiTrack;
                        }
                        map.put("houyiTrack", str);
                        com.aliexpress.sky.user.util.c0.g(getPage(), "Event_EmbededCell_Exposure", strJ, map);
                    }
                }
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-278663329")) {
            iSurgeon4.surgeon$dispatch("-278663329", new Object[]{this});
        } else {
            int iB = oi.d.b(getActivity());
            FrameLayout frameLayout = this.i1;
            ViewGroup.LayoutParams layoutParams = frameLayout != null ? frameLayout.getLayoutParams() : null;
            if (layoutParams != null) {
                layoutParams.height = ug0.m.c(getHostActivity(), 77.0f) + iB;
            }
            FrameLayout frameLayout2 = this.i1;
            ViewGroup.LayoutParams layoutParams2 = frameLayout2 != null ? frameLayout2.getLayoutParams() : null;
            kotlin.jvm.internal.i.d(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = -1;
            FrameLayout frameLayout3 = this.i1;
            if (frameLayout3 != null) {
                frameLayout3.setPadding(0, iB, 0, 0);
            }
        }
        R3();
        H3();
        if (this.H) {
            FrameLayout frameLayout4 = this.i1;
            if (frameLayout4 != null) {
                frameLayout4.setVisibility(8);
            }
            ConstraintLayout constraintLayout = this.j1;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(0);
            }
            LinearLayout linearLayout3 = this.K;
            if (linearLayout3 != null) {
                linearLayout3.setBackgroundColor(ContextCompat.b(com.aidc.immortal.a.a, 2131101051));
                return;
            }
            return;
        }
        FrameLayout frameLayout5 = this.i1;
        if (frameLayout5 != null) {
            frameLayout5.setVisibility(0);
        }
        ConstraintLayout constraintLayout2 = this.j1;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(8);
        }
        LinearLayout linearLayout4 = this.K;
        if (linearLayout4 != null) {
            linearLayout4.setBackgroundColor(ContextCompat.b(com.aidc.immortal.a.a, 2131101134));
        }
        if (this.G) {
            LinearLayout linearLayout5 = this.U0;
            if (linearLayout5 != null) {
                linearLayout5.setEnabled(false);
            }
            LinearLayout linearLayout6 = this.U0;
            if (linearLayout6 != null) {
                linearLayout6.setVisibility(8);
            }
            LinearLayout linearLayout7 = this.k1;
            if (linearLayout7 != null) {
                linearLayout7.setVisibility(0);
            }
            PopLayer.m().Q();
            return;
        }
        LinearLayout linearLayout8 = this.U0;
        if (linearLayout8 != null) {
            linearLayout8.setEnabled(true);
        }
        LinearLayout linearLayout9 = this.U0;
        if (linearLayout9 != null) {
            linearLayout9.setVisibility(0);
        }
        LinearLayout linearLayout10 = this.k1;
        if (linearLayout10 == null) {
            return;
        }
        linearLayout10.setVisibility(8);
    }

    public final void D3() {
        kotlin.l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-419833191")) {
            iSurgeon.surgeon$dispatch("-419833191", new Object[]{this});
            return;
        }
        TextView textView = this.P;
        if (textView != null) {
            textView.setVisibility(8);
        }
        SkyRegisterCountryCodeViewV3 skyRegisterCountryCodeViewV3 = this.Q;
        if (skyRegisterCountryCodeViewV3 != null) {
            skyRegisterCountryCodeViewV3.setVisibility(8);
        }
        SkyRegisterCountryCodeViewV3 skyRegisterCountryCodeViewV4 = this.R;
        if (skyRegisterCountryCodeViewV4 != null) {
            skyRegisterCountryCodeViewV4.setVisibility(0);
        }
        SkyRegisterCountryCodeViewV3 skyRegisterCountryCodeViewV5 = this.R;
        if (skyRegisterCountryCodeViewV5 != null) {
            skyRegisterCountryCodeViewV5.setTextSize(12);
        }
        SkyRegisterCountryCodeViewV3 skyRegisterCountryCodeViewV6 = this.R;
        if (skyRegisterCountryCodeViewV6 != null) {
            skyRegisterCountryCodeViewV6.setTextColor(com.aidc.immortal.a.a.getResources().getColor(2131101000));
        }
        SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone = this.S;
        if (skyEditTextForEmailOrPhone != null) {
            skyEditTextForEmailOrPhone.setNormalGroundResource(2131234224);
        }
        SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone2 = this.S;
        if (skyEditTextForEmailOrPhone2 != null) {
            skyEditTextForEmailOrPhone2.setonEditbackground(2131234227);
        }
        SkyEditTextForPassword skyEditTextForPassword = this.T;
        if (skyEditTextForPassword != null) {
            skyEditTextForPassword.setNormalGroundResource(2131234224);
        }
        SkyEditTextForPassword skyEditTextForPassword2 = this.T;
        if (skyEditTextForPassword2 != null) {
            skyEditTextForPassword2.setonEditbackground(2131234227);
        }
        SkyEditTextForPassword skyEditTextForPassword3 = this.T;
        if (skyEditTextForPassword3 != null) {
            skyEditTextForPassword3.setOnWarningBackground(2131234229);
        }
        View view = this.V;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.W;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        TextView textView2 = this.X;
        if (textView2 != null) {
            textView2.setTextColor(com.aidc.immortal.a.a.getResources().getColor(2131101000));
        }
        try {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            LinearLayout linearLayout = this.Y;
            if (linearLayout != null) {
                linearLayout.setLayoutParams(layoutParams);
            }
            TextView textView3 = this.X;
            if (textView3 != null) {
                textView3.setPaintFlags(textView3.getPaintFlags() | 8);
                lVar = kotlin.l.a;
            } else {
                lVar = null;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final boolean E3(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1680073736")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1680073736", new Object[]{this, str})).booleanValue();
        }
        if (com.aliexpress.service.utils.x.c(str)) {
            return false;
        }
        return this.r.matcher(str).matches();
    }

    public final boolean F3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "668793114") ? ((Boolean) iSurgeon.surgeon$dispatch("668793114", new Object[]{this})).booleanValue() : isAdded();
    }

    public final void G3(TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2013817252")) {
            iSurgeon.surgeon$dispatch("2013817252", new Object[]{this, textView});
            return;
        }
        if (textView == null) {
            return;
        }
        String string = getString(2131886914);
        kotlin.jvm.internal.i.e(string, "getString(R.string.app_r…stration_legal_agreement)");
        String string2 = getString(2131886900);
        kotlin.jvm.internal.i.e(string2, "getString(R.string.app_registration_agreement)");
        String string3 = getString(2131886917);
        kotlin.jvm.internal.i.e(string3, "getString(R.string.app_registration_privacypolicy)");
        String strC = com.aliexpress.sky.user.util.b0.c();
        kotlin.jvm.internal.i.e(strC, "buildPrivacyLink(SkyUserConstants.MEMBERSHIP)");
        String strD = com.aliexpress.sky.user.util.b0.d(getSelectedCountryCode());
        kotlin.jvm.internal.i.e(strD, "buildPrivacyLinkByCountry(selectedCountryCode)");
        String str = MessageFormat.format(string, string2, string3);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        kotlin.jvm.internal.i.e(str, "agreement");
        int iC = kotlin.text.w.C(str, string2, 0, false, 6);
        spannableStringBuilder.setSpan(new d(strC), iC, string2.length() + iC, 34);
        int iC2 = kotlin.text.w.C(str, string3, 0, false, 6);
        spannableStringBuilder.setSpan(new e(strD), iC2, string3.length() + iC2, 34);
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public final void H3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-750166099")) {
            iSurgeon.surgeon$dispatch("-750166099", new Object[]{this});
            return;
        }
        List<String> listS = SkyConfigManager.l().s(SkyConfigManager.l().o());
        kotlin.jvm.internal.i.e(listS, "getInstance().getValidOn…getInstance().snsConfigs)");
        if (this.l) {
            listS.add(0, "passkey");
        }
        if (listS.isEmpty()) {
            LinearLayout linearLayout = this.p1;
            if (linearLayout == null) {
                return;
            }
            linearLayout.setVisibility(8);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.q1);
        arrayList.add(this.r1);
        arrayList.add(this.s1);
        arrayList.add(this.t1);
        arrayList.add(this.u1);
        LinearLayout linearLayout2 = this.p1;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
        int i = 0;
        for (Object obj : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                kotlin.collections.r.l();
                throw null;
            }
            SkySnsGuideView skySnsGuideView = (SkySnsGuideView) obj;
            if (listS.size() > i) {
                if (skySnsGuideView != null) {
                    skySnsGuideView.setVisibility(0);
                }
                String str = listS.get(i);
                if (skySnsGuideView != null) {
                    kotlin.jvm.internal.i.e(str, "snsName");
                    skySnsGuideView.setSnsName(str);
                }
                if (skySnsGuideView != null) {
                    skySnsGuideView.setSnsClickListener(this.B1);
                }
                if ("passkey".equals(str)) {
                    com.aliexpress.sky.user.util.c0.h(getPage(), "passkey_signin_exp", null);
                }
            } else if (skySnsGuideView != null) {
                skySnsGuideView.setVisibility(8);
            }
            i = i2;
        }
    }

    public final boolean I3(@NotNull String str) {
        PackageManager packageManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-356355793")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-356355793", new Object[]{this, str})).booleanValue();
        }
        try {
            T3(true);
            q61.b bVarA = com.aliexpress.sky.user.manager.c0.g().a();
            String selectedCountryCode = getSelectedCountryCode();
            kotlin.jvm.internal.i.e(selectedCountryCode, "selectedCountryCode");
            String strB = com.aliexpress.sky.user.util.b.b();
            String language = bVarA.m().getLanguage();
            if (!TextUtils.isEmpty(selectedCountryCode) && !TextUtils.isEmpty(strB)) {
                kotlin.jvm.internal.i.e(strB, "orangeCountry");
                if (kotlin.text.w.u(strB, selectedCountryCode, false)) {
                    z0.d.c().a(this.v1);
                    String str2 = "https://www.aliexpress.com/p/app-register-terms-conditions/index.html?countryCode=" + selectedCountryCode + "&locale=" + com.aliexpress.sky.user.util.k.a(language);
                    q61.h hVarH = com.aliexpress.sky.user.manager.c0.g().h();
                    if (hVarH != null) {
                        hVarH.k(getActivity(), str2);
                        return true;
                    }
                    Intent intent = new Intent();
                    intent.setAction(CommonConstant.ACTION.HWID_SCHEME_URL);
                    intent.setData(Uri.parse(str2));
                    FragmentActivity activity = getActivity();
                    if (((activity == null || (packageManager = activity.getPackageManager()) == null) ? null : intent.resolveActivity(packageManager)) != null) {
                        aj1.j.i(getPage(), "kr_need_user_agree_privacy", null);
                        startActivity(intent);
                    }
                    return true;
                }
            }
        } catch (Exception e2) {
            dm.j.a("SkyLoginOrRegisterFragment_NavToAgreement_Error", e2);
        }
        return false;
    }

    public final void J3(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1734125886")) {
            iSurgeon.surgeon$dispatch("1734125886", new Object[]{this, str, str2, str3});
            return;
        }
        int iD = com.aliexpress.sky.user.manager.b0.e().d(str);
        if (iD > -1) {
            this.w = iD;
        }
        SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone = this.S;
        if (skyEditTextForEmailOrPhone != null) {
            skyEditTextForEmailOrPhone.setText(str3);
        }
        if (com.aliexpress.sky.user.util.b0.i()) {
            AppCompatSpinner appCompatSpinner = this.C0;
            if (appCompatSpinner != null) {
                appCompatSpinner.setSelection(this.w);
                return;
            }
            return;
        }
        AppCompatSpinner appCompatSpinner2 = this.c0;
        if (appCompatSpinner2 != null) {
            appCompatSpinner2.setSelection(this.w);
        }
    }

    public final void K3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1910223187")) {
            iSurgeon.surgeon$dispatch("1910223187", new Object[]{this});
        } else {
            b4(com.aidc.immortal.a.a.getString(2131891002), false, false);
            T3(false);
        }
    }

    public final void L3(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1442984481")) {
            iSurgeon.surgeon$dispatch("1442984481", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        this.E = false;
        this.D = false;
        this.k = true;
        SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone = this.S;
        if (E3(skyEditTextForEmailOrPhone != null ? skyEditTextForEmailOrPhone.getText() : null)) {
            com.aliexpress.sky.user.util.c0.g(getPage(), "AEMember_signin_phone_exp", ke.i.j(this, getSPM_B(), "", ""), null);
        } else {
            com.aliexpress.sky.user.util.c0.g(getPage(), "AEMember_signin_email_exp", ke.i.j(this, getSPM_B(), "", ""), null);
        }
        n3("LOGIN");
        LinearLayout linearLayout = this.b1;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        SkyEditTextForPassword skyEditTextForPassword = this.T;
        if (skyEditTextForPassword != null) {
            skyEditTextForPassword.setVisibility(0);
        }
        TextView textView = this.X0;
        if (textView != null) {
            textView.setVisibility(0);
        }
        g4(false);
        SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone2 = this.S;
        if (E3(skyEditTextForEmailOrPhone2 != null ? skyEditTextForEmailOrPhone2.getText() : null)) {
            TextView textView2 = this.f1;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            TextView textView3 = this.Y0;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
        } else {
            TextView textView4 = this.Y0;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
            if (z) {
                TextView textView5 = this.S0;
                if (textView5 != null) {
                    textView5.setVisibility(0);
                }
                TextView textView6 = this.f1;
                if (textView6 != null) {
                    textView6.setVisibility(0);
                }
            } else {
                TextView textView7 = this.S0;
                if (textView7 != null) {
                    textView7.setVisibility(8);
                }
                TextView textView8 = this.f1;
                if (textView8 != null) {
                    textView8.setVisibility(8);
                }
            }
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1921318634")) {
            iSurgeon2.surgeon$dispatch("1921318634", new Object[]{this});
            return;
        }
        if (!this.h || !o61.h0.a.c()) {
            TextView textView9 = this.Z0;
            if (textView9 == null) {
                return;
            }
            textView9.setVisibility(8);
            return;
        }
        TextView textView10 = this.Z0;
        if (textView10 != null) {
            textView10.setVisibility(0);
        }
        TextView textView11 = this.Y0;
        if (textView11 != null) {
            textView11.setVisibility(8);
        }
        TextView textView12 = this.S0;
        if (textView12 == null) {
            return;
        }
        textView12.setVisibility(8);
    }

    public final void M3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-811351054")) {
            iSurgeon.surgeon$dispatch("-811351054", new Object[]{this});
            return;
        }
        ProgressBar progressBar = this.h1;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        TextView textView = this.c1;
        if (textView != null) {
            textView.setVisibility(8);
        }
        RelativeLayout relativeLayout = this.d1;
        if (relativeLayout != null) {
            relativeLayout.setEnabled(false);
        }
        SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone = this.S;
        if (skyEditTextForEmailOrPhone != null) {
            skyEditTextForEmailOrPhone.clearFocus();
        }
        SkyEditTextForPassword skyEditTextForPassword = this.T;
        if (skyEditTextForPassword != null) {
            skyEditTextForPassword.clearFocus();
        }
    }

    public final void N3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1769356817")) {
            iSurgeon.surgeon$dispatch("-1769356817", new Object[]{this});
            return;
        }
        this.k = false;
        T3(true);
        SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone = this.S;
        if (E3(skyEditTextForEmailOrPhone != null ? skyEditTextForEmailOrPhone.getText() : null)) {
            d4("PhoneSMSLogin", this.k);
            return;
        }
        y61.c cVar = this.t;
        if (cVar != null) {
            cVar.m(this.o, this.k);
        }
    }

    public final void O3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1063107268")) {
            iSurgeon.surgeon$dispatch("1063107268", new Object[]{this});
            return;
        }
        if (!isAdded() || getActivity() == null) {
            return;
        }
        this.D = false;
        this.E = true;
        TextView textView = this.X0;
        if (textView != null) {
            textView.setVisibility(8);
        }
        g4(false);
        TextView textView2 = this.f1;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        TextView textView3 = this.Y0;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        SkyEditTextForPassword skyEditTextForPassword = this.T;
        if (skyEditTextForPassword != null) {
            skyEditTextForPassword.setVisibility(0);
        }
        ProgressBar progressBar = this.h1;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        TextView textView4 = this.c1;
        if (textView4 != null) {
            textView4.setVisibility(0);
        }
        SkyEditTextForPassword skyEditTextForPassword2 = this.T;
        if (com.aliexpress.service.utils.x.c(skyEditTextForPassword2 != null ? skyEditTextForPassword2.getText() : null)) {
            RelativeLayout relativeLayout = this.d1;
            if (relativeLayout != null) {
                relativeLayout.setEnabled(false);
            }
            if (this.i) {
                RelativeLayout relativeLayout2 = this.d1;
                if (relativeLayout2 != null) {
                    relativeLayout2.setBackgroundResource(2131234162);
                }
            } else {
                RelativeLayout relativeLayout3 = this.d1;
                if (relativeLayout3 != null) {
                    relativeLayout3.setBackgroundResource(2131234175);
                }
            }
        } else {
            RelativeLayout relativeLayout4 = this.d1;
            if (relativeLayout4 != null) {
                relativeLayout4.setEnabled(true);
            }
            if (this.i) {
                RelativeLayout relativeLayout5 = this.d1;
                if (relativeLayout5 != null) {
                    relativeLayout5.setBackgroundResource(2131234149);
                }
            } else {
                RelativeLayout relativeLayout6 = this.d1;
                if (relativeLayout6 != null) {
                    relativeLayout6.setBackgroundResource(2131234173);
                }
            }
        }
        SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone = this.S;
        if (E3(skyEditTextForEmailOrPhone != null ? skyEditTextForEmailOrPhone.getText() : null)) {
            f4();
        } else {
            e4();
        }
        yl.i1 i1VarA = yl.i1.b.a();
        RegisterValidatorList registerValidatorListC = i1VarA != null ? i1VarA.c() : null;
        ArrayList<SkyPasswordCheckTipText> arrayList = this.y1;
        arrayList.clear();
        if (registerValidatorListC == null || registerValidatorListC.getReturnObject() == null) {
            return;
        }
        LinearLayout linearLayout = this.b1;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        for (RegisterValidatorList.ReturnObjectBean returnObjectBean : registerValidatorListC.getReturnObject()) {
            Context context = getContext();
            if (context != null) {
                SkyPasswordCheckTipText skyPasswordCheckTipText = new SkyPasswordCheckTipText(context);
                String description = returnObjectBean.getDescription();
                kotlin.jvm.internal.i.e(description, "temp.description");
                skyPasswordCheckTipText.setCheckTip(description);
                LinearLayout linearLayout2 = this.b1;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(0);
                }
                LinearLayout linearLayout3 = this.b1;
                if (linearLayout3 != null) {
                    linearLayout3.addView(skyPasswordCheckTipText);
                }
                if (this.i) {
                    skyPasswordCheckTipText.updateDefault();
                }
                arrayList.add(skyPasswordCheckTipText);
            }
        }
    }

    public final void P3() {
        String text;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2068740799")) {
            iSurgeon.surgeon$dispatch("2068740799", new Object[]{this});
            return;
        }
        if (!isAdded() || getActivity() == null) {
            return;
        }
        yl.d.c().b(getSelectedCountryCode(), new g());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1776434879")) {
            iSurgeon2.surgeon$dispatch("1776434879", new Object[]{this});
        } else {
            try {
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    Object systemService = activity.getSystemService("input_method");
                    kotlin.jvm.internal.i.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                    InputMethodManager inputMethodManager = (InputMethodManager) systemService;
                    SkyEditTextForPassword skyEditTextForPassword = this.T;
                    inputMethodManager.hideSoftInputFromWindow(skyEditTextForPassword != null ? skyEditTextForPassword.getWindowToken() : null, 2);
                }
            } catch (Exception e2) {
                com.aliexpress.service.utils.l.d("", e2, new Object[0]);
                dm.j.a("SkyLoginOrRegisterFragment_HideSoftInput_Error", e2);
            }
        }
        SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone = this.S;
        String str = (skyEditTextForEmailOrPhone == null || (text = skyEditTextForEmailOrPhone.getText()) == null) ? "" : text;
        if (com.aliexpress.service.utils.x.f(str)) {
            SkyEditTextForPassword skyEditTextForPassword2 = this.T;
            String text2 = skyEditTextForPassword2 != null ? skyEditTextForPassword2.getText() : null;
            String selectedCountryCode = getSelectedCountryCode();
            kotlin.jvm.internal.i.e(selectedCountryCode, "selectedCountryCode");
            String str2 = this.C;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1536906885")) {
                iSurgeon3.surgeon$dispatch("-1536906885", new Object[]{this, str, "", "", text2, selectedCountryCode, str2});
                return;
            }
            if (!E3(str)) {
                pl.a.h().w(str, text2, selectedCountryCode, str2, new HashMap(), new HashMap(), new h0(this));
                return;
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = this.x;
            PhoneRegisterParamsCheckInputParams phoneRegisterParamsCheckInputParams = new PhoneRegisterParamsCheckInputParams();
            StringBuilder sb = new StringBuilder();
            CountryItem countryItem = (CountryItem) objectRef.element;
            sb.append(countryItem != null ? countryItem.countryNumber : null);
            sb.append('-');
            sb.append(str);
            phoneRegisterParamsCheckInputParams.cellphone = sb.toString();
            phoneRegisterParamsCheckInputParams.safeTicket = "";
            phoneRegisterParamsCheckInputParams.ncToken = "";
            phoneRegisterParamsCheckInputParams.ncSessionId = "";
            phoneRegisterParamsCheckInputParams.ncSig = "";
            phoneRegisterParamsCheckInputParams.countryCode = getSelectedCountryCode();
            pl.a.h().b(getActivity(), phoneRegisterParamsCheckInputParams, new g0(this, objectRef, str, selectedCountryCode, text2));
        }
    }

    public final void Q3(int i, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1105474904")) {
            iSurgeon.surgeon$dispatch("-1105474904", new Object[]{this, Integer.valueOf(i), str});
        } else if (isAdded()) {
            if (i == 700005) {
                Z3(str);
            } else {
                ToastUtil.b(getContext(), 0, str);
            }
        }
    }

    public final void R3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1471301337")) {
            iSurgeon.surgeon$dispatch("1471301337", new Object[]{this});
            return;
        }
        SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone = this.S;
        if (skyEditTextForEmailOrPhone != null) {
            String selectedCountryCode = getSelectedCountryCode();
            kotlin.jvm.internal.i.e(selectedCountryCode, "selectedCountryCode");
            skyEditTextForEmailOrPhone.setCountryCode(selectedCountryCode);
        }
        if (com.aliexpress.sky.user.manager.b0.e().b(getSelectedCountryCode())) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1310103512")) {
                iSurgeon2.surgeon$dispatch("-1310103512", new Object[]{this});
            } else {
                List<CountryItem> listC = com.aliexpress.sky.user.manager.b0.e().c();
                int iD = com.aliexpress.sky.user.manager.b0.e().d(getSelectedCountryCode());
                if (iD < 0) {
                    this.w = 0;
                } else {
                    this.w = iD;
                }
                if (this.w < listC.size()) {
                    this.x = listC.get(this.w);
                }
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-569092")) {
                iSurgeon3.surgeon$dispatch("-569092", new Object[]{this});
                return;
            }
            List<CountryItem> listC2 = com.aliexpress.sky.user.manager.b0.e().c();
            Context context = getContext();
            this.y = context != null ? new b71.a(context, 2131560806, listC2) : null;
            if (com.aliexpress.sky.user.util.b0.i()) {
                AppCompatSpinner appCompatSpinner = this.C0;
                if (appCompatSpinner != null) {
                    appCompatSpinner.setAdapter(this.y);
                }
                AppCompatSpinner appCompatSpinner2 = this.C0;
                if (appCompatSpinner2 != null) {
                    appCompatSpinner2.setOnItemSelectedListener(this);
                }
                AppCompatSpinner appCompatSpinner3 = this.C0;
                if (appCompatSpinner3 != null) {
                    appCompatSpinner3.setSelection(this.w);
                    return;
                }
                return;
            }
            AppCompatSpinner appCompatSpinner4 = this.c0;
            if (appCompatSpinner4 != null) {
                appCompatSpinner4.setAdapter(this.y);
            }
            AppCompatSpinner appCompatSpinner5 = this.c0;
            if (appCompatSpinner5 != null) {
                appCompatSpinner5.setOnItemSelectedListener(this);
            }
            AppCompatSpinner appCompatSpinner6 = this.c0;
            if (appCompatSpinner6 != null) {
                appCompatSpinner6.setSelection(this.w);
            }
        }
    }

    public final void S3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-491337476")) {
            iSurgeon.surgeon$dispatch("-491337476", new Object[]{this});
        } else {
            z0.d.c().f(this.v1);
        }
    }

    public final void T3(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "92823878")) {
            iSurgeon.surgeon$dispatch("92823878", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        RelativeLayout relativeLayout = this.d1;
        if (relativeLayout != null) {
            relativeLayout.setEnabled(z);
        }
        ProgressBar progressBar = this.h1;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        TextView textView = this.c1;
        if (textView != null) {
            textView.setVisibility(0);
        }
        if (z) {
            if (this.i) {
                RelativeLayout relativeLayout2 = this.d1;
                if (relativeLayout2 != null) {
                    relativeLayout2.setBackgroundResource(2131234149);
                    return;
                }
                return;
            }
            RelativeLayout relativeLayout3 = this.d1;
            if (relativeLayout3 != null) {
                relativeLayout3.setBackgroundResource(2131234173);
                return;
            }
            return;
        }
        if (this.i) {
            RelativeLayout relativeLayout4 = this.d1;
            if (relativeLayout4 != null) {
                relativeLayout4.setBackgroundResource(2131234162);
                return;
            }
            return;
        }
        RelativeLayout relativeLayout5 = this.d1;
        if (relativeLayout5 != null) {
            relativeLayout5.setBackgroundResource(2131234175);
        }
    }

    public final void U3(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "995839122")) {
            iSurgeon.surgeon$dispatch("995839122", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.h = z;
        }
    }

    public final void V3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-559481861")) {
            iSurgeon.surgeon$dispatch("-559481861", new Object[]{this});
            return;
        }
        if (com.aliexpress.sky.user.manager.b0.e().b(getSelectedCountryCode())) {
            SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone = this.S;
            if (skyEditTextForEmailOrPhone != null) {
                String string = com.aidc.immortal.a.a.getString(2131886909);
                kotlin.jvm.internal.i.e(string, "getContext()\n           …on_email_or_phone_number)");
                skyEditTextForEmailOrPhone.setHint(string);
                return;
            }
            return;
        }
        SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone2 = this.S;
        if (skyEditTextForEmailOrPhone2 != null) {
            String string2 = com.aidc.immortal.a.a.getString(2131891043);
            kotlin.jvm.internal.i.e(string2, "getContext().getString(R…user_register_email_hint)");
            skyEditTextForEmailOrPhone2.setHint(string2);
        }
    }

    public final void W3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1391910015")) {
            iSurgeon.surgeon$dispatch("-1391910015", new Object[]{this, 8});
            return;
        }
        TextView textView = this.a1;
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }

    public final void X3(@NotNull ArrayList<String> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1269782959")) {
            iSurgeon.surgeon$dispatch("-1269782959", new Object[]{this, arrayList});
        } else {
            this.p = arrayList;
        }
    }

    public final void Y3(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-633590132")) {
            iSurgeon.surgeon$dispatch("-633590132", new Object[]{this, str});
        } else {
            this.B = str;
        }
    }

    public final void Z3(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1647125066")) {
            iSurgeon.surgeon$dispatch("-1647125066", new Object[]{this, str});
        } else {
            K2(2131890969, 2131890970, new h(str));
        }
    }

    public final void a4() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1122211828")) {
            iSurgeon.surgeon$dispatch("-1122211828", new Object[]{this});
            return;
        }
        FragmentActivity context = getContext();
        FragmentActivity fragmentActivity = context instanceof FragmentActivity ? context : null;
        if (fragmentActivity != null) {
            new ChooseLocationDialogFragment().show(fragmentActivity.getSupportFragmentManager(), ChooseLocationDialogFragment.b.a());
        }
    }

    public final void b4(String str, boolean z, boolean z2) {
        SkyEditTextForPassword skyEditTextForPassword;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1070595712")) {
            iSurgeon.surgeon$dispatch("-1070595712", new Object[]{this, str, Boolean.valueOf(z), Boolean.valueOf(z2)});
            return;
        }
        TextView textView = this.a1;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.a1;
        if (textView2 != null) {
            textView2.setText(str);
        }
        if (z) {
            ToastUtil.b(getContext(), 0, str);
        }
        if (!z2 || (skyEditTextForPassword = this.T) == null) {
            return;
        }
        skyEditTextForPassword.onWarning();
    }

    public final void c4(boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1971777963")) {
            iSurgeon.surgeon$dispatch("1971777963", new Object[]{this, Boolean.valueOf(z), Boolean.valueOf(z2)});
            return;
        }
        Serializable emailVerifyRequestParams = new EmailVerifyRequestParams();
        SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone = this.S;
        ((EmailVerifyRequestParams) emailVerifyRequestParams).email = skyEditTextForEmailOrPhone != null ? skyEditTextForEmailOrPhone.getText() : null;
        SkyEditTextForPassword skyEditTextForPassword = this.T;
        ((EmailVerifyRequestParams) emailVerifyRequestParams).password = skyEditTextForPassword != null ? skyEditTextForPassword.getText() : null;
        ((EmailVerifyRequestParams) emailVerifyRequestParams).safeTicket = this.B;
        ((EmailVerifyRequestParams) emailVerifyRequestParams).countryCode = getSelectedCountryCode();
        ((EmailVerifyRequestParams) emailVerifyRequestParams).isLogin = z;
        ((EmailVerifyRequestParams) emailVerifyRequestParams).accountHavePassword = z2;
        ((EmailVerifyRequestParams) emailVerifyRequestParams).accountHavePasskey = this.h;
        try {
            Intent intent = new Intent((Context) getActivity(), (Class<?>) SkyVerifyActivity.class);
            intent.putExtra("verifyRequestIntentParam", emailVerifyRequestParams);
            if (getContext() instanceof com.aliexpress.sky.user.ui.a) {
                Object context = getContext();
                kotlin.jvm.internal.i.d(context, "null cannot be cast to non-null type com.aliexpress.sky.user.ui.RegisterDataProvider");
                intent.putExtra("registerSelectedCountryCode", ((com.aliexpress.sky.user.ui.a) context).getSelectedCountryCode());
            }
            startActivity(intent);
        } catch (Exception e2) {
            dm.j.a("StartEmailVerifyPage_Error", e2);
        }
    }

    public final void d4(@NotNull String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1404406583")) {
            iSurgeon.surgeon$dispatch("1404406583", new Object[]{this, str, Boolean.valueOf(z)});
            return;
        }
        z0.d.c().f(this.v1);
        if ("EmailRegister".equals(str)) {
            c4(false, z);
            return;
        }
        if ("EmailLogin".equals(str)) {
            c4(true, z);
            return;
        }
        if ("PhoneRegister".equals(str)) {
            try {
                Intent intent = new Intent((Context) getActivity(), (Class<?>) SkyVerifyActivity.class);
                PhoneVerifyCodeParams phoneVerifyCodeParams = this.A;
                if (phoneVerifyCodeParams != null) {
                    phoneVerifyCodeParams.accountHavePassword = Boolean.valueOf(z);
                }
                intent.putExtra("verifyPhoneRequestIntentParam", (Serializable) this.A);
                if (getContext() instanceof com.aliexpress.sky.user.ui.a) {
                    Object context = getContext();
                    kotlin.jvm.internal.i.d(context, "null cannot be cast to non-null type com.aliexpress.sky.user.ui.RegisterDataProvider");
                    intent.putExtra("registerSelectedCountryCode", ((com.aliexpress.sky.user.ui.a) context).getSelectedCountryCode());
                }
                startActivity(intent);
                return;
            } catch (Exception e2) {
                dm.j.a("StartPhoneRegisterVerifyPage_Error", e2);
                return;
            }
        }
        if ("PhoneSMSLogin".equals(str)) {
            try {
                Intent intent2 = new Intent((Context) getActivity(), (Class<?>) SkyVerifyActivity.class);
                SMSCodeRequestParam sMSCodeRequestParam = new SMSCodeRequestParam();
                sMSCodeRequestParam.accountHavePassword = z;
                sMSCodeRequestParam.accountHavePasskey = this.h;
                StringBuilder sb = new StringBuilder();
                CountryItem countryItem = this.x;
                sb.append(countryItem != null ? countryItem.countryNumber : null);
                sb.append('-');
                SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone = this.S;
                sb.append(skyEditTextForEmailOrPhone != null ? skyEditTextForEmailOrPhone.getText() : null);
                sMSCodeRequestParam.cellphone = sb.toString();
                intent2.putExtra("verifyPhoneSMSLoginParam", (Serializable) sMSCodeRequestParam);
                if (getContext() instanceof com.aliexpress.sky.user.ui.a) {
                    Object context2 = getContext();
                    kotlin.jvm.internal.i.d(context2, "null cannot be cast to non-null type com.aliexpress.sky.user.ui.RegisterDataProvider");
                    intent2.putExtra("registerSelectedCountryCode", ((com.aliexpress.sky.user.ui.a) context2).getSelectedCountryCode());
                }
                startActivity(intent2);
            } catch (Exception e3) {
                dm.j.a("StartPhoneLoginVerifyPage_Error", e3);
            }
        }
    }

    public final void e4() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1107780308")) {
            iSurgeon.surgeon$dispatch("1107780308", new Object[]{this});
        } else {
            com.aliexpress.sky.user.util.c0.g(getPage(), "AEMember_register_email_exp", ke.i.j(this, getSPM_B(), "", ""), null);
        }
    }

    public final void f4() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1650213594")) {
            iSurgeon.surgeon$dispatch("-1650213594", new Object[]{this});
        } else {
            com.aliexpress.sky.user.util.c0.g(getPage(), "AEMember_register_phone_exp", ke.i.j(this, getSPM_B(), "", ""), null);
        }
    }

    public final void g4(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1878534036")) {
            iSurgeon.surgeon$dispatch("-1878534036", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (z && this.w1) {
            TextView textView = this.X;
            if (textView == null) {
                return;
            }
            textView.setVisibility(0);
            return;
        }
        TextView textView2 = this.X;
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(8);
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "302961832") ? (String) iSurgeon.surgeon$dispatch("302961832", new Object[]{this}) : "Login_Register";
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-46043216") ? (String) iSurgeon.surgeon$dispatch("-46043216", new Object[]{this}) : "loginregister";
    }

    public final void n3(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2109348589")) {
            iSurgeon.surgeon$dispatch("2109348589", new Object[]{this, str});
            return;
        }
        T3(true);
        if (str.equals("REGISTER")) {
            TextView textView = this.c1;
            if (textView == null) {
                return;
            }
            textView.setText(com.aidc.immortal.a.a.getString(2131886918));
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1052606311")) {
            iSurgeon2.surgeon$dispatch("1052606311", new Object[]{this});
            return;
        }
        TextView textView2 = this.c1;
        if (textView2 != null) {
            textView2.setText(com.aidc.immortal.a.a.getString(2131886924));
        }
        SkyEditTextForPassword skyEditTextForPassword = this.T;
        if (com.aliexpress.service.utils.x.c(skyEditTextForPassword != null ? skyEditTextForPassword.getText() : null)) {
            RelativeLayout relativeLayout = this.d1;
            if (relativeLayout != null) {
                relativeLayout.setEnabled(false);
            }
            if (this.i) {
                RelativeLayout relativeLayout2 = this.d1;
                if (relativeLayout2 != null) {
                    relativeLayout2.setBackgroundResource(2131234162);
                    return;
                }
                return;
            }
            RelativeLayout relativeLayout3 = this.d1;
            if (relativeLayout3 != null) {
                relativeLayout3.setBackgroundResource(2131234175);
                return;
            }
            return;
        }
        RelativeLayout relativeLayout4 = this.d1;
        if (relativeLayout4 != null) {
            relativeLayout4.setEnabled(true);
        }
        if (this.i) {
            RelativeLayout relativeLayout5 = this.d1;
            if (relativeLayout5 != null) {
                relativeLayout5.setBackgroundResource(2131234149);
                return;
            }
            return;
        }
        RelativeLayout relativeLayout6 = this.d1;
        if (relativeLayout6 != null) {
            relativeLayout6.setBackgroundResource(2131234173);
        }
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1237497940")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1237497940", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void o3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1103969898")) {
            iSurgeon.surgeon$dispatch("-1103969898", new Object[]{this});
        } else {
            yl.d.c().g(getSelectedCountryCode(), new b());
        }
    }

    public final void onActivityResult(int i, int i2, @Nullable Intent intent) {
        LinearLayout linearLayout;
        CountryInfo countryInfoF;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "110068159")) {
            iSurgeon.surgeon$dispatch("110068159", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), intent});
            return;
        }
        super.onActivityResult(i, i2, intent);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "673579377")) {
            iSurgeon2.surgeon$dispatch("673579377", new Object[]{this});
        } else if (Build.VERSION.SDK_INT >= 23 && (linearLayout = this.K) != null) {
            linearLayout.setForeground(null);
        }
        if (i == this.s) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-18818386")) {
                iSurgeon3.surgeon$dispatch("-18818386", new Object[]{this, Integer.valueOf(i2), intent});
                return;
            }
            String selectedCountryCode = getSelectedCountryCode();
            kotlin.jvm.internal.i.e(selectedCountryCode, "selectedCountryCode");
            this.z = selectedCountryCode;
            q61.f fVarE = com.aliexpress.sky.user.manager.c0.g().e();
            if (fVarE == null || (countryInfoF = fVarE.f(i2, intent)) == null || TextUtils.isEmpty(countryInfoF.countryCode)) {
                return;
            }
            com.aliexpress.sky.user.ui.relocate.a aVar = com.aliexpress.sky.user.ui.relocate.a.a;
            Context context = getContext();
            FragmentManager childFragmentManager = getChildFragmentManager();
            kotlin.jvm.internal.i.e(childFragmentManager, "childFragmentManager");
            String str = countryInfoF.countryCode;
            kotlin.jvm.internal.i.e(str, "countryItem.countryCode");
            aVar.b(context, childFragmentManager, str, new w0(countryInfoF, this));
        }
    }

    public final void onAttach(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1645421665")) {
            iSurgeon.surgeon$dispatch("-1645421665", new Object[]{this, context});
            return;
        }
        kotlin.jvm.internal.i.f(context, "context");
        super.onAttach(context);
        this.v = context instanceof m61.d ? (m61.d) context : null;
        String strC = ne.a.c(context);
        kotlin.jvm.internal.i.e(strC, "getWdmDeviceId(context)");
        this.C = strC;
        y61.c cVar = new y61.c();
        this.t = cVar;
        cVar.d(this);
        y61.c cVar2 = this.t;
        if (cVar2 != null) {
            cVar2.n(this.v);
        }
        this.x1 = context instanceof com.aliexpress.sky.user.ui.passkey.a.InterfaceC0008a ? (com.aliexpress.sky.user.ui.passkey.a.InterfaceC0008a) context : null;
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment, com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment, s61.e
    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "230547810")) {
            iSurgeon.surgeon$dispatch("230547810", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        try {
            Bundle arguments = getArguments();
            this.G = arguments != null ? arguments.getBoolean("forceLogin") : false;
            Bundle arguments2 = getArguments();
            this.H = arguments2 != null ? arguments2.getBoolean("forceLoginTransparent") : false;
            Bundle arguments3 = getArguments();
            String string = arguments3 != null ? arguments3.getString("source") : null;
            if (string == null) {
                string = "";
            }
            this.I = string;
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // s61.e
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        TextPaint paint;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1989473054")) {
            return (View) iSurgeon.surgeon$dispatch("-1989473054", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        EventCenter eventCenterB = EventCenter.b();
        EventType[] eventTypeArr = {EventType.build("RegisterVerifyEvent", 10000)};
        w wVar = this.z1;
        eventCenterB.e(wVar, eventTypeArr);
        EventCenter.b().e(wVar, new EventType[]{EventType.build("RegisterVerifyEvent", ResCode.URL_REQUEST_SVS_ERROR)});
        EventCenter.b().e(wVar, new EventType[]{EventType.build("RegisterVerifyEvent", 1005)});
        EventCenter.b().e(wVar, new EventType[]{EventType.build("RegisterVerifyEvent", AEWVPasskey.ERROR_CODE_SYSTEM_CALL_BACK_ERROR)});
        FragmentActivity activity = getActivity();
        if (activity != null) {
            l2.a.b(activity).c(this.A1, androidx.appcompat.app.p.a("BROADCAST_REGISTER_EMAIL_CPF_VERIFY_REGISTER_SUCCESS"));
        }
        String selectedCountryCode = getSelectedCountryCode();
        kotlin.jvm.internal.i.e(selectedCountryCode, "selectedCountryCode");
        this.z = selectedCountryCode;
        this.v1 = new a();
        View viewInflate = layoutInflater.inflate(2131560773, viewGroup, false);
        this.K = (LinearLayout) viewInflate.findViewById(2131365768);
        this.L = (ImageView) viewInflate.findViewById(2131362287);
        this.M = (TextView) viewInflate.findViewById(2131362289);
        this.N = (LinearLayout) viewInflate.findViewById(2131362288);
        this.O = (TextView) viewInflate.findViewById(2131367819);
        this.P = (TextView) viewInflate.findViewById(2131367563);
        this.Q = (SkyRegisterCountryCodeViewV3) viewInflate.findViewById(2131365766);
        this.R = (SkyRegisterCountryCodeViewV3) viewInflate.findViewById(2131365767);
        this.S = (SkyEditTextForEmailOrPhone) viewInflate.findViewById(2131361902);
        this.T = (SkyEditTextForPassword) viewInflate.findViewById(2131365305);
        this.V = viewInflate.findViewById(2131363134);
        this.W = viewInflate.findViewById(2131363132);
        this.X = (TextView) viewInflate.findViewById(2131366965);
        this.Y = (LinearLayout) viewInflate.findViewById(2131366810);
        this.Z = (AppCompatTextView) viewInflate.findViewById(2131362286);
        this.c0 = (AppCompatSpinner) viewInflate.findViewById(2131365397);
        this.C0 = (AppCompatSpinner) viewInflate.findViewById(2131365398);
        this.R0 = (EmailAutoCompleteEditText) viewInflate.findViewById(2131361901);
        this.S0 = (TextView) viewInflate.findViewById(2131363234);
        this.T0 = (LinearLayout) viewInflate.findViewById(2131365769);
        this.U0 = (LinearLayout) viewInflate.findViewById(2131366894);
        this.V0 = (LinearLayout) viewInflate.findViewById(2131366899);
        this.W0 = viewInflate.findViewById(2131363240);
        this.X0 = (TextView) viewInflate.findViewById(2131363625);
        this.Y0 = (TextView) viewInflate.findViewById(2131366457);
        this.Z0 = (TextView) viewInflate.findViewById(2131365081);
        this.a1 = (TextView) viewInflate.findViewById(2131365309);
        this.b1 = (LinearLayout) viewInflate.findViewById(2131365771);
        this.c1 = (TextView) viewInflate.findViewById(2131365208);
        this.d1 = (RelativeLayout) viewInflate.findViewById(2131365209);
        this.e1 = (RelativeLayout) viewInflate.findViewById(2131365671);
        this.f1 = (TextView) viewInflate.findViewById(2131365252);
        this.g1 = (CheckBox) viewInflate.findViewById(2131362679);
        this.h1 = (ProgressBar) viewInflate.findViewById(2131365366);
        this.i1 = (FrameLayout) viewInflate.findViewById(2131366900);
        this.j1 = (ConstraintLayout) viewInflate.findViewById(2131366898);
        this.k1 = (LinearLayout) viewInflate.findViewById(2131363622);
        this.l1 = (RemoteImageView) viewInflate.findViewById(2131365567);
        this.m1 = (LinearLayout) viewInflate.findViewById(2131365217);
        this.n1 = (TextView) viewInflate.findViewById(2131365218);
        this.o1 = (TextView) viewInflate.findViewById(2131367564);
        this.p1 = (LinearLayout) viewInflate.findViewById(2131364862);
        this.q1 = (SkySnsGuideView) viewInflate.findViewById(2131366508);
        this.r1 = (SkySnsGuideView) viewInflate.findViewById(2131366509);
        this.s1 = (SkySnsGuideView) viewInflate.findViewById(2131366510);
        this.t1 = (SkySnsGuideView) viewInflate.findViewById(2131366511);
        this.u1 = (SkySnsGuideView) viewInflate.findViewById(2131366512);
        try {
            dm.a aVar = new dm.a(getActivity());
            HashMap map = new HashMap();
            map.put("appSignature", ((String) aVar.a().get(0)).toString());
            map.put("appSignatures", aVar.a().toString());
            aj1.j.d("LoginOrRegister", "temp_hash", map);
        } catch (Exception e2) {
            e2.printStackTrace();
            dm.j.a("AppSignatureHelper", e2);
        }
        yl.i1 i1VarA = yl.i1.b.a();
        if (i1VarA != null) {
            String selectedCountryCode2 = getSelectedCountryCode();
            kotlin.jvm.internal.i.e(selectedCountryCode2, "selectedCountryCode");
            i1VarA.f(selectedCountryCode2);
        }
        com.aliexpress.sky.user.ui.passkey.a aVar2 = new com.aliexpress.sky.user.ui.passkey.a(this, this.v, this.x1);
        y61.c cVar = this.t;
        if (cVar != null) {
            cVar.o(aVar2);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "475075433")) {
            iSurgeon2.surgeon$dispatch("475075433", new Object[]{this});
        } else {
            TextView textView = this.S0;
            if (textView != null) {
                textView.setOnClickListener(new com.alibaba.aliexpress.android.search.recommend.a(this, 4));
            }
            LinearLayout linearLayout = this.T0;
            if (linearLayout != null) {
                linearLayout.setOnClickListener(new com.aliexpress.android.moduleaisku.ui.component.bottombar.h(this, 1));
            }
            LinearLayout linearLayout2 = this.U0;
            if (linearLayout2 != null) {
                linearLayout2.setOnClickListener(new com.alibaba.aliexpress.android.search.recommend.f(this, 2));
            }
            LinearLayout linearLayout3 = this.V0;
            if (linearLayout3 != null) {
                linearLayout3.setOnClickListener(new com.alibaba.global.payment.ui.widgets.r0(this, 5));
            }
            View view = this.W0;
            if (view != null) {
                view.setOnClickListener(new com.alibaba.global.payment.ui.widgets.s0(this, 4));
            }
            TextView textView2 = this.X;
            if (textView2 != null) {
                textView2.setOnClickListener(new com.aliexpress.android.aesearch.srp.module.shoppingcartfloating.a(this, 3));
            }
            TextView textView3 = this.X0;
            if (textView3 != null) {
                textView3.setOnClickListener(new v(this, i));
            }
            TextView textView4 = this.Y0;
            if (textView4 != null) {
                textView4.setOnClickListener(new com.aliexpress.android.moduleaidetail.ui.sku.widget.a(this, 2));
            }
            TextView textView5 = this.Z0;
            if (textView5 != null) {
                textView5.setOnClickListener(new com.alibaba.aliexpress.android.search.image.presenter.e(this, 5));
            }
            SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone = this.S;
            if (skyEditTextForEmailOrPhone != null) {
                skyEditTextForEmailOrPhone.setInputListener(new l0(this));
            }
            SkyEditTextForPassword skyEditTextForPassword = this.T;
            if (skyEditTextForPassword != null) {
                skyEditTextForPassword.setInputListener(new m0(this));
            }
            RelativeLayout relativeLayout = this.e1;
            if (relativeLayout != null) {
                relativeLayout.setOnClickListener(new com.alibaba.aliexpress.android.search.image.presenter.f(this, 5));
            }
            CheckBox checkBox = this.g1;
            if (checkBox != null) {
                checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.aliexpress.sky.user.ui.newloginandregister.view.y
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                        SkyLoginOrRegisterFragment.V2(this.a, compoundButton, z);
                    }
                });
            }
            RelativeLayout relativeLayout2 = this.d1;
            if (relativeLayout2 != null) {
                relativeLayout2.setOnClickListener(new com.aliexpress.adc.dev.devtools.pannel.c(this, 3));
            }
        }
        C3(null);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-87249031")) {
            iSurgeon3.surgeon$dispatch("-87249031", new Object[]{this});
        } else {
            y61.c cVar2 = this.t;
            if (cVar2 != null) {
                cVar2.f(getActivity(), getSelectedCountryCode());
            }
        }
        o3();
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1299863863")) {
            iSurgeon4.surgeon$dispatch("1299863863", new Object[]{this});
        } else {
            String strA = androidx.recyclerview.widget.b.a("ae_sky_ui", "newUICountryList", "US,SA,AE,QA,KW,BH,OM", "getInstance().getConfig(…NEW_UI_COUNTRY_CODE_LIST)");
            String selectedCountryCode3 = getSelectedCountryCode();
            kotlin.jvm.internal.i.e(selectedCountryCode3, "selectedCountryCode");
            if (kotlin.text.w.u(strA, selectedCountryCode3, false)) {
                this.i = true;
                D3();
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-1321840491")) {
                    iSurgeon5.surgeon$dispatch("-1321840491", new Object[]{this});
                } else {
                    TextView textView6 = this.P;
                    if (textView6 != null) {
                        textView6.setVisibility(8);
                    }
                    TextView textView7 = this.o1;
                    if (textView7 != null) {
                        textView7.setVisibility(0);
                    }
                    TextView textView8 = this.o1;
                    TextPaint paint2 = textView8 != null ? textView8.getPaint() : null;
                    if (paint2 != null) {
                        paint2.setFlags(8);
                    }
                    TextView textView9 = this.o1;
                    paint = textView9 != null ? textView9.getPaint() : null;
                    if (paint != null) {
                        paint.setAntiAlias(true);
                    }
                    TextView textView10 = this.o1;
                    if (textView10 != null) {
                        textView10.setOnClickListener(new com.alibaba.global.payment.ui.widgets.z(this, 2));
                    }
                }
            } else {
                this.i = false;
                ISurgeon iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "973786157")) {
                    iSurgeon6.surgeon$dispatch("973786157", new Object[]{this});
                } else {
                    TextView textView11 = this.P;
                    if (textView11 != null) {
                        textView11.setVisibility(0);
                    }
                    TextView textView12 = this.o1;
                    if (textView12 != null) {
                        textView12.setVisibility(8);
                    }
                    TextView textView13 = this.P;
                    TextPaint paint3 = textView13 != null ? textView13.getPaint() : null;
                    if (paint3 != null) {
                        paint3.setFlags(8);
                    }
                    TextView textView14 = this.P;
                    paint = textView14 != null ? textView14.getPaint() : null;
                    if (paint != null) {
                        paint.setAntiAlias(true);
                    }
                    TextView textView15 = this.P;
                    if (textView15 != null) {
                        textView15.setOnClickListener(new com.aliexpress.android.moduleaisku.ui.component.bottombar.g(this, 1));
                    }
                }
            }
            G3(this.O);
        }
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "777486080")) {
            iSurgeon7.surgeon$dispatch("777486080", new Object[]{this});
        } else if (kotlin.jvm.internal.i.a(getSelectedCountryCode(), "KR")) {
            ImageView imageView = this.L;
            if (imageView != null) {
                imageView.setImageDrawable(getResources().getDrawable(2131234048));
            }
            TextView textView16 = this.M;
            if (textView16 != null) {
                textView16.setTextColor(getResources().getColor(2131101002));
            }
            LinearLayout linearLayout4 = this.N;
            if (linearLayout4 != null) {
                linearLayout4.setBackgroundColor(getResources().getColor(2131101003));
            }
            D3();
        }
        ISurgeon iSurgeon8 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon8, "-1177273329")) {
            iSurgeon8.surgeon$dispatch("-1177273329", new Object[]{this});
        } else if (com.aliexpress.sky.user.util.b0.i()) {
            AppCompatTextView appCompatTextView = this.Z;
            if (appCompatTextView != null) {
                appCompatTextView.setText(2131888393);
            }
            AppCompatSpinner appCompatSpinner = this.c0;
            if (appCompatSpinner != null) {
                appCompatSpinner.setVisibility(8);
            }
            AppCompatSpinner appCompatSpinner2 = this.C0;
            if (appCompatSpinner2 != null) {
                appCompatSpinner2.setVisibility(0);
            }
        } else {
            AppCompatTextView appCompatTextView2 = this.Z;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setText(2131888391);
            }
            AppCompatSpinner appCompatSpinner3 = this.c0;
            if (appCompatSpinner3 != null) {
                appCompatSpinner3.setVisibility(0);
            }
            AppCompatSpinner appCompatSpinner4 = this.C0;
            if (appCompatSpinner4 != null) {
                appCompatSpinner4.setVisibility(8);
            }
        }
        ISurgeon iSurgeon9 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon9, "857103245")) {
            iSurgeon9.surgeon$dispatch("857103245", new Object[]{this});
        } else {
            String strA2 = androidx.recyclerview.widget.b.a("ae_sky_ui", "smsAuthoriseCountryList", "US,SA", "getInstance().getConfig(…HORISE_COUNTRY_CODE_LIST)");
            String selectedCountryCode4 = getSelectedCountryCode();
            kotlin.jvm.internal.i.e(selectedCountryCode4, "selectedCountryCode");
            this.j = kotlin.text.w.u(strA2, selectedCountryCode4, false);
            this.l = "true".equals(OrangeConfig.getInstance().getConfig("ae_sky_credentials", "isPasskeyButtonShow", "true"));
        }
        String strJ = ke.i.j(this, getSPM_B(), "", "");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("source", this.I);
        com.aliexpress.sky.user.util.c0.g(getPage(), "AEMember_register_signin_exp", strJ, linkedHashMap);
        return viewInflate;
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment, com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment, s61.e
    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "747163426")) {
            iSurgeon.surgeon$dispatch("747163426", new Object[]{this});
            return;
        }
        super.onDestroy();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            l2.a.b(activity).e(this.A1);
            EventCenter.b().f(this.z1);
        }
        y61.c cVar = this.t;
        if (cVar != null) {
            cVar.i();
        }
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final void onDestroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-16298051")) {
            iSurgeon.surgeon$dispatch("-16298051", new Object[]{this});
        } else {
            super.onDestroyView();
            z0.d.c().f(this.v1);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(@Nullable AdapterView<?> adapterView, @Nullable View view, int i, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2041085197")) {
            iSurgeon.surgeon$dispatch("2041085197", new Object[]{this, adapterView, view, Integer.valueOf(i), Long.valueOf(j)});
            return;
        }
        List<CountryItem> listC = com.aliexpress.sky.user.manager.b0.e().c();
        if (i < 0 || i >= listC.size()) {
            return;
        }
        this.x = listC.get(i);
        this.w = i;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(@Nullable AdapterView<?> adapterView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "669956250")) {
            iSurgeon.surgeon$dispatch("669956250", new Object[]{this, adapterView});
        }
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2005612933")) {
            iSurgeon.surgeon$dispatch("-2005612933", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
        super.onViewCreated(view, bundle);
        com.aliexpress.sky.user.util.x.c(view);
    }

    @Nullable
    public final Handler p3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "106614234") ? (Handler) iSurgeon.surgeon$dispatch("106614234", new Object[]{this}) : this.u;
    }

    @Nullable
    public final FragmentActivity q3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "29898795") ? (FragmentActivity) iSurgeon.surgeon$dispatch("29898795", new Object[]{this}) : getActivity();
    }

    @Nullable
    public final String r3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-128123875") ? (String) iSurgeon.surgeon$dispatch("-128123875", new Object[]{this}) : this.o;
    }

    @Nullable
    public final m61.d s3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "772667924") ? (m61.d) iSurgeon.surgeon$dispatch("772667924", new Object[]{this}) : this.v;
    }

    @Nullable
    public final m61.d t3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1430869309") ? (m61.d) iSurgeon.surgeon$dispatch("-1430869309", new Object[]{this}) : this.v;
    }

    public final void u3(int i, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1017616899")) {
            iSurgeon.surgeon$dispatch("-1017616899", new Object[]{this, Integer.valueOf(i), str});
            return;
        }
        HashMap map = new HashMap();
        map.put("errCode", String.valueOf(i));
        if (str != null) {
            map.put("errMsg", str);
        }
        com.aliexpress.sky.user.util.c0.e(getPage(), "AEMember_register_signin_continue_failed", map);
        if (isAdded()) {
            T3(true);
            if (com.aliexpress.service.utils.x.c(str)) {
                str = getString(2131890993);
            }
            b4(str, true, false);
        }
    }

    @NotNull
    public final String v3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2044479306")) {
            return (String) iSurgeon.surgeon$dispatch("-2044479306", new Object[]{this});
        }
        String selectedCountryCode = getSelectedCountryCode();
        kotlin.jvm.internal.i.e(selectedCountryCode, "selectedCountryCode");
        return selectedCountryCode;
    }

    @NotNull
    public final ArrayList<String> w3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "420774623") ? (ArrayList) iSurgeon.surgeon$dispatch("420774623", new Object[]{this}) : this.p;
    }

    @NotNull
    public final String x3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2107403674") ? (String) iSurgeon.surgeon$dispatch("2107403674", new Object[]{this}) : getPage();
    }

    @NotNull
    public final String y3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "716040946") ? (String) iSurgeon.surgeon$dispatch("716040946", new Object[]{this}) : getSPM_B();
    }

    @Nullable
    public final String z3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1660114785")) {
            return (String) iSurgeon.surgeon$dispatch("1660114785", new Object[]{this});
        }
        CountryItem countryItem = this.x;
        if (countryItem != null) {
            return countryItem.countryNumber;
        }
        return null;
    }
}
