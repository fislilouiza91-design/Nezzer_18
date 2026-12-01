package pl1;

import com.hihonor.push.sdk.internal.HonorPushErrorEnum;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ r0.a b;

    public q0(r0.a aVar, int i) {
        this.b = aVar;
        this.a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.b(HonorPushErrorEnum.fromCode(this.a));
    }
}
