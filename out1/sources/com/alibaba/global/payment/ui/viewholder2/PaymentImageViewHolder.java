package com.alibaba.global.payment.ui.viewholder2;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.global.payment.ui.pojo.ImageData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentImageViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewholder2/PaymentImageViewHolder$c;", "a", "b", "c", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaymentImageViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final ImageView f11428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final LinearLayout f11429d;

    public static final class a implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "561796633")) {
                return (hk.a) iSurgeon.surgeon$dispatch("561796633", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (!com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$image")) {
                return null;
            }
            c cVar = new c(iDMComponent, "native$image");
            try {
                obj = Result.constructor-impl((ImageData) JSON.parseObject(iDMComponent.getFields().toString(), ImageData.class));
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
            cVar.f11430c = (ImageData) (Result.isFailure-impl(obj) ? null : obj);
            return cVar;
        }
    }

    public static final class b extends PaymentBaseComponent<c> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1127119020")) {
                return (PaymentImageViewHolder) iSurgeon.surgeon$dispatch("-1127119020", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            return new PaymentImageViewHolder(com.alibaba.aliexpress.android.search.widget.j.a(2131560443, viewGroup, viewGroup, "from(parent.context).inf…mage_item, parent, false)", false));
        }
    }

    public static final class c extends hk.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public ImageData f11430c;

        @Nullable
        public final ImageData X0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "776689331") ? (ImageData) iSurgeon.surgeon$dispatch("776689331", new Object[]{this}) : this.f11430c;
        }
    }

    public PaymentImageViewHolder(@NotNull View view) {
        super(view, 0);
        View viewFindViewById = view.findViewById(2131364269);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.iv_image)");
        this.f11428c = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131364543);
        kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.id.linearLayout)");
        this.f11429d = (LinearLayout) viewFindViewById2;
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(hk.a aVar) {
        dp0.f fVar;
        ViewGroup.LayoutParams layoutParams;
        c cVar = (c) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "25124398")) {
            iSurgeon.surgeon$dispatch("25124398", new Object[]{this, cVar});
            return;
        }
        kotlin.jvm.internal.i.f(cVar, "viewModel");
        ImageData imageDataX0 = cVar.X0();
        if (imageDataX0 != null) {
            double d10 = imageDataX0.imageHeight;
            ImageView imageView = this.f11428c;
            if (d10 > 0.0d && (layoutParams = imageView.getLayoutParams()) != null) {
                Context context = this.itemView.getContext();
                kotlin.jvm.internal.i.e(context, "itemView.context");
                layoutParams.height = com.alibaba.global.payment.sdk.util.h.a(context, (float) imageDataX0.imageHeight);
                imageView.setLayoutParams(layoutParams);
            }
            if (!TextUtils.isEmpty(imageDataX0.imageUrl) && (fVar = yj.a.f17348b) != null) {
                fVar.b(imageView, imageDataX0.imageUrl);
            }
            String str = imageDataX0.imageAlignment;
            if (str != null) {
                int iHashCode = str.hashCode();
                LinearLayout linearLayout = this.f11429d;
                if (iHashCode == -1364013995) {
                    if (str.equals("center")) {
                        linearLayout.setGravity(17);
                    }
                } else if (iHashCode == 3317767) {
                    if (str.equals(Constants.Event.PARAM_DIRECTION_LEFT)) {
                        linearLayout.setGravity(8388611);
                    }
                } else if (iHashCode == 108511772 && str.equals(Constants.Event.PARAM_DIRECTION_RIGHT)) {
                    linearLayout.setGravity(8388613);
                }
            }
        }
    }
}
