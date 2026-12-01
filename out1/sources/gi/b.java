package gi;

import com.alibaba.appmonitor.event.EventType;
import java.util.List;
import java.util.Random;
import ph.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements q.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f13615a = 0;

    static {
        b bVar = new b();
        List<q.a> list = q.f15341b;
        if (list.contains(bVar)) {
            return;
        }
        list.add(bVar);
    }

    public static void a(boolean z10) {
        int i10 = 0;
        ph.e.f("BackgroundTrigger", "isAppOnForeground", Boolean.valueOf(z10));
        if (!z10) {
            EventType[] eventTypeArrValues = EventType.values();
            int length = eventTypeArrValues.length;
            while (i10 < length) {
                EventType eventType = eventTypeArrValues[i10];
                a.e(eventType, eventType.getBackgroundStatisticsInterval());
                i10++;
            }
            a.f();
            return;
        }
        com.alibaba.appmonitor.sample.a aVarD = com.alibaba.appmonitor.sample.a.d();
        aVarD.getClass();
        aVarD.f9314b = new Random().nextInt(10000);
        EventType[] eventTypeArrValues2 = EventType.values();
        int length2 = eventTypeArrValues2.length;
        while (i10 < length2) {
            EventType eventType2 = eventTypeArrValues2[i10];
            a.e(eventType2, eventType2.getForegroundStatisticsInterval());
            i10++;
        }
    }

    @Override // ph.q.a
    public final void onBackground() {
        a(false);
    }

    @Override // ph.q.a
    public final void onForeground() {
        a(true);
    }
}
