package t1;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i implements Callable<k.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f68692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f68693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f68694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f68695d;

    public i(String str, Context context, f fVar, int i12) {
        this.f68692a = str;
        this.f68693b = context;
        this.f68694c = fVar;
        this.f68695d = i12;
    }

    @Override // java.util.concurrent.Callable
    public final k.a call() throws Exception {
        try {
            return k.a(this.f68692a, this.f68693b, this.f68694c, this.f68695d);
        } catch (Throwable unused) {
            return new k.a(-3);
        }
    }
}
