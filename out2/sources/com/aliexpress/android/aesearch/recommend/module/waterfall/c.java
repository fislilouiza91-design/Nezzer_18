package com.aliexpress.android.aesearch.recommend.module.waterfall;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.recommend.module.waterfall.types.LoadMoreState;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements dt.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ RcmdTabPageFragment a;

    public static final class a implements dt.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ RcmdTabPageFragment a;

        public a(RcmdTabPageFragment rcmdTabPageFragment) {
            this.a = rcmdTabPageFragment;
        }

        @Override // dt.b
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1359430274")) {
                iSurgeon.surgeon$dispatch("1359430274", new Object[]{this});
                return;
            }
            RcmdTabPageFragment rcmdTabPageFragment = this.a;
            RcmdTabPageFragment.V2(rcmdTabPageFragment);
            boolean z = rcmdTabPageFragment.b3().v1().getValue() != LoadMoreState.DISABLED;
            if (ky.b.a.b()) {
                StringBuilder sb = new StringBuilder();
                sb.append(ky.b.a("RcmdTabPage"));
                sb.append(": ");
                sb.append("onCardBindFinish(compliance): canContinue=" + z + ", position=" + rcmdTabPageFragment.Z2());
                System.out.println((Object) sb.toString());
            }
            RcmdTabPageFragment.S2(rcmdTabPageFragment, z);
        }
    }

    public c(RcmdTabPageFragment rcmdTabPageFragment) {
        this.a = rcmdTabPageFragment;
    }

    @Override // dt.c
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "147492600")) {
            iSurgeon.surgeon$dispatch("147492600", new Object[]{this});
        } else {
            RcmdTabPageFragment rcmdTabPageFragment = this.a;
            rcmdTabPageFragment.d.u().f(new a(rcmdTabPageFragment));
        }
    }
}
