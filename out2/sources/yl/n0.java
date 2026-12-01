package yl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.auth.user.pojo.PhoneCheckVerificationCodeInputParams;
import com.alibaba.sky.auth.user.pojo.PhoneLoginInputParams;
import com.alibaba.sky.auth.user.pojo.PhoneLoginResult;
import com.alibaba.sky.auth.user.pojo.PhoneRegisterInputParams;
import com.alibaba.sky.auth.user.pojo.PhoneRegisterParamsCheckInputParams;
import com.alibaba.sky.auth.user.pojo.inputparams.SMSCodeRequestParam;
import com.alibaba.sky.auth.user.pojo.inputparams.SMSCodeVerificationParam;
import com.alibaba.sky.auth.user.pojo.results.ASMSBaseResult;
import com.alibaba.sky.auth.user.pojo.results.SMSLoginCodeRequestResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.sky.user.ui.newloginandregister.view.ForgetPasswordV2Fragment;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static volatile n0 b;

    public class a implements d61.f.a<Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Context a;
        public final /* synthetic */ PhoneLoginInputParams b;
        public final /* synthetic */ zl.e c;

        /* JADX INFO: renamed from: yl.n0$a$a, reason: collision with other inner class name */
        public class C0245a implements zl.e {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: yl.n0$a$a$a, reason: collision with other inner class name */
            public class RunnableC0246a implements Runnable {
                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                public final /* synthetic */ LoginInfo a;

                public RunnableC0246a(LoginInfo loginInfo) {
                    this.a = loginInfo;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "1012081778")) {
                        iSurgeon.surgeon$dispatch("1012081778", new Object[]{this});
                        return;
                    }
                    zl.e eVar = a.this.c;
                    if (eVar != null) {
                        eVar.a(this.a);
                    }
                }
            }

            /* JADX INFO: renamed from: yl.n0$a$a$b */
            public class b implements Runnable {
                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                public final /* synthetic */ int a;
                public final /* synthetic */ String b;
                public final /* synthetic */ PhoneLoginResult c;
                public final /* synthetic */ C0245a d;

                public b(int i, PhoneLoginResult phoneLoginResult, String str, C0245a c0245a) {
                    this.d = c0245a;
                    this.a = i;
                    this.b = str;
                    this.c = phoneLoginResult;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-795372685")) {
                        iSurgeon.surgeon$dispatch("-795372685", new Object[]{this});
                        return;
                    }
                    zl.e eVar = a.this.c;
                    if (eVar != null) {
                        eVar.b(this.a, this.b, this.c);
                    }
                }
            }

            public C0245a() {
            }

            @Override // zl.e
            public final void a(LoginInfo loginInfo) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1535828984")) {
                    iSurgeon.surgeon$dispatch("1535828984", new Object[]{this, loginInfo});
                } else {
                    n0.a.post(new RunnableC0246a(loginInfo));
                }
            }

            @Override // zl.e
            public final void b(int i, String str, PhoneLoginResult phoneLoginResult) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-742589754")) {
                    iSurgeon.surgeon$dispatch("-742589754", new Object[]{this, Integer.valueOf(i), str, phoneLoginResult});
                } else {
                    n0.a.post(new b(i, phoneLoginResult, str, this));
                }
            }
        }

        public a(Context context, PhoneLoginInputParams phoneLoginInputParams, zl.e eVar) {
            this.a = context;
            this.b = phoneLoginInputParams;
            this.c = eVar;
        }

        public final Object run(d61.f.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-508153961")) {
                return iSurgeon.surgeon$dispatch("-508153961", new Object[]{this, bVar});
            }
            k.a().c(this.a, this.b, new C0245a());
            return null;
        }
    }

    public class b implements zl.k {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ zl.k a;

        public b(zl.k kVar) {
            this.a = kVar;
        }

        @Override // zl.k
        public final void a(SMSLoginCodeRequestResult sMSLoginCodeRequestResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1807827955")) {
                iSurgeon.surgeon$dispatch("-1807827955", new Object[]{this, sMSLoginCodeRequestResult});
            } else {
                n0.f(new aq0.m(this.a), sMSLoginCodeRequestResult);
            }
        }

        @Override // zl.k
        public final void b(int i, String str, SMSLoginCodeRequestResult sMSLoginCodeRequestResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1962429680")) {
                iSurgeon.surgeon$dispatch("1962429680", new Object[]{this, Integer.valueOf(i), str, sMSLoginCodeRequestResult});
            } else {
                final zl.k kVar = this.a;
                n0.g(new dm.i() { // from class: yl.o0
                    @Override // dm.i
                    public final void a(Integer num, String str2, ASMSBaseResult aSMSBaseResult) {
                        kVar.b(num.intValue(), str2, (SMSLoginCodeRequestResult) aSMSBaseResult);
                    }
                }, Integer.valueOf(i), str, sMSLoginCodeRequestResult);
            }
        }
    }

    public static void f(dm.d dVar, Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-253695010")) {
            iSurgeon.surgeon$dispatch("-253695010", new Object[]{dVar, serializable});
        } else {
            a.post(new com.aliexpress.component.ahe.view.b(dVar, serializable));
        }
    }

    public static void g(final dm.i iVar, final Integer num, final String str, final ASMSBaseResult aSMSBaseResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "416752532")) {
            iSurgeon.surgeon$dispatch("416752532", new Object[]{iVar, num, str, aSMSBaseResult});
        } else {
            a.post(new Runnable() { // from class: yl.t
                @Override // java.lang.Runnable
                public final void run() {
                    iVar.a(num, str, aSMSBaseResult);
                }
            });
        }
    }

    public static n0 i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-186538800")) {
            return (n0) iSurgeon.surgeon$dispatch("-186538800", new Object[0]);
        }
        if (b == null) {
            synchronized (n0.class) {
                try {
                    if (b == null) {
                        b = new n0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public final void a(String str, String str2, String str3, HashMap map, p61.a.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "497162579")) {
            iSurgeon.surgeon$dispatch("497162579", new Object[]{this, str, str2, str3, map, null, aVar});
        } else {
            d61.e.b().b(new g1(str, str2, str3, map, aVar));
        }
    }

    public final void b(FragmentActivity fragmentActivity, PhoneRegisterParamsCheckInputParams phoneRegisterParamsCheckInputParams, zl.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-168029145")) {
            iSurgeon.surgeon$dispatch("-168029145", new Object[]{this, fragmentActivity, phoneRegisterParamsCheckInputParams, fVar});
        } else {
            d61.e.b().b(new i0(fragmentActivity, phoneRegisterParamsCheckInputParams, fVar));
        }
    }

    public final void c(String str, String str2, String str3, String str4, String str5, String str6, String str7, s61.w wVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1932972900")) {
            iSurgeon.surgeon$dispatch("1932972900", new Object[]{this, str, str2, str3, str4, str5, str6, str7, null, wVar});
        } else {
            d61.e.b().b(new v0(str, str2, str3, str4, str5, str6, str7, wVar));
        }
    }

    public final void d(String str, String str2, String str3, String str4, String str5, String str6, HashMap map, com.aliexpress.sky.user.ui.newloginandregister.view.b0 b0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1217659759")) {
            iSurgeon.surgeon$dispatch("-1217659759", new Object[]{this, str, str2, str3, str4, str5, str6, map, null, b0Var});
        } else {
            d61.e.b().b(new d1(str, str2, str3, str4, str5, str6, map, b0Var));
        }
    }

    public final void e(String str, String str2, String str3, String str4, com.aliexpress.sky.user.ui.newloginandregister.view.u uVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "367929011")) {
            iSurgeon.surgeon$dispatch("367929011", new Object[]{this, str, str2, str3, str4, uVar});
        } else {
            d61.e.b().b(new a1(str, str2, str3, str4, uVar));
        }
    }

    public final void h(ForgetPasswordV2Fragment.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "697493868")) {
            iSurgeon.surgeon$dispatch("697493868", new Object[]{this, null, cVar});
        } else {
            d61.e.b().b(new h0(cVar));
        }
    }

    public final void j(zl.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "105297890")) {
            iSurgeon.surgeon$dispatch("105297890", new Object[]{this, null, bVar});
        } else {
            d61.e.b().b(new e0(bVar));
        }
    }

    public final void k(Serializable serializable, zl.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1605845434")) {
            iSurgeon.surgeon$dispatch("1605845434", new Object[]{this, serializable, cVar});
        } else {
            d61.e.b().b(new z(serializable, cVar));
        }
    }

    public final void l(String str, String str2, String str3, String str4, String str5, zl.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2123405960")) {
            iSurgeon.surgeon$dispatch("-2123405960", new Object[]{this, str, str2, str3, str4, str5, null, dVar});
        } else {
            d61.e.b().b(new r0(str, str2, str3, str4, str5, dVar));
        }
    }

    public final void m(String str, String str2, String str3, String str4, zl.d dVar, String str5) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-958193342")) {
            iSurgeon.surgeon$dispatch("-958193342", new Object[]{this, str, str2, str3, InitSecurityBridge.BLANK_STRING, str4, null, dVar, str5});
        } else {
            d61.e.b().b(new w(str, str2, str3, str4, str5, dVar));
        }
    }

    public final void n(Context context, PhoneLoginInputParams phoneLoginInputParams, zl.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1270696003")) {
            iSurgeon.surgeon$dispatch("-1270696003", new Object[]{this, context, phoneLoginInputParams, eVar});
        } else {
            d61.e.b().b(new a(context, phoneLoginInputParams, eVar));
        }
    }

    public final void o(FragmentActivity fragmentActivity, PhoneRegisterInputParams phoneRegisterInputParams, HashMap map, com.aliexpress.sky.user.ui.newloginandregister.view.i1 i1Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "142327934")) {
            iSurgeon.surgeon$dispatch("142327934", new Object[]{this, fragmentActivity, phoneRegisterInputParams, map, i1Var});
        } else {
            d61.e.b().b(new m0(fragmentActivity, phoneRegisterInputParams, map, i1Var));
        }
    }

    public final void p(String str, String str2, zl.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1992444066")) {
            iSurgeon.surgeon$dispatch("-1992444066", new Object[]{this, str, str2, 3, gVar});
        } else {
            d61.e.b().b(new b0(str, str2, gVar));
        }
    }

    public final boolean q(String str, String str2, zl.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-434485635") ? ((Boolean) iSurgeon.surgeon$dispatch("-434485635", new Object[]{this, str, str2, 2, hVar})).booleanValue() : q.b().c(str, str2, 2, new a0(hVar));
    }

    public final void r(String str, String str2, String str3, String str4, HashMap map, HashMap map2, com.aliexpress.sky.user.ui.newloginandregister.view.h0 h0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "637275253")) {
            iSurgeon.surgeon$dispatch("637275253", new Object[]{this, str, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, str2, str3, str4, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, map, map2, h0Var});
        } else {
            d61.e.b().b(new y0(str, str2, str3, str4, map, map2, h0Var));
        }
    }

    public final void s(Context context, SMSCodeRequestParam sMSCodeRequestParam, zl.k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1400794936")) {
            iSurgeon.surgeon$dispatch("-1400794936", new Object[]{this, context, sMSCodeRequestParam, kVar});
            return;
        }
        final k kVarA = k.a();
        Objects.requireNonNull(kVarA);
        dm.c cVar = new dm.c() { // from class: yl.r
            @Override // dm.c
            public final void a(Context context2, Serializable serializable, Object obj) {
                kVarA.d(context2, (SMSCodeRequestParam) serializable, (n0.b) obj);
            }
        };
        b bVar = new b(kVar);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-38653044")) {
            iSurgeon2.surgeon$dispatch("-38653044", new Object[]{cVar, sMSCodeRequestParam, bVar, context});
        } else {
            d61.e.b().b(new s(cVar, context, sMSCodeRequestParam, bVar));
        }
    }

    public final void t(FragmentActivity fragmentActivity, PhoneCheckVerificationCodeInputParams phoneCheckVerificationCodeInputParams, com.aliexpress.sky.user.ui.newloginandregister.view.g1 g1Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1524785097")) {
            iSurgeon.surgeon$dispatch("1524785097", new Object[]{this, fragmentActivity, phoneCheckVerificationCodeInputParams, g1Var});
        } else {
            d61.e.b().b(new k0(fragmentActivity, phoneCheckVerificationCodeInputParams, g1Var));
        }
    }

    public final void u(FragmentActivity fragmentActivity, SMSCodeVerificationParam sMSCodeVerificationParam, zl.l lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1912488688")) {
            iSurgeon.surgeon$dispatch("-1912488688", new Object[]{this, fragmentActivity, sMSCodeVerificationParam, lVar});
            return;
        }
        k kVarA = k.a();
        Objects.requireNonNull(kVarA);
        com.alibaba.global.verifysdk.card.a aVar = new com.alibaba.global.verifysdk.card.a(kVarA);
        s0 s0Var = new s0(lVar);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-38653044")) {
            iSurgeon2.surgeon$dispatch("-38653044", new Object[]{aVar, sMSCodeVerificationParam, s0Var, fragmentActivity});
        } else {
            d61.e.b().b(new s(aVar, fragmentActivity, sMSCodeVerificationParam, s0Var));
        }
    }
}
