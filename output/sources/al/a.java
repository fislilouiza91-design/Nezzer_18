package al;

import com.alibaba.motu.crashreporter.IUTCrashCaughtListener;
import com.taobao.android.tcrash.JvmUncaughtCrashListener;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements JvmUncaughtCrashListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IUTCrashCaughtListener f626a;

    public a(IUTCrashCaughtListener iUTCrashCaughtListener) {
        this.f626a = iUTCrashCaughtListener;
    }

    @Override // com.taobao.android.tcrash.JvmUncaughtCrashListener
    public final Map<String, Object> onJvmUncaughtCrash(Thread thread, Throwable th2) {
        return this.f626a.onCrashCaught(thread, th2);
    }
}
