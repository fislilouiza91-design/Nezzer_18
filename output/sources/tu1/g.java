package tu1;

import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ArrayList f69796d = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f69797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l f69798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f69799c;

    public static g a(l lVar, Object obj) {
        ArrayList arrayList = f69796d;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                if (size <= 0) {
                    g gVar = new g();
                    gVar.f69797a = obj;
                    gVar.f69798b = lVar;
                    return gVar;
                }
                g gVar2 = (g) arrayList.remove(size - 1);
                gVar2.f69797a = obj;
                gVar2.f69798b = lVar;
                gVar2.f69799c = null;
                return gVar2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
