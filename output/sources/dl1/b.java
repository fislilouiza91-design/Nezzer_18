package dl1;

import androidx.core.app.q;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f51383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f51384b;

    public b(Set<d> set, c cVar) {
        this.f51383a = b(set);
        this.f51384b = cVar;
    }

    public static String b(Set<d> set) {
        StringBuilder sb2 = new StringBuilder();
        Iterator<d> it = set.iterator();
        while (it.hasNext()) {
            d next = it.next();
            sb2.append(next.a());
            sb2.append('/');
            sb2.append(next.b());
            if (it.hasNext()) {
                sb2.append(' ');
            }
        }
        return sb2.toString();
    }

    @Override // dl1.g
    public final String a() {
        Set setUnmodifiableSet;
        c cVar = this.f51384b;
        synchronized (cVar.f51386a) {
            setUnmodifiableSet = Collections.unmodifiableSet(cVar.f51386a);
        }
        boolean zIsEmpty = setUnmodifiableSet.isEmpty();
        String str = this.f51383a;
        if (zIsEmpty) {
            return str;
        }
        StringBuilder sbB = q.b(str, ' ');
        sbB.append(b(cVar.a()));
        return sbB.toString();
    }
}
