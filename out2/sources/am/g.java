package am;

import android.app.Application;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.auth.user.pojo.ReloginConfig;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
import dm.h;
import dm.j;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static g e;
    public static final Object f = new Object();
    public static Application g;
    public HashMap<String, String> a;
    public LoginInfo b;
    public ReloginConfig c;
    public boolean d;

    /* JADX WARN: Type inference failed for: r4v2, types: [android.content.Context, com.aliexpress.app.AEApp] */
    public static void a(g gVar) {
        ReloginConfig reloginConfig = gVar.c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1704473512")) {
            iSurgeon.surgeon$dispatch("1704473512", new Object[]{gVar, reloginConfig});
        } else {
            v51.c cVarA = null;
            try {
                try {
                    cVarA = v51.a.a(g, "relogin");
                    cVarA.put("relogin_loginType", String.valueOf(reloginConfig.loginType));
                    cVarA.put("relogin_firstName", h.i(g, reloginConfig.firstName));
                    cVarA.put("relogin_accountName", h.i(g, reloginConfig.accountName));
                    cVarA.put("relogin_portraitUrl", reloginConfig.portraitUrl);
                    cVarA.put("relogin_countryNum", reloginConfig.countryNum);
                    cVarA.put("relogin_snsType", reloginConfig.snsType);
                    cVarA.put("relogin_userId", String.valueOf(reloginConfig.userId));
                    if (!TextUtils.isEmpty(reloginConfig.mobileNum)) {
                        cVarA.put("relogin_mobileNum", h.i(g, reloginConfig.mobileNum));
                    }
                    if (!TextUtils.isEmpty(reloginConfig.email)) {
                        cVarA.put("relogin_email", h.i(g, reloginConfig.mobileNum));
                    }
                    if (!TextUtils.isEmpty(reloginConfig.lastName)) {
                        cVarA.put("relogin_lastName", reloginConfig.lastName);
                    }
                    try {
                        cVarA.close();
                    } catch (Exception e2) {
                        j.a("saveReloginConfigToDB_finally", e2);
                        l.d(InitSecurityBridge.BLANK_STRING, e2, new Object[0]);
                    }
                } catch (Exception e3) {
                    j.a("saveReloginConfigToDB", e3);
                    l.d("UserCacheManager", e3, new Object[0]);
                    if (cVarA != null) {
                        try {
                            cVarA.close();
                        } catch (Exception e4) {
                            j.a("saveReloginConfigToDB_finally", e4);
                            l.d(InitSecurityBridge.BLANK_STRING, e4, new Object[0]);
                        }
                    }
                }
            } catch (Throwable th) {
                if (cVarA != null) {
                    try {
                        cVarA.close();
                    } catch (Exception e5) {
                        j.a("saveReloginConfigToDB_finally", e5);
                        l.d(InitSecurityBridge.BLANK_STRING, e5, new Object[0]);
                    }
                }
                throw th;
            }
        }
        ReloginConfig reloginConfig2 = gVar.c;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1845098583")) {
            iSurgeon2.surgeon$dispatch("-1845098583", new Object[]{gVar, reloginConfig2});
        } else {
            String jSONString = JSON.toJSONString(reloginConfig2);
            ?? r4 = com.aidc.immortal.a.a;
            r4.getSharedPreferences(r4.getPackageName(), 0).edit().putString("sky_user_relogin_config", jSONString).apply();
        }
        ReloginConfig reloginConfig3 = gVar.c;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1088631022")) {
            iSurgeon3.surgeon$dispatch("-1088631022", new Object[]{gVar, reloginConfig3});
            return;
        }
        try {
            if (x.f(reloginConfig3.mobileNum)) {
                ql.a.e().r(com.aidc.immortal.a.a, reloginConfig3.mobileNum);
            } else if (x.f(reloginConfig3.email)) {
                ql.a.e().r(com.aidc.immortal.a.a, reloginConfig3.email);
            }
        } catch (Exception e6) {
            j.a("saveReloginLastLoginInfo", e6);
        }
    }

    public static g c(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1488648876")) {
            return (g) iSurgeon.surgeon$dispatch("-1488648876", new Object[]{application});
        }
        if (e == null) {
            synchronized (g.class) {
                try {
                    if (e == null) {
                        g gVar = new g();
                        gVar.a = null;
                        gVar.b = null;
                        gVar.c = null;
                        gVar.d = false;
                        g = application;
                        gVar.h();
                        e = gVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return e;
    }

    public static void g(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1515812428")) {
            iSurgeon.surgeon$dispatch("-1515812428", new Object[]{application});
            return;
        }
        g = application;
        Thread thread = new Thread(new f(application));
        thread.setName("thread_ucm");
        thread.setPriority(10);
        thread.start();
    }

    public final LoginInfo b(HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-147033899")) {
            return (LoginInfo) iSurgeon.surgeon$dispatch("-147033899", new Object[]{this, map});
        }
        LoginInfo loginInfo = null;
        if (map != null) {
            try {
                LoginInfo loginInfo2 = new LoginInfo();
                try {
                    loginInfo2.accessToken = h.h(g, map.get("accessToken"));
                    String str = map.get("accessTokenTimeOut");
                    if (str != null) {
                        loginInfo2.accessTokenTimeOut = Long.parseLong(str);
                    }
                    loginInfo2.refreshToken = h.h(g, map.get("refreshToken"));
                    String str2 = map.get("authorizedTimeLocal");
                    if (str2 != null) {
                        loginInfo2.authorizedTimeLocal = Long.parseLong(str2);
                    }
                    loginInfo2.loginId = map.get("loginId");
                    loginInfo2.firstName = h.h(g, map.get("firstName"));
                    loginInfo2.lastName = h.h(g, map.get("lastName"));
                    loginInfo2.email = h.h(g, map.get("email"));
                    String str3 = map.get("memberSeq");
                    if (str3 != null) {
                        loginInfo2.memberSeq = Long.parseLong(str3);
                    }
                    loginInfo2.isAdmin = map.get("isAdmin");
                    String str4 = map.get("companyId");
                    if (str4 != null) {
                        loginInfo2.companyId = Long.parseLong(str4);
                    }
                    loginInfo2.adminSeq = map.get("adminSeq");
                    loginInfo2.gender = map.get("gender");
                    loginInfo2.portraitUrl = map.get("portraitUrl");
                    loginInfo2.aliId = map.get("aliId");
                    String str5 = map.get("accountId");
                    loginInfo2.accountId = str5;
                    if (TextUtils.isEmpty(str5) && str3 != null) {
                        loginInfo2.accountId = str3;
                    }
                    String str6 = map.get("guestAccount");
                    if (str6 != null) {
                        loginInfo2.guestAccount = Boolean.valueOf(str6).booleanValue();
                        return loginInfo2;
                    }
                    loginInfo2.guestAccount = false;
                    return loginInfo2;
                } catch (Exception e2) {
                    e = e2;
                    loginInfo = loginInfo2;
                    j.a("buildLoginInfo", e);
                    l.d("UserCacheManager", e, new Object[0]);
                    return loginInfo;
                }
            } catch (Exception e3) {
                e = e3;
            }
        }
        return loginInfo;
    }

    public final LoginInfo d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1688959018")) {
            return (LoginInfo) iSurgeon.surgeon$dispatch("1688959018", new Object[]{this});
        }
        return this.d ? this.b : h();
    }

    public final ReloginConfig e() throws Throwable {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "569012682")) {
            return (ReloginConfig) iSurgeon.surgeon$dispatch("569012682", new Object[]{this});
        }
        ReloginConfig reloginConfig = this.c;
        if (reloginConfig != null) {
            return reloginConfig;
        }
        ReloginConfig reloginConfigJ = j();
        if (reloginConfigJ != null) {
            synchronized (f) {
                this.c = reloginConfigJ;
            }
        } else {
            ReloginConfig reloginConfigK = k();
            synchronized (f) {
                this.c = reloginConfigK;
            }
        }
        return this.c;
    }

    public final ReloginConfig f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "992982077") ? (ReloginConfig) iSurgeon.surgeon$dispatch("992982077", new Object[]{this}) : this.c;
    }

    public final LoginInfo h() {
        LoginInfo loginInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "98574040")) {
            return (LoginInfo) iSurgeon.surgeon$dispatch("98574040", new Object[]{this});
        }
        System.currentTimeMillis();
        if (this.d) {
            loginInfo = this.b;
        } else {
            synchronized (f) {
                try {
                    if (this.d) {
                        loginInfo = this.b;
                    } else {
                        LoginInfo loginInfoI = i();
                        ReloginConfig reloginConfigJ = j();
                        if (reloginConfigJ == null) {
                            reloginConfigJ = k();
                        }
                        this.c = reloginConfigJ;
                        this.d = true;
                        loginInfo = loginInfoI;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        System.currentTimeMillis();
        return loginInfo;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0092 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final LoginInfo i() throws Throwable {
        v51.c cVarA;
        Throwable th;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "766371642")) {
            return (LoginInfo) iSurgeon.surgeon$dispatch("766371642", new Object[]{this});
        }
        LoginInfo loginInfo = null;
        try {
            cVarA = v51.a.a(g, "account");
            try {
                try {
                    ArrayList<v51.b> arrayListA = cVarA.a();
                    if (arrayListA != null) {
                        this.a = new HashMap<>();
                        for (v51.b bVar : arrayListA) {
                            this.a.put(bVar.b, bVar.c);
                        }
                        LoginInfo loginInfoB = b(this.a);
                        this.b = loginInfoB;
                        loginInfo = loginInfoB;
                    }
                    try {
                        cVarA.close();
                    } catch (Exception e2) {
                        j.a("loadLoginInfoToMemFromDb_finally", e2);
                        l.d(InitSecurityBridge.BLANK_STRING, e2, new Object[0]);
                    }
                } catch (Exception e3) {
                    e = e3;
                    j.a("loadLoginInfoToMemFromDb", e);
                    l.d("UserCacheManager", e, new Object[0]);
                    if (cVarA != null) {
                        try {
                            cVarA.close();
                        } catch (Exception e4) {
                            j.a("loadLoginInfoToMemFromDb_finally", e4);
                            l.d(InitSecurityBridge.BLANK_STRING, e4, new Object[0]);
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (cVarA != null) {
                    try {
                        cVarA.close();
                    } catch (Exception e5) {
                        j.a("loadLoginInfoToMemFromDb_finally", e5);
                        l.d(InitSecurityBridge.BLANK_STRING, e5, new Object[0]);
                    }
                }
                throw th;
            }
        } catch (Exception e6) {
            e = e6;
            cVarA = null;
        } catch (Throwable th3) {
            cVarA = null;
            th = th3;
            if (cVarA != null) {
                cVarA.close();
            }
            throw th;
        }
        return loginInfo;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x01a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00c8  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final ReloginConfig j() throws Throwable {
        v51.c cVarA;
        ReloginConfig reloginConfig;
        int i;
        byte b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-663554176")) {
            return (ReloginConfig) iSurgeon.surgeon$dispatch("-663554176", new Object[]{this});
        }
        v51.c cVar = null;
        try {
            cVarA = v51.a.a(g, "relogin");
            try {
                try {
                    ArrayList<v51.b> arrayListA = cVarA.a();
                    if (arrayListA != null) {
                        reloginConfig = new ReloginConfig();
                        try {
                            for (v51.b bVar : arrayListA) {
                                String str = bVar.b;
                                if (str != null) {
                                    switch (str.hashCode()) {
                                        case -2110796071:
                                            if (str.equals("relogin_countryNum")) {
                                                b = 4;
                                            } else {
                                                b = -1;
                                            }
                                            break;
                                        case -1980642958:
                                            if (str.equals("relogin_firstName")) {
                                                b = 1;
                                            } else {
                                                b = -1;
                                            }
                                            break;
                                        case -1586311373:
                                            if (str.equals("relogin_email")) {
                                                b = 7;
                                            } else {
                                                b = -1;
                                            }
                                            break;
                                        case -1489164389:
                                            if (str.equals("relogin_mobileNum")) {
                                                b = 6;
                                            } else {
                                                b = -1;
                                            }
                                            break;
                                        case -1467277937:
                                            if (str.equals("relogin_userId")) {
                                                b = 9;
                                            } else {
                                                b = -1;
                                            }
                                            break;
                                        case -147046743:
                                            if (str.equals("relogin_snsType")) {
                                                b = 5;
                                            } else {
                                                b = -1;
                                            }
                                            break;
                                        case 462222938:
                                            if (str.equals("relogin_loginType")) {
                                                b = 0;
                                            } else {
                                                b = -1;
                                            }
                                            break;
                                        case 1332531375:
                                            if (str.equals("relogin_accountName")) {
                                                b = 2;
                                            } else {
                                                b = -1;
                                            }
                                            break;
                                        case 1797359434:
                                            if (str.equals("relogin_lastName")) {
                                                b = 8;
                                            } else {
                                                b = -1;
                                            }
                                            break;
                                        case 2118213163:
                                            if (str.equals("relogin_portraitUrl")) {
                                                b = 3;
                                            } else {
                                                b = -1;
                                            }
                                            break;
                                        default:
                                            b = -1;
                                            break;
                                    }
                                    String str2 = bVar.c;
                                    switch (b) {
                                        case 0:
                                            if (!TextUtils.isEmpty(str2)) {
                                                reloginConfig.loginType = Integer.valueOf(str2).intValue();
                                            }
                                            break;
                                        case 1:
                                            if (!TextUtils.isEmpty(str2)) {
                                                reloginConfig.firstName = h.h(g, str2);
                                            }
                                            break;
                                        case 2:
                                            if (!TextUtils.isEmpty(str2)) {
                                                reloginConfig.accountName = h.h(g, str2);
                                            }
                                            break;
                                        case 3:
                                            if (!TextUtils.isEmpty(str2)) {
                                                reloginConfig.portraitUrl = str2;
                                            }
                                            break;
                                        case 4:
                                            if (!TextUtils.isEmpty(str2)) {
                                                reloginConfig.countryNum = str2;
                                            }
                                            break;
                                        case 5:
                                            if (!TextUtils.isEmpty(str2)) {
                                                reloginConfig.snsType = str2;
                                            }
                                            break;
                                        case 6:
                                            if (!TextUtils.isEmpty(str2)) {
                                                reloginConfig.mobileNum = h.h(g, str2);
                                            }
                                            break;
                                        case 7:
                                            if (!TextUtils.isEmpty(str2)) {
                                                reloginConfig.email = h.h(g, str2);
                                            }
                                            break;
                                        case 8:
                                            if (!TextUtils.isEmpty(str2)) {
                                                reloginConfig.lastName = str2;
                                            }
                                            break;
                                        case 9:
                                            if (TextUtils.isEmpty(str2)) {
                                                reloginConfig.userId = -1L;
                                            } else {
                                                reloginConfig.userId = Long.parseLong(str2);
                                            }
                                            break;
                                    }
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                            j.a("loadReloginConfigFromDB", e);
                            l.b("UserCacheManager", "on Parse Relogin Config: ", e, new Object[0]);
                            if (cVarA != null) {
                                try {
                                    cVarA.close();
                                } catch (Exception e3) {
                                    j.a("loadReloginConfig", e3);
                                    l.d(InitSecurityBridge.BLANK_STRING, e3, new Object[0]);
                                }
                            }
                        }
                    } else {
                        reloginConfig = null;
                    }
                    try {
                        cVarA.close();
                    } catch (Exception e4) {
                        j.a("loadReloginConfig", e4);
                        l.d(InitSecurityBridge.BLANK_STRING, e4, new Object[0]);
                    }
                } catch (Exception e5) {
                    e = e5;
                    reloginConfig = null;
                }
            } catch (Throwable th) {
                th = th;
                cVar = cVarA;
                if (cVar != null) {
                    try {
                        cVar.close();
                    } catch (Exception e6) {
                        j.a("loadReloginConfig", e6);
                        l.d(InitSecurityBridge.BLANK_STRING, e6, new Object[0]);
                    }
                }
                throw th;
            }
        } catch (Exception e7) {
            e = e7;
            cVarA = null;
            reloginConfig = null;
        } catch (Throwable th2) {
            th = th2;
            if (cVar != null) {
                cVar.close();
            }
            throw th;
        }
        if (reloginConfig == null || (i = reloginConfig.loginType) > 3 || i < 0) {
            return null;
        }
        return reloginConfig;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [android.content.Context, com.aliexpress.app.AEApp] */
    public final ReloginConfig k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-85319841")) {
            return (ReloginConfig) iSurgeon.surgeon$dispatch("-85319841", new Object[]{this});
        }
        try {
            ?? r1 = com.aidc.immortal.a.a;
            String string = r1.getSharedPreferences(r1.getPackageName(), 0).getString("sky_user_relogin_config", InitSecurityBridge.BLANK_STRING);
            if (x.c(string)) {
                return null;
            }
            return (ReloginConfig) JSON.parseObject(string, ReloginConfig.class);
        } catch (Exception e2) {
            j.a("loadReloginConfigFromSP", e2);
            return null;
        }
    }

    public final void l(ReloginConfig reloginConfig) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1122335263")) {
            iSurgeon.surgeon$dispatch("-1122335263", new Object[]{this, reloginConfig});
            return;
        }
        synchronized (this) {
            this.c = reloginConfig;
        }
        d61.e.b().b(new d61.f.a() { // from class: am.e
            public final Object run(d61.f.b bVar) {
                g.a(this.a);
                return null;
            }
        });
    }
}
