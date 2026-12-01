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
    public boolean a;

    @Nullable
    public a b;

    @NotNull
    public final ArrayList c;
    public boolean d;

    @NotNull
    public final e e;

    @NotNull
    public final String f;

    public d(@NotNull e taskRunner, @NotNull String name) {
        i.f(taskRunner, "taskRunner");
        i.f(name, "name");
        this.e = taskRunner;
        this.f = name;
        this.c = new ArrayList();
    }

    public final void a() {
        byte[] bArr = wy1.d.a;
        synchronized (this.e) {
            try {
                if (b()) {
                    this.e.d(this);
                }
                l lVar = l.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b() {
        a aVar = this.b;
        if (aVar != null && aVar.d) {
            this.d = true;
        }
        ArrayList arrayList = this.c;
        boolean z = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((a) arrayList.get(size)).d) {
                a aVar2 = (a) arrayList.get(size);
                e eVar = e.h;
                if (e.i.isLoggable(Level.FINE)) {
                    b.a(aVar2, this, "canceled");
                }
                arrayList.remove(size);
                z = true;
            }
        }
        return z;
    }

    public final void c(@NotNull a task, long j) {
        i.f(task, "task");
        synchronized (this.e) {
            if (!this.a) {
                if (e(task, j, false)) {
                    this.e.d(this);
                }
                l lVar = l.a;
            } else if (task.d) {
                e eVar = e.h;
                if (e.i.isLoggable(Level.FINE)) {
                    b.a(task, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                e eVar2 = e.h;
                if (e.i.isLoggable(Level.FINE)) {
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
    public final boolean e(@NotNull a task, long j, boolean z) {
        Iterator it;
        int size;
        String strConcat;
        i.f(task, "task");
        d dVar = task.a;
        if (dVar != this) {
            if (dVar != null) {
                throw new IllegalStateException("task is in multiple queues");
            }
            task.a = this;
        }
        e.b bVar = this.e.g;
        long jNanoTime = System.nanoTime();
        long j2 = jNanoTime + j;
        ArrayList arrayList = this.c;
        int iIndexOf = arrayList.indexOf(task);
        if (iIndexOf == -1) {
            task.b = j2;
            e eVar = e.h;
            if (e.i.isLoggable(Level.FINE)) {
                if (z) {
                    strConcat = "run again after ".concat(b.b(j2 - jNanoTime));
                } else {
                    strConcat = "scheduled after ".concat(b.b(j2 - jNanoTime));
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
                if (((a) it.next()).b - jNanoTime > j) {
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
        } else if (task.b <= j2) {
            e eVar2 = e.h;
            if (e.i.isLoggable(Level.FINE)) {
                b.a(task, this, "already scheduled");
                return false;
            }
        } else {
            arrayList.remove(iIndexOf);
            task.b = j2;
            e eVar3 = e.h;
            if (e.i.isLoggable(Level.FINE)) {
                if (z) {
                    strConcat = "run again after ".concat(b.b(j2 - jNanoTime));
                } else {
                    strConcat = "scheduled after ".concat(b.b(j2 - jNanoTime));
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
                if (((a) it.next()).b - jNanoTime > j) {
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
        byte[] bArr = wy1.d.a;
        synchronized (this.e) {
            try {
                this.a = true;
                if (b()) {
                    this.e.d(this);
                }
                l lVar = l.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NotNull
    public final String toString() {
        return this.f;
    }
}
