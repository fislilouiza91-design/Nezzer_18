package nr0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-361191172")) {
            return (String) iSurgeon.surgeon$dispatch("-361191172", new Object[0]);
        }
        int iB = ((b(TimeZone.getTimeZone("GMT")) - b(TimeZone.getDefault())) / 60) / 60;
        if (iB >= 0) {
            return androidx.core.util.c.a(new StringBuilder("GMT+"), ":00", iB < 10 ? androidx.appcompat.view.menu.c.a(iB, "0") : Integer.valueOf(iB));
        }
        int i12 = -iB;
        return androidx.core.util.c.a(new StringBuilder("GMT-"), ":00", i12 < 10 ? androidx.appcompat.view.menu.c.a(i12, "0") : Integer.valueOf(i12));
    }

    public static int b(TimeZone timeZone) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1077051600")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1077051600", new Object[]{0, 0, 0, timeZone})).intValue();
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(timeZone);
        calendar.add(5, 0);
        calendar.set(11, 0);
        calendar.set(13, 0);
        calendar.set(12, 0);
        calendar.set(14, 0);
        return (int) (calendar.getTimeInMillis() / 1000);
    }
}
