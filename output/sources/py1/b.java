package py1;

import android.taobao.windvane.extra.uc.i;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f66065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f66066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f66067c;

    public b(String str) {
        if (str == null || str.trim().length() == 0) {
            throw new IllegalArgumentException("Expression can not be empty");
        }
        this.f66066b = new HashMap(4);
        this.f66065a = new HashMap(4);
        this.f66067c = new HashSet(4);
    }

    public final void a(ry1.a aVar) {
        String str = aVar.f67745c;
        for (char c12 : str.toCharArray()) {
            if (!ry1.a.b(c12)) {
                throw new IllegalArgumentException(i.b("The operator symbol '", str, "' is invalid"));
            }
        }
        this.f66066b.put(aVar.f67745c, aVar);
    }
}
