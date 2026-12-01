package com.aliexpress.android.moduleaisku.ui.component.propview.horizontal;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.image.scale.PainterScaleType;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.aliexpress.res.widget.rounded.RoundedTextView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.sky.auth.user.pojo.PhoneRegisterParamsCheckResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.data.model.AISkuCustomParam;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.global.payment.floor.widgets.BillAddressView;
import com.aliexpress.module.placeorder.biz.components_v2.pick_up.galaxy.PickUpVH;
import kotlin.Result;
import kotlin.text.w;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends m70.a {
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
        public final RemoteImageView e;

        @NotNull
        public final View f;

        public a(View view) {
            super(view);
            RemoteImageView remoteImageViewFindViewById = view.findViewById(2131363901);
            kotlin.jvm.internal.i.e(remoteImageViewFindViewById, "itemView.findViewById(R.id.image)");
            this.d = remoteImageViewFindViewById;
            RemoteImageView remoteImageViewFindViewById2 = view.findViewById(2131364261);
            kotlin.jvm.internal.i.e(remoteImageViewFindViewById2, "itemView.findViewById(R.id.iv_hot_icon)");
            this.e = remoteImageViewFindViewById2;
            View viewFindViewById = view.findViewById(2131368388);
            kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.view_mask)");
            this.f = viewFindViewById;
        }

        public static void W(b bVar, GalaxySKUPropertyValue galaxySKUPropertyValue, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1804525257")) {
                iSurgeon.surgeon$dispatch("1804525257", new Object[]{bVar, galaxySKUPropertyValue, view});
                return;
            }
            kotlin.jvm.internal.i.f(bVar, "this$0");
            try {
                bVar.b.invoke(galaxySKUPropertyValue);
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }

        @Override // m70.b
        public final void S(@NotNull final GalaxySKUPropertyValue galaxySKUPropertyValue) {
            final int i = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1482134069")) {
                iSurgeon.surgeon$dispatch("-1482134069", new Object[]{this, galaxySKUPropertyValue});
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
            final b bVar = b.this;
            if (bVar.c && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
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
                    b.x(bVar, remoteImageView);
                    remoteImageView.load(galaxySKUPropertyValue.getImgPath());
                } else {
                    b.x(bVar, remoteImageView);
                    remoteImageView.load(galaxySKUPropertyValue.getMaterialImgPath());
                }
            } else if (galaxySKUPropertyValue.hasColor()) {
                if (galaxySKUPropertyValue.getLocalDrawableRes() != null) {
                    try {
                        remoteImageView.setBackgroundColor(0);
                        Resources resources = remoteImageView.getContext().getResources();
                        Integer localDrawableRes = galaxySKUPropertyValue.getLocalDrawableRes();
                        kotlin.jvm.internal.i.c(localDrawableRes);
                        remoteImageView.setImageDrawable(resources.getDrawable(localDrawableRes.intValue()));
                        Result.constructor-impl(kotlin.l.a);
                    } catch (Throwable th) {
                        Result.constructor-impl(kotlin.g.a(th));
                    }
                } else {
                    try {
                        remoteImageView.setImageDrawable((Drawable) null);
                        remoteImageView.setBackgroundColor(Color.parseColor(galaxySKUPropertyValue.getColorValue()));
                        Result.constructor-impl(kotlin.l.a);
                    } catch (Throwable th2) {
                        Result.constructor-impl(kotlin.g.a(th2));
                    }
                }
            }
            boolean zIsEnable = galaxySKUPropertyValue.isEnable();
            View view2 = this.f;
            if (zIsEnable) {
                remoteImageView.setAlpha(1.0f);
                view2.setBackground(ContextCompat.c.b(((RecyclerView.ViewHolder) this).itemView.getContext(), 2131231777));
            } else {
                remoteImageView.setAlpha(0.5f);
                view2.setBackground(ContextCompat.c.b(((RecyclerView.ViewHolder) this).itemView.getContext(), 2131231778));
            }
            boolean showHot = galaxySKUPropertyValue.getShowHot();
            RemoteImageView remoteImageView2 = this.e;
            if (!showHot || galaxySKUPropertyValue.getHotImgUrl() == null) {
                remoteImageView2.setVisibility(8);
            } else {
                b.x(bVar, remoteImageView2);
                remoteImageView2.load(galaxySKUPropertyValue.getHotImgUrl());
                remoteImageView2.setVisibility(0);
            }
            view2.setSelected(galaxySKUPropertyValue.isSelected());
            ((RecyclerView.ViewHolder) this).itemView.setSelected(galaxySKUPropertyValue.isSelected());
            ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaisku.ui.component.propview.horizontal.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    switch (i) {
                        case 0:
                            b.a.W((b) bVar, (GalaxySKUPropertyValue) galaxySKUPropertyValue, view3);
                            break;
                        case 1:
                            PickUpVH.create.1.W((ViewGroup) bVar, (kw0.b) galaxySKUPropertyValue, view3);
                            break;
                        default:
                            BillAddressView.h((Context) bVar, (BillAddressView) galaxySKUPropertyValue, view3);
                            break;
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.aliexpress.android.moduleaisku.ui.component.propview.horizontal.b$b, reason: collision with other inner class name */
    public final class C0069b extends m70.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public C0069b(View view) {
            super(view);
        }

        public static void W(b bVar, GalaxySKUPropertyValue galaxySKUPropertyValue, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-659508271")) {
                iSurgeon.surgeon$dispatch("-659508271", new Object[]{bVar, galaxySKUPropertyValue, view});
                return;
            }
            kotlin.jvm.internal.i.f(bVar, "this$0");
            try {
                bVar.b.invoke(galaxySKUPropertyValue);
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }

        @Override // m70.b
        public final void S(@NotNull GalaxySKUPropertyValue galaxySKUPropertyValue) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2083017925")) {
                iSurgeon.surgeon$dispatch("2083017925", new Object[]{this, galaxySKUPropertyValue});
                return;
            }
            ViewGroup.LayoutParams layoutParams = ((RecyclerView.ViewHolder) this).itemView.getLayoutParams();
            b bVar = b.this;
            if (bVar.c && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, 0, com.aliexpress.service.utils.a.a(((RecyclerView.ViewHolder) this).itemView.getContext(), 6.0f), 0);
            }
            RoundedTextView roundedTextViewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131366744);
            String strA = AISkuSKUPropertyValuesView.INSTANCE.a();
            if (strA == null) {
                strA = null;
            }
            JSONObject country_size = galaxySKUPropertyValue.getCountry_size();
            String string = country_size != null ? country_size.getString(strA) : null;
            if (galaxySKUPropertyValue.getCountry_size() == null || string == null || string.length() <= 0) {
                roundedTextViewFindViewById.setText(galaxySKUPropertyValue.getName());
            } else {
                roundedTextViewFindViewById.setText(galaxySKUPropertyValue.getName() + '(' + string + ')');
            }
            if (galaxySKUPropertyValue.isEnable()) {
                roundedTextViewFindViewById.setAlpha(1.0f);
                View view = ((RecyclerView.ViewHolder) this).itemView;
                view.setBackground(ContextCompat.c.b(view.getContext(), 2131231785));
            } else {
                roundedTextViewFindViewById.setAlpha(0.5f);
                View view2 = ((RecyclerView.ViewHolder) this).itemView;
                view2.setBackground(ContextCompat.c.b(view2.getContext(), 2131231780));
            }
            ((RecyclerView.ViewHolder) this).itemView.setSelected(galaxySKUPropertyValue.isSelected());
            ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new com.alibaba.global.payment.ui.viewholder2.i(1, galaxySKUPropertyValue, bVar));
        }
    }

    public b(l lVar, AISkuCustomParam aISkuCustomParam) {
        this.b = lVar;
        this.d = aISkuCustomParam;
    }

    public static final void x(b bVar, RemoteImageView remoteImageView) {
        String productId;
        String str;
        bVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "866635894")) {
            iSurgeon.surgeon$dispatch("866635894", new Object[]{bVar, remoteImageView});
            return;
        }
        String str2 = InitSecurityBridge.BLANK_STRING;
        AISkuCustomParam aISkuCustomParam = bVar.d;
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
        return InstrumentAPI.support(iSurgeon, "-1899925806") ? (m70.b) iSurgeon.surgeon$dispatch("-1899925806", new Object[]{this, view}) : new a(view);
    }

    @Override // m70.a
    @NotNull
    public final m70.b q(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1078121290") ? (m70.b) iSurgeon.surgeon$dispatch("1078121290", new Object[]{this, view}) : new C0069b(view);
    }

    @Override // m70.a
    public final int s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "574662521")) {
            return ((Integer) iSurgeon.surgeon$dispatch("574662521", new Object[]{this})).intValue();
        }
        return 2131559083;
    }

    @Override // m70.a
    public final int t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "703011961")) {
            return ((Integer) iSurgeon.surgeon$dispatch("703011961", new Object[]{this})).intValue();
        }
        return 2131559089;
    }
}
