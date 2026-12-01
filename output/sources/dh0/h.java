package dh0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f51326a = new b(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f51327b;

    public interface a {
        void c();
    }

    public class b extends Handler {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            a aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-908741108")) {
                iSurgeon.surgeon$dispatch("-908741108", new Object[]{this, message});
            } else if (message.what == 1 && (aVar = h.this.f51327b) != null) {
                aVar.c();
            }
        }
    }

    public final void a(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1659165176")) {
            iSurgeon.surgeon$dispatch("-1659165176", new Object[]{this, aVar});
            return;
        }
        this.f51327b = aVar;
        b bVar = this.f51326a;
        bVar.removeMessages(1);
        bVar.sendEmptyMessageDelayed(1, 500);
    }
}
