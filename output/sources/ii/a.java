package ii;

import com.alibaba.analytics.core.selfmonitor.exception.ExceptionEventBuilder;
import com.alibaba.appmonitor.pool.Reusable;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f55986b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f55987a;

    static {
        a aVar = new a();
        aVar.f55987a = new HashMap();
        f55986b = aVar;
    }

    public final synchronized <T extends Reusable> b<T> a(Class<T> cls) {
        b<T> bVar;
        bVar = (b) this.f55987a.get(cls);
        if (bVar == null) {
            bVar = new b<>();
            this.f55987a.put(cls, bVar);
        }
        return bVar;
    }

    public final <T extends Reusable> void b(T t7) {
        if (t7 != null) {
            b<T> bVarA = a(t7.getClass());
            t7.clean();
            if (bVarA.f55992c.size() < 20) {
                synchronized (bVarA.f55993d) {
                    try {
                        int iIdentityHashCode = System.identityHashCode(t7);
                        if (!bVarA.f55993d.contains(Integer.valueOf(iIdentityHashCode))) {
                            bVarA.f55993d.add(Integer.valueOf(iIdentityHashCode));
                            bVarA.f55992c.offer(t7);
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
        b.f55988e.getAndIncrement();
        bVarA.f55990a.getAndIncrement();
        T tPoll = bVarA.f55992c.poll();
        if (tPoll != null) {
            bVarA.f55993d.remove(Integer.valueOf(System.identityHashCode(tPoll)));
            bVarA.f55991b.getAndIncrement();
            b.f55989f.getAndIncrement();
        }
        if (tPoll == null) {
            try {
                tPoll = cls.newInstance();
            } catch (Exception e12) {
                ExceptionEventBuilder.a(ExceptionEventBuilder.ExceptionType.AP, e12);
            }
        }
        if (tPoll != null) {
            tPoll.fill(objArr);
        }
        return tPoll;
    }
}
