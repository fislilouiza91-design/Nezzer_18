package li;

import android.app.Application;
import com.alibaba.droid.ripper.d;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f60763b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<String, Object> f60764a = new HashMap<>();

    /* JADX WARN: Type inference failed for: r0v7, types: [T, com.alibaba.droid.ripper.c, java.lang.Object] */
    public final <T> T a(Class<T> cls) {
        Class<?> cls2;
        Object obj = null;
        if (cls == null) {
            return null;
        }
        synchronized (cls) {
            try {
                String name = cls.getName();
                T t7 = (T) this.f60764a.get(name);
                if (t7 != null) {
                    return t7;
                }
                d dVar = d.f11475f;
                Application application = dVar.f11479b;
                if (dVar.d(name) != null) {
                    ?? r1 = (T) dVar.d(name);
                    if (r1 != 0) {
                        r1.doInit(application, this);
                    }
                    this.f60764a.put(name, (Object) r1);
                    return r1;
                }
                c.a(application);
                try {
                    String name2 = cls.getName();
                    HashMap<String, String> map = c.f60766a;
                    if (map.get(name2) == null) {
                        return null;
                    }
                    cls2 = Class.forName(map.get(name2));
                } catch (ClassNotFoundException unused) {
                    cls2 = null;
                }
                try {
                    try {
                        obj = (T) cls2.newInstance();
                        if (obj instanceof com.alibaba.droid.ripper.c) {
                            ((com.alibaba.droid.ripper.c) obj).doInit(application, this);
                        }
                        this.f60764a.put(name, obj);
                    } catch (InstantiationException e12) {
                        e12.printStackTrace();
                    }
                } catch (IllegalAccessException e13) {
                    e13.printStackTrace();
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
                return (T) obj;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
