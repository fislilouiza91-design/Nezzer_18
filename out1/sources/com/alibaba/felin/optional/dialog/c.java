package com.alibaba.felin.optional.dialog;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    public static ColorStateList a(int i10, Context context) {
        int iC = f.c(context, R.attr.textColorPrimary, 0);
        if (i10 == 0) {
            i10 = iC;
        }
        return new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{Color.argb(Math.round(Color.alpha(i10) * 0.4f), Color.red(i10), Color.green(i10), Color.blue(i10)), i10});
    }
}
