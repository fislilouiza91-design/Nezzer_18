package pl1;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import com.hihonor.push.framework.aidl.entity.PushTokenResult;
import com.hihonor.push.sdk.common.data.ApiException;
import com.hihonor.push.sdk.common.data.DownMsgType;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class z implements Callable<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f65877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g0 f65878b;

    public z(g0 g0Var, boolean z12) {
        this.f65878b = g0Var;
        this.f65877a = z12;
    }

    @Override // java.util.concurrent.Callable
    public final String call() throws Exception {
        g0 g0Var = this.f65878b;
        c cVar = g0Var.f65810b;
        try {
            o oVar = new o();
            oVar.f65850c = j.a();
            r0 r0Var = r0.f65851c;
            r0Var.getClass();
            a0<TResult> a0Var = new a0<>();
            oVar.f65848a = a0Var;
            Handler handler = r0Var.f65852a;
            handler.sendMessage(handler.obtainMessage(1, oVar));
            String pushToken = ((PushTokenResult) j.b(a0Var.f65791a)).getPushToken();
            if (this.f65877a && !TextUtils.isEmpty(pushToken)) {
                Bundle bundleA = androidx.credentials.e.a("event_type", DownMsgType.RECEIVE_TOKEN, "push_token", pushToken);
                t tVar = new t();
                Context context = g0Var.f65809a;
                try {
                    Intent intent = new Intent();
                    intent.setPackage(context.getPackageName());
                    intent.setAction("com.hihonor.push.action.MESSAGING_EVENT");
                    Context applicationContext = context.getApplicationContext();
                    tVar.f65867c = applicationContext;
                    tVar.f65866b = bundleA;
                    applicationContext.bindService(intent, tVar, 1);
                    return pushToken;
                } catch (Exception e12) {
                    e12.getMessage();
                }
            }
            return pushToken;
        } catch (Exception e13) {
            if (e13.getCause() instanceof ApiException) {
                throw ((ApiException) e13.getCause());
            }
            if (e13 instanceof ApiException) {
                throw ((ApiException) e13);
            }
            throw new ApiException(-1, e13.getMessage());
        }
    }
}
