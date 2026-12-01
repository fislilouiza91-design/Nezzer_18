package com.aliexpress.android.moduleaidetail.ui.headerimage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.u0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaidetail.legacy.detail.data.GalaxySkuPropertyBO;
import com.aliexpress.android.moduleaidetail.legacy.detail.data.productdetail.GalaxyProductDetail;
import com.aliexpress.android.moduleaidetail.legacy.detail.data.sku.GalaxySKUInfo;
import com.aliexpress.android.moduleaidetail.types.headerimage.HeaderTabType;
import com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder;
import com.aliexpress.android.moduleaidetail.ui.headerimage.widget.SellPointFlipperView;
import com.aliexpress.android.moduleaidetail.ui.picview.AIPicViewFragment;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import com.aliexpress.android.moduleaidetail.viewmodel.sku.SkuStateManager;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import com.aliexpress.module.cart.anc.biz.components.uni_productitem.OptUniProductItemVH;
import com.aliexpress.module.global.payment.AEGlobalPaymentActivity;
import com.aliexpress.module.home.debug.HomeFloorDataDebugActivity;
import com.aliexpress.module.shippingmethod.v2.ui.NewShippingFragment;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.w.library.page.open.fragment.OpenBindCardFragment;
import com.aliexpress.w.library.page.open.fragment.OpenInputEmailFragment;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class HeaderImageProvider extends st.a<b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a c = new a();

    @Nullable
    public static String d;

    @Nullable
    public final j50.a a;

    @Nullable
    public final kv1.p<View, androidx.lifecycle.x, kotlin.l> b;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/headerimage/HeaderImageProvider$HeaderImageHolder;", "Lcom/aliexpress/android/moduleaidetail/ui/base/AIDetailBaseHolder;", "Lcom/aliexpress/android/moduleaidetail/ui/headerimage/b;", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class HeaderImageHolder extends AIDetailBaseHolder<b> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final /* synthetic */ int y = 0;

        @NotNull
        public final ViewPager e;

        @NotNull
        public final ImageView f;

        @NotNull
        public final LinearLayout g;

        @NotNull
        public final RemoteImageView h;

        @NotNull
        public final SellPointFlipperView i;

        @NotNull
        public final FrameLayout j;

        @NotNull
        public final FakeImageView k;

        @NotNull
        public final ImageView l;

        @Nullable
        public final j50.a m;

        @NotNull
        public final HeaderImagePagerAdapter n;

        @Nullable
        public b o;
        public boolean p;

        @Nullable
        public Boolean q;
        public boolean r;

        @Nullable
        public Handler s;
        public boolean t;
        public boolean u;
        public boolean v;
        public boolean w;
        public int x;

        /* JADX WARN: Type inference failed for: r10v0, types: [com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageProvider$HeaderImageHolder$pagerAdapter$10] */
        /* JADX WARN: Type inference failed for: r1v5, types: [com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageProvider$HeaderImageHolder$pagerAdapter$1] */
        /* JADX WARN: Type inference failed for: r2v0, types: [com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageProvider$HeaderImageHolder$pagerAdapter$2] */
        /* JADX WARN: Type inference failed for: r3v0, types: [com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageProvider$HeaderImageHolder$pagerAdapter$3] */
        /* JADX WARN: Type inference failed for: r4v0, types: [com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageProvider$HeaderImageHolder$pagerAdapter$4] */
        /* JADX WARN: Type inference failed for: r5v0, types: [com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageProvider$HeaderImageHolder$pagerAdapter$5] */
        /* JADX WARN: Type inference failed for: r6v0, types: [com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageProvider$HeaderImageHolder$pagerAdapter$6] */
        /* JADX WARN: Type inference failed for: r7v0, types: [com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageProvider$HeaderImageHolder$pagerAdapter$7] */
        /* JADX WARN: Type inference failed for: r8v0, types: [com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageProvider$HeaderImageHolder$pagerAdapter$8] */
        /* JADX WARN: Type inference failed for: r9v0, types: [com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageProvider$HeaderImageHolder$pagerAdapter$9] */
        public HeaderImageHolder(@NotNull final View view, @NotNull ViewPager viewPager, @NotNull ImageView imageView, @NotNull LinearLayout linearLayout, @NotNull RemoteImageView remoteImageView, @NotNull SellPointFlipperView sellPointFlipperView, @NotNull FrameLayout frameLayout, @NotNull FakeImageView fakeImageView, @NotNull ImageView imageView2, @Nullable j50.a aVar) {
            super(view, aVar);
            this.e = viewPager;
            this.f = imageView;
            this.g = linearLayout;
            this.h = remoteImageView;
            this.i = sellPointFlipperView;
            this.j = frameLayout;
            this.k = fakeImageView;
            this.l = imageView2;
            this.m = aVar;
            HeaderImagePagerAdapter headerImagePagerAdapter = new HeaderImagePagerAdapter(new kv1.p<Boolean, Boolean, Boolean>() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageProvider$HeaderImageHolder$pagerAdapter$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue());
                }

                @NotNull
                public final Boolean invoke(boolean z, boolean z2) {
                    Object obj;
                    Object obj2;
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "748336290")) {
                        return (Boolean) iSurgeon.surgeon$dispatch("748336290", new Object[]{this, Boolean.valueOf(z), Boolean.valueOf(z2)});
                    }
                    t tVar = t.a;
                    try {
                        obj = Result.constructor-impl(Integer.valueOf(dh0.v.a.b()));
                    } catch (Throwable th) {
                        obj = Result.constructor-impl(kotlin.g.a(th));
                    }
                    if (Result.isFailure-impl(obj)) {
                        obj = 0;
                    }
                    int iIntValue = ((Number) obj).intValue();
                    int iF0 = com.aliexpress.android.moduleaisku.util.z.a.F0();
                    try {
                        obj2 = Result.constructor-impl(Boolean.valueOf(com.aliexpress.service.utils.a.s(view.getContext())));
                    } catch (Throwable th2) {
                        obj2 = Result.constructor-impl(kotlin.g.a(th2));
                    }
                    Boolean bool = Boolean.FALSE;
                    if (Result.isFailure-impl(obj2)) {
                        obj2 = bool;
                    }
                    return Boolean.valueOf(tVar.a(iIntValue, iF0, ((Boolean) obj2).booleanValue(), z2, z));
                }
            }, new kv1.p<Integer, a60.c, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageProvider$HeaderImageHolder$pagerAdapter$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke(((Number) obj).intValue(), (a60.c) obj2);
                    return kotlin.l.a;
                }

                public final void invoke(int i, @NotNull a60.c cVar) {
                    a60.b bVarD;
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "1066901075")) {
                        iSurgeon.surgeon$dispatch("1066901075", new Object[]{this, Integer.valueOf(i), cVar});
                        return;
                    }
                    kotlin.jvm.internal.i.f(cVar, "item");
                    b bVar = this.this$0.o;
                    if (bVar == null || (bVarD = b.E.d((JSONObject) bVar.N0().r2().d(), i, cVar, bVar.c1(), bVar.N0().F2(), bVar.W0())) == null || !(bVarD instanceof a60.b.a)) {
                        return;
                    }
                    HeaderImageProvider.HeaderImageHolder.v0(this.this$0, (a60.b.a) bVarD);
                }
            }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageProvider$HeaderImageHolder$pagerAdapter$3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m730invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m730invoke() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-128108573")) {
                        iSurgeon.surgeon$dispatch("-128108573", new Object[]{this});
                        return;
                    }
                    b bVar = this.this$0.o;
                    if (bVar != null) {
                        bVar.x1();
                    }
                }
            }, new kv1.a<c70.a>() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageProvider$HeaderImageHolder$pagerAdapter$4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @Nullable
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final c70.a m731invoke() {
                    AIProductDetailViewModel aIProductDetailViewModelN0;
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1342270819")) {
                        return (c70.a) iSurgeon.surgeon$dispatch("-1342270819", new Object[]{this});
                    }
                    b bVar = this.this$0.o;
                    if (bVar == null || (aIProductDetailViewModelN0 = bVar.N0()) == null) {
                        return null;
                    }
                    return aIProductDetailViewModelN0.c3();
                }
            }, new kv1.a<String>() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageProvider$HeaderImageHolder$pagerAdapter$5
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @Nullable
                public final String invoke() {
                    AIProductDetailViewModel aIProductDetailViewModelN0;
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "1846339615")) {
                        return (String) iSurgeon.surgeon$dispatch("1846339615", new Object[]{this});
                    }
                    b bVar = this.this$0.o;
                    if (bVar == null || (aIProductDetailViewModelN0 = bVar.N0()) == null) {
                        return null;
                    }
                    return aIProductDetailViewModelN0.F2();
                }
            }, new kv1.p<JSONObject, Boolean, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageProvider$HeaderImageHolder$pagerAdapter$6
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((JSONObject) obj, ((Boolean) obj2).booleanValue());
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull JSONObject jSONObject, boolean z) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-134087196")) {
                        iSurgeon.surgeon$dispatch("-134087196", new Object[]{this, jSONObject, Boolean.valueOf(z)});
                    } else {
                        kotlin.jvm.internal.i.f(jSONObject, "params");
                        HeaderImageProvider.HeaderImageHolder.t0(this.this$0, jSONObject, z);
                    }
                }
            }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageProvider$HeaderImageHolder$pagerAdapter$7
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m733invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m733invoke() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "388222303")) {
                        iSurgeon.surgeon$dispatch("388222303", new Object[]{this});
                    } else {
                        HeaderImageProvider.HeaderImageHolder.s0(this.this$0);
                    }
                }
            }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageProvider$HeaderImageHolder$pagerAdapter$8
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m734invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m734invoke() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "517305022")) {
                        iSurgeon.surgeon$dispatch("517305022", new Object[]{this});
                    } else {
                        HeaderImageProvider.HeaderImageHolder.r0(this.this$0);
                    }
                }
            }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageProvider$HeaderImageHolder$pagerAdapter$9
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m735invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m735invoke() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "646387741")) {
                        iSurgeon.surgeon$dispatch("646387741", new Object[]{this});
                        return;
                    }
                    HeaderImageProvider.HeaderImageHolder headerImageHolder = this.this$0;
                    int i = HeaderImageProvider.HeaderImageHolder.y;
                    headerImageHolder.A0();
                }
            }, new kv1.l<Boolean, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageProvider$HeaderImageHolder$pagerAdapter$10
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke(((Boolean) obj).booleanValue());
                    return kotlin.l.a;
                }

                public final void invoke(boolean z) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "692916369")) {
                        iSurgeon.surgeon$dispatch("692916369", new Object[]{this, Boolean.valueOf(z)});
                        return;
                    }
                    HeaderImageProvider.HeaderImageHolder headerImageHolder = this.this$0;
                    headerImageHolder.w = z;
                    b bVar = headerImageHolder.o;
                    if (bVar != null) {
                        headerImageHolder.D0(bVar);
                    }
                }
            });
            this.n = headerImagePagerAdapter;
            this.p = true;
            this.x = -1;
            viewPager.setAdapter(headerImagePagerAdapter);
        }

        public static void X(HeaderImageHolder headerImageHolder, a60.a aVar, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1474814308")) {
                iSurgeon.surgeon$dispatch("-1474814308", new Object[]{headerImageHolder, aVar, view});
                return;
            }
            kotlin.jvm.internal.i.f(headerImageHolder, "this$0");
            kotlin.jvm.internal.i.f(aVar, "$params");
            j50.a aVar2 = headerImageHolder.m;
            if (aVar2 != null) {
                j50.a.f(aVar2, "BDG_Energy_Icon_Click", "energy", "0", null, 24);
            }
            Bundle bundle = new Bundle();
            bundle.putString(DialogData.ActionBtn.ACTION_URL, aVar.b());
            bundle.putBoolean("showH5Overlay", aVar.a());
            Nav.d(((RecyclerView.ViewHolder) headerImageHolder).itemView.getContext()).C(bundle).z("https://m.aliexpress.com/app/tips_overlay.htm");
        }

        public static void Y(HeaderImageHolder headerImageHolder) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1314406256")) {
                iSurgeon.surgeon$dispatch("1314406256", new Object[]{headerImageHolder});
            } else {
                kotlin.jvm.internal.i.f(headerImageHolder, "this$0");
                headerImageHolder.A0();
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public static void Z(View view, b bVar, HeaderImageHolder headerImageHolder) throws NoWhenBranchMatchedException {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1011143554")) {
                iSurgeon.surgeon$dispatch("-1011143554", new Object[]{bVar, headerImageHolder, view});
                return;
            }
            kotlin.jvm.internal.i.f(bVar, "$vm");
            kotlin.jvm.internal.i.f(headerImageHolder, "this$0");
            int iZ1 = bVar.z1(HeaderTabType.DescSummary);
            if (iZ1 >= 0) {
                headerImageHolder.e.setCurrentItem(iZ1, false);
                headerImageHolder.E0(bVar);
            }
        }

        public static void a0(View view, b bVar, HeaderImageHolder headerImageHolder) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "523213757")) {
                iSurgeon.surgeon$dispatch("523213757", new Object[]{headerImageHolder, bVar, view});
                return;
            }
            kotlin.jvm.internal.i.f(headerImageHolder, "this$0");
            kotlin.jvm.internal.i.f(bVar, "$vm");
            j50.a aVar = headerImageHolder.m;
            if (aVar != null) {
                j50.a.f(aVar, "picturebtn_picture_Click", "picturebutton", "picture", null, 24);
            }
            int iZ1 = bVar.z1(HeaderTabType.Items);
            if (iZ1 >= 0) {
                headerImageHolder.e.setCurrentItem(iZ1, false);
                headerImageHolder.E0(bVar);
            }
        }

        public static void b0(HeaderImageHolder headerImageHolder, Boolean bool) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1482600482")) {
                iSurgeon.surgeon$dispatch("1482600482", new Object[]{headerImageHolder, bool});
                return;
            }
            kotlin.jvm.internal.i.f(headerImageHolder, "this$0");
            if (kotlin.jvm.internal.i.a(bool, Boolean.TRUE)) {
                headerImageHolder.n.i();
            }
        }

        public static void c0(HeaderImageHolder headerImageHolder, View view) {
            Boolean bool;
            kv1.l<kv1.a<? extends kotlin.l>, kotlin.l> lVar;
            LiveData<Boolean> liveDataP1;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-327536792")) {
                iSurgeon.surgeon$dispatch("-327536792", new Object[]{headerImageHolder, view});
                return;
            }
            kotlin.jvm.internal.i.f(headerImageHolder, "this$0");
            b bVar = headerImageHolder.o;
            if (bVar == null || (liveDataP1 = bVar.p1()) == null || (bool = (Boolean) liveDataP1.d()) == null) {
                bool = Boolean.FALSE;
            }
            boolean zBooleanValue = bool.booleanValue();
            j50.a aVar = headerImageHolder.m;
            if (aVar != null) {
                j50.a.f(aVar, "BDG_Like_Mainpicture_Click", "mainpicture", "wishlist", com.alibaba.global.payment.cards.d.a("like", String.valueOf(!zBooleanValue)), 16);
            }
            b bVar2 = headerImageHolder.o;
            if (bVar2 != null) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "734275924")) {
                    lVar = (kv1.l) iSurgeon2.surgeon$dispatch("734275924", new Object[]{headerImageHolder});
                } else {
                    Context context = ((RecyclerView.ViewHolder) headerImageHolder).itemView.getContext();
                    final Activity activity = context instanceof Activity ? (Activity) context : null;
                    lVar = activity == null ? null : new kv1.l<kv1.a<? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageProvider$HeaderImageHolder$buildOnNeedLogin$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        public static final class a implements bg0.c {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            public final /* synthetic */ kv1.a<kotlin.l> a;

                            public a(kv1.a<kotlin.l> aVar) {
                                this.a = aVar;
                            }

                            public final void onLoginCancel() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-683814416")) {
                                    iSurgeon.surgeon$dispatch("-683814416", new Object[]{this});
                                }
                            }

                            public final void onLoginSuccess() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1950609405")) {
                                    iSurgeon.surgeon$dispatch("1950609405", new Object[]{this});
                                    return;
                                }
                                try {
                                    this.a.invoke();
                                    Result.constructor-impl(kotlin.l.a);
                                } catch (Throwable th) {
                                    Result.constructor-impl(kotlin.g.a(th));
                                }
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((kv1.a<kotlin.l>) obj);
                            return kotlin.l.a;
                        }

                        public final void invoke(@NotNull kv1.a<kotlin.l> aVar2) {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "238952402")) {
                                iSurgeon3.surgeon$dispatch("238952402", new Object[]{this, aVar2});
                                return;
                            }
                            kotlin.jvm.internal.i.f(aVar2, "retry");
                            HashMap map = new HashMap();
                            map.put("scene", "detail_buy_now");
                            map.put(PhotoPickerActivity.BIZ_CODE, "order");
                            map.put("source", "Detail");
                            bg0.a.c(activity, map, new a(aVar2));
                        }
                    };
                }
                bVar2.D1(lVar);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public static void d0(View view, b bVar, HeaderImageHolder headerImageHolder) throws NoWhenBranchMatchedException {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2009624513")) {
                iSurgeon.surgeon$dispatch("2009624513", new Object[]{bVar, headerImageHolder, view});
                return;
            }
            kotlin.jvm.internal.i.f(bVar, "$vm");
            kotlin.jvm.internal.i.f(headerImageHolder, "this$0");
            int iZ1 = bVar.z1(HeaderTabType.Reviews);
            if (iZ1 >= 0) {
                headerImageHolder.e.setCurrentItem(iZ1, false);
                headerImageHolder.E0(bVar);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public static void e0(View view, b bVar, HeaderImageHolder headerImageHolder) throws NoWhenBranchMatchedException {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-750985472")) {
                iSurgeon.surgeon$dispatch("-750985472", new Object[]{headerImageHolder, bVar, view});
                return;
            }
            kotlin.jvm.internal.i.f(headerImageHolder, "this$0");
            kotlin.jvm.internal.i.f(bVar, "$vm");
            j50.a aVar = headerImageHolder.m;
            if (aVar != null) {
                j50.a.f(aVar, "picturebtn_sku_Click", "picturebutton", "sku", null, 24);
            }
            int iZ1 = bVar.z1(HeaderTabType.Sku);
            if (iZ1 >= 0) {
                ViewPager viewPager = headerImageHolder.e;
                boolean z = viewPager.getCurrentItem() != iZ1;
                headerImageHolder.v = true;
                viewPager.setCurrentItem(iZ1, false);
                headerImageHolder.E0(bVar);
                if (z) {
                    return;
                }
                headerImageHolder.v = false;
            }
        }

        public static void f0(HeaderImageHolder headerImageHolder, Long l) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1423675885")) {
                iSurgeon.surgeon$dispatch("1423675885", new Object[]{headerImageHolder, l});
                return;
            }
            kotlin.jvm.internal.i.f(headerImageHolder, "this$0");
            b bVar = headerImageHolder.o;
            if (bVar != null && bVar.q1()) {
                headerImageHolder.e.setCurrentItem(0, false);
                headerImageHolder.E0(bVar);
                headerImageHolder.D0(bVar);
                headerImageHolder.y0();
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public static void g0(View view, b bVar, HeaderImageHolder headerImageHolder) throws NoWhenBranchMatchedException {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1757908161")) {
                iSurgeon.surgeon$dispatch("-1757908161", new Object[]{headerImageHolder, bVar, view});
                return;
            }
            kotlin.jvm.internal.i.f(headerImageHolder, "this$0");
            kotlin.jvm.internal.i.f(bVar, "$vm");
            j50.a aVar = headerImageHolder.m;
            if (aVar != null) {
                j50.a.f(aVar, "picturebtn_size_Click", "picturebutton", "size", null, 24);
            }
            int iZ1 = bVar.z1(HeaderTabType.Size);
            if (iZ1 >= 0) {
                headerImageHolder.e.setCurrentItem(iZ1, false);
                headerImageHolder.E0(bVar);
            }
        }

        public static void h0(HeaderImageHolder headerImageHolder, a60.g gVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-568555637")) {
                iSurgeon.surgeon$dispatch("-568555637", new Object[]{headerImageHolder, gVar});
                return;
            }
            kotlin.jvm.internal.i.f(headerImageHolder, "this$0");
            b bVar = headerImageHolder.o;
            if (bVar != null && bVar.s1(gVar)) {
                headerImageHolder.e.setCurrentItem(bVar.Y0(), false);
                headerImageHolder.E0(bVar);
                headerImageHolder.D0(bVar);
                headerImageHolder.y0();
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public static void j0(View view, b bVar, HeaderImageHolder headerImageHolder) throws NoWhenBranchMatchedException {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1607880105")) {
                iSurgeon.surgeon$dispatch("-1607880105", new Object[]{bVar, headerImageHolder, view});
                return;
            }
            kotlin.jvm.internal.i.f(bVar, "$vm");
            kotlin.jvm.internal.i.f(headerImageHolder, "this$0");
            int iZ1 = bVar.z1(HeaderTabType.ReviewSummary);
            if (iZ1 >= 0) {
                headerImageHolder.e.setCurrentItem(iZ1, false);
                headerImageHolder.E0(bVar);
            }
        }

        public static void k0(HeaderImageHolder headerImageHolder, Boolean bool) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1629349279")) {
                iSurgeon.surgeon$dispatch("-1629349279", new Object[]{headerImageHolder, bool});
                return;
            }
            kotlin.jvm.internal.i.f(headerImageHolder, "this$0");
            kotlin.jvm.internal.i.e(bool, "isWished");
            boolean zBooleanValue = bool.booleanValue();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1183008728")) {
                iSurgeon2.surgeon$dispatch("-1183008728", new Object[]{headerImageHolder, bool});
            } else {
                headerImageHolder.f.setImageResource(zBooleanValue ? 2131232838 : 2131232839);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public static void l0(View view, b bVar, HeaderImageHolder headerImageHolder) throws NoWhenBranchMatchedException {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-600957416")) {
                iSurgeon.surgeon$dispatch("-600957416", new Object[]{bVar, headerImageHolder, view});
                return;
            }
            kotlin.jvm.internal.i.f(bVar, "$vm");
            kotlin.jvm.internal.i.f(headerImageHolder, "this$0");
            int iZ1 = bVar.z1(HeaderTabType.AIGuideSummary);
            if (iZ1 >= 0) {
                headerImageHolder.e.setCurrentItem(iZ1, false);
                headerImageHolder.E0(bVar);
            }
        }

        public static void m0(HeaderImageHolder headerImageHolder, a60.d dVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "242533225")) {
                iSurgeon.surgeon$dispatch("242533225", new Object[]{headerImageHolder, dVar});
                return;
            }
            kotlin.jvm.internal.i.f(headerImageHolder, "this$0");
            b bVar = headerImageHolder.o;
            if (bVar != null && bVar.r1(dVar)) {
                headerImageHolder.e.setCurrentItem(bVar.Y0(), false);
                headerImageHolder.E0(bVar);
            }
        }

        public static GalaxySKUInfo n0(c60.c cVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1510352003")) {
                return (GalaxySKUInfo) iSurgeon.surgeon$dispatch("1510352003", new Object[]{cVar});
            }
            if (cVar == null) {
                return null;
            }
            GalaxySKUInfo galaxySKUInfo = new GalaxySKUInfo();
            galaxySKUInfo.setSkuId(kotlin.text.s.i(cVar.f()));
            return galaxySKUInfo;
        }

        public static final void o0(HeaderImageHolder headerImageHolder) {
            AIProductDetailViewModel aIProductDetailViewModelN0;
            headerImageHolder.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1537462318")) {
                iSurgeon.surgeon$dispatch("-1537462318", new Object[]{headerImageHolder});
                return;
            }
            if (x50.a.a.b()) {
                b bVar = headerImageHolder.o;
                String strF2 = (bVar == null || (aIProductDetailViewModelN0 = bVar.N0()) == null) ? null : aIProductDetailViewModelN0.F2();
                if (strF2 == null || kotlin.text.w.E(strF2)) {
                    return;
                }
                try {
                    ke.i.e("Page_Detail", "Page_Detail_BigPic_Switch_Exposure", (String) null, h0.b(new Pair("productId", strF2)));
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
            }
        }

        public static final void p0(HeaderImageHolder headerImageHolder, b bVar, int i) {
            int i2;
            int i3;
            headerImageHolder.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1950243706")) {
                iSurgeon.surgeon$dispatch("1950243706", new Object[]{headerImageHolder, bVar, Integer.valueOf(i)});
                return;
            }
            a60.c cVar = (a60.c) kotlin.collections.y.J(i, bVar.c1());
            if (cVar == null) {
                return;
            }
            boolean z = cVar instanceof a60.c.C0001c ? true : cVar instanceof a60.c.j;
            j50.a aVar = headerImageHolder.m;
            if (z) {
                List<a60.c> listC1 = bVar.c1();
                if ((listC1 instanceof Collection) && listC1.isEmpty()) {
                    i3 = 0;
                } else {
                    i3 = 0;
                    for (a60.c cVar2 : listC1) {
                        if ((cVar2 instanceof a60.c.C0001c) || (cVar2 instanceof a60.c.j)) {
                            i3++;
                            if (i3 < 0) {
                                kotlin.collections.r.k();
                                throw null;
                            }
                        }
                    }
                }
                LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("mediaType", cVar instanceof a60.c.j ? "video" : "image"), new Pair("position", String.valueOf(i)), new Pair("total", String.valueOf(i3))});
                if (aVar != null) {
                    j50.a.b(aVar, "Page_Detail_BDG_MainPicture_Exposure", "mainpicture", null, linkedHashMapK, Boolean.FALSE, 4);
                    return;
                }
                return;
            }
            if (cVar instanceof a60.c.i) {
                List<a60.c> listC2 = bVar.c1();
                if ((listC2 instanceof Collection) && listC2.isEmpty()) {
                    i2 = 0;
                } else {
                    Iterator<T> it = listC2.iterator();
                    i2 = 0;
                    while (it.hasNext()) {
                        if ((((a60.c) it.next()) instanceof a60.c.i) && (i2 = i2 + 1) < 0) {
                            kotlin.collections.r.k();
                            throw null;
                        }
                    }
                }
                LinkedHashMap linkedHashMapK2 = i0.k(new Pair[]{new Pair("index", String.valueOf(i)), new Pair("picnum", String.valueOf(i2))});
                if (aVar != null) {
                    j50.a.b(aVar, "Page_Detail_BDG_MainPicture_Color_Exposure", "MainPicColor", null, linkedHashMapK2, Boolean.FALSE, 4);
                    return;
                }
                return;
            }
            if (cVar instanceof a60.c.g) {
                if (aVar != null) {
                    j50.a.b(aVar, "Page_Detail_BDG_MainPicture_ReviewSummary_Exposure", "mainpicture", "review", null, Boolean.FALSE, 8);
                }
            } else {
                if (!(cVar instanceof a60.c.a)) {
                    if (!(cVar instanceof a60.c.d) || aVar == null) {
                        return;
                    }
                    j50.a.b(aVar, "Page_Detail_BDG_MainPicture_Brand_Exposure", "mainpicture", "brand", null, Boolean.FALSE, 8);
                    return;
                }
                a.C0063a c0063aF = HeaderImageProvider.c.f(String.valueOf(System.identityHashCode(bVar)));
                if (c0063aF == null || aVar == null) {
                    return;
                }
                j50.a.b(aVar, c0063aF.a(), c0063aF.b(), c0063aF.c(), null, Boolean.FALSE, 8);
            }
        }

        public static final void r0(HeaderImageHolder headerImageHolder) {
            headerImageHolder.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-202354610")) {
                iSurgeon.surgeon$dispatch("-202354610", new Object[]{headerImageHolder});
                return;
            }
            j50.a aVar = headerImageHolder.m;
            if (aVar != null) {
                j50.a.f(aVar, "Page_Detail_BDG_MainPicture_AIGuide_Click", "mainpicture", "AIguide", null, 24);
            }
        }

        public static final void s0(HeaderImageHolder headerImageHolder) {
            headerImageHolder.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-316851746")) {
                iSurgeon.surgeon$dispatch("-316851746", new Object[]{headerImageHolder});
                return;
            }
            b bVar = headerImageHolder.o;
            if (bVar == null) {
                return;
            }
            AppCompatActivity context = ((RecyclerView.ViewHolder) headerImageHolder).itemView.getContext();
            AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? context : null;
            if (appCompatActivity == null) {
                return;
            }
            j50.a aVar = headerImageHolder.m;
            if (aVar != null) {
                j50.a.f(aVar, "Page_Detail_BDG_MainPicture_ReviewSummary_Click", "mainpicture", "gallery", null, 24);
            }
            l60.c.a.b(appCompatActivity, new JSONObject(), bVar.N0().F2());
        }

        public static final void t0(HeaderImageHolder headerImageHolder, JSONObject jSONObject, boolean z) {
            headerImageHolder.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1586886352")) {
                iSurgeon.surgeon$dispatch("-1586886352", new Object[]{headerImageHolder, jSONObject, Boolean.valueOf(z)});
                return;
            }
            j50.a aVar = headerImageHolder.m;
            if (aVar != null) {
                j50.a.f(aVar, "Page_Detail_BDG_MainPicture_ReviewSummary_Click", "mainpicture", z ? "review" : "gallery", null, 24);
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "999855700")) {
                iSurgeon2.surgeon$dispatch("999855700", new Object[]{headerImageHolder, jSONObject});
                return;
            }
            final b bVar = headerImageHolder.o;
            if (bVar == null) {
                return;
            }
            AppCompatActivity context = ((RecyclerView.ViewHolder) headerImageHolder).itemView.getContext();
            final AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? context : null;
            if (appCompatActivity == null) {
                return;
            }
            String strF2 = bVar.N0().F2();
            String string = jSONObject.getString("productId");
            if (string == null || string.length() == 0) {
                jSONObject.put("productId", strF2);
            }
            String string2 = jSONObject.getString("productId");
            if (string2 == null || string2.length() == 0) {
                jSONObject.put("productId", strF2);
            }
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            l60.d dVar = l60.d.a;
            JSONObject jSONObject2 = (JSONObject) bVar.N0().r2().d();
            dVar.b(appCompatActivity, jSONObject, strF2, jSONObject2 != null ? jSONObject2.getString("pdpReviewParams") : null, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageProvider$HeaderImageHolder$openReviewSummaryEvaluation$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m728invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m728invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "1150475821")) {
                        iSurgeon3.surgeon$dispatch("1150475821", new Object[]{this});
                        return;
                    }
                    View viewFindViewById = appCompatActivity.findViewById(2131362223);
                    if (viewFindViewById == null || viewFindViewById.getVisibility() != 0) {
                        return;
                    }
                    viewFindViewById.setVisibility(8);
                    booleanRef.element = true;
                }
            }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageProvider$HeaderImageHolder$openReviewSummaryEvaluation$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m729invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m729invoke() {
                    View viewFindViewById;
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "1279558540")) {
                        iSurgeon3.surgeon$dispatch("1279558540", new Object[]{this});
                    } else if ((!bVar.N0().q3() || bVar.N0().l2()) && booleanRef.element && (viewFindViewById = appCompatActivity.findViewById(2131362223)) != null) {
                        viewFindViewById.setVisibility(0);
                    }
                }
            });
        }

        public static final void u0(HeaderImageHolder headerImageHolder, Drawable drawable) {
            headerImageHolder.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1784477163")) {
                iSurgeon.surgeon$dispatch("-1784477163", new Object[]{headerImageHolder, drawable});
                return;
            }
            if (drawable == null) {
                return;
            }
            try {
                if (!Boolean.valueOf(HeaderImageProvider.c.e(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight())).equals(headerImageHolder.q)) {
                    headerImageHolder.z0(drawable);
                }
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }

        public static final void v0(HeaderImageHolder headerImageHolder, a60.b.a aVar) {
            GalaxySkuPropertyBO galaxySkuPropertyBO;
            AIProductDetailViewModel aIProductDetailViewModelN0;
            SkuStateManager skuStateManagerX2;
            e0<c60.c> e0VarV;
            AIProductDetailViewModel aIProductDetailViewModelN1;
            e0<JSONObject> e0VarR2;
            headerImageHolder.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1394944291")) {
                iSurgeon.surgeon$dispatch("1394944291", new Object[]{headerImageHolder, aVar});
                return;
            }
            AppCompatActivity context = ((RecyclerView.ViewHolder) headerImageHolder).itemView.getContext();
            AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? context : null;
            if (appCompatActivity == null) {
                return;
            }
            b bVar = headerImageHolder.o;
            JSONObject jSONObject = (bVar == null || (aIProductDetailViewModelN1 = bVar.N0()) == null || (e0VarR2 = aIProductDetailViewModelN1.r2()) == null) ? null : (JSONObject) e0VarR2.d();
            a60.h hVarF = aVar.f();
            if (hVarF != null) {
                GalaxySkuPropertyBO galaxySkuPropertyBO2 = new GalaxySkuPropertyBO();
                galaxySkuPropertyBO2.supportTabImgSelect = hVarF.b();
                Long lA = hVarF.a();
                galaxySkuPropertyBO2.selectPropertyValueId = lA != null ? lA.longValue() : 0L;
                galaxySkuPropertyBO2.skuPropertyValues.clear();
                for (a60.h.a aVar2 : hVarF.c()) {
                    GalaxyProductDetail.GalaxySkuPropertyValue galaxySkuPropertyValue = new GalaxyProductDetail.GalaxySkuPropertyValue();
                    galaxySkuPropertyValue.propertyValueId = aVar2.c();
                    galaxySkuPropertyValue.setName(aVar2.b());
                    galaxySkuPropertyValue.setImageSummPath(aVar2.a());
                    galaxySkuPropertyValue.setImagePath(aVar2.a());
                    galaxySkuPropertyBO2.skuPropertyValues.add(galaxySkuPropertyValue);
                }
                galaxySkuPropertyBO = galaxySkuPropertyBO2;
            } else {
                galaxySkuPropertyBO = null;
            }
            b bVar2 = headerImageHolder.o;
            Fragment fragmentA = AIPicViewFragment.y.a(aVar.d(), (String[]) aVar.c().toArray(new String[0]), aVar.a(), aVar.b(), galaxySkuPropertyBO, aVar.e(), jSONObject, (bVar2 == null || (aIProductDetailViewModelN0 = bVar2.N0()) == null || (skuStateManagerX2 = aIProductDetailViewModelN0.X2()) == null || (e0VarV = skuStateManagerX2.v()) == null) ? null : u0.b(e0VarV, new f(0)), aVar.g(), aVar.h(), aVar.i());
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "826140591")) {
                iSurgeon2.surgeon$dispatch("826140591", new Object[]{headerImageHolder, appCompatActivity, fragmentA, "AIPicViewFragment"});
                return;
            }
            ArrayList arrayListV = kotlin.collections.y.V(kotlin.collections.r.g(new l60.f.b[]{new l60.f.b(2131366872, 14), new l60.f.b(2131362223, 14), new l60.f.b(2131362759, 14)}), com.aliexpress.android.moduleaidetail.ui.bottombar.x.a.a());
            b bVar3 = headerImageHolder.o;
            final AIProductDetailViewModel aIProductDetailViewModelN2 = bVar3 != null ? bVar3.N0() : null;
            l60.f.a.c(appCompatActivity, 2131363523, fragmentA, "AIPicViewFragment", arrayListV, true, true, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageProvider$HeaderImageHolder$showPicViewOverlay$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m737invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m737invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-368956269")) {
                        iSurgeon3.surgeon$dispatch("-368956269", new Object[]{this});
                        return;
                    }
                    AIProductDetailViewModel aIProductDetailViewModel = aIProductDetailViewModelN2;
                    e0<Boolean> e0VarP3 = aIProductDetailViewModel != null ? aIProductDetailViewModel.p3() : null;
                    if (e0VarP3 == null) {
                        return;
                    }
                    e0VarP3.m(Boolean.TRUE);
                }
            }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageProvider$HeaderImageHolder$showPicViewOverlay$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m738invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m738invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-239873550")) {
                        iSurgeon3.surgeon$dispatch("-239873550", new Object[]{this});
                        return;
                    }
                    AIProductDetailViewModel aIProductDetailViewModel = aIProductDetailViewModelN2;
                    e0<Boolean> e0VarP3 = aIProductDetailViewModel != null ? aIProductDetailViewModel.p3() : null;
                    if (e0VarP3 == null) {
                        return;
                    }
                    e0VarP3.m(Boolean.FALSE);
                }
            });
        }

        public final void A0() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1902511272")) {
                iSurgeon.surgeon$dispatch("-1902511272", new Object[]{this});
                return;
            }
            this.j.setVisibility(8);
            this.k.setOnDrawableSet(null);
            this.l.setImageBitmap(null);
            this.r = false;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-191850071")) {
                iSurgeon2.surgeon$dispatch("-191850071", new Object[]{this});
                return;
            }
            Handler handler = this.s;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            this.s = null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v1, types: [com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageProvider$HeaderImageHolder$refreshViewPagerData$1] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final void B0(b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1934678709")) {
                iSurgeon.surgeon$dispatch("-1934678709", new Object[]{this, bVar});
                return;
            }
            Pair pairH = HeaderImageProvider.c.h(bVar.t1(), new kv1.a<Integer>() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageProvider$HeaderImageHolder$refreshViewPagerData$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final Integer m736invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon2, "1382718251") ? (Integer) iSurgeon2.surgeon$dispatch("1382718251", new Object[]{this}) : Integer.valueOf(com.aliexpress.service.utils.a.i(((RecyclerView.ViewHolder) this.this$0).itemView.getContext()));
                }
            });
            int iIntValue = ((Number) pairH.component1()).intValue();
            int iIntValue2 = ((Number) pairH.component2()).intValue();
            View view = ((RecyclerView.ViewHolder) this).itemView;
            kotlin.jvm.internal.i.e(view, "itemView");
            w0(iIntValue, iIntValue2, view);
            w0(iIntValue, iIntValue2, this.e);
            this.n.k(bVar.c1(), bVar.t1());
        }

        public final void C0(b bVar) {
            int iIntValue;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1762782123")) {
                iSurgeon.surgeon$dispatch("-1762782123", new Object[]{this, bVar});
                return;
            }
            ViewPager viewPager = this.e;
            Integer numC1 = bVar.C1(viewPager.getCurrentItem());
            if (numC1 == null || (iIntValue = numC1.intValue()) < 0 || iIntValue >= bVar.c1().size() || viewPager.getCurrentItem() == iIntValue) {
                return;
            }
            viewPager.setCurrentItem(iIntValue, false);
        }

        public final void D0(b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1573965894")) {
                iSurgeon.surgeon$dispatch("-1573965894", new Object[]{this, bVar});
                return;
            }
            a.b bVarJ = HeaderImageProvider.c.j(bVar.u1(), this.w);
            this.g.setVisibility((!bVarJ.a() || bVar.c1().isEmpty()) ? 8 : 0);
            this.f.setVisibility(bVarJ.b() ? 0 : 8);
        }

        public final void E0(b bVar) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            int i;
            int i2;
            boolean z6;
            TextView textView;
            final b bVar2;
            final int i3;
            int i4;
            String strH1;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2132982816")) {
                iSurgeon.surgeon$dispatch("-2132982816", new Object[]{this, bVar});
                return;
            }
            boolean zIsEmpty = bVar.c1().isEmpty();
            LinearLayout linearLayout = this.g;
            if (zIsEmpty) {
                linearLayout.setVisibility(8);
                return;
            }
            linearLayout.setVisibility(0);
            View viewFindViewById = linearLayout.findViewById(2131364716);
            TextView textView2 = (TextView) linearLayout.findViewById(2131367487);
            View viewFindViewById2 = linearLayout.findViewById(2131368345);
            TextView textView3 = (TextView) linearLayout.findViewById(2131367278);
            View viewFindViewById3 = linearLayout.findViewById(2131368467);
            TextView textView4 = (TextView) linearLayout.findViewById(2131367934);
            View viewFindViewById4 = linearLayout.findViewById(2131368468);
            TextView textView5 = (TextView) linearLayout.findViewById(2131367184);
            View viewFindViewById5 = linearLayout.findViewById(2131368402);
            TextView textView6 = (TextView) linearLayout.findViewById(2131367676);
            View viewFindViewById6 = linearLayout.findViewById(2131368449);
            TextView textView7 = (TextView) linearLayout.findViewById(2131367841);
            View viewFindViewById7 = linearLayout.findViewById(2131368450);
            TextView textView8 = (TextView) linearLayout.findViewById(2131367843);
            View viewFindViewById8 = linearLayout.findViewById(2131368306);
            TextView textView9 = (TextView) linearLayout.findViewById(2131367039);
            String strD1 = bVar.d1();
            if (strD1 == null) {
                strD1 = "Items";
            }
            String strD = strD1;
            List<a60.c> listC1 = bVar.c1();
            if (!(listC1 instanceof Collection) || !listC1.isEmpty()) {
                Iterator<T> it = listC1.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    } else if (((a60.c) it.next()) instanceof a60.c.b) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            List<a60.c> listC2 = bVar.c1();
            boolean z7 = z;
            if (!(listC2 instanceof Collection) || !listC2.isEmpty()) {
                Iterator<T> it2 = listC2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z2 = false;
                        break;
                    } else if (((a60.c) it2.next()) instanceof a60.c.h) {
                        z2 = true;
                        break;
                    }
                }
            } else {
                z2 = false;
                break;
            }
            List<a60.c> listC3 = bVar.c1();
            boolean z8 = z2;
            if (!(listC3 instanceof Collection) || !listC3.isEmpty()) {
                Iterator<T> it3 = listC3.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z3 = false;
                        break;
                    } else if (((a60.c) it3.next()) instanceof a60.c.f) {
                        z3 = true;
                        break;
                    }
                }
            } else {
                z3 = false;
                break;
            }
            List<a60.c> listC4 = bVar.c1();
            boolean z9 = z3;
            if (!(listC4 instanceof Collection) || !listC4.isEmpty()) {
                Iterator<T> it4 = listC4.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        z4 = false;
                        break;
                    } else if (((a60.c) it4.next()) instanceof a60.c.g) {
                        z4 = true;
                        break;
                    }
                }
            } else {
                z4 = false;
                break;
            }
            List<a60.c> listC5 = bVar.c1();
            boolean z11 = z4;
            if (!(listC5 instanceof Collection) || !listC5.isEmpty()) {
                Iterator<T> it5 = listC5.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        z5 = false;
                        break;
                    } else if (((a60.c) it5.next()) instanceof a60.c.a) {
                        z5 = true;
                        break;
                    }
                }
            } else {
                z5 = false;
                break;
            }
            boolean z12 = z5;
            a60.c cVar = (a60.c) kotlin.collections.y.J(bVar.Y0(), bVar.c1());
            boolean z13 = (cVar instanceof a60.c.e) || (cVar instanceof a60.c.d);
            List<a60.c> listC6 = bVar.c1();
            boolean z14 = z13;
            if ((listC6 instanceof Collection) && listC6.isEmpty()) {
                i = 0;
            } else {
                Iterator it6 = listC6.iterator();
                int i5 = 0;
                while (it6.hasNext()) {
                    Iterator it7 = it6;
                    a60.c cVar2 = (a60.c) it6.next();
                    int i6 = i5;
                    if ((cVar2 instanceof a60.c.j) || (cVar2 instanceof a60.c.C0001c)) {
                        i5 = i6 + 1;
                        if (i5 < 0) {
                            kotlin.collections.r.k();
                            throw null;
                        }
                    } else {
                        i5 = i6;
                    }
                    it6 = it7;
                }
                i = i5;
            }
            List<a60.c> listC7 = bVar.c1();
            if ((listC7 instanceof Collection) && listC7.isEmpty()) {
                i2 = 0;
            } else {
                Iterator it8 = listC7.iterator();
                i2 = 0;
                while (it8.hasNext()) {
                    Iterator it9 = it8;
                    if ((((a60.c) it8.next()) instanceof a60.c.f) && (i2 = i2 + 1) < 0) {
                        kotlin.collections.r.k();
                        throw null;
                    }
                    it8 = it9;
                }
            }
            if (textView2 == null) {
                viewFindViewById6 = viewFindViewById6;
            } else {
                if (bVar.i1() == HeaderTabType.Items && !z14) {
                    a aVar = HeaderImageProvider.c;
                    strD = aVar.d(aVar.b(bVar.Y0(), bVar.c1()), Math.max(i, 1), strD);
                }
                textView2.setText(strD);
            }
            if (textView3 != null) {
                String strZ0 = bVar.Z0();
                if (strZ0 == null) {
                    strZ0 = "Highlights";
                }
                textView3.setText(strZ0);
            }
            if (textView3 != null) {
                textView3.setVisibility(z7 ? 0 : 8);
            }
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(z7 ? 0 : 8);
            }
            if (textView4 != null) {
                String strN1 = bVar.n1();
                if (strN1 == null) {
                    strN1 = "Size";
                }
                textView4.setText(strN1);
            }
            if (textView4 != null) {
                textView4.setVisibility(z8 ? 0 : 8);
            }
            if (viewFindViewById3 != null) {
                viewFindViewById3.setVisibility(z8 ? 0 : 8);
            }
            List<a60.c> listC8 = bVar.c1();
            if (!(listC8 instanceof Collection) || !listC8.isEmpty()) {
                Iterator<T> it10 = listC8.iterator();
                while (true) {
                    if (!it10.hasNext()) {
                        z6 = false;
                        break;
                    } else if (((a60.c) it10.next()) instanceof a60.c.i) {
                        z6 = true;
                        break;
                    }
                }
            } else {
                z6 = false;
                break;
            }
            String strX0 = bVar.X0();
            if (strX0 == null) {
                strX0 = bVar.o1();
            }
            boolean z15 = bVar.i1() == HeaderTabType.Sku;
            if (strX0 == null || strX0.length() == 0) {
                strX0 = null;
            } else if (z15 && (strH1 = bVar.h1()) != null && strH1.length() != 0) {
                strX0 = HeaderImageProvider.c.c(strX0, bVar.h1());
            }
            if (textView5 != null) {
                textView5.setText(strX0);
            }
            boolean z16 = (!z6 || strX0 == null || strX0.length() == 0) ? false : true;
            if (textView5 != null) {
                textView5.setVisibility(z16 ? 0 : 8);
            }
            if (viewFindViewById4 != null) {
                viewFindViewById4.setVisibility(z16 ? 0 : 8);
            }
            if (textView6 != null) {
                String strE1 = bVar.e1();
                if (strE1 == null) {
                    strE1 = "Outfit";
                }
                textView6.setText(strE1);
            }
            if (textView6 != null) {
                textView6.setVisibility(8);
            }
            if (viewFindViewById5 != null) {
                viewFindViewById5.setVisibility(8);
            }
            String strG1 = bVar.g1();
            if (strG1 == null) {
                strG1 = "Reviews";
            }
            if (textView7 != null) {
                if (bVar.i1() == HeaderTabType.Reviews) {
                    List<a60.c> listSubList = bVar.c1().subList(0, bVar.Y0() + 1);
                    if ((listSubList instanceof Collection) && listSubList.isEmpty()) {
                        i4 = 0;
                    } else {
                        Iterator<T> it11 = listSubList.iterator();
                        i4 = 0;
                        while (it11.hasNext()) {
                            if ((((a60.c) it11.next()) instanceof a60.c.f) && (i4 = i4 + 1) < 0) {
                                kotlin.collections.r.k();
                                throw null;
                            }
                        }
                    }
                    strG1 = strG1 + ' ' + i4 + '/' + Math.max(i2, 1);
                }
                textView7.setText(strG1);
            }
            if (textView7 != null) {
                textView7.setVisibility(z9 ? 0 : 8);
            }
            if (viewFindViewById6 != null) {
                viewFindViewById6.setVisibility(z9 ? 0 : 8);
            }
            String strF1 = bVar.f1();
            String str = strF1 != null ? strF1 : "Reviews";
            if (textView8 != 0) {
                textView8.setText(str);
            }
            if (textView8 != null) {
                textView8.setVisibility(z11 ? 0 : 8);
            }
            if (viewFindViewById7 != null) {
                viewFindViewById7.setVisibility(z11 ? 0 : 8);
            }
            if (textView9 == null) {
                textView = textView9;
            } else {
                textView = textView9;
                textView.setText(HeaderImageProvider.c.g((JSONObject) bVar.N0().r2().d()));
            }
            if (textView != null) {
                textView.setVisibility(z12 ? 0 : 8);
            }
            if (viewFindViewById8 != null) {
                viewFindViewById8.setVisibility(z12 ? 0 : 8);
            }
            x0(textView2, bVar.i1() == HeaderTabType.Items && !z14);
            x0(textView3, bVar.i1() == HeaderTabType.DescSummary);
            x0(textView4, bVar.i1() == HeaderTabType.Size);
            x0(textView5, bVar.i1() == HeaderTabType.Sku);
            x0(textView7, bVar.i1() == HeaderTabType.Reviews);
            x0(textView8, bVar.i1() == HeaderTabType.ReviewSummary);
            x0(textView, bVar.i1() == HeaderTabType.AIGuideSummary);
            if (viewFindViewById != null) {
                bVar2 = bVar;
                viewFindViewById.setOnClickListener(new q(this, bVar2, 0));
                kotlin.l lVar = kotlin.l.a;
            } else {
                bVar2 = bVar;
            }
            if (textView3 != null) {
                textView3.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.r
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) throws NoWhenBranchMatchedException {
                        HeaderImageProvider.HeaderImageHolder.Z(view, bVar2, this);
                    }
                });
                kotlin.l lVar2 = kotlin.l.a;
            }
            if (textView4 != null) {
                textView4.setOnClickListener(new com.alibaba.global.payment.ui.widgets.c(this, bVar2, 2));
                kotlin.l lVar3 = kotlin.l.a;
            }
            if (textView5 != null) {
                i3 = 0;
                textView5.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.g
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) throws NoWhenBranchMatchedException {
                        switch (i3) {
                            case 0:
                                HeaderImageProvider.HeaderImageHolder.e0(view, (b) bVar2, (HeaderImageProvider.HeaderImageHolder) this);
                                break;
                            case 1:
                                OptUniProductItemVH.VH.Y((OptUniProductItemVH) this, (JSONObject) bVar2, view);
                                break;
                            case 2:
                                AEGlobalPaymentActivity.p((kv1.a) this, (AEGlobalPaymentActivity) bVar2, view);
                                break;
                            case 3:
                                HomeFloorDataDebugActivity.p((HomeFloorDataDebugActivity) this, (com.aliexpress.module.home.debug.h0) bVar2, view);
                                break;
                            default:
                                ne1.a.S((OpenBindCardFragment.adapter.1) this, (ne1.h) bVar2, view);
                                break;
                        }
                    }
                });
                kotlin.l lVar4 = kotlin.l.a;
            } else {
                i3 = 0;
            }
            if (textView7 != null) {
                textView7.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.h
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) throws NoWhenBranchMatchedException {
                        switch (i3) {
                            case 0:
                                HeaderImageProvider.HeaderImageHolder.d0(view, (b) bVar2, (HeaderImageProvider.HeaderImageHolder) this);
                                break;
                            case 1:
                                HomeFloorDataDebugActivity.q((HomeFloorDataDebugActivity) bVar2, (com.aliexpress.module.home.debug.h0) this, view);
                                break;
                            case 2:
                                NewShippingFragment.H2((NewShippingFragment) bVar2, (com.aliexpress.module.shippingmethod.v2.data.b) this, view);
                                break;
                            case 3:
                                ne1.g.S((ne1.h) bVar2, (OpenBindCardFragment.adapter.2) this, view);
                                break;
                            default:
                                zk0.e.G2((LinkedHashMap) bVar2, (zk0.e) this, view);
                                break;
                        }
                    }
                });
                kotlin.l lVar5 = kotlin.l.a;
            }
            if (textView8 != null) {
                textView8.setOnClickListener(new bw0.a(bVar2, this, 1));
                kotlin.l lVar6 = kotlin.l.a;
            }
            if (textView != null) {
                final int i7 = 0;
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.i
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) throws NoWhenBranchMatchedException {
                        switch (i7) {
                            case 0:
                                HeaderImageProvider.HeaderImageHolder.l0(view, (b) bVar2, (HeaderImageProvider.HeaderImageHolder) this);
                                break;
                            default:
                                OpenBindCardFragment.initObserver.4.a((OpenBindCardFragment) bVar2, (ne1.c) this, view);
                                break;
                        }
                    }
                });
                kotlin.l lVar7 = kotlin.l.a;
            }
            if (!this.u && linearLayout.getVisibility() == 0 && x50.a.a.b()) {
                this.u = true;
                j50.a aVar2 = this.m;
                if (aVar2 != null) {
                    j50.a.b(aVar2, "Page_Detail_picturebtn_picture_Exposure", "picturebutton", "picture", null, null, 24);
                    kotlin.l lVar8 = kotlin.l.a;
                }
                if (textView4 != null && textView4.getVisibility() == 0 && aVar2 != null) {
                    j50.a.b(aVar2, "Page_Detail_picturebtn_size_Exposure", "picturebutton", "size", null, null, 24);
                    kotlin.l lVar9 = kotlin.l.a;
                }
                if (textView5 == null || textView5.getVisibility() != 0 || aVar2 == null) {
                    return;
                }
                j50.a.b(aVar2, "Page_Detail_picturebtn_sku_Exposure", "picturebutton", "sku", null, null, 24);
                kotlin.l lVar10 = kotlin.l.a;
            }
        }

        @Override // com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder
        public final void U(dt.a aVar) {
            b bVar = (b) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1729060419")) {
                iSurgeon.surgeon$dispatch("-1729060419", new Object[]{this, bVar});
            }
        }

        @Override // com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder
        public final void V(dt.a aVar) {
            JSONArray jSONArrayM1;
            String string;
            final int i = 0;
            b bVar = (b) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2042379982")) {
                iSurgeon.surgeon$dispatch("-2042379982", new Object[]{this, bVar});
                return;
            }
            if (bVar == null) {
                return;
            }
            b bVar2 = this.o;
            if ((bVar2 != null ? bVar2.getData() : null) == bVar.getData()) {
                return;
            }
            JSONObject fields = bVar.getData().getFields();
            boolean zA = kotlin.jvm.internal.i.a(fields != null ? fields.getString("localFake") : null, "true");
            ViewPager viewPager = this.e;
            if (zA) {
                this.o = bVar;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1072688761")) {
                    iSurgeon2.surgeon$dispatch("-1072688761", new Object[]{this, bVar});
                } else {
                    JSONObject fields2 = bVar.getData().getFields();
                    if (fields2 != null && (string = fields2.getString("previewLocalImageUrl")) != null && string.length() != 0) {
                        int i2 = com.aliexpress.service.utils.a.i(((RecyclerView.ViewHolder) this).itemView.getContext());
                        String string2 = fields2.getString("fakeMainPicWidth");
                        Integer numH = string2 != null ? kotlin.text.s.h(string2) : null;
                        String string3 = fields2.getString("fakeMainPicHeight");
                        Integer numH2 = string3 != null ? kotlin.text.s.h(string3) : null;
                        boolean zE = (numH == null || numH2 == null) ? false : HeaderImageProvider.c.e(numH.intValue(), numH2.intValue());
                        this.q = Boolean.valueOf(zE);
                        int i3 = zE ? (i2 * 4) / 3 : i2;
                        View view = ((RecyclerView.ViewHolder) this).itemView;
                        kotlin.jvm.internal.i.e(view, "itemView");
                        w0(i2, i3, view);
                        w0(i2, i3, viewPager);
                        FakeImageView fakeImageView = this.k;
                        if (fakeImageView.getOnDrawableSet() == null) {
                            fakeImageView.setOnDrawableSet(new kv1.l<Drawable, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageProvider$HeaderImageHolder$renderLocalFakeImage$1
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((Drawable) obj);
                                    return kotlin.l.a;
                                }

                                public final void invoke(@Nullable Drawable drawable) {
                                    ISurgeon iSurgeon3 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon3, "-75669148")) {
                                        iSurgeon3.surgeon$dispatch("-75669148", new Object[]{this, drawable});
                                    } else {
                                        HeaderImageProvider.HeaderImageHolder.u0(this.this$0, drawable);
                                    }
                                }
                            });
                        }
                        fakeImageView.load(string);
                        this.j.setVisibility(0);
                    }
                }
                this.r = true;
                return;
            }
            if (this.r && com.aliexpress.android.moduleaisku.util.z.a.E()) {
                this.r = false;
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1783716642")) {
                    iSurgeon3.surgeon$dispatch("-1783716642", new Object[]{this});
                } else {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-191850071")) {
                        iSurgeon4.surgeon$dispatch("-191850071", new Object[]{this});
                    } else {
                        Handler handler = this.s;
                        if (handler != null) {
                            handler.removeCallbacksAndMessages(null);
                        }
                        this.s = null;
                    }
                    Handler handler2 = new Handler(Looper.getMainLooper());
                    this.s = handler2;
                    handler2.postDelayed(new com.aliexpress.android.aeflash.utils.f(this, 2), 2000L);
                }
            } else {
                A0();
            }
            this.o = bVar;
            if (!this.p) {
                B0(bVar);
                C0(bVar);
                E0(bVar);
                D0(bVar);
                y0();
                return;
            }
            this.p = false;
            B0(bVar);
            C0(bVar);
            E0(bVar);
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-205368402")) {
                iSurgeon5.surgeon$dispatch("-205368402", new Object[]{this, bVar});
            } else {
                boolean zU1 = bVar.u1();
                RemoteImageView remoteImageView = this.h;
                if (zU1) {
                    remoteImageView.setVisibility(8);
                } else {
                    a aVar2 = HeaderImageProvider.c;
                    if (aVar2.i(bVar.a1())) {
                        remoteImageView.load(bVar.a1());
                        final a60.a aVarA = aVar2.a(bVar.b1());
                        remoteImageView.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.j
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                HeaderImageProvider.HeaderImageHolder.X(this.a, aVarA, view2);
                            }
                        });
                        remoteImageView.setVisibility(0);
                        j50.a aVar3 = this.m;
                        if (aVar3 != null) {
                            j50.a.b(aVar3, "Page_Detail_BDG_Energy_Icon_Exposure", "energy", "0", null, null, 24);
                        }
                    } else {
                        remoteImageView.setVisibility(8);
                    }
                }
            }
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-361578275")) {
                iSurgeon6.surgeon$dispatch("-361578275", new Object[]{this, bVar});
            } else {
                boolean zE0 = com.aliexpress.android.moduleaisku.util.z.a.E0();
                SellPointFlipperView sellPointFlipperView = this.i;
                if (zE0 || (jSONArrayM1 = bVar.m1()) == null || jSONArrayM1.isEmpty()) {
                    sellPointFlipperView.setVisibility(8);
                } else {
                    sellPointFlipperView.setFlipInterval(bVar.j1());
                    if (!sellPointFlipperView.isInitialized()) {
                        SellPointFlipperView.setData$default(sellPointFlipperView, jSONArrayM1, 0, 2, null);
                    }
                    a60.c cVar = (a60.c) kotlin.collections.y.J(bVar.Y0(), bVar.c1());
                    sellPointFlipperView.setVisibility(cVar instanceof a60.c.C0001c ? true : cVar instanceof a60.c.j ? 0 : 8);
                }
            }
            D0(bVar);
            y0();
            bVar.B1();
            bVar.N0().X2().t().g(new f0() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.k
                public final void onChanged(Object obj) {
                    switch (i) {
                        case 0:
                            HeaderImageProvider.HeaderImageHolder.h0((HeaderImageProvider.HeaderImageHolder) this, (a60.g) obj);
                            break;
                        default:
                            OpenInputEmailFragment.n3((OpenInputEmailFragment.initObserver.1) this, obj);
                            break;
                    }
                }
            });
            bVar.N0().t2().g(new l(this, 0));
            bVar.N0().u2().g(new m(this, 0));
            bVar.p1().g(new n(this, 0));
            if (com.aliexpress.android.moduleaisku.util.z.a.i()) {
                bVar.N0().c2().g(new o(this, 0));
            }
            this.f.setOnClickListener(new p(this, 0));
            viewPager.addOnPageChangeListener(new s(this));
        }

        @Override // com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder, com.aliexpress.anc.adapter.multitype.BaseViewHolder, com.aliexpress.anc.adapter.base.AbstractANCViewHolder, com.aliexpress.anc.adapter.base.AbstractVH
        public final void onVisibleChanged(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "131192295")) {
                iSurgeon.surgeon$dispatch("131192295", new Object[]{this, Boolean.valueOf(z)});
            } else {
                super.onVisibleChanged(z);
                this.n.j(z);
            }
        }

        public final void w0(int i, int i2, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-715939016")) {
                iSurgeon.surgeon$dispatch("-715939016", new Object[]{this, view, Integer.valueOf(i), Integer.valueOf(i2)});
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            if (layoutParams.width == i && layoutParams.height == i2) {
                return;
            }
            layoutParams.width = i;
            layoutParams.height = i2;
            view.setLayoutParams(layoutParams);
        }

        public final void x0(TextView textView, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1885258689")) {
                iSurgeon.surgeon$dispatch("-1885258689", new Object[]{this, textView, Boolean.valueOf(z)});
                return;
            }
            if (textView == null) {
                return;
            }
            if (z) {
                textView.setTypeface(Typeface.DEFAULT_BOLD);
                textView.setTextColor(Color.parseColor("#191919"));
            } else {
                textView.setTypeface(Typeface.DEFAULT);
                textView.setTextColor(Color.parseColor("#666666"));
            }
        }

        public final void y0() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2103547660")) {
                iSurgeon.surgeon$dispatch("2103547660", new Object[]{this});
                return;
            }
            if (x50.a.a.b() && !this.t && this.f.getVisibility() == 0) {
                this.t = true;
                try {
                    ke.i.e("Page_Detail", "Page_Detail_BDG_Like_Mainpicture_Exposure", "a1z65.detail.mainpicture.wishlist", (Map) null);
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
            }
        }

        public final void z0(Drawable drawable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-480283892")) {
                iSurgeon.surgeon$dispatch("-480283892", new Object[]{this, drawable});
                return;
            }
            if (com.aliexpress.android.moduleaisku.util.z.a.K0() >= 1) {
                return;
            }
            androidx.lifecycle.x context = ((RecyclerView.ViewHolder) this).itemView.getContext();
            androidx.lifecycle.x xVar = context instanceof androidx.lifecycle.x ? context : null;
            if (xVar == null) {
                return;
            }
            MainPicBlurTool mainPicBlurTool = new MainPicBlurTool();
            xVar.getLifecycle().a(mainPicBlurTool);
            MainPicBlurTool.a(mainPicBlurTool, new WeakReference(this.l), drawable);
        }
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageProvider$a$a, reason: collision with other inner class name */
        public static final class C0063a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final String a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-240399002") ? (String) iSurgeon.surgeon$dispatch("-240399002", new Object[]{this}) : "Page_Detail_BDG_MainPicture_AIGuide_Exposure";
            }

            @NotNull
            public final String b() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1831900856") ? (String) iSurgeon.surgeon$dispatch("-1831900856", new Object[]{this}) : "mainpicture";
            }

            @NotNull
            public final String c() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1620549943") ? (String) iSurgeon.surgeon$dispatch("-1620549943", new Object[]{this}) : "AIguide";
            }

            public final boolean equals(@Nullable Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "511339178")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("511339178", new Object[]{this, obj})).booleanValue();
                }
                if (this != obj) {
                    if (!(obj instanceof C0063a)) {
                        return false;
                    }
                    ((C0063a) obj).getClass();
                }
                return true;
            }

            public final int hashCode() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1609888353")) {
                    return ((Integer) iSurgeon.surgeon$dispatch("1609888353", new Object[]{this})).intValue();
                }
                return -174463470;
            }

            @NotNull
            public final String toString() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-216678461") ? (String) iSurgeon.surgeon$dispatch("-216678461", new Object[]{this}) : "AIGuideExposureEvent(eventType=2201, eventName=Page_Detail_BDG_MainPicture_AIGuide_Exposure, spmC=mainpicture, spmD=AIguide)";
            }
        }

        public static final class b {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final boolean a;
            public final boolean b;

            public b(boolean z, boolean z2) {
                this.a = z;
                this.b = z2;
            }

            public final boolean a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "60835251") ? ((Boolean) iSurgeon.surgeon$dispatch("60835251", new Object[]{this})).booleanValue() : this.a;
            }

            public final boolean b() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "595232919") ? ((Boolean) iSurgeon.surgeon$dispatch("595232919", new Object[]{this})).booleanValue() : this.b;
            }

            public final boolean equals(@Nullable Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-272305332")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("-272305332", new Object[]{this, obj})).booleanValue();
                }
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return this.a == bVar.a && this.b == bVar.b;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v0 */
            /* JADX WARN: Type inference failed for: r0v1, types: [int] */
            /* JADX WARN: Type inference failed for: r0v2 */
            /* JADX WARN: Type inference failed for: r1v2, types: [int] */
            /* JADX WARN: Type inference failed for: r1v4, types: [int] */
            /* JADX WARN: Type inference failed for: r1v5 */
            /* JADX WARN: Type inference failed for: r1v6 */
            public final int hashCode() {
                ?? r1;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "2002321155")) {
                    return ((Integer) iSurgeon.surgeon$dispatch("2002321155", new Object[]{this})).intValue();
                }
                boolean z = this.a;
                if (z) {
                    r1 = z;
                    r1 = 1;
                }
                r1 = z;
                int i = r1 * 31;
                boolean z2 = this.b;
                return i + (z2 ? 1 : z2);
            }

            @NotNull
            public final String toString() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1260145505")) {
                    return (String) iSurgeon.surgeon$dispatch("1260145505", new Object[]{this});
                }
                StringBuilder sb = new StringBuilder("HeaderOverlayVisibility(showIndicator=");
                sb.append(this.a);
                sb.append(", showWishButton=");
                return androidx.recyclerview.widget.c.c(sb, this.b, ')');
            }
        }

        @JvmStatic
        @NotNull
        public final a60.a a(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "616358629")) {
                return (a60.a) iSurgeon.surgeon$dispatch("616358629", new Object[]{this, str});
            }
            if (str == null) {
                str = InitSecurityBridge.BLANK_STRING;
            }
            return new a60.a(str);
        }

        @JvmStatic
        public final int b(int i, @NotNull List list) {
            int i2 = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1206733567")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1206733567", new Object[]{this, list, Integer.valueOf(i)})).intValue();
            }
            kotlin.jvm.internal.i.f(list, "items");
            if (!list.isEmpty()) {
                int iB = kotlin.ranges.h.b(i, 0, list.size() - 1);
                if (iB >= 0) {
                    int i3 = 0;
                    while (true) {
                        if ((list.get(i2) instanceof a60.c.j) || (list.get(i2) instanceof a60.c.C0001c)) {
                            i3++;
                        }
                        if (i2 == iB) {
                            break;
                        }
                        i2++;
                    }
                    i2 = i3;
                }
                if (i2 >= 1) {
                    return i2;
                }
            }
            return 1;
        }

        @JvmStatic
        @NotNull
        public final String c(@NotNull String str, @Nullable String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1849257438")) {
                return (String) iSurgeon.surgeon$dispatch("-1849257438", new Object[]{this, str, str2});
            }
            kotlin.jvm.internal.i.f(str, "skuPropertyName");
            return (str2 == null || str2.length() == 0) ? str : com.aliexpress.framework.base.a.a(str, ": ", str2);
        }

        @JvmStatic
        @NotNull
        public final String d(int i, int i2, @Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1423398418")) {
                return (String) iSurgeon.surgeon$dispatch("-1423398418", new Object[]{this, str, Integer.valueOf(i), Integer.valueOf(i2)});
            }
            if (str.length() <= 0) {
                str = null;
            }
            if (str == null) {
                str = "Item";
            }
            return str + ' ' + i + '/' + i2;
        }

        @JvmStatic
        public final boolean e(int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-271380179")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-271380179", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)})).booleanValue();
            }
            if (i2 > 0) {
                float f = i / i2;
                com.aliexpress.android.moduleaisku.util.z zVar = com.aliexpress.android.moduleaisku.util.z.a;
                if (f < zVar.z0() && f > zVar.y0()) {
                    return true;
                }
            }
            return false;
        }

        @JvmStatic
        @Nullable
        public final C0063a f(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-111085301")) {
                return (C0063a) iSurgeon.surgeon$dispatch("-111085301", new Object[]{this, str, Boolean.TRUE});
            }
            kotlin.jvm.internal.i.f(str, "fvmKey");
            if (kotlin.jvm.internal.i.a(HeaderImageProvider.d, str)) {
                return null;
            }
            HeaderImageProvider.d = str;
            return new C0063a();
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0036  */
        @JvmStatic
        @NotNull
        public final String g(@Nullable JSONObject jSONObject) {
            String string;
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "886925020")) {
                return (String) iSurgeon.surgeon$dispatch("886925020", new Object[]{this, jSONObject});
            }
            if (jSONObject != null) {
                try {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("i18n");
                    if (jSONObject2 == null || (string = jSONObject2.getString("headerPic@AIGuideTag")) == null || string.length() <= 0) {
                        string = null;
                    }
                    obj = Result.constructor-impl(string);
                } catch (Throwable th) {
                    obj = Result.constructor-impl(kotlin.g.a(th));
                }
            } else {
                string = null;
                obj = Result.constructor-impl(string);
            }
            String str = (String) (Result.isFailure-impl(obj) ? null : obj);
            return str == null ? "Summary" : str;
        }

        @JvmStatic
        @NotNull
        public final Pair h(boolean z, @NotNull HeaderImageProvider$HeaderImageHolder$refreshViewPagerData$1 headerImageProvider$HeaderImageHolder$refreshViewPagerData$1) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1455003950")) {
                return (Pair) iSurgeon.surgeon$dispatch("1455003950", new Object[]{this, Boolean.valueOf(z), headerImageProvider$HeaderImageHolder$refreshViewPagerData$1});
            }
            int iIntValue = ((Number) headerImageProvider$HeaderImageHolder$refreshViewPagerData$1.invoke()).intValue();
            return new Pair(Integer.valueOf(iIntValue), Integer.valueOf(z ? (iIntValue * 4) / 3 : iIntValue));
        }

        @JvmStatic
        public final boolean i(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1289813798")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1289813798", new Object[]{this, str})).booleanValue();
            }
            return str != null && str.length() > 0;
        }

        @JvmStatic
        @NotNull
        public final b j(boolean z, boolean z2) {
            boolean z3 = false;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1316377571")) {
                return (b) iSurgeon.surgeon$dispatch("1316377571", new Object[]{this, Boolean.valueOf(z), Boolean.valueOf(z2)});
            }
            boolean z4 = !z2;
            if (!z2 && !z) {
                z3 = true;
            }
            return new b(z4, z3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HeaderImageProvider(@Nullable j50.a aVar, @Nullable kv1.p<? super View, ? super androidx.lifecycle.x, kotlin.l> pVar) {
        this.a = aVar;
        this.b = pVar;
    }

    @Override // st.a
    @NotNull
    public final ANCHolder<b> create(@NotNull ViewGroup viewGroup) {
        kv1.p<View, androidx.lifecycle.x, kotlin.l> pVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-202719389")) {
            return (ANCHolder) iSurgeon.surgeon$dispatch("-202719389", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131560914, viewGroup, viewGroup, "parent", false);
        ViewPager viewPagerFindViewById = viewB.findViewById(2131368532);
        ImageView imageView = (ImageView) viewB.findViewById(2131364465);
        LinearLayout linearLayout = (LinearLayout) viewB.findViewById(2131364718);
        RemoteImageView remoteImageViewFindViewById = viewB.findViewById(2131364208);
        SellPointFlipperView sellPointFlipperView = (SellPointFlipperView) viewB.findViewById(2131368284);
        int i = (int) (33 * viewGroup.getContext().getResources().getDisplayMetrics().density);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.parseColor("#80FFFFFF"));
        gradientDrawable.setSize(i, i);
        imageView.setBackground(gradientDrawable);
        FrameLayout frameLayout = (FrameLayout) viewB.findViewById(2131363518);
        FakeImageView fakeImageView = (FakeImageView) viewB.findViewById(2131364285);
        ImageView imageView2 = (ImageView) viewB.findViewById(2131364284);
        View viewFindViewById = viewB.findViewById(2131363759);
        if (viewFindViewById != null) {
            androidx.lifecycle.x context = viewGroup.getContext();
            androidx.lifecycle.x xVar = context instanceof androidx.lifecycle.x ? context : null;
            if (xVar != null && (pVar = this.b) != null) {
                pVar.invoke(viewFindViewById, xVar);
            }
        }
        kotlin.jvm.internal.i.e(viewPagerFindViewById, "viewPager");
        kotlin.jvm.internal.i.e(linearLayout, "indicatorContainer");
        kotlin.jvm.internal.i.e(remoteImageViewFindViewById, "energyIcon");
        kotlin.jvm.internal.i.e(sellPointFlipperView, "sellPointFlipper");
        kotlin.jvm.internal.i.e(frameLayout, "fakeContainer");
        kotlin.jvm.internal.i.e(fakeImageView, "fakeImageView");
        kotlin.jvm.internal.i.e(imageView2, "blurImageView");
        return new HeaderImageHolder(viewB, viewPagerFindViewById, imageView, linearLayout, remoteImageViewFindViewById, sellPointFlipperView, frameLayout, fakeImageView, imageView2, this.a);
    }
}
