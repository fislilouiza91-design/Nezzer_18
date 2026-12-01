package s0;

import com.taobao.zcache.config.IZCacheUpdate;
import r0.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class b implements IZCacheUpdate {
    @Override // com.taobao.zcache.config.IZCacheUpdate
    public void firstUpdateCount(int i12) {
        if (c.getInstance().getUpdateFinishCallback() != null) {
            c.getInstance().getUpdateFinishCallback().updateCount("3", i12);
        }
    }
}
