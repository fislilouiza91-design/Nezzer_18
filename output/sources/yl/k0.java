package yl;

import androidx.fragment.app.FragmentActivity;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.sky.auth.user.pojo.PhoneCheckVerificationCodeInputParams;
import com.alibaba.sky.auth.user.pojo.PhoneCheckVerificationCodeResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k0 implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f74410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PhoneCheckVerificationCodeInputParams f74411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.aliexpress.sky.user.ui.newloginandregister.view.g1 f74412c;

    public class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: yl.k0$a$a, reason: collision with other inner class name */
        public class RunnableC1099a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ PhoneCheckVerificationCodeResult f74414a;

            public RunnableC1099a(PhoneCheckVerificationCodeResult phoneCheckVerificationCodeResult) {
                this.f74414a = phoneCheckVerificationCodeResult;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1598887792")) {
                    iSurgeon.surgeon$dispatch("1598887792", new Object[]{this});
                } else {
                    k0.this.f74412c.b(this.f74414a);
                }
            }
        }

        public a() {
        }

        public final void a(int i12, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-894354058")) {
                iSurgeon.surgeon$dispatch("-894354058", new Object[]{this, Integer.valueOf(i12), str, null});
            } else {
                n0.f74438a.post(new l0(this, i12, str));
            }
        }

        public final void b(PhoneCheckVerificationCodeResult phoneCheckVerificationCodeResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "603231097")) {
                iSurgeon.surgeon$dispatch("603231097", new Object[]{this, phoneCheckVerificationCodeResult});
            } else {
                n0.f74438a.post(new RunnableC1099a(phoneCheckVerificationCodeResult));
            }
        }
    }

    public k0(FragmentActivity fragmentActivity, PhoneCheckVerificationCodeInputParams phoneCheckVerificationCodeInputParams, com.aliexpress.sky.user.ui.newloginandregister.view.g1 g1Var) {
        this.f74410a = fragmentActivity;
        this.f74411b = phoneCheckVerificationCodeInputParams;
        this.f74412c = g1Var;
    }

    @Override // d61.f.a
    public final Object run(d61.f.b bVar) throws GdmBaseException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1370976985")) {
            return iSurgeon.surgeon$dispatch("1370976985", new Object[]{this, bVar});
        }
        m.b().f(this.f74410a, this.f74411b, new a());
        return null;
    }
}
