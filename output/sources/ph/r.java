package ph;

import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicInteger f65705b = new AtomicInteger();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f65706a;

    public static class a implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, androidx.appcompat.view.menu.c.a(r.f65705b.getAndIncrement(), "UtHandlerThread:"));
        }
    }

    public r() {
        this.f65706a = null;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new a());
        this.f65706a = scheduledThreadPoolExecutor;
        scheduledThreadPoolExecutor.setKeepAliveTime(OrderTotalData.PriceReminder.DEFAULT_DURATION_MS, TimeUnit.MILLISECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
    }
}
