package com.alibaba.global.payment.ui.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class PaymentLinearContainerView extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public jk.c f12147a;

    public PaymentLinearContainerView(Context context) {
        this(context, null);
    }

    public void notifyDataSetChanged() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-179176993")) {
            iSurgeon.surgeon$dispatch("-179176993", new Object[]{this});
            return;
        }
        removeAllViews();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-240192919")) {
            iSurgeon2.surgeon$dispatch("-240192919", new Object[]{this});
            return;
        }
        int iA = this.f12147a.a();
        for (int i10 = 0; i10 < iA; i10++) {
            hk.o oVarB = this.f12147a.b(i10);
            View viewE = this.f12147a.e(i10, this);
            if (viewE.getParent() == null) {
                addView(viewE);
            }
            this.f12147a.d(viewE, oVarB);
        }
    }

    public void setAdapter(jk.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1859140786")) {
            iSurgeon.surgeon$dispatch("-1859140786", new Object[]{this, cVar});
        } else {
            this.f12147a = cVar;
        }
    }

    public PaymentLinearContainerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PaymentLinearContainerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setOrientation(1);
    }
}
