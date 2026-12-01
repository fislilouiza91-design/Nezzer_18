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
    public TextView f12960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f12961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ImageView f12962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f12963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f12965f;

    public FelinPreference(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.icon}, i12, 0);
        this.f12964e = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.preference.Preference
    public void onBindView(View view) {
        super.onBindView(view);
        CharSequence title = getTitle();
        TextView textView = (TextView) view.findViewById(2131366812);
        this.f12960a = textView;
        textView.setText(title);
        this.f12960a.setVisibility(!TextUtils.isEmpty(title) ? 0 : 8);
        TextView textView2 = this.f12960a;
        getContext();
        int i12 = a.f12976a;
        textView2.setTypeface(null);
        CharSequence summary = getSummary();
        TextView textView3 = (TextView) view.findViewById(2131366589);
        this.f12961b = textView3;
        textView3.setText(summary);
        this.f12961b.setVisibility(!TextUtils.isEmpty(summary) ? 0 : 8);
        TextView textView4 = this.f12961b;
        getContext();
        textView4.setTypeface(null);
        if (this.f12965f == null && this.f12964e > 0) {
            this.f12965f = getContext().getResources().getDrawable(this.f12964e);
        }
        ImageView imageView = (ImageView) view.findViewById(2131363849);
        this.f12962c = imageView;
        imageView.setImageDrawable(this.f12965f);
        this.f12962c.setVisibility(this.f12965f != null ? 0 : 8);
        View viewFindViewById = view.findViewById(2131363864);
        this.f12963d = viewFindViewById;
        viewFindViewById.setVisibility(this.f12965f != null ? 0 : 8);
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
    public final void setIcon(int i12) {
        super.setIcon(i12);
        this.f12964e = i12;
    }

    @Override // android.preference.Preference
    public final void setIcon(Drawable drawable) {
        super.setIcon(drawable);
        this.f12965f = drawable;
    }
}
