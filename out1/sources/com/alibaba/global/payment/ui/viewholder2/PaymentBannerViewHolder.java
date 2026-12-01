package com.alibaba.global.payment.ui.viewholder2;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.global.payment.ui.pager.PaymentMaterialPagerIndicator;
import com.alibaba.global.payment.ui.pojo.Item;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004\u0003\u0004\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentBannerViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewholder2/PaymentBannerViewHolder$d;", "b", "c", "d", "e", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaymentBannerViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<d> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final ViewPager f11376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final PaymentMaterialPagerIndicator f11377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public e f11378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f11379f;

    public static final class a implements ViewTreeObserver.OnGlobalLayoutListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f11380a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ PaymentBannerViewHolder f11381b;

        public a(View view, PaymentBannerViewHolder paymentBannerViewHolder) {
            this.f11380a = view;
            this.f11381b = paymentBannerViewHolder;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1488530117")) {
                iSurgeon.surgeon$dispatch("-1488530117", new Object[]{this});
                return;
            }
            View view = this.f11380a;
            view.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            PaymentBannerViewHolder paymentBannerViewHolder = this.f11381b;
            ViewPager viewPager = paymentBannerViewHolder.f11376c;
            ViewGroup.LayoutParams layoutParams = viewPager != null ? viewPager.getLayoutParams() : null;
            if (layoutParams == null) {
                return;
            }
            layoutParams.height = (int) (view.getWidth() * paymentBannerViewHolder.f11379f);
        }
    }

    public static final class b implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-425047337")) {
                return (hk.a) iSurgeon.surgeon$dispatch("-425047337", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (!com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$banner")) {
                return null;
            }
            d dVar = new d(iDMComponent, "native$banner");
            try {
                obj = Result.constructor-impl(JSON.parseArray(iDMComponent.getFields().getString("content"), Item.class));
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
            dVar.f11382c = (List) (Result.isFailure-impl(obj) ? null : obj);
            return dVar;
        }
    }

    public static final class c extends PaymentBaseComponent<d> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "116952571")) {
                return (PaymentBannerViewHolder) iSurgeon.surgeon$dispatch("116952571", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            return new PaymentBannerViewHolder(com.alibaba.aliexpress.android.search.widget.j.a(2131560326, viewGroup, viewGroup, "from(parent.context).inf…iewholder, parent, false)", false));
        }
    }

    public static final class d extends hk.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public List<? extends Item> f11382c;

        @Nullable
        public final List<Item> X0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1223045282") ? (List) iSurgeon.surgeon$dispatch("1223045282", new Object[]{this}) : this.f11382c;
        }
    }

    public static final class e extends androidx.viewpager.widget.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final PaymentBannerViewHolder f11383a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final ArrayList f11384b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f11385c = 2131100277;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final j f11386d = new j(this, 0);

        public e(@NotNull PaymentBannerViewHolder paymentBannerViewHolder) {
            this.f11383a = paymentBannerViewHolder;
        }

        public static void e(e eVar, View view) {
            dp0.h hVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1768045798")) {
                iSurgeon.surgeon$dispatch("1768045798", new Object[]{eVar, view});
                return;
            }
            kotlin.jvm.internal.i.f(eVar, "this$0");
            Object tag = view.getTag(eVar.f11385c);
            String str = tag instanceof String ? (String) tag : null;
            if (str == null || TextUtils.isEmpty(str) || (hVar = yj.a.f17351e) == null) {
                return;
            }
            Context context = view.getContext();
            kotlin.jvm.internal.i.e(context, "v.context");
            rh.g.a(hVar, context, str, null, null, 16);
        }

        @Override // androidx.viewpager.widget.a
        public final void destroyItem(@NotNull ViewGroup viewGroup, int i10, @NotNull Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1864013922")) {
                iSurgeon.surgeon$dispatch("1864013922", new Object[]{this, viewGroup, Integer.valueOf(i10), obj});
                return;
            }
            kotlin.jvm.internal.i.f(viewGroup, "container");
            kotlin.jvm.internal.i.f(obj, "object");
            viewGroup.removeView((View) obj);
        }

        @Override // androidx.viewpager.widget.a
        public final int getCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-625496839") ? ((Integer) iSurgeon.surgeon$dispatch("-625496839", new Object[]{this})).intValue() : this.f11384b.size();
        }

        @Override // androidx.viewpager.widget.a
        public final int getItemPosition(@NotNull Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1313923880")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1313923880", new Object[]{this, obj})).intValue();
            }
            kotlin.jvm.internal.i.f(obj, "object");
            return -2;
        }

        @Override // androidx.viewpager.widget.a
        @NotNull
        public final Object instantiateItem(@NotNull ViewGroup viewGroup, int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1158223356")) {
                return iSurgeon.surgeon$dispatch("1158223356", new Object[]{this, viewGroup, Integer.valueOf(i10)});
            }
            View viewB = c8.a.b(2131560325, viewGroup, viewGroup, "container", false);
            View viewFindViewById = viewB.findViewById(2131363002);
            kotlin.jvm.internal.i.e(viewFindViewById, "rootView.findViewById(R.id.cover_image)");
            ImageView imageView = (ImageView) viewFindViewById;
            ArrayList arrayList = this.f11384b;
            Item item = i10 < arrayList.size() ? (Item) arrayList.get(i10) : null;
            PaymentBannerViewHolder paymentBannerViewHolder = this.f11383a;
            if (item == null || TextUtils.isEmpty(item.imageUrl)) {
                PaymentBannerViewHolder.U(paymentBannerViewHolder, null, imageView);
            } else {
                PaymentBannerViewHolder.U(paymentBannerViewHolder, item.imageUrl, imageView);
            }
            if (item == null || TextUtils.isEmpty(item.action)) {
                imageView.setOnClickListener(null);
            } else {
                imageView.setTag(this.f11385c, item.action);
                imageView.setOnClickListener(this.f11386d);
            }
            viewGroup.addView(viewB);
            return viewB;
        }

        @Override // androidx.viewpager.widget.a
        public final boolean isViewFromObject(@NotNull View view, @NotNull Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "489771627")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("489771627", new Object[]{this, view, obj})).booleanValue();
            }
            kotlin.jvm.internal.i.f(view, "view");
            kotlin.jvm.internal.i.f(obj, "object");
            return view == obj;
        }

        public final void setData(@Nullable List<? extends Item> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1506492144")) {
                iSurgeon.surgeon$dispatch("1506492144", new Object[]{this, list});
                return;
            }
            ArrayList arrayList = this.f11384b;
            arrayList.clear();
            if (list != null) {
                List<? extends Item> list2 = list;
                if (!list2.isEmpty()) {
                    arrayList.addAll(list2);
                }
            }
            notifyDataSetChanged();
        }
    }

    public PaymentBannerViewHolder(@NotNull View view) {
        super(view, 0);
        this.f11379f = 0.4f;
        this.f11376c = (ViewPager) view.findViewById(2131368530);
        this.f11377d = (PaymentMaterialPagerIndicator) view.findViewById(2131363007);
        view.getViewTreeObserver().addOnGlobalLayoutListener(new a(view, this));
    }

    public static final void U(PaymentBannerViewHolder paymentBannerViewHolder, String str, ImageView imageView) {
        paymentBannerViewHolder.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "447849541")) {
            iSurgeon.surgeon$dispatch("447849541", new Object[]{paymentBannerViewHolder, str, imageView});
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
        if (InstrumentAPI.support(iSurgeon, "910059829")) {
            iSurgeon.surgeon$dispatch("910059829", new Object[]{this, dVar});
            return;
        }
        kotlin.jvm.internal.i.f(dVar, "viewModel");
        List<Item> listX0 = dVar.X0();
        PaymentMaterialPagerIndicator paymentMaterialPagerIndicator = this.f11377d;
        ViewPager viewPager = this.f11376c;
        if (listX0 != null && listX0.isEmpty()) {
            if (viewPager != null) {
                viewPager.setVisibility(8);
            }
            if (viewPager != null) {
                viewPager.setAdapter(null);
            }
            if (paymentMaterialPagerIndicator != null) {
                paymentMaterialPagerIndicator.setVisibility(8);
            }
            if (paymentMaterialPagerIndicator != null) {
                paymentMaterialPagerIndicator.setViewPager(null);
                return;
            }
            return;
        }
        if (viewPager != null) {
            viewPager.setVisibility(0);
        }
        List<Item> listX1 = dVar.X0();
        if (listX1 == null || listX1.size() != 1) {
            if (paymentMaterialPagerIndicator != null) {
                paymentMaterialPagerIndicator.setVisibility(0);
            }
        } else if (paymentMaterialPagerIndicator != null) {
            paymentMaterialPagerIndicator.setVisibility(8);
        }
        if (this.f11378e == null) {
            this.f11378e = new e(this);
        }
        e eVar = this.f11378e;
        if (eVar != null) {
            eVar.setData(dVar.X0());
        }
        if (viewPager != null) {
            viewPager.setAdapter(this.f11378e);
        }
        if (paymentMaterialPagerIndicator != null) {
            paymentMaterialPagerIndicator.setViewPager(viewPager);
        }
    }
}
