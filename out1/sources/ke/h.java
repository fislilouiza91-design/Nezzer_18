package ke;

import com.alibaba.aliexpress.masonry.track.pojo.TrackStatStrategy;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class h implements OConfigListener {
    public final void onConfigUpdate(String str, Map map) {
        i.f14438m = OrangeConfig.getInstance().getConfig("track_config", "stat_config", (String) null);
        com.aidc.immortal.a.f6247a.getSharedPreferences("com.alibaba.aliexpresshd", 0).edit().putString("stat_config", i.f14438m).apply();
        i.f14435j = TrackStatStrategy.getInstance(i.f14438m);
    }
}
