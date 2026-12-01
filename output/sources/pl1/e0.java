package pl1;

import com.hihonor.push.sdk.common.data.ApiException;
import com.hihonor.push.sdk.internal.HonorPushErrorEnum;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f65804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f65805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g0 f65806c;

    public e0(g0 g0Var, z zVar, a aVar) {
        this.f65806c = g0Var;
        this.f65804a = zVar;
        this.f65805b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar = this.f65805b;
        g0 g0Var = this.f65806c;
        try {
            Object objCall = this.f65804a.call();
            g0Var.getClass();
            i.b(new i0(aVar, objCall));
        } catch (ApiException e12) {
            int errorCode = e12.getErrorCode();
            String message = e12.getMessage();
            g0Var.getClass();
            i.b(new j0(aVar, errorCode, message));
        } catch (Exception unused) {
            HonorPushErrorEnum honorPushErrorEnum = HonorPushErrorEnum.ERROR_INTERNAL_ERROR;
            int errorCode2 = honorPushErrorEnum.getErrorCode();
            String message2 = honorPushErrorEnum.getMessage();
            g0Var.getClass();
            i.b(new j0(aVar, errorCode2, message2));
        }
    }
}
