package com.aliexpress.module.dispute.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class AEMustFillTextView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f30283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f30284b;

    public AEMustFillTextView(Context context) {
        this(context, null);
    }

    public boolean isMustFill() {
        TextView textView = this.f30283a;
        return textView != null && textView.getVisibility() == 0;
    }

    public void setIsMustFill(boolean z12) {
        TextView textView = this.f30283a;
        if (textView != null) {
            textView.setVisibility(z12 ? 0 : 4);
        }
    }

    public void setTitleColor(int i12) {
        TextView textView = this.f30284b;
        if (textView != null) {
            textView.setTextColor(getResources().getColorStateList(i12));
        }
    }

    public AEMustFillTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        if (layoutInflater != null) {
            layoutInflater.inflate(2131559819, this);
            this.f30283a = (TextView) findViewById(2131367983);
            TextView textView = (TextView) findViewById(2131368062);
            this.f30284b = textView;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.f24984a);
            if (typedArrayObtainStyledAttributes != null) {
                int color = typedArrayObtainStyledAttributes.getColor(1, 0);
                float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 36);
                textView.setText(typedArrayObtainStyledAttributes.getString(0));
                textView.setTextSize(0, dimensionPixelSize);
                textView.setTextColor(color);
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }
}
