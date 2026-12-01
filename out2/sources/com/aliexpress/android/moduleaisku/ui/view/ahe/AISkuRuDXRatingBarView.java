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
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import pb0.a;
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AISkuRuDXRatingBarView extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public RatingBar a;
    public final String b;
    public final String c;
    public final String d;
    public final double e;
    public final boolean f;

    public AISkuRuDXRatingBarView(Context context, String str, String str2, String str3, double d, boolean z) {
        super(context);
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = d;
        this.f = z;
        a();
    }

    public final void a() {
        Context contextB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1639526157")) {
            iSurgeon.surgeon$dispatch("-1639526157", new Object[]{this});
            return;
        }
        Float fValueOf = Float.valueOf(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
        String str = this.b;
        if (TextUtils.isEmpty(str) || (contextB = a.b(getContext())) == null) {
            return;
        }
        if (this.f) {
            LayoutInflater.from(contextB).inflate(2131560728, this);
            try {
                fValueOf = Float.valueOf(Float.parseFloat(str));
            } catch (Exception e) {
                e.h(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
            }
        } else if ("big".equals(this.c)) {
            LayoutInflater.from(contextB).inflate(2131560728, this);
            try {
                fValueOf = Float.valueOf(Float.parseFloat(str));
            } catch (Exception e2) {
                e.h(InitSecurityBridge.BLANK_STRING, e2, new Object[0]);
            }
        } else {
            LayoutInflater.from(contextB).inflate(2131560729, this);
            try {
                fValueOf = Float.valueOf(Float.parseFloat(str));
            } catch (Exception e3) {
                e.h(InitSecurityBridge.BLANK_STRING, e3, new Object[0]);
            }
        }
        RatingBar ratingBar = (RatingBar) findViewById(2131365674);
        this.a = ratingBar;
        ratingBar.setRating(fValueOf.floatValue());
        String str2 = this.d;
        if (!TextUtils.isEmpty(str2)) {
            try {
                this.a.setProgressTintList(ColorStateList.valueOf(Color.parseColor(str2)));
            } catch (Exception e4) {
                e.h(InitSecurityBridge.BLANK_STRING, e4, new Object[0]);
            }
        }
        double d = this.e;
        if (d > 0.0d) {
            try {
                this.a.setScaleX((float) d);
                this.a.setScaleY((float) d);
                this.a.setPivotX(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                this.a.setPivotY(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
            } catch (Exception e5) {
                e.h(InitSecurityBridge.BLANK_STRING, e5, new Object[0]);
            }
        }
    }

    public AISkuRuDXRatingBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = "5.0";
        this.c = "small";
        this.f = false;
        a();
    }

    public AISkuRuDXRatingBarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = "5.0";
        this.c = "small";
        this.f = false;
        a();
    }
}
