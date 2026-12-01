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
    public final int f15417b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f15419d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile int f15416a = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15418c = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HandlerC0180a f15420e = new HandlerC0180a(Looper.getMainLooper());

    /* JADX INFO: renamed from: q6.a$a, reason: collision with other inner class name */
    public class HandlerC0180a extends Handler {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public HandlerC0180a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1390551597")) {
                iSurgeon.surgeon$dispatch("1390551597", new Object[]{this, message});
                return;
            }
            if (message.what == a.this.f15416a) {
                a aVar = a.this;
                int i10 = aVar.f15418c;
                aVar.f15418c = 1 + i10;
                if (i10 >= aVar.f15417b || !aVar.b()) {
                    return;
                }
                a.this.c();
                a.this.d();
            }
        }
    }

    public a(long j10, int i10) {
        this.f15419d = j10;
        this.f15417b = i10;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1225710364")) {
            iSurgeon.surgeon$dispatch("-1225710364", new Object[]{this});
        } else {
            this.f15416a = 0;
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
        HandlerC0180a handlerC0180a = this.f15420e;
        int i10 = this.f15416a + 1;
        this.f15416a = i10;
        handlerC0180a.sendEmptyMessageDelayed(i10, this.f15419d);
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-17886132")) {
            iSurgeon.surgeon$dispatch("-17886132", new Object[]{this});
        } else {
            this.f15418c = 0;
            d();
        }
    }
}
