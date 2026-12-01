package com.aliexpress.android.aesearch.recommend.module.waterfall;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.recommend.module.waterfall.loadmore.RcmdLoadMoreImpl;
import com.aliexpress.android.aesearch.recommend.module.waterfall.types.LoadMoreState;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements dt.c {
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
            if (InstrumentAPI.support(iSurgeon, "255434492")) {
                iSurgeon.surgeon$dispatch("255434492", new Object[]{this});
                return;
            }
            RcmdTabPageFragment rcmdTabPageFragment = this.a;
            LoadMoreState loadMoreState = (LoadMoreState) rcmdTabPageFragment.b3().v1().getValue();
            ky.b bVar = ky.b.a;
            if (bVar.b()) {
                StringBuilder sb = new StringBuilder();
                sb.append(ky.b.a("RcmdTabPage"));
                sb.append(": ");
                sb.append("onCardBindFinish: loadMoreState=" + loadMoreState + ", position=" + rcmdTabPageFragment.Z2());
                System.out.println((Object) sb.toString());
            }
            RcmdTabPageFragment.V2(rcmdTabPageFragment);
            if (loadMoreState == LoadMoreState.IDLE) {
                if (bVar.b()) {
                    StringBuilder sb2 = new StringBuilder();
                    StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdTabPage", ": ", "onCardBindFinish: setHasMore(true), position=", sb2);
                    sbA.append(rcmdTabPageFragment.Z2());
                    sb2.append(sbA.toString());
                    System.out.println((Object) sb2.toString());
                }
                RcmdTabPageFragment.S2(rcmdTabPageFragment, true);
                RcmdLoadMoreImpl rcmdLoadMoreImpl = rcmdTabPageFragment.b;
                if (rcmdLoadMoreImpl != null) {
                    rcmdLoadMoreImpl.b(com.aliexpress.anc.recyclerview.loadmore.LoadMoreState.STATE_COMPLETE, null);
                    return;
                }
                return;
            }
            if (loadMoreState == LoadMoreState.DISABLED) {
                if (bVar.b()) {
                    StringBuilder sb3 = new StringBuilder();
                    StringBuilder sbA2 = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdTabPage", ": ", "onCardBindFinish: DISABLED, hide loadMore, position=", sb3);
                    sbA2.append(rcmdTabPageFragment.Z2());
                    sb3.append(sbA2.toString());
                    System.out.println((Object) sb3.toString());
                }
                RcmdLoadMoreImpl rcmdLoadMoreImpl2 = rcmdTabPageFragment.b;
                if (rcmdLoadMoreImpl2 != null) {
                    rcmdLoadMoreImpl2.b(com.aliexpress.anc.recyclerview.loadmore.LoadMoreState.STATE_DISABLE, null);
                    return;
                }
                return;
            }
            if (bVar.b()) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(ky.b.a("RcmdTabPage"));
                sb4.append(": ");
                sb4.append("onCardBindFinish: SKIP setHasMore, state=" + loadMoreState + ", position=" + rcmdTabPageFragment.Z2());
                System.out.println((Object) sb4.toString());
            }
        }
    }

    public d(RcmdTabPageFragment rcmdTabPageFragment) {
        this.a = rcmdTabPageFragment;
    }

    @Override // dt.c
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "44588285")) {
            iSurgeon.surgeon$dispatch("44588285", new Object[]{this});
            return;
        }
        boolean zB = ky.b.a.b();
        RcmdTabPageFragment rcmdTabPageFragment = this.a;
        if (zB) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdTabPage", ": ", "registerRenderCallback: onReady fired, position=", sb);
            sbA.append(rcmdTabPageFragment.Z2());
            sb.append(sbA.toString());
            System.out.println((Object) sb.toString());
        }
        rcmdTabPageFragment.d.u().f(new a(rcmdTabPageFragment));
    }
}
