package mtopsdk.mtop.intf;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();

    public static void a(@NonNull String str, @NonNull String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || Mtop.g(str) == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = a;
        if (concurrentHashMap.containsKey(str2)) {
            return;
        }
        synchronized (b.class) {
            try {
                if (concurrentHashMap.containsKey(str2)) {
                    return;
                }
                concurrentHashMap.put(str2, str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
