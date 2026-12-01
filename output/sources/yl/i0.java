package yl;

import androidx.fragment.app.FragmentActivity;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.sky.auth.user.pojo.PhoneRegisterParamsCheckInputParams;
import com.alibaba.sky.auth.user.pojo.PhoneRegisterParamsCheckResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i0 implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f74393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PhoneRegisterParamsCheckInputParams f74394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ zl.f f74395c;

    public class a implements zl.f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: yl.i0$a$a, reason: collision with other inner class name */
        public class RunnableC1098a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ PhoneRegisterParamsCheckResult f74397a;

            public RunnableC1098a(PhoneRegisterParamsCheckResult phoneRegisterParamsCheckResult) {
                this.f74397a = phoneRegisterParamsCheckResult;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1892290799")) {
                    iSurgeon.surgeon$dispatch("1892290799", new Object[]{this});
                    return;
                }
                zl.f fVar = i0.this.f74395c;
                if (fVar != null) {
                    fVar.a(this.f74397a);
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
                n0.f74438a.post(new RunnableC1098a(phoneRegisterParamsCheckResult));
            }
        }

        @Override // zl.f
        public final void onFailed(int i12, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1649440696")) {
                iSurgeon.surgeon$dispatch("-1649440696", new Object[]{this, Integer.valueOf(i12), str, null});
            } else {
                n0.f74438a.post(new j0(this, i12, str));
            }
        }
    }

    public i0(FragmentActivity fragmentActivity, PhoneRegisterParamsCheckInputParams phoneRegisterParamsCheckInputParams, zl.f fVar) {
        this.f74393a = fragmentActivity;
        this.f74394b = phoneRegisterParamsCheckInputParams;
        this.f74395c = fVar;
    }

    @Override // d61.f.a
    public final Object run(d61.f.b bVar) throws GdmBaseException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "163058810")) {
            return iSurgeon.surgeon$dispatch("163058810", new Object[]{this, bVar});
        }
        m.b().a(this.f74393a, this.f74394b, new a());
        return null;
    }
}
