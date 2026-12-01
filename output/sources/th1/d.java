package th1;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import java.io.Closeable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@WorkerThread
public interface d extends Closeable {
    void H(Iterable<g> iterable);

    @Nullable
    b N(nh1.j jVar, nh1.m mVar);

    Iterable R(nh1.j jVar);

    int cleanUp();

    long g0(nh1.s sVar);

    void m(Iterable<g> iterable);

    Iterable<nh1.s> q();

    void w(long j12, nh1.j jVar);

    boolean x(nh1.j jVar);
}
