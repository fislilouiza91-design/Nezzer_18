package ei1;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.taobao.analysis.v3.Constants;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
public final class h {
    @KeepForSdk
    public static void a(@NonNull StringBuilder sb, @NonNull HashMap<String, String> map) {
        sb.append("{");
        boolean z = true;
        for (String str : map.keySet()) {
            if (!z) {
                sb.append(Constants.Symbol.COMMA);
            }
            String str2 = map.get(str);
            ah0.a.a("\"", str, "\":", sb);
            if (str2 == null) {
                sb.append("null");
            } else {
                ah0.a.a("\"", str2, "\"", sb);
            }
            z = false;
        }
        sb.append("}");
    }
}
