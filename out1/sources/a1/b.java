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
    public static final int f9c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f10d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static b f11e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ThreadPoolExecutor f12a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap<String, Future> f13b = new LinkedHashMap<>(f9c - 1);

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f9c = iAvailableProcessors + 1;
        f10d = (iAvailableProcessors * 2) + 1;
    }

    public static b b() {
        if (f11e == null) {
            synchronized (b.class) {
                try {
                    if (f11e == null) {
                        f11e = new b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f11e;
    }

    public final void a(Runnable runnable) {
        if (this.f12a == null) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            int i10 = f9c;
            this.f12a = new ThreadPoolExecutor(i10, f10d, 500L, timeUnit, new LinkedBlockingQueue(i10));
        }
        LinkedHashMap<String, Future> linkedHashMap = this.f13b;
        if (linkedHashMap.size() != 0) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(this.f12a.getActiveCount());
            for (Map.Entry<String, Future> entry : linkedHashMap.entrySet()) {
                if (!entry.getValue().isDone()) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            linkedHashMap.clear();
            linkedHashMap.putAll(linkedHashMap2);
        }
        if (TextUtils.isEmpty(null)) {
            this.f12a.execute(runnable);
        } else if (linkedHashMap.size() == 0 || linkedHashMap.size() != f9c - 1 || linkedHashMap.containsKey(null)) {
            Future futurePut = linkedHashMap.put(null, this.f12a.submit(runnable));
            if (futurePut != null) {
                futurePut.cancel(true);
            }
            n.a();
        } else {
            Future futureRemove = linkedHashMap.remove((String) linkedHashMap.keySet().toArray()[0]);
            if (futureRemove != null) {
                futureRemove.cancel(true);
            }
            linkedHashMap.put(null, this.f12a.submit(runnable));
            n.a();
        }
        this.f12a.getActiveCount();
        n.a();
    }
}
