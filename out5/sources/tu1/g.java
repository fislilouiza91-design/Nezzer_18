package tu1;

import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g {
    public static final ArrayList d = new ArrayList();
    public Object a;
    public l b;
    public g c;

    public static g a(l lVar, Object obj) {
        ArrayList arrayList = d;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                if (size <= 0) {
                    g gVar = new g();
                    gVar.a = obj;
                    gVar.b = lVar;
                    return gVar;
                }
                g gVar2 = (g) arrayList.remove(size - 1);
                gVar2.a = obj;
                gVar2.b = lVar;
                gVar2.c = null;
                return gVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
