package com.ahe.android.hybridengine.widget.viewpager.tab.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHETabItem extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f6101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f6102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f6103c;

    public AHETabItem(@NonNull Context context) {
        this(context, null);
    }

    public View getSelectView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1113247451") ? (View) iSurgeon.surgeon$dispatch("-1113247451", new Object[]{this}) : this.f6102b;
    }

    public View getUnSelectView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "777965452") ? (View) iSurgeon.surgeon$dispatch("777965452", new Object[]{this}) : this.f6103c;
    }

    @Override // android.view.View
    public boolean isSelected() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1433787471") ? ((Boolean) iSurgeon.surgeon$dispatch("1433787471", new Object[]{this})).booleanValue() : this.f6101a;
    }

    public void setSelectView(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1268005211")) {
            iSurgeon.surgeon$dispatch("1268005211", new Object[]{this, view});
        } else {
            if (this.f6102b == view) {
                return;
            }
            this.f6102b = view;
            addView(view);
        }
    }

    @Override // android.view.View
    public void setSelected(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "689755831")) {
            iSurgeon.surgeon$dispatch("689755831", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        this.f6101a = z10;
        if (z10) {
            View view = this.f6102b;
            if (view != null) {
                view.setAlpha(1.0f);
            }
            View view2 = this.f6103c;
            if (view2 != null) {
                view2.setAlpha(0.0f);
                return;
            }
            return;
        }
        View view3 = this.f6102b;
        if (view3 != null) {
            view3.setAlpha(0.0f);
        }
        View view4 = this.f6103c;
        if (view4 != null) {
            view4.setAlpha(1.0f);
        }
    }

    public void setUnSelectView(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "197350612")) {
            iSurgeon.surgeon$dispatch("197350612", new Object[]{this, view});
        } else {
            if (this.f6103c == view) {
                return;
            }
            this.f6103c = view;
            addView(view);
        }
    }

    public AHETabItem(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AHETabItem(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
    }
}
