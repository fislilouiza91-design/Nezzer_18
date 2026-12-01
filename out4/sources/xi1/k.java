package xi1;

import androidx.annotation.NonNull;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k<T> implements e<Object>, d, b {
    public final CountDownLatch a = new CountDownLatch(1);

    @Override // xi1.b
    public final void b() {
        this.a.countDown();
    }

    @Override // xi1.d
    public final void onFailure(@NonNull Exception exc) {
        this.a.countDown();
    }

    @Override // xi1.e
    public final void onSuccess(Object obj) {
        this.a.countDown();
    }
}
