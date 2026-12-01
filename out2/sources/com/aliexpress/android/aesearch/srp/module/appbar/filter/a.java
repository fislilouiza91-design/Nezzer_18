package com.aliexpress.android.aesearch.srp.module.appbar.filter;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends View.AccessibilityDelegate {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;
    public final /* synthetic */ boolean b;

    public a(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityEvent(@NotNull View view, @NotNull AccessibilityEvent accessibilityEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1053140777")) {
            iSurgeon.surgeon$dispatch("-1053140777", new Object[]{this, view, accessibilityEvent});
            return;
        }
        i.f(view, "host");
        i.f(accessibilityEvent, "event");
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Button");
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(@NotNull View view, @NotNull AccessibilityNodeInfo accessibilityNodeInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1362003731")) {
            iSurgeon.surgeon$dispatch("-1362003731", new Object[]{this, view, accessibilityNodeInfo});
            return;
        }
        i.f(view, "host");
        i.f(accessibilityNodeInfo, "info");
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Button");
        accessibilityNodeInfo.setContentDescription(this.a);
        accessibilityNodeInfo.setSelected(this.b);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(@NotNull View view, int i, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1858463152")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1858463152", new Object[]{this, view, Integer.valueOf(i), bundle})).booleanValue();
        }
        i.f(view, "host");
        return super.performAccessibilityAction(view, i, bundle);
    }
}
