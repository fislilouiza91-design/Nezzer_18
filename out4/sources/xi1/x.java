package xi1;

import androidx.annotation.NonNull;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class x {
    public final Object a = new Object();
    public ArrayDeque b;
    public boolean c;

    public final void a(@NonNull w wVar) {
        synchronized (this.a) {
            try {
                if (this.b == null) {
                    this.b = new ArrayDeque();
                }
                this.b.add(wVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(@NonNull g gVar) {
        w wVar;
        synchronized (this.a) {
            if (this.b != null && !this.c) {
                this.c = true;
                while (true) {
                    synchronized (this.a) {
                        try {
                            wVar = (w) this.b.poll();
                            if (wVar == null) {
                                this.c = false;
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    wVar.a(gVar);
                }
            }
        }
    }
}
