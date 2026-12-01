package android.taobao.windvane.packageapp.adaptive;

import android.app.Application;
import c1.n;
import com.taobao.zcache.ZCacheManager;
import com.taobao.zcache.config.ZCacheAdapterManager;
import java.io.Serializable;
import java.util.HashMap;
import s0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class InitZCacheTask implements Serializable {
    public void init(Application application, HashMap<String, Object> map) {
        ZCacheAdapterManager.getInstance().setUpdateImpl(new b());
        ZCacheManager.instance().startUpdateQueue();
        n.f();
    }
}
