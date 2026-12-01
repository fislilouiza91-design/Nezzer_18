package com.alibaba.global.payment.ui.viewholder2;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.LiveData;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.global.payment.ui.pojo.OperationButtonGroupData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.module.cart.widget.AddonUniProgressBar;
import com.aliexpress.w.library.page.setting.rep.SettingRepository;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentResultFooterOperationViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewholder2/PaymentResultFooterOperationViewHolder$b;", "a", "b", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPaymentResultFooterOperationViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentResultFooterOperationViewHolder.kt\ncom/alibaba/global/payment/ui/viewholder2/PaymentResultFooterOperationViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,125:1\n1855#2,2:126\n288#2,2:128\n*S KotlinDebug\n*F\n+ 1 PaymentResultFooterOperationViewHolder.kt\ncom/alibaba/global/payment/ui/viewholder2/PaymentResultFooterOperationViewHolder\n*L\n35#1:126,2\n75#1:128,2\n*E\n"})
public final class PaymentResultFooterOperationViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final ImageView f11510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final TextView f11511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final TextView f11512e;

    public static final class a extends PaymentBaseComponent<b> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1542941824")) {
                return (PaymentResultFooterOperationViewHolder) iSurgeon.surgeon$dispatch("-1542941824", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            return new PaymentResultFooterOperationViewHolder(com.alibaba.aliexpress.android.search.widget.j.a(2131560413, viewGroup, viewGroup, "from(parent.context)\n   …iewholder, parent, false)", false));
        }
    }

    public static final class b extends hk.c implements hk.d, com.alibaba.global.payment.sdk.viewmodel.p {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final OperationButtonGroupData f11513c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final C0250e0<String> f11514d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public final C0250e0<com.alibaba.arch.lifecycle.b<com.alibaba.global.payment.sdk.viewmodel.p.a>> f11515e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull IDMComponent iDMComponent) {
            Object obj;
            super(iDMComponent, "native$operation");
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            try {
                obj = Result.constructor-impl((OperationButtonGroupData) JSON.parseObject(iDMComponent.getFields().toString(), OperationButtonGroupData.class));
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
            this.f11513c = (OperationButtonGroupData) (Result.isFailure-impl(obj) ? null : obj);
            this.f11514d = new C0250e0<>();
            this.f11515e = new C0250e0<>();
        }

        @Nullable
        public final OperationButtonGroupData X0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-734285215") ? (OperationButtonGroupData) iSurgeon.surgeon$dispatch("-734285215", new Object[]{this}) : this.f11513c;
        }

        @NotNull
        public final C0250e0<String> Y0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-397048735") ? (C0250e0) iSurgeon.surgeon$dispatch("-397048735", new Object[]{this}) : this.f11514d;
        }

        public final void Z0() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1105289713")) {
                iSurgeon.surgeon$dispatch("-1105289713", new Object[]{this, "CUSTOM_INFORMATION"});
            } else {
                this.f11514d.j("CUSTOM_INFORMATION");
            }
        }

        public final void a1(@Nullable String str, @Nullable String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-19513448")) {
                iSurgeon.surgeon$dispatch("-19513448", new Object[]{this, str, str2});
                return;
            }
            if (str == null || str.length() <= 0) {
                return;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            C0250e0<com.alibaba.arch.lifecycle.b<com.alibaba.global.payment.sdk.viewmodel.p.a>> c0250e0 = InstrumentAPI.support(iSurgeon2, "-829175396") ? (C0250e0) iSurgeon2.surgeon$dispatch("-829175396", new Object[]{this}) : this.f11515e;
            if (str2 == null) {
                str2 = "common";
            }
            c0250e0.j(new com.alibaba.arch.lifecycle.b<>(new com.alibaba.global.payment.sdk.viewmodel.p.a(str, str2, false, null, 12)));
        }

        @Override // com.alibaba.global.payment.sdk.viewmodel.p
        public final LiveData u() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-829175396") ? (C0250e0) iSurgeon.surgeon$dispatch("-829175396", new Object[]{this}) : this.f11515e;
        }
    }

    public PaymentResultFooterOperationViewHolder(@NotNull View view) {
        super(view, 0);
        View viewFindViewById = view.findViewById(2131366283);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.secondaryIcon)");
        this.f11510c = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131365503);
        kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.id.primaryTitle)");
        this.f11511d = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(2131365502);
        kotlin.jvm.internal.i.e(viewFindViewById3, "itemView.findViewById(R.id.primarySecondaryTitle)");
        this.f11512e = (TextView) viewFindViewById3;
    }

    public static void U(b bVar, OperationButtonGroupData.ButtonItemData buttonItemData, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1216705177")) {
            iSurgeon.surgeon$dispatch("-1216705177", new Object[]{bVar, buttonItemData, view});
        } else {
            kotlin.jvm.internal.i.f(bVar, "$viewModel");
            bVar.a1(buttonItemData.redirectUrl, buttonItemData.type);
        }
    }

    public static void V(b bVar, OperationButtonGroupData.ButtonItemData buttonItemData, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1859982502")) {
            iSurgeon.surgeon$dispatch("1859982502", new Object[]{bVar, buttonItemData, view});
        } else {
            kotlin.jvm.internal.i.f(bVar, "$viewModel");
            bVar.a1(buttonItemData.redirectUrl, buttonItemData.type);
        }
    }

    public static void W(PaymentResultFooterOperationViewHolder paymentResultFooterOperationViewHolder, String str) {
        OperationButtonGroupData operationButtonGroupDataX0;
        List<OperationButtonGroupData.ButtonItemData> list;
        Object next;
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1210390116")) {
            iSurgeon.surgeon$dispatch("-1210390116", new Object[]{paymentResultFooterOperationViewHolder, str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        kotlin.jvm.internal.i.e(str, "type");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1124023228")) {
            iSurgeon2.surgeon$dispatch("-1124023228", new Object[]{paymentResultFooterOperationViewHolder, str});
            return;
        }
        b bVar = (b) paymentResultFooterOperationViewHolder.f11179b;
        if (bVar == null || (operationButtonGroupDataX0 = bVar.X0()) == null || (list = operationButtonGroupDataX0.buttons) == null) {
            return;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            String str3 = ((OperationButtonGroupData.ButtonItemData) next).type;
            if (str3 != null && str3.equals(str)) {
                break;
            }
        }
        OperationButtonGroupData.ButtonItemData buttonItemData = (OperationButtonGroupData.ButtonItemData) next;
        if (buttonItemData == null || (str2 = buttonItemData.style) == null) {
            return;
        }
        int iHashCode = str2.hashCode();
        if (iHashCode == -817598092) {
            if (str2.equals(OperationButtonGroupData.SECONDARY_BUTTON_STYLE)) {
                paymentResultFooterOperationViewHolder.f11510c.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView = paymentResultFooterOperationViewHolder.f11512e;
        if (iHashCode == -623106670) {
            if (str2.equals(OperationButtonGroupData.PRIMARY_SECONDARY_BUTTON_STYLE)) {
                textView.setVisibility(8);
            }
        } else if (iHashCode == -314765822 && str2.equals(OperationButtonGroupData.PRIMARY_BUTTON_STYLE)) {
            paymentResultFooterOperationViewHolder.f11511d.setVisibility(8);
            textView.setBackgroundResource(2131232040);
            textView.setTextColor(Color.parseColor("#FFFFFF"));
        }
    }

    public static void X(b bVar, OperationButtonGroupData.ButtonItemData buttonItemData, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "641702885")) {
            iSurgeon.surgeon$dispatch("641702885", new Object[]{bVar, buttonItemData, view});
            return;
        }
        kotlin.jvm.internal.i.f(bVar, "$viewModel");
        bVar.a1(buttonItemData.redirectUrl, buttonItemData.type);
        com.alibaba.global.payment.sdk.util.p.c("paymentresultpage_foot_btn1", kotlin.collections.i0.k(new Pair[]{new Pair("url", buttonItemData.redirectUrl)}), OperationButtonGroupData.POSITION_TYPE_FOOT);
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(hk.a aVar) {
        List<OperationButtonGroupData.ButtonItemData> list;
        final int i10 = 0;
        final b bVar = (b) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1205761370")) {
            iSurgeon.surgeon$dispatch("1205761370", new Object[]{this, bVar});
            return;
        }
        kotlin.jvm.internal.i.f(bVar, "viewModel");
        TextView textView = this.f11511d;
        textView.setVisibility(8);
        ImageView imageView = this.f11510c;
        imageView.setVisibility(8);
        TextView textView2 = this.f11512e;
        textView2.setVisibility(8);
        OperationButtonGroupData operationButtonGroupDataX0 = bVar.X0();
        if (operationButtonGroupDataX0 != null && (list = operationButtonGroupDataX0.buttons) != null) {
            for (final OperationButtonGroupData.ButtonItemData buttonItemData : list) {
                String str = buttonItemData.style;
                if (str != null) {
                    int iHashCode = str.hashCode();
                    if (iHashCode != -817598092) {
                        if (iHashCode != -623106670) {
                            if (iHashCode == -314765822 && str.equals(OperationButtonGroupData.PRIMARY_BUTTON_STYLE)) {
                                textView.setText(buttonItemData.text);
                                textView.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.global.payment.ui.viewholder2.p0
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        switch (i10) {
                                            case 0:
                                                PaymentResultFooterOperationViewHolder.X((PaymentResultFooterOperationViewHolder.b) bVar, (OperationButtonGroupData.ButtonItemData) buttonItemData, view);
                                                break;
                                            case 1:
                                                AddonUniProgressBar.b(view, (AddonUniProgressBar) bVar, (String) buttonItemData);
                                                break;
                                            default:
                                                f41.e.c.a0((f41.e.c) bVar, (h41.b.a) buttonItemData, view);
                                                break;
                                        }
                                    }
                                });
                                textView.setVisibility(0);
                                com.alibaba.global.payment.sdk.util.p.h("paymentresultpage_foot_btn1_exp", new LinkedHashMap(), OperationButtonGroupData.POSITION_TYPE_FOOT);
                            }
                        } else if (str.equals(OperationButtonGroupData.PRIMARY_SECONDARY_BUTTON_STYLE)) {
                            textView2.setText(buttonItemData.text);
                            textView2.setOnClickListener(new ae1.f(bVar, buttonItemData, 1));
                            textView2.setVisibility(0);
                        }
                    } else if (str.equals(OperationButtonGroupData.SECONDARY_BUTTON_STYLE)) {
                        imageView.setOnClickListener(new ae1.e(bVar, buttonItemData, 1));
                        imageView.setVisibility(0);
                    }
                }
            }
        }
        androidx.p002lifecycle.x owner = getOwner();
        if (owner != null) {
            bVar.Y0().l(owner);
            bVar.Y0().f(owner, new androidx.p002lifecycle.f0() { // from class: com.alibaba.global.payment.ui.viewholder2.q0
                @Override // androidx.p002lifecycle.f0
                public final void onChanged(Object obj) {
                    switch (i10) {
                        case 0:
                            PaymentResultFooterOperationViewHolder.W((PaymentResultFooterOperationViewHolder) this, (String) obj);
                            break;
                        default:
                            SettingRepository.a((SettingRepository.getStartData.1.1) this, obj);
                            break;
                    }
                }
            });
        }
    }
}
