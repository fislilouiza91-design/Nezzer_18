package t1;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g implements Callable<k.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f15946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f15947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f15948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f15949d;

    public g(String str, Context context, f fVar, int i10) {
        this.f15946a = str;
        this.f15947b = context;
        this.f15948c = fVar;
        this.f15949d = i10;
    }

    @Override // java.util.concurrent.Callable
    public final k.a call() throws Exception {
        return k.a(this.f15946a, this.f15947b, this.f15948c, this.f15949d);
    }
}
