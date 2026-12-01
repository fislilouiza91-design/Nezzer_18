package com.alibaba.snsauth.user.ui;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.LocaleList;
import android.os.PersistableBundle;
import android.view.KeyEvent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.d;
import androidx.appcompat.app.f;
import com.alibaba.sky.auth.snsuser.ui.c;
import com.alibaba.snsauth.user.bean.AuthErrorInfo;
import com.alibaba.snsauth.user.bean.SnsAuthInfo;
import com.alibaba.snsauth.user.bean.internal.BaseSnsUserInfo;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.snsauth.user.exception.UnsupportedUserPluginException;
import com.alibaba.snsauth.user.ins.bean.InstagramUserInfo;
import com.alibaba.snsauth.user.interf.ISnsConfig;
import com.alibaba.snsauth.user.interf.ISnsUserPlugin;
import com.alibaba.snsauth.user.klarna.bean.KlarnaUserInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Locale;
import tg0.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class SnsAuthActivity extends AppCompatActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String INTENT_EXTRA_KEY_SNS_CONFIG = "extra_key_snsConfig";
    public ISnsUserPlugin a;
    public long b;
    public String c;
    public String d = "true";
    public b e;
    public Handler f;
    public ISnsConfig g;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1335210253")) {
                iSurgeon.surgeon$dispatch("-1335210253", new Object[]{this});
            } else {
                SnsAuthActivity.access$000(SnsAuthActivity.this);
            }
        }
    }

    public class b extends ProgressDialog {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.app.Dialog
        public final void onBackPressed() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "729467909")) {
                iSurgeon.surgeon$dispatch("729467909", new Object[]{this});
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void access$000(SnsAuthActivity snsAuthActivity) {
        snsAuthActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "184330044")) {
            iSurgeon.surgeon$dispatch("184330044", new Object[]{snsAuthActivity});
        } else {
            snsAuthActivity.a.snsAuthLogin(snsAuthActivity, new sm.b(snsAuthActivity));
        }
    }

    public static void access$100(SnsAuthActivity snsAuthActivity, SnsAuthErrorInfo snsAuthErrorInfo) {
        snsAuthActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1520299519")) {
            iSurgeon.surgeon$dispatch("1520299519", new Object[]{snsAuthActivity, snsAuthErrorInfo});
            return;
        }
        hm.a aVarA = gm.a.a(snsAuthActivity.b);
        AuthErrorInfo authErrorInfo = new AuthErrorInfo();
        authErrorInfo.err_code = snsAuthErrorInfo.err_code;
        authErrorInfo.err_msg = snsAuthErrorInfo.err_msg;
        authErrorInfo.from = snsAuthErrorInfo.from;
        if (aVarA != null) {
            aVarA.a(authErrorInfo);
        }
        gm.a.c(snsAuthActivity.b);
        snsAuthActivity.hideLoadingProgressDialog();
        snsAuthActivity.finish();
    }

    public static void access$200(SnsAuthActivity snsAuthActivity, BaseSnsUserInfo baseSnsUserInfo) {
        snsAuthActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-45349733")) {
            iSurgeon.surgeon$dispatch("-45349733", new Object[]{snsAuthActivity, baseSnsUserInfo});
            return;
        }
        tm.a.b("SnsAuthActivity", "onGetSnsAuthInfoSuccess snsUserInfo: " + baseSnsUserInfo);
        SnsAuthInfo snsAuthInfo = new SnsAuthInfo();
        snsAuthInfo.from = baseSnsUserInfo.from;
        snsAuthInfo.accessToken = baseSnsUserInfo.accessToken;
        snsAuthInfo.email = baseSnsUserInfo.email;
        snsAuthInfo.userId = baseSnsUserInfo.userId;
        snsAuthInfo.firstName = baseSnsUserInfo.firstName;
        snsAuthInfo.lastName = baseSnsUserInfo.lastName;
        snsAuthInfo.gender = baseSnsUserInfo.gender;
        snsAuthInfo.snsTokenSecret = baseSnsUserInfo.snsTokenSecret;
        if (baseSnsUserInfo instanceof KlarnaUserInfo) {
            HashMap map = new HashMap();
            snsAuthInfo.extra = map;
            KlarnaUserInfo klarnaUserInfo = (KlarnaUserInfo) baseSnsUserInfo;
            map.put("code", klarnaUserInfo.oidcAuthorizationCode);
            snsAuthInfo.extra.put("state", klarnaUserInfo.oidcState);
            snsAuthInfo.extra.put("redirectUri", klarnaUserInfo.oidcRedirectUri);
            snsAuthInfo.extra.put("codeVerifier", klarnaUserInfo.codeVerifier);
        }
        if (baseSnsUserInfo instanceof InstagramUserInfo) {
            HashMap map2 = new HashMap();
            snsAuthInfo.extra = map2;
            map2.put("facebookId", ((InstagramUserInfo) baseSnsUserInfo).id);
        }
        hm.a aVarA = gm.a.a(snsAuthActivity.b);
        if (aVarA != null) {
            aVarA.c(snsAuthInfo);
        }
        gm.a.c(snsAuthActivity.b);
        snsAuthActivity.hideLoadingProgressDialog();
        snsAuthActivity.finish();
    }

    public static void access$300(SnsAuthActivity snsAuthActivity, String str) {
        snsAuthActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1204222190")) {
            iSurgeon.surgeon$dispatch("-1204222190", new Object[]{snsAuthActivity, str});
            return;
        }
        hm.a aVarA = gm.a.a(snsAuthActivity.b);
        if (aVarA != null) {
            aVarA.b(str);
        }
        gm.a.c(snsAuthActivity.b);
        snsAuthActivity.hideLoadingProgressDialog();
        snsAuthActivity.finish();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0059 -> B:20:0x005f). Please report as a decompilation issue!!! */
    public void attachBaseContext(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1418995728")) {
            iSurgeon.surgeon$dispatch("-1418995728", new Object[]{this, context});
            return;
        }
        Configuration configuration = new Configuration();
        try {
            Locale localeC = i.e().c();
            if (Build.VERSION.SDK_INT >= 24) {
                configuration.setLocale(localeC);
                c.b();
                LocaleList localeListB = com.alibaba.sky.auth.snsuser.ui.b.b(new Locale[]{localeC});
                f.a(localeListB);
                d.b(configuration, localeListB);
                applyOverrideConfiguration(configuration);
            } else {
                configuration.locale = localeC;
                context.getResources().updateConfiguration(configuration, context.getResources().getDisplayMetrics());
            }
        } catch (Exception e) {
            e.printStackTrace();
            tm.b.c("SnsAuthActivity_attachBaseContext", e);
        }
        try {
            super.attachBaseContext(context.createConfigurationContext(configuration));
        } catch (Throwable th) {
            super.attachBaseContext(context);
            tm.b.c("SnsAuthActivity_attachBaseContext", th);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void finish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1895544986")) {
            iSurgeon.surgeon$dispatch("-1895544986", new Object[]{this});
            return;
        }
        tm.a.b("SnsAuthActivity", this + " finish");
        super/*android.app.Activity*/.finish();
    }

    public void hideLoadingProgressDialog() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1613837534")) {
            iSurgeon.surgeon$dispatch("-1613837534", new Object[]{this});
            return;
        }
        try {
            b bVar = this.e;
            if (bVar != null) {
                bVar.dismiss();
                this.e = null;
            }
        } catch (Exception e) {
            tm.b.c("SnsAuthActivity_hideLoadingProgressDialog", e);
            e.printStackTrace();
        }
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1656471861")) {
            iSurgeon.surgeon$dispatch("-1656471861", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), intent});
            return;
        }
        super/*androidx.fragment.app.FragmentActivity*/.onActivityResult(i, i2, intent);
        tm.a.b("SnsAuthActivity", this + " onActivityResult requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        ISnsUserPlugin iSnsUserPlugin = this.a;
        if (iSnsUserPlugin != null) {
            iSnsUserPlugin.onActivityResult(i, i2, intent);
        }
    }

    public void onBackPressed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-553469387")) {
            iSurgeon.surgeon$dispatch("-553469387", new Object[]{this});
            return;
        }
        try {
            super/*androidx.activity.ComponentActivity*/.onBackPressed();
        } catch (Exception e) {
            tm.b.c("SnsAuthActivity_onBackPressed", e);
            tm.a.a("SnsAuthActivity", e);
        }
        tm.a.b("SnsAuthActivity", this + " onBackPressed");
        long j = this.b;
        hm.a aVarA = gm.a.a(j);
        if (aVarA != null) {
            aVarA.b(this.c);
        }
        hideLoadingProgressDialog();
        gm.a.c(j);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x010d  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onCreate(Bundle bundle) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1765790250")) {
            iSurgeon.surgeon$dispatch("-1765790250", new Object[]{this, bundle});
            return;
        }
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(bundle);
        tm.a.b("SnsAuthActivity", this + " onCreate savedInstanceState: " + bundle);
        setContentView(2131558486);
        Intent intent = getIntent();
        this.b = intent.getLongExtra("TransactionId", -1L);
        this.c = intent.getStringExtra("SnsAuthType");
        Serializable serializableExtra = intent.getSerializableExtra(INTENT_EXTRA_KEY_SNS_CONFIG);
        if (serializableExtra instanceof ISnsConfig) {
            this.g = (ISnsConfig) serializableExtra;
        }
        if (intent.hasExtra("forceShowEnglish")) {
            this.d = intent.getStringExtra("forceShowEnglish");
        }
        tm.a.b("SnsAuthActivity", this + " onCreate mTransactionId: " + this.b);
        tm.a.b("SnsAuthActivity", this + " onCreate mSnsAuthType: " + this.c);
        this.f = new Handler();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2053712752")) {
            zBooleanValue2 = ((Boolean) iSurgeon2.surgeon$dispatch("2053712752", new Object[]{this})).booleanValue();
        } else {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "262870220")) {
                zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("262870220", new Object[]{this})).booleanValue();
            } else {
                zBooleanValue = this.b != -1;
            }
            if (zBooleanValue) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "713794091") ? ((Boolean) iSurgeon4.surgeon$dispatch("713794091", new Object[]{this})).booleanValue() : gm.d.c().a(this.c)) {
                    zBooleanValue2 = true;
                } else {
                    zBooleanValue2 = false;
                }
            } else {
                zBooleanValue2 = false;
            }
        }
        if (zBooleanValue2) {
            ISnsUserPlugin iSnsUserPluginB = gm.d.c().b(this.c);
            this.a = iSnsUserPluginB;
            if (iSnsUserPluginB == null) {
                throw new UnsupportedUserPluginException("Sns user plugin does not include in project, please check project dependencies");
            }
            if (this.c.equals("instagram")) {
                this.a.initialize(getApplicationContext(), this.d);
            } else {
                try {
                    this.a.initialize(getApplicationContext());
                } catch (Exception e) {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "-1683757767")) {
                        iSurgeon5.surgeon$dispatch("-1683757767", new Object[]{this, e});
                    } else {
                        HashMap map = new HashMap();
                        map.put("err_msg", e.getMessage());
                        tm.b.a(this.c + "initialize_failed", map);
                        runOnUiThread(new sm.a(this));
                    }
                    tm.b.c("SnsAuthActivity_onCreate", e);
                }
            }
            this.a.attachSnsConfig(this.g);
            if (!this.a.isPluginHasLoadingView()) {
                showLoadingProgressDialog();
            }
            this.f.postDelayed(new a(), 300L);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-930803562")) {
            iSurgeon.surgeon$dispatch("-930803562", new Object[]{this});
            return;
        }
        super.onDestroy();
        tm.a.b("SnsAuthActivity", this + " onDestroy");
        hideLoadingProgressDialog();
        ISnsUserPlugin iSnsUserPlugin = this.a;
        if (iSnsUserPlugin != null) {
            iSnsUserPlugin.onDestroy(this);
        }
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2134760684")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2134760684", new Object[]{this, Integer.valueOf(i), keyEvent})).booleanValue();
        }
        if (i == 25 || i == 24) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "781864531")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("781864531", new Object[]{this, Integer.valueOf(i), keyEvent})).booleanValue();
        }
        if (i == 25 || i == 24) {
            return true;
        }
        return super/*android.app.Activity*/.onKeyUp(i, keyEvent);
    }

    public void onNewIntent(Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1004628465")) {
            iSurgeon.surgeon$dispatch("1004628465", new Object[]{this, intent});
            return;
        }
        super/*androidx.activity.ComponentActivity*/.onNewIntent(intent);
        tm.a.b("SnsAuthActivity", this + " onNewIntent intent: " + intent);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-33877030")) {
            iSurgeon.surgeon$dispatch("-33877030", new Object[]{this});
            return;
        }
        super/*androidx.fragment.app.FragmentActivity*/.onPause();
        tm.a.b("SnsAuthActivity", this + " onPause");
        ISnsUserPlugin iSnsUserPlugin = this.a;
        if (iSnsUserPlugin != null) {
            iSnsUserPlugin.onPause(this);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onRestart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "128900705")) {
            iSurgeon.surgeon$dispatch("128900705", new Object[]{this});
            return;
        }
        super/*android.app.Activity*/.onRestart();
        tm.a.b("SnsAuthActivity", this + " onRestart");
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onRestoreInstanceState(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1846636840")) {
            iSurgeon.surgeon$dispatch("1846636840", new Object[]{this, bundle});
            return;
        }
        super/*android.app.Activity*/.onRestoreInstanceState(bundle);
        tm.a.b("SnsAuthActivity", this + " onRestoreInstanceState savedInstanceState: " + bundle);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "597598573")) {
            iSurgeon.surgeon$dispatch("597598573", new Object[]{this});
            return;
        }
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        tm.a.b("SnsAuthActivity", this + " onResume");
        ISnsUserPlugin iSnsUserPlugin = this.a;
        if (iSnsUserPlugin != null) {
            iSnsUserPlugin.onResume(this);
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "363549443")) {
            iSurgeon.surgeon$dispatch("363549443", new Object[]{this, bundle});
            return;
        }
        super/*androidx.activity.ComponentActivity*/.onSaveInstanceState(bundle);
        tm.a.b("SnsAuthActivity", this + " onSaveInstanceState outState: " + bundle);
    }

    public void onStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "9227758")) {
            iSurgeon.surgeon$dispatch("9227758", new Object[]{this});
            return;
        }
        super.onStart();
        tm.a.b("SnsAuthActivity", this + " onStart");
    }

    public void onStop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1260020408")) {
            iSurgeon.surgeon$dispatch("1260020408", new Object[]{this});
            return;
        }
        super.onStop();
        tm.a.b("SnsAuthActivity", this + " onStop");
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void showLoadingProgressDialog() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "523569117")) {
            iSurgeon.surgeon$dispatch("523569117", new Object[]{this});
            return;
        }
        if (this.e == null) {
            b bVar = new b(this);
            this.e = bVar;
            bVar.setCancelable(false);
            this.e.requestWindowFeature(1);
            this.e.setMessage(getResources().getString(2131889655));
        }
        try {
            this.e.show();
        } catch (Exception e) {
            tm.b.c("SnsAuthActivity_showLoadingProgressDialog", e);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onRestoreInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "76967442")) {
            iSurgeon.surgeon$dispatch("76967442", new Object[]{this, bundle, persistableBundle});
            return;
        }
        super/*android.app.Activity*/.onRestoreInstanceState(bundle, persistableBundle);
        tm.a.b("SnsAuthActivity", this + " onRestoreInstanceState savedInstanceState: " + bundle + " persistentState: " + persistableBundle);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1785471315")) {
            iSurgeon.surgeon$dispatch("-1785471315", new Object[]{this, bundle, persistableBundle});
            return;
        }
        super/*android.app.Activity*/.onSaveInstanceState(bundle, persistableBundle);
        tm.a.b("SnsAuthActivity", this + " onSaveInstanceState outState: " + bundle + " outPersistentState: " + persistableBundle);
    }
}
