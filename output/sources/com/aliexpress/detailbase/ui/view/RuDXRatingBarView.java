package com.aliexpress.detailbase.ui.view;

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
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class RuDXRatingBarView extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RatingBar f27366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f27368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f27369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f27370e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f27371f;

    public RuDXRatingBarView(Context context, String str, String str2, String str3, double d12, boolean z12) {
        super(context);
        this.f27367b = str;
        this.f27368c = str2;
        this.f27369d = str3;
        this.f27370e = d12;
        this.f27371f = z12;
        a();
    }

    public final void a() {
        Context contextB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1475209892")) {
            iSurgeon.surgeon$dispatch("-1475209892", new Object[]{this});
            return;
        }
        Float fValueOf = Float.valueOf(0.0f);
        String str = this.f27367b;
        if (TextUtils.isEmpty(str) || (contextB = pb0.a.b(getContext())) == null) {
            return;
        }
        if (this.f27371f) {
            LayoutInflater.from(contextB).inflate(2131559288, this);
            try {
                fValueOf = Float.valueOf(Float.parseFloat(str));
            } catch (Exception e12) {
                e.h("", e12, new Object[0]);
            }
        } else if ("big".equals(this.f27368c)) {
            LayoutInflater.from(contextB).inflate(2131560603, this);
            try {
                fValueOf = Float.valueOf(Float.parseFloat(str));
            } catch (Exception e13) {
                e.h("", e13, new Object[0]);
            }
        } else {
            LayoutInflater.from(contextB).inflate(2131560604, this);
            try {
                fValueOf = Float.valueOf(Float.parseFloat(str));
            } catch (Exception e14) {
                e.h("", e14, new Object[0]);
            }
        }
        RatingBar ratingBar = (RatingBar) findViewById(2131365674);
        this.f27366a = ratingBar;
        ratingBar.setRating(fValueOf.floatValue());
        String str2 = this.f27369d;
        if (!TextUtils.isEmpty(str2)) {
            try {
                this.f27366a.setProgressTintList(ColorStateList.valueOf(Color.parseColor(str2)));
            } catch (Exception e15) {
                e.h("", e15, new Object[0]);
            }
        }
        double d12 = this.f27370e;
        if (d12 > 0.0d) {
            try {
                this.f27366a.setScaleX((float) d12);
                this.f27366a.setScaleY((float) d12);
                this.f27366a.setPivotX(0.0f);
                this.f27366a.setPivotY(0.0f);
            } catch (Exception e16) {
                e.h("", e16, new Object[0]);
            }
        }
    }

    public RuDXRatingBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27367b = "5.0";
        this.f27368c = "small";
        this.f27371f = false;
        a();
    }

    public RuDXRatingBarView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f27367b = "5.0";
        this.f27368c = "small";
        this.f27371f = false;
        a();
    }
}
