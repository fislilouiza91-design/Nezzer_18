package gl1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final short f53751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final short f53752d;

    public a(g gVar, int i12, int i13) {
        super(gVar);
        this.f53751c = (short) i12;
        this.f53752d = (short) i13;
    }

    @Override // gl1.g
    public final void a(hl1.a aVar, byte[] bArr) {
        int i12 = 0;
        while (true) {
            short s12 = this.f53752d;
            if (i12 >= s12) {
                return;
            }
            if (i12 == 0 || (i12 == 31 && s12 <= 62)) {
                aVar.b(31, 5);
                if (s12 > 62) {
                    aVar.b(s12 - 31, 16);
                } else if (i12 == 0) {
                    aVar.b(Math.min((int) s12, 31), 5);
                } else {
                    aVar.b(s12 - 31, 5);
                }
            }
            aVar.b(bArr[this.f53751c + i12], 8);
            i12++;
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("<");
        short s12 = this.f53751c;
        sb2.append((int) s12);
        sb2.append("::");
        sb2.append((s12 + this.f53752d) - 1);
        sb2.append('>');
        return sb2.toString();
    }
}
