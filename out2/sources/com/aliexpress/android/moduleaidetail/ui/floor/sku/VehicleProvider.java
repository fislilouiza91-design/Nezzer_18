package com.aliexpress.android.moduleaidetail.ui.floor.sku;

import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import b70.b;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.felin.optional.draweetext.DraweeTextView;
import com.alibaba.global.payment.ui.widgets.t;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import com.aliexpress.android.moduleaidetail.viewmodel.sku.SkuStateManager;
import com.aliexpress.module.global.payment.result.f;
import com.aliexpress.service.nav.Nav;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import st.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class VehicleProvider extends a<b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/floor/sku/VehicleProvider$VehicleHolder;", "Lcom/aliexpress/android/moduleaidetail/ui/base/AIDetailBaseHolder;", "Lb70/b;", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class VehicleHolder extends AIDetailBaseHolder<b> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final LinearLayout e;

        @NotNull
        public final LinearLayout f;

        @NotNull
        public final LinearLayout g;

        @NotNull
        public final DraweeTextView h;

        @NotNull
        public final DraweeTextView i;

        @NotNull
        public final AppCompatTextView j;

        @NotNull
        public final RemoteImageView k;

        public VehicleHolder(@NotNull View view) {
            super(view, null);
            View viewFindViewById = view.findViewById(2131364904);
            i.e(viewFindViewById, "itemView.findViewById(R.id.ll_wait_select_layout)");
            this.e = (LinearLayout) viewFindViewById;
            View viewFindViewById2 = view.findViewById(2131364740);
            i.e(viewFindViewById2, "itemView.findViewById(R.….ll_match_vehicle_layout)");
            this.f = (LinearLayout) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(2131364685);
            i.e(viewFindViewById3, "itemView.findViewById(R.id.ll_find_similar_layout)");
            this.g = (LinearLayout) viewFindViewById3;
            DraweeTextView draweeTextViewFindViewById = view.findViewById(2131368062);
            i.e(draweeTextViewFindViewById, "itemView.findViewById(R.id.tv_title)");
            this.h = draweeTextViewFindViewById;
            DraweeTextView draweeTextViewFindViewById2 = view.findViewById(2131367581);
            i.e(draweeTextViewFindViewById2, "itemView.findViewById(R.id.tv_match_tips)");
            this.i = draweeTextViewFindViewById2;
            AppCompatTextView appCompatTextViewFindViewById = view.findViewById(2131368069);
            i.e(appCompatTextViewFindViewById, "itemView.findViewById(R.id.tv_title_find)");
            this.j = appCompatTextViewFindViewById;
            RemoteImageView remoteImageViewFindViewById = view.findViewById(2131364201);
            i.e(remoteImageViewFindViewById, "itemView.findViewById(R.id.iv_edit_vehicle)");
            this.k = remoteImageViewFindViewById;
        }

        public static void X(VehicleHolder vehicleHolder, b bVar, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1542507737")) {
                iSurgeon.surgeon$dispatch("-1542507737", new Object[]{vehicleHolder, bVar, view});
                return;
            }
            i.f(vehicleHolder, "this$0");
            i.f(bVar, "$vm");
            Nav.d(((RecyclerView.ViewHolder) vehicleHolder).itemView.getContext()).z(bVar.a1());
        }

        public static void Y(VehicleHolder vehicleHolder, b bVar, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "255395085")) {
                iSurgeon.surgeon$dispatch("255395085", new Object[]{vehicleHolder, bVar, view});
                return;
            }
            i.f(vehicleHolder, "this$0");
            i.f(bVar, "$vm");
            Nav.d(((RecyclerView.ViewHolder) vehicleHolder).itemView.getContext()).z(bVar.a1());
        }

        public static void Z(VehicleHolder vehicleHolder, b bVar, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2016072660")) {
                iSurgeon.surgeon$dispatch("-2016072660", new Object[]{vehicleHolder, bVar, view});
                return;
            }
            i.f(vehicleHolder, "this$0");
            i.f(bVar, "$vm");
            Nav.d(((RecyclerView.ViewHolder) vehicleHolder).itemView.getContext()).z(bVar.V0());
        }

        @Override // com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder
        public final void V(dt.a aVar) {
            String strU0;
            SkuStateManager skuStateManagerX2;
            b bVar = (b) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1358552633")) {
                iSurgeon.surgeon$dispatch("1358552633", new Object[]{this, bVar});
                return;
            }
            if (bVar == null) {
                return;
            }
            boolean zA = i.a(bVar.Z0(), "wait_select");
            LinearLayout linearLayout = this.g;
            LinearLayout linearLayout2 = this.f;
            LinearLayout linearLayout3 = this.e;
            if (zA) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-957562026")) {
                    iSurgeon2.surgeon$dispatch("-957562026", new Object[]{this, bVar});
                } else {
                    linearLayout3.setVisibility(0);
                    linearLayout2.setVisibility(8);
                    linearLayout.setVisibility(8);
                    String strX0 = bVar.X0();
                    DraweeTextView draweeTextView = this.h;
                    draweeTextView.setText(a0(draweeTextView.getLineHeight(), strX0));
                    linearLayout3.setOnClickListener(new f(this, bVar, 1));
                }
            } else {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "986536541")) {
                    iSurgeon3.surgeon$dispatch("986536541", new Object[]{this, bVar});
                } else {
                    linearLayout3.setVisibility(8);
                    linearLayout2.setVisibility(0);
                    String strX1 = bVar.X0();
                    DraweeTextView draweeTextView2 = this.i;
                    draweeTextView2.setText(a0(draweeTextView2.getLineHeight(), strX1));
                    this.k.load(bVar.Y0());
                    linearLayout2.setOnClickListener(new com.aliexpress.android.aeaicart.ui.floor.b(this, bVar, 3));
                    if (bVar.W0() || (strU0 = bVar.U0()) == null || strU0.length() == 0) {
                        linearLayout.setVisibility(8);
                    } else {
                        linearLayout.setVisibility(0);
                        this.j.setText(bVar.U0());
                        linearLayout.setOnClickListener(new t(this, bVar, 2));
                    }
                }
            }
            AIProductDetailViewModel aIProductDetailViewModelN0 = bVar.N0();
            if (aIProductDetailViewModelN0 == null || (skuStateManagerX2 = aIProductDetailViewModelN0.X2()) == null) {
                return;
            }
            skuStateManagerX2.S(bVar.T0());
        }

        public final SpannableStringBuilder a0(int i, String str) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-581628946")) {
                return (SpannableStringBuilder) iSurgeon.surgeon$dispatch("-581628946", new Object[]{this, str, Integer.valueOf(i)});
            }
            try {
                if (str == null) {
                    return new SpannableStringBuilder();
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(Html.fromHtml(str));
                ImageSpan[] imageSpanArr = (ImageSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ImageSpan.class);
                i.e(imageSpanArr, "images");
                for (ImageSpan imageSpan : imageSpanArr) {
                    i.e(imageSpan, "image");
                    b0(spannableStringBuilder, imageSpan, i, i);
                }
                obj = Result.constructor-impl(spannableStringBuilder);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                if (Result.isFailure-impl(obj)) {
                    obj = spannableStringBuilder2;
                }
                return (SpannableStringBuilder) obj;
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
        }

        public final void b0(SpannableStringBuilder spannableStringBuilder, ImageSpan imageSpan, int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2070770057")) {
                iSurgeon.surgeon$dispatch("2070770057", new Object[]{this, spannableStringBuilder, imageSpan, Integer.valueOf(i), Integer.valueOf(i2)});
            } else {
                spannableStringBuilder.setSpan(new v50.a(imageSpan.getSource(), i, i2), spannableStringBuilder.getSpanStart(imageSpan), spannableStringBuilder.getSpanEnd(imageSpan), spannableStringBuilder.getSpanFlags(imageSpan));
                spannableStringBuilder.removeSpan(imageSpan);
            }
        }
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1137671981")) {
            return (VehicleHolder) iSurgeon.surgeon$dispatch("1137671981", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131560982, viewGroup, viewGroup, "parent", false);
        i.e(viewB, "itemView");
        return new VehicleHolder(viewB);
    }
}
