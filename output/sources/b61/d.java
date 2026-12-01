package b61;

import android.os.SystemClock;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.TaskStats;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class d<T> implements d61.b<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f5645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d61.a<T> f5646d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d61.d f5647e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f5648f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f<T> f5649g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile hc.c f5650h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile int f5651i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TaskStats f5652j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f5653k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final a f5654l;

    public class a extends ThreadLocal<Boolean> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // java.lang.ThreadLocal
        public final Boolean initialValue() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "442940506")) {
                return (Boolean) iSurgeon.surgeon$dispatch("442940506", new Object[]{this});
            }
            return null;
        }
    }

    public class b implements d61.f.d<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // d61.f.d
        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-438789258") ? ((Integer) iSurgeon.surgeon$dispatch("-438789258", new Object[]{this})).intValue() : d.this.f5643a;
        }

        @Override // d61.f.a
        public final T run(d61.f.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-555447335")) {
                return (T) iSurgeon.surgeon$dispatch("-555447335", new Object[]{this, bVar});
            }
            d dVar = d.this;
            dVar.f5654l.set(Boolean.TRUE);
            long jUptimeMillis = SystemClock.uptimeMillis();
            TaskStats taskStats = dVar.f5652j;
            taskStats.executeTime = jUptimeMillis;
            dVar.h((d61.f.e) bVar);
            taskStats.executeEndTime = SystemClock.uptimeMillis();
            return null;
        }
    }

    public static final class c extends d61.d.a {
    }

    public d() {
        this(-1);
    }

    @Override // d61.b
    public final void a(d61.a<T> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1707899502")) {
            iSurgeon.surgeon$dispatch("1707899502", new Object[]{this, aVar});
        }
    }

    @Override // d61.b
    public void b(d61.a<T> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-551837881")) {
            iSurgeon.surgeon$dispatch("-551837881", new Object[]{this, aVar});
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-787315139")) {
            iSurgeon.surgeon$dispatch("-787315139", new Object[]{this});
            return;
        }
        d61.a<T> aVar = this.f5646d;
        if (aVar == null || !this.f5653k) {
            return;
        }
        aVar.cancel();
    }

    public final void d(f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1254740516")) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1490292251")) {
        } else {
            this.f5649g = fVar;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-817715327")) {
            return;
        }
        if (this.f5651i != 0) {
            int i12 = this.f5651i;
            if (i12 == 1) {
                throw new IllegalStateException("Cannot execute task: the task is already running.");
            }
            if (i12 == 2 || i12 == 3 || i12 == 4) {
                throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
            }
        }
        this.f5651i = 1;
        this.f5652j.scheduleExecuteTime = SystemClock.uptimeMillis();
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "913588373")) {
            iSurgeon4.surgeon$dispatch("913588373", new Object[]{this});
        } else {
            i(this.f5645c, this);
        }
    }

    public final T e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1275122869") ? (T) iSurgeon.surgeon$dispatch("1275122869", new Object[]{this}) : (T) this.f5650h;
    }

    public final int f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "252477173") ? ((Integer) iSurgeon.surgeon$dispatch("252477173", new Object[]{this})).intValue() : this.f5644b;
    }

    public final int g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "951628990") ? ((Integer) iSurgeon.surgeon$dispatch("951628990", new Object[]{this})).intValue() : this.f5651i;
    }

    public abstract void h(d61.f.e eVar);

    public final void i(d61.f.a aVar, d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1100683957")) {
            iSurgeon.surgeon$dispatch("-1100683957", new Object[]{this, aVar, dVar});
            return;
        }
        d61.d dVarB = this.f5647e;
        c cVar = this.f5648f;
        if (dVarB == null) {
            dVarB = d61.e.b();
        }
        if (cVar == null) {
            throw new RuntimeException("priority should be specified before execution");
        }
        this.f5652j.submitTime = SystemClock.uptimeMillis();
        this.f5646d = dVarB.c(aVar, dVar, cVar);
    }

    public final void j(boolean z12, hc.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "936774115")) {
            iSurgeon.surgeon$dispatch("936774115", new Object[]{this, Boolean.valueOf(z12), cVar});
            return;
        }
        this.f5652j.scheduleFinishTime = SystemClock.uptimeMillis();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1201231217")) {
            iSurgeon2.surgeon$dispatch("1201231217", new Object[]{this, Boolean.valueOf(z12), cVar});
            return;
        }
        this.f5651i = z12 ? 2 : 3;
        d61.a<T> aVar = this.f5646d;
        if (aVar != null && aVar.isCancelled()) {
            this.f5651i = 4;
        }
        this.f5652j.status = this.f5651i;
        this.f5650h = cVar;
        f<T> fVar = this.f5649g;
        if (fVar == null) {
            return;
        }
        Boolean bool = this.f5654l.get();
        if (bool == null || !bool.booleanValue()) {
            i(new e((hc.d) this, fVar), null);
            return;
        }
        this.f5652j.taskDoneCallbackTime = SystemClock.uptimeMillis();
        fVar.onTaskDone(this);
        this.f5652j.taskDoneCallbackEndTime = SystemClock.uptimeMillis();
    }

    public final void k(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1520935419")) {
        } else {
            this.f5648f = cVar;
        }
    }

    public final void l(d61.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "175900011")) {
        } else {
            this.f5647e = dVar;
        }
    }

    public d(int i12) {
        this.f5643a = 2;
        this.f5651i = 0;
        TaskStats taskStats = new TaskStats();
        this.f5652j = taskStats;
        this.f5653k = true;
        this.f5654l = new a();
        taskStats.createTime = SystemClock.uptimeMillis();
        taskStats.id = i12;
        this.f5644b = i12;
        this.f5645c = new b();
    }
}
