package dl1;

import androidx.core.app.q;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements g {
    public final String a;
    public final c b;

    public b(Set<d> set, c cVar) {
        this.a = b(set);
        this.b = cVar;
    }

    public static String b(Set<d> set) {
        StringBuilder sb = new StringBuilder();
        Iterator<d> it = set.iterator();
        while (it.hasNext()) {
            d next = it.next();
            sb.append(next.a());
            sb.append('/');
            sb.append(next.b());
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    @Override // dl1.g
    public final String a() {
        Set setUnmodifiableSet;
        c cVar = this.b;
        synchronized (cVar.a) {
            setUnmodifiableSet = Collections.unmodifiableSet(cVar.a);
        }
        boolean zIsEmpty = setUnmodifiableSet.isEmpty();
        String str = this.a;
        if (zIsEmpty) {
            return str;
        }
        StringBuilder sbB = q.b(str, ' ');
        sbB.append(b(cVar.a()));
        return sbB.toString();
    }
}
