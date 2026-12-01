package com.aliexpress.android.moduleaisku.ui.component.propview.horizontal;

import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.featuremanager.v;
import com.alibaba.aliexpress.painter.image.scale.PainterScaleType;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.aliexpress.res.widget.rounded.RoundedTextView;
import com.alibaba.global.payment.ui.viewholder2.n;
import com.alibaba.sky.auth.user.pojo.PhoneRegisterParamsCheckResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Result;
import kotlin.text.w;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f extends m70.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final l<GalaxySKUPropertyValue, kotlin.l> b;

    public final class a extends m70.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final RemoteImageView d;

        @NotNull
        public final View e;

        public a(View view) {
            super(view);
            RemoteImageView remoteImageViewFindViewById = view.findViewById(2131363901);
            kotlin.jvm.internal.i.e(remoteImageViewFindViewById, "itemView.findViewById(R.id.image)");
            this.d = remoteImageViewFindViewById;
            View viewFindViewById = view.findViewById(2131364195);
            kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById<View>(R.id.iv_disable_dash)");
            this.e = viewFindViewById;
        }

        public static void W(f fVar, GalaxySKUPropertyValue galaxySKUPropertyValue, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1493278309")) {
                iSurgeon.surgeon$dispatch("1493278309", new Object[]{fVar, galaxySKUPropertyValue, view});
                return;
            }
            kotlin.jvm.internal.i.f(fVar, "this$0");
            try {
                fVar.b.invoke(galaxySKUPropertyValue);
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }

        @Override // m70.b
        public final void S(@NotNull GalaxySKUPropertyValue galaxySKUPropertyValue) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-758114691")) {
                iSurgeon.surgeon$dispatch("-758114691", new Object[]{this, galaxySKUPropertyValue});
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
            boolean zX = z.a.X();
            RemoteImageView remoteImageView = this.d;
            if (zX) {
                remoteImageView.overide(PhoneRegisterParamsCheckResult.PHONE_NUMBER_ALREADY_EXIST, PhoneRegisterParamsCheckResult.PHONE_NUMBER_ALREADY_EXIST);
            }
            remoteImageView.setPainterImageScaleType(PainterScaleType.CENTER_CROP);
            if (galaxySKUPropertyValue.hasImage()) {
                String materialImgPath = galaxySKUPropertyValue.getMaterialImgPath();
                if (materialImgPath == null || !(!w.E(materialImgPath))) {
                    remoteImageView.load(galaxySKUPropertyValue.getImgPath());
                } else {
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
            ((RecyclerView.ViewHolder) this).itemView.setSelected(galaxySKUPropertyValue.isSelected());
            ((RecyclerView.ViewHolder) this).itemView.setEnabled(galaxySKUPropertyValue.isEnable());
            boolean zIsEnable = galaxySKUPropertyValue.isEnable();
            View view2 = this.e;
            if (zIsEnable) {
                ((RecyclerView.ViewHolder) this).itemView.setAlpha(1.0f);
                view2.setVisibility(4);
            } else {
                ((RecyclerView.ViewHolder) this).itemView.setAlpha(0.4f);
                view2.setVisibility(0);
            }
            ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new n(f.this, galaxySKUPropertyValue, 1));
        }
    }

    public static final class b extends m70.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final l<GalaxySKUPropertyValue, kotlin.l> d;

        @ColorInt
        public final int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(@NotNull View view, @NotNull l<? super GalaxySKUPropertyValue, kotlin.l> lVar) {
            super(view);
            kotlin.jvm.internal.i.f(lVar, "selectChange");
            this.d = lVar;
            this.e = ContextCompat.b(view.getContext(), 2131100137);
        }

        public static void W(b bVar, GalaxySKUPropertyValue galaxySKUPropertyValue, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2084822585")) {
                iSurgeon.surgeon$dispatch("2084822585", new Object[]{bVar, galaxySKUPropertyValue, view});
                return;
            }
            kotlin.jvm.internal.i.f(bVar, "this$0");
            try {
                bVar.d.invoke(galaxySKUPropertyValue);
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }

        @Override // m70.b
        public final void S(@NotNull GalaxySKUPropertyValue galaxySKUPropertyValue) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "166710739")) {
                iSurgeon.surgeon$dispatch("166710739", new Object[]{this, galaxySKUPropertyValue});
                return;
            }
            RoundedTextView roundedTextViewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131366744);
            View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131364195);
            roundedTextViewFindViewById.setText(galaxySKUPropertyValue.getName());
            roundedTextViewFindViewById.setSelected(galaxySKUPropertyValue.isSelected());
            roundedTextViewFindViewById.setEnabled(galaxySKUPropertyValue.isEnable());
            if (galaxySKUPropertyValue.isSelected()) {
                roundedTextViewFindViewById.setTextColor(T());
                roundedTextViewFindViewById.setStrokeColor(V());
                viewFindViewById.setVisibility(4);
            } else {
                boolean zIsEnable = galaxySKUPropertyValue.isEnable();
                int i = this.e;
                if (zIsEnable) {
                    roundedTextViewFindViewById.setTextColor(T());
                    roundedTextViewFindViewById.setStrokeColor(i);
                    viewFindViewById.setVisibility(4);
                } else {
                    roundedTextViewFindViewById.setTextColor(U());
                    roundedTextViewFindViewById.setStrokeColor(i);
                    viewFindViewById.setVisibility(0);
                }
            }
            roundedTextViewFindViewById.setOnClickListener(new v(this, galaxySKUPropertyValue, 2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f(@NotNull l<? super GalaxySKUPropertyValue, kotlin.l> lVar) {
        this.b = lVar;
    }

    @Override // m70.a
    @NotNull
    public final m70.b p(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "285647236") ? (m70.b) iSurgeon.surgeon$dispatch("285647236", new Object[]{this, view}) : new a(view);
    }

    @Override // m70.a
    @NotNull
    public final m70.b q(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-219591848") ? (m70.b) iSurgeon.surgeon$dispatch("-219591848", new Object[]{this, view}) : new b(view, this.b);
    }

    @Override // m70.a
    public final int s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1562543147")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1562543147", new Object[]{this})).intValue();
        }
        return 2131559085;
    }

    @Override // m70.a
    public final int t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1538828935")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1538828935", new Object[]{this})).intValue();
        }
        return 2131559086;
    }
}
