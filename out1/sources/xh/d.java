package xh;

import com.aliexpress.service.utils.x;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements OConfigListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f16920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zg0.d f16921b;

    public d(String str, zg0.d dVar) {
        this.f16920a = str;
        this.f16921b = dVar;
    }

    public final void onConfigUpdate(String str, Map<String, String> map) {
        String str2 = this.f16920a;
        if (x.a(str2, str)) {
            this.f16921b.onConfigUpdate(OrangeConfig.getInstance().getCustomConfig(str2, (String) null));
        }
    }
}
