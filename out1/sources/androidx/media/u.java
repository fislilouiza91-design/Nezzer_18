package androidx.media;

import android.text.TextUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3101c;

    public u(String str, int i10, int i11) {
        this.f3099a = str;
        this.f3100b = i10;
        this.f3101c = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        int i10 = this.f3101c;
        String str = this.f3099a;
        int i11 = this.f3100b;
        if (i11 < 0 || uVar.f3100b < 0) {
            return TextUtils.equals(str, uVar.f3099a) && i10 == uVar.f3101c;
        }
        return TextUtils.equals(str, uVar.f3099a) && i11 == uVar.f3100b && i10 == uVar.f3101c;
    }

    public final int hashCode() {
        return androidx.core.util.b.b(this.f3099a, Integer.valueOf(this.f3101c));
    }
}
