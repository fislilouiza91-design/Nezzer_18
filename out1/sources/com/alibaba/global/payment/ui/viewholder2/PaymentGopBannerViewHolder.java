package com.alibaba.global.payment.ui.viewholder2;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.global.payment.ui.pager.PaymentMaterialPagerIndicator;
import com.alibaba.global.payment.ui.pager.PaymentViewPagerFixed;
import com.alibaba.global.payment.ui.pojo.GopBannerItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004\u0003\u0004\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentGopBannerViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewholder2/PaymentGopBannerViewHolder$d;", "b", "c", "d", "e", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaymentGopBannerViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<d> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final PaymentViewPagerFixed f11407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final PaymentMaterialPagerIndicator f11408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public e f11409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f11410f;

    public static final class a implements ViewTreeObserver.OnGlobalLayoutListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f11411a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ PaymentGopBannerViewHolder f11412b;

        public a(View view, PaymentGopBannerViewHolder paymentGopBannerViewHolder) {
            this.f11411a = view;
            this.f11412b = paymentGopBannerViewHolder;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1562894503")) {
                iSurgeon.surgeon$dispatch("-1562894503", new Object[]{this});
                return;
            }
            View view = this.f11411a;
            view.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            PaymentGopBannerViewHolder paymentGopBannerViewHolder = this.f11412b;
            ViewGroup.LayoutParams layoutParams = paymentGopBannerViewHolder.f11407c.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            layoutParams.height = (int) (view.getWidth() * paymentGopBannerViewHolder.f11410f);
        }
    }

    public static final class b implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f11413a;

        public b(@NotNull String str) {
            this.f11413a = str;
        }

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "36023929")) {
                return (hk.a) iSurgeon.surgeon$dispatch("36023929", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            String str = this.f11413a;
            if (com.alibaba.global.payment.sdk.util.t.c(iDMComponent, str)) {
                return new d(iDMComponent, str);
            }
            return null;
        }
    }

    public static final class c extends PaymentBaseComponent<d> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1382462693")) {
                return (PaymentGopBannerViewHolder) iSurgeon.surgeon$dispatch("-1382462693", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            return new PaymentGopBannerViewHolder(com.alibaba.aliexpress.android.search.widget.j.a(2131560361, viewGroup, viewGroup, "from(parent.context).inf…iewholder, parent, false)", false));
        }
    }

    public static final class d extends hk.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final List<GopBannerItem> f11414c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull IDMComponent iDMComponent, @NotNull String str) {
            Object obj;
            super(iDMComponent, str);
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            try {
                obj = Result.constructor-impl(JSON.parseArray(iDMComponent.getFields().getString("items"), GopBannerItem.class));
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
            this.f11414c = (List) (Result.isFailure-impl(obj) ? null : obj);
        }

        @Nullable
        public final List<GopBannerItem> X0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-475180445") ? (List) iSurgeon.surgeon$dispatch("-475180445", new Object[]{this}) : this.f11414c;
        }
    }

    public static final class e extends androidx.viewpager.widget.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final PaymentGopBannerViewHolder f11415a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final ArrayList f11416b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final o f11417c = new o();

        public e(@NotNull PaymentGopBannerViewHolder paymentGopBannerViewHolder) {
            this.f11415a = paymentGopBannerViewHolder;
        }

        public static void e(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-584495662")) {
                iSurgeon.surgeon$dispatch("-584495662", new Object[]{view});
                return;
            }
            try {
                Object tag = view.getTag(2131365323);
                kotlin.l lVar = null;
                GopBannerItem gopBannerItem = tag instanceof GopBannerItem ? (GopBannerItem) tag : null;
                if (gopBannerItem == null) {
                    return;
                }
                String str = gopBannerItem.url;
                if (str != null) {
                    dp0.h hVar = yj.a.f17351e;
                    if (hVar != null) {
                        Context context = view.getContext();
                        kotlin.jvm.internal.i.e(context, "v.context");
                        rh.g.a(hVar, context, str, null, null, 16);
                    }
                    com.alibaba.global.payment.sdk.util.p.b("UltronPayResult", "Banner_Click_Event", gopBannerItem.buildClickTrackParams());
                    lVar = kotlin.l.a;
                }
                Result.constructor-impl(lVar);
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
        }

        @Override // androidx.viewpager.widget.a
        public final void destroyItem(@NotNull ViewGroup viewGroup, int i10, @NotNull Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-591674236")) {
                iSurgeon.surgeon$dispatch("-591674236", new Object[]{this, viewGroup, Integer.valueOf(i10), obj});
                return;
            }
            kotlin.jvm.internal.i.f(viewGroup, "container");
            kotlin.jvm.internal.i.f(obj, "object");
            viewGroup.removeView((View) obj);
        }

        @Override // androidx.viewpager.widget.a
        public final int getCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "764732571") ? ((Integer) iSurgeon.surgeon$dispatch("764732571", new Object[]{this})).intValue() : this.f11416b.size();
        }

        @Override // androidx.viewpager.widget.a
        public final int getItemPosition(@NotNull Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-629791290")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-629791290", new Object[]{this, obj})).intValue();
            }
            kotlin.jvm.internal.i.f(obj, "object");
            return -2;
        }

        @Override // androidx.viewpager.widget.a
        @NotNull
        public final Object instantiateItem(@NotNull ViewGroup viewGroup, int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-69738854")) {
                return iSurgeon.surgeon$dispatch("-69738854", new Object[]{this, viewGroup, Integer.valueOf(i10)});
            }
            View viewB = c8.a.b(2131560325, viewGroup, viewGroup, "container", false);
            View viewFindViewById = viewB.findViewById(2131363002);
            kotlin.jvm.internal.i.e(viewFindViewById, "rootView.findViewById(R.id.cover_image)");
            ImageView imageView = (ImageView) viewFindViewById;
            GopBannerItem gopBannerItem = (GopBannerItem) this.f11416b.get(i10);
            String str = gopBannerItem.banner;
            PaymentGopBannerViewHolder paymentGopBannerViewHolder = this.f11415a;
            if (str == null || !(!kotlin.text.w.E(str))) {
                PaymentGopBannerViewHolder.U(paymentGopBannerViewHolder, null, imageView);
            } else {
                PaymentGopBannerViewHolder.U(paymentGopBannerViewHolder, gopBannerItem.banner, imageView);
            }
            String str2 = gopBannerItem.url;
            if (str2 == null || !(!kotlin.text.w.E(str2))) {
                imageView.setOnClickListener(null);
            } else {
                imageView.setTag(2131365323, gopBannerItem);
                imageView.setOnClickListener(this.f11417c);
            }
            viewGroup.addView(viewB);
            return viewB;
        }

        @Override // androidx.viewpager.widget.a
        public final boolean isViewFromObject(@NotNull View view, @NotNull Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1518934537")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1518934537", new Object[]{this, view, obj})).booleanValue();
            }
            kotlin.jvm.internal.i.f(view, "view");
            kotlin.jvm.internal.i.f(obj, "object");
            return view == obj;
        }

        public final void setData(@Nullable List<? extends GopBannerItem> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1715965710")) {
                iSurgeon.surgeon$dispatch("1715965710", new Object[]{this, list});
                return;
            }
            ArrayList arrayList = this.f11416b;
            arrayList.clear();
            if (list != null) {
                List<? extends GopBannerItem> list2 = list;
                if (!list2.isEmpty()) {
                    arrayList.addAll(list2);
                }
            }
            notifyDataSetChanged();
        }
    }

    public PaymentGopBannerViewHolder(@NotNull View view) {
        super(view, 0);
        View viewFindViewById = view.findViewById(2131368530);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.vp_banner)");
        this.f11407c = (PaymentViewPagerFixed) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131363007);
        kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.id.cpi_indicator)");
        this.f11408d = (PaymentMaterialPagerIndicator) viewFindViewById2;
        this.f11410f = 0.4f;
        view.getViewTreeObserver().addOnGlobalLayoutListener(new a(view, this));
    }

    public static final void U(PaymentGopBannerViewHolder paymentGopBannerViewHolder, String str, ImageView imageView) {
        paymentGopBannerViewHolder.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-21695257")) {
            iSurgeon.surgeon$dispatch("-21695257", new Object[]{paymentGopBannerViewHolder, str, imageView});
            return;
        }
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

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(hk.a aVar) {
        d dVar = (d) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-6169419")) {
            iSurgeon.surgeon$dispatch("-6169419", new Object[]{this, dVar});
            return;
        }
        kotlin.jvm.internal.i.f(dVar, "viewModel");
        List<GopBannerItem> listX0 = dVar.X0();
        PaymentMaterialPagerIndicator paymentMaterialPagerIndicator = this.f11408d;
        PaymentViewPagerFixed paymentViewPagerFixed = this.f11407c;
        if (listX0 != null && listX0.isEmpty()) {
            paymentViewPagerFixed.setVisibility(8);
            paymentViewPagerFixed.setAdapter(null);
            paymentMaterialPagerIndicator.setVisibility(8);
            paymentMaterialPagerIndicator.setViewPager(null);
            return;
        }
        paymentViewPagerFixed.setVisibility(0);
        if (dVar.X0().size() == 1) {
            paymentMaterialPagerIndicator.setVisibility(8);
        } else {
            paymentMaterialPagerIndicator.setVisibility(0);
        }
        if (this.f11409e == null) {
            this.f11409e = new e(this);
        }
        e eVar = this.f11409e;
        if (eVar != null) {
            eVar.setData(dVar.X0());
        }
        paymentViewPagerFixed.setAdapter(this.f11409e);
        paymentMaterialPagerIndicator.setViewPager(paymentViewPagerFixed);
    }

    public final void onVisibleChanged(boolean z10) {
        d dVar;
        List<GopBannerItem> listX0;
        HashMap<String, String> mapBuildExposeTrackParams;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-314890941")) {
            iSurgeon.surgeon$dispatch("-314890941", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        if (!z10 || (dVar = (d) this.f11179b) == null || (listX0 = dVar.X0()) == null || !(!listX0.isEmpty())) {
            return;
        }
        d dVar2 = (d) this.f11179b;
        List<GopBannerItem> listX1 = dVar2 != null ? dVar2.X0() : null;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1900673134")) {
            iSurgeon2.surgeon$dispatch("1900673134", new Object[]{this, "UltronPayResult", listX1});
            return;
        }
        try {
            HashMap map = new HashMap();
            StringBuilder sb2 = new StringBuilder();
            if (listX1 != null) {
                int size = listX1.size();
                for (int i10 = 0; i10 < size; i10++) {
                    GopBannerItem gopBannerItem = listX1.get(i10);
                    if (gopBannerItem != null && (mapBuildExposeTrackParams = gopBannerItem.buildExposeTrackParams()) != null && mapBuildExposeTrackParams.size() > 0) {
                        String jSONString = JSON.toJSONString(mapBuildExposeTrackParams);
                        if (!TextUtils.isEmpty(jSONString)) {
                            sb2.append(jSONString);
                        }
                    }
                }
            }
            String string = sb2.toString();
            kotlin.jvm.internal.i.e(string, "stringBuilder.toString()");
            map.put("exposure", string);
            com.alibaba.global.payment.sdk.util.p.g("UltronPayResult", "Banner_Exposure_Event", map);
        } catch (Throwable unused) {
        }
    }
}
