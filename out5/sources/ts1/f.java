package ts1;

import com.twitter.sdk.android.core.h;
import java.util.Calendar;
import java.util.TimeZone;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f<T extends com.twitter.sdk.android.core.h> {
    public final a a;
    public final qh.a b;
    public final com.twitter.sdk.android.core.f c;
    public final ThreadPoolExecutor d;
    public final h e;

    public static class a {
        public boolean a;
        public long b;
        public final Calendar c = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
    }

    public f(com.twitter.sdk.android.core.f fVar, ThreadPoolExecutor threadPoolExecutor, h hVar) {
        qh.a aVar = new qh.a();
        a aVar2 = new a();
        this.b = aVar;
        this.c = fVar;
        this.d = threadPoolExecutor;
        this.a = aVar2;
        this.e = hVar;
    }
}
