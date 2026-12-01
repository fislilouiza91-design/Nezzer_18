package yl;

import com.alibaba.sky.auth.user.bean.VerificationCodeInfo;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class v0 implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;
    public final /* synthetic */ String g;
    public final /* synthetic */ s61.w h;

    public class a implements zl.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // zl.d
        public final void a(int i, String str, VerificationCodeInfo verificationCodeInfo, Serializable serializable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2025360528")) {
                iSurgeon.surgeon$dispatch("2025360528", new Object[]{this, Integer.valueOf(i), str, verificationCodeInfo, serializable});
            } else {
                n0.a.post(new u0(this, i, str, verificationCodeInfo, serializable));
            }
        }

        @Override // zl.d
        public final void b(LoginInfo loginInfo, Serializable serializable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-66406796")) {
                iSurgeon.surgeon$dispatch("-66406796", new Object[]{this, loginInfo, serializable});
            } else {
                n0.a.post(new t0(this, loginInfo, serializable));
            }
        }
    }

    public v0(String str, String str2, String str3, String str4, String str5, String str6, String str7, s61.w wVar) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = wVar;
    }

    public final Object run(d61.f.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "159152183")) {
            return iSurgeon.surgeon$dispatch("159152183", new Object[]{this, bVar});
        }
        h.b().a(this.a, this.b, this.c, this.d, this.e, this.f, this.g, new a());
        return null;
    }
}
