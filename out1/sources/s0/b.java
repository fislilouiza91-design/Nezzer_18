package s0;

import com.alibaba.analytics.core.model.Log;
import com.taobao.zcache.config.IZCacheUpdate;
import r0.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class b implements IZCacheUpdate {
    public void firstUpdateCount(int i10) {
        if (c.getInstance().getUpdateFinishCallback() != null) {
            c.getInstance().getUpdateFinishCallback().updateCount(Log.DEFAULT_PRIORITY, i10);
        }
    }
}
