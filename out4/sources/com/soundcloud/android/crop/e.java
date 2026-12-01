package com.soundcloud.android.crop;

import com.soundcloud.android.crop.CropImageActivity.a;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements Runnable {
    public final /* synthetic */ CropImageActivity a;

    public class a implements Runnable {
        public final /* synthetic */ CountDownLatch a;

        public a(CountDownLatch countDownLatch) {
            this.a = countDownLatch;
        }

        @Override // java.lang.Runnable
        public final void run() {
            e eVar = e.this;
            if (eVar.a.m.getScale() == 1.0f) {
                eVar.a.m.center();
            }
            this.a.countDown();
        }
    }

    public e(CropImageActivity cropImageActivity) {
        this.a = cropImageActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        CropImageActivity cropImageActivity = this.a;
        cropImageActivity.b.post(new a(countDownLatch));
        try {
            countDownLatch.await();
            cropImageActivity.b.post(new h(cropImageActivity.new a()));
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
