package wm;

import android.os.Looper;
import com.alibaba.taffy.bus.EventStatus;
import com.alibaba.taffy.bus.dispatcher.TransferItem;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends a implements Runnable {
    public LinkedBlockingQueue d;
    public AtomicBoolean e;

    @Override // wm.a
    public final boolean b(vm.b bVar) {
        return bVar.d == 3;
    }

    @Override // wm.a
    public final EventStatus d(xm.a aVar, vm.b bVar) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            this.d.offer(new TransferItem(aVar, bVar));
            if (this.e.compareAndSet(false, true)) {
                this.c.execute(this);
            }
        } else {
            a(aVar, bVar);
        }
        return EventStatus.SUCCESS;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicBoolean atomicBoolean = this.e;
        while (atomicBoolean.get()) {
            try {
                TransferItem transferItem = (TransferItem) this.d.take();
                if (transferItem != null) {
                    a(transferItem.event, transferItem.subscriber);
                }
            } catch (Exception e) {
                atomicBoolean.set(false);
                e.getMessage();
                return;
            }
        }
    }
}
