package zg0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b implements OConfigListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f75364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f75365b;

    public b(String str, c cVar) {
        this.f75364a = str;
        this.f75365b = cVar;
    }

    @Override // com.taobao.orange.OConfigListener
    public final void onConfigUpdate(String str, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1333545065")) {
            iSurgeon.surgeon$dispatch("1333545065", new Object[]{this, str, map});
            return;
        }
        l.e("Config.ConfigManagerHelper", "onConfigUpdate " + str + " args " + map, new Object[0]);
        String str2 = this.f75364a;
        if (x.a(str2, str)) {
            this.f75365b.onConfigUpdate(str, OrangeConfig.getInstance().getConfigs(str2));
        }
    }
}
