package anet.channel.statist;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "net_error_detect")
public class NetErrorDetect extends StatObject {

    @Dimension
    public String host;

    @Dimension
    public String ip;

    @Dimension
    public HashSet<String> falcoIdsSet = new HashSet<>();

    @Dimension
    public HashMap<String, String> detectResultMap = new HashMap<>();

    @Dimension
    public String falcoIds = CodeInputView.EMPTY_TEXT;

    @Dimension
    public String detectResult = CodeInputView.EMPTY_TEXT;

    public String getDetectResultStr() {
        HashMap<String, String> map = this.detectResultMap;
        if (map != null && !map.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject();
                for (String str : this.detectResultMap.keySet()) {
                    jSONObject.put(str, this.detectResultMap.get(str));
                }
                return jSONObject.toString();
            } catch (Exception unused) {
            }
        }
        return "{}";
    }

    public String getFalcoIdsStr() {
        HashSet<String> hashSet = this.falcoIdsSet;
        if (hashSet == null || hashSet.isEmpty()) {
            return CodeInputView.EMPTY_TEXT;
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = this.falcoIdsSet.iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (it.hasNext()) {
                sb2.append(",");
            }
        }
        return sb2.toString();
    }
}
