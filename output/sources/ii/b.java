package ii;

import com.alibaba.appmonitor.pool.Reusable;
import java.util.HashSet;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b<T extends Reusable> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicLong f55988e = new AtomicLong(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AtomicLong f55989f = new AtomicLong(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicLong f55990a = new AtomicLong(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicLong f55991b = new AtomicLong(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConcurrentLinkedQueue<T> f55992c = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashSet f55993d = new HashSet();
}
