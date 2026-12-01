package uk1;

import java.util.concurrent.ThreadPoolExecutor;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadPoolExecutor f70742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("this")
    public final androidx.collection.a f70743b = new androidx.collection.a();

    public p(ThreadPoolExecutor threadPoolExecutor) {
        this.f70742a = threadPoolExecutor;
    }
}
