package retrofit2;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Method f67252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<?> f67253b;

    public n(Method method, ArrayList arrayList) {
        this.f67252a = method;
        this.f67253b = Collections.unmodifiableList(arrayList);
    }

    public final String toString() {
        Method method = this.f67252a;
        return String.format("%s.%s() %s", method.getDeclaringClass().getName(), method.getName(), this.f67253b);
    }
}
