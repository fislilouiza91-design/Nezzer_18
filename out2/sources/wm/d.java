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
    public LinkedBlockingQueue d;
    public a e;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            while (true) {
                d dVar = d.this;
                if (dVar.d.isEmpty()) {
                    return;
                }
                TransferItem transferItem = (TransferItem) dVar.d.poll();
                if (transferItem != null) {
                    dVar.a(transferItem.event, transferItem.subscriber);
                }
            }
        }
    }

    @Override // wm.a
    public final boolean b(vm.b bVar) {
        return bVar.d == 2;
    }

    @Override // wm.a
    public final EventStatus d(xm.a aVar, vm.b bVar) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return a(aVar, bVar);
        }
        this.d.offer(new TransferItem(aVar, bVar));
        a aVar2 = this.e;
        if (aVar2.sendMessage(aVar2.obtainMessage())) {
            return EventStatus.SUCCESS;
        }
        throw new EventTransferException("Dispatcher Event Fail");
    }
}
