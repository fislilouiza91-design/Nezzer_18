package com.alibaba.global.payment.ui.viewholder2;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.LiveData;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.global.payment.ui.pojo.SingleSelectedList;
import com.alibaba.global.payment.ui.widgets.MultipleLinesSingleSelectContainer;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentSingleSelectViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewholder2/PaymentSingleSelectViewHolder$c;", "a", "b", "c", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaymentSingleSelectViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final TextView f11530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final MultipleLinesSingleSelectContainer f11531d;

    public static final class a implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1303112313")) {
                return (hk.a) iSurgeon.surgeon$dispatch("-1303112313", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$selectList")) {
                return new c(iDMComponent);
            }
            return null;
        }
    }

    public static final class b extends PaymentBaseComponent<c> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1804217427")) {
                return (PaymentSingleSelectViewHolder) iSurgeon.surgeon$dispatch("1804217427", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            return new PaymentSingleSelectViewHolder(com.alibaba.aliexpress.android.search.widget.j.a(2131560434, viewGroup, viewGroup, "from(parent.context).inf…iewholder, parent, false)", false));
        }
    }

    public static final class c extends hk.c implements com.alibaba.global.payment.sdk.viewmodel.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final IDMComponent f11532c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final C0250e0<com.alibaba.arch.lifecycle.b<hk.a>> f11533d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public final SingleSelectedList f11534e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull IDMComponent iDMComponent) {
            Object obj;
            super(iDMComponent, "native$selectList");
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            this.f11532c = iDMComponent;
            this.f11533d = new C0250e0<>();
            try {
                obj = Result.constructor-impl((SingleSelectedList) JSON.parseObject(iDMComponent.getFields().toString(), SingleSelectedList.class));
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
            this.f11534e = (SingleSelectedList) (Result.isFailure-impl(obj) ? null : obj);
        }

        @Override // hk.c
        public final void V(@NotNull kv1.p<? super Boolean, Object, kotlin.l> pVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1950730781")) {
                iSurgeon.surgeon$dispatch("1950730781", new Object[]{this, pVar});
            } else {
                super.V(pVar);
            }
        }

        @Override // hk.c
        public final void X(@NotNull kv1.p<? super Boolean, ? super Map<String, ? extends Object>, kotlin.l> pVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1965029677")) {
                iSurgeon.surgeon$dispatch("1965029677", new Object[]{this, pVar});
                return;
            }
            IDMComponent iDMComponent = this.f11532c;
            iDMComponent.record();
            Boolean bool = Boolean.TRUE;
            pVar.invoke(bool, kotlin.collections.i0.i(new Pair[]{new Pair("showEdit", bool), new Pair("collectParams", kotlin.collections.h0.b(new Pair("selectedId", iDMComponent.getFields().get("selectedId"))))}));
        }

        @Nullable
        public final SingleSelectedList X0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2085667746") ? (SingleSelectedList) iSurgeon.surgeon$dispatch("2085667746", new Object[]{this}) : this.f11534e;
        }

        public final void Y0(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1459385837")) {
                iSurgeon.surgeon$dispatch("1459385837", new Object[]{this, str});
                return;
            }
            kotlin.jvm.internal.i.f(str, "selectId");
            IDMComponent iDMComponent = this.f11532c;
            iDMComponent.record();
            iDMComponent.writeFields("selectedId", str);
            SingleSelectedList singleSelectedList = this.f11534e;
            if (singleSelectedList != null) {
                singleSelectedList.selectedId = str;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            (InstrumentAPI.support(iSurgeon2, "184548426") ? (C0250e0) iSurgeon2.surgeon$dispatch("184548426", new Object[]{this}) : this.f11533d).j(new com.alibaba.arch.lifecycle.b<>(this));
            V0("click", null);
        }

        @Override // com.alibaba.global.payment.sdk.viewmodel.b
        public final LiveData f() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "184548426") ? (C0250e0) iSurgeon.surgeon$dispatch("184548426", new Object[]{this}) : this.f11533d;
        }
    }

    public PaymentSingleSelectViewHolder(@NotNull View view) {
        super(view, 0);
        View viewFindViewById = view.findViewById(2131368062);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.tv_title)");
        this.f11530c = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131365064);
        kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.id.mlssc_container)");
        this.f11531d = (MultipleLinesSingleSelectContainer) viewFindViewById2;
    }

    public static void U(c cVar, SingleSelectedList.Item item) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1298036689")) {
            iSurgeon.surgeon$dispatch("1298036689", new Object[]{cVar, item});
            return;
        }
        kotlin.jvm.internal.i.f(cVar, "$viewModel");
        String str = item.id;
        kotlin.jvm.internal.i.e(str, "item.id");
        cVar.Y0(str);
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(hk.a aVar) {
        c cVar = (c) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2102866323")) {
            iSurgeon.surgeon$dispatch("-2102866323", new Object[]{this, cVar});
            return;
        }
        kotlin.jvm.internal.i.f(cVar, "viewModel");
        SingleSelectedList singleSelectedListX0 = cVar.X0();
        MultipleLinesSingleSelectContainer multipleLinesSingleSelectContainer = this.f11531d;
        TextView textView = this.f11530c;
        if (singleSelectedListX0 == null) {
            textView.setText((CharSequence) null);
            multipleLinesSingleSelectContainer.setData(null);
        } else {
            SingleSelectedList singleSelectedListX1 = cVar.X0();
            textView.setText(singleSelectedListX1 != null ? singleSelectedListX1.title : null);
            multipleLinesSingleSelectContainer.setOnSelectedChangeListener(new t0(cVar));
            multipleLinesSingleSelectContainer.setData(cVar.X0());
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-856754099")) {
            iSurgeon2.surgeon$dispatch("-856754099", new Object[]{this, textView});
            return;
        }
        if (textView == null) {
            return;
        }
        if (textView.getText() != null && TextUtils.isEmpty(textView.getText().toString())) {
            textView.setVisibility(8);
        } else if (textView.getText() == null) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }
}
