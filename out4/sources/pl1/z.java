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
    public final /* synthetic */ boolean a;
    public final /* synthetic */ g0 b;

    public z(g0 g0Var, boolean z) {
        this.b = g0Var;
        this.a = z;
    }

    @Override // java.util.concurrent.Callable
    public final String call() throws Exception {
        g0 g0Var = this.b;
        c cVar = g0Var.b;
        try {
            o oVar = new o();
            oVar.c = j.a();
            r0 r0Var = r0.c;
            r0Var.getClass();
            a0<TResult> a0Var = new a0<>();
            oVar.a = a0Var;
            Handler handler = r0Var.a;
            handler.sendMessage(handler.obtainMessage(1, oVar));
            String pushToken = ((PushTokenResult) j.b(a0Var.a)).getPushToken();
            if (this.a && !TextUtils.isEmpty(pushToken)) {
                Bundle bundleA = androidx.credentials.e.a("event_type", DownMsgType.RECEIVE_TOKEN, "push_token", pushToken);
                t tVar = new t();
                Context context = g0Var.a;
                try {
                    Intent intent = new Intent();
                    intent.setPackage(context.getPackageName());
                    intent.setAction("com.hihonor.push.action.MESSAGING_EVENT");
                    Context applicationContext = context.getApplicationContext();
                    tVar.c = applicationContext;
                    tVar.b = bundleA;
                    applicationContext.bindService(intent, tVar, 1);
                    return pushToken;
                } catch (Exception e) {
                    e.getMessage();
                }
            }
            return pushToken;
        } catch (Exception e2) {
            if (e2.getCause() instanceof ApiException) {
                throw ((ApiException) e2.getCause());
            }
            if (e2 instanceof ApiException) {
                throw ((ApiException) e2);
            }
            throw new ApiException(-1, e2.getMessage());
        }
    }
}
