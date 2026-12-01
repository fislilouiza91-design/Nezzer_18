package wl1;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h {

    public static class a<TResult> implements vl1.d, vl1.e<TResult> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CountDownLatch f72228a = new CountDownLatch(1);

        @Override // vl1.d
        public final void onFailure(Exception exc) {
            this.f72228a.countDown();
        }

        @Override // vl1.e
        public final void onSuccess(TResult tresult) {
            this.f72228a.countDown();
        }
    }
}
