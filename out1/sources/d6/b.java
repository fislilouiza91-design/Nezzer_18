package d6;

import android.os.Handler;
import android.os.Looper;
import android.util.LruCache;
import androidx.annotation.NonNull;
import b6.e;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b<ExposeKey, ExposeData> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f12806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LruCache<ExposeKey, b6.b.a<ExposeData>> f12807b;

    public b() {
        Handler handler = new Handler(Looper.getMainLooper());
        LruCache<ExposeKey, b6.b.a<ExposeData>> lruCache = new LruCache<>(8);
        this.f12806a = handler;
        this.f12807b = lruCache;
    }

    @NonNull
    public final e<ExposeKey, ExposeData> a(@NonNull c6.a<ExposeKey, ExposeData> aVar, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "184061178")) {
            return (e) iSurgeon.surgeon$dispatch("184061178", new Object[]{this, aVar, Long.valueOf(j10)});
        }
        a.C0105a c0105a = new a.C0105a();
        if (j10 > 0) {
            c0105a.c(j10);
        }
        c0105a.f(aVar).h(aVar).d(this.f12806a).b(this.f12807b).g(aVar).e(aVar);
        return c0105a.a();
    }
}
