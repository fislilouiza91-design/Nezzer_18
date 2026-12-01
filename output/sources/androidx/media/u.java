package androidx.media;

import android.text.TextUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3629c;

    public u(String str, int i12, int i13) {
        this.f3627a = str;
        this.f3628b = i12;
        this.f3629c = i13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        int i12 = this.f3629c;
        String str = this.f3627a;
        int i13 = this.f3628b;
        if (i13 < 0 || uVar.f3628b < 0) {
            return TextUtils.equals(str, uVar.f3627a) && i12 == uVar.f3629c;
        }
        return TextUtils.equals(str, uVar.f3627a) && i13 == uVar.f3628b && i12 == uVar.f3629c;
    }

    public final int hashCode() {
        return androidx.core.util.b.b(this.f3627a, Integer.valueOf(this.f3629c));
    }
}
