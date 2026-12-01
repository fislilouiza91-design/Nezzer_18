package com.aliexpress.android.order.ui;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class q0 extends androidx.core.view.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;
    public final /* synthetic */ int b;

    public q0(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final void onInitializeAccessibilityNodeInfo(@NotNull View view, @NotNull v1.w wVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1434065924")) {
            iSurgeon.surgeon$dispatch("1434065924", new Object[]{this, view, wVar});
            return;
        }
        kotlin.jvm.internal.i.f(view, "host");
        kotlin.jvm.internal.i.f(wVar, "info");
        super.onInitializeAccessibilityNodeInfo(view, wVar);
        boolean zIsSelected = view.isSelected();
        AccessibilityNodeInfo accessibilityNodeInfo = wVar.a;
        accessibilityNodeInfo.setSelected(zIsSelected);
        String str = this.a;
        if (str.length() > 0) {
            wVar.n(str);
        }
        wVar.m(v1.w.d.a(0, 1, this.b, 1, view.isSelected()));
        if (view.isSelected()) {
            wVar.k(false);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) v1.w.a.g.a);
        }
    }
}
