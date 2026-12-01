package yl;

import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.sky.auth.user.bean.VerificationCodeInfo;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class r0 implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f74472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f74473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f74474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f74475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f74476e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ zl.d f74477f;

    public class a implements zl.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // zl.d
        public final void a(int i12, String str, VerificationCodeInfo verificationCodeInfo, Serializable serializable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1445925297")) {
                iSurgeon.surgeon$dispatch("-1445925297", new Object[]{this, Integer.valueOf(i12), str, verificationCodeInfo, serializable});
            } else {
                n0.f74438a.post(new q0(this, i12, str, verificationCodeInfo, serializable));
            }
        }

        @Override // zl.d
        public final void b(LoginInfo loginInfo, Serializable serializable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-849785771")) {
                iSurgeon.surgeon$dispatch("-849785771", new Object[]{this, loginInfo, serializable});
            } else {
                n0.f74438a.post(new p0(this, loginInfo, serializable));
            }
        }
    }

    public r0(String str, String str2, String str3, String str4, String str5, zl.d dVar) {
        this.f74472a = str;
        this.f74473b = str2;
        this.f74474c = str3;
        this.f74475d = str4;
        this.f74476e = str5;
        this.f74477f = dVar;
    }

    @Override // d61.f.a
    public final Object run(d61.f.b bVar) throws GdmBaseException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1048765992")) {
            return iSurgeon.surgeon$dispatch("-1048765992", new Object[]{this, bVar});
        }
        h.b().d(this.f74472a, this.f74473b, this.f74474c, this.f74475d, this.f74476e, new a());
        return null;
    }
}
