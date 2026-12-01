package ye1;

import androidx.credentials.d1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public int a;
    public String b;
    public int c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (this.a == aVar.a && this.c == aVar.c) {
            return this.b.equals(aVar.b);
        }
        return false;
    }

    public final int hashCode() {
        return d1.a(this.a * 31, 31, this.b) + this.c;
    }
}
