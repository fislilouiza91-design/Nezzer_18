package com.aliexpress.module.settings;

import android.widget.RelativeLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class r {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SettingsFragment f35184a;

    public r(SettingsFragment settingsFragment) {
        this.f35184a = settingsFragment;
    }

    public final void a(boolean z12) {
        RelativeLayout relativeLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-555435993")) {
            iSurgeon.surgeon$dispatch("-555435993", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        SettingsFragment settingsFragment = this.f35184a;
        if (settingsFragment.getContext() == null || !settingsFragment.isAlive() || (relativeLayout = settingsFragment.f35076k) == null) {
            return;
        }
        relativeLayout.setVisibility(z12 ? 0 : 8);
    }
}
