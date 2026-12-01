package rl1;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f67528b = new b(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f67529c = new b(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f67530d = new b(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f67531e = new b(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f67532f = new b(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f67533a;

    public b(int i12) {
        this.f67533a = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && b.class == obj.getClass() && this.f67533a == ((b) obj).f67533a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f67533a)});
    }
}
