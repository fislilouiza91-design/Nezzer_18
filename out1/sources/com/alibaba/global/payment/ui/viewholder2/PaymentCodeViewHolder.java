package com.alibaba.global.payment.ui.viewholder2;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.LiveData;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.global.payment.ui.pojo.CreditInfo;
import com.alibaba.global.payment.ui.utils.PaymentCodeHtmlHandler;
import com.alibaba.global.payment.ui.widgets.HtmlImageTextContainer;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.module.global.payment.test.AEPaymentSceneTestFragment;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentCodeViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewholder2/PaymentCodeViewHolder$c;", "a", "b", "c", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaymentCodeViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final ImageView f11390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final ImageView f11391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final ViewGroup f11392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final HtmlImageTextContainer f11393f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final n f11394g;

    public static final class a implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2081935961")) {
                return (hk.a) iSurgeon.surgeon$dispatch("2081935961", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$paymentCode")) {
                return new c(iDMComponent);
            }
            return null;
        }
    }

    public static final class b extends PaymentBaseComponent<c> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1308168552")) {
                return (PaymentCodeViewHolder) iSurgeon.surgeon$dispatch("-1308168552", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            return new PaymentCodeViewHolder(com.alibaba.aliexpress.android.search.widget.j.a(2131560343, viewGroup, viewGroup, "from(parent.context).inf…iewholder, parent, false)", false));
        }
    }

    public static final class c extends hk.c implements com.alibaba.global.payment.sdk.viewmodel.s, com.alibaba.global.payment.sdk.viewmodel.h {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final IDMComponent f11395c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final CreditInfo f11396d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public final C0250e0<com.alibaba.arch.lifecycle.b<String>> f11397e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NotNull
        public final C0250e0<com.alibaba.arch.lifecycle.b<String>> f11398f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull IDMComponent iDMComponent) {
            Object obj;
            super(iDMComponent, "native$paymentCode");
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            this.f11395c = iDMComponent;
            try {
                obj = Result.constructor-impl((CreditInfo) JSON.parseObject(iDMComponent.getFields().toString(), CreditInfo.class));
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
            this.f11396d = (CreditInfo) (Result.isFailure-impl(obj) ? null : obj);
            this.f11397e = new C0250e0<>();
            this.f11398f = new C0250e0<>();
        }

        public final void X0(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-303428415")) {
                iSurgeon.surgeon$dispatch("-303428415", new Object[]{this, str});
            } else if (str != null) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                (InstrumentAPI.support(iSurgeon2, "867932848") ? (C0250e0) iSurgeon2.surgeon$dispatch("867932848", new Object[]{this}) : this.f11397e).j(new com.alibaba.arch.lifecycle.b<>(str));
            }
        }

        @Nullable
        public final CreditInfo Y0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-163375053") ? (CreditInfo) iSurgeon.surgeon$dispatch("-163375053", new Object[]{this}) : this.f11396d;
        }

        public final void Z0(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-687275050")) {
                iSurgeon.surgeon$dispatch("-687275050", new Object[]{this, str});
            } else {
                ISurgeon iSurgeon2 = $surgeonFlag;
                (InstrumentAPI.support(iSurgeon2, "1939452443") ? (C0250e0) iSurgeon2.surgeon$dispatch("1939452443", new Object[]{this}) : this.f11398f).j(new com.alibaba.arch.lifecycle.b<>(str));
            }
        }

        @Override // com.alibaba.global.payment.sdk.viewmodel.h
        public final LiveData p0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "867932848") ? (C0250e0) iSurgeon.surgeon$dispatch("867932848", new Object[]{this}) : this.f11397e;
        }

        @Override // com.alibaba.global.payment.sdk.viewmodel.s
        public final LiveData q() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1939452443") ? (C0250e0) iSurgeon.surgeon$dispatch("1939452443", new Object[]{this}) : this.f11398f;
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [com.alibaba.global.payment.ui.viewholder2.n] */
    public PaymentCodeViewHolder(@NotNull final View view) {
        super(view, 0);
        View viewFindViewById = view.findViewById(2131364269);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.iv_image)");
        this.f11390c = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131364197);
        kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.id.iv_download)");
        this.f11391d = (ImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(2131364660);
        kotlin.jvm.internal.i.e(viewFindViewById3, "itemView.findViewById(R.id.ll_download)");
        this.f11392e = (ViewGroup) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(2131363771);
        kotlin.jvm.internal.i.e(viewFindViewById4, "itemView.findViewById(R.id.hitc_image)");
        this.f11393f = (HtmlImageTextContainer) viewFindViewById4;
        final int i10 = 0;
        this.f11394g = new View.OnClickListener() { // from class: com.alibaba.global.payment.ui.viewholder2.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                switch (i10) {
                    case 0:
                        PaymentCodeViewHolder.U((PaymentCodeViewHolder) this, (View) view, view2);
                        break;
                    case 1:
                        com.aliexpress.android.moduleaisku.ui.component.propview.horizontal.f.a.W((com.aliexpress.android.moduleaisku.ui.component.propview.horizontal.f) this, (GalaxySKUPropertyValue) view, view2);
                        break;
                    default:
                        AEPaymentSceneTestFragment.initData.2.a((com.aliexpress.module.global.payment.test.p) this, (com.aliexpress.module.global.payment.test.b.b) view, view2);
                        break;
                }
            }
        };
    }

    public static void U(PaymentCodeViewHolder paymentCodeViewHolder, View view, View view2) throws Throwable {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1898432653")) {
            iSurgeon.surgeon$dispatch("1898432653", new Object[]{paymentCodeViewHolder, view, view2});
            return;
        }
        kotlin.jvm.internal.i.f(paymentCodeViewHolder, "this$0");
        Context context = sj.f.f15910b;
        if (context != null) {
            String strA = com.alibaba.global.payment.ui.utils.d.a(context, com.alibaba.global.payment.ui.utils.o.a(context.getResources().getColor(2131100286), paymentCodeViewHolder.f11392e), System.currentTimeMillis() + ".png");
            if (TextUtils.isEmpty(strA)) {
                Toast.makeText(view.getContext(), 2131890275, 1).show();
                return;
            }
            c cVar = (c) paymentCodeViewHolder.f11179b;
            if (cVar != null) {
                kotlin.jvm.internal.i.e(strA, "localPath");
                cVar.Z0(strA);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [com.alibaba.global.payment.ui.viewholder2.PaymentCodeViewHolder$onBindData$1$1] */
    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    public final void T(hk.a aVar) {
        final c cVar = (c) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1696722454")) {
            iSurgeon.surgeon$dispatch("1696722454", new Object[]{this, cVar});
            return;
        }
        kotlin.jvm.internal.i.f(cVar, "viewModel");
        CreditInfo creditInfoY0 = cVar.Y0();
        ImageView imageView = this.f11390c;
        HtmlImageTextContainer htmlImageTextContainer = this.f11393f;
        ImageView imageView2 = this.f11391d;
        if (creditInfoY0 == null) {
            imageView2.setOnClickListener(null);
            V(imageView, null);
            htmlImageTextContainer.setHtml(null);
            return;
        }
        CreditInfo creditInfoY1 = cVar.Y0();
        String str = creditInfoY1 != null ? creditInfoY1.downloadIcon : null;
        if (str == null || str.length() == 0) {
            imageView2.setOnClickListener(null);
            V(imageView2, null);
        } else {
            imageView2.setOnClickListener(this.f11394g);
            CreditInfo creditInfoY2 = cVar.Y0();
            V(imageView2, creditInfoY2 != null ? creditInfoY2.downloadIcon : null);
        }
        CreditInfo creditInfoY3 = cVar.Y0();
        V(imageView, creditInfoY3 != null ? creditInfoY3.iconUrl : null);
        Context context = sj.f.f15910b;
        if (context != null) {
            htmlImageTextContainer.setHtmlHandler(new PaymentCodeHtmlHandler(context, new kv1.l<String, kotlin.l>() { // from class: com.alibaba.global.payment.ui.viewholder2.PaymentCodeViewHolder$onBindData$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((String) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@Nullable String str2) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "605494339")) {
                        iSurgeon2.surgeon$dispatch("605494339", new Object[]{this, str2});
                    } else {
                        cVar.X0(str2);
                    }
                }
            }));
        }
        CreditInfo creditInfoY4 = cVar.Y0();
        String str2 = creditInfoY4 != null ? creditInfoY4.content : null;
        if (str2 == null || str2.length() == 0) {
            htmlImageTextContainer.setHtml(null);
        } else {
            CreditInfo creditInfoY5 = cVar.Y0();
            htmlImageTextContainer.setHtml(creditInfoY5 != null ? creditInfoY5.content : null);
        }
    }

    public final void V(ImageView imageView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-213742778")) {
            iSurgeon.surgeon$dispatch("-213742778", new Object[]{this, str, imageView});
            return;
        }
        if (imageView != null) {
            if (TextUtils.isEmpty(str)) {
                dp0.f fVar = yj.a.f17348b;
                if (fVar != null) {
                    fVar.b(imageView, (String) null);
                    return;
                }
                return;
            }
            dp0.f fVar2 = yj.a.f17348b;
            if (fVar2 != null) {
                fVar2.b(imageView, str);
            }
        }
    }
}
