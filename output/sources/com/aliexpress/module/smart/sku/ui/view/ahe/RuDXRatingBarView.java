package com.aliexpress.module.smart.sku.ui.view.ahe;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import pb0.a;
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class RuDXRatingBarView extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RatingBar f38473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f38474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f38475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f38476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f38477e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f38478f;

    public RuDXRatingBarView(Context context, String str, String str2, String str3, double d12, boolean z12) {
        super(context);
        this.f38474b = str;
        this.f38475c = str2;
        this.f38476d = str3;
        this.f38477e = d12;
        this.f38478f = z12;
        a();
    }

    public final void a() {
        Context contextB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1842451224")) {
            iSurgeon.surgeon$dispatch("1842451224", new Object[]{this});
            return;
        }
        Float fValueOf = Float.valueOf(0.0f);
        String str = this.f38474b;
        if (TextUtils.isEmpty(str) || (contextB = a.b(getContext())) == null) {
            return;
        }
        if (this.f38478f) {
            LayoutInflater.from(contextB).inflate(2131560728, this);
            try {
                fValueOf = Float.valueOf(Float.parseFloat(str));
            } catch (Exception e12) {
                e.h("", e12, new Object[0]);
            }
        } else if ("big".equals(this.f38475c)) {
            LayoutInflater.from(contextB).inflate(2131560728, this);
            try {
                fValueOf = Float.valueOf(Float.parseFloat(str));
            } catch (Exception e13) {
                e.h("", e13, new Object[0]);
            }
        } else {
            LayoutInflater.from(contextB).inflate(2131560729, this);
            try {
                fValueOf = Float.valueOf(Float.parseFloat(str));
            } catch (Exception e14) {
                e.h("", e14, new Object[0]);
            }
        }
        RatingBar ratingBar = (RatingBar) findViewById(2131365674);
        this.f38473a = ratingBar;
        ratingBar.setRating(fValueOf.floatValue());
        String str2 = this.f38476d;
        if (!TextUtils.isEmpty(str2)) {
            try {
                this.f38473a.setProgressTintList(ColorStateList.valueOf(Color.parseColor(str2)));
            } catch (Exception e15) {
                e.h("", e15, new Object[0]);
            }
        }
        double d12 = this.f38477e;
        if (d12 > 0.0d) {
            try {
                this.f38473a.setScaleX((float) d12);
                this.f38473a.setScaleY((float) d12);
                this.f38473a.setPivotX(0.0f);
                this.f38473a.setPivotY(0.0f);
            } catch (Exception e16) {
                e.h("", e16, new Object[0]);
            }
        }
    }

    public RuDXRatingBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f38474b = "5.0";
        this.f38475c = "small";
        this.f38478f = false;
        a();
    }

    public RuDXRatingBarView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f38474b = "5.0";
        this.f38475c = "small";
        this.f38478f = false;
        a();
    }
}
