package com.alibaba.global.payment.ui.viewholder2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.ui.widgets.PaymentLinearContainerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentIntelligentRepayCardViewHolder;", "Lcom/alibaba/global/payment/ui/viewholder2/PaymentVerifyCardViewHolder;", "a", "b", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaymentIntelligentRepayCardViewHolder extends PaymentVerifyCardViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public static final a f11434u = new a();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    public static final q f11435v = new q();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final gk.c a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "784231711") ? (gk.c) iSurgeon.surgeon$dispatch("784231711", new Object[]{this}) : PaymentIntelligentRepayCardViewHolder.f11435v;
        }
    }

    public static final class b implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "26450011")) {
                return (hk.a) iSurgeon.surgeon$dispatch("26450011", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$intelligentRepayCard")) {
                return new com.alibaba.global.payment.ui.viewmodel.w(iDMComponent);
            }
            return null;
        }
    }

    public static gk.a l0(PaymentLinearContainerView paymentLinearContainerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "606383694")) {
            return (gk.a) iSurgeon.surgeon$dispatch("606383694", new Object[]{paymentLinearContainerView});
        }
        View viewInflate = LayoutInflater.from(paymentLinearContainerView.getContext()).inflate(2131560446, (ViewGroup) paymentLinearContainerView, false);
        kotlin.jvm.internal.i.e(viewInflate, "from(parent.context).inf…iewholder, parent, false)");
        return new PaymentIntelligentRepayCardViewHolder(viewInflate);
    }
}
