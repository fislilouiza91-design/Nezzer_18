package ii;

import com.alibaba.analytics.core.selfmonitor.exception.ExceptionEventBuilder;
import com.alibaba.appmonitor.pool.Reusable;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f14043b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f14044a;

    static {
        a aVar = new a();
        aVar.f14044a = new HashMap();
        f14043b = aVar;
    }

    public final synchronized <T extends Reusable> b<T> a(Class<T> cls) {
        b<T> bVar;
        bVar = (b) this.f14044a.get(cls);
        if (bVar == null) {
            bVar = new b<>();
            this.f14044a.put(cls, bVar);
        }
        return bVar;
    }

    public final <T extends Reusable> void b(T t7) {
        if (t7 != null) {
            b<T> bVarA = a(t7.getClass());
            t7.clean();
            if (bVarA.f14049c.size() < 20) {
                synchronized (bVarA.f14050d) {
                    try {
                        int iIdentityHashCode = System.identityHashCode(t7);
                        if (!bVarA.f14050d.contains(Integer.valueOf(iIdentityHashCode))) {
                            bVarA.f14050d.add(Integer.valueOf(iIdentityHashCode));
                            bVarA.f14049c.offer(t7);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }

    public final <T extends Reusable> T c(Class<T> cls, Object... objArr) throws IllegalAccessException, InstantiationException {
        b<T> bVarA = a(cls);
        b.f14045e.getAndIncrement();
        bVarA.f14047a.getAndIncrement();
        T tPoll = bVarA.f14049c.poll();
        if (tPoll != null) {
            bVarA.f14050d.remove(Integer.valueOf(System.identityHashCode(tPoll)));
            bVarA.f14048b.getAndIncrement();
            b.f14046f.getAndIncrement();
        }
        if (tPoll == null) {
            try {
                tPoll = cls.newInstance();
            } catch (Exception e10) {
                ExceptionEventBuilder.a(ExceptionEventBuilder.ExceptionType.AP, e10);
            }
        }
        if (tPoll != null) {
            tPoll.fill(objArr);
        }
        return tPoll;
    }
}
