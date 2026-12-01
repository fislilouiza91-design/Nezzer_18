package oh1;

import android.content.Context;
import com.google.android.datatransport.runtime.time.Monotonic;
import com.google.android.datatransport.runtime.time.WallTime;
import javax.inject.Inject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f64314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vh1.a f64315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final vh1.a f64316c;

    @Inject
    public h(Context context, @WallTime vh1.a aVar, @Monotonic vh1.a aVar2) {
        this.f64314a = context;
        this.f64315b = aVar;
        this.f64316c = aVar2;
    }
}
