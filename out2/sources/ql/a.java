package ql;

import am.g;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.global.payment.ui.viewholder2.w0;
import com.alibaba.sky.auth.snsuser.bean.SnsLoginInfo;
import com.alibaba.sky.auth.user.pojo.AuthInfo;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.auth.user.pojo.RefreshTokenInfo;
import com.alibaba.sky.auth.user.pojo.ReloginConfig;
import com.alibaba.sky.auth.user.pojo.SafeAuthLoginInfo;
import com.alibaba.sky.auth.user.pojo.UserInfo;
import com.alibaba.sky.exception.SkyNeedLoginException;
import com.alibaba.snsauth.user.bean.SnsAuthInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.push.service.IPushService;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
import com.facebook.m;
import com.taobao.orange.OrangeConfig;
import d61.f;
import dm.j;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static volatile a i;
    public static Application j;
    public LoginInfo a;
    public AuthInfo b;
    public final Handler c;
    public final cm.a d;
    public final am.d e;
    public final boolean f;
    public final boolean g;
    public volatile String h;

    /* JADX INFO: renamed from: ql.a$a, reason: collision with other inner class name */
    public class C0188a implements f.a<Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ SafeAuthLoginInfo a;

        public C0188a(SafeAuthLoginInfo safeAuthLoginInfo) {
            this.a = safeAuthLoginInfo;
        }

        public final Object run(f.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-367798109")) {
                return iSurgeon.surgeon$dispatch("-367798109", new Object[]{this, bVar});
            }
            a.a(a.this, this.a);
            return null;
        }
    }

    public class b implements f.a<Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ UserInfo a;

        public b(UserInfo userInfo) {
            this.a = userInfo;
        }

        public final Object run(f.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "840120066")) {
                return iSurgeon.surgeon$dispatch("840120066", new Object[]{this, bVar});
            }
            a.b(a.this, this.a);
            return null;
        }
    }

    public class c implements f.a<Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ UserInfo a;

        public c(UserInfo userInfo) {
            this.a = userInfo;
        }

        public final Object run(f.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2048038241")) {
                return iSurgeon.surgeon$dispatch("2048038241", new Object[]{this, bVar});
            }
            a.b(a.this, this.a);
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v61, types: [android.content.Context, com.aliexpress.app.AEApp] */
    public a() {
        String str;
        String str2;
        this.a = null;
        this.b = null;
        this.c = null;
        this.f = true;
        this.g = true;
        String strC = ne.a.c(j);
        this.d = new cm.a(strC);
        Application application = j;
        am.d dVar = new am.d();
        dVar.a = application;
        dVar.b = new cm.a(strC);
        this.e = dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2054318157")) {
            iSurgeon.surgeon$dispatch("2054318157", new Object[]{this});
        } else {
            LoginInfo loginInfo = new LoginInfo();
            try {
                System.currentTimeMillis();
                loginInfo = g.c(j).d();
                System.currentTimeMillis();
            } catch (Exception e) {
                l.d("SkyAuthCenter", e, new Object[0]);
                j.a("SkyAuthCenter_initAccount", e);
            }
            if (loginInfo != null && com.alibaba.sky.util.a.a()) {
                StringBuilder sbB = com.alibaba.sky.auth.user.pojo.a.b("SkyAuthCenter", "AuthInfo begin:=====================", "accessToken: ", new Object[0]);
                sbB.append(loginInfo.accessToken);
                StringBuilder sbB2 = com.alibaba.sky.auth.user.pojo.a.b("SkyAuthCenter", sbB.toString(), "accessTokenTimeOut: ", new Object[0]);
                sbB2.append(loginInfo.accessTokenTimeOut);
                StringBuilder sbB3 = com.alibaba.sky.auth.user.pojo.a.b("SkyAuthCenter", sbB2.toString(), "refreshToken: ", new Object[0]);
                sbB3.append(loginInfo.refreshToken);
                StringBuilder sbB4 = com.alibaba.sky.auth.user.pojo.a.b("SkyAuthCenter", sbB3.toString(), "authorizedTimeLocal: ", new Object[0]);
                sbB4.append(loginInfo.authorizedTimeLocal);
                l.e("SkyAuthCenter", sbB4.toString(), new Object[0]);
                l.e("SkyAuthCenter", "AuthInfo end:=====================", new Object[0]);
                l.e("SkyAuthCenter", "SystemInfo begin:===========================================", new Object[0]);
                long j2 = loginInfo.accessTokenTimeOut;
                StringBuilder sbB5 = com.alibaba.sky.auth.user.pojo.a.b("SkyAuthCenter", "accessToken authorizedTimeLocal: " + loginInfo.authorizedTimeLocal + ", date: " + com.aliexpress.service.utils.e.b(loginInfo.authorizedTimeLocal), "accessToken valid time: Seconds: ", new Object[0]);
                sbB5.append(j2);
                sbB5.append(", Hours: ");
                sbB5.append(j2 / 3600);
                sbB5.append(", Days: ");
                sbB5.append(j2 / 86400);
                l.e("SkyAuthCenter", sbB5.toString(), new Object[0]);
                long j3 = (j2 * 1000) + loginInfo.authorizedTimeLocal;
                StringBuilder sbA = androidx.concurrent.futures.a.a(j3, "accessToken expireTime: ", ", date: ");
                sbA.append(com.aliexpress.service.utils.e.b(j3));
                l.e("SkyAuthCenter", sbA.toString(), new Object[0]);
                long jCurrentTimeMillis = System.currentTimeMillis();
                StringBuilder sbA2 = androidx.concurrent.futures.a.a(jCurrentTimeMillis, "system currentTime: ", ", date: ");
                sbA2.append(com.aliexpress.service.utils.e.b(jCurrentTimeMillis));
                l.e("SkyAuthCenter", sbA2.toString(), new Object[0]);
                l.e("SkyAuthCenter", "SystemInfo end:===========================================", new Object[0]);
                StringBuilder sbB6 = com.alibaba.sky.auth.user.pojo.a.b("SkyAuthCenter", "UserInfo begin:=====================", "loginId: ", new Object[0]);
                sbB6.append(loginInfo.loginId);
                StringBuilder sbB7 = com.alibaba.sky.auth.user.pojo.a.b("SkyAuthCenter", sbB6.toString(), "firstName: ", new Object[0]);
                sbB7.append(loginInfo.firstName);
                StringBuilder sbB8 = com.alibaba.sky.auth.user.pojo.a.b("SkyAuthCenter", sbB7.toString(), "lastName: ", new Object[0]);
                sbB8.append(loginInfo.lastName);
                StringBuilder sbB9 = com.alibaba.sky.auth.user.pojo.a.b("SkyAuthCenter", sbB8.toString(), "email: ", new Object[0]);
                sbB9.append(loginInfo.email);
                StringBuilder sbB10 = com.alibaba.sky.auth.user.pojo.a.b("SkyAuthCenter", sbB9.toString(), "memberSeq: ", new Object[0]);
                sbB10.append(loginInfo.memberSeq);
                StringBuilder sbB11 = com.alibaba.sky.auth.user.pojo.a.b("SkyAuthCenter", sbB10.toString(), "isAdmin: ", new Object[0]);
                sbB11.append(loginInfo.isAdmin);
                StringBuilder sbB12 = com.alibaba.sky.auth.user.pojo.a.b("SkyAuthCenter", sbB11.toString(), "companyId: ", new Object[0]);
                sbB12.append(loginInfo.companyId);
                StringBuilder sbB13 = com.alibaba.sky.auth.user.pojo.a.b("SkyAuthCenter", sbB12.toString(), "adminSeq: ", new Object[0]);
                sbB13.append(loginInfo.adminSeq);
                StringBuilder sbB14 = com.alibaba.sky.auth.user.pojo.a.b("SkyAuthCenter", sbB13.toString(), "gender: ", new Object[0]);
                sbB14.append(loginInfo.gender);
                StringBuilder sbB15 = com.alibaba.sky.auth.user.pojo.a.b("SkyAuthCenter", sbB14.toString(), "portraitUrl: ", new Object[0]);
                sbB15.append(loginInfo.portraitUrl);
                StringBuilder sbB16 = com.alibaba.sky.auth.user.pojo.a.b("SkyAuthCenter", sbB15.toString(), "guestAccount: ", new Object[0]);
                sbB16.append(loginInfo.guestAccount);
                l.e("SkyAuthCenter", sbB16.toString(), new Object[0]);
                l.e("SkyAuthCenter", "UserInfo end:=====================", new Object[0]);
            }
            if (loginInfo == null || (str = loginInfo.accessToken) == null || (str2 = loginInfo.refreshToken) == null) {
                this.b = null;
                this.a = null;
            } else {
                this.b = new AuthInfo(str, loginInfo.accessTokenTimeOut, str2, loginInfo.authorizedTimeLocal);
                this.a = loginInfo;
                String str3 = loginInfo.accessToken;
                if (str3 != null) {
                    com.aidc.immortal.a.b = str3;
                }
                String str4 = loginInfo.accountId;
                if (str4 != null) {
                    com.aidc.immortal.a.c = str4;
                }
                A(loginInfo.aliId, a50.a.d(new StringBuilder(), loginInfo.memberSeq, InitSecurityBridge.BLANK_STRING), loginInfo.loginId);
            }
        }
        this.e.a(this.a);
        this.c = new Handler(Looper.getMainLooper());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-511606565")) {
            iSurgeon2.surgeon$dispatch("-511606565", new Object[]{this});
        } else {
            try {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "293089878")) {
                    iSurgeon3.surgeon$dispatch("293089878", new Object[]{this});
                } else {
                    ?? r0 = com.aidc.immortal.a.a;
                    this.f = "true".equals(r0.getSharedPreferences(r0.getPackageName(), 0).getString("isUseGundamNewApi", "true"));
                }
                OrangeConfig.getInstance().registerListener(new String[]{"ae_sky_gundam_config", "isUseGundamNewApi"}, new ql.c(this), true);
            } catch (Exception e2) {
                HashMap map = new HashMap();
                m.d(e2, map, "reason", "setIsUseGundamNewApiFailed", map);
            }
        }
        this.g = OrangeConfig.getInstance().getConfig("ae_sky_business", "enableRemoveLogoutInfo", "true").equals("true");
    }

    public static void C(String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1430527811")) {
            iSurgeon.surgeon$dispatch("1430527811", new Object[]{str, str2, str3});
            return;
        }
        em.b bVarC = e.b().c();
        if (bVarC != null) {
            HashMap mapA = android.taobao.windvane.jsbridge.c.a("aliId", str, "memberSeq", str2);
            if (str3 != null) {
                mapA.put("__loginId", str3);
            }
            bVarC.c(mapA);
        }
    }

    public static void a(a aVar, SafeAuthLoginInfo safeAuthLoginInfo) {
        String str;
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1615203445")) {
            iSurgeon.surgeon$dispatch("-1615203445", new Object[]{aVar, safeAuthLoginInfo});
            return;
        }
        if (safeAuthLoginInfo == null) {
            return;
        }
        synchronized (aVar) {
            v51.c cVarA = null;
            try {
                try {
                    cVarA = v51.a.a(j, "account");
                    cVarA.put("accessToken", aVar.e.b(safeAuthLoginInfo.accessToken));
                    cVarA.put("accessTokenTimeOut", safeAuthLoginInfo.accessTokenTimeout + InitSecurityBridge.BLANK_STRING);
                    cVarA.put("refreshToken", aVar.e.b(safeAuthLoginInfo.refreshToken));
                    cVarA.put("refreshTokenTimeout", safeAuthLoginInfo.refreshTokenTimeout);
                    cVarA.put("authorizedTimeLocal", safeAuthLoginInfo.authorizedTimeLocal + InitSecurityBridge.BLANK_STRING);
                    cVarA.put("aliId", safeAuthLoginInfo.aliId);
                    cVarA.put("accountId", safeAuthLoginInfo.accountId);
                    if (safeAuthLoginInfo.accountInfo != null) {
                        cVarA.put("memberSeq", safeAuthLoginInfo.accountInfo.memberSeq + InitSecurityBridge.BLANK_STRING);
                        try {
                            cVarA.close();
                        } catch (Exception e) {
                            e = e;
                            l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
                            str = "SkyAuthCenter_saveAuthLoginInfoToDb_finally";
                            j.a(str, e);
                        }
                    } else {
                        cVarA.close();
                    }
                } catch (Throwable th) {
                    if (cVarA != null) {
                        try {
                            cVarA.close();
                        } catch (Exception e2) {
                            l.d(InitSecurityBridge.BLANK_STRING, e2, new Object[0]);
                            j.a("SkyAuthCenter_saveAuthLoginInfoToDb_finally", e2);
                        }
                    }
                    throw th;
                }
            } catch (Exception e3) {
                l.d("SkyAuthCenter", e3, new Object[0]);
                j.a("SkyAuthCenter_saveAuthLoginInfoToDb", e3);
                if (cVarA != null) {
                    try {
                        cVarA.close();
                    } catch (Exception e4) {
                        e = e4;
                        l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
                        str = "SkyAuthCenter_saveAuthLoginInfoToDb_finally";
                        j.a(str, e);
                    }
                }
            }
        }
    }

    public static void b(a aVar, UserInfo userInfo) {
        String str;
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1680785351")) {
            iSurgeon.surgeon$dispatch("1680785351", new Object[]{aVar, userInfo});
            return;
        }
        if (userInfo == null) {
            return;
        }
        synchronized (aVar) {
            v51.c cVarA = null;
            try {
                try {
                    cVarA = v51.a.a(j, "account");
                    cVarA.put("loginId", userInfo.loginId);
                    cVarA.put("firstName", aVar.e.b(userInfo.firstName));
                    cVarA.put("lastName", aVar.e.b(userInfo.lastName));
                    cVarA.put("email", aVar.e.b(userInfo.email));
                    cVarA.put("memberSeq", userInfo.memberSeq + InitSecurityBridge.BLANK_STRING);
                    cVarA.put("isAdmin", userInfo.isAdmin);
                    cVarA.put("companyId", userInfo.companyId + InitSecurityBridge.BLANK_STRING);
                    cVarA.put("adminSeq", userInfo.adminSeq);
                    cVarA.put("gender", userInfo.gender);
                    cVarA.put("portraitUrl", userInfo.portraitUrl);
                    cVarA.put("guestAccount", userInfo.guestAccount + InitSecurityBridge.BLANK_STRING);
                    try {
                        cVarA.close();
                    } catch (Exception e) {
                        e = e;
                        l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
                        str = "SkyAuthCenter_saveUserProfileInfoToDb_finally";
                        j.a(str, e);
                    }
                } catch (Exception e2) {
                    l.d("SkyAuthCenter", e2, new Object[0]);
                    j.a("SkyAuthCenter_saveUserProfileInfoToDb", e2);
                    if (cVarA != null) {
                        try {
                            cVarA.close();
                        } catch (Exception e3) {
                            e = e3;
                            l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
                            str = "SkyAuthCenter_saveUserProfileInfoToDb_finally";
                            j.a(str, e);
                        }
                    }
                }
            } catch (Throwable th) {
                if (cVarA != null) {
                    try {
                        cVarA.close();
                    } catch (Exception e4) {
                        l.d(InitSecurityBridge.BLANK_STRING, e4, new Object[0]);
                        j.a("SkyAuthCenter_saveUserProfileInfoToDb_finally", e4);
                    }
                }
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [android.content.Context, com.aliexpress.app.AEApp] */
    public static void c(a aVar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1603869211")) {
            iSurgeon.surgeon$dispatch("-1603869211", new Object[]{aVar, str});
        } else {
            ?? r4 = com.aidc.immortal.a.a;
            r4.getSharedPreferences(r4.getPackageName(), 0).edit().putString("isUseGundamNewApi", str).apply();
        }
    }

    public static a e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1844775808")) {
            return (a) iSurgeon.surgeon$dispatch("-1844775808", new Object[0]);
        }
        if (i == null) {
            String name = Thread.currentThread().getName();
            int priority = Thread.currentThread().getPriority();
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String str = InitSecurityBridge.BLANK_STRING;
            if (stackTrace != null && stackTrace.length > 0) {
                for (StackTraceElement stackTraceElement : stackTrace) {
                    str = str + "\n" + stackTraceElement;
                }
            }
            String str2 = str;
            long jCurrentTimeMillis = System.currentTimeMillis();
            synchronized (a.class) {
                try {
                    if (i == null) {
                        i = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            String strC = ne.a.c(j);
            l.e("AuthCenter_GetInstance", a50.a.d(com.alibaba.sky.auth.user.pojo.a.b("AuthCenter_GetInstance", "===========================================>>", "SkyAuthCenter getInstance need ", new Object[0]), jCurrentTimeMillis2, "ms"), new Object[0]);
            l.e("AuthCenter_GetInstance", "UtDeviceId: " + strC, new Object[0]);
            l.e("AuthCenter_GetInstance", "Thread: " + name, new Object[0]);
            l.e("AuthCenter_GetInstance", a50.a.d(com.alibaba.sky.auth.user.pojo.a.b("AuthCenter_GetInstance", "Priority: " + priority, "ConsumeTime: ", new Object[0]), jCurrentTimeMillis2, "ms"), new Object[0]);
            l.e("AuthCenter_GetInstance", "Stack: " + str2, new Object[0]);
            l.e("AuthCenter_GetInstance", "<<===========================================", new Object[0]);
            cm.a.a(jCurrentTimeMillis2, strC, name, str2, priority);
        }
        return i;
    }

    public static void k(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1136539784")) {
            iSurgeon.surgeon$dispatch("-1136539784", new Object[]{application});
            return;
        }
        j = application;
        OrangeConfig.getInstance().getConfig("ae_sky_gundam_config", "isUseGundamNewApi", "true");
        OrangeConfig.getInstance().getConfig("ae_sky_credentials", "credentialsManagerOpen", "true");
        OrangeConfig.getInstance().getConfig("ae_sky_credentials", "isPasskeyEnabled", "true");
        OrangeConfig.getInstance().getConfig("ae_sky_business", "enableRemoveLogoutInfo", "true");
        OrangeConfig.getInstance().getConfig("ae_sky_credentials", "isPasskeyButtonShow", "true");
    }

    public final void A(String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1826026200")) {
            iSurgeon.surgeon$dispatch("-1826026200", new Object[]{this, str, str2, str3});
        } else {
            GdmNetConfig.p(com.aidc.immortal.a.a, com.aidc.immortal.a.b, com.aidc.immortal.a.c, str);
            C(str, str2, str3);
        }
    }

    public final void B(String str, String str2, String str3, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-772191572")) {
            iSurgeon.surgeon$dispatch("-772191572", new Object[]{this, str, str2, str3, Boolean.valueOf(z)});
            return;
        }
        if (x.c(this.h)) {
            this.h = "Unknown";
        }
        GdmNetConfig.q(com.aidc.immortal.a.a, com.aidc.immortal.a.b, com.aidc.immortal.a.c, str, z, this.h);
        C(str, str2, str3);
    }

    public final void D(UserInfo userInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1548701653")) {
            iSurgeon.surgeon$dispatch("-1548701653", new Object[]{this, userInfo});
            return;
        }
        synchronized (this) {
            try {
                LoginInfo loginInfo = this.a;
                if (loginInfo != null) {
                    loginInfo.loginId = userInfo.loginId;
                    loginInfo.firstName = userInfo.firstName;
                    loginInfo.lastName = userInfo.lastName;
                    loginInfo.email = userInfo.email;
                    loginInfo.memberSeq = userInfo.memberSeq;
                    loginInfo.isAdmin = userInfo.isAdmin;
                    loginInfo.companyId = userInfo.companyId;
                    loginInfo.adminSeq = userInfo.adminSeq;
                    loginInfo.gender = userInfo.gender;
                    loginInfo.portraitUrl = userInfo.portraitUrl;
                    loginInfo.guestAccount = userInfo.guestAccount;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        String str = userInfo.portraitUrl;
        if (str != null && !str.startsWith("http")) {
            HashMap map = new HashMap();
            map.put(DialogData.ActionBtn.ACTION_URL, userInfo.portraitUrl);
            map.put("where", "getUserProfileInfo");
            em.b bVarC = e.b().c();
            if (bVarC != null) {
                bVarC.a("PORTRAIT", map);
            }
        }
        d61.e.b().b(new c(userInfo));
    }

    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1715880321")) {
            return (String) iSurgeon.surgeon$dispatch("-1715880321", new Object[]{this});
        }
        LoginInfo loginInfo = this.a;
        return loginInfo != null ? loginInfo.accessToken : InitSecurityBridge.BLANK_STRING;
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
    public final String f(AEApp aEApp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "660326032")) {
            return (String) iSurgeon.surgeon$dispatch("660326032", new Object[]{this, aEApp});
        }
        return aEApp != 0 ? com.aidc.immortal.a.a.getSharedPreferences(aEApp.getPackageName(), 0).getString("loginName", InitSecurityBridge.BLANK_STRING) : InitSecurityBridge.BLANK_STRING;
    }

    public final LoginInfo g() throws SkyNeedLoginException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "977554670")) {
            return (LoginInfo) iSurgeon.surgeon$dispatch("977554670", new Object[]{this});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1732265874")) {
        } else if (this.a == null) {
            throw new SkyNeedLoginException("Not logged in, please sign in first.");
        }
        LoginInfo loginInfo = this.a;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1000962849")) {
        } else if (loginInfo.accountId == null) {
            loginInfo.accountId = InitSecurityBridge.BLANK_STRING;
        }
        return this.a;
    }

    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1073864630")) {
            return (String) iSurgeon.surgeon$dispatch("-1073864630", new Object[]{this});
        }
        LoginInfo loginInfo = this.a;
        return loginInfo != null ? loginInfo.refreshToken : InitSecurityBridge.BLANK_STRING;
    }

    public final ReloginConfig i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "265568910") ? (ReloginConfig) iSurgeon.surgeon$dispatch("265568910", new Object[]{this}) : g.c(j).e();
    }

    public final ReloginConfig j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-702954759") ? (ReloginConfig) iSurgeon.surgeon$dispatch("-702954759", new Object[]{this}) : g.c(j).f();
    }

    public final boolean l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "998263728")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("998263728", new Object[]{this})).booleanValue();
        }
        return this.a != null;
    }

    public final void m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2083510378")) {
            iSurgeon.surgeon$dispatch("-2083510378", new Object[]{this});
            return;
        }
        synchronized (this) {
            try {
                LoginInfo loginInfo = this.a;
                if (loginInfo != null) {
                    l.e("SkyAuthCenter", "logout", new Object[0]);
                    this.d.g(loginInfo);
                    n();
                    EventCenter.b().d(EventBean.build(EventType.build("AccountEvent", 102)));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1862422314")) {
            iSurgeon.surgeon$dispatch("-1862422314", new Object[]{this});
            return;
        }
        l.e("SkyAuthCenter", "logoutImpl", new Object[0]);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-614184047")) {
            iSurgeon2.surgeon$dispatch("-614184047", new Object[]{this});
        } else {
            try {
                String strD = d();
                String strH = h();
                String cookie = CookieManager.getInstance().getCookie(".aliexpress.com");
                String strSubstring = InitSecurityBridge.BLANK_STRING;
                if (cookie != null && !InitSecurityBridge.BLANK_STRING.equals(cookie)) {
                    for (String str : cookie.split(";")) {
                        String strTrim = str.trim();
                        if (strTrim.startsWith("xman_t=")) {
                            strSubstring = strTrim.substring(7);
                            break;
                        }
                    }
                }
                d61.e.b().b(new ql.b(this, strD, strH, strSubstring));
            } catch (Exception e) {
                j.a("SkyAuthCenter_RequestLogout_Error", e);
                l.b("SkyAuthCenter", "Error calling member logout request", e, new Object[0]);
            }
        }
        if (this.g) {
            return;
        }
        d61.e.b().b(new w0(this));
    }

    public final void o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1283535216")) {
            iSurgeon.surgeon$dispatch("-1283535216", new Object[]{this});
            return;
        }
        synchronized (this) {
            try {
                LoginInfo loginInfo = this.a;
                if (loginInfo != null) {
                    l.e("SkyAuthCenter", "logoutWhenTokenIsInvalidAndRefreshTokenFailed", new Object[0]);
                    this.d.h();
                    if (loginInfo.guestAccount) {
                        this.d.f();
                    }
                    n();
                    EventCenter.b().d(EventBean.build(EventType.build("AccountEvent", 103)));
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1906295885")) {
                        iSurgeon2.surgeon$dispatch("1906295885", new Object[]{this});
                    } else {
                        IPushService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IPushService.class);
                        if (serviceInstance != null) {
                            serviceInstance.dismissNotificationDialog();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void p() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-280507294")) {
            iSurgeon.surgeon$dispatch("-280507294", new Object[]{this});
            return;
        }
        Runnable mVar = new androidx.appcompat.widget.m(this, 4);
        Handler handler = this.c;
        if (handler != null) {
            handler.post(mVar);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1123830854")) {
            iSurgeon2.surgeon$dispatch("-1123830854", new Object[]{this});
        } else {
            synchronized (this) {
                Exception e = null;
                try {
                    try {
                        e = v51.a.a(j, "account");
                        e.remove("accessToken");
                        e.remove("accessTokenTimeOut");
                        e.remove("refreshToken");
                        e.remove("refreshTokenTimeout");
                        e.remove("authorizedTimeLocal");
                        e.remove("accountId");
                        e.remove("loginId");
                        e.remove("firstName");
                        e.remove("lastName");
                        e.remove("email");
                        e.remove("memberSeq");
                        e.remove("isAdmin");
                        e.remove("companyId");
                        e.remove("adminSeq");
                        e.remove("gender");
                        e.remove("portraitUrl");
                        e.remove("aliId");
                        e.remove("guestAccount");
                        try {
                            e.close();
                        } catch (Exception e2) {
                            e = e2;
                            l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
                            str = "SkyAuthCenter_RemoveUserLoginInfoFromDb_Close_Error";
                            j.a(str, e);
                        }
                    } catch (Exception e3) {
                        l.d("SkyAuthCenter", e3, new Object[0]);
                        j.a("SkyAuthCenter_RemoveUserLoginInfoFromDb_Error", e3);
                        if (e != null) {
                            try {
                                e.close();
                            } catch (Exception e4) {
                                e = e4;
                                l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
                                str = "SkyAuthCenter_RemoveUserLoginInfoFromDb_Close_Error";
                                j.a(str, e);
                            }
                        }
                    }
                } catch (Throwable th) {
                    if (e != null) {
                        try {
                            e.close();
                        } catch (Exception e5) {
                            l.d(InitSecurityBridge.BLANK_STRING, e5, new Object[0]);
                            j.a("SkyAuthCenter_RemoveUserLoginInfoFromDb_Close_Error", e5);
                        }
                    }
                    throw th;
                }
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.aliexpress.service.utils.d.a();
        l.e("d", a50.a.d(new StringBuilder("clearAliexpressCookies success need "), System.currentTimeMillis() - jCurrentTimeMillis, "ms"), new Object[0]);
    }

    public final void q(SafeAuthLoginInfo safeAuthLoginInfo) {
        String str;
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1336151012")) {
            iSurgeon.surgeon$dispatch("1336151012", new Object[]{this, safeAuthLoginInfo});
            return;
        }
        if (safeAuthLoginInfo != null) {
            synchronized (this) {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    safeAuthLoginInfo.authorizedTimeLocal = jCurrentTimeMillis;
                    safeAuthLoginInfo.authorizedDate = com.aliexpress.service.utils.e.b(jCurrentTimeMillis);
                    AuthInfo authInfo = new AuthInfo(safeAuthLoginInfo.accessToken, safeAuthLoginInfo.accessTokenTimeout, safeAuthLoginInfo.refreshToken, safeAuthLoginInfo.authorizedTimeLocal);
                    authInfo.setAliId(safeAuthLoginInfo.aliId);
                    authInfo.setAccountId(safeAuthLoginInfo.accountId);
                    this.b = authInfo;
                    com.aidc.immortal.a.b = safeAuthLoginInfo.accessToken;
                    com.aidc.immortal.a.c = safeAuthLoginInfo.accountId;
                    if (safeAuthLoginInfo.accountInfo != null) {
                        str = safeAuthLoginInfo.accountInfo.memberSeq + InitSecurityBridge.BLANK_STRING;
                    } else {
                        str = InitSecurityBridge.BLANK_STRING;
                    }
                    if (safeAuthLoginInfo.accountInfo != null) {
                        str2 = safeAuthLoginInfo.accountInfo.loginId + InitSecurityBridge.BLANK_STRING;
                    } else {
                        str2 = InitSecurityBridge.BLANK_STRING;
                    }
                    if (this.f) {
                        B(safeAuthLoginInfo.aliId, str, str2, safeAuthLoginInfo.isRegister);
                    } else {
                        A(safeAuthLoginInfo.aliId, str, str2);
                    }
                    d61.e.b().b(new C0188a(safeAuthLoginInfo));
                } catch (Throwable th) {
                    throw th;
                }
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
    public final void r(AEApp aEApp, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "892227593")) {
            iSurgeon.surgeon$dispatch("892227593", new Object[]{this, aEApp, str});
        } else {
            if (aEApp == 0 || TextUtils.isEmpty(str)) {
                return;
            }
            com.aidc.immortal.a.a.getSharedPreferences(aEApp.getPackageName(), 0).edit().putString("loginName", str).apply();
        }
    }

    public final void s(Context context, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1966796597")) {
            iSurgeon.surgeon$dispatch("-1966796597", new Object[]{this, context, str});
        } else {
            if (context == null || TextUtils.isEmpty(str)) {
                return;
            }
            com.aidc.immortal.a.a.getSharedPreferences(context.getPackageName(), 0).edit().putString("loginName", str).apply();
        }
    }

    public final void t(RefreshTokenInfo refreshTokenInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "767862270")) {
            ((Boolean) iSurgeon.surgeon$dispatch("767862270", new Object[]{this, refreshTokenInfo})).getClass();
            return;
        }
        synchronized (this) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            refreshTokenInfo.authorizedTimeLocal = jCurrentTimeMillis;
            refreshTokenInfo.authorizedDate = com.aliexpress.service.utils.e.b(jCurrentTimeMillis);
            if (u(refreshTokenInfo)) {
                com.aidc.immortal.a.b = refreshTokenInfo.accessToken;
                this.b = new AuthInfo(refreshTokenInfo.accessToken, refreshTokenInfo.accessTokenTimeOut, refreshTokenInfo.refreshToken, refreshTokenInfo.authorizedTimeLocal);
                LoginInfo loginInfo = this.a;
                if (loginInfo != null) {
                    loginInfo.accessToken = refreshTokenInfo.accessToken;
                    loginInfo.accessTokenTimeOut = refreshTokenInfo.accessTokenTimeOut;
                    loginInfo.refreshToken = refreshTokenInfo.refreshToken;
                    loginInfo.authorizedTimeLocal = refreshTokenInfo.authorizedTimeLocal;
                    loginInfo.aliId = refreshTokenInfo.aliId;
                    com.aidc.immortal.a.c = refreshTokenInfo.memberSeq;
                }
                try {
                    A(refreshTokenInfo.aliId, refreshTokenInfo.memberSeq, loginInfo.loginId);
                } catch (Exception e) {
                    j.a("SkyAuthCenter_saveRefreshTokenInfoSync_error", e);
                }
            }
        }
    }

    public final boolean u(RefreshTokenInfo refreshTokenInfo) {
        boolean zBooleanValue;
        boolean z = true;
        am.d dVar = this.e;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1141756740")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1141756740", new Object[]{this, refreshTokenInfo})).booleanValue();
        }
        try {
            l.e("SkyAuthCenter", "saveRefreshTokenInfoToDb begin", new Object[0]);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1198072171")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1198072171", new Object[]{this, refreshTokenInfo})).booleanValue();
            } else {
                zBooleanValue = com.alibaba.sky.util.e.a(refreshTokenInfo.accessToken) && com.alibaba.sky.util.e.a(refreshTokenInfo.refreshToken) && refreshTokenInfo.accessTokenTimeOut > 0;
            }
            if (zBooleanValue) {
                l.e("SkyAuthCenter", "saveRefreshTokenInfoToDb success, refreshTokenInfo: " + refreshTokenInfo, new Object[0]);
                long j2 = refreshTokenInfo.accessTokenTimeOut;
                l.e("SkyAuthCenter", "saveRefreshTokenInfoToDb success, accessToken valid time: Seconds: " + j2 + ", Hours: " + (j2 / 3600) + ", Days: " + (j2 / 86400), new Object[0]);
                v51.c cVarA = null;
                try {
                    cVarA = v51.a.a(j, "account");
                    cVarA.put("accessToken", dVar.b(refreshTokenInfo.accessToken));
                    cVarA.put("accessTokenTimeOut", refreshTokenInfo.accessTokenTimeOut + InitSecurityBridge.BLANK_STRING);
                    cVarA.put("refreshToken", dVar.b(refreshTokenInfo.refreshToken));
                    cVarA.put("authorizedTimeLocal", refreshTokenInfo.authorizedTimeLocal + InitSecurityBridge.BLANK_STRING);
                    cVarA.put("aliId", refreshTokenInfo.aliId);
                    try {
                        cVarA.close();
                    } catch (Exception e) {
                        l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
                        j.a("SkyAuthCenter_SaveRefreshTokenInfoToDb_Close_Error", e);
                    }
                } catch (Throwable th) {
                    if (cVarA != null) {
                        try {
                            cVarA.close();
                        } catch (Exception e2) {
                            l.d(InitSecurityBridge.BLANK_STRING, e2, new Object[0]);
                            j.a("SkyAuthCenter_SaveRefreshTokenInfoToDb_Close_Error", e2);
                        }
                    }
                    throw th;
                }
            } else {
                z = false;
            }
            try {
                l.e("SkyAuthCenter", "saveRefreshTokenInfoToDb end", new Object[0]);
            } catch (Exception e3) {
                e = e3;
                l.d("SkyAuthCenter", e, new Object[0]);
                j.a("SkyAuthCenter_SaveRefreshTokenInfoToDb_Error", e);
            }
        } catch (Exception e4) {
            e = e4;
            z = false;
        }
        return z;
    }

    public final void v(ReloginConfig reloginConfig) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-674024027")) {
            iSurgeon.surgeon$dispatch("-674024027", new Object[]{this, reloginConfig});
        } else {
            g.c(j).l(reloginConfig);
        }
    }

    public final void w(SnsAuthInfo snsAuthInfo, SnsLoginInfo snsLoginInfo) {
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1120478545")) {
            iSurgeon.surgeon$dispatch("-1120478545", new Object[]{this, snsAuthInfo, snsLoginInfo});
            return;
        }
        if (snsLoginInfo.authInfo == null || snsLoginInfo.userInfo == null) {
            return;
        }
        synchronized (this) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                SnsLoginInfo.AuthInfo authInfo = snsLoginInfo.authInfo;
                authInfo.authorizedTimeLocal = jCurrentTimeMillis;
                AuthInfo authInfo2 = new AuthInfo(authInfo.accessToken, authInfo.accessTokenTimeOut, authInfo.refreshToken, jCurrentTimeMillis);
                authInfo2.accountId = String.valueOf(snsLoginInfo.userInfo.memberSeq);
                this.b = authInfo2;
                LoginInfo loginInfo = new LoginInfo();
                SnsLoginInfo.AuthInfo authInfo3 = snsLoginInfo.authInfo;
                loginInfo.accessToken = authInfo3.accessToken;
                loginInfo.accessTokenTimeOut = authInfo3.accessTokenTimeOut;
                loginInfo.refreshToken = authInfo3.refreshToken;
                loginInfo.authorizedTimeLocal = authInfo3.authorizedTimeLocal;
                SnsLoginInfo.UserInfo userInfo = snsLoginInfo.userInfo;
                loginInfo.aliId = userInfo.aliId;
                loginInfo.loginId = userInfo.loginId;
                loginInfo.firstName = userInfo.firstName;
                loginInfo.lastName = userInfo.lastName;
                loginInfo.email = userInfo.email;
                long j2 = userInfo.memberSeq;
                loginInfo.memberSeq = j2;
                loginInfo.isAdmin = userInfo.isAdmin;
                loginInfo.companyId = userInfo.companyId;
                loginInfo.adminSeq = userInfo.adminSeq;
                loginInfo.portraitUrl = userInfo.portraitUrl;
                loginInfo.gender = userInfo.gender;
                loginInfo.guestAccount = userInfo.guestAccount;
                loginInfo.accountId = String.valueOf(j2);
                this.a = loginInfo;
                com.aidc.immortal.a.b = snsLoginInfo.authInfo.accessToken;
                com.aidc.immortal.a.c = authInfo2.accountId;
                if (this.f) {
                    String str = loginInfo.aliId;
                    String str2 = loginInfo.memberSeq + InitSecurityBridge.BLANK_STRING;
                    String str3 = loginInfo.loginId;
                    if (!snsLoginInfo.newRegister && !snsLoginInfo.newSnsRegister) {
                        z = false;
                    }
                    B(str, str2, str3, z);
                } else {
                    A(loginInfo.aliId, loginInfo.memberSeq + InitSecurityBridge.BLANK_STRING, loginInfo.loginId);
                }
                x(snsLoginInfo);
                ReloginConfig reloginConfig = new ReloginConfig();
                reloginConfig.snsType = snsAuthInfo.from;
                SnsLoginInfo.UserInfo userInfo2 = snsLoginInfo.userInfo;
                reloginConfig.firstName = userInfo2.firstName;
                reloginConfig.portraitUrl = userInfo2.portraitUrl;
                reloginConfig.loginType = 3;
                reloginConfig.accountName = userInfo2.email;
                reloginConfig.userId = userInfo2.memberSeq;
                v(reloginConfig);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void x(SnsLoginInfo snsLoginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "115831648")) {
            iSurgeon.surgeon$dispatch("115831648", new Object[]{this, snsLoginInfo});
            return;
        }
        v51.c cVarA = null;
        try {
            cVarA = v51.a.a(j, "account");
            SnsLoginInfo.AuthInfo authInfo = snsLoginInfo.authInfo;
            am.d dVar = this.e;
            if (authInfo != null) {
                cVarA.put("accessToken", dVar.b(authInfo.accessToken));
                cVarA.put("accessTokenTimeOut", snsLoginInfo.authInfo.accessTokenTimeOut + InitSecurityBridge.BLANK_STRING);
                cVarA.put("authorizedTimeLocal", snsLoginInfo.authInfo.authorizedTimeLocal + InitSecurityBridge.BLANK_STRING);
                cVarA.put("refreshToken", dVar.b(snsLoginInfo.authInfo.refreshToken));
                cVarA.put("refreshToken", dVar.b(snsLoginInfo.authInfo.refreshToken));
            }
            SnsLoginInfo.UserInfo userInfo = snsLoginInfo.userInfo;
            if (userInfo != null) {
                cVarA.put("aliId", userInfo.aliId);
                cVarA.put("loginId", snsLoginInfo.userInfo.loginId);
                cVarA.put("firstName", dVar.b(snsLoginInfo.userInfo.firstName));
                cVarA.put("lastName", dVar.b(snsLoginInfo.userInfo.lastName));
                cVarA.put("email", dVar.b(snsLoginInfo.userInfo.email));
                cVarA.put("memberSeq", snsLoginInfo.userInfo.memberSeq + InitSecurityBridge.BLANK_STRING);
                cVarA.put("isAdmin", snsLoginInfo.userInfo.isAdmin);
                cVarA.put("companyId", snsLoginInfo.userInfo.companyId + InitSecurityBridge.BLANK_STRING);
                cVarA.put("adminSeq", snsLoginInfo.userInfo.adminSeq);
                cVarA.put("portraitUrl", snsLoginInfo.userInfo.portraitUrl);
                cVarA.put("gender", snsLoginInfo.userInfo.gender);
                cVarA.put("guestAccount", snsLoginInfo.userInfo.guestAccount + InitSecurityBridge.BLANK_STRING);
                cVarA.put("accountId", String.valueOf(snsLoginInfo.userInfo.memberSeq));
            }
            if (cVarA != null) {
                try {
                } catch (Exception e) {
                    e = e;
                    l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
                    j.a("SkyAuthCenter_SaveSnsLoginInfoToDb_Close_Error", e);
                }
            }
        } catch (Exception e2) {
            l.d("SkyAuthCenter", e2, new Object[0]);
            j.a("SkyAuthCenter_SaveSnsLoginInfoToDb_Error", e2);
            if (cVarA != null) {
                try {
                } catch (Exception e3) {
                    e = e3;
                    l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
                    j.a("SkyAuthCenter_SaveSnsLoginInfoToDb_Close_Error", e);
                }
            }
        } finally {
            if (cVarA != null) {
                try {
                    cVarA.close();
                } catch (Exception e4) {
                    l.d(InitSecurityBridge.BLANK_STRING, e4, new Object[0]);
                    j.a("SkyAuthCenter_SaveSnsLoginInfoToDb_Close_Error", e4);
                }
            }
        }
    }

    public final void y(UserInfo userInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1863786465")) {
            iSurgeon.surgeon$dispatch("-1863786465", new Object[]{this, userInfo});
            return;
        }
        if (userInfo != null) {
            synchronized (this) {
                try {
                    LoginInfo loginInfo = new LoginInfo();
                    AuthInfo authInfo = this.b;
                    if (authInfo != null) {
                        loginInfo.accessToken = authInfo.getAccessToken();
                        loginInfo.accessTokenTimeOut = authInfo.getAccessTokenTimeout();
                        loginInfo.refreshToken = authInfo.getRefreshToken();
                        loginInfo.authorizedTimeLocal = authInfo.getAuthorizedTimeLocal();
                        loginInfo.aliId = authInfo.getAliId();
                        loginInfo.accountId = authInfo.getAccountId();
                        com.aidc.immortal.a.c = authInfo.getAccountId();
                    }
                    loginInfo.loginId = userInfo.loginId;
                    loginInfo.firstName = userInfo.firstName;
                    loginInfo.lastName = userInfo.lastName;
                    loginInfo.email = userInfo.email;
                    loginInfo.memberSeq = userInfo.memberSeq;
                    loginInfo.isAdmin = userInfo.isAdmin;
                    loginInfo.companyId = userInfo.companyId;
                    loginInfo.adminSeq = userInfo.adminSeq;
                    loginInfo.gender = userInfo.gender;
                    loginInfo.portraitUrl = userInfo.portraitUrl;
                    loginInfo.guestAccount = userInfo.guestAccount;
                    this.a = loginInfo;
                    com.aidc.immortal.a.b = loginInfo.accessToken;
                    A(loginInfo.aliId, loginInfo.memberSeq + InitSecurityBridge.BLANK_STRING, loginInfo.loginId);
                    d61.e.b().b(new b(userInfo));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void z(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "221721508")) {
            iSurgeon.surgeon$dispatch("221721508", new Object[]{this, str});
        } else {
            this.h = str;
        }
    }
}
