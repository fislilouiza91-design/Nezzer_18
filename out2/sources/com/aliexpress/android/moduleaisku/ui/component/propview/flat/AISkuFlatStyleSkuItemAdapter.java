package com.aliexpress.android.moduleaisku.ui.component.propview.flat;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.image.scale.PainterScaleType;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.aliexpress.res.widget.rounded.RoundedTextView;
import com.alibaba.sky.auth.user.pojo.PhoneRegisterParamsCheckResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.data.model.AISkuCustomParam;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.android.moduleaisku.ui.component.propview.AISkuSkuBadgeRenderer;
import com.aliexpress.android.moduleaisku.util.v;
import com.aliexpress.android.moduleaisku.util.w;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.w.library.page.bonus.fragment.BaseBonusListFragment;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kv1.l;
import kv1.p;
import kv1.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AISkuFlatStyleSkuItemAdapter extends m70.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final l<GalaxySKUPropertyValue, kotlin.l> b;
    public final boolean c = true;
    public final boolean d;
    public final boolean e;

    @Nullable
    public final String f;

    @Nullable
    public final p<Context, String, kotlin.l> g;

    @Nullable
    public final r<Context, String, Integer, GalaxySKUPropertyValue, kotlin.l> h;

    @Nullable
    public final AISkuCustomParam i;

    @Nullable
    public final w j;

    public final class ImageViewHolder extends m70.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final RemoteImageView d;

        @NotNull
        public final AppCompatTextView e;

        @Nullable
        public final RemoteImageView f;

        public ImageViewHolder(View view) {
            super(view);
            RemoteImageView remoteImageViewFindViewById = view.findViewById(2131363901);
            i.e(remoteImageViewFindViewById, "itemView.findViewById(R.id.image)");
            this.d = remoteImageViewFindViewById;
            AppCompatTextView appCompatTextViewFindViewById = view.findViewById(2131367944);
            i.e(appCompatTextViewFindViewById, "itemView.findViewById(R.id.tv_sku_name)");
            this.e = appCompatTextViewFindViewById;
            this.f = view.findViewById(2131364261);
        }

        public static void W(View view, GalaxySKUPropertyValue galaxySKUPropertyValue, AISkuFlatStyleSkuItemAdapter aISkuFlatStyleSkuItemAdapter) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-632719244")) {
                iSurgeon.surgeon$dispatch("-632719244", new Object[]{aISkuFlatStyleSkuItemAdapter, galaxySKUPropertyValue, view});
                return;
            }
            i.f(aISkuFlatStyleSkuItemAdapter, "this$0");
            try {
                aISkuFlatStyleSkuItemAdapter.b.invoke(galaxySKUPropertyValue);
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }

        public static void X(View view, GalaxySKUPropertyValue galaxySKUPropertyValue, AISkuFlatStyleSkuItemAdapter aISkuFlatStyleSkuItemAdapter) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1575395975")) {
                iSurgeon.surgeon$dispatch("-1575395975", new Object[]{galaxySKUPropertyValue, aISkuFlatStyleSkuItemAdapter, view});
                return;
            }
            i.f(aISkuFlatStyleSkuItemAdapter, "this$0");
            String imgPath = galaxySKUPropertyValue.getImgPath();
            if (imgPath != null) {
                r<Context, String, Integer, GalaxySKUPropertyValue, kotlin.l> rVar = aISkuFlatStyleSkuItemAdapter.h;
                if (rVar != null) {
                    Context context = view.getContext();
                    i.e(context, "it.context");
                    rVar.invoke(context, imgPath, -1, galaxySKUPropertyValue);
                } else {
                    p<Context, String, kotlin.l> pVar = aISkuFlatStyleSkuItemAdapter.g;
                    if (pVar != null) {
                        Context context2 = view.getContext();
                        i.e(context2, "it.context");
                        pVar.invoke(context2, imgPath);
                    }
                }
            }
        }

        @Override // m70.b
        public final void S(@NotNull final GalaxySKUPropertyValue galaxySKUPropertyValue) {
            final int i = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1944012084")) {
                iSurgeon.surgeon$dispatch("-1944012084", new Object[]{this, galaxySKUPropertyValue});
                return;
            }
            View view = ((RecyclerView.ViewHolder) this).itemView;
            if (view != null) {
                String name = galaxySKUPropertyValue.getName();
                if (name == null) {
                    name = InitSecurityBridge.BLANK_STRING;
                }
                view.setContentDescription(name);
            }
            ViewGroup.LayoutParams layoutParams = ((RecyclerView.ViewHolder) this).itemView.getLayoutParams();
            final AISkuFlatStyleSkuItemAdapter aISkuFlatStyleSkuItemAdapter = AISkuFlatStyleSkuItemAdapter.this;
            if (aISkuFlatStyleSkuItemAdapter.c && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, com.aliexpress.service.utils.a.a(((RecyclerView.ViewHolder) this).itemView.getContext(), 8.0f), com.aliexpress.service.utils.a.a(((RecyclerView.ViewHolder) this).itemView.getContext(), 8.0f), 0);
            }
            PainterScaleType painterScaleType = PainterScaleType.CENTER_CROP;
            RemoteImageView remoteImageView = this.d;
            remoteImageView.setPainterImageScaleType(painterScaleType);
            if (z.a.X()) {
                remoteImageView.overide(PhoneRegisterParamsCheckResult.PHONE_NUMBER_ALREADY_EXIST, PhoneRegisterParamsCheckResult.PHONE_NUMBER_ALREADY_EXIST);
            }
            boolean z = aISkuFlatStyleSkuItemAdapter.d;
            kotlin.l lVar = null;
            if (z) {
                int i2 = (com.aliexpress.service.utils.a.i(((RecyclerView.ViewHolder) this).itemView.getContext()) - com.aliexpress.service.utils.a.a(((RecyclerView.ViewHolder) this).itemView.getContext(), 56.0f)) / 5;
                int iA = i2 - com.aliexpress.service.utils.a.a(((RecyclerView.ViewHolder) this).itemView.getContext(), 4.0f);
                ViewGroup.LayoutParams layoutParams2 = remoteImageView.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.width = iA;
                }
                if (layoutParams2 != null) {
                    if (aISkuFlatStyleSkuItemAdapter.e) {
                        iA = (iA * 4) / 3;
                    }
                    layoutParams2.height = iA;
                }
                remoteImageView.setLayoutParams(layoutParams2);
                View view2 = ((RecyclerView.ViewHolder) this).itemView;
                View viewFindViewById = view2 != null ? view2.findViewById(2131366436) : null;
                ViewGroup.LayoutParams layoutParams3 = viewFindViewById != null ? viewFindViewById.getLayoutParams() : null;
                if (layoutParams3 != null) {
                    layoutParams3.width = i2;
                }
                if (layoutParams3 != null) {
                    layoutParams3.height = -2;
                }
                if (viewFindViewById != null) {
                    viewFindViewById.setLayoutParams(layoutParams3);
                }
            }
            if (galaxySKUPropertyValue.hasImage()) {
                String materialImgPath = galaxySKUPropertyValue.getMaterialImgPath();
                if (materialImgPath == null || !(!kotlin.text.w.E(materialImgPath))) {
                    AISkuFlatStyleSkuItemAdapter.x(aISkuFlatStyleSkuItemAdapter, remoteImageView);
                    remoteImageView.load(galaxySKUPropertyValue.getImgPath());
                } else {
                    AISkuFlatStyleSkuItemAdapter.x(aISkuFlatStyleSkuItemAdapter, remoteImageView);
                    remoteImageView.load(galaxySKUPropertyValue.getMaterialImgPath());
                }
                remoteImageView.setBackgroundResource(0);
            } else if (galaxySKUPropertyValue.hasColor()) {
                if (galaxySKUPropertyValue.getLocalDrawableRes() != null) {
                    try {
                        remoteImageView.setBackgroundColor(0);
                        Resources resources = remoteImageView.getContext().getResources();
                        Integer localDrawableRes = galaxySKUPropertyValue.getLocalDrawableRes();
                        i.c(localDrawableRes);
                        remoteImageView.setImageDrawable(resources.getDrawable(localDrawableRes.intValue()));
                        Result.constructor-impl(kotlin.l.a);
                    } catch (Throwable th) {
                        Result.constructor-impl(g.a(th));
                    }
                } else {
                    try {
                        remoteImageView.setImageDrawable((Drawable) null);
                        String colorValue = galaxySKUPropertyValue.getColorValue();
                        if (colorValue != null) {
                            remoteImageView.setBackgroundColor(v.a.d(colorValue));
                            lVar = kotlin.l.a;
                        }
                        Result.constructor-impl(lVar);
                    } catch (Throwable th2) {
                        Result.constructor-impl(g.a(th2));
                    }
                }
            }
            AISkuSkuBadgeRenderer aISkuSkuBadgeRenderer = AISkuSkuBadgeRenderer.a;
            View view3 = ((RecyclerView.ViewHolder) this).itemView;
            i.e(view3, "itemView");
            aISkuSkuBadgeRenderer.c(view3, this.f, galaxySKUPropertyValue, new AISkuFlatStyleSkuItemAdapter$ImageViewHolder$bind$3(aISkuFlatStyleSkuItemAdapter), aISkuFlatStyleSkuItemAdapter.d);
            String name2 = galaxySKUPropertyValue.getName();
            AppCompatTextView appCompatTextView = this.e;
            appCompatTextView.setText(name2);
            View viewFindViewById2 = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131368388);
            if (galaxySKUPropertyValue.isEnable()) {
                remoteImageView.setAlpha(1.0f);
                viewFindViewById2.setBackground(z ? ContextCompat.c.b(((RecyclerView.ViewHolder) this).itemView.getContext(), 2131234136) : ContextCompat.c.b(((RecyclerView.ViewHolder) this).itemView.getContext(), 2131234137));
            } else {
                remoteImageView.setAlpha(0.5f);
                viewFindViewById2.setBackground(z ? ContextCompat.c.b(((RecyclerView.ViewHolder) this).itemView.getContext(), 2131234134) : ContextCompat.c.b(((RecyclerView.ViewHolder) this).itemView.getContext(), 2131234135));
            }
            viewFindViewById2.setSelected(galaxySKUPropertyValue.isSelected());
            ((RecyclerView.ViewHolder) this).itemView.setSelected(galaxySKUPropertyValue.isSelected());
            if (z) {
                if (galaxySKUPropertyValue.isSelected()) {
                    appCompatTextView.setTextColor(Color.parseColor("#191919"));
                } else {
                    appCompatTextView.setTextColor(Color.parseColor("#979797"));
                }
            }
            ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaisku.ui.component.propview.flat.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    AISkuFlatStyleSkuItemAdapter.ImageViewHolder.W(view4, galaxySKUPropertyValue, aISkuFlatStyleSkuItemAdapter);
                }
            });
            if (z) {
                RemoteImageView remoteImageViewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131364387);
                String str = aISkuFlatStyleSkuItemAdapter.f;
                if (str != null) {
                    AISkuFlatStyleSkuItemAdapter.x(aISkuFlatStyleSkuItemAdapter, remoteImageViewFindViewById);
                    if (remoteImageViewFindViewById != null) {
                        remoteImageViewFindViewById.load(str);
                    }
                }
                if (remoteImageViewFindViewById != null) {
                    remoteImageViewFindViewById.setVisibility(0);
                }
                if (remoteImageViewFindViewById != null) {
                    remoteImageViewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaisku.ui.component.propview.flat.b
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view4) {
                            switch (i) {
                                case 0:
                                    AISkuFlatStyleSkuItemAdapter.ImageViewHolder.X(view4, (GalaxySKUPropertyValue) galaxySKUPropertyValue, (AISkuFlatStyleSkuItemAdapter) aISkuFlatStyleSkuItemAdapter);
                                    break;
                                default:
                                    BaseBonusListFragment.J2((BaseBonusListFragment) galaxySKUPropertyValue, (String) aISkuFlatStyleSkuItemAdapter, view4);
                                    break;
                            }
                        }
                    });
                }
            }
        }
    }

    public final class a extends m70.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a(View view) {
            super(view);
        }

        public static void W(GalaxySKUPropertyValue galaxySKUPropertyValue, AISkuFlatStyleSkuItemAdapter aISkuFlatStyleSkuItemAdapter, a aVar, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1511455027")) {
                iSurgeon.surgeon$dispatch("1511455027", new Object[]{galaxySKUPropertyValue, aISkuFlatStyleSkuItemAdapter, aVar, view});
                return;
            }
            i.f(aISkuFlatStyleSkuItemAdapter, "this$0");
            i.f(aVar, "this$1");
            String actionTarget = galaxySKUPropertyValue.getActionTarget();
            if (actionTarget == null || actionTarget.length() <= 0) {
                try {
                    aISkuFlatStyleSkuItemAdapter.b.invoke(galaxySKUPropertyValue);
                    Result.constructor-impl(kotlin.l.a);
                    return;
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                    return;
                }
            }
            w wVar = aISkuFlatStyleSkuItemAdapter.j;
            if (wVar != null) {
                w.c(wVar, "BDG_SizeSku_SizeCross_Click", "sku", "SizeCross", null, 120);
            }
            Nav.d(((RecyclerView.ViewHolder) aVar).itemView.getContext()).z(galaxySKUPropertyValue.getActionTarget());
            String toast = galaxySKUPropertyValue.getToast();
            if (toast == null || toast.length() <= 0) {
                return;
            }
            ToastUtil.b(((RecyclerView.ViewHolder) aVar).itemView.getContext(), 0, galaxySKUPropertyValue.getToast());
        }

        @Override // m70.b
        public final void S(@NotNull final GalaxySKUPropertyValue galaxySKUPropertyValue) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-287186012")) {
                iSurgeon.surgeon$dispatch("-287186012", new Object[]{this, galaxySKUPropertyValue});
                return;
            }
            ViewGroup.LayoutParams layoutParams = ((RecyclerView.ViewHolder) this).itemView.getLayoutParams();
            final AISkuFlatStyleSkuItemAdapter aISkuFlatStyleSkuItemAdapter = AISkuFlatStyleSkuItemAdapter.this;
            if (aISkuFlatStyleSkuItemAdapter.c && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, com.aliexpress.service.utils.a.a(((RecyclerView.ViewHolder) this).itemView.getContext(), 8.0f), com.aliexpress.service.utils.a.a(((RecyclerView.ViewHolder) this).itemView.getContext(), 8.0f), 0);
            }
            RoundedTextView roundedTextViewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131366744);
            roundedTextViewFindViewById.setText(galaxySKUPropertyValue.getName());
            if (galaxySKUPropertyValue.isEnable()) {
                roundedTextViewFindViewById.setAlpha(1.0f);
                View view = ((RecyclerView.ViewHolder) this).itemView;
                view.setBackground(ContextCompat.c.b(view.getContext(), 2131231786));
            } else {
                roundedTextViewFindViewById.setAlpha(0.5f);
                View view2 = ((RecyclerView.ViewHolder) this).itemView;
                view2.setBackground(ContextCompat.c.b(view2.getContext(), 2131231781));
            }
            ((RecyclerView.ViewHolder) this).itemView.setSelected(galaxySKUPropertyValue.isSelected());
            String actionTarget = galaxySKUPropertyValue.getActionTarget();
            if (actionTarget == null || actionTarget.length() <= 0) {
                View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131362251);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(8);
                }
            } else {
                w wVar = aISkuFlatStyleSkuItemAdapter.j;
                if (wVar != null) {
                    w.a(wVar, "Page_SKUSelecting_BDG_SizeSku_SizeCross_Exposure", "sku", "SizeCross", null, false, 56);
                }
                View viewFindViewById2 = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131362251);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setVisibility(0);
                }
            }
            ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaisku.ui.component.propview.flat.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    AISkuFlatStyleSkuItemAdapter.a.W(galaxySKUPropertyValue, aISkuFlatStyleSkuItemAdapter, this, view3);
                }
            });
        }
    }

    public AISkuFlatStyleSkuItemAdapter(@NotNull l lVar, boolean z, boolean z2, @Nullable String str, @Nullable p pVar, @Nullable r rVar, @Nullable AISkuCustomParam aISkuCustomParam, @Nullable w wVar) {
        this.b = lVar;
        this.d = z;
        this.e = z2;
        this.f = str;
        this.g = pVar;
        this.h = rVar;
        this.i = aISkuCustomParam;
        this.j = wVar;
    }

    public static final void x(AISkuFlatStyleSkuItemAdapter aISkuFlatStyleSkuItemAdapter, RemoteImageView remoteImageView) {
        String productId;
        String str;
        aISkuFlatStyleSkuItemAdapter.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "320167829")) {
            iSurgeon.surgeon$dispatch("320167829", new Object[]{aISkuFlatStyleSkuItemAdapter, remoteImageView});
            return;
        }
        String str2 = InitSecurityBridge.BLANK_STRING;
        AISkuCustomParam aISkuCustomParam = aISkuFlatStyleSkuItemAdapter.i;
        if (remoteImageView != null) {
            if (aISkuCustomParam == null || (str = aISkuCustomParam.get_img_ut_floor_type()) == null) {
                str = InitSecurityBridge.BLANK_STRING;
            }
            remoteImageView.addtrackInfo("floor_spm", str);
        }
        if (remoteImageView != null) {
            if (aISkuCustomParam != null && (productId = aISkuCustomParam.getProductId()) != null) {
                str2 = productId;
            }
            remoteImageView.addtrackInfo("productId", str2);
        }
    }

    @Override // m70.a
    @NotNull
    public final m70.b p(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1768748845") ? (m70.b) iSurgeon.surgeon$dispatch("-1768748845", new Object[]{this, view}) : new ImageViewHolder(view);
    }

    @Override // m70.a
    @NotNull
    public final m70.b q(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "550727081") ? (m70.b) iSurgeon.surgeon$dispatch("550727081", new Object[]{this, view}) : new a(view);
    }

    @Override // m70.a
    public final int s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1136288134")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1136288134", new Object[]{this})).intValue();
        }
        return this.d ? 2131560738 : 2131560739;
    }

    @Override // m70.a
    public final int t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1851049512")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1851049512", new Object[]{this})).intValue();
        }
        return 2131559090;
    }
}
