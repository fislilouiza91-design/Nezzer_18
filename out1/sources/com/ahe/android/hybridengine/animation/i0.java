package com.ahe.android.hybridengine.animation;

import androidx.annotation.NonNull;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h0 f4981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4982b;

    public i0(AHEWidgetNode aHEWidgetNode, h0 h0Var, @NonNull String str) {
        this.f4982b = aHEWidgetNode.getUserId() + "$" + str;
        new WeakReference(aHEWidgetNode);
        this.f4981a = h0Var;
    }

    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1253792544") ? (String) iSurgeon.surgeon$dispatch("1253792544", new Object[]{this}) : this.f4982b;
    }
}
