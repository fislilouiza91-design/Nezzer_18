package ah1;

import com.facebook.d0;
import com.facebook.internal.FeatureManager;
import com.facebook.p;
import com.taobao.android.job.core.DAGTaskChain;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class e implements FeatureManager.a {
    public static String a(char c12, String str, String str2) {
        return str + c12 + str2;
    }

    public static String c(int i12, int i13, int i14, String str) {
        return str.subSequence(i14, i12 + i13).toString();
    }

    public static void d(DAGTaskChain dAGTaskChain, String str, String str2, String str3, String str4) {
        dAGTaskChain.createInitialTask(str);
        dAGTaskChain.createInitialTask(str2);
        dAGTaskChain.createInitialTask(str3);
        dAGTaskChain.createInitialTask(str4);
    }

    @Override // com.facebook.internal.FeatureManager.a
    public void b(boolean z12) {
        if (z12) {
            AtomicBoolean atomicBoolean = bh1.e.f5944a;
            synchronized (bh1.e.class) {
                if (dh1.a.b(bh1.e.class)) {
                    return;
                }
                try {
                    if (bh1.e.f5944a.getAndSet(true)) {
                        return;
                    }
                    p pVar = p.f42882a;
                    if (d0.c()) {
                        bh1.e.a();
                    }
                    int i12 = bh1.b.f5939a;
                    if (!dh1.a.b(bh1.b.class)) {
                        try {
                            bh1.b.f5940b.scheduleWithFixedDelay(bh1.b.f5942d, 0L, 500, TimeUnit.MILLISECONDS);
                        } catch (Throwable th2) {
                            dh1.a.a(bh1.b.class, th2);
                        }
                    }
                } catch (Throwable th3) {
                    dh1.a.a(bh1.e.class, th3);
                }
            }
        }
    }
}
