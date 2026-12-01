package ci;

import com.taobao.orange.OrangeConfig;
import com.taobao.orange.OrangeConfigListenerV1;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements OrangeConfigListenerV1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f4731a;

    public a(b bVar) {
        this.f4731a = bVar;
    }

    public final void onConfigUpdate(String str, boolean z10) {
        b bVar = this.f4731a;
        bVar.getClass();
        Map configs = OrangeConfig.getInstance().getConfigs("umbrella_trace2");
        ConcurrentHashMap concurrentHashMap = bVar.f4732a;
        concurrentHashMap.clear();
        if (configs == null) {
            return;
        }
        concurrentHashMap.putAll(configs);
    }
}
