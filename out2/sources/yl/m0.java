package yl;

import androidx.fragment.app.FragmentActivity;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.auth.user.pojo.PhoneRegisterInputParams;
import com.alibaba.sky.auth.user.pojo.PhoneRegisterResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m0 implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ FragmentActivity a;
    public final /* synthetic */ PhoneRegisterInputParams b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ com.aliexpress.sky.user.ui.newloginandregister.view.i1 d;

    public class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: yl.m0$a$a, reason: collision with other inner class name */
        public class RunnableC0244a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ LoginInfo a;

            public RunnableC0244a(LoginInfo loginInfo) {
                this.a = loginInfo;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1305484785")) {
                    iSurgeon.surgeon$dispatch("1305484785", new Object[]{this});
                } else {
                    m0.this.d.b(this.a);
                }
            }
        }

        public class b implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ int a;
            public final /* synthetic */ String b;
            public final /* synthetic */ PhoneRegisterResult c;
            public final /* synthetic */ a d;

            public b(int i, PhoneRegisterResult phoneRegisterResult, String str, a aVar) {
                this.d = aVar;
                this.a = i;
                this.b = str;
                this.c = phoneRegisterResult;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-501969678")) {
                    iSurgeon.surgeon$dispatch("-501969678", new Object[]{this});
                } else {
                    m0.this.d.a(this.a, this.b, this.c);
                }
            }
        }

        public a() {
        }

        public final void a(int i, String str, PhoneRegisterResult phoneRegisterResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "33890673")) {
                iSurgeon.surgeon$dispatch("33890673", new Object[]{this, Integer.valueOf(i), str, phoneRegisterResult});
            } else {
                n0.a.post(new b(i, phoneRegisterResult, str, this));
            }
        }

        public final void b(LoginInfo loginInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1862408731")) {
                iSurgeon.surgeon$dispatch("-1862408731", new Object[]{this, loginInfo});
            } else {
                n0.a.post(new RunnableC0244a(loginInfo));
            }
        }
    }

    public m0(FragmentActivity fragmentActivity, PhoneRegisterInputParams phoneRegisterInputParams, HashMap map, com.aliexpress.sky.user.ui.newloginandregister.view.i1 i1Var) {
        this.a = fragmentActivity;
        this.b = phoneRegisterInputParams;
        this.c = map;
        this.d = i1Var;
    }

    public final Object run(d61.f.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1716072136")) {
            return iSurgeon.surgeon$dispatch("-1716072136", new Object[]{this, bVar});
        }
        m.b().d(this.a, this.b, this.c, new a());
        return null;
    }
}
