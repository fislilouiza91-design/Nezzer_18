package ai;

import com.alibaba.android.umbrella.link.UMLinkLogInterface;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a<UMLinkLogInterface> f126a;

    static {
        a<UMLinkLogInterface> aVar = new a<>();
        aVar.f125b = UMLinkLogInterface.class;
        f126a = aVar;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v4, types: [T, java.lang.Object] */
    public static UMLinkLogInterface a() {
        a<UMLinkLogInterface> aVar = f126a;
        if (aVar.f124a == null) {
            synchronized (a.class) {
                try {
                    if (aVar.f124a == null) {
                        aVar.f124a = a.a(aVar.f125b);
                        if (aVar.f124a == null) {
                            aVar.f124a = new b();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return aVar.f124a;
    }
}
