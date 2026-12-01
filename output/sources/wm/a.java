package wm;

import android.os.SystemClock;
import com.alibaba.taffy.bus.EventStatus;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f72229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public vm.d f72230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ExecutorService f72231c;

    public a(a aVar) {
        this.f72229a = aVar;
        this.f72230b = aVar.f72230b;
        this.f72231c = aVar.f72231c;
    }

    public final EventStatus a(xm.a aVar, vm.b bVar) {
        SystemClock.elapsedRealtime();
        aVar.getClass();
        try {
            return bVar.f71574f.U(aVar);
        } catch (Throwable th2) {
            th2.getMessage();
            vm.d dVar = this.f72230b;
            if (dVar.f71584j && !(aVar instanceof xm.b)) {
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
        a aVar2 = this.f72229a;
        return aVar2 != null ? aVar2.c(aVar, bVar) : EventStatus.ABORT;
    }

    public abstract EventStatus d(xm.a aVar, vm.b bVar);
}
