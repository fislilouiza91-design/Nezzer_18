package ou1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h extends nu1.a {
    public final String d;
    public final String e;

    public h(String str, int i, String str2, String str3) {
        super(str, i, false);
        this.d = str2;
        this.e = str3;
    }

    @Override // nu1.a
    public final nu1.d a(iu1.c cVar) {
        e eVar = new e(this);
        eVar.d = null;
        eVar.e = this.d.startsWith("https://");
        return eVar;
    }

    @Override // nu1.a
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h) || !super.equals(obj)) {
            return false;
        }
        h hVar = (h) obj;
        String str = this.d;
        if (str == null ? hVar.d != null : !str.equals(hVar.d)) {
            return false;
        }
        String str2 = this.e;
        String str3 = hVar.e;
        if (str2 != null) {
            return str2.equals(str3);
        }
        return str3 == null;
    }
}
