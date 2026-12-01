package com.alibaba.felin.optional.preferencecompat;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.SwitchCompat;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class SwitchPreference extends TwoStatePreference {
    public SwitchPreference(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.summaryOn, R.attr.summaryOff, R.attr.disableDependentsState}, i12, 0);
        this.f12970g = typedArrayObtainStyledAttributes.getString(0);
        if (this.f12972i) {
            notifyChanged();
        }
        this.f12971h = typedArrayObtainStyledAttributes.getString(1);
        if (!this.f12972i) {
            notifyChanged();
        }
        this.f12974k = typedArrayObtainStyledAttributes.getBoolean(2, false);
        typedArrayObtainStyledAttributes.recycle();
        setWidgetLayoutResource(2131560457);
    }

    @Override // com.alibaba.felin.optional.preferencecompat.FelinPreference, android.preference.Preference
    public final void onBindView(View view) {
        super.onBindView(view);
        ((SwitchCompat) view.findViewById(2131366612)).setChecked(this.f12972i);
        b();
    }
}
