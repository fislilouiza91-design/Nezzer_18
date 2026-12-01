package com.aliexpress.android.aesearch.srp.share;

import android.view.View;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.recyclerview.loadmore.LoadMoreState;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface j {
    void a(@NotNull LoadMoreState loadMoreState);

    void b(@NotNull List<? extends IAncItemModel> list, boolean z12);

    @NotNull
    View getView();
}
