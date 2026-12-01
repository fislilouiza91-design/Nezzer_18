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
    public boolean f68913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f68914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CopyOnWriteArrayList f68915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f68916d;

    public static class a extends Handler {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<c> f68917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f68918b;

        public final void a(long j12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "277175141")) {
                iSurgeon.surgeon$dispatch("277175141", new Object[]{this, Long.valueOf(j12)});
            } else {
                this.f68918b = j12;
            }
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1656194840")) {
                iSurgeon.surgeon$dispatch("1656194840", new Object[]{this, message});
                return;
            }
            c cVar = this.f68917a.get();
            if (cVar == null || cVar.f68913a) {
                return;
            }
            cVar.c();
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f68918b;
            long j12 = cVar.f68916d;
            sendMessageDelayed(obtainMessage(1), j12 - (jElapsedRealtime % j12));
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2142133345")) {
            iSurgeon.surgeon$dispatch("2142133345", new Object[]{this});
        } else {
            this.f68913a = true;
            this.f68914b.removeMessages(1);
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1001471252")) {
            iSurgeon.surgeon$dispatch("1001471252", new Object[]{this});
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f68915c;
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
        CopyOnWriteArrayList copyOnWriteArrayList = this.f68915c;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() == 0) {
            a();
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (b bVar : this.f68915c) {
            int i12 = (int) ((jElapsedRealtime - bVar.f68911c) / bVar.f68910b);
            if (i12 >= bVar.f68912d + 1) {
                bVar.f68909a.onTimerCallback();
                bVar.f68912d = i12;
            }
        }
    }

    public final void d(t5.a aVar, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1289905282")) {
            iSurgeon.surgeon$dispatch("-1289905282", new Object[]{this, aVar, Long.valueOf(j12)});
            return;
        }
        if (aVar == null || j12 <= 0) {
            return;
        }
        if (this.f68915c == null) {
            this.f68915c = new CopyOnWriteArrayList();
        }
        Iterator it = this.f68915c.iterator();
        while (it.hasNext()) {
            if (((b) it.next()).f68909a == aVar) {
                return;
            }
        }
        b bVar = new b();
        bVar.f68909a = aVar;
        long j13 = this.f68916d;
        if (j12 <= j13) {
            j12 = j13;
        }
        bVar.f68910b = j12;
        bVar.f68911c = SystemClock.elapsedRealtime();
        this.f68915c.add(bVar);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1647566189")) {
            iSurgeon2.surgeon$dispatch("1647566189", new Object[]{this});
            return;
        }
        if (this.f68913a) {
            this.f68913a = false;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            a aVar2 = this.f68914b;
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
        CopyOnWriteArrayList<b> copyOnWriteArrayList = this.f68915c;
        if (copyOnWriteArrayList == null) {
            a();
            return;
        }
        for (b bVar : copyOnWriteArrayList) {
            if (bVar.f68909a == aVar) {
                this.f68915c.remove(bVar);
                break;
            }
        }
        if (this.f68915c.size() == 0) {
            a();
        }
    }
}
