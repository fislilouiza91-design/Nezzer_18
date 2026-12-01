package t1;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g implements Callable<k.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f68687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f68688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f68689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f68690d;

    public g(String str, Context context, f fVar, int i12) {
        this.f68687a = str;
        this.f68688b = context;
        this.f68689c = fVar;
        this.f68690d = i12;
    }

    @Override // java.util.concurrent.Callable
    public final k.a call() throws Exception {
        return k.a(this.f68687a, this.f68688b, this.f68689c, this.f68690d);
    }
}
