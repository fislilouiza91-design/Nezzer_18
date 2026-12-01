package yl;

import com.alibaba.sky.auth.user.bean.VerificationCodeInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class u0 implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ VerificationCodeInfo c;
    public final /* synthetic */ Serializable d;
    public final /* synthetic */ v0.a e;

    public u0(v0.a aVar, int i, String str, VerificationCodeInfo verificationCodeInfo, Serializable serializable) {
        this.e = aVar;
        this.a = i;
        this.b = str;
        this.c = verificationCodeInfo;
        this.d = serializable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1537818925")) {
            iSurgeon.surgeon$dispatch("-1537818925", new Object[]{this});
        } else {
            v0.this.h.a(this.a, this.b, this.c, this.d);
        }
    }
}
