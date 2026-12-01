package ts1;

import com.twitter.sdk.android.core.h;
import java.util.Calendar;
import java.util.TimeZone;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f<T extends com.twitter.sdk.android.core.h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f69692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final qh.a f69693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.twitter.sdk.android.core.f f69694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ThreadPoolExecutor f69695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f69696e;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f69697a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f69698b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Calendar f69699c = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
    }

    public f(com.twitter.sdk.android.core.f fVar, ThreadPoolExecutor threadPoolExecutor, h hVar) {
        qh.a aVar = new qh.a();
        a aVar2 = new a();
        this.f69693b = aVar;
        this.f69694c = fVar;
        this.f69695d = threadPoolExecutor;
        this.f69692a = aVar2;
        this.f69696e = hVar;
    }
}
