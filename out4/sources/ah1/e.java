package ah1;

import com.facebook.d0;
import com.facebook.internal.FeatureManager;
import com.facebook.p;
import com.taobao.android.job.core.DAGTaskChain;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class e implements FeatureManager.a {
    public static String a(char c, String str, String str2) {
        return str + c + str2;
    }

    public static String c(int i, int i2, int i3, String str) {
        return str.subSequence(i3, i + i2).toString();
    }

    public static void d(DAGTaskChain dAGTaskChain, String str, String str2, String str3, String str4) {
        dAGTaskChain.createInitialTask(str);
        dAGTaskChain.createInitialTask(str2);
        dAGTaskChain.createInitialTask(str3);
        dAGTaskChain.createInitialTask(str4);
    }

    @Override // com.facebook.internal.FeatureManager.a
    public void b(boolean z) {
        if (z) {
            AtomicBoolean atomicBoolean = bh1.e.a;
            synchronized (bh1.e.class) {
                if (dh1.a.b(bh1.e.class)) {
                    return;
                }
                try {
                    if (bh1.e.a.getAndSet(true)) {
                        return;
                    }
                    p pVar = p.a;
                    if (d0.c()) {
                        bh1.e.a();
                    }
                    int i = bh1.b.a;
                    if (!dh1.a.b(bh1.b.class)) {
                        try {
                            bh1.b.b.scheduleWithFixedDelay(bh1.b.d, 0L, 500, TimeUnit.MILLISECONDS);
                        } catch (Throwable th) {
                            dh1.a.a(bh1.b.class, th);
                        }
                    }
                } catch (Throwable th2) {
                    dh1.a.a(bh1.e.class, th2);
                }
            }
        }
    }
}
