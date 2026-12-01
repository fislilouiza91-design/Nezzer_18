package xi1;

import androidx.annotation.NonNull;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f73098a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayDeque f73099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f73100c;

    public final void a(@NonNull w wVar) {
        synchronized (this.f73098a) {
            try {
                if (this.f73099b == null) {
                    this.f73099b = new ArrayDeque();
                }
                this.f73099b.add(wVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b(@NonNull g gVar) {
        w wVar;
        synchronized (this.f73098a) {
            if (this.f73099b != null && !this.f73100c) {
                this.f73100c = true;
                while (true) {
                    synchronized (this.f73098a) {
                        try {
                            wVar = (w) this.f73099b.poll();
                            if (wVar == null) {
                                this.f73100c = false;
                                return;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    wVar.a(gVar);
                }
            }
        }
    }
}
