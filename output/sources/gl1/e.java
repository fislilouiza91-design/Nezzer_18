package gl1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final short f53759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final short f53760d;

    public e(g gVar, int i12, int i13) {
        super(gVar);
        this.f53759c = (short) i12;
        this.f53760d = (short) i13;
    }

    @Override // gl1.g
    public final void a(hl1.a aVar, byte[] bArr) {
        aVar.b(this.f53759c, this.f53760d);
    }

    public final String toString() {
        short s12 = this.f53760d;
        return "<" + Integer.toBinaryString((1 << s12) | (((1 << s12) - 1) & this.f53759c) | (1 << s12)).substring(1) + '>';
    }
}
