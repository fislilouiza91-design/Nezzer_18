package r5;

import android.text.TextUtils;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static long a(String[] strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1883314825")) {
            return ((Long) iSurgeon.surgeon$dispatch("1883314825", new Object[]{strArr})).longValue();
        }
        long j10 = -1;
        if (strArr != null && strArr.length >= 1) {
            if (strArr.length == 1) {
                try {
                    return Long.valueOf(strArr[0]).longValue();
                } catch (NumberFormatException unused) {
                    return -1L;
                }
            }
            long jLongValue = -1;
            for (String str : strArr) {
                try {
                    jLongValue = Long.valueOf(str).longValue();
                } catch (NumberFormatException unused2) {
                }
                if (jLongValue > j10) {
                    j10 = jLongValue;
                }
            }
        }
        return j10;
    }

    public static boolean b(AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1198015539")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1198015539", new Object[]{aHETemplateItem})).booleanValue();
        }
        return (aHETemplateItem == null || TextUtils.isEmpty(aHETemplateItem.name) || aHETemplateItem.version <= -1) ? false : true;
    }

    public static boolean c(AHETemplateItem aHETemplateItem, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1301598377")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1301598377", new Object[]{str, aHETemplateItem})).booleanValue();
        }
        return b(aHETemplateItem) && !TextUtils.isEmpty(str);
    }
}
