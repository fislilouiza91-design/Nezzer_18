package com.alibaba.felin.optional.preferencecompat;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.alibaba.fastjson.parser.JSONToken;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class PreferenceImageView extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10860b;

    public PreferenceImageView(Context context) {
        super(context);
        this.f10859a = 1073741823;
        this.f10860b = 1073741823;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int size = View.MeasureSpec.getSize(i10);
            int i12 = this.f10859a;
            if (i12 != Integer.MAX_VALUE && (i12 < size || mode == 0)) {
                i10 = View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE);
            }
        }
        int mode2 = View.MeasureSpec.getMode(i11);
        if (mode2 == Integer.MIN_VALUE || mode2 == 0) {
            int size2 = View.MeasureSpec.getSize(i11);
            int i13 = this.f10860b;
            if (i13 != Integer.MAX_VALUE && (i13 < size2 || mode2 == 0)) {
                i11 = View.MeasureSpec.makeMeasureSpec(i13, Integer.MIN_VALUE);
            }
        }
        super.onMeasure(i10, i11);
    }

    @Override // android.widget.ImageView
    public void setMaxHeight(int i10) {
        super.setMaxHeight(i10);
        this.f10860b = i10;
    }

    @Override // android.widget.ImageView
    public void setMaxWidth(int i10) {
        super.setMaxWidth(i10);
        this.f10859a = i10;
    }

    public PreferenceImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10859a = 1073741823;
        this.f10860b = 1073741823;
    }

    public PreferenceImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f10859a = 1073741823;
        this.f10860b = 1073741823;
    }

    @TargetApi(JSONToken.SET)
    public PreferenceImageView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f10859a = 1073741823;
        this.f10860b = 1073741823;
    }
}
