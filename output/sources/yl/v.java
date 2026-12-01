package yl;

import com.alibaba.sky.auth.user.bean.VerificationCodeInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class v implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f74500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ VerificationCodeInfo f74501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Serializable f74502d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w.a f74503e;

    public v(w.a aVar, int i12, String str, VerificationCodeInfo verificationCodeInfo, Serializable serializable) {
        this.f74503e = aVar;
        this.f74499a = i12;
        this.f74500b = str;
        this.f74501c = verificationCodeInfo;
        this.f74502d = serializable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-951012911")) {
            iSurgeon.surgeon$dispatch("-951012911", new Object[]{this});
        } else {
            w.this.f74517e.a(this.f74499a, this.f74500b, this.f74501c, this.f74502d);
        }
    }
}
