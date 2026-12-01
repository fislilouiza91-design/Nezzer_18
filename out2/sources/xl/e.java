package xl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.auth.user.pojo.PhoneCheckVerificationCodeInputParams;
import com.alibaba.sky.auth.user.pojo.PhoneLoginInputParams;
import com.alibaba.sky.auth.user.pojo.PhoneRegisterInputParams;
import com.alibaba.sky.auth.user.pojo.PhoneRegisterParamsCheckInputParams;
import com.alibaba.sky.auth.user.pojo.inputparams.SMSCodeRequestParam;
import com.alibaba.sky.auth.user.pojo.inputparams.SMSCodeVerificationParam;
import com.alibaba.sky.exception.SkyNeedLoginException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.l;
import com.aliexpress.sky.user.ui.newloginandregister.view.ForgetPasswordV2Fragment;
import com.aliexpress.sky.user.ui.newloginandregister.view.b0;
import com.aliexpress.sky.user.ui.newloginandregister.view.g1;
import com.aliexpress.sky.user.ui.newloginandregister.view.h0;
import com.aliexpress.sky.user.ui.newloginandregister.view.i1;
import com.aliexpress.sky.user.ui.newloginandregister.view.u;
import dm.j;
import ep0.h;
import java.util.HashMap;
import s61.w;
import yl.n0;
import zl.f;
import zl.g;
import zl.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static volatile e a;
    public static final Handler b = new Handler(Looper.getMainLooper());

    public static e h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1537474673")) {
            return (e) iSurgeon.surgeon$dispatch("-1537474673", new Object[0]);
        }
        if (a == null) {
            synchronized (e.class) {
                try {
                    if (a == null) {
                        a = new e();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public final void a(String str, String str2, String str3, HashMap map, p61.a.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-544773793")) {
            iSurgeon.surgeon$dispatch("-544773793", new Object[]{this, str, str2, str3, map, null, aVar});
        } else {
            n0.i().a(str, str2, str3, map, aVar);
        }
    }

    public final void b(FragmentActivity fragmentActivity, PhoneRegisterParamsCheckInputParams phoneRegisterParamsCheckInputParams, f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1587113317")) {
            iSurgeon.surgeon$dispatch("-1587113317", new Object[]{this, fragmentActivity, phoneRegisterParamsCheckInputParams, fVar});
        } else {
            n0.i().b(fragmentActivity, phoneRegisterParamsCheckInputParams, fVar);
        }
    }

    public final void c(String str, String str2, String str3, String str4, String str5, String str6, String str7, w wVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1359882096")) {
            iSurgeon.surgeon$dispatch("1359882096", new Object[]{this, str, str2, str3, str4, str5, str6, str7, null, wVar});
        } else {
            n0.i().c(str, str2, str3, str4, str5, str6, str7, wVar);
        }
    }

    public final void d(String str, String str2, String str3, String str4, String str5, String str6, HashMap map, b0 b0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1670800123")) {
            iSurgeon.surgeon$dispatch("-1670800123", new Object[]{this, str, str2, str3, str4, str5, str6, map, null, b0Var});
        } else {
            n0.i().d(str, str2, str3, str4, str5, str6, map, b0Var);
        }
    }

    public final void e(String str, String str2, String str3, String str4, u uVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "623309863")) {
            iSurgeon.surgeon$dispatch("623309863", new Object[]{this, str, str2, str3, str4, uVar});
        } else {
            n0.i().e(str, str2, str3, str4, uVar);
        }
    }

    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "817924957") ? (String) iSurgeon.surgeon$dispatch("817924957", new Object[]{this}) : ql.a.e().d();
    }

    public final void g(@Nullable ForgetPasswordV2Fragment.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1647187424")) {
            iSurgeon.surgeon$dispatch("1647187424", new Object[]{this, null, cVar});
        } else {
            n0.i().h(cVar);
        }
    }

    public final LoginInfo i() throws SkyNeedLoginException {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "99417932") ? (LoginInfo) iSurgeon.surgeon$dispatch("99417932", new Object[]{this}) : ql.a.e().g();
    }

    public final String j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "164687660") ? (String) iSurgeon.surgeon$dispatch("164687660", new Object[]{this}) : ql.a.e().h();
    }

    public final void k(zl.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1065083734")) {
            iSurgeon.surgeon$dispatch("1065083734", new Object[]{this, null, bVar});
        } else {
            n0.i().j(bVar);
        }
    }

    public final void l(LoginInfo loginInfo, zl.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "44992814")) {
            iSurgeon.surgeon$dispatch("44992814", new Object[]{this, loginInfo, cVar});
        } else {
            n0.i().k(loginInfo, new a(cVar));
        }
    }

    public final boolean m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "862982926") ? ((Boolean) iSurgeon.surgeon$dispatch("862982926", new Object[]{this})).booleanValue() : ql.a.e().l();
    }

    public final void n(String str, String str2, String str3, String str4, String str5, zl.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2056457748")) {
            iSurgeon.surgeon$dispatch("-2056457748", new Object[]{this, str, str2, str3, str4, str5, null, dVar});
        } else {
            n0.i().l(str, str2, str3, str4, str5, dVar);
        }
    }

    public final void o(String str, String str2, String str3, String str4, zl.d dVar, String str5) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "71956662")) {
            iSurgeon.surgeon$dispatch("71956662", new Object[]{this, str, str2, str3, InitSecurityBridge.BLANK_STRING, str4, null, dVar, str5});
        } else {
            n0.i().m(str, str2, str3, str4, dVar, str5);
        }
    }

    public final void p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-565261064")) {
            iSurgeon.surgeon$dispatch("-565261064", new Object[]{this});
        } else {
            ql.a.e().m();
        }
    }

    public final void q(Context context, PhoneLoginInputParams phoneLoginInputParams, zl.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-771016759")) {
            iSurgeon.surgeon$dispatch("-771016759", new Object[]{this, context, phoneLoginInputParams, eVar});
        } else {
            n0.i().n(context, phoneLoginInputParams, eVar);
        }
    }

    public final void r(FragmentActivity fragmentActivity, PhoneRegisterInputParams phoneRegisterInputParams, HashMap map, i1 i1Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1492657014")) {
            iSurgeon.surgeon$dispatch("-1492657014", new Object[]{this, fragmentActivity, phoneRegisterInputParams, map, i1Var});
        } else {
            n0.i().o(fragmentActivity, phoneRegisterInputParams, map, i1Var);
        }
    }

    public final void s(h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1234667191")) {
            iSurgeon.surgeon$dispatch("1234667191", new Object[]{this, 3, hVar});
            return;
        }
        zl.h hVar2 = new zl.h(hVar);
        try {
            LoginInfo loginInfoG = ql.a.e().g();
            if (loginInfoG != null) {
                n0.i().p(loginInfoG.refreshToken, String.valueOf(loginInfoG.memberSeq), new c(hVar2));
            }
        } catch (Exception e) {
            b.post(new d(e, hVar2));
            l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
            j.a("AeUserSdk_refreshAccessTokenInAsyncModeWhenTokenIsInvalid", e);
        }
    }

    public final boolean t(g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1710901464")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1710901464", new Object[]{this, 2, gVar})).booleanValue();
        }
        zl.h hVar = new zl.h(gVar);
        try {
            LoginInfo loginInfoG = ql.a.e().g();
            if (loginInfoG != null) {
                return n0.i().q(loginInfoG.refreshToken, String.valueOf(loginInfoG.memberSeq), hVar);
            }
        } catch (Exception e) {
            b.post(new b(e, hVar));
            l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
            j.a("AeUserSdk_refreshAccessTokenInSyncModeWhenTokenIsInvalid", e);
        }
        return false;
    }

    public final void u(String str, String str2, String str3, String str4, HashMap map, HashMap map2, h0 h0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1188065407")) {
            iSurgeon.surgeon$dispatch("-1188065407", new Object[]{this, str, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, str2, str3, str4, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, map, map2, h0Var});
        } else {
            n0.i().r(str, str2, str3, str4, map, map2, h0Var);
        }
    }

    public final void v(Context context, SMSCodeRequestParam sMSCodeRequestParam, k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "624673596")) {
            iSurgeon.surgeon$dispatch("624673596", new Object[]{this, context, sMSCodeRequestParam, kVar});
        } else {
            n0.i().s(context, sMSCodeRequestParam, kVar);
        }
    }

    public final void w() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1933117573")) {
            iSurgeon.surgeon$dispatch("-1933117573", new Object[]{this, Boolean.TRUE});
        }
    }

    public final void x(FragmentActivity fragmentActivity, PhoneCheckVerificationCodeInputParams phoneCheckVerificationCodeInputParams, g1 g1Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-805180611")) {
            iSurgeon.surgeon$dispatch("-805180611", new Object[]{this, fragmentActivity, phoneCheckVerificationCodeInputParams, g1Var});
        } else {
            n0.i().t(fragmentActivity, phoneCheckVerificationCodeInputParams, g1Var);
        }
    }

    public final void y(FragmentActivity fragmentActivity, SMSCodeVerificationParam sMSCodeVerificationParam, zl.l lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1340542236")) {
            iSurgeon.surgeon$dispatch("1340542236", new Object[]{this, fragmentActivity, sMSCodeVerificationParam, lVar});
        } else {
            n0.i().u(fragmentActivity, sMSCodeVerificationParam, lVar);
        }
    }
}
