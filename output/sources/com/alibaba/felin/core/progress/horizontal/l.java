package com.alibaba.felin.core.progress.horizontal;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l {
    public static float a(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.disabledAlpha});
        try {
            return typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
