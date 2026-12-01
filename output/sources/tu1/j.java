package tu1;

import de.greenrobot.event.ThreadMode;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Method f69804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ThreadMode f69805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class<?> f69806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f69807d;

    public j(Method method, ThreadMode threadMode, Class<?> cls) {
        this.f69804a = method;
        this.f69805b = threadMode;
        this.f69806c = cls;
    }

    public final synchronized void a() {
        if (this.f69807d == null) {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append(this.f69804a.getDeclaringClass().getName());
            sb2.append('#');
            sb2.append(this.f69804a.getName());
            sb2.append('(');
            sb2.append(this.f69806c.getName());
            this.f69807d = sb2.toString();
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        a();
        j jVar = (j) obj;
        jVar.a();
        return this.f69807d.equals(jVar.f69807d);
    }

    public final int hashCode() {
        return this.f69804a.hashCode();
    }
}
