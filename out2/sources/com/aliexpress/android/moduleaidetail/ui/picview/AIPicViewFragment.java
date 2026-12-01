package com.aliexpress.android.moduleaidetail.ui.picview;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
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
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.moduleaidetail.legacy.detail.data.GalaxySkuPropertyBO;
import com.aliexpress.android.moduleaidetail.legacy.detail.data.productdetail.GalaxyProductDetail;
import com.aliexpress.android.moduleaidetail.legacy.detail.data.sku.GalaxySKUInfo;
import com.aliexpress.android.moduleaidetail.ui.picview.AIPicViewFragment;
import com.aliexpress.android.moduleaidetail.ui.picview.view.ZoomImageView;
import com.aliexpress.android.moduleaidetail.ui.picview.view.ZoomImageViewPager;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.module.home.debug.k;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.module.product.service.pojo.ProductDetail;
import com.aliexpress.module.product.service.pojo.SkuPropertyBO;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.x;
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
import kotlin.f;
import kotlin.g;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002:\u0003\n\u000b\fB\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/picview/AIPicViewFragment;", "Lcom/aliexpress/framework/base/AEBasicFragment;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "Landroid/view/View;", "v", "Lkotlin/l;", "onClick", "(Landroid/view/View;)V", "a", "b", "c", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AIPicViewFragment extends AEBasicFragment implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a y = new a();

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
    public RelativeLayout h;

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
    public ZoomImageViewPager o;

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
    public final kotlin.e w;

    @Nullable
    public ObjectAnimator x;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final AIPicViewFragment a(int i, @Nullable String[] strArr, int i2, int i3, @Nullable GalaxySkuPropertyBO galaxySkuPropertyBO, @Nullable String str, @Nullable JSONObject jSONObject, @Nullable d0 d0Var, @Nullable String str2, boolean z, boolean z2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1169590211")) {
                return (AIPicViewFragment) iSurgeon.surgeon$dispatch("-1169590211", new Object[]{this, Integer.valueOf(i), strArr, Integer.valueOf(i2), Integer.valueOf(i3), null, galaxySkuPropertyBO, str, jSONObject, d0Var, str2, Boolean.valueOf(z), Boolean.valueOf(z2)});
            }
            AIPicViewFragment aIPicViewFragment = new AIPicViewFragment(d0Var, jSONObject);
            Bundle bundle = new Bundle();
            bundle.putInt("position", i);
            bundle.putStringArray("imgUrls", strArr);
            bundle.putInt("imageHeight", i2);
            bundle.putInt("imageWidth", i3);
            bundle.putString("scene", str);
            bundle.putSerializable("skuPropertyBO", null);
            bundle.putSerializable("galaxySkuPropertyBO", galaxySkuPropertyBO);
            bundle.putSerializable("isSku", Boolean.valueOf(z));
            bundle.putBoolean("isSkuImageList", z2);
            bundle.putString("skuPropertyName", str2);
            aIPicViewFragment.setArguments(bundle);
            return aIPicViewFragment;
        }
    }

    public final class b extends com.alibaba.felin.core.adapter.b<c> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final AIPicViewFragment c;

        @NotNull
        public final i<ZoomImageView> d;

        public b(@NotNull FragmentActivity fragmentActivity, AIPicViewFragment aIPicViewFragment) {
            super(fragmentActivity);
            this.c = aIPicViewFragment;
            this.d = new i<>();
        }

        public final void destroyItem(@NotNull ViewGroup viewGroup, int i, @NotNull Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "257684524")) {
                iSurgeon.surgeon$dispatch("257684524", new Object[]{this, viewGroup, Integer.valueOf(i), obj});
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
            String name;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1524739570")) {
                return iSurgeon.surgeon$dispatch("1524739570", new Object[]{this, viewGroup, Integer.valueOf(i)});
            }
            kotlin.jvm.internal.i.f(viewGroup, "container");
            View viewInflate = ((com.alibaba.felin.core.adapter.b) this).b.inflate(2131558684, viewGroup, false);
            kotlin.jvm.internal.i.d(viewInflate, "null cannot be cast to non-null type android.widget.FrameLayout");
            FrameLayout frameLayout = (FrameLayout) viewInflate;
            RemoteImageView remoteImageViewFindViewById = frameLayout.findViewById(2131364467);
            kotlin.jvm.internal.i.e(remoteImageViewFindViewById, "ivContainer.findViewById(R.id.iv_zoom_view)");
            RemoteImageView remoteImageView = (ZoomImageView) remoteImageViewFindViewById;
            TextView textView = (TextView) frameLayout.findViewById(2131367944);
            remoteImageView.uisizePixel(Math.min(wa0.c.a(), wa0.c.d()));
            qe.c cVarC = qe.c.c();
            ArrayList arrayList = ((com.alibaba.felin.core.adapter.b) this).a;
            Object obj = arrayList.get(i);
            kotlin.jvm.internal.i.c(obj);
            Drawable drawableB = cVarC.b(((c) obj).b());
            viewGroup.addView(frameLayout, 0);
            int iD = wa0.c.d();
            remoteImageView.overide(iD, iD);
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
                AIPicViewFragment aIPicViewFragment = AIPicViewFragment.this;
                if (galaxySkuPropertyValueA != null) {
                    textView.setVisibility(0);
                    String str2 = aIPicViewFragment.n;
                    if (str2 == null || str2.length() == 0) {
                        name = galaxySkuPropertyValueA.getName();
                    } else {
                        name = aIPicViewFragment.n + ':' + galaxySkuPropertyValueA.getName();
                    }
                    textView.setText(name);
                } else {
                    ProductDetail.SkuPropertyValue skuPropertyValueC = cVar.c();
                    if (skuPropertyValueC != null) {
                        textView.setVisibility(0);
                        String str3 = aIPicViewFragment.n;
                        if (str3 == null || str3.length() == 0) {
                            str = skuPropertyValueC.propertyValueName;
                        } else {
                            str = aIPicViewFragment.n + ':' + skuPropertyValueC.propertyValueName;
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
            if (InstrumentAPI.support(iSurgeon, "-254782111")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-254782111", new Object[]{this, view, obj})).booleanValue();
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
            return InstrumentAPI.support(iSurgeon, "-977873305") ? (GalaxyProductDetail.GalaxySkuPropertyValue) iSurgeon.surgeon$dispatch("-977873305", new Object[]{this}) : this.c;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-101872251") ? (String) iSurgeon.surgeon$dispatch("-101872251", new Object[]{this}) : this.a;
        }

        @Nullable
        public final ProductDetail.SkuPropertyValue c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1041829317") ? (ProductDetail.SkuPropertyValue) iSurgeon.surgeon$dispatch("-1041829317", new Object[]{this}) : this.b;
        }
    }

    public static final class d implements Animator.AnimatorListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(@Nullable Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1180192320")) {
                iSurgeon.surgeon$dispatch("1180192320", new Object[]{this, animator});
            } else {
                AIPicViewFragment.this.J2();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(@Nullable Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1508742383")) {
                iSurgeon.surgeon$dispatch("1508742383", new Object[]{this, animator});
            } else {
                AIPicViewFragment.this.J2();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(@Nullable Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-801199361")) {
                iSurgeon.surgeon$dispatch("-801199361", new Object[]{this, animator});
            } else {
                AIPicViewFragment.this.J2();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(@Nullable Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1053049480")) {
                iSurgeon.surgeon$dispatch("1053049480", new Object[]{this, animator});
            }
        }
    }

    public static final class e implements ViewPager.h {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public e() {
        }

        public final void onPageScrollStateChanged(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1380717493")) {
                iSurgeon.surgeon$dispatch("1380717493", new Object[]{this, Integer.valueOf(i)});
            }
        }

        public final void onPageScrolled(int i, float f, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "410527060")) {
                iSurgeon.surgeon$dispatch("410527060", new Object[]{this, Integer.valueOf(i), Float.valueOf(f), Integer.valueOf(i2)});
            }
        }

        public final void onPageSelected(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1407852864")) {
                iSurgeon.surgeon$dispatch("1407852864", new Object[]{this, Integer.valueOf(i)});
                return;
            }
            try {
                x0 it = y0.a(AIPicViewFragment.this.L2()).iterator();
                while (true) {
                    x0 x0Var = it;
                    if (!x0Var.hasNext()) {
                        Result.constructor-impl(l.a);
                        return;
                    }
                    ZoomImageView zoomImageView = (ZoomImageView) ((View) x0Var.next()).findViewById(2131364467);
                    if (zoomImageView != null) {
                        zoomImageView.resetZoom();
                        zoomImageView.setMinZoom(-1.0f);
                    }
                }
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
    }

    public AIPicViewFragment() {
        ch0.b bVar = new ch0.b();
        bVar.b();
        this.i = bVar;
        this.w = f.b(AIPicViewFragment$mDelayDuplicateAction$2.INSTANCE);
        this.a = null;
        this.b = null;
    }

    public static void E2(AIPicViewFragment aIPicViewFragment, JSONObject jSONObject) {
        l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1093488575")) {
            iSurgeon.surgeon$dispatch("-1093488575", new Object[]{aIPicViewFragment, jSONObject});
            return;
        }
        try {
            FragmentActivity activity = aIPicViewFragment.getActivity();
            if (activity != null) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("selectSkuPriceCo");
                if (jSONObject2 == null) {
                    jSONObject2 = jSONObject.getJSONObject("selectSKUPriceInfo");
                }
                com.aliexpress.android.moduleaidetail.ui.toolbar.f.b(com.aliexpress.android.moduleaidetail.ui.toolbar.f.a, activity, jSONObject, jSONObject2, null, null, 24);
                lVar = l.a;
            } else {
                lVar = null;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public static void F2(AIPicViewFragment aIPicViewFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "557686387")) {
            iSurgeon.surgeon$dispatch("557686387", new Object[]{aIPicViewFragment, view});
        } else {
            aIPicViewFragment.K2();
        }
    }

    public static boolean G2(AIPicViewFragment aIPicViewFragment, View view, int i, KeyEvent keyEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-359590565")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-359590565", new Object[]{aIPicViewFragment, view, Integer.valueOf(i), keyEvent})).booleanValue();
        }
        if (i != 4) {
            return false;
        }
        aIPicViewFragment.K2();
        return true;
    }

    public static void H2(AIPicViewFragment aIPicViewFragment, View view) {
        String str;
        String strB;
        JSONObject jSONObject;
        GalaxySKUInfo galaxySKUInfo;
        Long skuId;
        c cVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-412604620")) {
            iSurgeon.surgeon$dispatch("-412604620", new Object[]{aIPicViewFragment, view});
            return;
        }
        if (System.currentTimeMillis() - aIPicViewFragment.v < 500) {
            return;
        }
        aIPicViewFragment.v = System.currentTimeMillis();
        String str2 = InitSecurityBridge.BLANK_STRING;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2106789564")) {
            str = (String) iSurgeon2.surgeon$dispatch("-2106789564", new Object[]{aIPicViewFragment});
        } else {
            try {
                b bVar = aIPicViewFragment.s;
                if (bVar == null || (cVar = (c) ((com.alibaba.felin.core.adapter.b) bVar).a.get(aIPicViewFragment.k)) == null || (strB = cVar.b()) == null) {
                    strB = InitSecurityBridge.BLANK_STRING;
                }
                if (x.f(strB)) {
                    Bundle bundle = new Bundle();
                    bundle.putString("image", strB);
                    bundle.putString("cf", "detail_bigimg");
                    bundle.putString("osf", "detail_bigimg");
                    bundle.putString("subScenario", "itemImage");
                    bundle.putString("isSimilarPage", "true");
                    d0 d0Var = aIPicViewFragment.b;
                    String string = null;
                    bundle.putString("skuId", (d0Var == null || (galaxySKUInfo = (GalaxySKUInfo) d0Var.d()) == null || (skuId = galaxySKUInfo.getSkuId()) == null) ? null : skuId.toString());
                    JSONObject jSONObject2 = aIPicViewFragment.a;
                    if (jSONObject2 != null && (jSONObject = jSONObject2.getJSONObject("itemInfo")) != null) {
                        string = jSONObject.getString("itemId");
                    }
                    bundle.putString("productId", string);
                    try {
                        Nav.d(aIPicViewFragment.getContext()).C(bundle).z("https://m.aliexpress.com/imagesearch/similarpop.html");
                        str2 = strB;
                    } catch (Throwable th) {
                        th = th;
                        str2 = strB;
                        Result.constructor-impl(g.a(th));
                    }
                }
                Result.constructor-impl(l.a);
            } catch (Throwable th2) {
                th = th2;
            }
            str = str2;
            HashMap map = new HashMap(4);
            map.put("photoUrl", str);
            ke.i.F(aIPicViewFragment.getPage(), "PhotoSearchClk", map);
        }
        HashMap map2 = new HashMap(4);
        map2.put("photoUrl", str);
        ke.i.F(aIPicViewFragment.getPage(), "PhotoSearchClk", map2);
        ke.i.E(aIPicViewFragment.getPage(), "BDG_picturesearch_click", "a1z65.detail.picturesearch.0", map2);
    }

    public static void I2(AIPicViewFragment aIPicViewFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1382895627")) {
            iSurgeon.surgeon$dispatch("-1382895627", new Object[]{aIPicViewFragment, view});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "1380987093");
        JSONObject jSONObject = aIPicViewFragment.a;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("1380987093", new Object[]{aIPicViewFragment, jSONObject});
            return;
        }
        ke.i.F("Detail", "Share", (Map) null);
        if (jSONObject != null) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            (InstrumentAPI.support(iSurgeon3, "628033334") ? (h) iSurgeon3.surgeon$dispatch("628033334", new Object[]{aIPicViewFragment}) : (h) aIPicViewFragment.w.getValue()).a(new com.aliexpress.android.aesearch.common.searchbar.repo.l(aIPicViewFragment, jSONObject));
        }
    }

    public final void J2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "459814801")) {
            iSurgeon.surgeon$dispatch("459814801", new Object[]{this});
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
        if (InstrumentAPI.support(iSurgeon, "1038388724")) {
            iSurgeon.surgeon$dispatch("1038388724", new Object[]{this});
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
                objectAnimatorOfFloat.addListener(new d());
                this.x = objectAnimatorOfFloat;
            }
            ObjectAnimator objectAnimator2 = this.x;
            if (objectAnimator2 != null) {
                objectAnimator2.start();
            }
        }
    }

    @NotNull
    public final ZoomImageViewPager L2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1618836414")) {
            return (ZoomImageViewPager) iSurgeon.surgeon$dispatch("-1618836414", new Object[]{this});
        }
        ZoomImageViewPager zoomImageViewPager = this.o;
        if (zoomImageViewPager != null) {
            return zoomImageViewPager;
        }
        kotlin.jvm.internal.i.o("viewPager");
        throw null;
    }

    public final boolean M2(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-461701129")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-461701129", new Object[]{this, cVar})).booleanValue();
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
        return InstrumentAPI.support(iSurgeon, "-2099014702") ? (String) iSurgeon.surgeon$dispatch("-2099014702", new Object[]{this}) : "AIPicViewFragment";
    }

    @NotNull
    public final Map<String, String> getKvMap() {
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "628374693")) {
            return (Map) iSurgeon.surgeon$dispatch("628374693", new Object[]{this});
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
        return InstrumentAPI.support(iSurgeon, "-540768410") ? (String) iSurgeon.surgeon$dispatch("-540768410", new Object[]{this}) : "ProductFullImg";
    }

    public final boolean needSpmTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "807037374")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("807037374", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1591488686")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1591488686", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void onActivityCreated(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "496479951")) {
            iSurgeon.surgeon$dispatch("496479951", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "47286894")) {
            iSurgeon2.surgeon$dispatch("47286894", new Object[]{this});
            return;
        }
        MaterialPagerIndicator materialPagerIndicator = this.j;
        kotlin.jvm.internal.i.c(materialPagerIndicator);
        materialPagerIndicator.setOnPageChangeListener(new l60.b(this));
        RelativeLayout relativeLayout = this.d;
        kotlin.jvm.internal.i.c(relativeLayout);
        relativeLayout.setOnClickListener(new com.aliexpress.android.moduleaidetail.ui.description.e(this, 4));
        RelativeLayout relativeLayout2 = this.e;
        kotlin.jvm.internal.i.c(relativeLayout2);
        relativeLayout2.setOnClickListener(new k(this, 2));
        RelativeLayout relativeLayout3 = this.h;
        if (relativeLayout3 != null) {
            relativeLayout3.setOnClickListener(new com.aliexpress.android.placeorder.ui.floors.semitotal.b(this, 4));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-206651652")) {
            iSurgeon.surgeon$dispatch("-206651652", new Object[]{this, v});
            return;
        }
        kotlin.jvm.internal.i.f(v, "v");
        if (isAlive()) {
            K2();
        }
    }

    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1188475420")) {
            iSurgeon.surgeon$dispatch("-1188475420", new Object[]{this, bundle});
        } else {
            super.onCreate(bundle);
            setHasOptionsMenu(true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:130:0x0349  */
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
        View view;
        l lVar;
        int i;
        int length;
        int i2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1275669280")) {
            return (View) iSurgeon.surgeon$dispatch("1275669280", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        super/*androidx.fragment.app.Fragment*/.onCreateView(layoutInflater, viewGroup, bundle);
        if (viewGroup != null) {
            viewGroup.setOnClickListener(null);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1944243195")) {
            view = (View) iSurgeon2.surgeon$dispatch("1944243195", new Object[]{this, layoutInflater});
        } else {
            try {
                viewInflate = layoutInflater.inflate(2131558687, (ViewGroup) null);
                kotlin.jvm.internal.i.e(viewInflate, "{\n            inflater.i…fragment, null)\n        }");
            } catch (Throwable unused) {
                BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
                kotlin.jvm.internal.i.d(baseInitApplication, "null cannot be cast to non-null type android.app.Application");
                baseInitApplication.onLowMemory();
                try {
                    Thread.sleep(200L);
                    Result.constructor-impl(l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                }
                viewInflate = layoutInflater.inflate(2131558687, (ViewGroup) null);
                kotlin.jvm.internal.i.e(viewInflate, "{\n            (Applicati…fragment, null)\n        }");
            }
            view = viewInflate;
            this.c = view;
            this.d = (RelativeLayout) view.findViewById(2131365923);
            this.e = (RelativeLayout) view.findViewById(2131365964);
            View viewFindViewById = view.findViewById(2131364274);
            kotlin.jvm.internal.i.e(viewFindViewById, "v.findViewById(R.id.iv_image_search_icon)");
            this.f = (ImageView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(2131363910);
            kotlin.jvm.internal.i.e(viewFindViewById2, "v.findViewById(R.id.image_search_container)");
            this.g = (LinearLayout) viewFindViewById2;
            RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(2131365907);
            this.p = relativeLayout;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1231151755")) {
                iSurgeon3.surgeon$dispatch("1231151755", new Object[]{this, relativeLayout});
            } else if (relativeLayout != null) {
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
                } catch (Throwable th2) {
                    Result.constructor-impl(g.a(th2));
                }
            }
            this.u = (LinearLayout) view.findViewById(2131364717);
            Object objFindViewById = view.findViewById(2131368533);
            kotlin.jvm.internal.i.e(objFindViewById, "v.findViewById(R.id.vp_imgs)");
            ZoomImageViewPager zoomImageViewPager = (ZoomImageViewPager) objFindViewById;
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-711862178")) {
                iSurgeon4.surgeon$dispatch("-711862178", new Object[]{this, zoomImageViewPager});
            } else {
                this.o = zoomImageViewPager;
            }
            this.j = view.findViewById(2131363005);
            this.q = view.findViewById(2131362291);
            this.r = (RelativeLayout) view.findViewById(2131366094);
            View viewFindViewById3 = view.findViewById(2131367488);
            kotlin.jvm.internal.i.e(viewFindViewById3, "v.findViewById(R.id.tv_indicate_text)");
            this.t = (TextView) viewFindViewById3;
            this.h = (RelativeLayout) view.findViewById(2131366064);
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
            LinearLayout linearLayout2 = this.u;
            kotlin.jvm.internal.i.c(linearLayout2);
            ViewGroup.LayoutParams layoutParams2 = linearLayout2.getLayoutParams();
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
                for (int i3 = 0; i3 < size; i3++) {
                    GalaxyProductDetail.GalaxySkuPropertyValue galaxySkuPropertyValue = galaxySkuPropertyBO.skuPropertyValues.get(i3);
                    if (!TextUtils.isEmpty(galaxySkuPropertyValue != null ? galaxySkuPropertyValue.getImageSummPath() : null) && galaxySkuPropertyValue != null && galaxySkuPropertyValue.isValid()) {
                        String imagePath = galaxySkuPropertyValue.getImagePath();
                        if (imagePath == null) {
                            imagePath = InitSecurityBridge.BLANK_STRING;
                        }
                        c cVar2 = new c();
                        cVar2.a = imagePath;
                        cVar2.c = galaxySkuPropertyValue;
                        arrayList.add(cVar2);
                        if (kotlin.jvm.internal.i.a(this.m, Boolean.TRUE) && galaxySkuPropertyBO.selectPropertyValueId == galaxySkuPropertyValue.getPropertyValueId()) {
                            i = i3;
                        }
                    }
                }
            } else if ((skuPropertyBO != null ? skuPropertyBO.skuPropertyValues : null) == null || skuPropertyBO.skuPropertyValues.size() <= 0) {
                i = -1;
            } else {
                int size2 = skuPropertyBO.skuPropertyValues.size();
                i = -1;
                for (int i4 = 0; i4 < size2; i4++) {
                    ProductDetail.SkuPropertyValue skuPropertyValue = (ProductDetail.SkuPropertyValue) skuPropertyBO.skuPropertyValues.get(i4);
                    if (!TextUtils.isEmpty(skuPropertyValue != null ? skuPropertyValue.skuPropertyImageSummPath : null) && skuPropertyValue != null && skuPropertyValue.isValid) {
                        String str2 = skuPropertyValue.skuPropertyImagePath;
                        kotlin.jvm.internal.i.e(str2, "spv.skuPropertyImagePath");
                        c cVar3 = new c();
                        cVar3.a = str2;
                        cVar3.b = skuPropertyValue;
                        arrayList.add(cVar3);
                        if (kotlin.jvm.internal.i.a(this.m, Boolean.TRUE) && skuPropertyBO.selectPropertyValueId == skuPropertyValue.getPropertyValueId()) {
                            i = i4;
                        }
                    }
                }
            }
            b bVar = this.s;
            if (bVar != null) {
                ((com.alibaba.felin.core.adapter.b) bVar).a.addAll(com.aliexpress.service.utils.a.p(getContext()) ? y.X(arrayList) : y.i0(arrayList));
            }
            L2().setAdapter(this.s);
            L2().addOnPageChangeListener(new e());
            boolean z = arguments.getBoolean("isSkuImageList");
            if (kotlin.jvm.internal.i.a(this.m, Boolean.TRUE) && !z) {
                String[] strArr3 = this.l;
                if (strArr3 != null) {
                    length = strArr3.length;
                } else {
                    length = 0;
                }
                i2 = i + length;
            } else if (arguments.getInt("position") != -1) {
                i2 = arguments.getInt("position");
            } else {
                String[] strArr4 = this.l;
                if (strArr4 != null) {
                    length = strArr4.length;
                } else {
                    length = 0;
                }
                i2 = i + length;
            }
            this.k = i2;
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
                    kotlin.jvm.internal.i.o("tvIndicateText");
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
                    kotlin.jvm.internal.i.o("tvIndicateText");
                    throw null;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.k + 1);
                sb2.append('/');
                b bVar4 = this.s;
                sb2.append(bVar4 != null ? Integer.valueOf(((com.alibaba.felin.core.adapter.b) bVar4).a.size()) : null);
                textView2.setText(sb2.toString());
            }
            View view2 = this.q;
            WeakHashMap weakHashMap = ViewCompat.a;
            view2.setAlpha(1.0f);
            RelativeLayout relativeLayout2 = this.p;
            kotlin.jvm.internal.i.c(relativeLayout2);
            relativeLayout2.setVisibility(0);
            RelativeLayout relativeLayout3 = this.r;
            kotlin.jvm.internal.i.c(relativeLayout3);
            relativeLayout3.setVisibility(0);
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-2059839094")) {
                iSurgeon5.surgeon$dispatch("-2059839094", new Object[]{this});
            } else {
                try {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.putAll(getKvMap());
                    linkedHashMap.put("spm-cnt", "a1z65.productfullimg.0.0");
                    linkedHashMap.put("spm-url", "a1z65.detail.0.0");
                    linkedHashMap.put("pageId", this.i.b());
                    UTAnalytics.getInstance().getDefaultTracker().send(new UTOriginalCustomHitBuilder("Page_" + getPage(), 2001, "Page_Detail", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, linkedHashMap).build());
                    Result.constructor-impl(l.a);
                } catch (Throwable th3) {
                    Result.constructor-impl(g.a(th3));
                }
            }
        }
        return view;
    }

    public final void onHiddenChanged(boolean z) {
        l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-393950304")) {
            iSurgeon.surgeon$dispatch("-393950304", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (z) {
            return;
        }
        try {
            ActionBar sherlockActionBar = getSherlockActionBar();
            if (sherlockActionBar != null) {
                sherlockActionBar.setTitle(2131891318);
                lVar = l.a;
            } else {
                lVar = null;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-471642883")) {
            iSurgeon.surgeon$dispatch("-471642883", new Object[]{this, view, bundle});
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
            view4.setOnKeyListener(new View.OnKeyListener() { // from class: l60.a
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view5, int i, KeyEvent keyEvent) {
                    return AIPicViewFragment.G2(this.a, view5, i, keyEvent);
                }
            });
        }
    }

    public AIPicViewFragment(@Nullable d0 d0Var, @Nullable JSONObject jSONObject) {
        ch0.b bVar = new ch0.b();
        bVar.b();
        this.i = bVar;
        this.w = f.b(AIPicViewFragment$mDelayDuplicateAction$2.INSTANCE);
        this.a = jSONObject;
        this.b = d0Var;
    }
}
