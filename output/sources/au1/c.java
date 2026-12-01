package au1;

import android.util.LruCache;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f5203b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LruCache<String, String> f5204a;

    static {
        int iMin = (int) Math.min(1048576, Runtime.getRuntime().maxMemory() / 50);
        c cVar = new c();
        cVar.f5204a = new LruCache<>(iMin);
        f5203b = cVar;
    }
}
