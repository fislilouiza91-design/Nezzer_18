package com.aliexpress.android.moduleaisku.ui.component.propview;

import aa0.z0;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.android.moduleaisku.ui.component.propview.flat.AISkuFlatStyleSkuItemAdapter$ImageViewHolder$bind$3;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AISkuSkuBadgeRenderer {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final AISkuSkuBadgeRenderer a = new AISkuSkuBadgeRenderer();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/component/propview/AISkuSkuBadgeRenderer$SkuBadgeType;", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;I)V", "NONE", "HOT", "TOP_SALES", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum SkuBadgeType {
        NONE,
        HOT,
        TOP_SALES
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final SkuBadgeType a;

        @Nullable
        public final String b;

        public a(SkuBadgeType skuBadgeType, String str, int i) {
            str = (i & 4) != 0 ? null : str;
            i.f(skuBadgeType, "type");
            this.a = skuBadgeType;
            this.b = str;
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2050734230") ? (String) iSurgeon.surgeon$dispatch("-2050734230", new Object[]{this}) : this.b;
        }

        @NotNull
        public final SkuBadgeType b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1276069132") ? (SkuBadgeType) iSurgeon.surgeon$dispatch("1276069132", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1389045579")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1389045579", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if (this.a == aVar.a && i.a(this.b, aVar.b)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-512945918")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-512945918", new Object[]{this})).intValue();
            }
            int iHashCode = this.a.hashCode() * 961;
            String str = this.b;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1222416194")) {
                return (String) iSurgeon.surgeon$dispatch("1222416194", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("SkuBadge(type=");
            sb.append(this.a);
            sb.append(", text=null, imageUrl=");
            return z0.b(sb, this.b, ')');
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SkuBadgeType.values().length];
            iArr[SkuBadgeType.TOP_SALES.ordinal()] = 1;
            iArr[SkuBadgeType.HOT.ordinal()] = 2;
            iArr[SkuBadgeType.NONE.ordinal()] = 3;
            a = iArr;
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
    public final void a(RemoteImageView remoteImageView, int i, int i2, int i3, int i4) {
        ConstraintLayout.LayoutParams layoutParams;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2059833341")) {
            iSurgeon.surgeon$dispatch("2059833341", new Object[]{this, remoteImageView, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1541654408")) {
            iSurgeon2.surgeon$dispatch("-1541654408", new Object[]{this, remoteImageView, Integer.valueOf(i3), Integer.valueOf(i4)});
        } else {
            remoteImageView.setTranslationY(-i3);
            remoteImageView.setTranslationX(remoteImageView.getLayoutDirection() == 1 ? -i4 : i4);
        }
        ViewGroup.LayoutParams layoutParams2 = remoteImageView.getLayoutParams();
        if (layoutParams2 instanceof FrameLayout.LayoutParams) {
            layoutParams = new FrameLayout.LayoutParams((FrameLayout.LayoutParams) layoutParams2);
            ((FrameLayout.LayoutParams) layoutParams).width = i;
            ((FrameLayout.LayoutParams) layoutParams).height = i2;
            ((FrameLayout.LayoutParams) layoutParams).gravity = 8388661;
            ((FrameLayout.LayoutParams) layoutParams).topMargin = 0;
            ((FrameLayout.LayoutParams) layoutParams).rightMargin = 0;
            layoutParams.setMarginEnd(0);
        } else if (layoutParams2 instanceof ConstraintLayout.LayoutParams) {
            layoutParams = new ConstraintLayout.LayoutParams((ConstraintLayout.LayoutParams) layoutParams2);
            ((ViewGroup.MarginLayoutParams) layoutParams).width = i;
            ((ViewGroup.MarginLayoutParams) layoutParams).height = i2;
            layoutParams.q = -1;
            layoutParams.p = -1;
            layoutParams.r = -1;
            layoutParams.d = -1;
            layoutParams.e = -1;
            layoutParams.f = -1;
            layoutParams.j = -1;
            layoutParams.k = -1;
            layoutParams.i = -1;
            layoutParams.s = 0;
            layoutParams.h = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = 0;
            layoutParams.setMarginEnd(0);
        } else if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
            layoutParams = new ViewGroup.MarginLayoutParams((ViewGroup.MarginLayoutParams) layoutParams2);
            ((ViewGroup.MarginLayoutParams) layoutParams).width = i;
            ((ViewGroup.MarginLayoutParams) layoutParams).height = i2;
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = 0;
            layoutParams.setMarginEnd(0);
        } else {
            layoutParams = new ViewGroup.LayoutParams(i, i2);
        }
        remoteImageView.setLayoutParams(layoutParams);
    }

    public final int b(int i, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-733730740") ? ((Integer) iSurgeon.surgeon$dispatch("-733730740", new Object[]{this, view, Integer.valueOf(i)})).intValue() : com.aliexpress.service.utils.a.a(view.getContext(), i);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0084  */
    /* JADX WARN: Code duplicated, block: B:30:0x0091  */
    public final void c(@NotNull View view, @Nullable RemoteImageView remoteImageView, @NotNull GalaxySKUPropertyValue galaxySKUPropertyValue, @NotNull AISkuFlatStyleSkuItemAdapter$ImageViewHolder$bind$3 aISkuFlatStyleSkuItemAdapter$ImageViewHolder$bind$3, boolean z) {
        String hotImgUrl;
        a aVar;
        a aVar2;
        int iIntValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "970576058")) {
            iSurgeon.surgeon$dispatch("970576058", new Object[]{this, view, remoteImageView, galaxySKUPropertyValue, aISkuFlatStyleSkuItemAdapter$ImageViewHolder$bind$3, Boolean.valueOf(z)});
            return;
        }
        i.f(view, "itemView");
        if (remoteImageView == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        Integer num = null;
        if (InstrumentAPI.support(iSurgeon2, "1928001257")) {
            aVar = (a) iSurgeon2.surgeon$dispatch("1928001257", new Object[]{this, galaxySKUPropertyValue, Boolean.TRUE, Boolean.valueOf(z)});
        } else if (!galaxySKUPropertyValue.useImageType()) {
            aVar = new a(SkuBadgeType.NONE, null, 6);
        } else if (z) {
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
        if (InstrumentAPI.support(iSurgeon3, "238471331")) {
            iSurgeon3.surgeon$dispatch("238471331", new Object[]{this, view, remoteImageView, aVar, aISkuFlatStyleSkuItemAdapter$ImageViewHolder$bind$3});
            return;
        }
        int i = b.a[aVar.b().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return;
                }
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-1024808867")) {
                    iSurgeon4.surgeon$dispatch("-1024808867", new Object[]{this, remoteImageView});
                    return;
                } else {
                    remoteImageView.setVisibility(8);
                    return;
                }
            }
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "850484834")) {
                iSurgeon5.surgeon$dispatch("850484834", new Object[]{this, remoteImageView, aVar, aISkuFlatStyleSkuItemAdapter$ImageViewHolder$bind$3});
                return;
            }
            int iB = b(16, remoteImageView);
            remoteImageView.setAdjustViewBounds(false);
            remoteImageView.setMaxHeight(iB);
            remoteImageView.setMaxWidth(iB);
            remoteImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            a(remoteImageView, iB, iB, b(6, remoteImageView), b(6, remoteImageView));
            aISkuFlatStyleSkuItemAdapter$ImageViewHolder$bind$3.invoke(remoteImageView);
            remoteImageView.load(aVar.a());
            remoteImageView.setVisibility(0);
            return;
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "-477602650")) {
            iSurgeon6.surgeon$dispatch("-477602650", new Object[]{this, view, remoteImageView, aVar});
            return;
        }
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "1904603482")) {
            iSurgeon7.surgeon$dispatch("1904603482", new Object[]{this, view});
        } else {
            View view2 = view;
            for (int i2 = 0; view2 != null && i2 < 8; i2++) {
                if (view2 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    viewGroup.setClipChildren(false);
                    viewGroup.setClipToPadding(false);
                }
                Object parent = view2.getParent();
                view2 = parent instanceof View ? (View) parent : null;
            }
        }
        int iB2 = b(14, view);
        ISurgeon iSurgeon8 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon8, "1373642132")) {
            iIntValue = ((Integer) iSurgeon8.surgeon$dispatch("1373642132", new Object[]{this, view})).intValue();
        } else {
            int width = view.getWidth();
            Integer numValueOf = Integer.valueOf(width);
            if (width <= 0) {
                numValueOf = null;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                int i3 = layoutParams.width;
                Integer numValueOf2 = Integer.valueOf(i3);
                if (i3 > 0) {
                    num = numValueOf2;
                }
            }
            iIntValue = numValueOf != null ? numValueOf.intValue() : num != null ? num.intValue() : b(63, view);
        }
        int i4 = iIntValue;
        a(remoteImageView, -2, iB2, b(7, remoteImageView), b(6, remoteImageView));
        remoteImageView.setAdjustViewBounds(true);
        remoteImageView.setMaxHeight(iB2);
        remoteImageView.setMaxWidth(i4);
        remoteImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        remoteImageView.load(aVar.a());
        remoteImageView.bringToFront();
        remoteImageView.setElevation(b(2, view));
        remoteImageView.setVisibility(0);
    }
}
