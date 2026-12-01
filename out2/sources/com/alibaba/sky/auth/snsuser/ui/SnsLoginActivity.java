package com.alibaba.sky.auth.snsuser.ui;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.LocaleList;
import android.os.PersistableBundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.appcompat.app.AppCompatActivity;
import com.alibaba.sky.auth.snsuser.bean.CpfInfo;
import com.alibaba.sky.auth.snsuser.bean.LoginErrorInfo;
import com.alibaba.sky.auth.snsuser.bean.SnsLoginInfo;
import com.alibaba.sky.auth.snsuser.bean.internal.SnsLoginErrorInfo;
import com.alibaba.sky.auth.snsuser.interf.SnsContextProvider;
import com.alibaba.sky.auth.user.pojo.RegisterCheckRules;
import com.alibaba.snsauth.user.bean.AuthErrorInfo;
import com.alibaba.snsauth.user.bean.SnsAuthInfo;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.snsauth.user.interf.ISnsUserPlugin;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.exception.AkInvokeException;
import com.aliexpress.component.floorV1.base.widget.MarqueeLayout;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
import com.aliexpress.track.TrackHelper;
import com.taobao.orange.util.MD5Util;
import dm.h;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import tg0.i;
import zl.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class SnsLoginActivity extends AppCompatActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public long a;
    public String b;
    public String c;
    public b d;
    public Handler e;
    public wl.a f;
    public String g;
    public String h;
    public SnsAuthInfo i = null;
    public SnsLoginInfo j = null;
    public final AnonymousClass1 k = new BroadcastReceiver() { // from class: com.alibaba.sky.auth.snsuser.ui.SnsLoginActivity.1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "920431233")) {
                iSurgeon.surgeon$dispatch("920431233", new Object[]{this, context, intent});
                return;
            }
            String action = intent.getAction();
            if (!action.equals("BROADCAST_CPF_TO_SNS")) {
                if (action.equals("BROADCAST_PHONE_VERIFY_FINISHED")) {
                    SnsLoginActivity snsLoginActivity = SnsLoginActivity.this;
                    snsLoginActivity.m(snsLoginActivity.j);
                    return;
                } else {
                    if (action.equals("BROADCAST_CPF_TO_SNS_CANCEL")) {
                        SnsLoginActivity.this.k();
                        return;
                    }
                    return;
                }
            }
            Bundle extras = intent.getExtras();
            CpfInfo cpfInfo = extras != null ? (CpfInfo) extras.get("bundle_key_cpf_info") : null;
            if (SnsLoginActivity.this.i == null || cpfInfo == null) {
                return;
            }
            if (SnsLoginActivity.this.i.extra == null) {
                SnsLoginActivity.this.i.extra = new HashMap();
            }
            SnsLoginActivity.this.i.extra.put("complianceSafeTicket", cpfInfo.complianceSafeTicket);
            SnsLoginActivity.this.i.extra.put("complianceRuleType", cpfInfo.complianceRuleType);
            SnsLoginActivity.this.i.extra.put("complianceRuleId", cpfInfo.complianceRuleId);
            String strC = ne.a.c(com.aidc.immortal.a.a);
            SnsLoginActivity snsLoginActivity2 = SnsLoginActivity.this;
            SnsLoginActivity.access$100(snsLoginActivity2, snsLoginActivity2.i, strC);
        }
    };

    public class a implements j<RegisterCheckRules> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // zl.j
        public final void onFailed(int i, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1876362312")) {
                iSurgeon.surgeon$dispatch("1876362312", new Object[]{this, Integer.valueOf(i), str});
            }
        }

        @Override // zl.j
        public final void onSuccess(RegisterCheckRules registerCheckRules) {
            RegisterCheckRules registerCheckRules2 = registerCheckRules;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "212890603")) {
                iSurgeon.surgeon$dispatch("212890603", new Object[]{this, registerCheckRules2});
            } else {
                SnsLoginActivity.this.e.post(new d(this, registerCheckRules2));
            }
        }
    }

    public class b extends ProgressDialog {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.app.Dialog
        public final void onBackPressed() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "928201839")) {
                iSurgeon.surgeon$dispatch("928201839", new Object[]{this});
            }
        }
    }

    public class c implements DialogInterface.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ LoginErrorInfo a;

        public c(LoginErrorInfo loginErrorInfo) {
            this.a = loginErrorInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1017173090")) {
                iSurgeon.surgeon$dispatch("1017173090", new Object[]{this, dialogInterface, Integer.valueOf(i)});
                return;
            }
            if (dialogInterface != null) {
                try {
                    dialogInterface.dismiss();
                } catch (Exception e) {
                    l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
                    dm.j.a("SnsLoginActivity_DialogDismiss_Error", e);
                }
            }
            SnsLoginActivity.this.l(this.a);
        }
    }

    public static void access$100(SnsLoginActivity snsLoginActivity, SnsAuthInfo snsAuthInfo, String str) {
        Map<String, String> map;
        snsLoginActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-588271115")) {
            iSurgeon.surgeon$dispatch("-588271115", new Object[]{snsLoginActivity, snsAuthInfo, str});
            return;
        }
        HashMap map2 = new HashMap();
        if (!TextUtils.isEmpty(snsLoginActivity.g)) {
            map2.put("invitationCode", snsLoginActivity.g);
        }
        if (!TextUtils.isEmpty(snsLoginActivity.h)) {
            map2.put("invitationScenario", snsLoginActivity.h);
        }
        if (!TextUtils.isEmpty(snsLoginActivity.c)) {
            map2.put("countryCode", snsLoginActivity.c);
        }
        f fVar = new f(snsLoginActivity, snsAuthInfo);
        if (snsAuthInfo == null || (map = snsAuthInfo.extra) == null || !map.containsKey("code")) {
            sl.c.a().d(snsAuthInfo, str, map2, fVar);
        } else {
            sl.c.a().e(snsAuthInfo, str, map2, fVar);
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
    public static void access$1000(SnsLoginActivity snsLoginActivity, SnsAuthInfo snsAuthInfo, SnsLoginInfo snsLoginInfo) {
        snsLoginActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "786308785")) {
            iSurgeon.surgeon$dispatch("786308785", new Object[]{snsLoginActivity, snsAuthInfo, snsLoginInfo});
            return;
        }
        snsLoginActivity.j = snsLoginInfo;
        snsLoginActivity.f.y(snsAuthInfo, snsLoginInfo);
        snsLoginActivity.f.z(snsAuthInfo, snsLoginInfo);
        snsLoginActivity.f.f(snsAuthInfo, snsLoginInfo);
        try {
            if (snsLoginInfo.newRegister || snsLoginInfo.newSnsRegister) {
                TrackHelper.r(snsLoginActivity.b);
            } else {
                TrackHelper.p(snsLoginActivity.b);
            }
            TrackHelper.l(MD5Util.md5(String.valueOf(snsLoginInfo.userInfo.memberSeq)));
            TrackHelper.m();
        } catch (Exception unused) {
            aj1.j.g("SKY_FirebaseAnalytics_sns", (Map) null);
        }
        if ((snsLoginInfo.newRegister || snsLoginInfo.newSnsRegister) && "BR".equals(snsLoginActivity.c) && snsLoginInfo.userInfo != null) {
            Intent intentB = android.taobao.windvane.jsbridge.api.c.b("BROADCAST_SNS_SUCCESS_TO_CPF");
            intentB.putExtra("bundle_key_member_seq", String.valueOf(snsLoginInfo.userInfo.memberSeq));
            l2.a.b(snsLoginActivity).d(intentB);
        }
        snsLoginActivity.m(snsLoginActivity.j);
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
    public static void access$1100(SnsLoginActivity snsLoginActivity, SnsAuthInfo snsAuthInfo, SnsLoginErrorInfo snsLoginErrorInfo) {
        snsLoginActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1494407607")) {
            iSurgeon.surgeon$dispatch("1494407607", new Object[]{snsLoginActivity, snsAuthInfo, snsLoginErrorInfo});
        }
        snsLoginActivity.f.m(snsAuthInfo, snsLoginErrorInfo);
        snsLoginActivity.f.e(snsAuthInfo, snsLoginErrorInfo);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-493627334")) {
            iSurgeon2.surgeon$dispatch("-493627334", new Object[]{snsLoginActivity, snsLoginErrorInfo});
            return;
        }
        int i = snsLoginErrorInfo.err_code;
        String str = snsLoginErrorInfo.err_msg;
        SnsAuthInfo snsAuthInfo2 = snsLoginErrorInfo.snsAuthInfo;
        LoginErrorInfo loginErrorInfo = new LoginErrorInfo();
        String string = snsLoginActivity.getString(2131890958);
        if (i == 4000) {
            loginErrorInfo.err_code = i;
            loginErrorInfo.err_msg = string;
            loginErrorInfo.snsAuthInfo = snsAuthInfo2;
            snsLoginActivity.n(string, loginErrorInfo);
            return;
        }
        if (i == 4001) {
            loginErrorInfo.err_code = i;
            loginErrorInfo.err_msg = string;
            loginErrorInfo.snsAuthInfo = snsAuthInfo2;
            snsLoginActivity.n(string, loginErrorInfo);
            return;
        }
        switch (i) {
            case SecExceptionCode.SEC_ERROR_ATLAS_ENC /* 1000 */:
                snsLoginActivity.f.v(snsAuthInfo2, snsLoginErrorInfo);
                loginErrorInfo.err_code = i;
                loginErrorInfo.err_msg = string;
                loginErrorInfo.snsAuthInfo = snsAuthInfo2;
                snsLoginActivity.n(string, loginErrorInfo);
                break;
            case 1001:
                snsLoginActivity.f.w(snsAuthInfo2, snsLoginErrorInfo);
                loginErrorInfo.err_code = i;
                loginErrorInfo.err_msg = string;
                loginErrorInfo.snsAuthInfo = snsAuthInfo2;
                snsLoginActivity.n(string, loginErrorInfo);
                break;
            case SecExceptionCode.SEC_ERROR_ATLAS_ENC_DATA_FILE_MISMATCH /* 1002 */:
                snsLoginActivity.f.p(snsAuthInfo2, snsLoginErrorInfo);
                String string2 = snsLoginActivity.getString(2131890956);
                loginErrorInfo.err_code = 5002;
                loginErrorInfo.err_msg = string2;
                loginErrorInfo.snsAuthInfo = snsAuthInfo2;
                snsLoginActivity.n(string2, loginErrorInfo);
                break;
            case SecExceptionCode.SEC_ERROR_ATLAS_ENC_NO_DATA_FILE /* 1003 */:
                snsLoginActivity.f.s(snsAuthInfo2, snsLoginErrorInfo);
                loginErrorInfo.err_code = i;
                loginErrorInfo.err_msg = string;
                loginErrorInfo.snsAuthInfo = snsAuthInfo2;
                snsLoginActivity.n(string, loginErrorInfo);
                break;
            case 1004:
                snsLoginActivity.f.o(snsAuthInfo2, snsLoginErrorInfo);
                String string3 = snsLoginActivity.getString(2131890957);
                loginErrorInfo.err_code = MarqueeLayout.AUTOSWITCH_MSG;
                loginErrorInfo.err_msg = string3;
                loginErrorInfo.snsAuthInfo = snsAuthInfo2;
                snsLoginActivity.n(string3, loginErrorInfo);
                break;
            case AkInvokeException.CODE_IO_EXCEPTION /* 1005 */:
                snsLoginActivity.f.q(snsAuthInfo2, snsLoginErrorInfo);
                loginErrorInfo.err_code = i;
                loginErrorInfo.err_msg = string;
                loginErrorInfo.snsAuthInfo = snsAuthInfo2;
                snsLoginActivity.n(string, loginErrorInfo);
                break;
            case 1006:
                snsLoginActivity.f.x(snsAuthInfo2, snsLoginErrorInfo);
                loginErrorInfo.err_code = i;
                loginErrorInfo.err_msg = string;
                loginErrorInfo.snsAuthInfo = snsAuthInfo2;
                snsLoginActivity.n(string, loginErrorInfo);
                break;
            case SecExceptionCode.SEC_ERROR_ATLAS_ENC_NO_ATLAS_DATA /* 1007 */:
                snsLoginActivity.f.t(snsAuthInfo2, snsLoginErrorInfo);
                loginErrorInfo.err_code = i;
                loginErrorInfo.err_msg = string;
                loginErrorInfo.snsAuthInfo = snsAuthInfo2;
                snsLoginActivity.n(string, loginErrorInfo);
                break;
            case SecExceptionCode.SEC_ERROR_ATLAS_ENC_NO_MEMORY /* 1008 */:
                snsLoginActivity.f.n(snsAuthInfo2, snsLoginErrorInfo);
                String string4 = snsLoginActivity.getString(2131890957);
                loginErrorInfo.err_code = 5001;
                loginErrorInfo.err_msg = string4;
                loginErrorInfo.snsAuthInfo = snsAuthInfo2;
                snsLoginActivity.l(loginErrorInfo);
                break;
            default:
                switch (i) {
                    case 1012:
                        String string5 = snsLoginActivity.getString(2131890957);
                        loginErrorInfo.err_code = 5003;
                        loginErrorInfo.err_msg = string5;
                        loginErrorInfo.snsAuthInfo = snsAuthInfo2;
                        snsLoginActivity.l(loginErrorInfo);
                        break;
                    case 1013:
                        loginErrorInfo.err_code = snsLoginErrorInfo.err_code;
                        loginErrorInfo.err_msg = snsLoginErrorInfo.err_msg;
                        loginErrorInfo.snsAuthInfo = snsAuthInfo2;
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (!InstrumentAPI.support(iSurgeon3, "-77476970")) {
                            tl.b bVarA = ul.a.a(snsLoginActivity.a);
                            if (bVarA != null) {
                                try {
                                    bVarA.a(loginErrorInfo);
                                } catch (Throwable th) {
                                    dm.j.a("SnsLoginActivity_onSnsLoginFailedCPF_Error", th);
                                    l.d(InitSecurityBridge.BLANK_STRING, th, new Object[0]);
                                }
                            }
                            snsLoginActivity.hideLoadingProgressDialog();
                        } else {
                            iSurgeon3.surgeon$dispatch("-77476970", new Object[]{snsLoginActivity, loginErrorInfo});
                        }
                        break;
                    case 1014:
                        break;
                    default:
                        switch (i) {
                            case SecExceptionCode.SEC_ERROR_ATLAS_ENC_UNKNOWN_ERROR /* 1099 */:
                                snsLoginActivity.f.r(snsAuthInfo2, snsLoginErrorInfo);
                                loginErrorInfo.err_code = i;
                                loginErrorInfo.err_msg = string;
                                loginErrorInfo.snsAuthInfo = snsAuthInfo2;
                                snsLoginActivity.n(string, loginErrorInfo);
                                break;
                            case 4003:
                                loginErrorInfo.err_code = i;
                                loginErrorInfo.err_msg = string;
                                loginErrorInfo.snsAuthInfo = snsAuthInfo2;
                                snsLoginActivity.n(string, loginErrorInfo);
                                break;
                            case 4099:
                                loginErrorInfo.err_code = i;
                                loginErrorInfo.err_msg = string;
                                loginErrorInfo.snsAuthInfo = snsAuthInfo2;
                                snsLoginActivity.n(string, loginErrorInfo);
                                break;
                            case 60000:
                                snsLoginActivity.f.u(snsAuthInfo2, snsLoginErrorInfo);
                                loginErrorInfo.err_code = 60000;
                                loginErrorInfo.err_msg = str;
                                loginErrorInfo.snsAuthInfo = snsAuthInfo2;
                                snsLoginActivity.l(loginErrorInfo);
                                break;
                            case SnsAuthErrorInfo.INSTAGRAM_AUTH_GET_USER_INFO_HTTP_REQUEST_FAILED /* 60002 */:
                                loginErrorInfo.err_code = snsLoginErrorInfo.err_code;
                                loginErrorInfo.err_msg = snsLoginErrorInfo.err_msg;
                                snsLoginActivity.l(loginErrorInfo);
                                break;
                            case SnsAuthErrorInfo.INSTAGRAM_AUTH_GET_USER_INFO_OTHER_ERROR /* 60004 */:
                                loginErrorInfo.err_code = snsLoginErrorInfo.err_code;
                                String str2 = snsLoginErrorInfo.err_msg;
                                loginErrorInfo.err_msg = str2;
                                snsLoginActivity.n(str2, loginErrorInfo);
                                break;
                            case 700005:
                                break;
                            default:
                                loginErrorInfo.err_code = i;
                                loginErrorInfo.err_msg = string;
                                loginErrorInfo.snsAuthInfo = snsAuthInfo2;
                                snsLoginActivity.n(string, loginErrorInfo);
                                break;
                        }
                        break;
                }
                loginErrorInfo.err_code = snsLoginErrorInfo.err_code;
                loginErrorInfo.err_msg = snsLoginErrorInfo.err_msg;
                loginErrorInfo.snsAuthInfo = snsAuthInfo2;
                snsLoginActivity.l(loginErrorInfo);
                break;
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
    public static void access$500(SnsLoginActivity snsLoginActivity, RegisterCheckRules registerCheckRules) {
        snsLoginActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1377445899")) {
            iSurgeon.surgeon$dispatch("1377445899", new Object[]{snsLoginActivity, registerCheckRules});
        } else if (registerCheckRules != null) {
            snsLoginActivity.getApplication().getSharedPreferences(snsLoginActivity.getPackageName(), 0).edit().putString("registerCheckRules", com.alibaba.sky.util.d.b(registerCheckRules)).commit();
        }
    }

    public static boolean access$800(SnsLoginActivity snsLoginActivity, SnsAuthInfo snsAuthInfo) {
        snsLoginActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "174577948")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("174577948", new Object[]{snsLoginActivity, snsAuthInfo})).booleanValue();
        }
        return snsAuthInfo != null && com.alibaba.sky.util.e.a(snsAuthInfo.email);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b9  */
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
    public static void access$900(SnsLoginActivity snsLoginActivity, AuthErrorInfo authErrorInfo) {
        String string;
        snsLoginActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2075919416")) {
            iSurgeon.surgeon$dispatch("2075919416", new Object[]{snsLoginActivity, authErrorInfo});
            return;
        }
        String str = snsLoginActivity.b;
        if (str == null) {
            string = "other sns auth error";
        } else if (str.equals("google")) {
            string = snsLoginActivity.getString(2131890953);
        } else if (str.equals("facebook")) {
            string = snsLoginActivity.getString(2131890952);
        } else if (str.equals("twitter")) {
            string = snsLoginActivity.getString(2131890959);
        } else if (str.equals("instagram")) {
            string = snsLoginActivity.getString(2131890948);
        } else if (str.equals("hms")) {
            string = snsLoginActivity.getString(2131890947);
        } else if (str.equals("kakao")) {
            string = snsLoginActivity.getString(2131886686);
        } else if (str.equals("naver")) {
            string = snsLoginActivity.getString(2131891147);
        } else if (str.equals("line")) {
            string = snsLoginActivity.getString(2131891146);
        } else if (str.equals("klarna")) {
            string = snsLoginActivity.getString(2131887033);
        } else {
            string = "other sns auth error";
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2005498159")) {
            iSurgeon2.surgeon$dispatch("2005498159", new Object[]{snsLoginActivity, string, authErrorInfo});
            return;
        }
        if (authErrorInfo != null) {
            l.e("SnsLoginActivity", "showAuthFailedDialog dialogMessage: " + string + " snsAuthErrorInfo: " + authErrorInfo, new Object[0]);
        }
        String string2 = snsLoginActivity.getString(2131890951);
        String string3 = snsLoginActivity.getString(2131890950);
        AlertDialog.Builder builder = new AlertDialog.Builder(snsLoginActivity);
        builder.setTitle(string2);
        builder.setMessage(string);
        builder.setCancelable(false);
        builder.setPositiveButton(string3, new g(snsLoginActivity));
        try {
            builder.create().show();
        } catch (Exception e) {
            dm.j.a("SnsLoginActivity_DialogShow_Error", e);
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0056 -> B:20:0x005c). Please report as a decompilation issue!!! */
    public void attachBaseContext(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "576353606")) {
            iSurgeon.surgeon$dispatch("576353606", new Object[]{this, context});
            return;
        }
        Configuration configuration = new Configuration();
        try {
            Locale localeC = i.e().c();
            if (Build.VERSION.SDK_INT >= 24) {
                configuration.setLocale(localeC);
                com.alibaba.sky.auth.snsuser.ui.c.b();
                LocaleList localeListB = com.alibaba.sky.auth.snsuser.ui.b.b(new Locale[]{localeC});
                androidx.appcompat.app.f.a(localeListB);
                androidx.appcompat.app.d.b(configuration, localeListB);
                applyOverrideConfiguration(configuration);
            } else {
                configuration.locale = localeC;
                context.getResources().updateConfiguration(configuration, context.getResources().getDisplayMetrics());
            }
        } catch (Exception e) {
            dm.j.a("SnsLoginActivity_AttachBaseContext_Error", e);
        }
        try {
            super.attachBaseContext(context.createConfigurationContext(configuration));
        } catch (Throwable th) {
            dm.j.a("SnsLoginActivity_createConfigurationContext_error", th);
            super.attachBaseContext(context);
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
        if (InstrumentAPI.support(iSurgeon, "-1424369732")) {
            iSurgeon.surgeon$dispatch("-1424369732", new Object[]{this});
            return;
        }
        l.e("SnsLoginActivity", this + " finish", new Object[0]);
        super/*android.app.Activity*/.finish();
    }

    public void hideLoadingProgressDialog() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1921859340")) {
            iSurgeon.surgeon$dispatch("1921859340", new Object[]{this});
            return;
        }
        try {
            b bVar = this.d;
            if (bVar != null) {
                bVar.dismiss();
                this.d = null;
            }
        } catch (Exception e) {
            l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
            dm.j.a("SnsLoginActivity_HideLoadingProgressDialog_Error", e);
        }
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1456598523")) {
            iSurgeon.surgeon$dispatch("-1456598523", new Object[]{this});
            return;
        }
        tl.b bVarA = ul.a.a(this.a);
        if (bVarA != null) {
            try {
                bVarA.onLoginCancel();
            } catch (Throwable th) {
                dm.j.a("SnsLoginActivity_onSnsLoginCancel_Error", th);
                l.d(InitSecurityBridge.BLANK_STRING, th, new Object[0]);
            }
        }
        ul.a.c(this.a);
        hideLoadingProgressDialog();
        finish();
    }

    public final void l(LoginErrorInfo loginErrorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1900409833")) {
            iSurgeon.surgeon$dispatch("1900409833", new Object[]{this, loginErrorInfo});
            return;
        }
        tl.b bVarA = ul.a.a(this.a);
        if (bVarA != null) {
            try {
                bVarA.a(loginErrorInfo);
            } catch (Throwable th) {
                dm.j.a("SnsLoginActivity_onSnsLoginFailed_Error", th);
                l.d(InitSecurityBridge.BLANK_STRING, th, new Object[0]);
            }
        }
        ul.a.c(this.a);
        hideLoadingProgressDialog();
        finish();
    }

    public final void m(SnsLoginInfo snsLoginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-370190435")) {
            iSurgeon.surgeon$dispatch("-370190435", new Object[]{this, snsLoginInfo});
            return;
        }
        tl.b bVarA = ul.a.a(this.a);
        if (bVarA != null) {
            try {
                bVarA.b(snsLoginInfo);
            } catch (Throwable th) {
                dm.j.a("SnsLoginActivity_onSnsLoginSuccess_Error", th);
                l.d(InitSecurityBridge.BLANK_STRING, th, new Object[0]);
            }
        }
        ul.a.c(this.a);
        hideLoadingProgressDialog();
        finish();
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
    public final void n(String str, LoginErrorInfo loginErrorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1343791685")) {
            iSurgeon.surgeon$dispatch("-1343791685", new Object[]{this, str, loginErrorInfo});
            return;
        }
        l.e("SnsLoginActivity", android.taobao.windvane.embed.a.c("showLoginFailedDialog dialogMessage: ", str), new Object[0]);
        String string = getString(2131890951);
        String string2 = getString(2131890950);
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(string);
        builder.setMessage(str);
        builder.setCancelable(false);
        builder.setPositiveButton(string2, new c(loginErrorInfo));
        try {
            builder.create().show();
        } catch (Exception e) {
            dm.j.a("SnsLoginActivity_DialogShow_Error", e);
        }
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "338877473")) {
            iSurgeon.surgeon$dispatch("338877473", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), intent});
            return;
        }
        super/*androidx.fragment.app.FragmentActivity*/.onActivityResult(i, i2, intent);
        l.e("SnsLoginActivity", this + " onActivityResult requestCode: " + i + " resultCode: " + i2 + " data: " + intent, new Object[0]);
    }

    public void onBackPressed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2144322273")) {
            iSurgeon.surgeon$dispatch("-2144322273", new Object[]{this});
            return;
        }
        try {
            super/*androidx.activity.ComponentActivity*/.onBackPressed();
        } catch (Exception e) {
            l.d("SnsLoginActivity", e, new Object[0]);
            dm.j.a("SnsLoginActivity_OnBackPressed_Error", e);
        }
        l.e("SnsLoginActivity", this + " onBackPressed", new Object[0]);
        k();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0194  */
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
        boolean zBooleanValue3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1280225472")) {
            iSurgeon.surgeon$dispatch("-1280225472", new Object[]{this, bundle});
            return;
        }
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(bundle);
        l.e("SnsLoginActivity", this + " onCreate savedInstanceState: " + bundle, new Object[0]);
        setContentView(2131558523);
        Intent intent = getIntent();
        this.a = intent.getLongExtra("TransactionId", -1L);
        this.b = intent.getStringExtra("SnsAuthType");
        String stringExtra = intent.getStringExtra("countryCode");
        this.c = stringExtra;
        if (x.f(stringExtra)) {
            ql.a.e().z(this.c);
        }
        l.e("SnsLoginActivity", this + " onCreate mTransactionId: " + this.a, new Object[0]);
        l.e("SnsLoginActivity", this + " onCreate mSnsAuthType: " + this.b, new Object[0]);
        l.e("SnsLoginActivity", this + " onCreate mCountryCode: " + this.c, new Object[0]);
        String strC = ne.a.c(this);
        l.e("SnsLoginActivity", this + " onCreate utDeviceId: " + strC, new Object[0]);
        Serializable serializableExtra = intent.getSerializableExtra("snsContextProvider");
        HashMap map = null;
        this.f = new wl.a(strC, serializableExtra instanceof SnsContextProvider ? (SnsContextProvider) serializableExtra : null);
        h.g(this, this.c);
        this.e = new Handler();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2078344084")) {
            iSurgeon2.surgeon$dispatch("-2078344084", new Object[]{this});
        } else {
            Intent intent2 = getIntent();
            if (intent2 != null) {
                this.g = intent2.getStringExtra("invitationCode");
                this.h = intent2.getStringExtra("invitationScenario");
                intent2.getStringExtra("password");
                intent2.getStringExtra("email");
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1412385958")) {
            zBooleanValue2 = ((Boolean) iSurgeon3.surgeon$dispatch("-1412385958", new Object[]{this})).booleanValue();
        } else {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-2014522334")) {
                zBooleanValue = ((Boolean) iSurgeon4.surgeon$dispatch("-2014522334", new Object[]{this})).booleanValue();
            } else {
                zBooleanValue = this.a != -1;
            }
            if (zBooleanValue) {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-1715388671")) {
                    zBooleanValue3 = ((Boolean) iSurgeon5.surgeon$dispatch("-1715388671", new Object[]{this})).booleanValue();
                } else {
                    zBooleanValue3 = this.b != null;
                }
                if (zBooleanValue3) {
                    zBooleanValue2 = true;
                } else {
                    zBooleanValue2 = false;
                }
            } else {
                zBooleanValue2 = false;
            }
        }
        if (zBooleanValue2) {
            ISnsUserPlugin iSnsUserPluginB = gm.d.c().b(this.b);
            if (iSnsUserPluginB != null && !iSnsUserPluginB.isPluginHasLoadingView()) {
                showLoadingProgressDialog();
            }
            this.f.g(this.b);
            if (this.b.equals("instagram") && intent.hasExtra("forceShowEnglish")) {
                map = new HashMap();
                map.put("forceShowEnglish", intent.getStringExtra("forceShowEnglish"));
            }
            try {
                ISurgeon iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "-400393449")) {
                    iSurgeon6.surgeon$dispatch("-400393449", new Object[]{this, map});
                } else {
                    fm.b bVarA = fm.b.a();
                    String str = this.b;
                    bVarA.e(this, str, map, com.alibaba.sky.auth.snsuser.ui.a.a.b(str), new e(this));
                }
            } catch (IllegalArgumentException e) {
                new HashMap().put("snsType", this.b);
                dm.j.a("showSnsLoginViewFailed", e);
            }
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("BROADCAST_CPF_TO_SNS");
        intentFilter.addAction("BROADCAST_CPF_TO_SNS_CANCEL");
        l2.a aVarB = l2.a.b(this);
        AnonymousClass1 anonymousClass1 = this.k;
        aVarB.c(anonymousClass1, intentFilter);
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("BROADCAST_PHONE_VERIFY_FINISHED");
        l2.a.b(this).c(anonymousClass1, intentFilter2);
        yl.d.c().b(this.c, new a());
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
        if (InstrumentAPI.support(iSurgeon, "-101934976")) {
            iSurgeon.surgeon$dispatch("-101934976", new Object[]{this});
            return;
        }
        l2.a.b(this).e(this.k);
        super.onDestroy();
        l.e("SnsLoginActivity", this + " onDestroy", new Object[0]);
        hideLoadingProgressDialog();
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-127482154")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-127482154", new Object[]{this, Integer.valueOf(i), keyEvent})).booleanValue();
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
        if (InstrumentAPI.support(iSurgeon, "1105767101")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1105767101", new Object[]{this, Integer.valueOf(i), keyEvent})).booleanValue();
        }
        if (i == 25 || i == 24) {
            return true;
        }
        return super/*android.app.Activity*/.onKeyUp(i, keyEvent);
    }

    public void onNewIntent(Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "242712923")) {
            iSurgeon.surgeon$dispatch("242712923", new Object[]{this, intent});
            return;
        }
        super/*androidx.activity.ComponentActivity*/.onNewIntent(intent);
        l.e("SnsLoginActivity", this + " onNewIntent intent: " + intent, new Object[0]);
    }

    public void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1687653956")) {
            iSurgeon.surgeon$dispatch("1687653956", new Object[]{this});
            return;
        }
        super/*androidx.fragment.app.FragmentActivity*/.onPause();
        l.e("SnsLoginActivity", this + " onPause", new Object[0]);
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
        if (InstrumentAPI.support(iSurgeon, "957769291")) {
            iSurgeon.surgeon$dispatch("957769291", new Object[]{this});
            return;
        }
        super/*android.app.Activity*/.onRestart();
        l.e("SnsLoginActivity", this + " onRestart", new Object[0]);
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
        if (InstrumentAPI.support(iSurgeon, "248434962")) {
            iSurgeon.surgeon$dispatch("248434962", new Object[]{this, bundle});
            return;
        }
        super/*android.app.Activity*/.onRestoreInstanceState(bundle);
        l.e("SnsLoginActivity", this + " onRestoreInstanceState savedInstanceState: " + bundle, new Object[0]);
    }

    public void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1869515709")) {
            iSurgeon.surgeon$dispatch("-1869515709", new Object[]{this});
            return;
        }
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        l.e("SnsLoginActivity", this + " onResume", new Object[0]);
    }

    public void onSaveInstanceState(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1039797081")) {
            iSurgeon.surgeon$dispatch("1039797081", new Object[]{this, bundle});
            return;
        }
        super/*androidx.activity.ComponentActivity*/.onSaveInstanceState(bundle);
        l.e("SnsLoginActivity", this + " onSaveInstanceState outState: " + bundle, new Object[0]);
    }

    public void onStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1730758744")) {
            iSurgeon.surgeon$dispatch("1730758744", new Object[]{this});
            return;
        }
        super.onStart();
        l.e("SnsLoginActivity", this + " onStart", new Object[0]);
    }

    public void onStop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1731195662")) {
            iSurgeon.surgeon$dispatch("1731195662", new Object[]{this});
            return;
        }
        super.onStop();
        l.e("SnsLoginActivity", this + " onStop", new Object[0]);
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
        if (InstrumentAPI.support(iSurgeon, "-235701305")) {
            iSurgeon.surgeon$dispatch("-235701305", new Object[]{this});
            return;
        }
        if (this.d == null) {
            b bVar = new b(this);
            this.d = bVar;
            bVar.setCancelable(false);
            this.d.requestWindowFeature(1);
            this.d.setMessage(getResources().getString(2131889655));
        }
        try {
            this.d.show();
        } catch (Exception e) {
            dm.j.a("SnsLoginActivity_ShowLoadingProgressDialog_Error", e);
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
        if (InstrumentAPI.support(iSurgeon, "-72705924")) {
            iSurgeon.surgeon$dispatch("-72705924", new Object[]{this, bundle, persistableBundle});
            return;
        }
        super/*android.app.Activity*/.onRestoreInstanceState(bundle, persistableBundle);
        l.e("SnsLoginActivity", this + " onRestoreInstanceState savedInstanceState: " + bundle + " persistentState: " + persistableBundle, new Object[0]);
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
        if (InstrumentAPI.support(iSurgeon, "394517635")) {
            iSurgeon.surgeon$dispatch("394517635", new Object[]{this, bundle, persistableBundle});
            return;
        }
        super/*android.app.Activity*/.onSaveInstanceState(bundle, persistableBundle);
        l.e("SnsLoginActivity", this + " onSaveInstanceState outState: " + bundle + " outPersistentState: " + persistableBundle, new Object[0]);
    }
}
