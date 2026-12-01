package o1;

import android.graphics.Insets;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public static final b f14914e = new b(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f14916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f14917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f14918d;

    @RequiresApi(29)
    public static class a {
        @DoNotInline
        public static Insets a(int i10, int i11, int i12, int i13) {
            return Insets.of(i10, i11, i12, i13);
        }
    }

    public b(int i10, int i11, int i12, int i13) {
        this.f14915a = i10;
        this.f14916b = i11;
        this.f14917c = i12;
        this.f14918d = i13;
    }

    @NonNull
    public static b a(@NonNull b bVar, @NonNull b bVar2) {
        return b(Math.max(bVar.f14915a, bVar2.f14915a), Math.max(bVar.f14916b, bVar2.f14916b), Math.max(bVar.f14917c, bVar2.f14917c), Math.max(bVar.f14918d, bVar2.f14918d));
    }

    @NonNull
    public static b b(int i10, int i11, int i12, int i13) {
        return (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) ? f14914e : new b(i10, i11, i12, i13);
    }

    @NonNull
    @RequiresApi(api = 29)
    public static b c(@NonNull Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    @NonNull
    @RequiresApi(29)
    public final Insets d() {
        return a.a(this.f14915a, this.f14916b, this.f14917c, this.f14918d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f14918d == bVar.f14918d && this.f14915a == bVar.f14915a && this.f14917c == bVar.f14917c && this.f14916b == bVar.f14916b;
    }

    public final int hashCode() {
        return (((((this.f14915a * 31) + this.f14916b) * 31) + this.f14917c) * 31) + this.f14918d;
    }

    @NonNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Insets{left=");
        sb2.append(this.f14915a);
        sb2.append(", top=");
        sb2.append(this.f14916b);
        sb2.append(", right=");
        sb2.append(this.f14917c);
        sb2.append(", bottom=");
        return android.taobao.windvane.webview.c.a(sb2, this.f14918d, '}');
    }
}
