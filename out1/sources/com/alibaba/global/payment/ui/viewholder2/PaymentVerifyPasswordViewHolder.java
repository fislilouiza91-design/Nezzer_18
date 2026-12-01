package com.alibaba.global.payment.ui.viewholder2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.viewholder.base.ViewHolder2;
import com.alibaba.global.payment.ui.pojo.VerifyPasswordFieldData;
import com.alibaba.global.payment.ui.widgets.AddCardView;
import com.alibaba.global.payment.ui.widgets.PaymentLinearContainerView;
import com.alibaba.global.payment.ui.widgets.VerifyPasswordView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentVerifyPasswordViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/ViewHolder2;", "Lcom/alibaba/global/payment/ui/viewmodel/u0;", "a", "b", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaymentVerifyPasswordViewHolder extends ViewHolder2<com.alibaba.global.payment.ui.viewmodel.u0> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f11559d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final f1 f11560e = new f1();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final VerifyPasswordView f11561c;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final gk.c a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-841521915") ? (gk.c) iSurgeon.surgeon$dispatch("-841521915", new Object[]{this}) : PaymentVerifyPasswordViewHolder.f11560e;
        }
    }

    public static final class b implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-644272153")) {
                return (hk.a) iSurgeon.surgeon$dispatch("-644272153", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$verifyPassword")) {
                return new com.alibaba.global.payment.ui.viewmodel.u0(iDMComponent);
            }
            return null;
        }
    }

    public static final class c implements VerifyPasswordView.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.alibaba.global.payment.ui.viewmodel.u0 f11562a;

        public c(com.alibaba.global.payment.ui.viewmodel.u0 u0Var) {
            this.f11562a = u0Var;
        }

        @Override // com.alibaba.global.payment.ui.widgets.VerifyPasswordView.a
        public final void a(@Nullable String str) throws Throwable {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2076442843")) {
                iSurgeon.surgeon$dispatch("2076442843", new Object[]{this, str});
            } else {
                this.f11562a.f1(str);
            }
        }

        @Override // com.alibaba.global.payment.ui.widgets.VerifyPasswordView.a
        public final void onCancel() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1070609055")) {
                iSurgeon.surgeon$dispatch("1070609055", new Object[]{this});
            } else {
                this.f11562a.e1();
            }
        }
    }

    public PaymentVerifyPasswordViewHolder(@NotNull View view) {
        super(view);
        View viewFindViewById = view.findViewById(2131368276);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.verify_password_view)");
        this.f11561c = (VerifyPasswordView) viewFindViewById;
    }

    public static gk.a V(PaymentLinearContainerView paymentLinearContainerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1449782517")) {
            return (gk.a) iSurgeon.surgeon$dispatch("1449782517", new Object[]{paymentLinearContainerView});
        }
        View viewInflate = LayoutInflater.from(paymentLinearContainerView.getContext()).inflate(2131560450, (ViewGroup) paymentLinearContainerView, false);
        kotlin.jvm.internal.i.e(viewInflate, "from(parent.context).inf…iewholder, parent, false)");
        return new PaymentVerifyPasswordViewHolder(viewInflate);
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.ViewHolder2
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public final void U(@NotNull com.alibaba.global.payment.ui.viewmodel.u0 u0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1911396807")) {
            iSurgeon.surgeon$dispatch("-1911396807", new Object[]{this, u0Var});
            return;
        }
        kotlin.jvm.internal.i.f(u0Var, "viewModel");
        VerifyPasswordFieldData verifyPasswordFieldDataD1 = u0Var.d1();
        if (verifyPasswordFieldDataD1 != null) {
            VerifyPasswordView verifyPasswordView = this.f11561c;
            verifyPasswordView.bindData(verifyPasswordFieldDataD1);
            verifyPasswordView.setListener(new c(u0Var));
            VerifyPasswordFieldData verifyPasswordFieldDataD2 = u0Var.d1();
            verifyPasswordView.setInputFocusListener(new AddCardView.c(verifyPasswordFieldDataD2 != null ? verifyPasswordFieldDataD2.ut : null, "Pwd", null));
        }
        VerifyPasswordFieldData verifyPasswordFieldDataD3 = u0Var.d1();
        com.alibaba.global.payment.sdk.util.q.f(verifyPasswordFieldDataD3 != null ? verifyPasswordFieldDataD3.ut : null, null, new LinkedHashMap());
    }
}
