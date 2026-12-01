package com.alibaba.aliexpress.masonry.track.visibility;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface VisibilityLifecycle {

    public enum VisibleState {
        INITIALIZED,
        VISIBLE,
        INVISIBLE
    }

    void a();

    void b(@NonNull c cVar);

    void c(@NonNull c cVar);

    VisibleState d();

    void e();

    void f();
}
