package xl0;

import android.graphics.Color;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static int a(int i12, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "226289106")) {
            return ((Integer) iSurgeon.surgeon$dispatch("226289106", new Object[]{str, Integer.valueOf(i12)})).intValue();
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                String[] strArrSplit = str.split("\\|");
                if (strArrSplit.length == 1) {
                    return Color.parseColor(str);
                }
                if (strArrSplit.length > 1) {
                    return Color.parseColor(strArrSplit[0]);
                }
            } catch (Exception e12) {
                l.c("SafeParser", e12.getMessage(), new Object[0]);
            }
        }
        return i12;
    }
}
