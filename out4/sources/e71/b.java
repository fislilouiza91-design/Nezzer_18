package e71;

import com.aliexpress.track.TrackHelper;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class b implements OConfigListener {
    public final void onConfigUpdate(String str, Map map) {
        if ("app_config".equals(str)) {
            TrackHelper.c = "true".equals(OrangeConfig.getInstance().getConfig("app_config", "firebase_event_switch", "false"));
        }
    }
}
