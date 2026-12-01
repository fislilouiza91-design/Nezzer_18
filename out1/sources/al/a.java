package al;

import com.alibaba.motu.crashreporter.IUTCrashCaughtListener;
import com.taobao.android.tcrash.JvmUncaughtCrashListener;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements JvmUncaughtCrashListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IUTCrashCaughtListener f144a;

    public a(IUTCrashCaughtListener iUTCrashCaughtListener) {
        this.f144a = iUTCrashCaughtListener;
    }

    public final Map<String, Object> onJvmUncaughtCrash(Thread thread, Throwable th2) {
        return this.f144a.onCrashCaught(thread, th2);
    }
}
