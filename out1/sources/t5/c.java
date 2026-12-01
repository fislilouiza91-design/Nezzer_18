package t5;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f16092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f16093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CopyOnWriteArrayList f16094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f16095d;

    public static class a extends Handler {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<c> f16096a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f16097b;

        public final void a(long j10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "277175141")) {
                iSurgeon.surgeon$dispatch("277175141", new Object[]{this, Long.valueOf(j10)});
            } else {
                this.f16097b = j10;
            }
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1656194840")) {
                iSurgeon.surgeon$dispatch("1656194840", new Object[]{this, message});
                return;
            }
            c cVar = this.f16096a.get();
            if (cVar == null || cVar.f16092a) {
                return;
            }
            cVar.c();
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f16097b;
            long j10 = cVar.f16095d;
            sendMessageDelayed(obtainMessage(1), j10 - (jElapsedRealtime % j10));
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2142133345")) {
            iSurgeon.surgeon$dispatch("2142133345", new Object[]{this});
        } else {
            this.f16092a = true;
            this.f16093b.removeMessages(1);
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1001471252")) {
            iSurgeon.surgeon$dispatch("1001471252", new Object[]{this});
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f16094c;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
        }
        a();
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1678852991")) {
            iSurgeon.surgeon$dispatch("1678852991", new Object[]{this});
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f16094c;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() == 0) {
            a();
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (b bVar : this.f16094c) {
            int i10 = (int) ((jElapsedRealtime - bVar.f16090c) / bVar.f16089b);
            if (i10 >= bVar.f16091d + 1) {
                bVar.f16088a.onTimerCallback();
                bVar.f16091d = i10;
            }
        }
    }

    public final void d(t5.a aVar, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1289905282")) {
            iSurgeon.surgeon$dispatch("-1289905282", new Object[]{this, aVar, Long.valueOf(j10)});
            return;
        }
        if (aVar == null || j10 <= 0) {
            return;
        }
        if (this.f16094c == null) {
            this.f16094c = new CopyOnWriteArrayList();
        }
        Iterator it = this.f16094c.iterator();
        while (it.hasNext()) {
            if (((b) it.next()).f16088a == aVar) {
                return;
            }
        }
        b bVar = new b();
        bVar.f16088a = aVar;
        long j11 = this.f16095d;
        if (j10 <= j11) {
            j10 = j11;
        }
        bVar.f16089b = j10;
        bVar.f16090c = SystemClock.elapsedRealtime();
        this.f16094c.add(bVar);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1647566189")) {
            iSurgeon2.surgeon$dispatch("1647566189", new Object[]{this});
            return;
        }
        if (this.f16092a) {
            this.f16092a = false;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            a aVar2 = this.f16093b;
            aVar2.a(jElapsedRealtime);
            aVar2.sendMessage(aVar2.obtainMessage(1));
        }
    }

    public final void e(t5.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1870038241")) {
            iSurgeon.surgeon$dispatch("-1870038241", new Object[]{this, aVar});
            return;
        }
        if (aVar == null) {
            return;
        }
        CopyOnWriteArrayList<b> copyOnWriteArrayList = this.f16094c;
        if (copyOnWriteArrayList == null) {
            a();
            return;
        }
        for (b bVar : copyOnWriteArrayList) {
            if (bVar.f16088a == aVar) {
                this.f16094c.remove(bVar);
                break;
            }
        }
        if (this.f16094c.size() == 0) {
            a();
        }
    }
}
