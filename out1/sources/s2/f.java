package s2;

import android.os.Build;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f15719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f15720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f15721c;

    static {
        int i10 = Build.VERSION.SDK_INT;
        f15719a = true;
        f15720b = true;
        f15721c = i10 >= 28;
    }
}
