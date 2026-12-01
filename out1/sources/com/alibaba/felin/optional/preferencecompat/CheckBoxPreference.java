package com.alibaba.felin.optional.preferencecompat;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CheckBox;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class CheckBoxPreference extends TwoStatePreference {
    public CheckBoxPreference(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.summaryOn, R.attr.summaryOff, R.attr.disableDependentsState}, i10, 0);
        this.f10861g = typedArrayObtainStyledAttributes.getString(0);
        if (this.f10863i) {
            notifyChanged();
        }
        this.f10862h = typedArrayObtainStyledAttributes.getString(1);
        if (!this.f10863i) {
            notifyChanged();
        }
        this.f10865k = typedArrayObtainStyledAttributes.getBoolean(2, false);
        typedArrayObtainStyledAttributes.recycle();
        setWidgetLayoutResource(2131560454);
    }

    @Override // com.alibaba.felin.optional.preferencecompat.FelinPreference, android.preference.Preference
    public final void onBindView(View view) {
        super.onBindView(view);
        CheckBox checkBox = (CheckBox) view.findViewById(2131365375);
        checkBox.setChecked(this.f10863i);
        int i10 = b.f10868a;
        checkBox.setBackgroundDrawable(null);
        b();
    }
}
