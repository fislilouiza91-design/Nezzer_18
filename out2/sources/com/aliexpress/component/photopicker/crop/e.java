package com.aliexpress.component.photopicker.crop;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopicker.crop.CropActivity.a;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ CropActivity a;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ CountDownLatch a;

        public a(CountDownLatch countDownLatch) {
            this.a = countDownLatch;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2105445017")) {
                iSurgeon.surgeon$dispatch("-2105445017", new Object[]{this});
                return;
            }
            e eVar = e.this;
            if (eVar.a.o.getScale() == 1.0f) {
                eVar.a.o.center();
            }
            this.a.countDown();
        }
    }

    public e(CropActivity cropActivity) {
        this.a = cropActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1546602086")) {
            iSurgeon.surgeon$dispatch("-1546602086", new Object[]{this});
            return;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        CropActivity cropActivity = this.a;
        cropActivity.b.post(new a(countDownLatch));
        try {
            countDownLatch.await();
            cropActivity.new a().b();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
