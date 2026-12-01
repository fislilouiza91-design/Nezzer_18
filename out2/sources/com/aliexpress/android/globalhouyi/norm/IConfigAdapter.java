package com.aliexpress.android.globalhouyi.norm;

import android.content.Context;
import com.aliexpress.android.globalhouyi.PopLayer;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface IConfigAdapter {
    void addConfigObserver(Context context, PopLayer popLayer);

    String getConfigItemByKey(Context context, String str);

    List<String> getPagePopMutexRules(String str);

    void initializeConfigContainer(Context context, PopLayer popLayer);
}
