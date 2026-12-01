package ye1;

import androidx.credentials.d1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f74216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f74217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f74218c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f74216a == aVar.f74216a && this.f74218c == aVar.f74218c) {
            return this.f74217b.equals(aVar.f74217b);
        }
        return false;
    }

    public final int hashCode() {
        return d1.a(this.f74216a * 31, 31, this.f74217b) + this.f74218c;
    }
}
