package t30;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final AtomicBoolean a = new AtomicBoolean(false);

    public static String a(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "470625508") ? (String) iSurgeon.surgeon$dispatch("470625508", new Object[]{Long.valueOf(j)}) : e().format(new Date(j));
    }

    public static String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-859939367")) {
            return (String) iSurgeon.surgeon$dispatch("-859939367", new Object[0]);
        }
        try {
            if (c()) {
                return f() != null ? "us_west" : "us_west_degraded";
            }
            return "local";
        } catch (Throwable unused) {
            return "local";
        }
    }

    public static boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1971803751")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1971803751", new Object[0])).booleanValue();
        }
        try {
            return PopLayer.m() != null && PopLayer.m().w();
        } catch (Throwable unused) {
        }
    }

    public static void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-18003710")) {
            iSurgeon.surgeon$dispatch("-18003710", new Object[]{str});
            return;
        }
        try {
            if (a.compareAndSet(false, true)) {
                System.err.println("GlobalHouyiSdk, FatigueDateUtil.degradeToDeviceLocal, " + str);
            }
        } catch (Throwable unused) {
        }
    }

    public static SimpleDateFormat e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2040696680")) {
            return (SimpleDateFormat) iSurgeon.surgeon$dispatch("2040696680", new Object[0]);
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        try {
            TimeZone timeZoneF = f();
            if (timeZoneF == null) {
                return simpleDateFormat;
            }
            simpleDateFormat.setTimeZone(timeZoneF);
            return simpleDateFormat;
        } catch (Throwable th) {
            f.h("FatigueDateUtil.newDayFormatter.error.", th);
            return new SimpleDateFormat("yyyy-MM-dd");
        }
    }

    public static TimeZone f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1186622474")) {
            return (TimeZone) iSurgeon.surgeon$dispatch("1186622474", new Object[0]);
        }
        if (!c()) {
            return null;
        }
        try {
            TimeZone timeZone = TimeZone.getTimeZone("America/Los_Angeles");
            if ("America/Los_Angeles".equals(timeZone.getID())) {
                return timeZone;
            }
            d("tzMissing, got=" + timeZone.getID());
            return null;
        } catch (Throwable th) {
            d("resolveError, " + th);
            return null;
        }
    }
}
