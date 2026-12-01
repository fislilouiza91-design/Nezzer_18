package com.aliexpress.sky.user.ui;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bm.p0;
import com.alibaba.sky.auth.user.pojo.RegisterValidatorList;
import com.alibaba.sky.auth.user.pojo.SetPasswordResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.headerimage.p;
import com.aliexpress.app.AEApp;
import com.aliexpress.sky.user.util.c0;
import com.aliexpress.sky.user.util.x;
import com.aliexpress.sky.user.widgets.SkyEditTextForPassword;
import com.aliexpress.sky.user.widgets.SkyPasswordCheckTipText;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Properties;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yl.i1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003¨\u0006\u000b"}, d2 = {"Lcom/aliexpress/sky/user/ui/SkySetPasswordActivity;", "Lcom/aliexpress/sky/user/ui/SkyBaseTrackActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "finish", "onDestroy", "SkyUser_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSkySetPasswordActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SkySetPasswordActivity.kt\ncom/aliexpress/sky/user/ui/SkySetPasswordActivity\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,308:1\n107#2:309\n79#2,22:310\n*S KotlinDebug\n*F\n+ 1 SkySetPasswordActivity.kt\ncom/aliexpress/sky/user/ui/SkySetPasswordActivity\n*L\n180#1:309\n180#1:310,22\n*E\n"})
public final class SkySetPasswordActivity extends SkyBaseTrackActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean e;
    public boolean g;

    @Nullable
    public SkyEditTextForPassword h;

    @Nullable
    public ImageView i;

    @Nullable
    public TextView j;

    @Nullable
    public TextView k;

    @Nullable
    public TextView l;

    @Nullable
    public TextView m;

    @Nullable
    public LinearLayout n;

    @Nullable
    public LinearLayout o;

    @Nullable
    public LinearLayout p;

    @Nullable
    public ProgressBar q;

    @Nullable
    public RelativeLayout r;

    @Nullable
    public String a = "";
    public boolean b = true;

    @NotNull
    public final ArrayList<SkyPasswordCheckTipText> c = new ArrayList<>();

    @NotNull
    public String d = "";

    @NotNull
    public final Handler f = new Handler(Looper.getMainLooper());

    public static void k(SkySetPasswordActivity skySetPasswordActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "527321020")) {
            iSurgeon.surgeon$dispatch("527321020", new Object[]{skySetPasswordActivity, view});
            return;
        }
        HashMap mapB = androidx.appcompat.widget.k.b("closeType", "1");
        if (kotlin.jvm.internal.i.a(skySetPasswordActivity.a, "email")) {
            c0.o("AELoginPwdSetting", "register_email_addpassword_close", mapB);
        } else {
            c0.o("AELoginPwdSetting", "register_phone_addpassword_close", mapB);
        }
        skySetPasswordActivity.finish();
    }

    public static void l(SkySetPasswordActivity skySetPasswordActivity, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1256723734")) {
            iSurgeon.surgeon$dispatch("-1256723734", new Object[]{skySetPasswordActivity, objectRef, objectRef2});
            return;
        }
        SetPasswordResult setPasswordResult = (SetPasswordResult) objectRef.element;
        Exception exc = (Exception) objectRef2.element;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1920136224")) {
            iSurgeon2.surgeon$dispatch("-1920136224", new Object[]{skySetPasswordActivity, setPasswordResult, exc});
            return;
        }
        if (skySetPasswordActivity.e) {
            return;
        }
        if (exc != null) {
            skySetPasswordActivity.p(exc.getMessage());
            skySetPasswordActivity.finish();
        } else if (setPasswordResult != null) {
            if (!setPasswordResult.getSuccess()) {
                skySetPasswordActivity.p(setPasswordResult.getCodeInfo());
                return;
            }
            if (kotlin.jvm.internal.i.a(skySetPasswordActivity.a, "email")) {
                ke.i.d("register_email_addpassword_success", (Properties) null);
            } else {
                ke.i.d("register_phone_addpassword_success", (Properties) null);
            }
            skySetPasswordActivity.g = true;
            skySetPasswordActivity.finish();
        }
    }

    public static Object m(final SkySetPasswordActivity skySetPasswordActivity, d61.f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "236552485")) {
            return iSurgeon.surgeon$dispatch("236552485", new Object[]{skySetPasswordActivity, eVar});
        }
        p0 p0Var = new p0();
        p0Var.b(skySetPasswordActivity.d);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        try {
            objectRef.element = p0Var.request();
        } catch (Exception e) {
            objectRef2.element = e;
            dm.j.a("SkySetPasswordActivity_setNextStepBtnListener_error", e);
        }
        skySetPasswordActivity.f.post(new Runnable() { // from class: com.aliexpress.sky.user.ui.i
            @Override // java.lang.Runnable
            public final void run() {
                SkySetPasswordActivity.l(this.a, objectRef, objectRef2);
            }
        });
        return null;
    }

    public static void n(SkySetPasswordActivity skySetPasswordActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1018783321")) {
            iSurgeon.surgeon$dispatch("-1018783321", new Object[]{skySetPasswordActivity, view});
            return;
        }
        if (kotlin.jvm.internal.i.a(skySetPasswordActivity.a, "email")) {
            c0.o("AELoginPwdSetting", "register_email_addpassword_submit", null);
        } else {
            c0.o("AELoginPwdSetting", "register_phone_addpassword_submit", null);
        }
        ProgressBar progressBar = skySetPasswordActivity.q;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        TextView textView = skySetPasswordActivity.m;
        if (textView != null) {
            textView.setVisibility(8);
        }
        RelativeLayout relativeLayout = skySetPasswordActivity.r;
        if (relativeLayout != null) {
            relativeLayout.setEnabled(false);
        }
        SkyEditTextForPassword skyEditTextForPassword = skySetPasswordActivity.h;
        if (skyEditTextForPassword != null) {
            skyEditTextForPassword.clearFocus();
        }
        SkyEditTextForPassword skyEditTextForPassword2 = skySetPasswordActivity.h;
        String strValueOf = String.valueOf(skyEditTextForPassword2 != null ? skyEditTextForPassword2.getText() : null);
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
        skySetPasswordActivity.d = ah1.e.c(length, 1, i, strValueOf);
        d61.e.b().b(new com.alibaba.global.payment.ui.widgets.a(skySetPasswordActivity));
    }

    public static void o(SkySetPasswordActivity skySetPasswordActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "83709597")) {
            iSurgeon.surgeon$dispatch("83709597", new Object[]{skySetPasswordActivity, view});
            return;
        }
        HashMap mapB = androidx.appcompat.widget.k.b("closeType", "2");
        if (kotlin.jvm.internal.i.a(skySetPasswordActivity.a, "email")) {
            c0.o("AELoginPwdSetting", "register_email_addpassword_close", mapB);
        } else {
            c0.o("AELoginPwdSetting", "register_phone_addpassword_close", mapB);
        }
        skySetPasswordActivity.finish();
    }

    public void finish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1801465901")) {
            iSurgeon.surgeon$dispatch("-1801465901", new Object[]{this});
            return;
        }
        super/*android.app.Activity*/.finish();
        try {
            com.aliexpress.sky.user.manager.c.c().d(this);
            String str = ql.a.e().i().accountName;
            kotlin.jvm.internal.i.e(str, "accountName");
            t.p(str, " ", "");
            AEApp aEApp = com.aidc.immortal.a.a;
            SharedPreferences sharedPreferences = aEApp.getSharedPreferences(aEApp.getPackageName(), 0);
            kotlin.jvm.internal.i.e(sharedPreferences, "getContext().getSharedPr…ackageName, MODE_PRIVATE)");
            sharedPreferences.edit().putBoolean("isAccountHavePassword".concat(str), this.g).apply();
        } catch (Exception e) {
            dm.j.a("SkySetPasswordActivity_finish_error", e);
        }
    }

    @Override // com.aliexpress.sky.user.ui.SkyBaseTrackActivity, com.aliexpress.sky.user.ui.SkyBaseStatusBarActivity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "35265417")) {
            iSurgeon.surgeon$dispatch("35265417", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        setContentView(2131560760);
        x.f(this);
        x.d(this);
        this.h = (SkyEditTextForPassword) findViewById(2131366338);
        this.i = (ImageView) findViewById(2131362816);
        this.j = (TextView) findViewById(2131362817);
        this.n = (LinearLayout) findViewById(2131366896);
        this.o = (LinearLayout) findViewById(2131366895);
        this.l = (TextView) findViewById(2131365216);
        this.m = (TextView) findViewById(2131365208);
        this.q = (ProgressBar) findViewById(2131365366);
        this.r = (RelativeLayout) findViewById(2131365209);
        this.k = (TextView) findViewById(2131365309);
        this.p = (LinearLayout) findViewById(2131366337);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "123498502")) {
            iSurgeon2.surgeon$dispatch("123498502", new Object[]{this});
        } else {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1095430313")) {
                iSurgeon3.surgeon$dispatch("-1095430313", new Object[]{this});
            } else {
                TextView textView = this.m;
                if (textView != null) {
                    textView.setVisibility(0);
                }
                TextView textView2 = this.m;
                if (textView2 != null) {
                    textView2.setText(com.aidc.immortal.a.a.getString(2131890535));
                }
                ProgressBar progressBar = this.q;
                if (progressBar != null) {
                    progressBar.setVisibility(8);
                }
                RelativeLayout relativeLayout = this.r;
                if (relativeLayout != null) {
                    relativeLayout.setEnabled(false);
                }
                RelativeLayout relativeLayout2 = this.r;
                if (relativeLayout2 != null) {
                    relativeLayout2.setBackgroundResource(2131234175);
                }
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-883798185")) {
                    iSurgeon4.surgeon$dispatch("-883798185", new Object[]{this});
                } else {
                    RelativeLayout relativeLayout3 = this.r;
                    if (relativeLayout3 != null) {
                        relativeLayout3.setOnClickListener(new com.aliexpress.android.aeaicart.ui.dialog.i(this, 1));
                    }
                }
            }
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-1902506667")) {
                iSurgeon5.surgeon$dispatch("-1902506667", new Object[]{this});
            } else {
                i1 i1VarA = i1.b.a();
                RegisterValidatorList registerValidatorListC = i1VarA != null ? i1VarA.c() : null;
                ArrayList<SkyPasswordCheckTipText> arrayList = this.c;
                arrayList.clear();
                if (registerValidatorListC != null && registerValidatorListC.getReturnObject() != null) {
                    LinearLayout linearLayout = this.p;
                    if (linearLayout != null) {
                        linearLayout.removeAllViews();
                    }
                    for (RegisterValidatorList.ReturnObjectBean returnObjectBean : registerValidatorListC.getReturnObject()) {
                        SkyPasswordCheckTipText skyPasswordCheckTipText = new SkyPasswordCheckTipText(this);
                        String description = returnObjectBean.getDescription();
                        kotlin.jvm.internal.i.e(description, "temp.description");
                        skyPasswordCheckTipText.setCheckTip(description);
                        LinearLayout linearLayout2 = this.p;
                        if (linearLayout2 != null) {
                            linearLayout2.setVisibility(0);
                        }
                        LinearLayout linearLayout3 = this.p;
                        if (linearLayout3 != null) {
                            linearLayout3.addView(skyPasswordCheckTipText);
                        }
                        arrayList.add(skyPasswordCheckTipText);
                    }
                }
            }
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "588466043")) {
                iSurgeon6.surgeon$dispatch("588466043", new Object[]{this});
            } else {
                SkyEditTextForPassword skyEditTextForPassword = this.h;
                if (skyEditTextForPassword != null) {
                    skyEditTextForPassword.setInputListener(new j(this));
                }
            }
            ISurgeon iSurgeon7 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon7, "-1622932250")) {
                iSurgeon7.surgeon$dispatch("-1622932250", new Object[]{this});
            } else {
                LinearLayout linearLayout4 = this.o;
                if (linearLayout4 != null) {
                    linearLayout4.setOnClickListener(new com.aliexpress.android.aeaicart.ui.dialog.j(this, 1));
                }
                TextView textView3 = this.l;
                if (textView3 != null) {
                    textView3.setOnClickListener(new p(this, 3));
                }
            }
            SkyEditTextForPassword skyEditTextForPassword2 = this.h;
            if (skyEditTextForPassword2 != null) {
                String string = getString(2131886449);
                kotlin.jvm.internal.i.e(string, "getString(R.string.account_password)");
                skyEditTextForPassword2.setHint(string);
            }
            ISurgeon iSurgeon8 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon8, "-861739225")) {
                iSurgeon8.surgeon$dispatch("-861739225", new Object[]{this});
            } else if (kotlin.jvm.internal.i.a(tg0.e.q().g(), "KR")) {
                ImageView imageView = this.i;
                if (imageView != null) {
                    imageView.setImageDrawable(getResources().getDrawable(2131234048));
                }
                TextView textView4 = this.j;
                if (textView4 != null) {
                    textView4.setTextColor(getResources().getColor(2131101002));
                }
                LinearLayout linearLayout5 = this.n;
                if (linearLayout5 != null) {
                    linearLayout5.setBackgroundColor(getResources().getColor(2131101003));
                }
            }
        }
        this.e = false;
        Intent intent = getIntent();
        this.a = intent.getStringExtra("setPasswordPageParams");
        intent.getStringExtra("account");
        if (kotlin.jvm.internal.i.a(this.a, "email")) {
            c0.h("AELoginPwdSetting", "register_email_addpassword", null);
        } else {
            c0.h("AELoginPwdSetting", "register_phone_addpassword", null);
        }
    }

    @Override // com.aliexpress.sky.user.ui.SkyBaseTrackActivity, com.aliexpress.sky.user.ui.SkyBaseStatusBarActivity
    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1460540681")) {
            iSurgeon.surgeon$dispatch("1460540681", new Object[]{this});
        } else {
            super.onDestroy();
            this.e = true;
        }
    }

    public final void p(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1954124603")) {
            iSurgeon.surgeon$dispatch("-1954124603", new Object[]{this, str});
            return;
        }
        if (kotlin.jvm.internal.i.a(this.a, "email")) {
            ke.i.d("register_email_addpassword_fail", (Properties) null);
        } else {
            ke.i.d("register_phone_addpassword_fail", (Properties) null);
        }
        ProgressBar progressBar = this.q;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        TextView textView = this.m;
        if (textView != null) {
            textView.setVisibility(0);
        }
        RelativeLayout relativeLayout = this.r;
        if (relativeLayout != null) {
            relativeLayout.setEnabled(false);
        }
        RelativeLayout relativeLayout2 = this.r;
        if (relativeLayout2 != null) {
            relativeLayout2.setBackgroundResource(2131234175);
        }
        TextView textView2 = this.k;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        SkyEditTextForPassword skyEditTextForPassword = this.h;
        if (skyEditTextForPassword != null) {
            skyEditTextForPassword.onWarning();
        }
        TextView textView3 = this.k;
        if (textView3 == null) {
            return;
        }
        if (str == null) {
            str = getString(2131890993);
        }
        textView3.setText(str);
    }
}
