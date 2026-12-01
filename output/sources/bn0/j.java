package bn0;

import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile j f6018b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f6019a = new HashSet();

    public static j a() {
        if (f6018b == null) {
            synchronized (j.class) {
                try {
                    if (f6018b == null) {
                        f6018b = new j();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f6018b;
    }
}
