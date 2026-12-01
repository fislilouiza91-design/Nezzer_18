package com.alibaba.global.payment.ui.viewholder2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.LiveData;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.global.verifysdk.VerifyEntryActivity;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aeaicart.types.summary.SummaryLineItem;
import com.aliexpress.android.aeaicart.ui.widget.summary.BaseSummaryInfoLayout;
import com.aliexpress.module.placeorder.biz.ui.one_click.PlaceOrderOneClickActivity;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentShowMoreViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewholder2/PaymentShowMoreViewHolder$b;", "a", "b", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaymentShowMoreViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final TextView f11526c;

    public static final class a extends PaymentBaseComponent<b> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1361954952")) {
                return (PaymentShowMoreViewHolder) iSurgeon.surgeon$dispatch("-1361954952", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            return new PaymentShowMoreViewHolder(com.alibaba.aliexpress.android.search.widget.j.a(2131560430, viewGroup, viewGroup, "from(parent.context).inf…iewholder, parent, false)", false));
        }
    }

    public static final class b extends hk.c implements com.alibaba.global.payment.sdk.viewmodel.r {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final C0250e0<com.alibaba.arch.lifecycle.b<com.alibaba.global.payment.sdk.viewmodel.a0>> f11527c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final ArrayList f11528d;

        @SourceDebugExtension({"SMAP\nPaymentShowMoreViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentShowMoreViewHolder.kt\ncom/alibaba/global/payment/ui/viewholder2/PaymentShowMoreViewHolder$PaymentShowMoreViewModel$unfoldRadioList$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,78:1\n350#2,7:79\n819#2:86\n847#2,2:87\n*S KotlinDebug\n*F\n+ 1 PaymentShowMoreViewHolder.kt\ncom/alibaba/global/payment/ui/viewholder2/PaymentShowMoreViewHolder$PaymentShowMoreViewModel$unfoldRadioList$1\n*L\n63#1:79,7\n64#1:86\n64#1:87,2\n*E\n"})
        public static final class a implements com.alibaba.global.payment.sdk.viewmodel.a0 {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public a() {
            }

            @Override // com.alibaba.global.payment.sdk.viewmodel.a0
            @NotNull
            public final com.alibaba.global.payment.sdk.model.e a(@NotNull com.alibaba.global.payment.sdk.model.e eVar) {
                int i10 = 0;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-2056969811")) {
                    return (com.alibaba.global.payment.sdk.model.e) iSurgeon.surgeon$dispatch("-2056969811", new Object[]{this, eVar});
                }
                ArrayList arrayList = new ArrayList();
                Iterator<hk.a> it = eVar.d().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i10 = -1;
                        break;
                    }
                    if (it.next() instanceof b) {
                        break;
                    }
                    i10++;
                }
                List<hk.a> listD = eVar.d();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listD) {
                    if (!(((hk.a) obj) instanceof b)) {
                        arrayList2.add(obj);
                    }
                }
                arrayList.addAll(arrayList2);
                arrayList.addAll(i10, b.this.f11528d);
                return new com.alibaba.global.payment.sdk.model.e(eVar.h(), arrayList, eVar.g(), eVar.k(), eVar.a(), eVar.i(), eVar.e(), eVar.o(), eVar.m(), eVar.n(), eVar.l());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull IDMComponent iDMComponent) {
            super(iDMComponent, "native$showMorePaymentMethod");
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            this.f11527c = new C0250e0<>();
            this.f11528d = new ArrayList();
        }

        public final void X0(@NotNull List<? extends hk.a> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1813152443")) {
                iSurgeon.surgeon$dispatch("-1813152443", new Object[]{this, list});
            } else {
                kotlin.jvm.internal.i.f(list, VerifyEntryActivity.SCENE_LIST);
                this.f11528d.addAll(list);
            }
        }

        public final void Y0() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1477778239")) {
                iSurgeon.surgeon$dispatch("-1477778239", new Object[]{this});
                return;
            }
            getData().writeFields("fold", Boolean.FALSE);
            ISurgeon iSurgeon2 = $surgeonFlag;
            (InstrumentAPI.support(iSurgeon2, "-1271290187") ? (C0250e0) iSurgeon2.surgeon$dispatch("-1271290187", new Object[]{this}) : this.f11527c).j(new com.alibaba.arch.lifecycle.b<>(new a()));
        }

        @Override // com.alibaba.global.payment.sdk.viewmodel.r
        public final LiveData a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1271290187") ? (C0250e0) iSurgeon.surgeon$dispatch("-1271290187", new Object[]{this}) : this.f11527c;
        }
    }

    public PaymentShowMoreViewHolder(@NotNull View view) {
        super(view, 0);
        this.f11526c = (TextView) view.findViewById(2131367925);
    }

    public static void U(b bVar, PaymentShowMoreViewHolder paymentShowMoreViewHolder, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1789738975")) {
            iSurgeon.surgeon$dispatch("-1789738975", new Object[]{bVar, paymentShowMoreViewHolder, view});
            return;
        }
        kotlin.jvm.internal.i.f(bVar, "$viewModel");
        bVar.Y0();
        paymentShowMoreViewHolder.V(bVar.getData());
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(hk.a aVar) {
        final int i10 = 0;
        final b bVar = (b) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-78730309")) {
            iSurgeon.surgeon$dispatch("-78730309", new Object[]{this, bVar});
            return;
        }
        kotlin.jvm.internal.i.f(bVar, "viewModel");
        IDMComponent data = bVar.getData();
        TextView textView = this.f11526c;
        if (textView == null) {
            return;
        }
        JSONObject fields = data.getFields();
        if (fields != null) {
            String string = fields.getString("foldTitle");
            if (string == null || kotlin.text.w.E(string)) {
                textView.setText(CodeInputView.EMPTY_TEXT);
            } else {
                textView.setVisibility(0);
                textView.setText(string);
            }
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.global.payment.ui.viewholder2.s0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i10) {
                        case 0:
                            PaymentShowMoreViewHolder.U((PaymentShowMoreViewHolder.b) bVar, (PaymentShowMoreViewHolder) this, view);
                            break;
                        case 1:
                            PlaceOrderOneClickActivity.q((Integer) bVar, (PlaceOrderOneClickActivity) this, view);
                            break;
                        default:
                            BaseSummaryInfoLayout.f.T((SummaryLineItem) bVar, (BaseSummaryInfoLayout.f) this, view);
                            break;
                    }
                }
            });
        }
        V(bVar.getData());
    }

    public final void V(IDMComponent iDMComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "190732615")) {
            iSurgeon.surgeon$dispatch("190732615", new Object[]{this, iDMComponent});
            return;
        }
        JSONObject fields = iDMComponent.getFields();
        Boolean bool = fields != null ? fields.getBoolean("fold") : null;
        this.itemView.setVisibility(bool == null ? false : bool.booleanValue() ? 0 : 8);
    }
}
