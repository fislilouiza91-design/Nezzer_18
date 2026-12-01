package pl1;

import android.content.Context;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class y {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final y f65872e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference<Context> f65873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f65874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f65875c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g0 f65876d;

    static {
        y yVar = new y();
        yVar.f65874b = false;
        yVar.f65875c = false;
        f65872e = yVar;
    }

    public final Context a() {
        return this.f65873a.get();
    }
}
