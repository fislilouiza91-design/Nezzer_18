package d3;

import android.util.Pair;
import anet.channel.detect.LimitedQueue;
import anet.channel.util.ALog;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ArrayList f12763d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ArrayList f12764e = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile LimitedQueue<Pair<Long, Long>> f12765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile LimitedQueue<Pair<Long, Long>> f12766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile String f12767c;

    public final void a(long j10, String str) {
        LimitedQueue<Pair<Long, Long>> limitedQueue;
        if (anet.channel.b.W0() && f12763d.contains(2) && f12764e.contains(str) && j10 > 0) {
            try {
                if ("guide-acs.m.taobao.com".equalsIgnoreCase(str)) {
                    limitedQueue = this.f12765a;
                } else {
                    limitedQueue = "msgacs.m.taobao.com".equalsIgnoreCase(str) ? this.f12766b : null;
                }
                if (limitedQueue == null) {
                    return;
                }
                ALog.e("awcn.RTTDetector", "[recordRTT]", null, "host", str, "rtt", Long.valueOf(j10));
                limitedQueue.add(Pair.create(Long.valueOf(System.currentTimeMillis()), Long.valueOf(j10)));
            } catch (Throwable unused) {
                ALog.e("awcn.RTTDetector", "[recordRTT]error", null, new Object[0]);
            }
        }
    }
}
