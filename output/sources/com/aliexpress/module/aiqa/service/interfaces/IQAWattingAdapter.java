package com.aliexpress.module.aiqa.service.interfaces;

import android.content.Context;
import com.alibaba.felin.core.adapter.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class IQAWattingAdapter<T> extends a<T> {
    public IQAWattingAdapter(Context context) {
        super(context);
    }

    public abstract void setOnActionClickListener(OnActionClickListener onActionClickListener);
}
