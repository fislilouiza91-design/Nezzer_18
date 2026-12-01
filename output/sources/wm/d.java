package wm;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.alibaba.taffy.bus.EventStatus;
import com.alibaba.taffy.bus.dispatcher.TransferItem;
import com.alibaba.taffy.bus.exception.EventTransferException;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d extends wm.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public LinkedBlockingQueue f72236d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f72237e;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            while (true) {
                d dVar = d.this;
                if (dVar.f72236d.isEmpty()) {
                    return;
                }
                TransferItem transferItem = (TransferItem) dVar.f72236d.poll();
                if (transferItem != null) {
                    dVar.a(transferItem.event, transferItem.subscriber);
                }
            }
        }
    }

    @Override // wm.a
    public final boolean b(vm.b bVar) {
        return bVar.f71572d == 2;
    }

    @Override // wm.a
    public final EventStatus d(xm.a aVar, vm.b bVar) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return a(aVar, bVar);
        }
        this.f72236d.offer(new TransferItem(aVar, bVar));
        a aVar2 = this.f72237e;
        if (aVar2.sendMessage(aVar2.obtainMessage())) {
            return EventStatus.SUCCESS;
        }
        throw new EventTransferException("Dispatcher Event Fail");
    }
}
