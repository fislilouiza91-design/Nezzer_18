package com.alibaba.aliexpresshd.notification.headsup.view;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements HeadsUpSwipeContainer.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HeadsUpViewPresenter f8632a;

    public b(HeadsUpViewPresenter headsUpViewPresenter) {
        this.f8632a = headsUpViewPresenter;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1026607628")) {
            iSurgeon.surgeon$dispatch("1026607628", new Object[]{this});
            return;
        }
        HeadsUpViewPresenter headsUpViewPresenter = this.f8632a;
        headsUpViewPresenter.r();
        headsUpViewPresenter.f8625o = 2;
    }

    public final void b(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "624430925")) {
            iSurgeon.surgeon$dispatch("624430925", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            if (z10) {
                return;
            }
            HeadsUpViewPresenter headsUpViewPresenter = this.f8632a;
            if (headsUpViewPresenter.f8625o == 2) {
                headsUpViewPresenter.q(headsUpViewPresenter.f8626p, headsUpViewPresenter.f8627q);
            }
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2028281360")) {
            iSurgeon.surgeon$dispatch("2028281360", new Object[]{this});
            return;
        }
        HeadsUpViewPresenter headsUpViewPresenter = this.f8632a;
        headsUpViewPresenter.r();
        headsUpViewPresenter.f8625o = 2;
    }
}
