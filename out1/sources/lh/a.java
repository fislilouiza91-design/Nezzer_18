package lh;

import com.aliexpress.android.aesearch.category.module.categorynav.d;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f14607c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Thread.UncaughtExceptionHandler f14608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<b> f14609b;

    static {
        a aVar = new a();
        aVar.f14609b = d.b();
        f14607c = aVar;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th2) {
        List<b> list = this.f14609b;
        for (int i10 = 0; i10 < list.size(); i10++) {
            try {
                list.get(i10).b();
            } catch (Throwable unused) {
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f14608a;
                if (uncaughtExceptionHandler != null) {
                    uncaughtExceptionHandler.uncaughtException(thread, th2);
                    return;
                }
                return;
            }
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.f14608a;
        if (uncaughtExceptionHandler2 != null) {
            uncaughtExceptionHandler2.uncaughtException(thread, th2);
        }
    }
}
