package xi1;

import androidx.annotation.NonNull;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k<T> implements e<Object>, d, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CountDownLatch f73069a = new CountDownLatch(1);

    @Override // xi1.b
    public final void b() {
        this.f73069a.countDown();
    }

    @Override // xi1.d
    public final void onFailure(@NonNull Exception exc) {
        this.f73069a.countDown();
    }

    @Override // xi1.e
    public final void onSuccess(Object obj) {
        this.f73069a.countDown();
    }
}
