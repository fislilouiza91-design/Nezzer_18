package t1;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i implements Callable<k.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f15951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f15952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f15953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f15954d;

    public i(String str, Context context, f fVar, int i10) {
        this.f15951a = str;
        this.f15952b = context;
        this.f15953c = fVar;
        this.f15954d = i10;
    }

    @Override // java.util.concurrent.Callable
    public final k.a call() throws Exception {
        try {
            return k.a(this.f15951a, this.f15952b, this.f15953c, this.f15954d);
        } catch (Throwable unused) {
            return new k.a(-3);
        }
    }
}
