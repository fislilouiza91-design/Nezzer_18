package com.alibaba.felin.optional.preferencecompat;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.preference.Preference;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FelinPreference extends Preference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f10851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f10852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ImageView f10853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f10854d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10855e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f10856f;

    public FelinPreference(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.icon}, i10, 0);
        this.f10855e = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.preference.Preference
    public void onBindView(View view) {
        super.onBindView(view);
        CharSequence title = getTitle();
        TextView textView = (TextView) view.findViewById(2131366812);
        this.f10851a = textView;
        textView.setText(title);
        this.f10851a.setVisibility(!TextUtils.isEmpty(title) ? 0 : 8);
        TextView textView2 = this.f10851a;
        getContext();
        int i10 = a.f10867a;
        textView2.setTypeface(null);
        CharSequence summary = getSummary();
        TextView textView3 = (TextView) view.findViewById(2131366589);
        this.f10852b = textView3;
        textView3.setText(summary);
        this.f10852b.setVisibility(!TextUtils.isEmpty(summary) ? 0 : 8);
        TextView textView4 = this.f10852b;
        getContext();
        textView4.setTypeface(null);
        if (this.f10856f == null && this.f10855e > 0) {
            this.f10856f = getContext().getResources().getDrawable(this.f10855e);
        }
        ImageView imageView = (ImageView) view.findViewById(2131363849);
        this.f10853c = imageView;
        imageView.setImageDrawable(this.f10856f);
        this.f10853c.setVisibility(this.f10856f != null ? 0 : 8);
        View viewFindViewById = view.findViewById(2131363864);
        this.f10854d = viewFindViewById;
        viewFindViewById.setVisibility(this.f10856f != null ? 0 : 8);
    }

    @Override // android.preference.Preference
    public final View onCreateView(ViewGroup viewGroup) {
        LayoutInflater layoutInflater = (LayoutInflater) getContext().getSystemService("layout_inflater");
        View viewInflate = layoutInflater.inflate(2131560456, viewGroup, false);
        ViewGroup viewGroup2 = (ViewGroup) viewInflate.findViewById(2131368552);
        int widgetLayoutResource = getWidgetLayoutResource();
        if (widgetLayoutResource != 0) {
            layoutInflater.inflate(widgetLayoutResource, viewGroup2);
        }
        viewGroup2.setVisibility(widgetLayoutResource == 0 ? 8 : 0);
        return viewInflate;
    }

    @Override // android.preference.Preference
    public final void setIcon(int i10) {
        super.setIcon(i10);
        this.f10855e = i10;
    }

    @Override // android.preference.Preference
    public final void setIcon(Drawable drawable) {
        super.setIcon(drawable);
        this.f10856f = drawable;
    }
}
