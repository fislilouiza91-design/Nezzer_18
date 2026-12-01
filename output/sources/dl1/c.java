package dl1;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile c f51385b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f51386a = new HashSet();

    public final Set<d> a() {
        Set<d> setUnmodifiableSet;
        synchronized (this.f51386a) {
            setUnmodifiableSet = Collections.unmodifiableSet(this.f51386a);
        }
        return setUnmodifiableSet;
    }
}
