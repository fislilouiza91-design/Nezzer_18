package ou1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g extends nu1.a {
    public final boolean d;

    public g(String str, int i, boolean z) {
        super(str, i, true);
        this.d = z;
    }

    @Override // nu1.a
    public final nu1.d a(iu1.c cVar) {
        return this.c ? new d(cVar, this) : new d(cVar, this);
    }

    @Override // nu1.a
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && super.equals(obj) && this.d == ((g) obj).d;
    }
}
