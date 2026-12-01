package wm;

import android.os.SystemClock;
import com.alibaba.taffy.bus.EventStatus;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class a {
    public a a;
    public vm.d b;
    public ExecutorService c;

    public a(a aVar) {
        this.a = aVar;
        this.b = aVar.b;
        this.c = aVar.c;
    }

    public final EventStatus a(xm.a aVar, vm.b bVar) {
        SystemClock.elapsedRealtime();
        aVar.getClass();
        try {
            return bVar.f.U(aVar);
        } catch (Throwable th) {
            th.getMessage();
            vm.d dVar = this.b;
            if (dVar.j && !(aVar instanceof xm.b)) {
                dVar.d(new xm.b(aVar));
            }
            return EventStatus.FAIL;
        }
    }

    public abstract boolean b(vm.b bVar);

    public final EventStatus c(xm.a aVar, vm.b bVar) {
        if (b(bVar)) {
            return d(aVar, bVar);
        }
        a aVar2 = this.a;
        return aVar2 != null ? aVar2.c(aVar, bVar) : EventStatus.ABORT;
    }

    public abstract EventStatus d(xm.a aVar, vm.b bVar);
}
