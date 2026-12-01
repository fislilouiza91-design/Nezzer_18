package pl1;

import com.hihonor.push.sdk.internal.HonorPushErrorEnum;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f65846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r0.a f65847b;

    public q0(r0.a aVar, int i12) {
        this.f65847b = aVar;
        this.f65846a = i12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f65847b.b(HonorPushErrorEnum.fromCode(this.f65846a));
    }
}
