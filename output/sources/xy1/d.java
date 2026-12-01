package xy1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f73485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public a f73486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final ArrayList f73487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f73488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final e f73489e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f73490f;

    public d(@NotNull e taskRunner, @NotNull String name) {
        i.f(taskRunner, "taskRunner");
        i.f(name, "name");
        this.f73489e = taskRunner;
        this.f73490f = name;
        this.f73487c = new ArrayList();
    }

    public final void a() {
        byte[] bArr = wy1.d.f72604a;
        synchronized (this.f73489e) {
            try {
                if (b()) {
                    this.f73489e.d(this);
                }
                l lVar = l.f58020a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean b() {
        a aVar = this.f73486b;
        if (aVar != null && aVar.f73483d) {
            this.f73488d = true;
        }
        ArrayList arrayList = this.f73487c;
        boolean z12 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((a) arrayList.get(size)).f73483d) {
                a aVar2 = (a) arrayList.get(size);
                e eVar = e.f73491h;
                if (e.f73492i.isLoggable(Level.FINE)) {
                    b.a(aVar2, this, "canceled");
                }
                arrayList.remove(size);
                z12 = true;
            }
        }
        return z12;
    }

    public final void c(@NotNull a task, long j12) {
        i.f(task, "task");
        synchronized (this.f73489e) {
            if (!this.f73485a) {
                if (e(task, j12, false)) {
                    this.f73489e.d(this);
                }
                l lVar = l.f58020a;
            } else if (task.f73483d) {
                e eVar = e.f73491h;
                if (e.f73492i.isLoggable(Level.FINE)) {
                    b.a(task, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                e eVar2 = e.f73491h;
                if (e.f73492i.isLoggable(Level.FINE)) {
                    b.a(task, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x004e  */
    /* JADX WARN: Code duplicated, block: B:20:0x005a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0073  */
    /* JADX WARN: Code duplicated, block: B:28:0x0081 A[LOOP:0: B:23:0x006d->B:28:0x0081, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0086  */
    /* JADX WARN: Code duplicated, block: B:34:0x008f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0084 A[EDGE_INSN: B:39:0x0084->B:30:0x0084 BREAK  A[LOOP:0: B:23:0x006d->B:28:0x0081], SYNTHETIC] */
    public final boolean e(@NotNull a task, long j12, boolean z12) {
        Iterator it;
        int size;
        String strConcat;
        i.f(task, "task");
        d dVar = task.f73480a;
        if (dVar != this) {
            if (dVar != null) {
                throw new IllegalStateException("task is in multiple queues");
            }
            task.f73480a = this;
        }
        e.b bVar = this.f73489e.f73500g;
        long jNanoTime = System.nanoTime();
        long j13 = jNanoTime + j12;
        ArrayList arrayList = this.f73487c;
        int iIndexOf = arrayList.indexOf(task);
        if (iIndexOf == -1) {
            task.f73481b = j13;
            e eVar = e.f73491h;
            if (e.f73492i.isLoggable(Level.FINE)) {
                if (z12) {
                    strConcat = "run again after ".concat(b.b(j13 - jNanoTime));
                } else {
                    strConcat = "scheduled after ".concat(b.b(j13 - jNanoTime));
                }
                b.a(task, this, strConcat);
            }
            it = arrayList.iterator();
            size = 0;
            while (true) {
                if (it.hasNext()) {
                    size = -1;
                    break;
                }
                if (((a) it.next()).f73481b - jNanoTime > j12) {
                    break;
                }
                size++;
            }
            if (size == -1) {
                size = arrayList.size();
            }
            arrayList.add(size, task);
            if (size == 0) {
                return true;
            }
        } else if (task.f73481b <= j13) {
            e eVar2 = e.f73491h;
            if (e.f73492i.isLoggable(Level.FINE)) {
                b.a(task, this, "already scheduled");
                return false;
            }
        } else {
            arrayList.remove(iIndexOf);
            task.f73481b = j13;
            e eVar3 = e.f73491h;
            if (e.f73492i.isLoggable(Level.FINE)) {
                if (z12) {
                    strConcat = "run again after ".concat(b.b(j13 - jNanoTime));
                } else {
                    strConcat = "scheduled after ".concat(b.b(j13 - jNanoTime));
                }
                b.a(task, this, strConcat);
            }
            it = arrayList.iterator();
            size = 0;
            while (true) {
                if (it.hasNext()) {
                    size = -1;
                    break;
                }
                if (((a) it.next()).f73481b - jNanoTime > j12) {
                    break;
                    break;
                }
                size++;
            }
            if (size == -1) {
                size = arrayList.size();
            }
            arrayList.add(size, task);
            if (size == 0) {
                return true;
            }
        }
        return false;
    }

    public final void f() {
        byte[] bArr = wy1.d.f72604a;
        synchronized (this.f73489e) {
            try {
                this.f73485a = true;
                if (b()) {
                    this.f73489e.d(this);
                }
                l lVar = l.f58020a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @NotNull
    public final String toString() {
        return this.f73490f;
    }
}
