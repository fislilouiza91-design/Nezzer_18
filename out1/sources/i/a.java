package i;

import android.text.TextUtils;
import com.aliexpress.service.utils.l;
import java.util.Map;
import kb0.e;
import zg0.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a implements c {
    public static String a(Throwable th2, StringBuilder sb2) {
        sb2.append(th2.getMessage());
        return sb2.toString();
    }

    public void onConfigUpdate(String str, Map map) {
        if ("cross_track_switch".equals(str)) {
            String str2 = (String) map.get("should_track");
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            try {
                e.c = Boolean.parseBoolean(str2);
            } catch (Exception e10) {
                l.d("e", e10, new Object[0]);
            }
        }
    }
}
