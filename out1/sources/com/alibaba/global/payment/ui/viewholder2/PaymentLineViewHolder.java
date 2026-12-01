package com.alibaba.global.payment.ui.viewholder2;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentLineViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewholder2/PaymentLineViewHolder$c;", "a", "b", "c", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaymentLineViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f11447c;

    public static final class a implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-845131865")) {
                return (hk.a) iSurgeon.surgeon$dispatch("-845131865", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "line")) {
                return new c(iDMComponent, "line");
            }
            return null;
        }
    }

    public static final class b extends PaymentBaseComponent<c> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-103073629")) {
                return (PaymentLineViewHolder) iSurgeon.surgeon$dispatch("-103073629", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            return new PaymentLineViewHolder(com.alibaba.aliexpress.android.search.widget.j.a(2131560377, viewGroup, viewGroup, "from(parent.context).inf…iewholder, parent, false)", false));
        }
    }

    public static final class c extends hk.c {
    }

    public PaymentLineViewHolder(@NotNull View view) {
        super(view, 0);
        this.f11447c = view.findViewById(2131365319);
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(hk.a aVar) {
        Object obj;
        c cVar = (c) aVar;
        View view = this.f11447c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1386364675")) {
            iSurgeon.surgeon$dispatch("-1386364675", new Object[]{this, cVar});
            return;
        }
        kotlin.jvm.internal.i.f(cVar, "viewModel");
        JSONObject fields = cVar.getData().getFields();
        if (fields != null) {
            String string = fields.getString("bgColorValue");
            float floatValue = fields.getFloatValue("height");
            float floatValue2 = fields.getFloatValue("leftOffset");
            float floatValue3 = fields.getFloatValue("rightOffset");
            try {
                Context context = this.itemView.getContext();
                kotlin.jvm.internal.i.e(context, "itemView.context");
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, com.alibaba.global.payment.sdk.util.h.a(context, floatValue));
                Context context2 = this.itemView.getContext();
                kotlin.jvm.internal.i.e(context2, "itemView.context");
                layoutParams.leftMargin = com.alibaba.global.payment.sdk.util.h.a(context2, floatValue2);
                Context context3 = this.itemView.getContext();
                kotlin.jvm.internal.i.e(context3, "itemView.context");
                layoutParams.rightMargin = com.alibaba.global.payment.sdk.util.h.a(context3, floatValue3);
                view.setLayoutParams(layoutParams);
                view.setBackgroundColor(Color.parseColor(string));
                obj = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
            Result.box-impl(obj);
        }
    }
}
