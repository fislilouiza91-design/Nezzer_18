package com.aliexpress.module.myae.anc;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class h0 extends View.AccessibilityDelegate {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(@Nullable View view, @Nullable AccessibilityNodeInfo accessibilityNodeInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-851184544")) {
            iSurgeon.surgeon$dispatch("-851184544", new Object[]{this, view, accessibilityNodeInfo});
            return;
        }
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        if (accessibilityNodeInfo == null) {
            return;
        }
        accessibilityNodeInfo.setClassName("android.widget.Button");
    }
}
