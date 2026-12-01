package com.taobao.uikit.feature.features;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class AbsFeature<T extends View> {
    protected T mHost;

    public AbsFeature() {
        constructor(null, null, 0);
    }

    public abstract void constructor(Context context, AttributeSet attributeSet, int i12);

    public T getHost() {
        return this.mHost;
    }

    public void setHost(T t7) {
        this.mHost = t7;
    }
}
