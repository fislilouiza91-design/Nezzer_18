package aj;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f extends i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.alibaba.felin.core.progress.b f591c;

    public f(com.alibaba.felin.core.progress.b bVar) {
        this.f591c = bVar;
    }

    @Override // aj.i
    public final void a() {
        if (!this.f602a || this.f603b) {
            return;
        }
        com.alibaba.felin.core.progress.b bVar = this.f591c;
        bVar.f11987e = true;
        bVar.f11991i += bVar.f11996n;
        int i12 = bVar.f11989g + 1;
        int[] iArr = bVar.f11995m;
        int length = i12 % iArr.length;
        bVar.f11989g = length;
        bVar.f11988f = iArr[length];
        bVar.f11998p.getCurrentPaint().setColor(bVar.f11988f);
        bVar.f11983a.start();
    }
}
