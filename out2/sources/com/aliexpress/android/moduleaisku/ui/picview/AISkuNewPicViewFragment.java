package com.aliexpress.android.moduleaisku.ui.picview;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.collection.i;
import androidx.core.view.ViewCompat;
import androidx.core.view.x0;
import androidx.core.view.y0;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.d0;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.core.pager.MaterialPagerIndicator;
import com.alibaba.felin.core.pager.ViewPagerFixed;
import com.alibaba.global.payment.ui.widgets.k0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.floor.k;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.moduleaisku.legacy.detail.data.GalaxySkuPropertyBO;
import com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail.GalaxyProductDetail;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUInfo;
import com.aliexpress.android.moduleaisku.ui.picview.AISkuNewPicViewFragment;
import com.aliexpress.android.moduleaisku.ui.view.AISkuZoomImageView;
import com.aliexpress.android.moduleaisku.ui.view.AISkuZoomImageViewPager;
import com.aliexpress.android.moduleaisku.util.p;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.module.product.service.pojo.ProductDetail;
import com.aliexpress.module.product.service.pojo.SkuPropertyBO;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.x;
import com.taobao.orange.OrangeConfig;
import com.ut.mini.UTAnalytics;
import com.ut.mini.internal.UTOriginalCustomHitBuilder;
import dh0.h;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.y;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002:\u0003\n\u000b\fB\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/picview/AISkuNewPicViewFragment;", "Lcom/aliexpress/framework/base/AEBasicFragment;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "Landroid/view/View;", "v", "Lkotlin/l;", "onClick", "(Landroid/view/View;)V", "a", "b", "c", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AISkuNewPicViewFragment extends AEBasicFragment implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a z = new a();

    @Nullable
    public final JSONObject a;

    @Nullable
    public final d0 b;

    @Nullable
    public View c;

    @Nullable
    public RelativeLayout d;

    @Nullable
    public RelativeLayout e;
    public ImageView f;
    public LinearLayout g;

    @Nullable
    public View h;

    @NotNull
    public final ch0.b i;

    @Nullable
    public MaterialPagerIndicator j;
    public int k;

    @Nullable
    public String[] l;

    @Nullable
    public Boolean m;

    @Nullable
    public String n;
    public AISkuZoomImageViewPager o;

    @Nullable
    public RelativeLayout p;

    @Nullable
    public View q;

    @Nullable
    public RelativeLayout r;

    @Nullable
    public b s;
    public TextView t;

    @Nullable
    public LinearLayout u;
    public long v;

    @NotNull
    public final e w;

    @Nullable
    public ObjectAnimator x;
    public final boolean y;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final AISkuNewPicViewFragment a(int i, @Nullable String[] strArr, @Nullable JSONObject jSONObject, @Nullable d0 d0Var) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1614760065")) {
                return (AISkuNewPicViewFragment) iSurgeon.surgeon$dispatch("1614760065", new Object[]{this, Integer.valueOf(i), strArr, -1, -1, null, null, null, jSONObject, d0Var, null, Boolean.TRUE, Boolean.FALSE});
            }
            AISkuNewPicViewFragment aISkuNewPicViewFragment = new AISkuNewPicViewFragment(d0Var, jSONObject);
            Bundle bundle = new Bundle();
            bundle.putInt("position", i);
            bundle.putStringArray("imgUrls", strArr);
            bundle.putInt("imageHeight", -1);
            bundle.putInt("imageWidth", -1);
            bundle.putString("scene", null);
            bundle.putSerializable("skuPropertyBO", null);
            bundle.putSerializable("galaxySkuPropertyBO", null);
            bundle.putSerializable("isSku", Boolean.TRUE);
            bundle.putBoolean("isSkuImageList", false);
            bundle.putString("skuPropertyName", null);
            aISkuNewPicViewFragment.setArguments(bundle);
            return aISkuNewPicViewFragment;
        }
    }

    public final class b extends com.alibaba.felin.core.adapter.b<c> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final AISkuNewPicViewFragment c;

        @NotNull
        public final i<AISkuZoomImageView> d;

        public b(@NotNull FragmentActivity fragmentActivity, AISkuNewPicViewFragment aISkuNewPicViewFragment) {
            super(fragmentActivity);
            this.c = aISkuNewPicViewFragment;
            this.d = new i<>();
        }

        public final void destroyItem(@NotNull ViewGroup viewGroup, int i, @NotNull Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2102375777")) {
                iSurgeon.surgeon$dispatch("2102375777", new Object[]{this, viewGroup, Integer.valueOf(i), obj});
                return;
            }
            kotlin.jvm.internal.i.f(viewGroup, "container");
            kotlin.jvm.internal.i.f(obj, "object");
            if (obj instanceof FrameLayout) {
                viewGroup.removeView((View) obj);
                this.d.i(i);
            }
        }

        @NotNull
        public final Object instantiateItem(@NotNull ViewGroup viewGroup, int i) {
            String str;
            String str2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1679661923")) {
                return iSurgeon.surgeon$dispatch("-1679661923", new Object[]{this, viewGroup, Integer.valueOf(i)});
            }
            kotlin.jvm.internal.i.f(viewGroup, "container");
            View viewInflate = ((com.alibaba.felin.core.adapter.b) this).b.inflate(2131558727, viewGroup, false);
            kotlin.jvm.internal.i.d(viewInflate, "null cannot be cast to non-null type android.widget.FrameLayout");
            FrameLayout frameLayout = (FrameLayout) viewInflate;
            RemoteImageView remoteImageViewFindViewById = frameLayout.findViewById(2131364467);
            kotlin.jvm.internal.i.e(remoteImageViewFindViewById, "ivContainer.findViewById(R.id.iv_zoom_view)");
            RemoteImageView remoteImageView = (AISkuZoomImageView) remoteImageViewFindViewById;
            TextView textView = (TextView) frameLayout.findViewById(2131367944);
            remoteImageView.uisizePixel(Math.min(wa0.c.a(), wa0.c.d()));
            qe.c cVarC = qe.c.c();
            ArrayList arrayList = ((com.alibaba.felin.core.adapter.b) this).a;
            Object obj = arrayList.get(i);
            kotlin.jvm.internal.i.c(obj);
            Drawable drawableB = cVarC.b(((c) obj).b());
            viewGroup.addView(frameLayout, 0);
            int iD = wa0.c.d();
            if (z.a.X()) {
                remoteImageView.overide(iD, iD);
            }
            remoteImageView.setBitmapConfig(Bitmap.Config.ARGB_8888);
            remoteImageView.setLoadOriginal(false);
            if (drawableB != null) {
                Object obj2 = arrayList.get(i);
                kotlin.jvm.internal.i.c(obj2);
                remoteImageView.load(((c) obj2).b(), drawableB);
            } else {
                Object obj3 = arrayList.get(i);
                kotlin.jvm.internal.i.c(obj3);
                remoteImageView.load(((c) obj3).b());
            }
            this.d.g(i, remoteImageView);
            textView.setVisibility(8);
            c cVar = (c) arrayList.get(i);
            if (cVar != null) {
                GalaxyProductDetail.GalaxySkuPropertyValue galaxySkuPropertyValueA = cVar.a();
                AISkuNewPicViewFragment aISkuNewPicViewFragment = AISkuNewPicViewFragment.this;
                if (galaxySkuPropertyValueA != null) {
                    textView.setVisibility(0);
                    String str3 = aISkuNewPicViewFragment.n;
                    if (str3 == null || str3.length() == 0) {
                        str2 = galaxySkuPropertyValueA.name;
                    } else {
                        str2 = aISkuNewPicViewFragment.n + ':' + galaxySkuPropertyValueA.name;
                    }
                    textView.setText(str2);
                } else {
                    ProductDetail.SkuPropertyValue skuPropertyValueC = cVar.c();
                    if (skuPropertyValueC != null) {
                        textView.setVisibility(0);
                        String str4 = aISkuNewPicViewFragment.n;
                        if (str4 == null || str4.length() == 0) {
                            str = skuPropertyValueC.propertyValueName;
                        } else {
                            str = aISkuNewPicViewFragment.n + ':' + skuPropertyValueC.propertyValueName;
                        }
                        textView.setText(str);
                    }
                }
            }
            remoteImageView.setOnClickListener(this.c);
            return frameLayout;
        }

        public final boolean isViewFromObject(@NotNull View view, @NotNull Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1467292044")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1467292044", new Object[]{this, view, obj})).booleanValue();
            }
            kotlin.jvm.internal.i.f(view, "view");
            kotlin.jvm.internal.i.f(obj, "o");
            return view == obj;
        }
    }

    public final class c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public String a;

        @Nullable
        public ProductDetail.SkuPropertyValue b;

        @Nullable
        public GalaxyProductDetail.GalaxySkuPropertyValue c;

        public c() {
            throw null;
        }

        @Nullable
        public final GalaxyProductDetail.GalaxySkuPropertyValue a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "432901334") ? (GalaxyProductDetail.GalaxySkuPropertyValue) iSurgeon.surgeon$dispatch("432901334", new Object[]{this}) : this.c;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "136957040") ? (String) iSurgeon.surgeon$dispatch("136957040", new Object[]{this}) : this.a;
        }

        @Nullable
        public final ProductDetail.SkuPropertyValue c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1473056026") ? (ProductDetail.SkuPropertyValue) iSurgeon.surgeon$dispatch("-1473056026", new Object[]{this}) : this.b;
        }
    }

    public static final class d implements ViewPager.h {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
        }

        public final void onPageScrollStateChanged(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1032567840")) {
                iSurgeon.surgeon$dispatch("-1032567840", new Object[]{this, Integer.valueOf(i)});
            }
        }

        public final void onPageScrolled(int i, float f, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "484225151")) {
                iSurgeon.surgeon$dispatch("484225151", new Object[]{this, Integer.valueOf(i), Float.valueOf(f), Integer.valueOf(i2)});
            }
        }

        public final void onPageSelected(int i) {
            l lVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-4359381")) {
                iSurgeon.surgeon$dispatch("-4359381", new Object[]{this, Integer.valueOf(i)});
                return;
            }
            try {
                ViewPagerFixed viewPagerFixedL2 = AISkuNewPicViewFragment.this.L2();
                if (viewPagerFixedL2 != null) {
                    x0 it = y0.a(viewPagerFixedL2).iterator();
                    while (true) {
                        x0 x0Var = it;
                        if (!x0Var.hasNext()) {
                            break;
                        }
                        AISkuZoomImageView aISkuZoomImageView = (AISkuZoomImageView) ((View) x0Var.next()).findViewById(2131364467);
                        if (aISkuZoomImageView != null) {
                            aISkuZoomImageView.resetZoom();
                            aISkuZoomImageView.setMinZoom(-1.0f);
                        }
                    }
                    lVar = l.a;
                } else {
                    lVar = null;
                }
                Result.constructor-impl(lVar);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
    }

    public AISkuNewPicViewFragment() {
        ch0.b bVar = new ch0.b();
        bVar.b();
        this.i = bVar;
        this.w = f.b(AISkuNewPicViewFragment$mDelayDuplicateAction$2.INSTANCE);
        this.y = z.a.I0();
        this.a = null;
        this.b = null;
    }

    public static void E2(AISkuNewPicViewFragment aISkuNewPicViewFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "860760861")) {
            iSurgeon.surgeon$dispatch("860760861", new Object[]{aISkuNewPicViewFragment, view});
        } else {
            aISkuNewPicViewFragment.K2();
        }
    }

    public static void F2(AISkuNewPicViewFragment aISkuNewPicViewFragment, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1465405503")) {
            iSurgeon.surgeon$dispatch("-1465405503", new Object[]{aISkuNewPicViewFragment, jSONObject});
            return;
        }
        try {
            Context activity = aISkuNewPicViewFragment.getActivity();
            l lVar = null;
            if (activity != null) {
                p pVar = p.a;
                d0 d0Var = aISkuNewPicViewFragment.b;
                pVar.b(activity, jSONObject, d0Var != null ? (GalaxySKUInfo) d0Var.d() : null, null);
                lVar = l.a;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public static void G2(AISkuNewPicViewFragment aISkuNewPicViewFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-758214053")) {
            iSurgeon.surgeon$dispatch("-758214053", new Object[]{aISkuNewPicViewFragment, view});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-316251254");
        JSONObject jSONObject = aISkuNewPicViewFragment.a;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("-316251254", new Object[]{aISkuNewPicViewFragment, jSONObject});
            return;
        }
        ke.i.F("Detail", "Share", (Map) null);
        if (jSONObject != null) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            (InstrumentAPI.support(iSurgeon3, "977060715") ? (h) iSurgeon3.surgeon$dispatch("977060715", new Object[]{aISkuNewPicViewFragment}) : (h) aISkuNewPicViewFragment.w.getValue()).a(new com.alibaba.global.payment.paypal.d(aISkuNewPicViewFragment, jSONObject));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v23, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v6 */
    public static void H2(AISkuNewPicViewFragment aISkuNewPicViewFragment, View view) {
        ?? r0;
        ?? r1;
        String str;
        JSONObject jSONObject;
        GalaxySKUInfo galaxySKUInfo;
        c cVar;
        String strB;
        ?? r11;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "51273404")) {
            iSurgeon.surgeon$dispatch("51273404", new Object[]{aISkuNewPicViewFragment, view});
            return;
        }
        if (System.currentTimeMillis() - aISkuNewPicViewFragment.v < 500) {
            return;
        }
        aISkuNewPicViewFragment.v = System.currentTimeMillis();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "479447535")) {
            r11 = (String) iSurgeon2.surgeon$dispatch("479447535", new Object[]{aISkuNewPicViewFragment});
        } else {
            String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "isNewImageSearchInBlackLight", "true");
            ?? r2 = config != null ? Boolean.parseBoolean(config) : 1;
            ?? r3 = InitSecurityBridge.BLANK_STRING;
            try {
                try {
                    if (r2 != 0) {
                        b bVar = aISkuNewPicViewFragment.s;
                        if (bVar == null || (cVar = (c) ((com.alibaba.felin.core.adapter.b) bVar).a.get(aISkuNewPicViewFragment.k)) == null) {
                            str = InitSecurityBridge.BLANK_STRING;
                        } else {
                            strB = cVar.b();
                            if (strB == null) {
                                str = strB;
                                str = InitSecurityBridge.BLANK_STRING;
                            }
                        }
                        str = strB;
                        r3 = r3;
                        if (x.f(str)) {
                            Bundle bundle = new Bundle();
                            bundle.putString("image", str);
                            bundle.putString("cf", "detail_bigimg");
                            bundle.putString("osf", "detail_bigimg");
                            bundle.putString("subScenario", "itemImage");
                            bundle.putString("isSimilarPage", "true");
                            d0 d0Var = aISkuNewPicViewFragment.b;
                            String string = null;
                            bundle.putString("skuId", (d0Var == null || (galaxySKUInfo = (GalaxySKUInfo) d0Var.d()) == null) ? null : Long.valueOf(galaxySKUInfo.getSkuId()).toString());
                            JSONObject jSONObject2 = aISkuNewPicViewFragment.a;
                            if (jSONObject2 != null && (jSONObject = jSONObject2.getJSONObject("itemInfo")) != null) {
                                string = jSONObject.getString("itemId");
                            }
                            bundle.putString("productId", string);
                            Nav.d(aISkuNewPicViewFragment.getContext()).C(bundle).z("https://m.aliexpress.com/imagesearch/similarpop.html");
                            r2 = str;
                            r3 = r2;
                        }
                    } else {
                        String[] strArr = aISkuNewPicViewFragment.l;
                        if (strArr != null) {
                            int length = strArr.length;
                            int i = aISkuNewPicViewFragment.k;
                            if (length > i) {
                                String str2 = strArr[i];
                                if (x.f(str2)) {
                                    r3 = r3;
                                    r3 = r3;
                                    r3 = r3;
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putString("imageurl", str2);
                                    bundle2.putString("cf", "detail_bigimg");
                                    Nav.d(aISkuNewPicViewFragment.getContext()).C(bundle2).z("https://m.aliexpress.com/app/imagesearch/uploading.html");
                                    r2 = str2;
                                    r3 = r2;
                                }
                            }
                        }
                    }
                    r3 = r3;
                    r3 = r3;
                    r3 = r3;
                    r3 = r3;
                    r3 = r3;
                    r3 = r3;
                    Result.constructor-impl(l.a);
                    r1 = r3;
                } catch (Throwable th) {
                    th = th;
                    r0 = r3;
                    Result.constructor-impl(g.a(th));
                    r1 = r0;
                }
            } catch (Throwable th2) {
                th = th2;
                r0 = r2;
                Result.constructor-impl(g.a(th));
                r1 = r0;
            }
            ?? r12 = r1;
            HashMap map = new HashMap(4);
            map.put("photoUrl", r12);
            ke.i.F(aISkuNewPicViewFragment.getPage(), "PhotoSearchClk", map);
            r11 = r12;
        }
        HashMap map2 = new HashMap(4);
        map2.put("photoUrl", r11);
        ke.i.F(aISkuNewPicViewFragment.getPage(), "PhotoSearchClk", map2);
        ke.i.E(aISkuNewPicViewFragment.getPage(), "BDG_picturesearch_click", "a1z65.detail.picturesearch.0", map2);
    }

    public static boolean I2(AISkuNewPicViewFragment aISkuNewPicViewFragment, View view, int i, KeyEvent keyEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1786397028")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1786397028", new Object[]{aISkuNewPicViewFragment, view, Integer.valueOf(i), keyEvent})).booleanValue();
        }
        if (i != 4) {
            return false;
        }
        aISkuNewPicViewFragment.K2();
        return true;
    }

    public final void J2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2116724614")) {
            iSurgeon.surgeon$dispatch("2116724614", new Object[]{this});
            return;
        }
        try {
            AppCompatActivity activity = getActivity();
            if (activity != null && !activity.isDestroyed()) {
                FrameLayout frameLayout = (FrameLayout) activity.findViewById(2131363523);
                l lVar = null;
                if (frameLayout != null) {
                    b bVar = this.s;
                    if (!M2(bVar != null ? (c) ((com.alibaba.felin.core.adapter.b) bVar).a.get(this.k) : null)) {
                        Intent intent = new Intent();
                        intent.setAction("com.alibaba.aliexpresshd.action.detail");
                        if (com.aliexpress.service.utils.a.p(getContext())) {
                            b bVar2 = this.s;
                            intent.putExtra("img_position", ((bVar2 != null ? ((com.alibaba.felin.core.adapter.b) bVar2).a.size() : 1) - this.k) - 1);
                        } else {
                            intent.putExtra("img_position", this.k);
                        }
                        l2.a.b(activity).d(intent);
                    }
                    FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    androidx.fragment.app.b bVar3 = new androidx.fragment.app.b(supportFragmentManager);
                    bVar3.i(this);
                    bVar3.o(true);
                    frameLayout.setVisibility(8);
                }
                FrameLayout frameLayout2 = (FrameLayout) activity.findViewById(2131363552);
                if (frameLayout2 != null) {
                    FragmentManager supportFragmentManager2 = activity.getSupportFragmentManager();
                    supportFragmentManager2.getClass();
                    androidx.fragment.app.b bVar4 = new androidx.fragment.app.b(supportFragmentManager2);
                    bVar4.i(this);
                    bVar4.o(true);
                    frameLayout2.setVisibility(8);
                    lVar = l.a;
                }
                Result.constructor-impl(lVar);
            }
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void K2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "862985375")) {
            iSurgeon.surgeon$dispatch("862985375", new Object[]{this});
            return;
        }
        ObjectAnimator objectAnimator = this.x;
        if (objectAnimator == null || !objectAnimator.isRunning()) {
            View view = this.c;
            if (view == null) {
                J2();
                return;
            }
            if (this.x == null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", CommonSearchBar.STYLE_ALPHA_TRANSPARENT, wa0.c.a());
                objectAnimatorOfFloat.setDuration(150L);
                objectAnimatorOfFloat.addListener(new o70.b(this));
                this.x = objectAnimatorOfFloat;
            }
            ObjectAnimator objectAnimator2 = this.x;
            if (objectAnimator2 != null) {
                objectAnimator2.start();
            }
        }
    }

    @NotNull
    public final AISkuZoomImageViewPager L2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1098503696")) {
            return (AISkuZoomImageViewPager) iSurgeon.surgeon$dispatch("1098503696", new Object[]{this});
        }
        AISkuZoomImageViewPager aISkuZoomImageViewPager = this.o;
        if (aISkuZoomImageViewPager != null) {
            return aISkuZoomImageViewPager;
        }
        kotlin.jvm.internal.i.o("viewPager");
        throw null;
    }

    public final boolean M2(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-718245768")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-718245768", new Object[]{this, cVar})).booleanValue();
        }
        if ((cVar != null ? cVar.a() : null) == null) {
            if ((cVar != null ? cVar.c() : null) == null) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public final String getFragmentName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2025316611") ? (String) iSurgeon.surgeon$dispatch("-2025316611", new Object[]{this}) : "AISkuNewPicViewFragment";
    }

    @NotNull
    public final Map<String, String> getKvMap() {
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "959033744")) {
            return (Map) iSurgeon.surgeon$dispatch("959033744", new Object[]{this});
        }
        Map<String, String> kvMap = super.getKvMap();
        try {
            JSONObject jSONObject2 = this.a;
            Result.constructor-impl(kvMap.put("productId", (jSONObject2 == null || (jSONObject = jSONObject2.getJSONObject("itemInfo")) == null) ? null : jSONObject.getString("itemId")));
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
        kotlin.jvm.internal.i.e(kvMap, "super.getKvMap().apply {…)\n            }\n        }");
        return kvMap;
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-605000303") ? (String) iSurgeon.surgeon$dispatch("-605000303", new Object[]{this}) : "ProductFullImg";
    }

    public final boolean needSpmTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "631634025") ? ((Boolean) iSurgeon.surgeon$dispatch("631634025", new Object[]{this})).booleanValue() : true ^ this.y;
    }

    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1477174813") ? ((Boolean) iSurgeon.surgeon$dispatch("-1477174813", new Object[]{this})).booleanValue() : true ^ this.y;
    }

    public final void onActivityCreated(@Nullable Bundle bundle) {
        int i = 7;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-115561350")) {
            iSurgeon.surgeon$dispatch("-115561350", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-128116455")) {
            iSurgeon2.surgeon$dispatch("-128116455", new Object[]{this});
            return;
        }
        MaterialPagerIndicator materialPagerIndicator = this.j;
        kotlin.jvm.internal.i.c(materialPagerIndicator);
        materialPagerIndicator.setOnPageChangeListener(new o70.c(this));
        RelativeLayout relativeLayout = this.d;
        kotlin.jvm.internal.i.c(relativeLayout);
        relativeLayout.setOnClickListener(new com.alibaba.aliexpress.android.search.image.presenter.f(this, 7));
        RelativeLayout relativeLayout2 = this.e;
        kotlin.jvm.internal.i.c(relativeLayout2);
        relativeLayout2.setOnClickListener(new k0(this, 6));
        View view = this.h;
        if (view != null) {
            view.setOnClickListener(new k(this, i));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1803958681")) {
            iSurgeon.surgeon$dispatch("-1803958681", new Object[]{this, v});
            return;
        }
        kotlin.jvm.internal.i.f(v, "v");
        if (isAlive()) {
            K2();
        }
    }

    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "834614233")) {
            iSurgeon.surgeon$dispatch("834614233", new Object[]{this, bundle});
        } else {
            super.onCreate(bundle);
            setHasOptionsMenu(true);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @NotNull
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate;
        l lVar;
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "941134347")) {
            return (View) iSurgeon.surgeon$dispatch("941134347", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        super/*androidx.fragment.app.Fragment*/.onCreateView(layoutInflater, viewGroup, bundle);
        if (viewGroup != null) {
            viewGroup.setOnClickListener(null);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-338370448")) {
            viewInflate = (View) iSurgeon2.surgeon$dispatch("-338370448", new Object[]{this, layoutInflater});
        } else {
            try {
                viewInflate = layoutInflater.inflate(2131558730, (ViewGroup) null);
                kotlin.jvm.internal.i.e(viewInflate, "inflater.inflate(R.layou…u_new_frag_picview, null)");
            } catch (Throwable unused) {
                BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
                kotlin.jvm.internal.i.d(baseInitApplication, "null cannot be cast to non-null type android.app.Application");
                baseInitApplication.onLowMemory();
                try {
                    Thread.sleep(200L);
                } catch (InterruptedException unused2) {
                }
                View viewInflate2 = layoutInflater.inflate(2131558730, (ViewGroup) null);
                kotlin.jvm.internal.i.e(viewInflate2, "inflater.inflate(R.layou…u_new_frag_picview, null)");
                viewInflate = viewInflate2;
            }
            this.c = viewInflate;
            View viewFindViewById = viewInflate.findViewById(2131365923);
            kotlin.jvm.internal.i.d(viewFindViewById, "null cannot be cast to non-null type android.widget.RelativeLayout");
            this.d = (RelativeLayout) viewFindViewById;
            this.e = (RelativeLayout) viewInflate.findViewById(2131365964);
            View viewFindViewById2 = viewInflate.findViewById(2131364274);
            kotlin.jvm.internal.i.e(viewFindViewById2, "v.findViewById<ImageView….id.iv_image_search_icon)");
            this.f = (ImageView) viewFindViewById2;
            View viewFindViewById3 = viewInflate.findViewById(2131363910);
            kotlin.jvm.internal.i.e(viewFindViewById3, "v.findViewById<LinearLay…d.image_search_container)");
            this.g = (LinearLayout) viewFindViewById3;
            View viewFindViewById4 = viewInflate.findViewById(2131365907);
            kotlin.jvm.internal.i.d(viewFindViewById4, "null cannot be cast to non-null type android.widget.RelativeLayout");
            RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById4;
            this.p = relativeLayout;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1955063562")) {
                iSurgeon3.surgeon$dispatch("-1955063562", new Object[]{this, relativeLayout});
            } else {
                try {
                    int iC = com.aliexpress.service.utils.h.c(relativeLayout.getContext());
                    ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                    if (marginLayoutParams != null) {
                        marginLayoutParams.topMargin = iC;
                        relativeLayout.setLayoutParams(marginLayoutParams);
                        lVar = l.a;
                    } else {
                        lVar = null;
                    }
                    Result.constructor-impl(lVar);
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                }
            }
            View viewFindViewById5 = viewInflate.findViewById(2131364717);
            kotlin.jvm.internal.i.d(viewFindViewById5, "null cannot be cast to non-null type android.widget.LinearLayout");
            this.u = (LinearLayout) viewFindViewById5;
            Object objFindViewById = viewInflate.findViewById(2131368533);
            kotlin.jvm.internal.i.e(objFindViewById, "v.findViewById(R.id.vp_imgs)");
            AISkuZoomImageViewPager aISkuZoomImageViewPager = (AISkuZoomImageViewPager) objFindViewById;
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "1949893346")) {
                iSurgeon4.surgeon$dispatch("1949893346", new Object[]{this, aISkuZoomImageViewPager});
            } else {
                this.o = aISkuZoomImageViewPager;
            }
            MaterialPagerIndicator materialPagerIndicatorFindViewById = viewInflate.findViewById(2131363005);
            kotlin.jvm.internal.i.d(materialPagerIndicatorFindViewById, "null cannot be cast to non-null type com.alibaba.felin.core.pager.MaterialPagerIndicator");
            this.j = materialPagerIndicatorFindViewById;
            this.q = viewInflate.findViewById(2131362291);
            View viewFindViewById6 = viewInflate.findViewById(2131366094);
            kotlin.jvm.internal.i.d(viewFindViewById6, "null cannot be cast to non-null type android.widget.RelativeLayout");
            this.r = (RelativeLayout) viewFindViewById6;
            View viewFindViewById7 = viewInflate.findViewById(2131367488);
            kotlin.jvm.internal.i.e(viewFindViewById7, "v.findViewById(R.id.tv_indicate_text)");
            this.t = (TextView) viewFindViewById7;
            this.h = viewInflate.findViewById(2131366064);
            this.s = new b(getActivity(), this);
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.getInt("imageHeight");
            arguments.getInt("imageWidth");
            this.l = arguments.getStringArray("imgUrls");
            this.m = Boolean.valueOf(arguments.getBoolean("isSku"));
            this.n = arguments.getString("skuPropertyName", this.n);
            ke.i.e(getPage(), "Page_Detail_BDG_picturesearch_exposure", "a1z65.detail.picturesearch.0", (Map) null);
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "512046937") ? ((Boolean) iSurgeon5.surgeon$dispatch("512046937", new Object[]{this})).booleanValue() : true) {
                ImageView imageView = this.f;
                if (imageView == null) {
                    kotlin.jvm.internal.i.o("oldImgSearchIcon");
                    throw null;
                }
                imageView.setVisibility(8);
                LinearLayout linearLayout = this.g;
                if (linearLayout == null) {
                    kotlin.jvm.internal.i.o("newImgSearchContainer");
                    throw null;
                }
                linearLayout.setVisibility(0);
            } else {
                ImageView imageView2 = this.f;
                if (imageView2 == null) {
                    kotlin.jvm.internal.i.o("oldImgSearchIcon");
                    throw null;
                }
                imageView2.setVisibility(0);
                LinearLayout linearLayout2 = this.g;
                if (linearLayout2 == null) {
                    kotlin.jvm.internal.i.o("newImgSearchContainer");
                    throw null;
                }
                linearLayout2.setVisibility(8);
            }
            LinearLayout linearLayout3 = this.u;
            kotlin.jvm.internal.i.c(linearLayout3);
            ViewGroup.LayoutParams layoutParams2 = linearLayout3.getLayoutParams();
            kotlin.jvm.internal.i.d(layoutParams2, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            ((RelativeLayout.LayoutParams) layoutParams2).addRule(12);
            ArrayList arrayList = new ArrayList();
            String[] strArr = this.l;
            if (strArr != null) {
                if (strArr.length <= 1) {
                    MaterialPagerIndicator materialPagerIndicator = this.j;
                    kotlin.jvm.internal.i.c(materialPagerIndicator);
                    materialPagerIndicator.setVisibility(8);
                }
                String[] strArr2 = this.l;
                kotlin.jvm.internal.i.c(strArr2);
                for (String str : strArr2) {
                    kotlin.jvm.internal.i.f(str, "imgUrl");
                    c cVar = new c();
                    cVar.a = str;
                    arrayList.add(cVar);
                }
            }
            SkuPropertyBO serializable = arguments.getSerializable("skuPropertyBO");
            Serializable serializable2 = arguments.getSerializable("galaxySkuPropertyBO");
            SkuPropertyBO skuPropertyBO = serializable instanceof SkuPropertyBO ? serializable : null;
            GalaxySkuPropertyBO galaxySkuPropertyBO = serializable2 instanceof GalaxySkuPropertyBO ? (GalaxySkuPropertyBO) serializable2 : null;
            if ((galaxySkuPropertyBO != null ? galaxySkuPropertyBO.skuPropertyValues : null) != null && galaxySkuPropertyBO.skuPropertyValues.size() > 0) {
                int size = galaxySkuPropertyBO.skuPropertyValues.size();
                i = -1;
                for (int i2 = 0; i2 < size; i2++) {
                    GalaxyProductDetail.GalaxySkuPropertyValue galaxySkuPropertyValue = galaxySkuPropertyBO.skuPropertyValues.get(i2);
                    if (!TextUtils.isEmpty(galaxySkuPropertyValue != null ? galaxySkuPropertyValue.imageSummPath : null) && galaxySkuPropertyValue != null && galaxySkuPropertyValue.isValid) {
                        String str2 = galaxySkuPropertyValue.imagePath;
                        if (str2 == null) {
                            str2 = InitSecurityBridge.BLANK_STRING;
                        }
                        c cVar2 = new c();
                        cVar2.a = str2;
                        cVar2.c = galaxySkuPropertyValue;
                        arrayList.add(cVar2);
                        if (kotlin.jvm.internal.i.a(this.m, Boolean.TRUE) && galaxySkuPropertyBO.selectPropertyValueId == galaxySkuPropertyValue.getPropertyValueId()) {
                            i = i2;
                        }
                    }
                }
            } else if ((skuPropertyBO != null ? skuPropertyBO.skuPropertyValues : null) == null || skuPropertyBO.skuPropertyValues.size() <= 0) {
                i = -1;
            } else {
                int size2 = skuPropertyBO.skuPropertyValues.size();
                i = -1;
                for (int i3 = 0; i3 < size2; i3++) {
                    ProductDetail.SkuPropertyValue skuPropertyValue = (ProductDetail.SkuPropertyValue) skuPropertyBO.skuPropertyValues.get(i3);
                    if (!TextUtils.isEmpty(skuPropertyValue != null ? skuPropertyValue.skuPropertyImageSummPath : null) && skuPropertyValue != null && skuPropertyValue.isValid) {
                        String str3 = skuPropertyValue.skuPropertyImagePath;
                        kotlin.jvm.internal.i.e(str3, "spv.skuPropertyImagePath");
                        c cVar3 = new c();
                        cVar3.a = str3;
                        cVar3.b = skuPropertyValue;
                        arrayList.add(cVar3);
                        if (kotlin.jvm.internal.i.a(this.m, Boolean.TRUE) && skuPropertyBO.selectPropertyValueId == skuPropertyValue.getPropertyValueId()) {
                            i = i3;
                        }
                    }
                }
            }
            b bVar = this.s;
            if (bVar != null) {
                ((com.alibaba.felin.core.adapter.b) bVar).a.addAll(com.aliexpress.service.utils.a.p(getContext()) ? y.X(arrayList) : y.i0(arrayList));
            }
            L2().setAdapter(this.s);
            L2().addOnPageChangeListener(new d());
            boolean z2 = arguments.getBoolean("isSkuImageList");
            if (kotlin.jvm.internal.i.a(this.m, Boolean.TRUE) && !z2) {
                String[] strArr3 = this.l;
                this.k = i + (strArr3 != null ? strArr3.length : 0);
            } else if (arguments.getInt("position") != -1) {
                this.k = arguments.getInt("position");
            } else {
                String[] strArr4 = this.l;
                this.k = i + (strArr4 != null ? strArr4.length : 0);
            }
            if (com.aliexpress.service.utils.a.p(getContext())) {
                this.k = (arrayList.size() - this.k) - 1;
            }
            L2().setCurrentItem(this.k, true);
            MaterialPagerIndicator materialPagerIndicator2 = this.j;
            if (materialPagerIndicator2 != null) {
                materialPagerIndicator2.setViewPager(L2());
            }
            if (com.aliexpress.service.utils.a.p(getContext())) {
                TextView textView = this.t;
                if (textView == null) {
                    kotlin.jvm.internal.i.o("tv_indicate_text");
                    throw null;
                }
                StringBuilder sb = new StringBuilder();
                b bVar2 = this.s;
                sb.append((bVar2 != null ? ((com.alibaba.felin.core.adapter.b) bVar2).a.size() : 1) - this.k);
                sb.append('/');
                b bVar3 = this.s;
                sb.append(bVar3 != null ? Integer.valueOf(((com.alibaba.felin.core.adapter.b) bVar3).a.size()) : null);
                textView.setText(sb.toString());
            } else {
                TextView textView2 = this.t;
                if (textView2 == null) {
                    kotlin.jvm.internal.i.o("tv_indicate_text");
                    throw null;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.k + 1);
                sb2.append('/');
                b bVar4 = this.s;
                sb2.append(bVar4 != null ? Integer.valueOf(((com.alibaba.felin.core.adapter.b) bVar4).a.size()) : null);
                textView2.setText(sb2.toString());
            }
            View view = this.q;
            WeakHashMap weakHashMap = ViewCompat.a;
            view.setAlpha(1.0f);
            RelativeLayout relativeLayout2 = this.p;
            kotlin.jvm.internal.i.c(relativeLayout2);
            relativeLayout2.setVisibility(0);
            RelativeLayout relativeLayout3 = this.r;
            kotlin.jvm.internal.i.c(relativeLayout3);
            relativeLayout3.setVisibility(0);
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-963134464")) {
                iSurgeon6.surgeon$dispatch("-963134464", new Object[]{this});
            } else {
                new TranslateAnimation(1, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, 1, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, 1, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, 1, -1.0f);
                new TranslateAnimation(1, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, 1, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, 1, -1.0f, 1, CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                new TranslateAnimation(1, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, 1, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, 1, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, 1, 1.0f);
                new TranslateAnimation(1, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, 1, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, 1, 1.0f, 1, CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
            }
            ISurgeon iSurgeon7 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon7, "1176234357")) {
                iSurgeon7.surgeon$dispatch("1176234357", new Object[]{this});
            } else if (this.y) {
                try {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.putAll(getKvMap());
                    linkedHashMap.put("spm-cnt", "a1z65.productfullimg.0.0");
                    linkedHashMap.put("spm-url", "a1z65.detail.0.0");
                    linkedHashMap.put("pageId", this.i.b());
                    UTAnalytics.getInstance().getDefaultTracker().send(new UTOriginalCustomHitBuilder("Page_" + getPage(), 2001, "Page_Detail", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, linkedHashMap).build());
                    Result.constructor-impl(l.a);
                } catch (Throwable th2) {
                    Result.constructor-impl(g.a(th2));
                }
            }
        }
        return viewInflate;
    }

    public final void onHiddenChanged(boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-83686197")) {
            iSurgeon.surgeon$dispatch("-83686197", new Object[]{this, Boolean.valueOf(z2)});
        } else {
            if (z2) {
                return;
            }
            getSherlockActionBar().setTitle(2131891318);
        }
    }

    public final boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1824695650")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1824695650", new Object[]{this, menuItem})).booleanValue();
        }
        kotlin.jvm.internal.i.f(menuItem, "item");
        if (menuItem.getItemId() != 2131363780) {
            return super.onOptionsItemSelected(menuItem);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
        return true;
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-460069902")) {
            iSurgeon.surgeon$dispatch("-460069902", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        if (bundle != null) {
            finishActivity();
            return;
        }
        View view2 = getView();
        if (view2 != null) {
            view2.setFocusableInTouchMode(true);
        }
        View view3 = getView();
        if (view3 != null) {
            view3.requestFocus();
        }
        View view4 = getView();
        if (view4 != null) {
            view4.setOnKeyListener(new View.OnKeyListener() { // from class: o70.a
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view5, int i, KeyEvent keyEvent) {
                    return AISkuNewPicViewFragment.I2(this.a, view5, i, keyEvent);
                }
            });
        }
    }

    public AISkuNewPicViewFragment(@Nullable d0 d0Var, @Nullable JSONObject jSONObject) {
        ch0.b bVar = new ch0.b();
        bVar.b();
        this.i = bVar;
        this.w = f.b(AISkuNewPicViewFragment$mDelayDuplicateAction$2.INSTANCE);
        this.y = z.a.I0();
        this.a = jSONObject;
        this.b = d0Var;
    }
}
