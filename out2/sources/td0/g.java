package td0;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SuppressLint({"SimpleDateFormat"})
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String a(Context context, Long l) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "431015304")) {
            return (String) iSurgeon.surgeon$dispatch("431015304", new Object[]{context, l});
        }
        long j = 86400000;
        long jLongValue = l.longValue() / j;
        Long lValueOf = Long.valueOf(jLongValue);
        long j2 = j * jLongValue;
        long j3 = 3600000;
        long jLongValue2 = (l.longValue() - j2) / j3;
        Long lValueOf2 = Long.valueOf(jLongValue2);
        long j4 = j3 * jLongValue2;
        long j5 = 60000;
        long jLongValue3 = ((l.longValue() - j2) - j4) / j5;
        Long lValueOf3 = Long.valueOf(jLongValue3);
        long j6 = j5 * jLongValue3;
        long jLongValue4 = ((l.longValue() - j2) - j4) - j6;
        long j7 = SecExceptionCode.SEC_ERROR_ATLAS_ENC;
        long j8 = jLongValue4 / j7;
        Long lValueOf4 = Long.valueOf(j8);
        long jLongValue5 = (((l.longValue() - j2) - j4) - j6) - (j8 * j7);
        StringBuilder sb = new StringBuilder();
        if (jLongValue > 0) {
            sb.append(lValueOf);
            sb.append(context.getString(2131890181));
        }
        if (jLongValue2 > 0) {
            sb.append(lValueOf2);
            sb.append(context.getString(2131890185));
        }
        if (jLongValue3 > 0) {
            sb.append(lValueOf3);
            sb.append(context.getString(2131890189));
        }
        if (j8 > 0) {
            sb.append(lValueOf4);
            sb.append(context.getString(2131890193));
        }
        if (jLongValue5 > 0) {
            sb.append(jLongValue5);
            sb.append(context.getString(2131890188));
        }
        return sb.toString();
    }

    public static String b(FragmentActivity fragmentActivity, long j) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1767250951")) {
            return (String) iSurgeon.surgeon$dispatch("-1767250951", new Object[]{fragmentActivity, Long.valueOf(j)});
        }
        if (j == 0) {
            return InitSecurityBridge.BLANK_STRING;
        }
        if (String.valueOf(j).length() <= 10) {
            j *= 1000;
        }
        Date date = new Date(j);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-78775483") ? ((Boolean) iSurgeon2.surgeon$dispatch("-78775483", new Object[]{date})).booleanValue() : d("yyyy-MM-dd", date)) {
            return fragmentActivity.getString(2131890210);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "471811612")) {
            zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("471811612", new Object[]{date})).booleanValue();
        } else {
            Calendar calendar = Calendar.getInstance();
            int i = calendar.get(3);
            calendar.setTime(date);
            zBooleanValue = calendar.get(3) == i;
        }
        if (zBooleanValue) {
            return fragmentActivity.getString(2131890197);
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon4, "1888029796") ? ((Boolean) iSurgeon4.surgeon$dispatch("1888029796", new Object[]{date})).booleanValue() : d("yyyy-MM", date) ? fragmentActivity.getString(2131890196) : new SimpleDateFormat(fragmentActivity.getString(2131890198)).format(date);
    }

    public static String c(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-74429450")) {
            return (String) iSurgeon.surgeon$dispatch("-74429450", new Object[]{Long.valueOf(j)});
        }
        return j < 1000 ? "00:01" : new SimpleDateFormat("mm:ss").format(new Date(j));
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
