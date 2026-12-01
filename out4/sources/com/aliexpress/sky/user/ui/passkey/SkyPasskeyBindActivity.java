package com.aliexpress.sky.user.ui.passkey;

import ah1.e;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.credentials.d1;
import ba0.h;
import com.alibaba.sky.auth.user.pojo.BindVerifyRequestParams;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.ui.component.bottombar.j;
import com.aliexpress.android.moduleaisku.ui.component.bottombar.k;
import com.aliexpress.android.moduleaisku.ui.component.bottombar.l;
import com.aliexpress.framework.AlgBaseActivity;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.utils.x;
import com.aliexpress.sky.user.manager.r;
import com.aliexpress.sky.user.pojo.CountryItem;
import com.aliexpress.sky.user.ui.SkyVerifyActivity;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeyBindActivity;
import com.aliexpress.sky.user.util.b0;
import com.aliexpress.sky.user.util.c0;
import com.aliexpress.sky.user.widgets.SkyEditTextForEmailOrPhone;
import com.alipay.android.phone.mobilesdk.socketcraft.framing.CloseFrame;
import com.iap.ac.android.common.log.ACMonitor;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.io.Serializable;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z61.c;
import z61.d;
import z61.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0015\u0010\u0004J7\u0010\u001e\u001a\u00020\u00072\f\u0010\u0017\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010 \u001a\u00020\u00072\f\u0010\u0017\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0016H\u0016¢\u0006\u0004\b \u0010!R$\u0010)\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u00101\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u00109\u001a\u0004\u0018\u0001028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R$\u0010?\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010\u0013\"\u0004\b=\u0010>R$\u0010G\u001a\u0004\u0018\u00010@8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010F¨\u0006H"}, d2 = {"Lcom/aliexpress/sky/user/ui/passkey/SkyPasskeyBindActivity;", "Lcom/aliexpress/framework/AlgBaseActivity;", "Landroid/widget/AdapterView$OnItemSelectedListener;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "", "str", "", "isNumeric", "(Ljava/lang/String;)Z", "needTrack", "()Z", "getPage", "()Ljava/lang/String;", "getSPM_B", "onDestroy", "Landroid/widget/AdapterView;", "parent", "Landroid/view/View;", AKPopConfig.ATTACH_MODE_VIEW, "", ProtocolConst.KEY_POSITION, "", ProtocolConst.KEY_ID, "onItemSelected", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "onNothingSelected", "(Landroid/widget/AdapterView;)V", "Landroid/widget/RelativeLayout;", "a", "Landroid/widget/RelativeLayout;", "getNext_action_button", "()Landroid/widget/RelativeLayout;", "setNext_action_button", "(Landroid/widget/RelativeLayout;)V", "next_action_button", "Landroid/widget/ProgressBar;", "b", "Landroid/widget/ProgressBar;", "getPb_register_or_login_progressbar", "()Landroid/widget/ProgressBar;", "setPb_register_or_login_progressbar", "(Landroid/widget/ProgressBar;)V", "pb_register_or_login_progressbar", "Landroid/widget/TextView;", "c", "Landroid/widget/TextView;", "getNext_action_text", "()Landroid/widget/TextView;", "setNext_action_text", "(Landroid/widget/TextView;)V", "next_action_text", "i", "Ljava/lang/String;", "getMSecurityTicket", "setMSecurityTicket", "(Ljava/lang/String;)V", "mSecurityTicket", "Landroid/os/Handler;", "k", "Landroid/os/Handler;", "getSMainHandler", "()Landroid/os/Handler;", "setSMainHandler", "(Landroid/os/Handler;)V", "sMainHandler", "SkyUser_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSkyPasskeyBindActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SkyPasskeyBindActivity.kt\ncom/aliexpress/sky/user/ui/passkey/SkyPasskeyBindActivity\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,395:1\n107#2:396\n79#2,22:397\n*S KotlinDebug\n*F\n+ 1 SkyPasskeyBindActivity.kt\ncom/aliexpress/sky/user/ui/passkey/SkyPasskeyBindActivity\n*L\n189#1:396\n189#1:397,22\n*E\n"})
public final class SkyPasskeyBindActivity extends AlgBaseActivity implements AdapterView.OnItemSelectedListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public RelativeLayout next_action_button;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public ProgressBar pb_register_or_login_progressbar;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public TextView next_action_text;

    @NotNull
    public String d = "";

    @NotNull
    public String e = "US";
    public int f;

    @Nullable
    public CountryItem g;

    @NotNull
    public final Pattern h;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    public String mSecurityTicket;

    @Nullable
    public b71.a j;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    public Handler sMainHandler;

    @Nullable
    public LinearLayout l;

    @Nullable
    public LinearLayout m;

    @Nullable
    public SkyEditTextForEmailOrPhone n;

    @Nullable
    public RelativeLayout o;

    @Nullable
    public AppCompatSpinner p;

    @Nullable
    public AppCompatSpinner q;

    @Nullable
    public TextView r;

    @Nullable
    public String s;

    @Nullable
    public String t;

    @Nullable
    public String u;

    @NotNull
    public final c v;

    /* JADX WARN: Type inference failed for: r0v2, types: [z61.c] */
    public SkyPasskeyBindActivity() {
        Pattern patternCompile = Pattern.compile("[0-9]*");
        i.e(patternCompile, "compile(\"[0-9]*\")");
        this.h = patternCompile;
        this.mSecurityTicket = "";
        this.s = "";
        this.t = "";
        this.u = "false";
        this.v = new com.aliexpress.service.eventcenter.a() { // from class: z61.c
            public final void onEventHandler(EventBean eventBean) {
                SkyPasskeyBindActivity.k(this.a, eventBean);
            }
        };
    }

    public static final void access$jumpToVerifyActivity(SkyPasskeyBindActivity skyPasskeyBindActivity, int i) {
        skyPasskeyBindActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1193806404")) {
            iSurgeon.surgeon$dispatch("-1193806404", new Object[]{skyPasskeyBindActivity, Integer.valueOf(i)});
            return;
        }
        Intent intent = new Intent((Context) skyPasskeyBindActivity, (Class<?>) SkyVerifyActivity.class);
        BindVerifyRequestParams bindVerifyRequestParams = new BindVerifyRequestParams();
        bindVerifyRequestParams.account = skyPasskeyBindActivity.d;
        bindVerifyRequestParams.safeTicket = skyPasskeyBindActivity.mSecurityTicket;
        bindVerifyRequestParams.countryCode = skyPasskeyBindActivity.e;
        bindVerifyRequestParams.bindType = i;
        bindVerifyRequestParams.isBind = true;
        intent.putExtra("verifyEmailOrPhoneForBindParam", (Serializable) bindVerifyRequestParams);
        intent.putExtra("isNeedLanding", skyPasskeyBindActivity.u);
        intent.putExtra("source", skyPasskeyBindActivity.t);
        intent.putExtra(ACMonitor.EVENT_PARAM_KEY_BIZ_CODE, skyPasskeyBindActivity.s);
        skyPasskeyBindActivity.startActivity(intent);
    }

    public static final void access$onBtnEnable(SkyPasskeyBindActivity skyPasskeyBindActivity) {
        skyPasskeyBindActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1217366638")) {
            iSurgeon.surgeon$dispatch("-1217366638", new Object[]{skyPasskeyBindActivity});
            return;
        }
        RelativeLayout relativeLayout = skyPasskeyBindActivity.o;
        if (relativeLayout != null) {
            relativeLayout.setEnabled(true);
        }
        ProgressBar progressBar = skyPasskeyBindActivity.pb_register_or_login_progressbar;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        RelativeLayout relativeLayout2 = skyPasskeyBindActivity.o;
        if (relativeLayout2 != null) {
            relativeLayout2.setBackgroundResource(2131234149);
        }
        TextView textView = skyPasskeyBindActivity.next_action_text;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
    }

    public static final void access$onEmptyEdit(SkyPasskeyBindActivity skyPasskeyBindActivity) {
        skyPasskeyBindActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1909689190")) {
            iSurgeon.surgeon$dispatch("-1909689190", new Object[]{skyPasskeyBindActivity});
            return;
        }
        Handler handler = skyPasskeyBindActivity.sMainHandler;
        if (handler != null) {
            handler.post(new h(skyPasskeyBindActivity, 5));
        }
    }

    public static final void access$onWarning(SkyPasskeyBindActivity skyPasskeyBindActivity, String str) {
        skyPasskeyBindActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-410440353")) {
            iSurgeon.surgeon$dispatch("-410440353", new Object[]{skyPasskeyBindActivity, str});
            return;
        }
        SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone = skyPasskeyBindActivity.n;
        if (skyEditTextForEmailOrPhone != null) {
            skyEditTextForEmailOrPhone.onWarning();
        }
        if (x.f(str)) {
            TextView textView = skyPasskeyBindActivity.r;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = skyPasskeyBindActivity.r;
            if (textView2 == null) {
                return;
            }
            textView2.setText(str);
        }
    }

    public static void k(SkyPasskeyBindActivity skyPasskeyBindActivity, EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-79206265")) {
            iSurgeon.surgeon$dispatch("-79206265", new Object[]{skyPasskeyBindActivity, eventBean});
            return;
        }
        EventType eventType = eventBean.eventType;
        if (eventType == null || !eventType.name.equals("AccountEventNew")) {
            return;
        }
        int i = eventBean.eventType.id;
        if (i == 1009) {
            com.aliexpress.sky.user.manager.c.c().d(skyPasskeyBindActivity);
            skyPasskeyBindActivity.finish();
        } else if (i == 1007) {
            com.aliexpress.sky.user.manager.c.c().d(skyPasskeyBindActivity);
            skyPasskeyBindActivity.finish();
        }
    }

    public static void l(SkyPasskeyBindActivity skyPasskeyBindActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1893179524")) {
            iSurgeon.surgeon$dispatch("-1893179524", new Object[]{skyPasskeyBindActivity, view});
        } else {
            com.aliexpress.sky.user.manager.c.c().d(skyPasskeyBindActivity);
            skyPasskeyBindActivity.finish();
        }
    }

    public static void m(SkyPasskeyBindActivity skyPasskeyBindActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "456957401")) {
            iSurgeon.surgeon$dispatch("456957401", new Object[]{skyPasskeyBindActivity, view});
            return;
        }
        SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone = skyPasskeyBindActivity.n;
        String strValueOf = String.valueOf(skyEditTextForEmailOrPhone != null ? skyEditTextForEmailOrPhone.getText() : null);
        int length = strValueOf.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = i.h(strValueOf.charAt(!z ? i : length), 32) <= 0;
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
        String strC = e.c(length, 1, i, strValueOf);
        skyPasskeyBindActivity.d = strC;
        if (x.c(strC)) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-567402951")) {
            iSurgeon2.surgeon$dispatch("-567402951", new Object[]{skyPasskeyBindActivity});
        } else {
            RelativeLayout relativeLayout = skyPasskeyBindActivity.o;
            if (relativeLayout != null) {
                relativeLayout.setEnabled(false);
            }
            ProgressBar progressBar = skyPasskeyBindActivity.pb_register_or_login_progressbar;
            if (progressBar != null) {
                progressBar.setVisibility(0);
            }
            RelativeLayout relativeLayout2 = skyPasskeyBindActivity.o;
            if (relativeLayout2 != null) {
                relativeLayout2.setBackgroundResource(2131234149);
            }
            TextView textView = skyPasskeyBindActivity.next_action_text;
            if (textView != null) {
                textView.setVisibility(8);
            }
        }
        boolean zIsNumeric = skyPasskeyBindActivity.isNumeric(skyPasskeyBindActivity.d);
        r rVar = r.a;
        if (!zIsNumeric) {
            c0.o(skyPasskeyBindActivity.getPage(), "passkey_register_bind_clk", d1.c("type", "email"));
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1040994573")) {
                iSurgeon3.surgeon$dispatch("-1040994573", new Object[]{skyPasskeyBindActivity});
                return;
            } else {
                rVar.w(skyPasskeyBindActivity.d, new d(skyPasskeyBindActivity));
                return;
            }
        }
        c0.o(skyPasskeyBindActivity.getPage(), "passkey_register_bind_clk", d1.c("type", "phone"));
        StringBuilder sb = new StringBuilder();
        CountryItem countryItem = skyPasskeyBindActivity.g;
        sb.append(countryItem != null ? countryItem.countryNumber : null);
        sb.append('-');
        sb.append(skyPasskeyBindActivity.d);
        skyPasskeyBindActivity.d = sb.toString();
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1212716001")) {
            iSurgeon4.surgeon$dispatch("1212716001", new Object[]{skyPasskeyBindActivity});
        } else {
            rVar.u(skyPasskeyBindActivity.d, new z61.e(skyPasskeyBindActivity));
        }
    }

    public static void n(SkyPasskeyBindActivity skyPasskeyBindActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1109800549")) {
            iSurgeon.surgeon$dispatch("-1109800549", new Object[]{skyPasskeyBindActivity, view});
            return;
        }
        SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone = skyPasskeyBindActivity.n;
        if (skyEditTextForEmailOrPhone != null) {
            skyEditTextForEmailOrPhone.clearFocus();
        }
    }

    public static void o(SkyPasskeyBindActivity skyPasskeyBindActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-321690752")) {
            iSurgeon.surgeon$dispatch("-321690752", new Object[]{skyPasskeyBindActivity});
            return;
        }
        skyPasskeyBindActivity.p();
        SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone = skyPasskeyBindActivity.n;
        if (skyEditTextForEmailOrPhone != null) {
            skyEditTextForEmailOrPhone.onEditing("");
        }
        TextView textView = skyPasskeyBindActivity.r;
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }

    @Nullable
    public final String getMSecurityTicket() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-590462133") ? (String) iSurgeon.surgeon$dispatch("-590462133", new Object[]{this}) : this.mSecurityTicket;
    }

    @Nullable
    public final RelativeLayout getNext_action_button() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1728657501") ? (RelativeLayout) iSurgeon.surgeon$dispatch("1728657501", new Object[]{this}) : this.next_action_button;
    }

    @Nullable
    public final TextView getNext_action_text() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1633237286") ? (TextView) iSurgeon.surgeon$dispatch("1633237286", new Object[]{this}) : this.next_action_text;
    }

    @NotNull
    public String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-362967693") ? (String) iSurgeon.surgeon$dispatch("-362967693", new Object[]{this}) : "passkey_register_success";
    }

    @Nullable
    public final ProgressBar getPb_register_or_login_progressbar() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1062229711") ? (ProgressBar) iSurgeon.surgeon$dispatch("-1062229711", new Object[]{this}) : this.pb_register_or_login_progressbar;
    }

    @Nullable
    public final Handler getSMainHandler() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1431176936") ? (Handler) iSurgeon.surgeon$dispatch("1431176936", new Object[]{this}) : this.sMainHandler;
    }

    @NotNull
    public String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "784977989") ? (String) iSurgeon.surgeon$dispatch("784977989", new Object[]{this}) : "passkeyregistersuccess";
    }

    public final boolean isNumeric(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1427534685")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1427534685", new Object[]{this, str})).booleanValue();
        }
        if (x.c(str)) {
            return false;
        }
        return this.h.matcher(str).matches();
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1383821889")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1383821889", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public void onBackPressed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1409733930")) {
            iSurgeon.surgeon$dispatch("-1409733930", new Object[]{this});
        } else {
            super/*androidx.activity.ComponentActivity*/.onBackPressed();
            com.aliexpress.sky.user.manager.c.c().d(this);
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-21991241")) {
            iSurgeon.surgeon$dispatch("-21991241", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        setContentView(2131560757);
        this.sMainHandler = new Handler(Looper.getMainLooper());
        com.aliexpress.sky.user.util.x.f(this);
        Intent intent = getIntent();
        if (intent != null) {
            String stringExtra = intent.getStringExtra("selectedCountryCode");
            if (x.f(stringExtra) && stringExtra != null) {
                this.e = stringExtra;
            }
            this.u = intent.getStringExtra("isNeedLanding");
            this.s = intent.getStringExtra(ACMonitor.EVENT_PARAM_KEY_BIZ_CODE);
            this.t = intent.getStringExtra("source");
        }
        this.pb_register_or_login_progressbar = (ProgressBar) findViewById(2131365366);
        this.next_action_text = (TextView) findViewById(2131365208);
        this.l = (LinearLayout) findViewById(2131366895);
        this.m = (LinearLayout) findViewById(2131365287);
        this.n = (SkyEditTextForEmailOrPhone) findViewById(2131361902);
        this.o = (RelativeLayout) findViewById(2131365209);
        this.p = (AppCompatSpinner) findViewById(2131365397);
        this.q = (AppCompatSpinner) findViewById(2131365398);
        this.r = (TextView) findViewById(2131363265);
        c0.h(getPage(), "passkey_register_success_exp", null);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2031441076")) {
            iSurgeon2.surgeon$dispatch("2031441076", new Object[]{this});
        } else {
            SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone = this.n;
            if (skyEditTextForEmailOrPhone != null) {
                skyEditTextForEmailOrPhone.setNormalGroundResource(2131234224);
            }
            SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone2 = this.n;
            if (skyEditTextForEmailOrPhone2 != null) {
                skyEditTextForEmailOrPhone2.setonEditbackground(2131234227);
            }
            SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone3 = this.n;
            if (skyEditTextForEmailOrPhone3 != null) {
                skyEditTextForEmailOrPhone3.setOnWarningBackground(2131234229);
            }
            p();
            if (b0.i()) {
                AppCompatSpinner appCompatSpinner = this.p;
                if (appCompatSpinner != null) {
                    appCompatSpinner.setVisibility(8);
                }
                AppCompatSpinner appCompatSpinner2 = this.q;
                if (appCompatSpinner2 != null) {
                    appCompatSpinner2.setVisibility(0);
                }
            } else {
                AppCompatSpinner appCompatSpinner3 = this.p;
                if (appCompatSpinner3 != null) {
                    appCompatSpinner3.setVisibility(0);
                }
                AppCompatSpinner appCompatSpinner4 = this.q;
                if (appCompatSpinner4 != null) {
                    appCompatSpinner4.setVisibility(8);
                }
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1118725300")) {
            iSurgeon3.surgeon$dispatch("1118725300", new Object[]{this});
        } else {
            LinearLayout linearLayout = this.l;
            if (linearLayout != null) {
                linearLayout.setOnClickListener(new j(this, 4));
            }
            LinearLayout linearLayout2 = this.m;
            if (linearLayout2 != null) {
                linearLayout2.setOnClickListener(new k(this, 2));
            }
            SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone4 = this.n;
            if (skyEditTextForEmailOrPhone4 != null) {
                skyEditTextForEmailOrPhone4.setInputListener(new f(this));
            }
            RelativeLayout relativeLayout = this.o;
            if (relativeLayout != null) {
                relativeLayout.setOnClickListener(new l(this, 2));
            }
            EventCenter eventCenterB = EventCenter.b();
            EventType[] eventTypeArr = {EventType.build("AccountEventNew", CloseFrame.TOOBIG)};
            c cVar = this.v;
            eventCenterB.e(cVar, eventTypeArr);
            EventCenter.b().e(cVar, new EventType[]{EventType.build("AccountEventNew", CloseFrame.NO_UTF8)});
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-595446812")) {
            iSurgeon4.surgeon$dispatch("-595446812", new Object[]{this});
            return;
        }
        SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone5 = this.n;
        if (skyEditTextForEmailOrPhone5 != null) {
            skyEditTextForEmailOrPhone5.setCountryCode(this.e);
        }
        if (com.aliexpress.sky.user.manager.b0.e().b(this.e)) {
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "1114783347")) {
                iSurgeon5.surgeon$dispatch("1114783347", new Object[]{this});
            } else {
                List<CountryItem> listC = com.aliexpress.sky.user.manager.b0.e().c();
                int iD = com.aliexpress.sky.user.manager.b0.e().d(this.e);
                if (iD < 0) {
                    this.f = 0;
                } else {
                    this.f = iD;
                }
                if (this.f < listC.size()) {
                    this.g = listC.get(this.f);
                }
            }
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-1546071343")) {
                iSurgeon6.surgeon$dispatch("-1546071343", new Object[]{this});
                return;
            }
            this.j = new b71.a(this, 2131560806, com.aliexpress.sky.user.manager.b0.e().c());
            if (b0.i()) {
                AppCompatSpinner appCompatSpinner5 = this.q;
                if (appCompatSpinner5 != null) {
                    appCompatSpinner5.setAdapter(this.j);
                }
                AppCompatSpinner appCompatSpinner6 = this.q;
                if (appCompatSpinner6 != null) {
                    appCompatSpinner6.setOnItemSelectedListener(this);
                }
                AppCompatSpinner appCompatSpinner7 = this.q;
                if (appCompatSpinner7 != null) {
                    appCompatSpinner7.setSelection(this.f);
                    return;
                }
                return;
            }
            AppCompatSpinner appCompatSpinner8 = this.p;
            if (appCompatSpinner8 != null) {
                appCompatSpinner8.setAdapter(this.j);
            }
            AppCompatSpinner appCompatSpinner9 = this.p;
            if (appCompatSpinner9 != null) {
                appCompatSpinner9.setOnItemSelectedListener(this);
            }
            AppCompatSpinner appCompatSpinner10 = this.p;
            if (appCompatSpinner10 != null) {
                appCompatSpinner10.setSelection(this.f);
            }
        }
    }

    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-926484041")) {
            iSurgeon.surgeon$dispatch("-926484041", new Object[]{this});
        } else {
            super.onDestroy();
            EventCenter.b().f(this.v);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(@Nullable AdapterView<?> parent, @Nullable View view, int position, long id) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1619474974")) {
            iSurgeon.surgeon$dispatch("-1619474974", new Object[]{this, parent, view, Integer.valueOf(position), Long.valueOf(id)});
            return;
        }
        List<CountryItem> listC = com.aliexpress.sky.user.manager.b0.e().c();
        if (position < 0 || position >= listC.size()) {
            return;
        }
        this.g = listC.get(position);
        this.f = position;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(@Nullable AdapterView<?> parent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-158466897")) {
            iSurgeon.surgeon$dispatch("-158466897", new Object[]{this, parent});
        }
    }

    public final void p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1700490509")) {
            iSurgeon.surgeon$dispatch("1700490509", new Object[]{this});
            return;
        }
        RelativeLayout relativeLayout = this.o;
        if (relativeLayout != null) {
            relativeLayout.setEnabled(false);
        }
        ProgressBar progressBar = this.pb_register_or_login_progressbar;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        RelativeLayout relativeLayout2 = this.o;
        if (relativeLayout2 != null) {
            relativeLayout2.setBackgroundResource(2131234162);
        }
        TextView textView = this.next_action_text;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
    }

    public final void setMSecurityTicket(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-842643573")) {
            iSurgeon.surgeon$dispatch("-842643573", new Object[]{this, str});
        } else {
            this.mSecurityTicket = str;
        }
    }

    public final void setNext_action_button(@Nullable RelativeLayout relativeLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1219035903")) {
            iSurgeon.surgeon$dispatch("1219035903", new Object[]{this, relativeLayout});
        } else {
            this.next_action_button = relativeLayout;
        }
    }

    public final void setNext_action_text(@Nullable TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-247875874")) {
            iSurgeon.surgeon$dispatch("-247875874", new Object[]{this, textView});
        } else {
            this.next_action_text = textView;
        }
    }

    public final void setPb_register_or_login_progressbar(@Nullable ProgressBar progressBar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "155088289")) {
            iSurgeon.surgeon$dispatch("155088289", new Object[]{this, progressBar});
        } else {
            this.pb_register_or_login_progressbar = progressBar;
        }
    }

    public final void setSMainHandler(@Nullable Handler handler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-680365374")) {
            iSurgeon.surgeon$dispatch("-680365374", new Object[]{this, handler});
        } else {
            this.sMainHandler = handler;
        }
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
