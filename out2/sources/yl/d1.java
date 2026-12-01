package yl;

import com.alibaba.sky.auth.user.bean.VerificationCodeInfo;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d1 implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;
    public final /* synthetic */ HashMap g;
    public final /* synthetic */ com.aliexpress.sky.user.ui.newloginandregister.view.b0 h;

    public class a implements zl.i {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // zl.i
        public final void a(LoginInfo loginInfo, Serializable serializable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "746386790")) {
                iSurgeon.surgeon$dispatch("746386790", new Object[]{this, loginInfo, serializable});
            } else {
                n0.a.post(new b1(this, loginInfo, serializable));
            }
        }

        @Override // zl.i
        public final void b(int i, String str, VerificationCodeInfo verificationCodeInfo, Serializable serializable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "709970654")) {
                iSurgeon.surgeon$dispatch("709970654", new Object[]{this, Integer.valueOf(i), str, verificationCodeInfo, serializable});
            } else {
                n0.a.post(new c1(this, i, str, verificationCodeInfo, serializable));
            }
        }
    }

    public d1(String str, String str2, String str3, String str4, String str5, String str6, HashMap map, com.aliexpress.sky.user.ui.newloginandregister.view.b0 b0Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = map;
        this.h = b0Var;
    }

    public final Object run(d61.f.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "695857587")) {
            return iSurgeon.surgeon$dispatch("695857587", new Object[]{this, bVar});
        }
        o.d().b(this.a, this.b, this.c, this.d, this.e, this.f, this.g, new a());
        return null;
    }
}
