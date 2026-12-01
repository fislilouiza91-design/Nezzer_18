package s2;

import android.os.Build;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f67817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f67818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f67819c;

    static {
        int i12 = Build.VERSION.SDK_INT;
        f67817a = true;
        f67818b = true;
        f67819c = i12 >= 28;
    }
}
