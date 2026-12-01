package yl;

import com.alibaba.sky.auth.user.bean.VerificationCodeInfo;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class y0 implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ HashMap e;
    public final /* synthetic */ HashMap f;
    public final /* synthetic */ com.aliexpress.sky.user.ui.newloginandregister.view.h0 g;

    public class a implements zl.i {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // zl.i
        public final void a(LoginInfo loginInfo, Serializable serializable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1130096028")) {
                iSurgeon.surgeon$dispatch("-1130096028", new Object[]{this, loginInfo, serializable});
            } else {
                n0.a.post(new w0(this, loginInfo, serializable));
            }
        }

        @Override // zl.i
        public final void b(int i, String str, VerificationCodeInfo verificationCodeInfo, Serializable serializable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1291915616")) {
                iSurgeon.surgeon$dispatch("-1291915616", new Object[]{this, Integer.valueOf(i), str, verificationCodeInfo, serializable});
            } else {
                n0.a.post(new x0(this, i, str, verificationCodeInfo, serializable));
            }
        }
    }

    public y0(String str, String str2, String str3, String str4, HashMap map, HashMap map2, com.aliexpress.sky.user.ui.newloginandregister.view.h0 h0Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = map;
        this.f = map2;
        this.g = h0Var;
    }

    public final Object run(d61.f.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1719978763")) {
            return iSurgeon.surgeon$dispatch("-1719978763", new Object[]{this, bVar});
        }
        o.d().j(this.a, this.b, this.c, this.d, this.e, this.f, new a());
        return null;
    }
}
