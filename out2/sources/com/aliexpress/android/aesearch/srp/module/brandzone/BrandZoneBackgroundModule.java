package com.aliexpress.android.aesearch.srp.module.brandzone;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.solution.AncAppBarLayout;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;
import com.aliexpress.module.addon.anc.biz.components.recommend.ANCRecommendListPage;
import kotlin.jvm.internal.i;
import kotlin.ranges.h;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import te.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class BrandZoneBackgroundModule extends j00.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public FrameLayout f;

    @Nullable
    public ImageView g;

    @Nullable
    public ImageView h;

    @Nullable
    public AncAppBarLayout i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;

    @NotNull
    public final String c = "normalStoreChoice";

    @NotNull
    public final e d = new e(0);

    @NotNull
    public final l00.a e = new l00.a();
    public int o = -1;

    @NotNull
    public final a p = new a();

    public static final class a implements ANCContainerView.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // com.aliexpress.anc.core.container.ANCContainerView.b
        public final void p(@NotNull ViewGroup viewGroup, int i, int i2, int i3, int i4, int i5) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "179252329")) {
                iSurgeon.surgeon$dispatch("179252329", new Object[]{this, viewGroup, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)});
                return;
            }
            i.f(viewGroup, "view");
            BrandZoneBackgroundModule brandZoneBackgroundModule = BrandZoneBackgroundModule.this;
            brandZoneBackgroundModule.k = i4;
            BrandZoneBackgroundModule.t(brandZoneBackgroundModule);
        }
    }

    public static void p(ImageView imageView, BrandZoneBackgroundModule brandZoneBackgroundModule) {
        int i;
        int i2;
        int i3 = 0;
        int i4 = 2;
        int i5 = 3;
        int i6 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-384181447")) {
            iSurgeon.surgeon$dispatch("-384181447", new Object[]{imageView, brandZoneBackgroundModule});
            return;
        }
        i.f(imageView, "$src");
        i.f(brandZoneBackgroundModule, "this$0");
        Drawable drawable = imageView.getDrawable();
        BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
        Bitmap bitmap = bitmapDrawable != null ? bitmapDrawable.getBitmap() : null;
        if (bitmap == null) {
            return;
        }
        int width = bitmap.getWidth() / 4;
        if (width < 1) {
            width = 1;
        }
        int height = bitmap.getHeight() / 4;
        if (height < 1) {
            height = 1;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
        int i7 = 0;
        while (i7 < i4) {
            i.e(bitmapCreateScaledBitmap, "cur");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1995278520")) {
                Integer numValueOf = Integer.valueOf(i6);
                Object[] objArr = new Object[i5];
                objArr[i3] = brandZoneBackgroundModule;
                objArr[i6] = bitmapCreateScaledBitmap;
                objArr[i4] = numValueOf;
                bitmapCreateScaledBitmap = (Bitmap) iSurgeon2.surgeon$dispatch("-1995278520", objArr);
            } else {
                int width2 = bitmapCreateScaledBitmap.getWidth();
                int height2 = bitmapCreateScaledBitmap.getHeight();
                int i8 = width2 * height2;
                int[] iArr = new int[i8];
                bitmapCreateScaledBitmap.getPixels(iArr, 0, width2, 0, 0, width2, height2);
                int[] iArr2 = new int[i8];
                int i9 = 0;
                while (true) {
                    int i11 = AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR;
                    if (i9 >= height2) {
                        break;
                    }
                    int i12 = i9 * width2;
                    int i13 = -1;
                    int i14 = 0;
                    int i15 = 0;
                    int i16 = 0;
                    while (true) {
                        i2 = width2 - 1;
                        int i17 = iArr[h.b(i13, i3, i2) + i12];
                        i14 += (i17 >> 16) & CommonSearchBar.STROKE_ALPHA_OPAQUE;
                        i15 += (i17 >> 8) & CommonSearchBar.STROKE_ALPHA_OPAQUE;
                        i16 += i17 & CommonSearchBar.STROKE_ALPHA_OPAQUE;
                        if (i13 == i6) {
                            break;
                        } else {
                            i13 += i6;
                        }
                    }
                    int i18 = 0;
                    while (i18 < width2) {
                        iArr2[i12 + i18] = ((i14 / 3) << 16) | i11 | ((i15 / 3) << 8) | (i16 / 3);
                        int i19 = iArr[h.b(i18 - 1, i3, i2) + i12];
                        int i21 = i18 + 1;
                        int i22 = iArr[h.b(i18 + 2, i3, i2) + i12];
                        i14 += ((i22 >> 16) & CommonSearchBar.STROKE_ALPHA_OPAQUE) - ((i19 >> 16) & CommonSearchBar.STROKE_ALPHA_OPAQUE);
                        i15 = (((i22 >> 8) & CommonSearchBar.STROKE_ALPHA_OPAQUE) - ((i19 >> 8) & CommonSearchBar.STROKE_ALPHA_OPAQUE)) + i15;
                        i16 = ((i22 & CommonSearchBar.STROKE_ALPHA_OPAQUE) - (i19 & CommonSearchBar.STROKE_ALPHA_OPAQUE)) + i16;
                        i18 = i21;
                        i11 = AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR;
                    }
                    i9++;
                    i6 = 1;
                }
                int i23 = 0;
                while (i23 < width2) {
                    int i24 = -1;
                    int i25 = 0;
                    int i26 = 0;
                    int i27 = 0;
                    while (true) {
                        i = height2 - 1;
                        int i28 = iArr2[(h.b(i24, i3, i) * width2) + i23];
                        i25 += (i28 >> 16) & CommonSearchBar.STROKE_ALPHA_OPAQUE;
                        i26 += (i28 >> 8) & CommonSearchBar.STROKE_ALPHA_OPAQUE;
                        i27 += i28 & CommonSearchBar.STROKE_ALPHA_OPAQUE;
                        if (i24 == 1) {
                            break;
                        } else {
                            i24++;
                        }
                    }
                    int i29 = 0;
                    while (i29 < height2) {
                        iArr[(i29 * width2) + i23] = ((i25 / 3) << 16) | AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR | ((i26 / 3) << 8) | (i27 / 3);
                        int i31 = iArr2[(h.b(i29 - 1, i3, i) * width2) + i23];
                        int i32 = i29 + 1;
                        int i33 = iArr2[(h.b(i29 + 2, i3, i) * width2) + i23];
                        i25 += ((i33 >> 16) & CommonSearchBar.STROKE_ALPHA_OPAQUE) - ((i31 >> 16) & CommonSearchBar.STROKE_ALPHA_OPAQUE);
                        i26 += ((i33 >> 8) & CommonSearchBar.STROKE_ALPHA_OPAQUE) - ((i31 >> 8) & CommonSearchBar.STROKE_ALPHA_OPAQUE);
                        i27 += (i33 & CommonSearchBar.STROKE_ALPHA_OPAQUE) - (i31 & CommonSearchBar.STROKE_ALPHA_OPAQUE);
                        i29 = i32;
                        i3 = 0;
                    }
                    i23++;
                    i3 = 0;
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, width2, height2, Bitmap.Config.ARGB_8888);
                i.e(bitmapCreateBitmap, "createBitmap(pixels, w, … Bitmap.Config.ARGB_8888)");
                bitmapCreateScaledBitmap = bitmapCreateBitmap;
            }
            i7++;
            i3 = 0;
            i4 = 2;
            i5 = 3;
            i6 = 1;
        }
        ImageView imageView2 = brandZoneBackgroundModule.h;
        if (imageView2 != null) {
            imageView2.setImageBitmap(bitmapCreateScaledBitmap);
            Drawable drawable2 = imageView2.getDrawable();
            BitmapDrawable bitmapDrawable2 = drawable2 instanceof BitmapDrawable ? (BitmapDrawable) drawable2 : null;
            if (bitmapDrawable2 != null) {
                bitmapDrawable2.setFilterBitmap(true);
                bitmapDrawable2.getPaint().setAntiAlias(true);
            }
        }
    }

    public static void q(BrandZoneBackgroundModule brandZoneBackgroundModule, d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "161674818")) {
            iSurgeon.surgeon$dispatch("161674818", new Object[]{brandZoneBackgroundModule, dVar});
            return;
        }
        i.f(brandZoneBackgroundModule, "this$0");
        i.e(dVar, "state");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1410931012")) {
            iSurgeon2.surgeon$dispatch("1410931012", new Object[]{brandZoneBackgroundModule, dVar});
            return;
        }
        FrameLayout frameLayout = brandZoneBackgroundModule.f;
        if (frameLayout == null) {
            return;
        }
        if (!dVar.b()) {
            frameLayout.setVisibility(8);
            return;
        }
        frameLayout.setVisibility(0);
        frameLayout.setAlpha(1.0f);
        brandZoneBackgroundModule.j = 0;
        brandZoneBackgroundModule.k = 0;
        String strA = dVar.a();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1670369959")) {
            iSurgeon3.surgeon$dispatch("-1670369959", new Object[]{brandZoneBackgroundModule, strA});
            return;
        }
        ImageView imageView = brandZoneBackgroundModule.g;
        if (imageView == null) {
            return;
        }
        g.n().q(imageView, RequestParams.p().O0(strA).t0(new c(brandZoneBackgroundModule)));
    }

    public static void r(BrandZoneBackgroundModule brandZoneBackgroundModule, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1519094386")) {
            iSurgeon.surgeon$dispatch("-1519094386", new Object[]{brandZoneBackgroundModule, view, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8)});
            return;
        }
        i.f(brandZoneBackgroundModule, "this$0");
        if (view.getHeight() > 0) {
            brandZoneBackgroundModule.v(view);
        }
    }

    public static final void s(BrandZoneBackgroundModule brandZoneBackgroundModule) {
        brandZoneBackgroundModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1506456870")) {
            iSurgeon.surgeon$dispatch("1506456870", new Object[]{brandZoneBackgroundModule});
            return;
        }
        ImageView imageView = brandZoneBackgroundModule.g;
        if (imageView == null) {
            return;
        }
        imageView.post(new androidx.profileinstaller.h(imageView, brandZoneBackgroundModule, 4));
    }

    public static final void t(BrandZoneBackgroundModule brandZoneBackgroundModule) {
        brandZoneBackgroundModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-974467438")) {
            iSurgeon.surgeon$dispatch("-974467438", new Object[]{brandZoneBackgroundModule});
            return;
        }
        FrameLayout frameLayout = brandZoneBackgroundModule.f;
        if (frameLayout != null && frameLayout.getVisibility() == 0) {
            int i = brandZoneBackgroundModule.k;
            l00.a aVar = brandZoneBackgroundModule.e;
            frameLayout.setTranslationY(aVar.b(i));
            float fA = aVar.a(brandZoneBackgroundModule.k, brandZoneBackgroundModule.l);
            frameLayout.setAlpha(fA);
            brandZoneBackgroundModule.k(Float.valueOf(fA), "event_brandzone_bg_alpha");
        }
    }

    public static final void u(final BrandZoneBackgroundModule brandZoneBackgroundModule) {
        final int i = 0;
        brandZoneBackgroundModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1482113989")) {
            iSurgeon.surgeon$dispatch("1482113989", new Object[]{brandZoneBackgroundModule});
            return;
        }
        AncAppBarLayout ancAppBarLayout = brandZoneBackgroundModule.i;
        View childAt = null;
        View childAt2 = ancAppBarLayout != null ? ancAppBarLayout.getChildAt(1) : null;
        ViewGroup viewGroup = childAt2 instanceof ViewGroup ? (ViewGroup) childAt2 : null;
        int i2 = brandZoneBackgroundModule.o;
        if (i2 >= 0 && viewGroup != null) {
            childAt = viewGroup.getChildAt(i2);
        }
        if (childAt == null) {
            return;
        }
        if (childAt.getHeight() > 0) {
            brandZoneBackgroundModule.v(childAt);
        }
        childAt.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.aliexpress.android.aesearch.srp.module.brandzone.a
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i11) {
                switch (i) {
                    case 0:
                        BrandZoneBackgroundModule.r((BrandZoneBackgroundModule) brandZoneBackgroundModule, view, i3, i4, i5, i6, i7, i8, i9, i11);
                        break;
                    default:
                        ANCRecommendListPage.d((ANCRecommendListPage) brandZoneBackgroundModule, view, i3, i4, i5, i6, i7, i8, i9, i11);
                        break;
                }
            }
        });
    }

    @Override // j00.c
    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-848914487") ? (String) iSurgeon.surgeon$dispatch("-848914487", new Object[]{this}) : this.c;
    }

    @Override // j00.c
    public final void f(@NotNull j00.d dVar) {
        int dimensionPixelSize;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1772052733")) {
            iSurgeon.surgeon$dispatch("-1772052733", new Object[]{this, dVar});
            return;
        }
        this.f = (FrameLayout) dVar.d().findViewById(2131363473);
        this.g = (ImageView) dVar.d().findViewById(2131364133);
        this.h = (ImageView) dVar.d().findViewById(2131364134);
        float f = dVar.d().getResources().getDisplayMetrics().density;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1768493069")) {
            dimensionPixelSize = ((Integer) iSurgeon2.surgeon$dispatch("1768493069", new Object[]{this, dVar})).intValue();
        } else {
            Resources resources = dVar.d().getResources();
            int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
            dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
        }
        int i = (int) (48 * f);
        int i2 = (int) (200 * f);
        this.m = dimensionPixelSize;
        this.n = i;
        int iC = this.e.c(dimensionPixelSize, i, i2);
        this.l = i2;
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.getLayoutParams().height = iC;
            frameLayout.requestLayout();
        }
        this.d.N0().f(dVar.c(), new b(this, 0));
        o("event_list_scrolled_offset", new l<Integer, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.brandzone.BrandZoneBackgroundModule$onCreate$scrollCallback$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Integer) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable Integer num) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1797192624")) {
                    iSurgeon3.surgeon$dispatch("1797192624", new Object[]{this, num});
                    return;
                }
                this.this$0.j = num != null ? num.intValue() : 0;
                BrandZoneBackgroundModule.t(this.this$0);
            }
        });
        AncAppBarLayout ancAppBarLayout = (AncAppBarLayout) dVar.d().findViewById(2131362217);
        this.i = ancAppBarLayout;
        if (ancAppBarLayout != null) {
            ancAppBarLayout.addOffsetListener(this.p);
        }
        o("event_brandzone_slide_index", new l<Integer, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.brandzone.BrandZoneBackgroundModule$onCreate$slideIndexCallback$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Integer) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable Integer num) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "229838724")) {
                    iSurgeon3.surgeon$dispatch("229838724", new Object[]{this, num});
                } else {
                    this.this$0.o = num != null ? num.intValue() : -1;
                }
            }
        });
        n("event_first_render_complete", new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.brandzone.BrandZoneBackgroundModule$onCreate$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m515invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m515invoke() {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "312082687")) {
                    iSurgeon3.surgeon$dispatch("312082687", new Object[]{this});
                } else {
                    BrandZoneBackgroundModule.u(this.this$0);
                }
            }
        });
    }

    @Override // j00.c
    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2058860204")) {
            iSurgeon.surgeon$dispatch("2058860204", new Object[]{this});
            return;
        }
        AncAppBarLayout ancAppBarLayout = this.i;
        if (ancAppBarLayout != null) {
            ancAppBarLayout.removeOffsetListener(this.p);
        }
        this.i = null;
        this.f = null;
        this.g = null;
        this.h = null;
    }

    @Override // j00.c
    public final void m(@Nullable wx.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "510342346")) {
            iSurgeon.surgeon$dispatch("510342346", new Object[]{this, bVar});
            return;
        }
        k00.a aVar = bVar instanceof k00.a ? (k00.a) bVar : null;
        this.d.O0(aVar);
        boolean zD = this.e.d(aVar);
        k(Boolean.valueOf(zD), "event_brandzone_bg_state");
        k(Float.valueOf(zD ? 1.0f : CommonSearchBar.STYLE_ALPHA_TRANSPARENT), "event_brandzone_bg_alpha");
    }

    public final void v(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "59719954")) {
            iSurgeon.surgeon$dispatch("59719954", new Object[]{this, view});
            return;
        }
        FrameLayout frameLayout = this.f;
        if (frameLayout != null && this.j + this.k == 0) {
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            int[] iArr2 = new int[2];
            frameLayout.getLocationInWindow(iArr2);
            int height = (view.getHeight() + iArr[1]) - iArr2[1];
            int i = this.m + this.n;
            boolean z = height != frameLayout.getLayoutParams().height;
            if (height <= i || !z) {
                return;
            }
            frameLayout.getLayoutParams().height = height;
            frameLayout.requestLayout();
            this.l = height - i;
        }
    }
}
