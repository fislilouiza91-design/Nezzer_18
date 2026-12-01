package eg1;

import android.app.Activity;
import android.os.Handler;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k {
    public static boolean i = false;
    public androidx.collection.a a;
    public androidx.collection.a b;
    public Handler c;
    public boolean d;
    public long e;
    public long f;
    public Activity g;
    public boolean h;

    public final void a(boolean z) {
        String str = z ? "webp" : "jpg";
        this.b.put("type", "base64-" + str);
    }
}
