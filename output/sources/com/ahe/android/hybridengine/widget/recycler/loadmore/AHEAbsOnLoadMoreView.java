package com.ahe.android.hybridengine.widget.recycler.loadmore;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class AHEAbsOnLoadMoreView extends FrameLayout {
    public AHEAbsOnLoadMoreView(Context context) {
        super(context);
    }

    public abstract void onLoadMoreStatusUpdate(int i12, JSONObject jSONObject);

    public AHEAbsOnLoadMoreView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AHEAbsOnLoadMoreView(Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
    }
}
