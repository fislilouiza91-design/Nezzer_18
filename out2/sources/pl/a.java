package pl;

import am.g;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.auth.user.pojo.PhoneCheckVerificationCodeInputParams;
import com.alibaba.sky.auth.user.pojo.PhoneLoginInputParams;
import com.alibaba.sky.auth.user.pojo.PhoneRegisterInputParams;
import com.alibaba.sky.auth.user.pojo.PhoneRegisterParamsCheckInputParams;
import com.alibaba.sky.auth.user.pojo.ReloginConfig;
import com.alibaba.sky.auth.user.pojo.inputparams.SMSCodeRequestParam;
import com.alibaba.sky.auth.user.pojo.inputparams.SMSCodeVerificationParam;
import com.alibaba.sky.exception.SkyAuthInitializedError;
import com.alibaba.sky.exception.SkyNeedLoginException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.sky.user.ui.fragments.SkySnsEmailExistLoginFragmentV2;
import com.aliexpress.sky.user.ui.newloginandregister.view.ForgetPasswordV2Fragment;
import com.aliexpress.sky.user.ui.newloginandregister.view.b0;
import com.aliexpress.sky.user.ui.newloginandregister.view.g1;
import com.aliexpress.sky.user.ui.newloginandregister.view.h0;
import com.aliexpress.sky.user.ui.newloginandregister.view.i1;
import com.aliexpress.sky.user.ui.newloginandregister.view.u;
import com.aliexpress.sky.user.util.DefaultSnsContextProvider;
import java.util.HashMap;
import k61.h;
import ql.d;
import ql.e;
import s61.w;
import zl.b;
import zl.c;
import zl.f;
import zl.k;
import zl.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static a a;
    public static boolean b;
    public static final Object c = new Object();

    public static a h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-64435763")) {
            return (a) iSurgeon.surgeon$dispatch("-64435763", new Object[0]);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "538297883")) {
            iSurgeon2.surgeon$dispatch("538297883", new Object[0]);
        } else if (!b) {
            throw new SkyAuthInitializedError("You must invoke initialize() first");
        }
        if (a == null) {
            synchronized (a.class) {
                try {
                    if (a == null) {
                        a = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public static void n(Application application, h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1380225461")) {
            iSurgeon.surgeon$dispatch("-1380225461", new Object[]{application, hVar});
            return;
        }
        if (b) {
            return;
        }
        synchronized (c) {
            try {
                if (!b) {
                    d.b(application);
                    e.b().e(hVar);
                    ql.a.k(application);
                    g.g(application);
                    b = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void A(String str, String str2, String str3, String str4, SkySnsEmailExistLoginFragmentV2.a.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "394065841")) {
            iSurgeon.surgeon$dispatch("394065841", new Object[]{this, str, str2, str3, str4, null, aVar});
        } else {
            rl.a.a().d(str, str2, str3, str4, aVar);
        }
    }

    public final void B(FragmentActivity fragmentActivity, PhoneCheckVerificationCodeInputParams phoneCheckVerificationCodeInputParams, g1 g1Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "175009176")) {
            iSurgeon.surgeon$dispatch("175009176", new Object[]{this, fragmentActivity, phoneCheckVerificationCodeInputParams, g1Var});
        } else {
            xl.e.h().x(fragmentActivity, phoneCheckVerificationCodeInputParams, g1Var);
        }
    }

    public final void C(FragmentActivity fragmentActivity, SMSCodeVerificationParam sMSCodeVerificationParam, l lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "691841249")) {
            iSurgeon.surgeon$dispatch("691841249", new Object[]{this, fragmentActivity, sMSCodeVerificationParam, lVar});
        } else {
            xl.e.h().y(fragmentActivity, sMSCodeVerificationParam, lVar);
        }
    }

    public final void a(String str, String str2, String str3, HashMap map, p61.a.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1193474780")) {
            iSurgeon.surgeon$dispatch("-1193474780", new Object[]{this, str, str2, str3, map, null, aVar});
        } else {
            xl.e.h().a(str, str2, str3, map, aVar);
        }
    }

    public final void b(FragmentActivity fragmentActivity, PhoneRegisterParamsCheckInputParams phoneRegisterParamsCheckInputParams, f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-222565834")) {
            iSurgeon.surgeon$dispatch("-222565834", new Object[]{this, fragmentActivity, phoneRegisterParamsCheckInputParams, fVar});
        } else {
            xl.e.h().b(fragmentActivity, phoneRegisterParamsCheckInputParams, fVar);
        }
    }

    public final void c(String str, String str2, String str3, String str4, String str5, String str6, String str7, w wVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1565664715")) {
            iSurgeon.surgeon$dispatch("-1565664715", new Object[]{this, str, str2, str3, str4, str5, str6, str7, null, wVar});
        } else {
            xl.e.h().c(str, str2, str3, str4, str5, str6, str7, wVar);
        }
    }

    public final void d(String str, String str2, String str3, String str4, String str5, String str6, HashMap map, b0 b0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1135491104")) {
            iSurgeon.surgeon$dispatch("1135491104", new Object[]{this, str, str2, str3, str4, str5, str6, map, null, b0Var});
        } else {
            xl.e.h().d(str, str2, str3, str4, str5, str6, map, b0Var);
        }
    }

    public final void e(String str, String str2, String str3, String str4, u uVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-619056638")) {
            iSurgeon.surgeon$dispatch("-619056638", new Object[]{this, str, str2, str3, str4, uVar});
        } else {
            xl.e.h().e(str, str2, str3, str4, uVar);
        }
    }

    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1796527880") ? (String) iSurgeon.surgeon$dispatch("-1796527880", new Object[]{this}) : xl.e.h().f();
    }

    public final void g(@Nullable ForgetPasswordV2Fragment.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1924929019")) {
            iSurgeon.surgeon$dispatch("1924929019", new Object[]{this, null, cVar});
        } else {
            xl.e.h().g(cVar);
        }
    }

    public final LoginInfo i() throws SkyNeedLoginException {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-442784089") ? (LoginInfo) iSurgeon.surgeon$dispatch("-442784089", new Object[]{this}) : xl.e.h().i();
    }

    public final String j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "721028337") ? (String) iSurgeon.surgeon$dispatch("721028337", new Object[]{this}) : xl.e.h().j();
    }

    public final String k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-917571201")) {
            return (String) iSurgeon.surgeon$dispatch("-917571201", new Object[]{this});
        }
        ReloginConfig reloginConfigJ = ql.a.e().j();
        if (reloginConfigJ == null) {
            return InitSecurityBridge.BLANK_STRING;
        }
        long j = reloginConfigJ.userId;
        return j != -1 ? String.valueOf(j) : InitSecurityBridge.BLANK_STRING;
    }

    public final void l(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "715701681")) {
            iSurgeon.surgeon$dispatch("715701681", new Object[]{this, null, bVar});
        } else {
            xl.e.h().k(bVar);
        }
    }

    public final void m(LoginInfo loginInfo, c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "565249161")) {
            iSurgeon.surgeon$dispatch("565249161", new Object[]{this, loginInfo, cVar});
        } else {
            xl.e.h().l(loginInfo, cVar);
        }
    }

    public final boolean o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1467012841") ? ((Boolean) iSurgeon.surgeon$dispatch("1467012841", new Object[]{this})).booleanValue() : xl.e.h().m();
    }

    public final void p(String str, String str2, String str3, String str4, String str5, zl.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1496095239")) {
            iSurgeon.surgeon$dispatch("1496095239", new Object[]{this, str, str2, str3, str4, str5, null, dVar});
        } else {
            xl.e.h().n(str, str2, str3, str4, str5, dVar);
        }
    }

    public final void q(String str, String str2, String str3, String str4, zl.d dVar, String str5) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2023231471")) {
            iSurgeon.surgeon$dispatch("-2023231471", new Object[]{this, str, str2, str3, InitSecurityBridge.BLANK_STRING, str4, null, dVar, str5});
        } else {
            xl.e.h().o(str, str2, str3, str4, dVar, str5);
        }
    }

    public final void r() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-921628931")) {
            iSurgeon.surgeon$dispatch("-921628931", new Object[]{this});
        } else {
            xl.e.h().p();
            rl.a.a().b();
        }
    }

    public final void s(Context context, PhoneLoginInputParams phoneLoginInputParams, zl.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-539416690")) {
            iSurgeon.surgeon$dispatch("-539416690", new Object[]{this, context, phoneLoginInputParams, eVar});
        } else {
            xl.e.h().q(context, phoneLoginInputParams, eVar);
        }
    }

    public final void t(FragmentActivity fragmentActivity, PhoneRegisterInputParams phoneRegisterInputParams, HashMap map, i1 i1Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "786697551")) {
            iSurgeon.surgeon$dispatch("786697551", new Object[]{this, fragmentActivity, phoneRegisterInputParams, map, i1Var});
        } else {
            xl.e.h().r(fragmentActivity, phoneRegisterInputParams, map, i1Var);
        }
    }

    public final void u(ep0.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-873609582")) {
            iSurgeon.surgeon$dispatch("-873609582", new Object[]{this, 3, hVar});
        } else {
            xl.e.h().s(hVar);
        }
    }

    public final boolean v(zl.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1405148771") ? ((Boolean) iSurgeon.surgeon$dispatch("-1405148771", new Object[]{this, 2, gVar})).booleanValue() : xl.e.h().t(gVar);
    }

    public final void w(String str, String str2, String str3, String str4, HashMap map, HashMap map2, h0 h0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "239644806")) {
            iSurgeon.surgeon$dispatch("239644806", new Object[]{this, str, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, str2, str3, str4, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, map, map2, h0Var});
        } else {
            xl.e.h().u(str, str2, str3, str4, map, map2, h0Var);
        }
    }

    public final void x(Context context, SMSCodeRequestParam sMSCodeRequestParam, k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1113843159")) {
            iSurgeon.surgeon$dispatch("1113843159", new Object[]{this, context, sMSCodeRequestParam, kVar});
        } else {
            xl.e.h().v(context, sMSCodeRequestParam, kVar);
        }
    }

    public final void y() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1451472832")) {
            iSurgeon.surgeon$dispatch("1451472832", new Object[]{this, Boolean.TRUE});
        } else {
            xl.e.h().w();
        }
    }

    public final void z(Activity activity, String str, HashMap map, @Nullable DefaultSnsContextProvider defaultSnsContextProvider, tl.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1785657800")) {
            iSurgeon.surgeon$dispatch("-1785657800", new Object[]{this, activity, str, map, null, defaultSnsContextProvider, bVar});
        } else {
            rl.a.a().c(activity, str, map, defaultSnsContextProvider, bVar);
        }
    }
}
