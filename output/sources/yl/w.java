package yl;

import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.sky.auth.user.bean.VerificationCodeInfo;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class w implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f74513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f74514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f74515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f74516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zl.d f74517e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f74518f;

    public class a implements zl.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // zl.d
        public final void a(int i12, String str, VerificationCodeInfo verificationCodeInfo, Serializable serializable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-622243826")) {
                iSurgeon.surgeon$dispatch("-622243826", new Object[]{this, Integer.valueOf(i12), str, verificationCodeInfo, serializable});
            } else {
                n0.f74438a.post(new v(this, i12, str, verificationCodeInfo, serializable));
            }
        }

        @Override // zl.d
        public final void b(LoginInfo loginInfo, Serializable serializable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1633164746")) {
                iSurgeon.surgeon$dispatch("-1633164746", new Object[]{this, loginInfo, serializable});
            } else {
                n0.f74438a.post(new u(this, loginInfo, serializable));
            }
        }
    }

    public w(String str, String str2, String str3, String str4, String str5, zl.d dVar) {
        this.f74513a = str;
        this.f74514b = str2;
        this.f74515c = str3;
        this.f74516d = str4;
        this.f74517e = dVar;
        this.f74518f = str5;
    }

    @Override // d61.f.a
    public final Object run(d61.f.b bVar) throws GdmBaseException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2038283129")) {
            return iSurgeon.surgeon$dispatch("2038283129", new Object[]{this, bVar});
        }
        h.b().e(this.f74513a, this.f74514b, this.f74515c, "", this.f74516d, new a(), this.f74518f);
        return null;
    }
}
