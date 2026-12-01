package com.alibaba.felin.optional.dialog;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class MDButton extends TextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f12564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public GravityEnum f12565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f12566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f12567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f12568e;

    public MDButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12564a = false;
        this.f12566c = context.getResources().getDimensionPixelSize(2131165612);
        this.f12565b = GravityEnum.END;
    }

    public void setAllCapsCompat(boolean z12) {
        setAllCaps(z12);
    }

    public void setDefaultSelector(Drawable drawable) {
        this.f12568e = drawable;
        if (this.f12564a) {
            return;
        }
        setStacked(false, true);
    }

    public void setStacked(boolean z12, boolean z13) {
        if (this.f12564a != z12 || z13) {
            setGravity(z12 ? this.f12565b.getGravityInt() | 16 : 17);
            setTextAlignment(z12 ? this.f12565b.getTextAlignment() : 4);
            setBackground(z12 ? this.f12567d : this.f12568e);
            if (z12) {
                setPadding(this.f12566c, getPaddingTop(), this.f12566c, getPaddingBottom());
            }
            this.f12564a = z12;
        }
    }

    public void setStackedGravity(GravityEnum gravityEnum) {
        this.f12565b = gravityEnum;
    }

    public void setStackedSelector(Drawable drawable) {
        this.f12567d = drawable;
        if (this.f12564a) {
            setStacked(true, true);
        }
    }

    public MDButton(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f12564a = false;
        this.f12566c = context.getResources().getDimensionPixelSize(2131165612);
        this.f12565b = GravityEnum.END;
    }

    @TargetApi(21)
    public MDButton(Context context, AttributeSet attributeSet, int i12, int i13) {
        super(context, attributeSet, i12, i13);
        this.f12564a = false;
        this.f12566c = context.getResources().getDimensionPixelSize(2131165612);
        this.f12565b = GravityEnum.END;
    }
}
