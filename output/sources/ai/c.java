package ai;

import com.alibaba.android.umbrella.link.UMLinkLogInterface;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a<UMLinkLogInterface> f585a;

    static {
        a<UMLinkLogInterface> aVar = new a<>();
        aVar.f584b = UMLinkLogInterface.class;
        f585a = aVar;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v4, types: [T, java.lang.Object] */
    public static UMLinkLogInterface a() {
        a<UMLinkLogInterface> aVar = f585a;
        if (aVar.f583a == null) {
            synchronized (a.class) {
                try {
                    if (aVar.f583a == null) {
                        aVar.f583a = a.a(aVar.f584b);
                        if (aVar.f583a == null) {
                            aVar.f583a = new b();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return aVar.f583a;
    }
}
