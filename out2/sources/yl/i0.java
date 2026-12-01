package yl;

import androidx.fragment.app.FragmentActivity;
import com.alibaba.sky.auth.user.pojo.PhoneRegisterParamsCheckInputParams;
import com.alibaba.sky.auth.user.pojo.PhoneRegisterParamsCheckResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i0 implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ FragmentActivity a;
    public final /* synthetic */ PhoneRegisterParamsCheckInputParams b;
    public final /* synthetic */ zl.f c;

    public class a implements zl.f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: yl.i0$a$a, reason: collision with other inner class name */
        public class RunnableC0242a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ PhoneRegisterParamsCheckResult a;

            public RunnableC0242a(PhoneRegisterParamsCheckResult phoneRegisterParamsCheckResult) {
                this.a = phoneRegisterParamsCheckResult;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1892290799")) {
                    iSurgeon.surgeon$dispatch("1892290799", new Object[]{this});
                    return;
                }
                zl.f fVar = i0.this.c;
                if (fVar != null) {
                    fVar.a(this.a);
                }
            }
        }

        public a() {
        }

        @Override // zl.f
        public final void a(PhoneRegisterParamsCheckResult phoneRegisterParamsCheckResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1241672011")) {
                iSurgeon.surgeon$dispatch("1241672011", new Object[]{this, phoneRegisterParamsCheckResult});
            } else {
                n0.a.post(new RunnableC0242a(phoneRegisterParamsCheckResult));
            }
        }

        @Override // zl.f
        public final void onFailed(int i, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1649440696")) {
                iSurgeon.surgeon$dispatch("-1649440696", new Object[]{this, Integer.valueOf(i), str, null});
            } else {
                n0.a.post(new j0(this, i, str));
            }
        }
    }

    public i0(FragmentActivity fragmentActivity, PhoneRegisterParamsCheckInputParams phoneRegisterParamsCheckInputParams, zl.f fVar) {
        this.a = fragmentActivity;
        this.b = phoneRegisterParamsCheckInputParams;
        this.c = fVar;
    }

    public final Object run(d61.f.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "163058810")) {
            return iSurgeon.surgeon$dispatch("163058810", new Object[]{this, bVar});
        }
        m.b().a(this.a, this.b, new a());
        return null;
    }
}
