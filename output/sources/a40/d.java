package a40;

import android.net.Uri;
import com.aliexpress.adc.adapter.prerender.s;
import java.io.Serializable;
import o61.g0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Serializable f71b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f72c;

    public /* synthetic */ d(int i12, Serializable serializable, Object obj) {
        this.f70a = i12;
        this.f72c = obj;
        this.f71b = serializable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f70a) {
            case 0:
                g.c((g) this.f72c, (String) this.f71b);
                break;
            case 1:
                s.b((Uri) this.f72c, (String) this.f71b);
                break;
            default:
                g0.k((m61.f) this.f72c, (Exception) this.f71b);
                break;
        }
    }

    public /* synthetic */ d(Uri uri, String str) {
        this.f70a = 1;
        this.f71b = str;
        this.f72c = uri;
    }
}
