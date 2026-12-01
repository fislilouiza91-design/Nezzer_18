package gl1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends g {
    public final short c;
    public final short d;

    public a(g gVar, int i, int i2) {
        super(gVar);
        this.c = (short) i;
        this.d = (short) i2;
    }

    @Override // gl1.g
    public final void a(hl1.a aVar, byte[] bArr) {
        int i = 0;
        while (true) {
            short s = this.d;
            if (i >= s) {
                return;
            }
            if (i == 0 || (i == 31 && s <= 62)) {
                aVar.b(31, 5);
                if (s > 62) {
                    aVar.b(s - 31, 16);
                } else if (i == 0) {
                    aVar.b(Math.min((int) s, 31), 5);
                } else {
                    aVar.b(s - 31, 5);
                }
            }
            aVar.b(bArr[this.c + i], 8);
            i++;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("<");
        short s = this.c;
        sb.append((int) s);
        sb.append("::");
        sb.append((s + this.d) - 1);
        sb.append('>');
        return sb.toString();
    }
}
