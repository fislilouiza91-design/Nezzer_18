package com.aliexpress.android.moduleaisku.ui.component.propview.horizontal;

import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.image.scale.PainterScaleType;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.aliexpress.res.widget.rounded.RoundedTextView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.sky.auth.user.pojo.PhoneRegisterParamsCheckResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.cart.dynamic_island.data.IslandAtmos;
import kotlin.Result;
import kotlin.text.w;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h extends m70.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final l<GalaxySKUPropertyValue, kotlin.l> b;

    @Nullable
    public final String c;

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

        public static void W(h hVar, GalaxySKUPropertyValue galaxySKUPropertyValue, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1287403315")) {
                iSurgeon.surgeon$dispatch("1287403315", new Object[]{hVar, galaxySKUPropertyValue, view});
                return;
            }
            kotlin.jvm.internal.i.f(hVar, "this$0");
            try {
                hVar.b.invoke(galaxySKUPropertyValue);
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }

        @Override // m70.b
        public final void S(@NotNull final GalaxySKUPropertyValue galaxySKUPropertyValue) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1512944832")) {
                iSurgeon.surgeon$dispatch("1512944832", new Object[]{this, galaxySKUPropertyValue});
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
            ((RecyclerView.ViewHolder) this).itemView.getLayoutParams();
            final h hVar = h.this;
            hVar.getClass();
            PainterScaleType painterScaleType = PainterScaleType.CENTER_CROP;
            RemoteImageView remoteImageView = this.d;
            remoteImageView.setPainterImageScaleType(painterScaleType);
            if (z.a.X()) {
                remoteImageView.overide(PhoneRegisterParamsCheckResult.PHONE_NUMBER_ALREADY_EXIST, PhoneRegisterParamsCheckResult.PHONE_NUMBER_ALREADY_EXIST);
            }
            if (galaxySKUPropertyValue.hasImage()) {
                String materialImgPath = galaxySKUPropertyValue.getMaterialImgPath();
                if (materialImgPath == null || !(!w.E(materialImgPath))) {
                    h.x(hVar, remoteImageView);
                    remoteImageView.load(galaxySKUPropertyValue.getImgPath());
                } else {
                    h.x(hVar, remoteImageView);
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
                h.x(hVar, remoteImageView2);
                remoteImageView2.load(galaxySKUPropertyValue.getHotImgUrl());
                remoteImageView2.setVisibility(0);
            }
            view2.setSelected(galaxySKUPropertyValue.isSelected());
            ((RecyclerView.ViewHolder) this).itemView.setSelected(galaxySKUPropertyValue.isSelected());
            ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaisku.ui.component.propview.horizontal.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    h.a.W(hVar, galaxySKUPropertyValue, view3);
                }
            });
        }
    }

    public final class b extends m70.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b(View view) {
            super(view);
        }

        public static void W(h hVar, GalaxySKUPropertyValue galaxySKUPropertyValue, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2126374495")) {
                iSurgeon.surgeon$dispatch("-2126374495", new Object[]{hVar, galaxySKUPropertyValue, view});
                return;
            }
            kotlin.jvm.internal.i.f(hVar, "this$0");
            try {
                hVar.b.invoke(galaxySKUPropertyValue);
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }

        @Override // m70.b
        public final void S(@NotNull final GalaxySKUPropertyValue galaxySKUPropertyValue) {
            final int i = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "655612720")) {
                iSurgeon.surgeon$dispatch("655612720", new Object[]{this, galaxySKUPropertyValue});
                return;
            }
            ((RecyclerView.ViewHolder) this).itemView.getLayoutParams();
            final h hVar = h.this;
            hVar.getClass();
            RoundedTextView roundedTextViewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131366744);
            String strA = AISkuSKUPropertyValuesView.INSTANCE.a();
            if (strA == null) {
                strA = hVar.c;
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
            ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaisku.ui.component.propview.horizontal.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    switch (i) {
                        case 0:
                            h.b.W((h) hVar, (GalaxySKUPropertyValue) galaxySKUPropertyValue, view3);
                            break;
                        default:
                            vl0.a.S2((IslandAtmos) hVar, (vl0.a) galaxySKUPropertyValue, view3);
                            break;
                    }
                }
            });
        }
    }

    public h(String str, l lVar) {
        this.b = lVar;
        this.c = str;
    }

    public static final void x(h hVar, RemoteImageView remoteImageView) {
        hVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-813902815")) {
            iSurgeon.surgeon$dispatch("-813902815", new Object[]{hVar, remoteImageView});
            return;
        }
        if (remoteImageView != null) {
            remoteImageView.addtrackInfo("floor_spm", InitSecurityBridge.BLANK_STRING);
        }
        if (remoteImageView != null) {
            remoteImageView.addtrackInfo("productId", InitSecurityBridge.BLANK_STRING);
        }
    }

    @Override // m70.a
    @NotNull
    public final m70.b p(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-108108089") ? (m70.b) iSurgeon.surgeon$dispatch("-108108089", new Object[]{this, view}) : new a(view);
    }

    @Override // m70.a
    @NotNull
    public final m70.b q(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1028793547") ? (m70.b) iSurgeon.surgeon$dispatch("-1028793547", new Object[]{this, view}) : new b(view);
    }

    @Override // m70.a
    public final int s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1733730414")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1733730414", new Object[]{this})).intValue();
        }
        return 2131559083;
    }

    @Override // m70.a
    public final int t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1042447516")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1042447516", new Object[]{this})).intValue();
        }
        return 2131559089;
    }
}
