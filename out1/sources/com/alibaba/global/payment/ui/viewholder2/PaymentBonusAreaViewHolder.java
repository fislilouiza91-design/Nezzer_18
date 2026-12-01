package com.alibaba.global.payment.ui.viewholder2;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.global.payment.ui.widgets.BonusAreaView;
import com.alibaba.global.payment.ui.widgets.BonusChannel;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.module.settings.GeneralSettingsFragment;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentBonusAreaViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewmodel/m;", "a", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaymentBonusAreaViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<com.alibaba.global.payment.ui.viewmodel.m> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final BonusAreaView f11387c;

    public static final class a extends PaymentBaseComponent<com.alibaba.global.payment.ui.viewmodel.m> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-570478691")) {
                return (PaymentBonusAreaViewHolder) iSurgeon.surgeon$dispatch("-570478691", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            Context context = viewGroup.getContext();
            kotlin.jvm.internal.i.e(context, "parent.context");
            BonusAreaView bonusAreaView = new BonusAreaView(context, null, 0, 6, null);
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
            marginLayoutParams.setMarginStart((int) bonusAreaView.getResources().getDimension(2131165842));
            marginLayoutParams.setMarginEnd(marginLayoutParams.getMarginStart());
            marginLayoutParams.topMargin = marginLayoutParams.getMarginStart();
            bonusAreaView.setLayoutParams(marginLayoutParams);
            return new PaymentBonusAreaViewHolder(bonusAreaView);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentBonusAreaViewHolder(@NotNull BonusAreaView bonusAreaView) {
        super(bonusAreaView, 0);
        kotlin.jvm.internal.i.f(bonusAreaView, "bonusView");
        this.f11387c = bonusAreaView;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.fragment.app.Fragment, androidx.fragment.app.n, com.alibaba.global.payment.ui.widgets.p] */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.alibaba.global.payment.ui.viewholder2.PaymentBonusAreaViewHolder$openEditDialog$1$1$1] */
    public static void U(PaymentBonusAreaViewHolder paymentBonusAreaViewHolder, final com.alibaba.global.payment.ui.viewmodel.m mVar, BonusChannel bonusChannel, View view) {
        FragmentManager supportFragmentManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "819320593")) {
            iSurgeon.surgeon$dispatch("819320593", new Object[]{paymentBonusAreaViewHolder, mVar, bonusChannel, view});
            return;
        }
        kotlin.jvm.internal.i.f(mVar, "$viewModel");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "285773499")) {
            iSurgeon2.surgeon$dispatch("285773499", new Object[]{paymentBonusAreaViewHolder, mVar, bonusChannel});
        } else {
            try {
                Context context = paymentBonusAreaViewHolder.f11387c.getContext();
                kotlin.l lVar = null;
                FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
                if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                    Object objB = supportFragmentManager.B("bonusChannel");
                    if (objB instanceof com.alibaba.global.payment.ui.widgets.p) {
                        ((com.alibaba.global.payment.ui.widgets.p) objB).dismiss();
                    }
                    ?? pVar = new com.alibaba.global.payment.ui.widgets.p();
                    pVar.N2(new kv1.l<Double, kotlin.l>() { // from class: com.alibaba.global.payment.ui.viewholder2.PaymentBonusAreaViewHolder$openEditDialog$1$1$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke(((Number) obj).doubleValue());
                            return kotlin.l.a;
                        }

                        public final void invoke(double d10) {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "-1253492721")) {
                                iSurgeon3.surgeon$dispatch("-1253492721", new Object[]{this, Double.valueOf(d10)});
                            } else {
                                mVar.X0(d10);
                            }
                        }
                    });
                    Bundle bundle = new Bundle();
                    bundle.putSerializable("bonusChannel", bonusChannel);
                    pVar.setArguments(bundle);
                    pVar.show(supportFragmentManager, "bonusChannel");
                    lVar = kotlin.l.a;
                }
                Result.constructor-impl(lVar);
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
        }
        com.alibaba.global.payment.sdk.util.p.c("bonus_edit_btn", new LinkedHashMap(), "bonus_edit_btn");
    }

    public static void V(com.alibaba.global.payment.ui.viewmodel.m mVar, CompoundButton compoundButton, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1700774202")) {
            iSurgeon.surgeon$dispatch("1700774202", new Object[]{mVar, compoundButton, Boolean.valueOf(z10)});
        } else {
            kotlin.jvm.internal.i.f(mVar, "$viewModel");
            mVar.a1(z10);
        }
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(hk.a aVar) {
        final int i10 = 0;
        final com.alibaba.global.payment.ui.viewmodel.m mVar = (com.alibaba.global.payment.ui.viewmodel.m) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "791250049")) {
            iSurgeon.surgeon$dispatch("791250049", new Object[]{this, mVar});
            return;
        }
        kotlin.jvm.internal.i.f(mVar, "viewModel");
        final BonusChannel bonusChannelY0 = mVar.Y0();
        if (bonusChannelY0 != null) {
            boolean zIsEmpty = TextUtils.isEmpty(bonusChannelY0.toastErrorMsg);
            BonusAreaView bonusAreaView = this.f11387c;
            if (!zIsEmpty) {
                Toast.makeText(bonusAreaView.getContext(), bonusChannelY0.toastErrorMsg, 0).show();
            }
            bonusAreaView.bindData(bonusChannelY0);
            bonusAreaView.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.alibaba.global.payment.ui.viewholder2.k
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    switch (i10) {
                        case 0:
                            PaymentBonusAreaViewHolder.V((com.alibaba.global.payment.ui.viewmodel.m) mVar, compoundButton, z10);
                            break;
                        default:
                            GeneralSettingsFragment.E2((GeneralSettingsFragment) mVar, compoundButton, z10);
                            break;
                    }
                }
            });
            bonusAreaView.setOnEditClickListener(new View.OnClickListener() { // from class: com.alibaba.global.payment.ui.viewholder2.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PaymentBonusAreaViewHolder.U(this.f11615a, mVar, bonusChannelY0, view);
                }
            });
            com.alibaba.global.payment.sdk.util.p.h("bonus_exp", kotlin.collections.i0.k(new Pair[]{new Pair("bonus_enable", String.valueOf(!bonusChannelY0.disable))}), "bonus_exp");
        }
    }
}
