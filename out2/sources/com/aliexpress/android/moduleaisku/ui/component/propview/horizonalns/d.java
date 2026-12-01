package com.aliexpress.android.moduleaisku.ui.component.propview.horizonalns;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.image.scale.PainterScaleType;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.aliexpress.res.widget.rounded.RoundedTextView;
import com.alibaba.global.payment.ui.widgets.n1;
import com.alibaba.sky.auth.user.pojo.PhoneRegisterParamsCheckResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.data.model.AISkuCustomParam;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.android.moduleaisku.util.v;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.global.payment.floor.widgets.BillAddressView;
import com.aliexpress.module.global.payment.test.AEGlobalPaymentWebviewTestActivity;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d extends m70.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final l<GalaxySKUPropertyValue, kotlin.l> b;
    public final boolean c = true;

    @Nullable
    public final AISkuCustomParam d;

    public final class a extends m70.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final RemoteImageView d;

        @NotNull
        public final View e;

        @NotNull
        public final RemoteImageView f;

        public a(View view) {
            super(view);
            RemoteImageView remoteImageViewFindViewById = view.findViewById(2131363901);
            i.e(remoteImageViewFindViewById, "itemView.findViewById(R.id.image)");
            this.d = remoteImageViewFindViewById;
            View viewFindViewById = view.findViewById(2131368388);
            i.e(viewFindViewById, "itemView.findViewById(R.id.view_mask)");
            this.e = viewFindViewById;
            RemoteImageView remoteImageViewFindViewById2 = view.findViewById(2131364261);
            i.e(remoteImageViewFindViewById2, "itemView.findViewById(R.id.iv_hot_icon)");
            this.f = remoteImageViewFindViewById2;
        }

        public static void W(d dVar, GalaxySKUPropertyValue galaxySKUPropertyValue, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "816964672")) {
                iSurgeon.surgeon$dispatch("816964672", new Object[]{dVar, galaxySKUPropertyValue, view});
                return;
            }
            i.f(dVar, "this$0");
            try {
                dVar.b.invoke(galaxySKUPropertyValue);
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }

        @Override // m70.b
        public final void S(@NotNull final GalaxySKUPropertyValue galaxySKUPropertyValue) {
            final int i = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-947644976")) {
                iSurgeon.surgeon$dispatch("-947644976", new Object[]{this, galaxySKUPropertyValue});
                return;
            }
            ViewGroup.LayoutParams layoutParams = ((RecyclerView.ViewHolder) this).itemView.getLayoutParams();
            final d dVar = d.this;
            if (dVar.c && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, 0, com.aliexpress.service.utils.a.a(((RecyclerView.ViewHolder) this).itemView.getContext(), 6.0f), 0);
            }
            PainterScaleType painterScaleType = PainterScaleType.CENTER_CROP;
            RemoteImageView remoteImageView = this.d;
            remoteImageView.setPainterImageScaleType(painterScaleType);
            if (z.a.X()) {
                remoteImageView.overide(PhoneRegisterParamsCheckResult.PHONE_NUMBER_ALREADY_EXIST, PhoneRegisterParamsCheckResult.PHONE_NUMBER_ALREADY_EXIST);
            }
            if (galaxySKUPropertyValue.hasImage()) {
                String materialImgPath = galaxySKUPropertyValue.getMaterialImgPath();
                if (materialImgPath == null || !(!w.E(materialImgPath))) {
                    d.x(dVar, remoteImageView);
                    remoteImageView.load(galaxySKUPropertyValue.getImgPath());
                } else {
                    d.x(dVar, remoteImageView);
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
                    kotlin.l lVar = null;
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
            boolean zIsEnable = galaxySKUPropertyValue.isEnable();
            View view = this.e;
            if (zIsEnable) {
                remoteImageView.setAlpha(1.0f);
                view.setBackground(ContextCompat.c.b(((RecyclerView.ViewHolder) this).itemView.getContext(), 2131231783));
            } else {
                remoteImageView.setAlpha(0.5f);
                view.setBackground(ContextCompat.c.b(((RecyclerView.ViewHolder) this).itemView.getContext(), 2131231778));
            }
            boolean showHot = galaxySKUPropertyValue.getShowHot();
            RemoteImageView remoteImageView2 = this.f;
            if (!showHot || galaxySKUPropertyValue.getHotImgUrl() == null) {
                remoteImageView2.setVisibility(8);
            } else {
                d.x(dVar, remoteImageView2);
                remoteImageView2.load(galaxySKUPropertyValue.getHotImgUrl());
                remoteImageView2.setVisibility(0);
            }
            view.setSelected(galaxySKUPropertyValue.isSelected());
            ((RecyclerView.ViewHolder) this).itemView.setSelected(galaxySKUPropertyValue.isSelected());
            ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaisku.ui.component.propview.horizonalns.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    switch (i) {
                        case 0:
                            d.a.W((d) dVar, (GalaxySKUPropertyValue) galaxySKUPropertyValue, view2);
                            break;
                        case 1:
                            AEGlobalPaymentWebviewTestActivity.n((AEGlobalPaymentWebviewTestActivity) dVar, (Ref.ObjectRef) galaxySKUPropertyValue, view2);
                            break;
                        case 2:
                            BillAddressView.b((Context) dVar, (BillAddressView) galaxySKUPropertyValue, view2);
                            break;
                        default:
                            wm1.b.b0((wm1.b) dVar, (com.aliexpress.module.view.im.z) galaxySKUPropertyValue, view2);
                            break;
                    }
                }
            });
        }
    }

    public final class b extends m70.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b(View view) {
            super(view);
        }

        public static void W(d dVar, GalaxySKUPropertyValue galaxySKUPropertyValue, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "437148883")) {
                iSurgeon.surgeon$dispatch("437148883", new Object[]{dVar, galaxySKUPropertyValue, view});
                return;
            }
            i.f(dVar, "this$0");
            try {
                dVar.b.invoke(galaxySKUPropertyValue);
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }

        @Override // m70.b
        public final void S(@NotNull GalaxySKUPropertyValue galaxySKUPropertyValue) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1407522848")) {
                iSurgeon.surgeon$dispatch("1407522848", new Object[]{this, galaxySKUPropertyValue});
                return;
            }
            ViewGroup.LayoutParams layoutParams = ((RecyclerView.ViewHolder) this).itemView.getLayoutParams();
            d dVar = d.this;
            if (dVar.c && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, 0, com.aliexpress.service.utils.a.a(((RecyclerView.ViewHolder) this).itemView.getContext(), 6.0f), 0);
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
            ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new n1(dVar, galaxySKUPropertyValue, 1));
        }
    }

    public d(@NotNull l lVar, @Nullable AISkuCustomParam aISkuCustomParam) {
        this.b = lVar;
        this.d = aISkuCustomParam;
    }

    public static final void x(d dVar, RemoteImageView remoteImageView) {
        String productId;
        String str;
        dVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1219646737")) {
            iSurgeon.surgeon$dispatch("1219646737", new Object[]{dVar, remoteImageView});
            return;
        }
        String str2 = InitSecurityBridge.BLANK_STRING;
        AISkuCustomParam aISkuCustomParam = dVar.d;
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
        return InstrumentAPI.support(iSurgeon, "-719939625") ? (m70.b) iSurgeon.surgeon$dispatch("-719939625", new Object[]{this, view}) : new a(view);
    }

    @Override // m70.a
    @NotNull
    public final m70.b q(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-260878299") ? (m70.b) iSurgeon.surgeon$dispatch("-260878299", new Object[]{this, view}) : new b(view);
    }

    @Override // m70.a
    public final int s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1640079742")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1640079742", new Object[]{this})).intValue();
        }
        return 2131559084;
    }

    @Override // m70.a
    public final int t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "739125332")) {
            return ((Integer) iSurgeon.surgeon$dispatch("739125332", new Object[]{this})).intValue();
        }
        return 2131559090;
    }
}
