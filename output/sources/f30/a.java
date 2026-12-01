package f30;

import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface a {
    Map<String, ?> a();

    int b(String str);

    void clearPopCounts();

    void finishPop(String str);

    int getPopCountsFor(String str, int i12);

    Map<String, Integer> getPopCountsInfo(List<BaseConfigItem> list);
}
