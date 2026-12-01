package td0;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SuppressLint({"SimpleDateFormat"})
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String a(Context context, Long l12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "431015304")) {
            return (String) iSurgeon.surgeon$dispatch("431015304", new Object[]{context, l12});
        }
        long j12 = 86400000;
        long jLongValue = l12.longValue() / j12;
        Long lValueOf = Long.valueOf(jLongValue);
        long j13 = j12 * jLongValue;
        long j14 = 3600000;
        long jLongValue2 = (l12.longValue() - j13) / j14;
        Long lValueOf2 = Long.valueOf(jLongValue2);
        long j15 = j14 * jLongValue2;
        long j16 = 60000;
        long jLongValue3 = ((l12.longValue() - j13) - j15) / j16;
        Long lValueOf3 = Long.valueOf(jLongValue3);
        long j17 = j16 * jLongValue3;
        long j18 = 1000;
        long jLongValue4 = (((l12.longValue() - j13) - j15) - j17) / j18;
        Long lValueOf4 = Long.valueOf(jLongValue4);
        long jLongValue5 = (((l12.longValue() - j13) - j15) - j17) - (jLongValue4 * j18);
        StringBuilder sb2 = new StringBuilder();
        if (jLongValue > 0) {
            sb2.append(lValueOf);
            sb2.append(context.getString(2131890181));
        }
        if (jLongValue2 > 0) {
            sb2.append(lValueOf2);
            sb2.append(context.getString(2131890185));
        }
        if (jLongValue3 > 0) {
            sb2.append(lValueOf3);
            sb2.append(context.getString(2131890189));
        }
        if (jLongValue4 > 0) {
            sb2.append(lValueOf4);
            sb2.append(context.getString(2131890193));
        }
        if (jLongValue5 > 0) {
            sb2.append(jLongValue5);
            sb2.append(context.getString(2131890188));
        }
        return sb2.toString();
    }

    public static String b(FragmentActivity fragmentActivity, long j12) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1767250951")) {
            return (String) iSurgeon.surgeon$dispatch("-1767250951", new Object[]{fragmentActivity, Long.valueOf(j12)});
        }
        if (j12 == 0) {
            return "";
        }
        if (String.valueOf(j12).length() <= 10) {
            j12 *= 1000;
        }
        Date date = new Date(j12);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-78775483") ? ((Boolean) iSurgeon2.surgeon$dispatch("-78775483", new Object[]{date})).booleanValue() : d("yyyy-MM-dd", date)) {
            return fragmentActivity.getString(2131890210);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "471811612")) {
            zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("471811612", new Object[]{date})).booleanValue();
        } else {
            Calendar calendar = Calendar.getInstance();
            int i12 = calendar.get(3);
            calendar.setTime(date);
            zBooleanValue = calendar.get(3) == i12;
        }
        if (zBooleanValue) {
            return fragmentActivity.getString(2131890197);
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon4, "1888029796") ? ((Boolean) iSurgeon4.surgeon$dispatch("1888029796", new Object[]{date})).booleanValue() : d("yyyy-MM", date) ? fragmentActivity.getString(2131890196) : new SimpleDateFormat(fragmentActivity.getString(2131890198)).format(date);
    }

    public static String c(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-74429450")) {
            return (String) iSurgeon.surgeon$dispatch("-74429450", new Object[]{Long.valueOf(j12)});
        }
        return j12 < 1000 ? "00:01" : new SimpleDateFormat("mm:ss").format(new Date(j12));
    }

    public static boolean d(String str, Date date) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "176646829")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("176646829", new Object[]{date, str})).booleanValue();
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str);
        return simpleDateFormat.format(date).equals(simpleDateFormat.format(new Date()));
    }
}
