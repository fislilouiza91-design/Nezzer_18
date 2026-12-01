package zm1;

import android.os.Handler;
import android.os.Message;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.fragment.MessageListFragment;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i extends Handler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public WeakReference<c> a;
    public WeakReference<MessageListFragment> b;

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        WeakReference<c> weakReference;
        c cVar;
        WeakReference<MessageListFragment> weakReference2;
        MessageListFragment messageListFragment;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1019030279")) {
            iSurgeon.surgeon$dispatch("1019030279", new Object[]{this, message});
            return;
        }
        if (message == null || message.what <= 0 || (weakReference = this.a) == null || (cVar = weakReference.get()) == null) {
            return;
        }
        int i = message.what;
        if (i == 1) {
            int i2 = message.arg1;
            if (i2 < 0) {
                return;
            }
            cVar.notifyItemRangeChanged(i2, 1);
            return;
        }
        if (i == 2 && (weakReference2 = this.b) != null && (messageListFragment = weakReference2.get()) != null && (message.obj instanceof String)) {
            messageListFragment.V2().setInputText(messageListFragment.V2().getInputText().toString() + message.obj);
        }
    }
}
