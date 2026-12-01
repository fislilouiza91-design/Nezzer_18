package com.alibaba.felin.optional.preferencecompat;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class PreferenceCategory extends android.preference.PreferenceCategory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12967a;

    public PreferenceCategory(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        Context context2 = getContext();
        int i13 = b.f12977a;
        TypedArray typedArrayObtainStyledAttributes = context2.getTheme().obtainStyledAttributes(new int[]{R.attr.colorAccent, 2130970023});
        int color = typedArrayObtainStyledAttributes.getColor(1, typedArrayObtainStyledAttributes.getColor(0, b.f12977a));
        typedArrayObtainStyledAttributes.recycle();
        this.f12967a = color;
    }

    @Override // android.preference.Preference
    public final void onBindView(View view) {
        super.onBindView(view);
        CharSequence title = getTitle();
        TextView textView = (TextView) view.findViewById(2131366812);
        textView.setText(title);
        textView.setTextColor(this.f12967a);
        textView.setVisibility(!TextUtils.isEmpty(title) ? 0 : 8);
        getContext();
        int i12 = a.f12976a;
        textView.setTypeface(null);
    }

    @Override // android.preference.Preference
    public final View onCreateView(ViewGroup viewGroup) {
        return ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(2131560455, viewGroup, false);
    }
}
