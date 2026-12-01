package su;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.simplecart.SimpleCartItemModel;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;
import dh0.f;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final List<SimpleCartItemModel> a;

    /* JADX INFO: renamed from: su.a$a, reason: collision with other inner class name */
    public static final class C0200a extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final AppCompatImageView a;

        public C0200a(@NotNull FrameLayout frameLayout, @NotNull AppCompatImageView appCompatImageView) {
            super(frameLayout);
            this.a = appCompatImageView;
        }

        @NotNull
        public final AppCompatImageView S() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1538892547") ? (AppCompatImageView) iSurgeon.surgeon$dispatch("-1538892547", new Object[]{this}) : this.a;
        }
    }

    public static final class b extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final RemoteImageView a;

        @NotNull
        public final TextView b;

        @NotNull
        public final TextView c;

        @NotNull
        public final TextView d;

        public b(@NotNull View view, @NotNull RemoteImageView remoteImageView, @NotNull TextView textView, @NotNull TextView textView2, @NotNull TextView textView3) {
            super(view);
            this.a = remoteImageView;
            this.b = textView;
            this.c = textView2;
            this.d = textView3;
        }

        @NotNull
        public final RemoteImageView S() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1544159888") ? (RemoteImageView) iSurgeon.surgeon$dispatch("-1544159888", new Object[]{this}) : this.a;
        }

        @NotNull
        public final TextView T() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-644277181") ? (TextView) iSurgeon.surgeon$dispatch("-644277181", new Object[]{this}) : this.d;
        }

        @NotNull
        public final TextView U() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-851771217") ? (TextView) iSurgeon.surgeon$dispatch("-851771217", new Object[]{this}) : this.c;
        }

        @NotNull
        public final TextView V() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1184532012") ? (TextView) iSurgeon.surgeon$dispatch("-1184532012", new Object[]{this}) : this.b;
        }
    }

    public static final class c extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final TextView a;

        public c(@NotNull LinearLayout linearLayout, @NotNull TextView textView) {
            super(linearLayout);
            this.a = textView;
        }

        @NotNull
        public final TextView S() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "470505931") ? (TextView) iSurgeon.surgeon$dispatch("470505931", new Object[]{this}) : this.a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(@NotNull List<? extends SimpleCartItemModel> list) {
        i.f(list, "items");
        this.a = list;
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "51535946") ? ((Integer) iSurgeon.surgeon$dispatch("51535946", new Object[]{this})).intValue() : this.a.size();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final int getItemViewType(int i) throws NoWhenBranchMatchedException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1189992975")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1189992975", new Object[]{this, Integer.valueOf(i)})).intValue();
        }
        SimpleCartItemModel simpleCartItemModel = this.a.get(i);
        if (simpleCartItemModel instanceof SimpleCartItemModel.ProductItemModel) {
            return 0;
        }
        if (simpleCartItemModel instanceof SimpleCartItemModel.PlaceholderItemModel) {
            return 1;
        }
        if (simpleCartItemModel instanceof SimpleCartItemModel.TitleItemModel) {
            return 2;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void onBindViewHolder(@NotNull RecyclerView.ViewHolder viewHolder, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2063011439")) {
            iSurgeon.surgeon$dispatch("2063011439", new Object[]{this, viewHolder, Integer.valueOf(i)});
            return;
        }
        i.f(viewHolder, "holder");
        SimpleCartItemModel simpleCartItemModel = this.a.get(i);
        if (simpleCartItemModel instanceof SimpleCartItemModel.ProductItemModel) {
            b bVar = (b) viewHolder;
            SimpleCartItemModel.ProductItemModel productItemModel = (SimpleCartItemModel.ProductItemModel) simpleCartItemModel;
            String imgUrl = productItemModel.getImgUrl();
            if (imgUrl != null && imgUrl.length() != 0) {
                bVar.S().load(productItemModel.getImgUrl());
            }
            bVar.V().setText(productItemModel.getTitle());
            bVar.U().setText(productItemModel.getStoreName());
            bVar.T().setText(productItemModel.getPrice());
            return;
        }
        if (!(simpleCartItemModel instanceof SimpleCartItemModel.PlaceholderItemModel)) {
            if (simpleCartItemModel instanceof SimpleCartItemModel.TitleItemModel) {
                c cVar = (c) viewHolder;
                cVar.S().setText(com.aliexpress.htmlspannable.a.a(cVar.S(), ((SimpleCartItemModel.TitleItemModel) simpleCartItemModel).getTitle()));
                return;
            }
            return;
        }
        C0200a c0200a = (C0200a) viewHolder;
        SimpleCartItemModel.PlaceholderItemModel placeholderItemModel = (SimpleCartItemModel.PlaceholderItemModel) simpleCartItemModel;
        ((RecyclerView.ViewHolder) c0200a).itemView.setLayoutParams(new RecyclerView.LayoutParams(-1, placeholderItemModel.getHeightInPx()));
        if (!placeholderItemModel.getUseImg()) {
            c0200a.S().setVisibility(8);
        } else {
            c0200a.S().setVisibility(0);
            c0200a.S().setImageResource(f.d() ? 2131231507 : 2131231506);
        }
    }

    @NotNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "972404839")) {
            return (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("972404839", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        i.f(viewGroup, "parent");
        Context context = viewGroup.getContext();
        if (i == 0) {
            View viewA = nu.a.a(nu.a.a, viewGroup);
            if (viewA == null) {
                viewA = LayoutInflater.from(context).inflate(2131559527, viewGroup, false);
            }
            View view = viewA;
            RemoteImageView remoteImageViewFindViewById = view.findViewById(2131362607);
            TextView textView = (TextView) view.findViewById(2131367764);
            TextView textView2 = (TextView) view.findViewById(2131367941);
            TextView textView3 = (TextView) view.findViewById(2131367744);
            i.e(remoteImageViewFindViewById, "imgView");
            i.e(textView, "tvTitle");
            i.e(textView2, "tvSku");
            i.e(textView3, "tvPrice");
            return new b(view, remoteImageViewFindViewById, textView, textView2, textView3);
        }
        if (i == 1) {
            int color = Color.parseColor(f.d() ? "#0A0A0A" : "#f5f5f5");
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            AppCompatImageView appCompatImageView = new AppCompatImageView(context);
            appCompatImageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            appCompatImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            appCompatImageView.setBackgroundColor(color);
            f.j(frameLayout);
            frameLayout.setBackgroundColor(color);
            frameLayout.addView(appCompatImageView);
            return new C0200a(frameLayout, appCompatImageView);
        }
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, com.aliexpress.service.utils.a.a(context, 48.0f)));
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(com.aliexpress.service.utils.a.a(context, 16.0f), 0, com.aliexpress.service.utils.a.a(context, 16.0f), 0);
        View appCompatImageView2 = new AppCompatImageView(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(com.aliexpress.service.utils.a.a(context, 20.0f), com.aliexpress.service.utils.a.a(context, 20.0f));
        layoutParams.setMarginEnd(com.aliexpress.service.utils.a.a(context, 12.0f));
        appCompatImageView2.setLayoutParams(layoutParams);
        appCompatImageView2.setImageResource(2131233488);
        TextView textView4 = new TextView(context);
        textView4.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        textView4.setTextSize(16.0f);
        textView4.setTextColor(AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR);
        textView4.setGravity(16);
        linearLayout.addView(appCompatImageView2);
        linearLayout.addView(textView4);
        return new c(linearLayout, textView4);
    }
}
