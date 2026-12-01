package au;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.widget.choicebar.CartChoiceBarView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean a(Object obj, Object obj2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1888535499")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1888535499", new Object[]{obj, obj2})).booleanValue();
        }
        if (!(obj instanceof String) || !(obj2 instanceof String)) {
            return false;
        }
        String strTrim = ((String) obj).trim();
        String strTrim2 = ((String) obj2).trim();
        bu.b.d("VersionUtils", "version equal compare: " + strTrim + CartChoiceBarView.spaceAfterAmount + strTrim2);
        return TextUtils.equals(strTrim, strTrim2);
    }

    public static boolean b(Object obj, Object obj2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-782813357")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-782813357", new Object[]{obj, obj2})).booleanValue();
        }
        try {
            if ((obj instanceof String) && (obj2 instanceof String)) {
                String strTrim = ((String) obj).trim();
                String strTrim2 = ((String) obj2).trim();
                bu.b.d("VersionUtils", "version value greaterThan compare: " + strTrim + CartChoiceBarView.spaceAfterAmount + strTrim2);
                String[] strArrSplit = strTrim.split("\\.");
                String[] strArrSplit2 = strTrim2.split("\\.");
                for (int i = 0; i < strArrSplit.length; i++) {
                    if (i < strArrSplit2.length) {
                        if (!strArrSplit[i].equals(strArrSplit2[i])) {
                            if (bu.f.a(strArrSplit[i]) > bu.f.a(strArrSplit2[i])) {
                            }
                        }
                    }
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            bu.b.f("VersionUtils", th.getMessage(), th);
            return false;
        }
    }
}
