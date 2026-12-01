package pl1;

import com.hihonor.push.sdk.internal.HonorPushErrorEnum;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f65869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f65870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f65871c;

    public x(y yVar, s sVar, a aVar) {
        this.f65871c = yVar;
        this.f65869a = sVar;
        this.f65870b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f65871c.f65874b) {
            this.f65869a.run();
            return;
        }
        a aVar = this.f65870b;
        if (aVar != null) {
            HonorPushErrorEnum honorPushErrorEnum = HonorPushErrorEnum.ERROR_NOT_INITIALIZED;
            aVar.onFailure(honorPushErrorEnum.getErrorCode(), honorPushErrorEnum.getMessage());
        }
    }
}
