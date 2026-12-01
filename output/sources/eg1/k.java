package eg1;

import android.app.Activity;
import android.os.Handler;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f52220i = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.collection.a f52221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.collection.a f52222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Handler f52223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f52224d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f52225e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f52226f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Activity f52227g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f52228h;

    public final void a(boolean z12) {
        String str = z12 ? "webp" : "jpg";
        this.f52222b.put("type", "base64-" + str);
    }
}
