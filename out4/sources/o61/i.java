package o61;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.credentials.a1;
import androidx.credentials.b1;
import androidx.credentials.c1;
import androidx.credentials.exceptions.ClearCredentialException;
import androidx.credentials.exceptions.ClearCredentialProviderConfigurationException;
import androidx.credentials.exceptions.CreateCredentialException;
import androidx.credentials.exceptions.GetCredentialException;
import androidx.credentials.h1;
import androidx.credentials.w0;
import androidx.credentials.x0;
import androidx.credentials.y0;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSONException;
import com.alibaba.sky.auth.snsuser.bean.LoginErrorInfo;
import com.alibaba.sky.auth.snsuser.bean.SnsLoginInfo;
import com.alibaba.sky.auth.snsuser.bean.internal.SnsLoginErrorInfo;
import com.alibaba.sky.auth.user.pojo.PasskeyChallengeResult;
import com.alibaba.sky.auth.user.pojo.PhoneLoginInputParams;
import com.alibaba.snsauth.user.bean.AuthErrorInfo;
import com.alibaba.snsauth.user.bean.SnsAuthInfo;
import com.alibaba.snsauth.user.bean.internal.BaseSnsUserInfo;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.snsauth.user.google.GoogleUserPlugin;
import com.alibaba.snsauth.user.google.bean.GoogleUserInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.app.AEApp;
import com.aliexpress.sky.user.manager.SkyConfigManager;
import com.aliexpress.sky.user.ui.fragments.SkyLoginRegisterGuideFragmentV3;
import com.aliexpress.sky.user.util.AEWVPasskey;
import com.aliexpress.sky.user.util.DefaultSnsContextProvider;
import com.aliexpress.track.TrackHelper;
import com.alipay.android.phone.mobilesdk.socketcraft.api.DefaultWebSocketClient;
import com.alipay.android.phone.mobilesdk.socketcraft.framing.CloseFrame;
import com.alipay.mobile.common.rpc.RpcException;
import com.facebook.AuthenticationTokenClaims;
import com.google.android.gms.auth.GoogleAuthException;
import com.google.android.gms.auth.UserRecoverableAuthException;
import com.google.android.libraries.identity.googleid.GoogleIdTokenParsingException;
import com.huawei.hms.common.internal.RequestManager;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.iap.ac.android.common.timesync.component.ITimeSyncCallback;
import com.taobao.accs.data.Message;
import com.taobao.analysis.v3.Constants;
import com.taobao.android.abilitykit.AKAbilityErrorCode;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.dp.http.ResCode;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import com.taobao.orange.util.MD5Util;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.EmptySet;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static androidx.credentials.l m;
    public static i n;
    public static final Handler o = new Handler(Looper.getMainLooper());
    public String e;
    public ArrayList k;
    public boolean l;
    public WeakReference<Activity> a = new WeakReference<>(null);
    public WeakReference<Context> b = new WeakReference<>(null);
    public CancellationSignal c = null;
    public SnsLoginInfo f = null;
    public SkyLoginRegisterGuideFragmentV3.b g = null;
    public m61.d h = null;
    public String i = "Login_Register";
    public final AtomicInteger j = new AtomicInteger(0);
    public final wl.a d = new wl.a(ne.a.c(com.aidc.immortal.a.a), new DefaultSnsContextProvider("GoogleCredentialManager"));

    public class a implements GoogleUserPlugin.f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ long a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        /* JADX INFO: renamed from: o61.i$a$a, reason: collision with other inner class name */
        public class AsyncTaskC0106a extends AsyncTask<String, Integer, String> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public AsyncTaskC0106a() {
            }

            @Override // android.os.AsyncTask
            public final String doInBackground(String[] strArr) throws Throwable {
                String[] strArr2 = strArr;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "2090435318")) {
                    return (String) iSurgeon.surgeon$dispatch("2090435318", new Object[]{this, strArr2});
                }
                a aVar = a.this;
                i.b(i.this, aVar.c);
                return null;
            }
        }

        public a(long j, String str, String str2) {
            this.a = j;
            this.b = str;
            this.c = str2;
        }

        public final void a(int i, String str) throws Throwable {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1112686672")) {
                iSurgeon.surgeon$dispatch("-1112686672", new Object[]{this, Integer.valueOf(i), str});
                return;
            }
            tm.a.b("GoogleCredentialManager", "authLoginImpl getUserInfo onGetUserInfoFailed err_code: " + i + " err_msg: " + str);
            tm.a.b("GoogleCredentialManager", "authLoginImpl getUserInfo need " + (System.currentTimeMillis() - this.a) + "ms");
            i iVar = i.this;
            if (i != 1000) {
                SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
                snsAuthErrorInfo.err_code = AKAbilityErrorCode.ABILITY_ERROR_CODE_SEND_MSG_ABILITY_ERROR;
                snsAuthErrorInfo.err_msg = "get user info failed token is valid err_code: " + i + " err_msg: " + str;
                iVar.x(snsAuthErrorInfo);
                return;
            }
            tm.a.b("GoogleCredentialManager", "authLoginImpl getUserInfo onGetUserInfoFailed token is expired");
            try {
                tm.a.b("GoogleCredentialManager", "authLoginImpl getUserInfo onGetUserInfoFailed clearToken begin");
                long jCurrentTimeMillis = System.currentTimeMillis();
                Activity activityQ = iVar.q();
                if (activityQ != null) {
                    com.google.android.gms.auth.a.h(activityQ, this.b);
                }
                tm.a.b("GoogleCredentialManager", "authLoginImpl getUserInfo onGetUserInfoFailed clearToken need " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                tm.a.b("GoogleCredentialManager", "authLoginImpl getUserInfo onGetUserInfoFailed clearToken end");
            } catch (Exception e) {
                new HashMap().put("reason", e.getMessage());
                dm.j.a("clearToken_Exception", e);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                new AsyncTaskC0106a().execute(new String[0]);
            } else {
                i.b(iVar, this.c);
            }
        }

        public final void b(GoogleUserInfo googleUserInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1392343195")) {
                iSurgeon.surgeon$dispatch("-1392343195", new Object[]{this, googleUserInfo});
                return;
            }
            tm.a.b("GoogleCredentialManager", "authLoginImpl getUserInfo onGetUserInfoSuccess userInfo: " + googleUserInfo);
            tm.a.b("GoogleCredentialManager", "authLoginImpl getUserInfo need " + (System.currentTimeMillis() - this.a) + "ms");
            i.i(i.this, googleUserInfo);
        }
    }

    public class b implements OConfigListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public final void onConfigUpdate(String str, Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "322512303")) {
                iSurgeon.surgeon$dispatch("322512303", new Object[]{this, str, map});
            } else if ("ae_sky_business".equals(str)) {
                String config = OrangeConfig.getInstance().getConfig("ae_sky_business", "pageSwitchTriggerTimes", "15");
                i iVar = i.this;
                iVar.z(config);
                iVar.l = "true".equals(OrangeConfig.getInstance().getConfig("ae_sky_business", "pageSwitchTrigger", "false"));
            }
        }
    }

    public class c implements androidx.credentials.k<y0, GetCredentialException> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        public final void a(Object obj) {
            GetCredentialException getCredentialException = (GetCredentialException) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "707846377")) {
                iSurgeon.surgeon$dispatch("707846377", new Object[]{this, getCredentialException});
                return;
            }
            Objects.toString(getCredentialException);
            try {
                com.aliexpress.sky.user.util.c.a.d(false);
                i.e(i.this, getCredentialException);
            } catch (Exception e) {
                dm.j.a("CredentialsHandleFailureFailed", e);
            }
        }

        public final void onResult(Object obj) throws Throwable {
            y0 y0Var = (y0) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "235344241")) {
                iSurgeon.surgeon$dispatch("235344241", new Object[]{this, y0Var});
                return;
            }
            try {
                com.aliexpress.sky.user.util.c.a.d(false);
                i.this.v(y0Var);
            } catch (Exception e) {
                dm.j.a("CredentialsHandleSignInFailed", e);
            }
        }
    }

    public class d implements androidx.credentials.k<Void, ClearCredentialException> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(Object obj) {
            ClearCredentialException clearCredentialException = (ClearCredentialException) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "276258402")) {
                iSurgeon.surgeon$dispatch("276258402", new Object[]{this, clearCredentialException});
            } else {
                com.aliexpress.sky.user.util.c.a.m();
                Objects.toString(clearCredentialException);
            }
        }

        public final void onResult(Object obj) {
            Void r5 = (Void) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1956650844")) {
                iSurgeon.surgeon$dispatch("1956650844", new Object[]{this, r5});
            } else {
                com.aliexpress.sky.user.util.c.a.n();
            }
        }
    }

    public i() {
        this.l = false;
        z(OrangeConfig.getInstance().getConfig("ae_sky_business", "pageSwitchTriggerTimes", "15"));
        this.l = "true".equals(OrangeConfig.getInstance().getConfig("ae_sky_business", "pageSwitchTrigger", "false"));
        OrangeConfig.getInstance().registerListener(new String[]{"ae_sky_business", "pageSwitchTriggerTimes"}, new b(), true);
    }

    public static String A(InputStream inputStream) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-9852487")) {
            return (String) iSurgeon.surgeon$dispatch("-9852487", new Object[]{inputStream});
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[Message.FLAG_RET];
        while (true) {
            int i = inputStream.read(bArr, 0, Message.FLAG_RET);
            if (i < 0) {
                return new String(byteArrayOutputStream.toByteArray(), "UTF-8");
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-69727547")) {
            iSurgeon.surgeon$dispatch("-69727547", new Object[0]);
            return;
        }
        androidx.credentials.a aVar = new androidx.credentials.a();
        CancellationSignal cancellationSignal = new CancellationSignal();
        cancellationSignal.setOnCancelListener(new o61.b());
        androidx.credentials.l lVar = m;
        if (lVar != null) {
            ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
            d dVar = new d();
            kotlin.jvm.internal.i.f(executorServiceNewSingleThreadExecutor, "executor");
            androidx.credentials.n nVarA = androidx.credentials.o.a(new androidx.credentials.o(lVar.a));
            if (nVarA == null) {
                dVar.a(new ClearCredentialProviderConfigurationException("clearCredentialStateAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
            } else {
                nVarA.onClearCredential(aVar, cancellationSignal, executorServiceNewSingleThreadExecutor, dVar);
            }
        }
    }

    public static void b(i iVar, String str) throws Throwable {
        iVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "576151153")) {
            iSurgeon.surgeon$dispatch("576151153", new Object[]{iVar, str});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strI = null;
        try {
            tm.a.b("GoogleCredentialManager", "handleTokenIsInvalid getToken begin");
            Activity activityQ = iVar.q();
            if (activityQ == null) {
                SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
                snsAuthErrorInfo.err_code = 10013;
                snsAuthErrorInfo.err_msg = "handleTokenIsInvalid failed activity is null";
                iVar.x(snsAuthErrorInfo);
                return;
            }
            strI = com.google.android.gms.auth.a.i(activityQ, str);
            tm.a.b("GoogleCredentialManager", "handleTokenIsInvalid getToken success token: " + strI);
            tm.a.b("GoogleCredentialManager", "handleTokenIsInvalid getToken end");
            tm.a.b("GoogleCredentialManager", "handleTokenIsInvalid getToken need " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
            if (strI != null) {
                iVar.t(strI, new k(iVar, System.currentTimeMillis(), strI));
            }
        } catch (UserRecoverableAuthException e) {
            tm.a.b("GoogleCredentialManager", "handleTokenIsInvalid getToken end exception: " + e);
            iVar.u(e);
            dm.j.a("TokenIsInvalid_UserRecoverableAuthException", e);
            e.printStackTrace();
        } catch (GoogleAuthException e2) {
            e2.printStackTrace();
            tm.a.b("GoogleCredentialManager", "handleTokenIsInvalid getToken end exception: " + e2);
            SnsAuthErrorInfo snsAuthErrorInfo2 = new SnsAuthErrorInfo();
            snsAuthErrorInfo2.err_code = AKAbilityErrorCode.ABILITY_ERROR_CODE_INVALID_PARAM_ERROR;
            snsAuthErrorInfo2.err_msg = "token is invalid reauthorize get token failed GoogleAuthException";
            dm.j.a("TokenIsInvalid_GoogleAuthException", e2);
            iVar.x(snsAuthErrorInfo2);
        } catch (IOException e3) {
            tm.a.b("GoogleCredentialManager", "handleTokenIsInvalid getToken end exception: " + e3);
            e3.printStackTrace();
            SnsAuthErrorInfo snsAuthErrorInfo3 = new SnsAuthErrorInfo();
            snsAuthErrorInfo3.err_code = 10016;
            snsAuthErrorInfo3.err_msg = "token is invalid reauthorize get token failed IOException";
            dm.j.a("TokenIsInvalid_IOException", e3);
            iVar.x(snsAuthErrorInfo3);
        } catch (Exception e4) {
            tm.a.b("GoogleCredentialManager", "handleTokenIsInvalid getToken end exception: " + e4);
            e4.printStackTrace();
            SnsAuthErrorInfo snsAuthErrorInfo4 = new SnsAuthErrorInfo();
            snsAuthErrorInfo4.err_code = 10017;
            snsAuthErrorInfo4.err_msg = "token is invalid reauthorize get token failed other Exception";
            dm.j.a("TokenIsInvalid_OtherException", e4);
            iVar.x(snsAuthErrorInfo4);
        }
    }

    public static void c(i iVar, SnsAuthInfo snsAuthInfo, SnsLoginInfo snsLoginInfo) {
        wl.a aVar = iVar.d;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-445683544")) {
            iSurgeon.surgeon$dispatch("-445683544", new Object[]{iVar, snsAuthInfo, snsLoginInfo});
            return;
        }
        iVar.f = snsLoginInfo;
        try {
            aVar.y(snsAuthInfo, snsLoginInfo);
            aVar.z(snsAuthInfo, snsLoginInfo);
            aVar.f(snsAuthInfo, snsLoginInfo);
            com.aliexpress.sky.user.util.c.a.x(snsAuthInfo, snsLoginInfo);
            if (snsLoginInfo.newRegister || snsLoginInfo.newSnsRegister) {
                TrackHelper.r("google");
            } else {
                TrackHelper.p("google");
            }
            TrackHelper.l(MD5Util.md5(String.valueOf(snsLoginInfo.userInfo.memberSeq)));
            TrackHelper.m();
        } catch (Exception e) {
            dm.j.a("CredentialsGetLoginInfoFailed", e);
        }
        SnsLoginInfo snsLoginInfo2 = iVar.f;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-829681111")) {
            iSurgeon2.surgeon$dispatch("-829681111", new Object[]{iVar, snsLoginInfo2});
            return;
        }
        com.aliexpress.service.utils.l.a("GoogleCredentialManager", "SnsAuthType: googleonLoginSuccess, Info: " + snsLoginInfo2, new Object[0]);
        SkyLoginRegisterGuideFragmentV3.b bVar = iVar.g;
        if (bVar != null) {
            bVar.onLoginRegisterGuideSnsLoginSuccess(snsLoginInfo2);
        } else {
            SkyConfigManager.l().x(PopLayer.m().r(), iVar.i);
        }
        Context contextR = iVar.r();
        if (contextR != null) {
            contextR.getSharedPreferences("SnsTypeStorage", 0).edit().putString("lastLoginSnsType", "google").apply();
        }
    }

    public static void d(i iVar, SnsAuthInfo snsAuthInfo, SnsLoginErrorInfo snsLoginErrorInfo) {
        iVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1046628064")) {
            iSurgeon.surgeon$dispatch("-1046628064", new Object[]{iVar, snsAuthInfo, snsLoginErrorInfo});
            return;
        }
        wl.a aVar = iVar.d;
        aVar.m(snsAuthInfo, snsLoginErrorInfo);
        aVar.e(snsAuthInfo, snsLoginErrorInfo);
        com.aliexpress.sky.user.util.c.a.w(snsAuthInfo, snsLoginErrorInfo);
        try {
            iVar.w(snsLoginErrorInfo);
        } catch (Exception e) {
            dm.j.a("handleSnsLoginFailed", e);
        }
    }

    public static void e(i iVar, GetCredentialException getCredentialException) {
        iVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2075041952")) {
            iSurgeon.surgeon$dispatch("2075041952", new Object[]{iVar, getCredentialException});
        } else {
            Objects.toString(getCredentialException);
            com.aliexpress.sky.user.util.c.a.i(getCredentialException);
        }
    }

    public static void f(i iVar, y0 y0Var, boolean z, String str, String str2, String str3, boolean z2, AEWVPasskey.b bVar) {
        iVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2048910611")) {
            iSurgeon.surgeon$dispatch("-2048910611", new Object[]{iVar, y0Var, Boolean.valueOf(z), str, str2, str3, Boolean.valueOf(z2), bVar});
            return;
        }
        com.aliexpress.sky.user.util.c cVar = com.aliexpress.sky.user.util.c.a;
        cVar.j();
        h1 h1Var = y0Var.a;
        if (!(h1Var instanceof h1)) {
            bVar.a(AEWVPasskey.ERROR_TYPE_SYSTEM_CALLBACK, "", String.valueOf(AEWVPasskey.ERROR_CODE_IS_NOT_PASSKEY), "");
            return;
        }
        aj1.j.i(iVar.i, "LoginPasskey_Callback", null);
        aj1.j.i(iVar.i, "LoginPasskey_Exp", null);
        cVar.o("passkey");
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "515249883");
        String str4 = h1Var.c;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("515249883", new Object[]{iVar, str4, Boolean.valueOf(z), str, str2, str3, Boolean.valueOf(z2), bVar});
        } else {
            g0.a.f0(bVar, Boolean.valueOf(z), str4, str, str2, str3, z2);
        }
    }

    public static void g(i iVar, androidx.credentials.c cVar) {
        iVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1251147380")) {
            iSurgeon.surgeon$dispatch("1251147380", new Object[]{iVar, cVar});
        } else {
            com.aliexpress.sky.user.util.c.a.v(cVar);
        }
    }

    public static void h(i iVar, CreateCredentialException createCredentialException) {
        iVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1126187156")) {
            iSurgeon.surgeon$dispatch("1126187156", new Object[]{iVar, createCredentialException});
        } else {
            com.aliexpress.sky.user.util.c.a.u(createCredentialException);
        }
    }

    public static void i(i iVar, GoogleUserInfo googleUserInfo) {
        iVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1994897322")) {
            iSurgeon.surgeon$dispatch("-1994897322", new Object[]{iVar, googleUserInfo});
            return;
        }
        tm.a.b("GoogleCredentialManager", "onGetSnsAuthInfoSuccess snsUserInfo: " + googleUserInfo);
        AEApp aEAppR = iVar.r();
        if (aEAppR == null) {
            aEAppR = com.aidc.immortal.a.a;
        }
        String strC = ne.a.c(aEAppR);
        SnsAuthInfo snsAuthInfo = new SnsAuthInfo();
        snsAuthInfo.from = ((BaseSnsUserInfo) googleUserInfo).from;
        snsAuthInfo.accessToken = ((BaseSnsUserInfo) googleUserInfo).accessToken;
        snsAuthInfo.email = ((BaseSnsUserInfo) googleUserInfo).email;
        snsAuthInfo.userId = ((BaseSnsUserInfo) googleUserInfo).userId;
        snsAuthInfo.firstName = ((BaseSnsUserInfo) googleUserInfo).firstName;
        snsAuthInfo.lastName = ((BaseSnsUserInfo) googleUserInfo).lastName;
        snsAuthInfo.gender = ((BaseSnsUserInfo) googleUserInfo).gender;
        snsAuthInfo.snsTokenSecret = ((BaseSnsUserInfo) googleUserInfo).snsTokenSecret;
        wl.a aVar = iVar.d;
        aVar.j(snsAuthInfo);
        aVar.k(snsAuthInfo);
        aVar.d(snsAuthInfo);
        com.aliexpress.sky.user.util.c.a.f();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "293688193")) {
            iSurgeon2.surgeon$dispatch("293688193", new Object[]{iVar, snsAuthInfo, strC});
            return;
        }
        HashMap map = new HashMap();
        String strG = tg0.e.q().g();
        if (!TextUtils.isEmpty(strG)) {
            map.put(CommonConstant.KEY_COUNTRY_CODE, strG);
        }
        sl.c.a().d(snsAuthInfo, strC, map, new l(iVar, snsAuthInfo));
    }

    public static i s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1134645362")) {
            return (i) iSurgeon.surgeon$dispatch("-1134645362", new Object[0]);
        }
        if (n == null) {
            synchronized (i.class) {
                try {
                    if (n == null) {
                        n = new i();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return n;
    }

    public final void B(FragmentActivity fragmentActivity, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1074710357")) {
            iSurgeon.surgeon$dispatch("-1074710357", new Object[]{this, fragmentActivity, str, str2});
            return;
        }
        com.aliexpress.sky.user.util.c cVar = com.aliexpress.sky.user.util.c.a;
        if (cVar.a() || m == null) {
            try {
                cVar.d(true);
                androidx.credentials.f fVar = new androidx.credentials.f(str, str2);
                CancellationSignal cancellationSignal = new CancellationSignal();
                cancellationSignal.setOnCancelListener(new o61.d());
                m.a(fragmentActivity, fVar, cancellationSignal, Executors.newSingleThreadExecutor(), new p(this));
            } catch (Exception e) {
                cVar.d(false);
                dm.j.a("registerPassword", e);
            }
        }
    }

    public final void C() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "696837408")) {
            iSurgeon.surgeon$dispatch("696837408", new Object[]{this});
            return;
        }
        j();
        this.a.clear();
        this.b.clear();
    }

    public final void D(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-217302059")) {
            iSurgeon.surgeon$dispatch("-217302059", new Object[]{this, str});
        } else {
            this.i = str;
        }
    }

    public final void E(String str, LoginErrorInfo loginErrorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-488623033")) {
            iSurgeon.surgeon$dispatch("-488623033", new Object[]{this, str, loginErrorInfo});
            return;
        }
        try {
            if (q() == null) {
                return;
            }
            Context contextR = r();
            if (!com.aliexpress.service.utils.x.f(str) || contextR == null) {
                return;
            }
            Toast.makeText(contextR, str, 0).show();
        } catch (Exception e) {
            dm.j.a("SnsLoginActivity_DialogShow_Error", e);
        }
    }

    public final void F(String str) throws Throwable {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "133992828")) {
            iSurgeon.surgeon$dispatch("133992828", new Object[]{this, str});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strI = null;
        try {
            tm.a.b("GoogleCredentialManager", "authLoginImpl getToken begin");
            Activity activityQ = q();
            if (activityQ == null) {
                SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
                snsAuthErrorInfo.err_code = 10013;
                snsAuthErrorInfo.err_msg = "get token failed activity is null";
                x(snsAuthErrorInfo);
                return;
            }
            strI = com.google.android.gms.auth.a.i(activityQ, str);
            tm.a.b("GoogleCredentialManager", "authLoginImpl getToken success token: " + strI);
            tm.a.b("GoogleCredentialManager", "authLoginImpl getToken end");
            String str2 = strI;
            tm.a.b("GoogleCredentialManager", "authLoginImpl getToken need " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
            if (str2 != null) {
                t(str2, new a(System.currentTimeMillis(), str2, str));
            }
        } catch (UserRecoverableAuthException e) {
            tm.a.b("GoogleCredentialManager", "authLoginImpl getToken end exception: " + e);
            dm.j.a("getToken_UserRecoverableAuthException", e);
            u(e);
            e.printStackTrace();
        } catch (GoogleAuthException e2) {
            e2.printStackTrace();
            tm.a.b("GoogleCredentialManager", "authLoginImpl getToken end exception: " + e2);
            SnsAuthErrorInfo snsAuthErrorInfo2 = new SnsAuthErrorInfo();
            snsAuthErrorInfo2.err_code = 10011;
            snsAuthErrorInfo2.err_msg = "get token failed GoogleAuthException";
            dm.j.a("getToken_GoogleAuthException", e2);
            x(snsAuthErrorInfo2);
        } catch (IOException e3) {
            tm.a.b("GoogleCredentialManager", "authLoginImpl getToken end exception: " + e3);
            e3.printStackTrace();
            SnsAuthErrorInfo snsAuthErrorInfo3 = new SnsAuthErrorInfo();
            snsAuthErrorInfo3.err_code = RequestManager.NOTIFY_CONNECT_FAILED;
            snsAuthErrorInfo3.err_msg = "get token failed IOException";
            dm.j.a("getToken_IOException", e3);
            x(snsAuthErrorInfo3);
        } catch (Exception e4) {
            tm.a.b("GoogleCredentialManager", "authLoginImpl getToken end exception: " + e4);
            e4.printStackTrace();
            SnsAuthErrorInfo snsAuthErrorInfo4 = new SnsAuthErrorInfo();
            snsAuthErrorInfo4.err_code = 10013;
            snsAuthErrorInfo4.err_msg = "get token failed other Exception";
            dm.j.a("getToken_OtherException", e4);
            x(snsAuthErrorInfo4);
        }
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1325752397")) {
            iSurgeon.surgeon$dispatch("-1325752397", new Object[]{this});
            return;
        }
        CancellationSignal cancellationSignal = this.c;
        if (cancellationSignal != null) {
            cancellationSignal.cancel();
            this.c = null;
        }
    }

    public final void k(Activity activity, ContextWrapper contextWrapper, String str, m61.e eVar, final Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "952312053")) {
            iSurgeon.surgeon$dispatch("952312053", new Object[]{this, activity, contextWrapper, str, Boolean.FALSE, eVar, map});
            return;
        }
        if ((!com.aliexpress.sky.user.util.c.a.b() && !h0.a.c()) || activity == null || contextWrapper == null || com.aliexpress.service.utils.x.c(str)) {
            return;
        }
        try {
            androidx.credentials.l lVar = m;
            if (lVar == null) {
                lVar = new androidx.credentials.l(contextWrapper);
            }
            androidx.credentials.h hVarT = g0.a.T(str);
            CancellationSignal cancellationSignal = new CancellationSignal();
            cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: o61.c
                @Override // android.os.CancellationSignal.OnCancelListener
                public final void onCancel() {
                    i iVar = this.a;
                    iVar.getClass();
                    com.aliexpress.sky.user.util.c.a.t();
                    if ("Setting".equals(iVar.i)) {
                        aj1.j.i(iVar.i, "SettingPasskey_Add_pop_exp", null);
                    } else {
                        aj1.j.i(iVar.i, "CreatePasskey_pop_exp", map);
                    }
                }
            });
            if (hVarT == null) {
                return;
            }
            lVar.a(activity, hVarT, cancellationSignal, Executors.newSingleThreadExecutor(), new s(this, eVar));
        } catch (Exception e) {
            dm.j.a("createPasskey", e);
        }
    }

    public final void l(Activity activity, Context context, PasskeyChallengeResult passkeyChallengeResult, SkyLoginRegisterGuideFragmentV3.b bVar, m61.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "490379632")) {
            iSurgeon.surgeon$dispatch("490379632", new Object[]{this, activity, context, passkeyChallengeResult, bVar, dVar});
            return;
        }
        this.g = bVar;
        this.h = dVar;
        j();
        this.a = new WeakReference<>(activity);
        this.b = new WeakReference<>(context);
        m(passkeyChallengeResult);
    }

    public final void m(PasskeyChallengeResult passkeyChallengeResult) {
        x0 x0Var;
        com.aliexpress.sky.user.util.c cVar = com.aliexpress.sky.user.util.c.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-291807622")) {
            iSurgeon.surgeon$dispatch("-291807622", new Object[]{this, passkeyChallengeResult});
            return;
        }
        try {
            Context contextR = r();
            if (contextR == null) {
                return;
            }
            cVar.d(true);
            m = new androidx.credentials.l(contextR);
            zi1.a aVar = new zi1.a();
            EmptySet emptySet = EmptySet.INSTANCE;
            kotlin.jvm.internal.i.f(emptySet, "allowedUserIds");
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("androidx.credentials.BUNDLE_KEY_ALLOWED_USER_IDS", new ArrayList<>((Collection) emptySet));
            Bundle bundle2 = new Bundle();
            bundle2.putStringArrayList("androidx.credentials.BUNDLE_KEY_ALLOWED_USER_IDS", new ArrayList<>((Collection) emptySet));
            a1 a1Var = new a1(false, emptySet, bundle, bundle2);
            String strQ = g0.a.Q(passkeyChallengeResult);
            if (cVar.a()) {
                if (com.aliexpress.service.utils.x.c(strQ)) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(aVar);
                    arrayList.add(a1Var);
                    x0Var = new x0(kotlin.collections.y.i0(arrayList), true);
                } else {
                    b1 b1Var = new b1(strQ);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(aVar);
                    arrayList2.add(a1Var);
                    arrayList2.add(b1Var);
                    x0Var = new x0(kotlin.collections.y.i0(arrayList2), true);
                }
            } else {
                if (com.aliexpress.service.utils.x.c(strQ)) {
                    return;
                }
                b1 b1Var2 = new b1(strQ);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(b1Var2);
                x0Var = new x0(kotlin.collections.y.i0(arrayList3), true);
            }
            x0 x0Var2 = x0Var;
            CancellationSignal cancellationSignal = new CancellationSignal();
            this.c = cancellationSignal;
            cancellationSignal.setOnCancelListener(new o61.a());
            if (m != null) {
                Activity activityQ = q();
                if (activityQ == null) {
                    cVar.d(false);
                } else {
                    aj1.j.i(this.i, "LoginCredentials_TryOpen", null);
                    m.b(activityQ, x0Var2, this.c, Executors.newSingleThreadExecutor(), new c());
                }
            }
        } catch (Exception e) {
            cVar.d(false);
            dm.j.a("getCredentialAsyncFailed", e);
        }
    }

    public final void n(Activity activity, Activity activity2, String str) {
        boolean zContains = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-941414606")) {
            iSurgeon.surgeon$dispatch("-941414606", new Object[]{this, activity, activity2, str});
            return;
        }
        if (!this.l) {
            aj1.j.d("credentialsManagerOutsideLogin", "PageSwitchTriggerClose", null);
            return;
        }
        aj1.j.d("credentialsManagerOutsideLogin", "PageSwitchTriggerOn", null);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "845545061")) {
            zContains = ((Boolean) iSurgeon2.surgeon$dispatch("845545061", new Object[]{this, str})).booleanValue();
        } else if (!com.aliexpress.service.utils.x.c(str)) {
            str.getClass();
            if (str.equals("houyiOnPageSwitch")) {
                ArrayList arrayList = this.k;
                zContains = (arrayList == null || arrayList.isEmpty()) ? false : this.k.contains(Integer.valueOf(this.j.incrementAndGet()));
            }
        }
        if (zContains) {
            aj1.j.d("credentialsManagerOutsideLogin", "PageSwitchTriggered", null);
            this.i = str;
            j();
            this.a = new WeakReference<>(activity);
            this.b = new WeakReference<>(activity2);
            g0.a.b0("webauthn.get", null, new o(this));
        }
    }

    public final void o(FragmentActivity fragmentActivity, FragmentActivity fragmentActivity2, PasskeyChallengeResult passkeyChallengeResult, m61.d dVar) {
        com.aliexpress.sky.user.util.c cVar = com.aliexpress.sky.user.util.c.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1188261962")) {
            iSurgeon.surgeon$dispatch("-1188261962", new Object[]{this, fragmentActivity, fragmentActivity2, passkeyChallengeResult, dVar});
            return;
        }
        this.h = dVar;
        j();
        this.a = new WeakReference<>(fragmentActivity);
        this.b = new WeakReference<>(fragmentActivity2);
        try {
            Context contextR = r();
            if (contextR == null) {
                return;
            }
            cVar.d(true);
            m = new androidx.credentials.l(contextR);
            String strQ = g0.a.Q(passkeyChallengeResult);
            if (com.aliexpress.service.utils.x.c(strQ)) {
                cVar.d(false);
                return;
            }
            b1 b1Var = new b1(strQ);
            ArrayList arrayList = new ArrayList();
            arrayList.add(b1Var);
            x0 x0Var = new x0(kotlin.collections.y.i0(arrayList), false);
            CancellationSignal cancellationSignal = new CancellationSignal();
            this.c = cancellationSignal;
            cancellationSignal.setOnCancelListener(new e());
            Activity activityQ = q();
            if (m == null || activityQ == null) {
                return;
            }
            aj1.j.i(this.i, "LoginPasskey_TryOpen", null);
            m.b(activityQ, x0Var, this.c, Executors.newSingleThreadExecutor(), new m(this));
        } catch (Exception e) {
            cVar.d(false);
            dm.j.a("credentialsPasskeyLogin", e);
        }
    }

    public final void p(Activity activity, AEApp aEApp, PasskeyChallengeResult passkeyChallengeResult, boolean z, String str, String str2, String str3, boolean z2, AEWVPasskey.b bVar) {
        com.aliexpress.sky.user.util.c cVar = com.aliexpress.sky.user.util.c.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "51982851")) {
            iSurgeon.surgeon$dispatch("51982851", new Object[]{this, activity, aEApp, passkeyChallengeResult, Boolean.valueOf(z), str, str2, str3, Boolean.valueOf(z2), bVar});
            return;
        }
        j();
        this.a = new WeakReference<>(activity);
        this.b = new WeakReference<>(aEApp);
        try {
            Context contextR = r();
            if (contextR == null) {
                return;
            }
            cVar.d(true);
            m = new androidx.credentials.l(contextR);
            String strQ = g0.a.Q(passkeyChallengeResult);
            try {
                if (com.aliexpress.service.utils.x.c(strQ)) {
                    cVar.d(false);
                    return;
                }
                b1 b1Var = new b1(strQ);
                ArrayList arrayList = new ArrayList();
                arrayList.add(b1Var);
                x0 x0Var = new x0(kotlin.collections.y.i0(arrayList), false);
                CancellationSignal cancellationSignal = new CancellationSignal();
                this.c = cancellationSignal;
                cancellationSignal.setOnCancelListener(new f());
                Activity activityQ = q();
                if (m == null || activityQ == null) {
                    return;
                }
                aj1.j.i(this.i, "VerifyLoginPasskey_TryOpen", null);
                m.b(activityQ, x0Var, this.c, Executors.newSingleThreadExecutor(), new n(this, z, str, str2, str3, z2, bVar));
                return;
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
        }
        cVar.d(false);
        dm.j.a("credentialsPasskeyLogin", e);
        bVar.a(AEWVPasskey.ERROR_TYPE_SYSTEM_CALLBACK, "", String.valueOf(AEWVPasskey.ERROR_CODE_SYSTEM_GET_PASSKEY_ACCOUNT_RESULT_EXCEPTION), e.getMessage());
    }

    public final Activity q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "33329414") ? (Activity) iSurgeon.surgeon$dispatch("33329414", new Object[]{this}) : this.a.get();
    }

    public final Context r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1810761726") ? (Context) iSurgeon.surgeon$dispatch("-1810761726", new Object[]{this}) : this.b.get();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0140 A[Catch: Exception -> 0x0113, TRY_ENTER, TryCatch #4 {Exception -> 0x0113, blocks: (B:10:0x005a, B:27:0x010e, B:39:0x0140, B:40:0x0143, B:43:0x014a, B:44:0x0165), top: B:52:0x005a }] */
    public final void t(String str, GoogleUserPlugin.f fVar) throws Throwable {
        InputStream inputStream;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "656479241")) {
            iSurgeon.surgeon$dispatch("656479241", new Object[]{this, str, fVar});
            return;
        }
        tm.a.b("GoogleCredentialManager", "getUserInfo begin");
        tm.a.b("GoogleCredentialManager", "getUserInfo accessToken: " + str + " callback: " + fVar);
        String str2 = "";
        if ("".equals(str)) {
            fVar.a(1001, "accessToken is null");
            return;
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://www.googleapis.com/oauth2/v1/userinfo?access_token=".concat(str)).openConnection();
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                InputStream inputStream2 = null;
                try {
                    inputStream = httpURLConnection.getInputStream();
                    try {
                        try {
                            JSONObject jSONObject = new JSONObject(A(inputStream));
                            GoogleUserInfo googleUserInfo = new GoogleUserInfo();
                            ((BaseSnsUserInfo) googleUserInfo).from = "google";
                            ((BaseSnsUserInfo) googleUserInfo).accessToken = str;
                            ((BaseSnsUserInfo) googleUserInfo).email = this.e;
                            ((BaseSnsUserInfo) googleUserInfo).userId = jSONObject.optString(ProtocolConst.KEY_ID);
                            ((BaseSnsUserInfo) googleUserInfo).firstName = jSONObject.optString(AuthenticationTokenClaims.JSON_KEY_GIVEN_NAME);
                            ((BaseSnsUserInfo) googleUserInfo).lastName = jSONObject.optString(AuthenticationTokenClaims.JSON_KEY_FAMILY_NAME);
                            String strOptString = jSONObject.optString(CommonConstant.KEY_GENDER);
                            if ("male".equals(strOptString)) {
                                str2 = "M";
                            } else if ("female".equals(strOptString)) {
                                str2 = "F";
                            }
                            ((BaseSnsUserInfo) googleUserInfo).gender = str2;
                            googleUserInfo.name = jSONObject.optString(AuthenticationTokenClaims.JSON_KEY_NAME);
                            googleUserInfo.link = jSONObject.optString("link");
                            googleUserInfo.picture = jSONObject.optString("picture");
                            googleUserInfo.locale = jSONObject.optString("locale");
                            tm.a.b("GoogleCredentialManager", "getUserInfo get user info success origin Google UserInfo: " + jSONObject);
                            tm.a.b("GoogleCredentialManager", "getUserInfo get user info success transform UserInfo: " + googleUserInfo);
                            fVar.b(googleUserInfo);
                            if (inputStream != null) {
                                inputStream.close();
                            }
                        } catch (Exception e) {
                            e = e;
                            aj1.j.f("GoogleCredentialManager", "getUserInfo_Exception", null);
                            dm.j.a("getUserInfo_Exception", e);
                            tm.a.b("GoogleCredentialManager", "getUserInfo http code " + responseCode + " get user info failed exception: " + e);
                            fVar.a(1002, "exception");
                            if (inputStream != null) {
                            }
                            tm.a.b("GoogleCredentialManager", "getUserInfo end");
                        }
                    } catch (Throwable th) {
                        th = th;
                        inputStream2 = inputStream;
                        if (inputStream2 != null) {
                            inputStream2.close();
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    inputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (inputStream2 != null) {
                        inputStream2.close();
                    }
                    throw th;
                }
            } else if (responseCode == 401) {
                tm.a.b("GoogleCredentialManager", "getUserInfo http code " + responseCode + " get user info failed token is expired");
                fVar.a(1000, "token is expired");
            } else {
                tm.a.b("GoogleCredentialManager", "getUserInfo http code " + responseCode + " get user info failed token is expired");
                fVar.a(1002, "exception");
            }
        } catch (Exception e3) {
            dm.j.a("getUserInfo_Failed", e3);
            tm.a.b("GoogleCredentialManager", "getUserInfo get user info failed exception: " + e3);
            fVar.a(1002, "exception");
        }
        tm.a.b("GoogleCredentialManager", "getUserInfo end");
    }

    public final void u(UserRecoverableAuthException userRecoverableAuthException) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1385522275")) {
            iSurgeon.surgeon$dispatch("1385522275", new Object[]{this, userRecoverableAuthException});
            return;
        }
        tm.a.b("GoogleCredentialManager", "handleGetTokenException begin");
        tm.a.b("GoogleCredentialManager", "handleGetTokenException exception: " + userRecoverableAuthException);
        Activity activityQ = q();
        if (activityQ != null) {
            activityQ.runOnUiThread(new j(this, userRecoverableAuthException, activityQ));
        } else {
            SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
            snsAuthErrorInfo.err_code = AKAbilityErrorCode.ABILITY_ERROR_CODE_TOAST_ERROR;
            snsAuthErrorInfo.err_msg = "handleGetTokenException activity is null";
            com.aliexpress.sky.user.util.c.a.k("handleGetTokenException_activity_null");
            x(snsAuthErrorInfo);
        }
        tm.a.b("GoogleCredentialManager", "handleGetTokenException end");
    }

    public final void v(y0 y0Var) throws Throwable {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "8429011")) {
            iSurgeon.surgeon$dispatch("8429011", new Object[]{this, y0Var});
            return;
        }
        com.aliexpress.sky.user.util.c cVar = com.aliexpress.sky.user.util.c.a;
        cVar.j();
        h1 h1Var = y0Var.a;
        if (h1Var instanceof h1) {
            aj1.j.i(this.i, "LoginPasskey_Callback", null);
            aj1.j.i(this.i, "LoginPasskey_Exp", null);
            cVar.o("passkey");
            ISurgeon iSurgeon2 = $surgeonFlag;
            boolean zSupport = InstrumentAPI.support(iSurgeon2, "-128153038");
            String str = h1Var.c;
            if (zSupport) {
                iSurgeon2.surgeon$dispatch("-128153038", new Object[]{this, str});
                return;
            } else {
                g0.a.X(str, new t(this));
                return;
            }
        }
        if (h1Var instanceof c1) {
            aj1.j.i(this.i, "LoginCredentialsPassword_Callback", null);
            cVar.o("accountAndPassword");
            c1 c1Var = (c1) h1Var;
            ISurgeon iSurgeon3 = $surgeonFlag;
            boolean zSupport2 = InstrumentAPI.support(iSurgeon3, "-294021811");
            String str2 = c1Var.c;
            String str3 = c1Var.d;
            if (zSupport2) {
                iSurgeon3.surgeon$dispatch("-294021811", new Object[]{this, str2, str3});
                return;
            }
            if (com.aliexpress.service.utils.x.c(str2) || com.aliexpress.service.utils.x.c(str3)) {
                return;
            }
            if (com.aliexpress.service.utils.x.d(str2)) {
                cVar.p(str2);
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-50435862")) {
                    iSurgeon4.surgeon$dispatch("-50435862", new Object[]{this, str2, str3});
                    return;
                } else {
                    pl.a.h().p(str2, str3, "", "", ne.a.c(com.aidc.immortal.a.a), new h(this));
                    return;
                }
            }
            cVar.q(str2);
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-1466865732")) {
                iSurgeon5.surgeon$dispatch("-1466865732", new Object[]{this, str2, str3});
                return;
            }
            PhoneLoginInputParams phoneLoginInputParams = new PhoneLoginInputParams();
            phoneLoginInputParams.loginAccount = str2;
            phoneLoginInputParams.password = str3;
            phoneLoginInputParams.ncToken = "";
            phoneLoginInputParams.ncSessionId = "";
            phoneLoginInputParams.ncSig = "";
            Context contextR = r();
            if (contextR != null) {
                pl.a.h().s(contextR, phoneLoginInputParams, new g(this));
                return;
            }
            return;
        }
        if (!(h1Var instanceof w0)) {
            cVar.l("UnexpectedType");
            return;
        }
        if (!"com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL".equals(((androidx.credentials.j) h1Var).a)) {
            cVar.l("UnexpectedType");
            return;
        }
        aj1.j.i(this.i, "LoginCredentialsSns_Callback", null);
        cVar.o("googleAccount");
        Bundle bundle = ((androidx.credentials.j) ((w0) h1Var)).b;
        try {
            String string = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID");
            String string2 = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID_TOKEN");
            String string3 = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_DISPLAY_NAME");
            String string4 = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_FAMILY_NAME");
            String string5 = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_GIVEN_NAME");
            Uri uri = Build.VERSION.SDK_INT >= 33 ? (Uri) bundle.getParcelable("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PROFILE_PICTURE_URI", Uri.class) : (Uri) bundle.getParcelable("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PROFILE_PICTURE_URI");
            String string6 = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PHONE_NUMBER");
            kotlin.jvm.internal.i.c(string);
            kotlin.jvm.internal.i.c(string2);
            Bundle bundle2 = new Bundle();
            bundle2.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID", string);
            bundle2.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID_TOKEN", string2);
            bundle2.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_DISPLAY_NAME", string3);
            bundle2.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_FAMILY_NAME", string4);
            bundle2.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_GIVEN_NAME", string5);
            bundle2.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PHONE_NUMBER", string6);
            bundle2.putParcelable("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PROFILE_PICTURE_URI", uri);
            if (string.length() <= 0) {
                throw new IllegalArgumentException("id should not be empty");
            }
            if (string2.length() <= 0) {
                throw new IllegalArgumentException("idToken should not be empty");
            }
            try {
                this.e = string;
                F(string);
            } catch (JSONException e) {
                e.printStackTrace();
                dm.j.a("googleIdTokenCredential_getId_JSONException", e);
                cVar.l("JSONException");
            }
        } catch (Exception e2) {
            throw new GoogleIdTokenParsingException(e2);
        }
    }

    public final void w(SnsLoginErrorInfo snsLoginErrorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-947255506")) {
            iSurgeon.surgeon$dispatch("-947255506", new Object[]{this, snsLoginErrorInfo});
        }
        int i = snsLoginErrorInfo.err_code;
        String str = snsLoginErrorInfo.err_msg;
        SnsAuthInfo snsAuthInfo = snsLoginErrorInfo.snsAuthInfo;
        LoginErrorInfo loginErrorInfo = new LoginErrorInfo();
        Activity activityQ = q();
        if (activityQ == null) {
            return;
        }
        String string = activityQ.getString(2131890958);
        wl.a aVar = this.d;
        if (i == 1099) {
            aVar.r(snsAuthInfo, snsLoginErrorInfo);
            loginErrorInfo.err_code = i;
            loginErrorInfo.err_msg = string;
            loginErrorInfo.snsAuthInfo = snsAuthInfo;
            E(string, loginErrorInfo);
            return;
        }
        if (i == 4003) {
            loginErrorInfo.err_code = i;
            loginErrorInfo.err_msg = string;
            loginErrorInfo.snsAuthInfo = snsAuthInfo;
            E(string, loginErrorInfo);
            return;
        }
        if (i == 4099) {
            loginErrorInfo.err_code = i;
            loginErrorInfo.err_msg = string;
            loginErrorInfo.snsAuthInfo = snsAuthInfo;
            E(string, loginErrorInfo);
            return;
        }
        if (i == 60000) {
            aVar.u(snsAuthInfo, snsLoginErrorInfo);
            loginErrorInfo.err_code = DefaultWebSocketClient.DEFAULT_CONNECTION_TIMEOUT;
            loginErrorInfo.err_msg = str;
            loginErrorInfo.snsAuthInfo = snsAuthInfo;
            y(loginErrorInfo);
            return;
        }
        if (i == 4000) {
            loginErrorInfo.err_code = i;
            loginErrorInfo.err_msg = string;
            loginErrorInfo.snsAuthInfo = snsAuthInfo;
            E(string, loginErrorInfo);
            return;
        }
        if (i == 4001) {
            loginErrorInfo.err_code = i;
            loginErrorInfo.err_msg = string;
            loginErrorInfo.snsAuthInfo = snsAuthInfo;
            E(string, loginErrorInfo);
            return;
        }
        switch (i) {
            case 1000:
                aVar.v(snsAuthInfo, snsLoginErrorInfo);
                loginErrorInfo.err_code = i;
                loginErrorInfo.err_msg = string;
                loginErrorInfo.snsAuthInfo = snsAuthInfo;
                E(string, loginErrorInfo);
                break;
            case 1001:
                aVar.w(snsAuthInfo, snsLoginErrorInfo);
                loginErrorInfo.err_code = i;
                loginErrorInfo.err_msg = string;
                loginErrorInfo.snsAuthInfo = snsAuthInfo;
                E(string, loginErrorInfo);
                break;
            case 1002:
                aVar.p(snsAuthInfo, snsLoginErrorInfo);
                String string2 = activityQ.getString(2131890956);
                loginErrorInfo.err_code = 5002;
                loginErrorInfo.err_msg = string2;
                loginErrorInfo.snsAuthInfo = snsAuthInfo;
                E(string2, loginErrorInfo);
                break;
            case 1003:
                aVar.s(snsAuthInfo, snsLoginErrorInfo);
                loginErrorInfo.err_code = i;
                loginErrorInfo.err_msg = string;
                loginErrorInfo.snsAuthInfo = snsAuthInfo;
                E(string, loginErrorInfo);
                break;
            case ResCode.URL_REQUEST_SVS_ERROR /* 1004 */:
                aVar.o(snsAuthInfo, snsLoginErrorInfo);
                String string3 = activityQ.getString(2131890957);
                loginErrorInfo.err_code = RpcException.ErrorCode.SERVER_UNKNOWERROR;
                loginErrorInfo.err_msg = string3;
                loginErrorInfo.snsAuthInfo = snsAuthInfo;
                E(string3, loginErrorInfo);
                break;
            case 1005:
                aVar.q(snsAuthInfo, snsLoginErrorInfo);
                loginErrorInfo.err_code = i;
                loginErrorInfo.err_msg = string;
                loginErrorInfo.snsAuthInfo = snsAuthInfo;
                E(string, loginErrorInfo);
                break;
            case CloseFrame.ABNORMAL_CLOSE /* 1006 */:
                aVar.x(snsAuthInfo, snsLoginErrorInfo);
                loginErrorInfo.err_code = i;
                loginErrorInfo.err_msg = string;
                loginErrorInfo.snsAuthInfo = snsAuthInfo;
                E(string, loginErrorInfo);
                break;
            case CloseFrame.NO_UTF8 /* 1007 */:
                aVar.t(snsAuthInfo, snsLoginErrorInfo);
                loginErrorInfo.err_code = i;
                loginErrorInfo.err_msg = string;
                loginErrorInfo.snsAuthInfo = snsAuthInfo;
                E(string, loginErrorInfo);
                break;
            case CloseFrame.POLICY_VALIDATION /* 1008 */:
                aVar.n(snsAuthInfo, snsLoginErrorInfo);
                String string4 = activityQ.getString(2131890957);
                loginErrorInfo.err_code = ITimeSyncCallback.TIME_SYNC_RPC_ERROR;
                loginErrorInfo.err_msg = string4;
                loginErrorInfo.snsAuthInfo = snsAuthInfo;
                y(loginErrorInfo);
                break;
            default:
                switch (i) {
                    case 1012:
                        String string5 = activityQ.getString(2131890957);
                        loginErrorInfo.err_code = 5003;
                        loginErrorInfo.err_msg = string5;
                        loginErrorInfo.snsAuthInfo = snsAuthInfo;
                        y(loginErrorInfo);
                        break;
                    case 1013:
                        loginErrorInfo.err_code = snsLoginErrorInfo.err_code;
                        loginErrorInfo.err_msg = snsLoginErrorInfo.err_msg;
                        loginErrorInfo.snsAuthInfo = snsAuthInfo;
                        y(loginErrorInfo);
                        break;
                    case 1014:
                        loginErrorInfo.err_code = snsLoginErrorInfo.err_code;
                        loginErrorInfo.err_msg = snsLoginErrorInfo.err_msg;
                        loginErrorInfo.snsAuthInfo = snsAuthInfo;
                        y(loginErrorInfo);
                        break;
                    default:
                        loginErrorInfo.err_code = i;
                        loginErrorInfo.err_msg = string;
                        loginErrorInfo.snsAuthInfo = snsAuthInfo;
                        E(string, loginErrorInfo);
                        break;
                }
                break;
        }
    }

    public final void x(SnsAuthErrorInfo snsAuthErrorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-834421696")) {
            iSurgeon.surgeon$dispatch("-834421696", new Object[]{this, snsAuthErrorInfo});
            return;
        }
        AuthErrorInfo authErrorInfo = new AuthErrorInfo();
        authErrorInfo.err_code = snsAuthErrorInfo.err_code;
        authErrorInfo.err_msg = snsAuthErrorInfo.err_msg;
        authErrorInfo.from = "google";
        wl.a aVar = this.d;
        aVar.i(authErrorInfo);
        aVar.c(authErrorInfo);
        com.aliexpress.sky.user.util.c.a.e();
    }

    public final void y(LoginErrorInfo loginErrorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "541100765")) {
            iSurgeon.surgeon$dispatch("541100765", new Object[]{this, loginErrorInfo});
            return;
        }
        HashMap map = new HashMap();
        String string = com.aidc.immortal.a.a.getString(2131891104);
        map.put("errCode", String.valueOf(loginErrorInfo.err_code));
        map.put("errMsg", loginErrorInfo.err_msg);
        if (com.aliexpress.service.utils.x.f(loginErrorInfo.err_msg)) {
            string = loginErrorInfo.err_msg;
        }
        map.put("snsType", "google");
        com.aliexpress.sky.user.util.c0.e("GoogleCredentialManager", "AEMember_register_signin_sns_failed", map);
        String strS = PopLayer.m().s();
        FragmentActivity fragmentActivityQ = q();
        if (fragmentActivityQ == null || !"com.aliexpress.sky.user.ui.SkyShellActivity".equals(strS)) {
            E(string, loginErrorInfo);
        } else {
            com.aliexpress.sky.user.util.y.f(fragmentActivityQ, loginErrorInfo, "GoogleCredentialManager", "GoogleCredentialManager");
        }
    }

    public final void z(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "236890629")) {
            iSurgeon.surgeon$dispatch("236890629", new Object[]{this, str});
            return;
        }
        try {
            String[] strArrSplit = str.split(Constants.Symbol.COMMA);
            this.k = new ArrayList();
            for (String str2 : strArrSplit) {
                this.k.add(Integer.valueOf(Integer.parseInt(str2.trim())));
            }
        } catch (Exception e) {
            dm.j.a("putPageSwitchTriggerConfig", e);
        }
    }
}
