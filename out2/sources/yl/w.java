package yl;

import com.alibaba.sky.auth.user.bean.VerificationCodeInfo;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class w implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ zl.d e;
    public final /* synthetic */ String f;

    public class a implements zl.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // zl.d
        public final void a(int i, String str, VerificationCodeInfo verificationCodeInfo, Serializable serializable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-622243826")) {
                iSurgeon.surgeon$dispatch("-622243826", new Object[]{this, Integer.valueOf(i), str, verificationCodeInfo, serializable});
            } else {
                n0.a.post(new v(this, i, str, verificationCodeInfo, serializable));
            }
        }

        @Override // zl.d
        public final void b(LoginInfo loginInfo, Serializable serializable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1633164746")) {
                iSurgeon.surgeon$dispatch("-1633164746", new Object[]{this, loginInfo, serializable});
            } else {
                n0.a.post(new u(this, loginInfo, serializable));
            }
        }
    }

    public w(String str, String str2, String str3, String str4, String str5, zl.d dVar) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = dVar;
        this.f = str5;
    }

    public final Object run(d61.f.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2038283129")) {
            return iSurgeon.surgeon$dispatch("2038283129", new Object[]{this, bVar});
        }
        h.b().e(this.a, this.b, this.c, InitSecurityBridge.BLANK_STRING, this.d, new a(), this.f);
        return null;
    }
}
