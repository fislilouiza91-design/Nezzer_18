package com.aliexpress.module.smart.sku.ui.component.propview;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import aq0.a0;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.module.smart.sku.ui.component.propview.flat.GalaxyFlatStyleSkuItemAdapter$ImageViewHolder$bind$3;
import com.taobao.monitor.impl.processor.launcher.LauncherProcessor;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z21.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class GalaxySkuBadgeRenderer {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final GalaxySkuBadgeRenderer f38131a = new GalaxySkuBadgeRenderer();

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/module/smart/sku/ui/component/propview/GalaxySkuBadgeRenderer$SkuBadgeType;", "", "(Ljava/lang/String;I)V", "NONE", LauncherProcessor.HOT, "TOP_SALES", "module-smart-sku_release"}, k = 1, mv = {1, 4, 1})
    public enum SkuBadgeType {
        NONE,
        HOT,
        TOP_SALES
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final SkuBadgeType f38132a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f38133b;

        public a(SkuBadgeType type, String str, int i12) {
            str = (i12 & 4) != 0 ? null : str;
            i.f(type, "type");
            this.f38132a = type;
            this.f38133b = str;
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-970315465") ? (String) iSurgeon.surgeon$dispatch("-970315465", new Object[]{this}) : this.f38133b;
        }

        @NotNull
        public final SkuBadgeType b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "103803087") ? (SkuBadgeType) iSurgeon.surgeon$dispatch("103803087", new Object[]{this}) : this.f38132a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "601618328")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("601618328", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if (!i.a(this.f38132a, aVar.f38132a) || !i.a(this.f38133b, aVar.f38133b)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "112859983")) {
                return ((Integer) iSurgeon.surgeon$dispatch("112859983", new Object[]{this})).intValue();
            }
            SkuBadgeType skuBadgeType = this.f38132a;
            int iHashCode = (skuBadgeType != null ? skuBadgeType.hashCode() : 0) * 961;
            String str = this.f38133b;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1712992107")) {
                return (String) iSurgeon.surgeon$dispatch("-1712992107", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("SkuBadge(type=");
            sb2.append(this.f38132a);
            sb2.append(", text=null, imageUrl=");
            return a0.b(sb2, this.f38133b, ")");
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
    public final void a(RemoteImageView remoteImageView, int i12, int i13, int i14, int i15) {
        ViewGroup.LayoutParams layoutParams;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "960180874")) {
            iSurgeon.surgeon$dispatch("960180874", new Object[]{this, remoteImageView, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "722235083")) {
            iSurgeon2.surgeon$dispatch("722235083", new Object[]{this, remoteImageView, Integer.valueOf(i14), Integer.valueOf(i15)});
        } else {
            remoteImageView.setTranslationY(-i14);
            remoteImageView.setTranslationX(remoteImageView.getLayoutDirection() == 1 ? -i15 : i15);
        }
        ViewGroup.LayoutParams layoutParams2 = remoteImageView.getLayoutParams();
        if (layoutParams2 instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((FrameLayout.LayoutParams) layoutParams2);
            layoutParams3.width = i12;
            layoutParams3.height = i13;
            layoutParams3.gravity = 8388661;
            layoutParams3.topMargin = 0;
            layoutParams3.rightMargin = 0;
            layoutParams3.setMarginEnd(0);
            l lVar = l.f58020a;
            layoutParams = layoutParams3;
        } else if (layoutParams2 instanceof ConstraintLayout.LayoutParams) {
            ConstraintLayout.LayoutParams layoutParams4 = new ConstraintLayout.LayoutParams((ConstraintLayout.LayoutParams) layoutParams2);
            ((ViewGroup.MarginLayoutParams) layoutParams4).width = i12;
            ((ViewGroup.MarginLayoutParams) layoutParams4).height = i13;
            layoutParams4.f2007q = -1;
            layoutParams4.f2006p = -1;
            layoutParams4.f2008r = -1;
            layoutParams4.f1985d = -1;
            layoutParams4.f1987e = -1;
            layoutParams4.f1989f = -1;
            layoutParams4.f1997j = -1;
            layoutParams4.f1999k = -1;
            layoutParams4.f1995i = -1;
            layoutParams4.f2009s = 0;
            layoutParams4.f1993h = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams4).rightMargin = 0;
            layoutParams4.setMarginEnd(0);
            l lVar2 = l.f58020a;
            layoutParams = layoutParams4;
        } else if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams((ViewGroup.MarginLayoutParams) layoutParams2);
            marginLayoutParams.width = i12;
            marginLayoutParams.height = i13;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.rightMargin = 0;
            marginLayoutParams.setMarginEnd(0);
            l lVar3 = l.f58020a;
            layoutParams = marginLayoutParams;
        } else {
            layoutParams = new ViewGroup.LayoutParams(i12, i13);
        }
        remoteImageView.setLayoutParams(layoutParams);
    }

    public final int b(int i12, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1963817441") ? ((Integer) iSurgeon.surgeon$dispatch("-1963817441", new Object[]{this, view, Integer.valueOf(i12)})).intValue() : com.aliexpress.service.utils.a.a(view.getContext(), i12);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0084  */
    /* JADX WARN: Code duplicated, block: B:30:0x0091  */
    public final void c(@NotNull View itemView, @Nullable RemoteImageView remoteImageView, @NotNull GalaxySKUPropertyValue galaxySKUPropertyValue, @NotNull GalaxyFlatStyleSkuItemAdapter$ImageViewHolder$bind$3 galaxyFlatStyleSkuItemAdapter$ImageViewHolder$bind$3, boolean z12) {
        String hotImgUrl;
        a aVar;
        a aVar2;
        int iIntValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1541543702")) {
            iSurgeon.surgeon$dispatch("-1541543702", new Object[]{this, itemView, remoteImageView, galaxySKUPropertyValue, galaxyFlatStyleSkuItemAdapter$ImageViewHolder$bind$3, Boolean.valueOf(z12)});
            return;
        }
        i.f(itemView, "itemView");
        if (remoteImageView == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        Integer num = null;
        if (InstrumentAPI.support(iSurgeon2, "1646545385")) {
            aVar = (a) iSurgeon2.surgeon$dispatch("1646545385", new Object[]{this, galaxySKUPropertyValue, Boolean.TRUE, Boolean.valueOf(z12)});
        } else if (!galaxySKUPropertyValue.useImageType()) {
            aVar = new a(SkuBadgeType.NONE, null, 6);
        } else if (z12) {
            String topSalesCornerIcon = galaxySKUPropertyValue.getTopSalesCornerIcon();
            if (topSalesCornerIcon == null || w.E(topSalesCornerIcon)) {
                topSalesCornerIcon = null;
            }
            if (topSalesCornerIcon != null) {
                aVar2 = new a(SkuBadgeType.TOP_SALES, topSalesCornerIcon, 2);
            } else {
                hotImgUrl = galaxySKUPropertyValue.getHotImgUrl();
                if (hotImgUrl != null) {
                    hotImgUrl = null;
                } else {
                    hotImgUrl = null;
                }
                if (galaxySKUPropertyValue.getShowHot()) {
                }
                aVar = new a(SkuBadgeType.NONE, null, 6);
            }
            aVar = aVar2;
        } else {
            hotImgUrl = galaxySKUPropertyValue.getHotImgUrl();
            if (hotImgUrl != null || w.E(hotImgUrl)) {
                hotImgUrl = null;
            }
            if (galaxySKUPropertyValue.getShowHot() || hotImgUrl == null) {
                aVar = new a(SkuBadgeType.NONE, null, 6);
            } else {
                aVar2 = new a(SkuBadgeType.HOT, hotImgUrl, 2);
                aVar = aVar2;
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1432088102")) {
            iSurgeon3.surgeon$dispatch("1432088102", new Object[]{this, itemView, remoteImageView, aVar, galaxyFlatStyleSkuItemAdapter$ImageViewHolder$bind$3});
            return;
        }
        int i12 = b.f75072a[aVar.b().ordinal()];
        if (i12 != 1) {
            if (i12 != 2) {
                if (i12 != 3) {
                    return;
                }
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-96268688")) {
                    iSurgeon4.surgeon$dispatch("-96268688", new Object[]{this, remoteImageView});
                    return;
                } else {
                    remoteImageView.setVisibility(8);
                    return;
                }
            }
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-1301123675")) {
                iSurgeon5.surgeon$dispatch("-1301123675", new Object[]{this, remoteImageView, aVar, galaxyFlatStyleSkuItemAdapter$ImageViewHolder$bind$3});
                return;
            }
            int iB = b(16, remoteImageView);
            remoteImageView.setAdjustViewBounds(false);
            remoteImageView.setMaxHeight(iB);
            remoteImageView.setMaxWidth(iB);
            remoteImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            a(remoteImageView, iB, iB, b(6, remoteImageView), b(6, remoteImageView));
            galaxyFlatStyleSkuItemAdapter$ImageViewHolder$bind$3.invoke(remoteImageView);
            remoteImageView.load(aVar.a());
            remoteImageView.setVisibility(0);
            return;
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "155052393")) {
            iSurgeon6.surgeon$dispatch("155052393", new Object[]{this, itemView, remoteImageView, aVar});
            return;
        }
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "-1309945049")) {
            iSurgeon7.surgeon$dispatch("-1309945049", new Object[]{this, itemView});
        } else {
            View view = itemView;
            for (int i13 = 0; view != null && i13 < 8; i13++) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    viewGroup.setClipChildren(false);
                    viewGroup.setClipToPadding(false);
                }
                Object parent = view.getParent();
                if (!(parent instanceof View)) {
                    parent = null;
                }
                view = (View) parent;
            }
        }
        int iB2 = b(14, itemView);
        ISurgeon iSurgeon8 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon8, "-657435673")) {
            iIntValue = ((Integer) iSurgeon8.surgeon$dispatch("-657435673", new Object[]{this, itemView})).intValue();
        } else {
            int width = itemView.getWidth();
            Integer numValueOf = Integer.valueOf(width);
            if (width <= 0) {
                numValueOf = null;
            }
            ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
            if (layoutParams != null) {
                int i14 = layoutParams.width;
                Integer numValueOf2 = Integer.valueOf(i14);
                if (i14 > 0) {
                    num = numValueOf2;
                }
            }
            if (numValueOf == null) {
                numValueOf = num;
            }
            iIntValue = numValueOf != null ? numValueOf.intValue() : b(63, itemView);
        }
        int i15 = iIntValue;
        a(remoteImageView, -2, iB2, b(7, remoteImageView), b(6, remoteImageView));
        remoteImageView.setAdjustViewBounds(true);
        remoteImageView.setMaxHeight(iB2);
        remoteImageView.setMaxWidth(i15);
        remoteImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        remoteImageView.load(aVar.a());
        remoteImageView.bringToFront();
        remoteImageView.setElevation(b(2, itemView));
        remoteImageView.setVisibility(0);
    }
}
