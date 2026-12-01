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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f19643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f19644b;

    public a(String str, boolean z12) {
        this.f19643a = str;
        this.f19644b = z12;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityEvent(@NotNull View host, @NotNull AccessibilityEvent event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1053140777")) {
            iSurgeon.surgeon$dispatch("-1053140777", new Object[]{this, host, event});
            return;
        }
        i.f(host, "host");
        i.f(event, "event");
        super.onInitializeAccessibilityEvent(host, event);
        event.setClassName("android.widget.Button");
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(@NotNull View host, @NotNull AccessibilityNodeInfo info) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1362003731")) {
            iSurgeon.surgeon$dispatch("-1362003731", new Object[]{this, host, info});
            return;
        }
        i.f(host, "host");
        i.f(info, "info");
        super.onInitializeAccessibilityNodeInfo(host, info);
        info.setClassName("android.widget.Button");
        info.setContentDescription(this.f19643a);
        info.setSelected(this.f19644b);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(@NotNull View host, int i12, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1858463152")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1858463152", new Object[]{this, host, Integer.valueOf(i12), bundle})).booleanValue();
        }
        i.f(host, "host");
        return super.performAccessibilityAction(host, i12, bundle);
    }
}
