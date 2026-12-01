package pl1;

import android.os.Handler;
import android.os.Looper;
import com.hihonor.push.framework.aidl.IPushInvoke;
import com.hihonor.push.sdk.internal.HonorPushErrorEnum;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m {
    public final AtomicInteger a = new AtomicInteger(1);
    public volatile IPushInvoke b;
    public final r0.a c;
    public q d;

    public m(r0.a aVar) {
        this.c = aVar;
    }

    public final void a(int i) {
        r0.a aVar = this.c;
        if (aVar != null) {
            Looper looperMyLooper = Looper.myLooper();
            Handler handler = r0.this.a;
            if (looperMyLooper == handler.getLooper()) {
                aVar.b(HonorPushErrorEnum.fromCode(i));
            } else {
                handler.post(new q0(aVar, i));
            }
        }
    }
}
