package q71;

import android.app.Application;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile g f66307c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Application f66308a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HashMap f66309b;

    public static g a() {
        if (f66307c == null) {
            synchronized (g.class) {
                try {
                    if (f66307c == null) {
                        f66307c = new g();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f66307c;
    }
}
