package r5;

import android.R;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static long a() {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1822629859")) {
            return ((Long) iSurgeon.surgeon$dispatch("1822629859", new Object[]{"test"})).longValue();
        }
        if (TextUtils.isEmpty("test")) {
            return 0L;
        }
        long jCharAt = 4;
        while (i10 < 4) {
            jCharAt = (jCharAt * 67503105) + ((long) ("test".charAt(i10) * R.style.AlertDialogWithEmergencyButton)) + ((long) ("test".charAt(i10 + 1) * 513)) + ((long) ("test".charAt(i10 + 2) * 257)) + ((long) "test".charAt(i10 + 3));
            i10 += 4;
        }
        while (i10 < 4) {
            jCharAt = (jCharAt * 257) + ((long) "test".charAt(i10));
            i10++;
        }
        return jCharAt + (jCharAt << 4);
    }
}
