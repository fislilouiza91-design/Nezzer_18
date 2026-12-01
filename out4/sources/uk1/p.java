package uk1;

import java.util.concurrent.ThreadPoolExecutor;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p {
    public final ThreadPoolExecutor a;

    @GuardedBy("this")
    public final androidx.collection.a b = new androidx.collection.a();

    public p(ThreadPoolExecutor threadPoolExecutor) {
        this.a = threadPoolExecutor;
    }
}
