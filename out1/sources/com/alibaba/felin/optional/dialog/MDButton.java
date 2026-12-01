package com.alibaba.felin.optional.dialog;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;
import com.alibaba.fastjson.parser.JSONToken;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class MDButton extends TextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f10455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public GravityEnum f10456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f10458d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f10459e;

    public MDButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10455a = false;
        this.f10457c = context.getResources().getDimensionPixelSize(2131165612);
        this.f10456b = GravityEnum.END;
    }

    public void setAllCapsCompat(boolean z10) {
        setAllCaps(z10);
    }

    public void setDefaultSelector(Drawable drawable) {
        this.f10459e = drawable;
        if (this.f10455a) {
            return;
        }
        setStacked(false, true);
    }

    public void setStacked(boolean z10, boolean z11) {
        if (this.f10455a != z10 || z11) {
            setGravity(z10 ? this.f10456b.getGravityInt() | 16 : 17);
            setTextAlignment(z10 ? this.f10456b.getTextAlignment() : 4);
            setBackground(z10 ? this.f10458d : this.f10459e);
            if (z10) {
                setPadding(this.f10457c, getPaddingTop(), this.f10457c, getPaddingBottom());
            }
            this.f10455a = z10;
        }
    }

    public void setStackedGravity(GravityEnum gravityEnum) {
        this.f10456b = gravityEnum;
    }

    public void setStackedSelector(Drawable drawable) {
        this.f10458d = drawable;
        if (this.f10455a) {
            setStacked(true, true);
        }
    }

    public MDButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f10455a = false;
        this.f10457c = context.getResources().getDimensionPixelSize(2131165612);
        this.f10456b = GravityEnum.END;
    }

    @TargetApi(JSONToken.SET)
    public MDButton(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f10455a = false;
        this.f10457c = context.getResources().getDimensionPixelSize(2131165612);
        this.f10456b = GravityEnum.END;
    }
}
