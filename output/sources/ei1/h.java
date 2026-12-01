package ei1;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
public final class h {
    @KeepForSdk
    public static void a(@NonNull StringBuilder sb2, @NonNull HashMap<String, String> map) {
        sb2.append("{");
        boolean z12 = true;
        for (String str : map.keySet()) {
            if (!z12) {
                sb2.append(",");
            }
            String str2 = map.get(str);
            ah0.a.a("\"", str, "\":", sb2);
            if (str2 == null) {
                sb2.append("null");
            } else {
                ah0.a.a("\"", str2, "\"", sb2);
            }
            z12 = false;
        }
        sb2.append("}");
    }
}
