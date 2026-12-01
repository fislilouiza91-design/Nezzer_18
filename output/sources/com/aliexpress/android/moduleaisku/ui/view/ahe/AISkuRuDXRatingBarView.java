package com.aliexpress.android.moduleaisku.ui.view.ahe;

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

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AISkuRuDXRatingBarView extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RatingBar f23052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f23054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f23055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f23056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f23057f;

    public AISkuRuDXRatingBarView(Context context, String str, String str2, String str3, double d12, boolean z12) {
        super(context);
        this.f23053b = str;
        this.f23054c = str2;
        this.f23055d = str3;
        this.f23056e = d12;
        this.f23057f = z12;
        a();
    }

    public final void a() {
        Context contextB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1639526157")) {
            iSurgeon.surgeon$dispatch("-1639526157", new Object[]{this});
            return;
        }
        Float fValueOf = Float.valueOf(0.0f);
        String str = this.f23053b;
        if (TextUtils.isEmpty(str) || (contextB = a.b(getContext())) == null) {
            return;
        }
        if (this.f23057f) {
            LayoutInflater.from(contextB).inflate(2131560728, this);
            try {
                fValueOf = Float.valueOf(Float.parseFloat(str));
            } catch (Exception e12) {
                e.h("", e12, new Object[0]);
            }
        } else if ("big".equals(this.f23054c)) {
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
        this.f23052a = ratingBar;
        ratingBar.setRating(fValueOf.floatValue());
        String str2 = this.f23055d;
        if (!TextUtils.isEmpty(str2)) {
            try {
                this.f23052a.setProgressTintList(ColorStateList.valueOf(Color.parseColor(str2)));
            } catch (Exception e15) {
                e.h("", e15, new Object[0]);
            }
        }
        double d12 = this.f23056e;
        if (d12 > 0.0d) {
            try {
                this.f23052a.setScaleX((float) d12);
                this.f23052a.setScaleY((float) d12);
                this.f23052a.setPivotX(0.0f);
                this.f23052a.setPivotY(0.0f);
            } catch (Exception e16) {
                e.h("", e16, new Object[0]);
            }
        }
    }

    public AISkuRuDXRatingBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23053b = "5.0";
        this.f23054c = "small";
        this.f23057f = false;
        a();
    }

    public AISkuRuDXRatingBarView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f23053b = "5.0";
        this.f23054c = "small";
        this.f23057f = false;
        a();
    }
}
