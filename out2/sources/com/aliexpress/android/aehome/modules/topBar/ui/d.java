package com.aliexpress.android.aehome.modules.topBar.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d extends AnimatorListenerAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ CoinEntryView a;

    public d(CoinEntryView coinEntryView) {
        this.a = coinEntryView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-459646116")) {
            iSurgeon.surgeon$dispatch("-459646116", new Object[]{this, animator});
            return;
        }
        i.f(animator, "animation");
        CoinEntryView coinEntryView = this.a;
        coinEntryView.d.setClipBounds(null);
        coinEntryView.k();
    }
}
