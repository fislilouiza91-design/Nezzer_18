package eg1;

import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                k kVar = (k) this.b;
                if (!kVar.g.isFinishing()) {
                    xf1.f.a.d("SearchResultPage_New", kVar.a, kVar.b);
                    break;
                }
                break;
            default:
                ((FutureTask) this.b).run();
                break;
        }
    }
}
