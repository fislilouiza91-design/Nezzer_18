package om;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static Map<String, String> a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2083939606")) {
            return (Map) iSurgeon.surgeon$dispatch("-2083939606", new Object[]{str});
        }
        String[] strArrSplit = str.split(ContainerUtils.FIELD_DELIMITER);
        HashMap map = new HashMap(strArrSplit.length);
        for (String str2 : strArrSplit) {
            String[] strArrSplit2 = str2.split("=");
            map.put(strArrSplit2[0], strArrSplit2[1]);
        }
        return map;
    }

    public static String b(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1059332910")) {
            return (String) iSurgeon.surgeon$dispatch("1059332910", new Object[]{map});
        }
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(String.format("%s=%s", entry.getKey(), String.valueOf(entry.getValue())));
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon2, "-334825204") ? (String) iSurgeon2.surgeon$dispatch("-334825204", new Object[]{arrayList, ContainerUtils.FIELD_DELIMITER}) : TextUtils.join(ContainerUtils.FIELD_DELIMITER, arrayList);
    }
}
