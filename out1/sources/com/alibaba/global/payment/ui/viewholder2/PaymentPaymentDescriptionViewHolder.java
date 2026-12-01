package com.alibaba.global.payment.ui.viewholder2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.global.payment.ui.pojo.Description;
import com.alibaba.global.payment.ui.pojo.DescriptionItem;
import com.alibaba.global.payment.ui.widgets.PaymentDescriptionItemLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentPaymentDescriptionViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewholder2/PaymentPaymentDescriptionViewHolder$c;", "a", "b", "c", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPaymentPaymentDescriptionViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentPaymentDescriptionViewHolder.kt\ncom/alibaba/global/payment/ui/viewholder2/PaymentPaymentDescriptionViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,82:1\n1855#2,2:83\n*S KotlinDebug\n*F\n+ 1 PaymentPaymentDescriptionViewHolder.kt\ncom/alibaba/global/payment/ui/viewholder2/PaymentPaymentDescriptionViewHolder\n*L\n45#1:83,2\n*E\n"})
public final class PaymentPaymentDescriptionViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final ViewGroup f11463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final TextView f11464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final LinearLayout f11465e;

    public static final class a implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            Object obj;
            Object obj2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "959768363")) {
                return (hk.a) iSurgeon.surgeon$dispatch("959768363", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            Description description = null;
            if (!com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$paymentDescription")) {
                return null;
            }
            c cVar = new c(iDMComponent, "native$paymentDescription");
            try {
                obj = Result.constructor-impl((Description) JSON.parseObject(iDMComponent.getFields().toString(), Description.class));
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            Description description2 = (Description) obj;
            if (description2 != null) {
                String str = description2.content;
                if (str != null) {
                    try {
                        obj2 = Result.constructor-impl(JSON.parseArray(str, DescriptionItem.class));
                    } catch (Throwable th3) {
                        obj2 = Result.constructor-impl(kotlin.g.a(th3));
                    }
                    List<DescriptionItem> list = (List) (Result.isFailure-impl(obj2) ? null : obj2);
                    description2.mItemList = list;
                    if (list == null) {
                        DescriptionItem descriptionItem = new DescriptionItem();
                        descriptionItem.content = description2.content;
                        kotlin.l lVar = kotlin.l.a;
                        description2.mItemList = kotlin.collections.r.i(new DescriptionItem[]{descriptionItem});
                    }
                }
                description = description2;
            }
            cVar.f11466c = description;
            return cVar;
        }
    }

    public static final class b extends PaymentBaseComponent<c> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1086921091")) {
                return (PaymentPaymentDescriptionViewHolder) iSurgeon.surgeon$dispatch("-1086921091", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            return new PaymentPaymentDescriptionViewHolder(com.alibaba.aliexpress.android.search.widget.j.a(2131560397, viewGroup, viewGroup, "from(parent.context).inf…tion_item, parent, false)", false));
        }
    }

    @SourceDebugExtension({"SMAP\nPaymentPaymentDescriptionViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentPaymentDescriptionViewHolder.kt\ncom/alibaba/global/payment/ui/viewholder2/PaymentPaymentDescriptionViewHolder$PaymentPaymentDescriptionViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,82:1\n1#2:83\n*E\n"})
    public static final class c extends hk.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public Description f11466c;

        @Nullable
        public final Description X0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-219505151") ? (Description) iSurgeon.surgeon$dispatch("-219505151", new Object[]{this}) : this.f11466c;
        }
    }

    public PaymentPaymentDescriptionViewHolder(@NotNull View view) {
        super(view, 0);
        View viewFindViewById = view.findViewById(2131364888);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.ll_title)");
        this.f11463c = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131368062);
        kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.id.tv_title)");
        this.f11464d = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(2131364724);
        kotlin.jvm.internal.i.e(viewFindViewById3, "itemView.findViewById(R.id.ll_item_container)");
        this.f11465e = (LinearLayout) viewFindViewById3;
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(hk.a aVar) {
        List<DescriptionItem> list;
        List<DescriptionItem> list2;
        List<DescriptionItem> list3;
        c cVar = (c) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2037247711")) {
            iSurgeon.surgeon$dispatch("2037247711", new Object[]{this, cVar});
            return;
        }
        kotlin.jvm.internal.i.f(cVar, "viewModel");
        LinearLayout linearLayout = this.f11465e;
        linearLayout.removeAllViews();
        Description descriptionX0 = cVar.X0();
        ViewGroup viewGroup = this.f11463c;
        if (descriptionX0 == null) {
            viewGroup.setVisibility(8);
            linearLayout.setVisibility(8);
            return;
        }
        viewGroup.setVisibility(0);
        Description descriptionX1 = cVar.X0();
        this.f11464d.setText(descriptionX1 != null ? descriptionX1.title : null);
        Description descriptionX2 = cVar.X0();
        if (descriptionX2 != null && (list3 = descriptionX2.mItemList) != null && list3.isEmpty()) {
            linearLayout.setVisibility(8);
            return;
        }
        linearLayout.setVisibility(0);
        Description descriptionX3 = cVar.X0();
        if (descriptionX3 == null || (list = descriptionX3.mItemList) == null) {
            return;
        }
        for (DescriptionItem descriptionItem : list) {
            PaymentDescriptionItemLayout paymentDescriptionItemLayout = new PaymentDescriptionItemLayout(this.itemView.getContext());
            linearLayout.addView(paymentDescriptionItemLayout, new LinearLayout.LayoutParams(-1, -2));
            Description descriptionX4 = cVar.X0();
            paymentDescriptionItemLayout.setData(descriptionItem, ((descriptionX4 == null || (list2 = descriptionX4.mItemList) == null) ? 0 : list2.size()) > 1);
        }
    }
}
