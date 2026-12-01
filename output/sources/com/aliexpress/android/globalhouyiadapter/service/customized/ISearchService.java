package com.aliexpress.android.globalhouyiadapter.service.customized;

import android.view.View;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface ISearchService {

    public interface IAddonViewListener {
        void onAddView(@Nullable View view, Boolean bool);

        void onRemoveView(@Nullable View view);
    }
}
