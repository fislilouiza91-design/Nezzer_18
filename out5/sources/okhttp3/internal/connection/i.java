package okhttp3.internal.connection;

import aq0.a0;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import kotlin.collections.r;
import kotlin.l;
import okhttp3.g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i {
    public final long a;
    public final xy1.d b;
    public final a c;
    public final ConcurrentLinkedQueue<h> d;
    public final int e;

    public static final class a extends xy1.a {
        public a(String str) {
            super(str, true);
        }

        @Override // xy1.a
        public final long a() {
            i iVar = i.this;
            long jNanoTime = System.nanoTime();
            int i = 0;
            long j = Long.MIN_VALUE;
            h hVar = null;
            int i2 = 0;
            for (h connection : iVar.d) {
                kotlin.jvm.internal.i.e(connection, "connection");
                synchronized (connection) {
                    try {
                        if (iVar.c(connection, jNanoTime) > 0) {
                            i2++;
                        } else {
                            i++;
                            long j2 = jNanoTime - connection.p;
                            if (j2 > j) {
                                l lVar = l.a;
                                hVar = connection;
                                j = j2;
                            } else {
                                l lVar2 = l.a;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            long j3 = iVar.a;
            if (j < j3 && i <= iVar.e) {
                if (i > 0) {
                    return j3 - j;
                }
                if (i2 > 0) {
                    return j3;
                }
                return -1L;
            }
            kotlin.jvm.internal.i.c(hVar);
            synchronized (hVar) {
                if (!hVar.o.isEmpty()) {
                    return 0L;
                }
                if (hVar.p + j != jNanoTime) {
                    return 0L;
                }
                hVar.i = true;
                iVar.d.remove(hVar);
                Socket socket = hVar.c;
                kotlin.jvm.internal.i.c(socket);
                wy1.d.d(socket);
                if (iVar.d.isEmpty()) {
                    iVar.b.a();
                }
                return 0L;
            }
        }
    }

    public i(@NotNull xy1.e taskRunner, int i, long j, @NotNull TimeUnit timeUnit) {
        kotlin.jvm.internal.i.f(taskRunner, "taskRunner");
        kotlin.jvm.internal.i.f(timeUnit, "timeUnit");
        this.e = i;
        this.a = timeUnit.toNanos(j);
        this.b = taskRunner.e();
        this.c = new a(a0.b(new StringBuilder(), wy1.d.g, " ConnectionPool"));
        this.d = new ConcurrentLinkedQueue<>();
        if (j <= 0) {
            throw new IllegalArgumentException(androidx.credentials.e.b(j, "keepAliveDuration <= 0: ").toString());
        }
    }

    public final boolean a(@NotNull okhttp3.a aVar, @NotNull e call, @Nullable List<g0> list, boolean z) {
        kotlin.jvm.internal.i.f(call, "call");
        Iterator<h> it = this.d.iterator();
        while (true) {
            if (!it.hasNext()) {
                return false;
            }
            h connection = it.next();
            kotlin.jvm.internal.i.e(connection, "connection");
            synchronized (connection) {
                if (z) {
                    if (!(connection.f != null)) {
                    }
                    l lVar = l.a;
                }
                if (connection.j(aVar, list)) {
                    call.a(connection);
                    return true;
                }
                l lVar2 = l.a;
            }
        }
    }

    public final int b() {
        boolean zIsEmpty;
        ConcurrentLinkedQueue<h> concurrentLinkedQueue = this.d;
        int i = 0;
        if ((concurrentLinkedQueue != null) && concurrentLinkedQueue.isEmpty()) {
            return 0;
        }
        for (h it : concurrentLinkedQueue) {
            kotlin.jvm.internal.i.e(it, "it");
            synchronized (it) {
                zIsEmpty = it.o.isEmpty();
            }
            if (zIsEmpty && (i = i + 1) < 0) {
                r.k();
                throw null;
            }
        }
        return i;
    }

    public final int c(h hVar, long j) {
        byte[] bArr = wy1.d.a;
        ArrayList arrayList = hVar.o;
        int i = 0;
        while (i < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                String str = "A connection to " + hVar.r.a.a + " was leaked. Did you forget to close a response body?";
                okhttp3.internal.platform.i.c.getClass();
                okhttp3.internal.platform.i.a.k(((e.b) reference).a, str);
                arrayList.remove(i);
                hVar.i = true;
                if (arrayList.isEmpty()) {
                    hVar.p = j - this.a;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }
}
