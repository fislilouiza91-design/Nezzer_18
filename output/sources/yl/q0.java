package yl;

import com.alibaba.sky.auth.user.bean.VerificationCodeInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class q0 implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f74467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ VerificationCodeInfo f74468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Serializable f74469d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r0.a f74470e;

    public q0(r0.a aVar, int i12, String str, VerificationCodeInfo verificationCodeInfo, Serializable serializable) {
        this.f74470e = aVar;
        this.f74466a = i12;
        this.f74467b = str;
        this.f74468c = verificationCodeInfo;
        this.f74469d = serializable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1244415918")) {
            iSurgeon.surgeon$dispatch("-1244415918", new Object[]{this});
        } else {
            r0.this.f74477f.a(this.f74466a, this.f74467b, this.f74468c, this.f74469d);
        }
    }
}
