package com.alibaba.aliexpress.masonry.track.visibility;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface c {
    void onInVisible(@Nullable le.a aVar);

    void onVisible(@Nullable le.a aVar);

    void onVisibleChanged(@Nullable le.a aVar, @NonNull VisibilityLifecycle.VisibleState visibleState);
}
