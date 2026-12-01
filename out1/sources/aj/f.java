package aj;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f extends i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.alibaba.felin.core.progress.b f131c;

    public f(com.alibaba.felin.core.progress.b bVar) {
        this.f131c = bVar;
    }

    @Override // aj.i
    public final void a() {
        if (!this.f142a || this.f143b) {
            return;
        }
        com.alibaba.felin.core.progress.b bVar = this.f131c;
        bVar.f9878e = true;
        bVar.f9882i += bVar.f9887n;
        int i10 = bVar.f9880g + 1;
        int[] iArr = bVar.f9886m;
        int length = i10 % iArr.length;
        bVar.f9880g = length;
        bVar.f9879f = iArr[length];
        bVar.f9889p.getCurrentPaint().setColor(bVar.f9879f);
        bVar.f9874a.start();
    }
}
