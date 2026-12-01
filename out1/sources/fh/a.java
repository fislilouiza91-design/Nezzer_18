package fh;

import android.content.Context;
import android.os.SystemClock;
import com.alibaba.global.verifysdk.widget.CodeInputView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static a f13348i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile String f13351c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Context f13349a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f13350b = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f13352d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile String f13353e = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f13356h = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f13355g = SystemClock.elapsedRealtime();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f13354f = CodeInputView.EMPTY_TEXT + System.currentTimeMillis();

    public static a a() {
        if (f13348i == null) {
            synchronized (a.class) {
                try {
                    if (f13348i == null) {
                        f13348i = new a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f13348i;
    }
}
