package ci;

import com.taobao.orange.OrangeConfig;
import com.taobao.orange.OrangeConfigListenerV1;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements OrangeConfigListenerV1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f6745a;

    public a(b bVar) {
        this.f6745a = bVar;
    }

    @Override // com.taobao.orange.OrangeConfigListenerV1
    public final void onConfigUpdate(String str, boolean z12) {
        b bVar = this.f6745a;
        bVar.getClass();
        Map<String, String> configs = OrangeConfig.getInstance().getConfigs("umbrella_trace2");
        ConcurrentHashMap concurrentHashMap = bVar.f6746a;
        concurrentHashMap.clear();
        if (configs == null) {
            return;
        }
        concurrentHashMap.putAll(configs);
    }
}
