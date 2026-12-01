package yl;

import com.alibaba.sky.auth.user.bean.VerificationCodeInfo;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class r0 implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ zl.d f;

    public class a implements zl.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // zl.d
        public final void a(int i, String str, VerificationCodeInfo verificationCodeInfo, Serializable serializable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1445925297")) {
                iSurgeon.surgeon$dispatch("-1445925297", new Object[]{this, Integer.valueOf(i), str, verificationCodeInfo, serializable});
            } else {
                n0.a.post(new q0(this, i, str, verificationCodeInfo, serializable));
            }
        }

        @Override // zl.d
        public final void b(LoginInfo loginInfo, Serializable serializable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-849785771")) {
                iSurgeon.surgeon$dispatch("-849785771", new Object[]{this, loginInfo, serializable});
            } else {
                n0.a.post(new p0(this, loginInfo, serializable));
            }
        }
    }

    public r0(String str, String str2, String str3, String str4, String str5, zl.d dVar) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = dVar;
    }

    public final Object run(d61.f.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1048765992")) {
            return iSurgeon.surgeon$dispatch("-1048765992", new Object[]{this, bVar});
        }
        h.b().d(this.a, this.b, this.c, this.d, this.e, new a());
        return null;
    }
}
