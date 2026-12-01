package nu1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a {
    public final String a;
    public final int b;
    public final boolean c;

    public a(String str, int i, boolean z) {
        this.a = str;
        this.b = i;
        this.c = z;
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
        if (this.b != aVar.b || this.c != aVar.c) {
            return false;
        }
        String str = aVar.a;
        String str2 = this.a;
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
        StringBuilder sb = new StringBuilder("ConnectionTarget{address='");
        sb.append(this.a);
        sb.append("', port=");
        sb.append(this.b);
        sb.append(", proxyIp='null', proxyPort=0, isLongLived=");
        return androidx.recyclerview.widget.c.c(sb, this.c, '}');
    }
}
