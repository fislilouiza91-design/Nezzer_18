package y61;

import aj1.j;
import android.app.Activity;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.sky.auth.snsuser.bean.LoginErrorInfo;
import com.alibaba.sky.auth.snsuser.bean.SnsLoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.service.utils.x;
import com.aliexpress.sky.user.manager.b0;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment;
import com.aliexpress.sky.user.util.DefaultSnsContextProvider;
import com.aliexpress.sky.user.util.c0;
import com.aliexpress.sky.user.util.y;
import com.taobao.orange.OrangeConfig;
import java.util.HashMap;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q61.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String a;

    @Nullable
    public SkyLoginOrRegisterFragment b;
    public boolean d;
    public boolean f;

    @Nullable
    public m61.d g;

    @Nullable
    public com.aliexpress.sky.user.ui.passkey.a h;

    @NotNull
    public final x61.b c = new x61.b();

    @NotNull
    public String e = "";

    public static final class a implements n61.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // n61.a
        public final void a(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1236499298")) {
                iSurgeon.surgeon$dispatch("1236499298", new Object[]{this, str, str2, str3});
                return;
            }
            SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = c.this.b;
            if (skyLoginOrRegisterFragment != null) {
                skyLoginOrRegisterFragment.J3(str, str2, str3);
            }
        }
    }

    public static final class b implements tl.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String b;

        public b(String str) {
            this.b = str;
        }

        public final void a(@NotNull LoginErrorInfo loginErrorInfo) {
            String strX3;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1904135385")) {
                iSurgeon.surgeon$dispatch("1904135385", new Object[]{this, loginErrorInfo});
                return;
            }
            i.f(loginErrorInfo, "loginErrorInfo");
            c cVar = c.this;
            cVar.d = false;
            SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = cVar.b;
            if (skyLoginOrRegisterFragment == null || (strX3 = skyLoginOrRegisterFragment.x3()) == null) {
                strX3 = "";
            }
            SkyLoginOrRegisterFragment skyLoginOrRegisterFragment2 = cVar.b;
            c.a(cVar, this.b, loginErrorInfo, strX3, skyLoginOrRegisterFragment2 != null ? skyLoginOrRegisterFragment2.q3() : null);
        }

        public final void b(@Nullable SnsLoginInfo snsLoginInfo) {
            String strX3;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "599761069")) {
                iSurgeon.surgeon$dispatch("599761069", new Object[]{this, snsLoginInfo});
                return;
            }
            c cVar = c.this;
            cVar.d = false;
            SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = cVar.b;
            if (skyLoginOrRegisterFragment == null || (strX3 = skyLoginOrRegisterFragment.x3()) == null) {
                strX3 = "";
            }
            c.b(cVar, this.b, snsLoginInfo, strX3);
        }

        public final void onLoginCancel() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-320862475")) {
                iSurgeon.surgeon$dispatch("-320862475", new Object[]{this});
            } else {
                c.this.d = false;
            }
        }
    }

    public static final void a(c cVar, String str, LoginErrorInfo loginErrorInfo, String str2, FragmentActivity fragmentActivity) {
        cVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "985193559")) {
            iSurgeon.surgeon$dispatch("985193559", new Object[]{cVar, str, loginErrorInfo, str2, fragmentActivity});
        } else if (cVar.h()) {
            cVar.c.j(str, loginErrorInfo, str2);
            if (fragmentActivity != null) {
                y.f(fragmentActivity, loginErrorInfo, "SkyLoginAndRegisterFragment", "Login_Register");
            }
        }
    }

    public static final void b(c cVar, String str, SnsLoginInfo snsLoginInfo, String str2) {
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment;
        m61.d dVarS3;
        cVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "846999072")) {
            iSurgeon.surgeon$dispatch("846999072", new Object[]{cVar, str, snsLoginInfo, str2});
            return;
        }
        if (cVar.h()) {
            x61.b bVar = cVar.c;
            bVar.k(str, snsLoginInfo, str2);
            if (snsLoginInfo != null && (skyLoginOrRegisterFragment = cVar.b) != null && (dVarS3 = skyLoginOrRegisterFragment.s3()) != null) {
                dVarS3.onLoginRegisterFragmentSnsLoginSuccess(snsLoginInfo);
            }
            bVar.e(str);
        }
    }

    public static final void c(c cVar, String str) {
        cVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-509336819")) {
            iSurgeon.surgeon$dispatch("-509336819", new Object[]{cVar, str});
            return;
        }
        if (str != null) {
            t.p(str, " ", "");
            AEApp aEApp = com.aidc.immortal.a.a;
            SharedPreferences sharedPreferences = aEApp.getSharedPreferences(aEApp.getPackageName(), 0);
            i.e(sharedPreferences, "getContext().getSharedPr…PRIVATE\n                )");
            sharedPreferences.edit().putBoolean("isAccountHavePassword".concat(str), true).apply();
        }
    }

    public final void d(@Nullable SkyLoginOrRegisterFragment skyLoginOrRegisterFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-624731646")) {
            iSurgeon.surgeon$dispatch("-624731646", new Object[]{this, skyLoginOrRegisterFragment});
        } else {
            this.b = skyLoginOrRegisterFragment;
        }
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2005417171") ? ((Boolean) iSurgeon.surgeon$dispatch("2005417171", new Object[]{this})).booleanValue() : this.c.b();
    }

    public final void f(@Nullable FragmentActivity fragmentActivity, @Nullable String str) {
        m61.d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-545584961")) {
            iSurgeon.surgeon$dispatch("-545584961", new Object[]{this, fragmentActivity, str});
            return;
        }
        if (fragmentActivity != null && "true".equals(OrangeConfig.getInstance().getConfig("ae_sky_business", "auto_get_phone_open", "false"))) {
            c0.f("AutoGetPhoneNumber", null);
            if (!b0.e().b(str) || (dVar = this.g) == null) {
                return;
            }
            dVar.autoGetPhoneNumber(new a());
        }
    }

    @Nullable
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "299056933") ? (String) iSurgeon.surgeon$dispatch("299056933", new Object[]{this}) : this.a;
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-236137369")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-236137369", new Object[]{this})).booleanValue();
        }
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = this.b;
        return this.b != null && i.a(skyLoginOrRegisterFragment != null ? Boolean.valueOf(skyLoginOrRegisterFragment.F3()) : null, Boolean.TRUE);
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-82366928")) {
            iSurgeon.surgeon$dispatch("-82366928", new Object[]{this});
            return;
        }
        this.b = null;
        com.aliexpress.sky.user.ui.passkey.a aVar = this.h;
        if (aVar != null) {
            aVar.c();
        }
        this.h = null;
    }

    public final void j(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1397817566")) {
            iSurgeon.surgeon$dispatch("-1397817566", new Object[]{this, str});
            return;
        }
        if (TextUtils.isEmpty(str) || !w.u(str, "AEMemberTermAndConditionsWebVCUserConfirmed", false)) {
            return;
        }
        j.c("kr_privacy", "kr_register_privacy_agreed", null);
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = this.b;
        if (skyLoginOrRegisterFragment != null) {
            skyLoginOrRegisterFragment.S3();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1647502120")) {
            iSurgeon2.surgeon$dispatch("-1647502120", new Object[]{this, str});
            return;
        }
        if (this.d) {
            this.d = false;
            if (x.f(this.e)) {
                p(this.e);
            }
        } else if (e()) {
            SkyLoginOrRegisterFragment skyLoginOrRegisterFragment2 = this.b;
            if (skyLoginOrRegisterFragment2 != null) {
                skyLoginOrRegisterFragment2.P3();
            }
        } else {
            SkyLoginOrRegisterFragment skyLoginOrRegisterFragment3 = this.b;
            if (skyLoginOrRegisterFragment3 != null) {
                skyLoginOrRegisterFragment3.O3();
            }
        }
        this.c.f(str);
    }

    public final void k(@NotNull SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, @NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1374421193")) {
            iSurgeon.surgeon$dispatch("1374421193", new Object[]{this, skyLoginOrRegisterFragment, str, str2});
            return;
        }
        i.f(str, "spM_B");
        i.f(str2, "page");
        x61.b bVar = this.c;
        if (bVar != null) {
            SkyLoginOrRegisterFragment skyLoginOrRegisterFragment2 = this.b;
            bVar.h(skyLoginOrRegisterFragment, str, str2, skyLoginOrRegisterFragment2 != null ? skyLoginOrRegisterFragment2.r3() : null);
        }
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment3 = this.b;
        if (skyLoginOrRegisterFragment3 != null) {
            skyLoginOrRegisterFragment3.M3();
        }
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment4 = this.b;
        if (bVar.d(skyLoginOrRegisterFragment4 != null ? skyLoginOrRegisterFragment4.r3() : null)) {
            b0 b0VarE = b0.e();
            SkyLoginOrRegisterFragment skyLoginOrRegisterFragment5 = this.b;
            if (!b0VarE.b(skyLoginOrRegisterFragment5 != null ? skyLoginOrRegisterFragment5.v3() : null)) {
                SkyLoginOrRegisterFragment skyLoginOrRegisterFragment6 = this.b;
                if (skyLoginOrRegisterFragment6 != null) {
                    skyLoginOrRegisterFragment6.K3();
                    return;
                }
                return;
            }
        } else {
            SkyLoginOrRegisterFragment skyLoginOrRegisterFragment7 = this.b;
            if (!x.d(skyLoginOrRegisterFragment7 != null ? skyLoginOrRegisterFragment7.r3() : null)) {
                SkyLoginOrRegisterFragment skyLoginOrRegisterFragment8 = this.b;
                if (skyLoginOrRegisterFragment8 != null) {
                    skyLoginOrRegisterFragment8.K3();
                    return;
                }
                return;
            }
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2076892513")) {
            iSurgeon2.surgeon$dispatch("2076892513", new Object[]{this, str2});
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment9 = this.b;
        objectRef.element = skyLoginOrRegisterFragment9 != null ? skyLoginOrRegisterFragment9.r3() : null;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (bVar.d((String) objectRef.element)) {
            StringBuilder sb = new StringBuilder();
            SkyLoginOrRegisterFragment skyLoginOrRegisterFragment10 = this.b;
            sb.append(skyLoginOrRegisterFragment10 != null ? skyLoginOrRegisterFragment10.z3() : null);
            sb.append('-');
            sb.append((String) objectRef.element);
            objectRef.element = sb.toString();
            booleanRef.element = true;
        }
        yl.d.c().f((String) objectRef.element, new y61.b(this, str2, booleanRef, objectRef));
    }

    public final void l(@NotNull String str) {
        com.aliexpress.sky.user.ui.passkey.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-495077924")) {
            iSurgeon.surgeon$dispatch("-495077924", new Object[]{this, str});
            return;
        }
        i.f(str, "snsName");
        this.d = true;
        this.e = str;
        if ("passkey".equals(str) && (aVar = this.h) != null) {
            aVar.e();
            SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = this.b;
            if (skyLoginOrRegisterFragment != null) {
                c0.n(skyLoginOrRegisterFragment.x3(), "passkey_signin_button_clk", ke.i.j(skyLoginOrRegisterFragment.A3(), skyLoginOrRegisterFragment.y3(), "button", ""), null);
                return;
            }
            return;
        }
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment2 = this.b;
        if (skyLoginOrRegisterFragment2 != null) {
            this.c.i(skyLoginOrRegisterFragment2.A3(), skyLoginOrRegisterFragment2.y3(), str, skyLoginOrRegisterFragment2.x3());
        }
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment3 = this.b;
        if (skyLoginOrRegisterFragment3 == null || !skyLoginOrRegisterFragment3.I3("sns")) {
            p(str);
        }
    }

    public final void m(@NotNull String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1313141625")) {
            iSurgeon.surgeon$dispatch("1313141625", new Object[]{this, str, Boolean.valueOf(z), Boolean.TRUE});
            return;
        }
        i.f(str, "email");
        if (this.f) {
            return;
        }
        this.f = true;
        this.c.g(str, new d(this, z), z);
    }

    public final void n(@Nullable m61.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1095472069")) {
            iSurgeon.surgeon$dispatch("-1095472069", new Object[]{this, dVar});
        } else {
            this.g = dVar;
        }
    }

    public final void o(@Nullable com.aliexpress.sky.user.ui.passkey.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1900908154")) {
            iSurgeon.surgeon$dispatch("-1900908154", new Object[]{this, aVar});
        } else {
            this.h = aVar;
        }
    }

    public final void p(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "61348772")) {
            iSurgeon.surgeon$dispatch("61348772", new Object[]{this, str});
            return;
        }
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = this.b;
        if (skyLoginOrRegisterFragment == null || !skyLoginOrRegisterFragment.F3()) {
            return;
        }
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment2 = this.b;
        if ((skyLoginOrRegisterFragment2 != null ? skyLoginOrRegisterFragment2.q3() : null) == null) {
            return;
        }
        pl.a aVarH = pl.a.h();
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment3 = this.b;
        Activity activityQ3 = skyLoginOrRegisterFragment3 != null ? skyLoginOrRegisterFragment3.q3() : null;
        k kVarJ = com.aliexpress.sky.user.manager.c0.g().j();
        i.e(kVarJ, "getInstance().snsConfigProxy");
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment4 = this.b;
        HashMap<String, String> mapC = this.c.c(str, kVarJ, skyLoginOrRegisterFragment4 != null ? skyLoginOrRegisterFragment4.v3() : null);
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment5 = this.b;
        aVarH.z(activityQ3, str, mapC, new DefaultSnsContextProvider(skyLoginOrRegisterFragment5 != null ? skyLoginOrRegisterFragment5.x3() : null), new b(str));
    }
}
