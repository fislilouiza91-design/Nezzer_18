package com.taobao.message.opensdk.component.list;

import androidx.databinding.k;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface ConversationListView<T> {

    @Deprecated
    public static final int ON_ITEM_CLICK_EVENT = 1;

    @Deprecated
    public static final int ON_ITEM_LONG_CLICK_EVENT = 2;
    public static final int ON_ITEM_REMOTE_API_CALL = 5;

    @Deprecated
    public static final int ON_LIST_MANUAL_DRAG_REFRESH = 4;

    @Deprecated
    public static final int ON_LIST_MANUAL_PULL_REFRESH = 3;

    void initData(RecyclerView.Adapter<?> adapter, k<T> kVar);

    boolean isLoadingMore();

    @Deprecated
    void notifyDataSetChanged();

    void onLoadMoreFailed();

    void onLoadMoreStart();

    void onLoadMoreSuc(List<T> list);

    void onRefreshFailed();

    void onRefreshStart();

    void onRefreshSuc(List<T> list);
}
