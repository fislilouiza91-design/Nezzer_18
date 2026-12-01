package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHERatingBarView extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f25472b;

    public AHERatingBarView(Context context, String str, String str2) {
        super(context);
        this.f25471a = str;
        this.f25472b = str2;
        a();
    }

    public final void a() {
        Context contextB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2123777058")) {
            iSurgeon.surgeon$dispatch("-2123777058", new Object[]{this});
            return;
        }
        Float fValueOf = Float.valueOf(0.0f);
        String str = this.f25471a;
        if (TextUtils.isEmpty(str) || (contextB = pb0.a.b(getContext())) == null) {
            return;
        }
        if (this.f25472b.equals("big")) {
            LayoutInflater.from(contextB).inflate(2131558657, this);
            try {
                fValueOf = Float.valueOf(Float.parseFloat(str));
            } catch (Exception e12) {
                ph.e.h("", e12, new Object[0]);
            }
        } else {
            LayoutInflater.from(contextB).inflate(2131558664, this);
            try {
                fValueOf = Float.valueOf(Float.parseFloat(str) / 20.0f);
            } catch (Exception e13) {
                ph.e.h("", e13, new Object[0]);
            }
        }
        ((RatingBar) findViewById(2131365674)).setRating(fValueOf.floatValue());
    }

    public AHERatingBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25471a = "5.0";
        this.f25472b = "small";
        a();
    }

    public AHERatingBarView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f25471a = "5.0";
        this.f25472b = "small";
        a();
    }
}
