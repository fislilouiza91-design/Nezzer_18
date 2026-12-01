package q6;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f66241b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f66243d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile int f66240a = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f66242c = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HandlerC0864a f66244e = new HandlerC0864a(Looper.getMainLooper());

    /* JADX INFO: renamed from: q6.a$a, reason: collision with other inner class name */
    public class HandlerC0864a extends Handler {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public HandlerC0864a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1390551597")) {
                iSurgeon.surgeon$dispatch("1390551597", new Object[]{this, message});
                return;
            }
            if (message.what == a.this.f66240a) {
                a aVar = a.this;
                int i12 = aVar.f66242c;
                aVar.f66242c = 1 + i12;
                if (i12 >= aVar.f66241b || !aVar.b()) {
                    return;
                }
                a.this.c();
                a.this.d();
            }
        }
    }

    public a(long j12, int i12) {
        this.f66243d = j12;
        this.f66241b = i12;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1225710364")) {
            iSurgeon.surgeon$dispatch("-1225710364", new Object[]{this});
        } else {
            this.f66240a = 0;
        }
    }

    public abstract boolean b();

    public abstract void c();

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "502432884")) {
            iSurgeon.surgeon$dispatch("502432884", new Object[]{this});
            return;
        }
        HandlerC0864a handlerC0864a = this.f66244e;
        int i12 = this.f66240a + 1;
        this.f66240a = i12;
        handlerC0864a.sendEmptyMessageDelayed(i12, this.f66243d);
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-17886132")) {
            iSurgeon.surgeon$dispatch("-17886132", new Object[]{this});
        } else {
            this.f66242c = 0;
            d();
        }
    }
}
