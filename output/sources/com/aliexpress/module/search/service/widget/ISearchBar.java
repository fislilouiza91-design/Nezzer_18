package com.aliexpress.module.search.service.widget;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.Keep;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Keep
public interface ISearchBar {
    void attatchParent(ViewGroup viewGroup);

    ViewGroup getView();

    void offsetHeight(int i12);

    void onDestroy(Context context);

    void removeFromParent();

    void showNewHomeSearchBar();

    void showNewHomeSearchBar(boolean z12);
}
