package com.alibaba.global.payment.ui.viewholder2;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class PaymentPayButtonFloorViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<com.alibaba.global.payment.ui.viewmodel.b0> implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f11462c;

    public static class a extends PaymentBaseComponent<com.alibaba.global.payment.ui.viewmodel.b0> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final ANCHolder create(@NotNull ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-513582076") ? (PaymentPayButtonFloorViewHolder) iSurgeon.surgeon$dispatch("-513582076", new Object[]{this, viewGroup}) : new PaymentPayButtonFloorViewHolder(ag0.i.a(viewGroup, 2131560333, viewGroup, false));
        }
    }

    public PaymentPayButtonFloorViewHolder(@NotNull View view) {
        super(view);
        this.f11462c = (TextView) view.findViewById(2131366744);
        view.setOnClickListener(this);
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(@NotNull hk.a aVar) {
        com.alibaba.global.payment.ui.viewmodel.b0 b0Var = (com.alibaba.global.payment.ui.viewmodel.b0) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-987968229")) {
            iSurgeon.surgeon$dispatch("-987968229", new Object[]{this, b0Var});
            return;
        }
        String strY0 = b0Var.Y0();
        TextView textView = this.f11462c;
        textView.setText(strY0);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1669544932")) {
            iSurgeon2.surgeon$dispatch("1669544932", new Object[]{this, b0Var});
        } else {
            if (TextUtils.isEmpty(b0Var.X0())) {
                return;
            }
            try {
                ViewCompat.r(textView, ColorStateList.valueOf(Color.parseColor(b0Var.X0())));
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2007538497")) {
            iSurgeon.surgeon$dispatch("-2007538497", new Object[]{this, view});
            return;
        }
        T t7 = this.f11179b;
        if (t7 != 0) {
            ((com.alibaba.global.payment.ui.viewmodel.b0) t7).Z0();
        }
    }
}
