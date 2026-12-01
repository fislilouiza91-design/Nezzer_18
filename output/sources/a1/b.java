package a1;

import android.text.TextUtils;
import c1.n;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f21c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f22d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static b f23e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ThreadPoolExecutor f24a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap<String, Future> f25b = new LinkedHashMap<>(f21c - 1);

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f21c = iAvailableProcessors + 1;
        f22d = (iAvailableProcessors * 2) + 1;
    }

    public static b b() {
        if (f23e == null) {
            synchronized (b.class) {
                try {
                    if (f23e == null) {
                        f23e = new b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f23e;
    }

    public final void a(Runnable runnable) {
        if (this.f24a == null) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            int i12 = f21c;
            this.f24a = new ThreadPoolExecutor(i12, f22d, 500L, timeUnit, new LinkedBlockingQueue(i12));
        }
        LinkedHashMap<String, Future> linkedHashMap = this.f25b;
        if (linkedHashMap.size() != 0) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(this.f24a.getActiveCount());
            for (Map.Entry<String, Future> entry : linkedHashMap.entrySet()) {
                if (!entry.getValue().isDone()) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            linkedHashMap.clear();
            linkedHashMap.putAll(linkedHashMap2);
        }
        if (TextUtils.isEmpty(null)) {
            this.f24a.execute(runnable);
        } else if (linkedHashMap.size() == 0 || linkedHashMap.size() != f21c - 1 || linkedHashMap.containsKey(null)) {
            Future futurePut = linkedHashMap.put(null, this.f24a.submit(runnable));
            if (futurePut != null) {
                futurePut.cancel(true);
            }
            n.a();
        } else {
            Future futureRemove = linkedHashMap.remove((String) linkedHashMap.keySet().toArray()[0]);
            if (futureRemove != null) {
                futureRemove.cancel(true);
            }
            linkedHashMap.put(null, this.f24a.submit(runnable));
            n.a();
        }
        this.f24a.getActiveCount();
        n.a();
    }
}
