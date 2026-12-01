package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHERatingBarView extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final String a;
    public final String b;

    public AHERatingBarView(Context context, String str, String str2) {
        super(context);
        this.a = str;
        this.b = str2;
        a();
    }

    public final void a() {
        Context contextB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2123777058")) {
            iSurgeon.surgeon$dispatch("-2123777058", new Object[]{this});
            return;
        }
        Float fValueOf = Float.valueOf(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
        String str = this.a;
        if (TextUtils.isEmpty(str) || (contextB = pb0.a.b(getContext())) == null) {
            return;
        }
        if (this.b.equals("big")) {
            LayoutInflater.from(contextB).inflate(2131558657, this);
            try {
                fValueOf = Float.valueOf(Float.parseFloat(str));
            } catch (Exception e) {
                ph.e.h(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
            }
        } else {
            LayoutInflater.from(contextB).inflate(2131558664, this);
            try {
                fValueOf = Float.valueOf(Float.parseFloat(str) / 20.0f);
            } catch (Exception e2) {
                ph.e.h(InitSecurityBridge.BLANK_STRING, e2, new Object[0]);
            }
        }
        ((RatingBar) findViewById(2131365674)).setRating(fValueOf.floatValue());
    }

    public AHERatingBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = "5.0";
        this.b = "small";
        a();
    }

    public AHERatingBarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = "5.0";
        this.b = "small";
        a();
    }
}
