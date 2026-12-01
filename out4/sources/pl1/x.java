package pl1;

import com.hihonor.push.sdk.internal.HonorPushErrorEnum;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class x implements Runnable {
    public final /* synthetic */ s a;
    public final /* synthetic */ a b;
    public final /* synthetic */ y c;

    public x(y yVar, s sVar, a aVar) {
        this.c = yVar;
        this.a = sVar;
        this.b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.c.b) {
            this.a.run();
            return;
        }
        a aVar = this.b;
        if (aVar != null) {
            HonorPushErrorEnum honorPushErrorEnum = HonorPushErrorEnum.ERROR_NOT_INITIALIZED;
            aVar.onFailure(honorPushErrorEnum.getErrorCode(), honorPushErrorEnum.getMessage());
        }
    }
}
