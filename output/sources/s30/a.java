package s30;

import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface a {
    Map<String, List<BaseConfigItem>> a();

    void b(CopyOnWriteArrayList<String> copyOnWriteArrayList);

    List<String> getDirectlyBlackList();
}
