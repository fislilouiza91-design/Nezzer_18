package com.aliexpress.module.placeorder.biz.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.uc.webview.export.extension.UCCore;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class RoundedTextView extends AppCompatTextView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f34444a;

    public RoundedTextView(Context context) {
        this(context, null);
    }

    public d getDelegate() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "702200387") ? (d) iSurgeon.surgeon$dispatch("702200387", new Object[]{this}) : this.f34444a;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        d dVar = this.f34444a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1936378397")) {
            iSurgeon.surgeon$dispatch("1936378397", new Object[]{this, Boolean.valueOf(z12), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)});
            return;
        }
        super.onLayout(z12, i12, i13, i14, i15);
        if (dVar.b()) {
            dVar.f(getHeight() / 2);
        } else {
            dVar.e();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-621554005")) {
            iSurgeon.surgeon$dispatch("-621554005", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        if (!this.f34444a.c() || getWidth() <= 0 || getHeight() <= 0) {
            super.onMeasure(i12, i13);
        } else {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(getWidth(), getHeight()), UCCore.VERIFY_POLICY_QUICK);
            super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1968747766")) {
            iSurgeon.surgeon$dispatch("1968747766", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f34444a.d(i12);
        }
    }

    public void setCornerRadius(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "168862818")) {
            iSurgeon.surgeon$dispatch("168862818", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f34444a.f(i12);
        }
    }

    public void setDash(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-526336906")) {
            iSurgeon.surgeon$dispatch("-526336906", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            this.f34444a.g(i12, i13);
        }
    }

    public void setStrokeColor(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1705750356")) {
            iSurgeon.surgeon$dispatch("-1705750356", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f34444a.i(i12);
        }
    }

    public void setStrokeWidth(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "556754319")) {
            iSurgeon.surgeon$dispatch("556754319", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f34444a.j(i12);
        }
    }

    public RoundedTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundedTextView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1680971242")) {
            iSurgeon.surgeon$dispatch("-1680971242", new Object[]{this, context, attributeSet});
        } else {
            this.f34444a = new d(this, context, attributeSet);
        }
    }
}
