package com.alibaba.global.payment.ui.viewholder2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.pojo.RegexItemData;
import com.alibaba.global.payment.sdk.viewholder.base.ViewHolder2;
import com.alibaba.global.payment.ui.pojo.VerifyOtpFieldData;
import com.alibaba.global.payment.ui.widgets.AddCardView;
import com.alibaba.global.payment.ui.widgets.PaymentLinearContainerView;
import com.alibaba.global.payment.ui.widgets.VerifyOtpView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentVerifyOtpViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/ViewHolder2;", "Lcom/alibaba/global/payment/ui/viewmodel/t0;", "a", "b", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaymentVerifyOtpViewHolder extends ViewHolder2<com.alibaba.global.payment.ui.viewmodel.t0> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f11555d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final e1 f11556e = new e1();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final VerifyOtpView f11557c;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final gk.c a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-204175171") ? (gk.c) iSurgeon.surgeon$dispatch("-204175171", new Object[]{this}) : PaymentVerifyOtpViewHolder.f11556e;
        }
    }

    public static final class b implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1154930367")) {
                return (hk.a) iSurgeon.surgeon$dispatch("-1154930367", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$verifyOtp")) {
                return new com.alibaba.global.payment.ui.viewmodel.t0(iDMComponent);
            }
            return null;
        }
    }

    public static final class c implements VerifyOtpView.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.alibaba.global.payment.ui.viewmodel.t0 f11558a;

        public c(com.alibaba.global.payment.ui.viewmodel.t0 t0Var) {
            this.f11558a = t0Var;
        }

        @Override // com.alibaba.global.payment.ui.widgets.VerifyOtpView.a
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1701761586")) {
                iSurgeon.surgeon$dispatch("-1701761586", new Object[]{this});
            } else {
                this.f11558a.f1();
            }
        }

        @Override // com.alibaba.global.payment.ui.widgets.VerifyOtpView.a
        public final void b(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-588685152")) {
                iSurgeon.surgeon$dispatch("-588685152", new Object[]{this, str});
            } else {
                kotlin.jvm.internal.i.f(str, "code");
                this.f11558a.g1(str);
            }
        }

        @Override // com.alibaba.global.payment.ui.widgets.VerifyOtpView.a
        public final void c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-852412244")) {
                iSurgeon.surgeon$dispatch("-852412244", new Object[]{this});
            } else {
                this.f11558a.h1();
            }
        }
    }

    public PaymentVerifyOtpViewHolder(@NotNull View view) {
        super(view);
        View viewFindViewById = view.findViewById(2131368275);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.verify_otp_view)");
        this.f11557c = (VerifyOtpView) viewFindViewById;
    }

    public static gk.a V(PaymentLinearContainerView paymentLinearContainerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-463790740")) {
            return (gk.a) iSurgeon.surgeon$dispatch("-463790740", new Object[]{paymentLinearContainerView});
        }
        View viewInflate = LayoutInflater.from(paymentLinearContainerView.getContext()).inflate(2131560448, (ViewGroup) paymentLinearContainerView, false);
        kotlin.jvm.internal.i.e(viewInflate, "from(parent.context).inf…iewholder, parent, false)");
        return new PaymentVerifyOtpViewHolder(viewInflate);
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.ViewHolder2
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public final void U(@NotNull com.alibaba.global.payment.ui.viewmodel.t0 t0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-26305587")) {
            iSurgeon.surgeon$dispatch("-26305587", new Object[]{this, t0Var});
            return;
        }
        kotlin.jvm.internal.i.f(t0Var, "viewModel");
        if (t0Var.e1() != null) {
            VerifyOtpFieldData verifyOtpFieldDataE1 = t0Var.e1();
            kotlin.jvm.internal.i.c(verifyOtpFieldDataE1);
            List<RegexItemData> listD1 = t0Var.d1();
            VerifyOtpView verifyOtpView = this.f11557c;
            verifyOtpView.bindData(verifyOtpFieldDataE1, listD1);
            verifyOtpView.setListener(new c(t0Var));
            VerifyOtpFieldData verifyOtpFieldDataE2 = t0Var.e1();
            verifyOtpView.setInputFocusListener(new AddCardView.c(verifyOtpFieldDataE2 != null ? verifyOtpFieldDataE2.ut : null, "Otp", null));
            VerifyOtpFieldData verifyOtpFieldDataE3 = t0Var.e1();
            com.alibaba.global.payment.sdk.util.q.f(verifyOtpFieldDataE3 != null ? verifyOtpFieldDataE3.ut : null, null, new LinkedHashMap());
        }
    }
}
