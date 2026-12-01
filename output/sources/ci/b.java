package ci;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.umbrella.link.m;
import com.taobao.orange.OrangeConfig;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f6746a;

    public b() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f6746a = concurrentHashMap;
        OrangeConfig.getInstance().registerListener(new String[]{"umbrella_trace2"}, new a(this));
        Map<String, String> configs = OrangeConfig.getInstance().getConfigs("umbrella_trace2");
        concurrentHashMap.clear();
        if (configs == null) {
            return;
        }
        concurrentHashMap.putAll(configs);
    }

    @NonNull
    public final String a(@Nullable String str, @NonNull String str2) {
        String str3;
        if (!m.a(str)) {
            ConcurrentHashMap concurrentHashMap = this.f6746a;
            if (concurrentHashMap.containsKey(str) && (str3 = (String) concurrentHashMap.get(str)) != null) {
                return str3;
            }
        }
        return str2;
    }
}
