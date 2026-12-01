package com.ahe.android.hybridengine.animation;

import android.view.View;
import android.view.ViewGroup;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f0 implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f4961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4962b;

    public f0(View view, Object obj) {
        this.f4961a = view;
        this.f4962b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f4961a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1597407602")) {
            iSurgeon.surgeon$dispatch("1597407602", new Object[]{this});
            return;
        }
        try {
            AHEWidgetNode aHEWidgetNode = (AHEWidgetNode) view.getTag(AHEWidgetNode.TAG_WIDGET_NODE);
            if (aHEWidgetNode == null) {
                return;
            }
            int iIntValue = Double.valueOf(CodeInputView.EMPTY_TEXT + this.f4962b).intValue();
            aHEWidgetNode.setMeasuredDimension(iIntValue, aHEWidgetNode.getMeasuredHeight());
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            layoutParams.width = iIntValue;
            view.setLayoutParams(layoutParams);
        } catch (Throwable th2) {
            n4.a.b(th2);
        }
    }
}
