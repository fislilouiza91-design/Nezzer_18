package yl;

import androidx.fragment.app.FragmentActivity;
import com.alibaba.sky.auth.user.pojo.PhoneCheckVerificationCodeInputParams;
import com.alibaba.sky.auth.user.pojo.PhoneCheckVerificationCodeResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k0 implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ FragmentActivity a;
    public final /* synthetic */ PhoneCheckVerificationCodeInputParams b;
    public final /* synthetic */ com.aliexpress.sky.user.ui.newloginandregister.view.g1 c;

    public class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: yl.k0$a$a, reason: collision with other inner class name */
        public class RunnableC0243a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ PhoneCheckVerificationCodeResult a;

            public RunnableC0243a(PhoneCheckVerificationCodeResult phoneCheckVerificationCodeResult) {
                this.a = phoneCheckVerificationCodeResult;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1598887792")) {
                    iSurgeon.surgeon$dispatch("1598887792", new Object[]{this});
                } else {
                    k0.this.c.b(this.a);
                }
            }
        }

        public a() {
        }

        public final void a(int i, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-894354058")) {
                iSurgeon.surgeon$dispatch("-894354058", new Object[]{this, Integer.valueOf(i), str, null});
            } else {
                n0.a.post(new l0(this, i, str));
            }
        }

        public final void b(PhoneCheckVerificationCodeResult phoneCheckVerificationCodeResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "603231097")) {
                iSurgeon.surgeon$dispatch("603231097", new Object[]{this, phoneCheckVerificationCodeResult});
            } else {
                n0.a.post(new RunnableC0243a(phoneCheckVerificationCodeResult));
            }
        }
    }

    public k0(FragmentActivity fragmentActivity, PhoneCheckVerificationCodeInputParams phoneCheckVerificationCodeInputParams, com.aliexpress.sky.user.ui.newloginandregister.view.g1 g1Var) {
        this.a = fragmentActivity;
        this.b = phoneCheckVerificationCodeInputParams;
        this.c = g1Var;
    }

    public final Object run(d61.f.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1370976985")) {
            return iSurgeon.surgeon$dispatch("1370976985", new Object[]{this, bVar});
        }
        m.b().f(this.a, this.b, new a());
        return null;
    }
}
