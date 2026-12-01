package yl;

import com.alibaba.sky.auth.user.pojo.EmailVerifyResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a1 implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ com.aliexpress.sky.user.ui.newloginandregister.view.u e;

    public class a implements zl.j<EmailVerifyResult> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: yl.a1$a$a, reason: collision with other inner class name */
        public class RunnableC0236a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ int a;
            public final /* synthetic */ String b;

            public RunnableC0236a(int i, String str) {
                this.a = i;
                this.b = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1876939350")) {
                    iSurgeon.surgeon$dispatch("1876939350", new Object[]{this});
                } else {
                    a1.this.e.onFailed(this.a, this.b);
                }
            }
        }

        public a() {
        }

        @Override // zl.j
        public final void onFailed(int i, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1628297614")) {
                iSurgeon.surgeon$dispatch("-1628297614", new Object[]{this, Integer.valueOf(i), str});
            } else {
                n0.a.post(new RunnableC0236a(i, str));
            }
        }

        @Override // zl.j
        public final void onSuccess(EmailVerifyResult emailVerifyResult) {
            EmailVerifyResult emailVerifyResult2 = emailVerifyResult;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "67095339")) {
                iSurgeon.surgeon$dispatch("67095339", new Object[]{this, emailVerifyResult2});
            } else {
                n0.a.post(new z0(this, emailVerifyResult2));
            }
        }
    }

    public a1(String str, String str2, String str3, String str4, com.aliexpress.sky.user.ui.newloginandregister.view.u uVar) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = uVar;
    }

    public final Object run(d61.f.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-512060588")) {
            return iSurgeon.surgeon$dispatch("-512060588", new Object[]{this, bVar});
        }
        o.d().c(this.a, this.b, this.c, this.d, new a());
        return null;
    }
}
