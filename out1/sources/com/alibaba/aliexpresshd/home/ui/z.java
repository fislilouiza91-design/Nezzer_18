package com.alibaba.aliexpresshd.home.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.global.arch.material.enhanced.bottomnavigation.BottomNavigationView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class z implements bg0.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MainActivity f8569a;

    public z(MainActivity mainActivity) {
        this.f8569a = mainActivity;
    }

    public final void onLoginCancel() {
        BottomNavigationView bottomNavigationView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2147055441")) {
            iSurgeon.surgeon$dispatch("2147055441", new Object[]{this});
            return;
        }
        MainActivity mainActivity = this.f8569a;
        if (mainActivity.f8479f <= 0 || (bottomNavigationView = mainActivity.f8480g) == null) {
            return;
        }
        bottomNavigationView.setSelectedItemId(mainActivity.f8479f);
    }

    public final void onLoginSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-486738244")) {
            iSurgeon.surgeon$dispatch("-486738244", new Object[]{this});
            return;
        }
        BottomNavigationView bottomNavigationView = this.f8569a.f8480g;
        if (bottomNavigationView == null) {
            return;
        }
        bottomNavigationView.setSelectedItemId(2131365181);
    }
}
