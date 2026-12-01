package com.aliexpress.android.tracking.ui.floors.rcmd;

import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.tracking.ui.floors.base.NativeFloorViewHolder;
import com.aliexpress.android.tracking.ui.floors.rcmd.model.RcmdFloorViewModel;
import com.aliexpress.android.tracking.ui.tracking.TrackingFragment$initComponents$2;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.jvm.internal.i;
import lt.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class RcmdProvider extends st.a<RcmdFloorViewModel> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final o90.a a;

    @NotNull
    public final TrackingFragment$initComponents$2 b;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/tracking/ui/floors/rcmd/RcmdProvider$RcmdViewHolder;", "Lcom/aliexpress/android/tracking/ui/floors/base/NativeFloorViewHolder;", "Lcom/aliexpress/android/tracking/ui/floors/rcmd/model/RcmdFloorViewModel;", "harness-tracking_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class RcmdViewHolder extends NativeFloorViewHolder<RcmdFloorViewModel> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final TrackingFragment$initComponents$2 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RcmdViewHolder(@NotNull View view, @NotNull o90.a aVar, @NotNull TrackingFragment$initComponents$2 trackingFragment$initComponents$2) {
            super(view, aVar);
            i.f(aVar, "tracker");
            i.f(trackingFragment$initComponents$2, "onRequestLoadRcmd");
            this.d = trackingFragment$initComponents$2;
        }

        @Override // com.aliexpress.android.tracking.ui.floors.base.NativeFloorViewHolder
        /* JADX INFO: renamed from: S */
        public final void onBind(d dVar) {
            RcmdFloorViewModel rcmdFloorViewModel = (RcmdFloorViewModel) dVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "135006006")) {
                iSurgeon.surgeon$dispatch("135006006", new Object[]{this, rcmdFloorViewModel});
            } else {
                super.onBind(rcmdFloorViewModel);
                invoke();
            }
        }

        @Override // com.aliexpress.android.tracking.ui.floors.base.NativeFloorViewHolder, com.aliexpress.anc.core.container.vh.ANCHolder
        public final void onBind(dt.a aVar) {
            RcmdFloorViewModel rcmdFloorViewModel = (RcmdFloorViewModel) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "135006006")) {
                iSurgeon.surgeon$dispatch("135006006", new Object[]{this, rcmdFloorViewModel});
            } else {
                super.onBind(rcmdFloorViewModel);
                invoke();
            }
        }
    }

    public static final class a implements k90.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final List<String> a = q.b("shipping_tracking_more_to_love");

        @Override // k90.a
        @NotNull
        public final d a(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1975464956") ? (d) iSurgeon.surgeon$dispatch("-1975464956", new Object[]{this, iDMComponent}) : new RcmdFloorViewModel(iDMComponent);
        }

        @NotNull
        public final List<String> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1742391317") ? (List) iSurgeon.surgeon$dispatch("-1742391317", new Object[]{this}) : this.a;
        }
    }

    public RcmdProvider(@NotNull o90.a aVar, @NotNull TrackingFragment$initComponents$2 trackingFragment$initComponents$2) {
        i.f(aVar, "tracker");
        this.a = aVar;
        this.b = trackingFragment$initComponents$2;
    }

    @Override // st.a
    @NotNull
    public final ANCHolder<RcmdFloorViewModel> create(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "945457644")) {
            return (ANCHolder) iSurgeon.surgeon$dispatch("945457644", new Object[]{this, viewGroup});
        }
        i.f(viewGroup, "parent");
        return new RcmdViewHolder(new View(viewGroup.getContext()), this.a, this.b);
    }
}
