package nu1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f63399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f63400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f63401c;

    public a(String str, int i12, boolean z12) {
        this.f63399a = str;
        this.f63400b = i12;
        this.f63401c = z12;
    }

    public abstract d a(iu1.c cVar);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f63400b != aVar.f63400b || this.f63401c != aVar.f63401c) {
            return false;
        }
        String str = aVar.f63399a;
        String str2 = this.f63399a;
        if (str2 != null) {
            if (!str2.equals(str)) {
                return false;
            }
        } else if (str != null) {
            return false;
        }
        return true;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ConnectionTarget{address='");
        sb2.append(this.f63399a);
        sb2.append("', port=");
        sb2.append(this.f63400b);
        sb2.append(", proxyIp='null', proxyPort=0, isLongLived=");
        return androidx.recyclerview.widget.c.c(sb2, this.f63401c, '}');
    }
}
