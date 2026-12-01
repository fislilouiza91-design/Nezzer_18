package u;

import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e extends FutureTask<j> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f16241a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(i iVar, i iVar2) {
        super(iVar);
        this.f16241a = iVar2;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        this.f16241a.f16262c.getClass();
        super.done();
    }
}
