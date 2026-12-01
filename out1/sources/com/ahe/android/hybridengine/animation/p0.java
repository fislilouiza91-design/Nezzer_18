package com.ahe.android.hybridengine.animation;

import android.view.View;
import android.view.ViewGroup;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f5008a;

    public p0(View view) {
        this.f5008a = view;
    }

    public final void a(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "277938135")) {
            iSurgeon.surgeon$dispatch("277938135", new Object[]{this, Float.valueOf(f10)});
        } else {
            this.f5008a.setAlpha(f10);
        }
    }

    public final void b(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1900649583")) {
            iSurgeon.surgeon$dispatch("-1900649583", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f5008a.setBackgroundColor(i10);
        }
    }

    public final void c(int i10) {
        AHEWidgetNode aHEWidgetNode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1514714361")) {
            iSurgeon.surgeon$dispatch("-1514714361", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        View view = this.f5008a;
        if (view == null || (aHEWidgetNode = (AHEWidgetNode) view.getTag(AHEWidgetNode.TAG_WIDGET_NODE)) == null) {
            return;
        }
        aHEWidgetNode.setMeasuredDimension(aHEWidgetNode.getMeasuredWidth(), i10);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        layoutParams.height = i10;
        view.setLayoutParams(layoutParams);
    }

    public final void d(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1427657336")) {
            iSurgeon.surgeon$dispatch("1427657336", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f5008a.setCameraDistance(i10);
        }
    }

    public final void e(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1280816667")) {
            iSurgeon.surgeon$dispatch("1280816667", new Object[]{this, Float.valueOf(f10)});
        } else {
            this.f5008a.setRotation(f10);
        }
    }

    public final void f(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1094072851")) {
            iSurgeon.surgeon$dispatch("1094072851", new Object[]{this, Float.valueOf(f10)});
        } else {
            this.f5008a.setRotationX(f10);
        }
    }

    public final void g(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1094996372")) {
            iSurgeon.surgeon$dispatch("1094996372", new Object[]{this, Float.valueOf(f10)});
        } else {
            this.f5008a.setRotationY(f10);
        }
    }

    public final void h(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1088232597")) {
            iSurgeon.surgeon$dispatch("-1088232597", new Object[]{this, Float.valueOf(f10)});
        } else {
            this.f5008a.setScaleX(f10);
        }
    }

    public final void i(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1087309076")) {
            iSurgeon.surgeon$dispatch("-1087309076", new Object[]{this, Float.valueOf(f10)});
        } else {
            this.f5008a.setScaleY(f10);
        }
    }

    public final void j(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1669524252")) {
            iSurgeon.surgeon$dispatch("-1669524252", new Object[]{this, Float.valueOf(f10)});
        } else {
            this.f5008a.setTranslationX(f10);
        }
    }

    public final void k(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1668600731")) {
            iSurgeon.surgeon$dispatch("-1668600731", new Object[]{this, Float.valueOf(f10)});
        } else {
            this.f5008a.setTranslationY(f10);
        }
    }

    public final void l(int i10) {
        AHEWidgetNode aHEWidgetNode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "820056962")) {
            iSurgeon.surgeon$dispatch("820056962", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        View view = this.f5008a;
        if (view == null || (aHEWidgetNode = (AHEWidgetNode) view.getTag(AHEWidgetNode.TAG_WIDGET_NODE)) == null) {
            return;
        }
        aHEWidgetNode.setMeasuredDimension(i10, aHEWidgetNode.getMeasuredHeight());
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        layoutParams.width = i10;
        view.setLayoutParams(layoutParams);
    }
}
