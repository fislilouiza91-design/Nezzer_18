package py1;

import android.taobao.windvane.extra.uc.i;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {
    public final HashMap a;
    public final HashMap b;
    public final HashSet c;

    public b(String str) {
        if (str == null || str.trim().length() == 0) {
            throw new IllegalArgumentException("Expression can not be empty");
        }
        this.b = new HashMap(4);
        this.a = new HashMap(4);
        this.c = new HashSet(4);
    }

    public final void a(ry1.a aVar) {
        String str = aVar.c;
        for (char c : str.toCharArray()) {
            if (!ry1.a.b(c)) {
                throw new IllegalArgumentException(i.b("The operator symbol '", str, "' is invalid"));
            }
        }
        this.b.put(aVar.c, aVar);
    }
}
