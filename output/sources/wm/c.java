package wm;

import android.os.Looper;
import com.alibaba.taffy.bus.EventStatus;
import com.alibaba.taffy.bus.dispatcher.TransferItem;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends a implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public LinkedBlockingQueue f72234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AtomicBoolean f72235e;

    @Override // wm.a
    public final boolean b(vm.b bVar) {
        return bVar.f71572d == 3;
    }

    @Override // wm.a
    public final EventStatus d(xm.a aVar, vm.b bVar) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            this.f72234d.offer(new TransferItem(aVar, bVar));
            if (this.f72235e.compareAndSet(false, true)) {
                this.f72231c.execute(this);
            }
        } else {
            a(aVar, bVar);
        }
        return EventStatus.SUCCESS;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicBoolean atomicBoolean = this.f72235e;
        while (atomicBoolean.get()) {
            try {
                TransferItem transferItem = (TransferItem) this.f72234d.take();
                if (transferItem != null) {
                    a(transferItem.event, transferItem.subscriber);
                }
            } catch (Exception e12) {
                atomicBoolean.set(false);
                e12.getMessage();
                return;
            }
        }
    }
}
