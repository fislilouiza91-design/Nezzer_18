package pl1;

import android.os.Handler;
import android.os.Looper;
import com.hihonor.push.framework.aidl.IPushInvoke;
import com.hihonor.push.sdk.internal.HonorPushErrorEnum;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInteger f65829a = new AtomicInteger(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile IPushInvoke f65830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r0.a f65831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public q f65832d;

    public m(r0.a aVar) {
        this.f65831c = aVar;
    }

    public final void a(int i12) {
        r0.a aVar = this.f65831c;
        if (aVar != null) {
            Looper looperMyLooper = Looper.myLooper();
            Handler handler = r0.this.f65852a;
            if (looperMyLooper == handler.getLooper()) {
                aVar.b(HonorPushErrorEnum.fromCode(i12));
            } else {
                handler.post(new q0(aVar, i12));
            }
        }
    }
}
