package xh;

import com.aliexpress.service.utils.x;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements OConfigListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f73021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zg0.d f73022b;

    public d(String str, zg0.d dVar) {
        this.f73021a = str;
        this.f73022b = dVar;
    }

    @Override // com.taobao.orange.OConfigListener
    public final void onConfigUpdate(String str, Map<String, String> map) {
        String str2 = this.f73021a;
        if (x.a(str2, str)) {
            this.f73022b.onConfigUpdate(OrangeConfig.getInstance().getCustomConfig(str2, null));
        }
    }
}
