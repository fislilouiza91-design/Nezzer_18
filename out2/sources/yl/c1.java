package yl;

import com.alibaba.sky.auth.user.bean.VerificationCodeInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c1 implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ VerificationCodeInfo c;
    public final /* synthetic */ Serializable d;
    public final /* synthetic */ d1.a e;

    public c1(d1.a aVar, int i, String str, VerificationCodeInfo verificationCodeInfo, Serializable serializable) {
        this.e = aVar;
        this.a = i;
        this.b = str;
        this.c = verificationCodeInfo;
        this.d = serializable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1583536343")) {
            iSurgeon.surgeon$dispatch("1583536343", new Object[]{this});
        } else {
            d1.this.h.b(this.a, this.b, this.c, this.d);
        }
    }
}
