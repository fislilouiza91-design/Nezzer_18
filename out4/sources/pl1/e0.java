package pl1;

import com.hihonor.push.sdk.common.data.ApiException;
import com.hihonor.push.sdk.internal.HonorPushErrorEnum;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e0 implements Runnable {
    public final /* synthetic */ z a;
    public final /* synthetic */ a b;
    public final /* synthetic */ g0 c;

    public e0(g0 g0Var, z zVar, a aVar) {
        this.c = g0Var;
        this.a = zVar;
        this.b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar = this.b;
        g0 g0Var = this.c;
        try {
            Object objCall = this.a.call();
            g0Var.getClass();
            i.b(new i0(aVar, objCall));
        } catch (ApiException e) {
            int errorCode = e.getErrorCode();
            String message = e.getMessage();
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
