package com.alibaba.aliexpresshd.home.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.global.arch.material.enhanced.bottomnavigation.BottomNavigationView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a0 implements bg0.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MainActivity f8498a;

    public a0(MainActivity mainActivity) {
        this.f8498a = mainActivity;
    }

    public final void onLoginCancel() {
        BottomNavigationView bottomNavigationView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1302583570")) {
            iSurgeon.surgeon$dispatch("1302583570", new Object[]{this});
            return;
        }
        MainActivity mainActivity = this.f8498a;
        if (mainActivity.f8479f <= 0 || (bottomNavigationView = mainActivity.f8480g) == null) {
            return;
        }
        bottomNavigationView.setSelectedItemId(mainActivity.f8479f);
    }

    public final void onLoginSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-895562469")) {
            iSurgeon.surgeon$dispatch("-895562469", new Object[]{this});
            return;
        }
        BottomNavigationView bottomNavigationView = this.f8498a.f8480g;
        if (bottomNavigationView == null) {
            return;
        }
        bottomNavigationView.setSelectedItemId(2131365183);
    }
}
