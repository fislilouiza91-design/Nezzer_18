package com.aliexpress.android.aeaicart.ui.floor;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aeaicart.types.beans.Content;
import com.aliexpress.android.aeaicart.types.beans.Title;
import com.aliexpress.android.aeaicart.types.summary.PriceBlockItem;
import com.aliexpress.android.aeaicart.types.summary.SummaryItemInfo;
import com.aliexpress.android.aeaicart.types.summary.SummaryLineItem;
import com.aliexpress.android.aeaicart.ui.base.CartBaseComponent;
import com.aliexpress.android.aeaicart.ui.widget.TagView;
import com.aliexpress.android.aeaicart.ui.widget.summary.ChoiceSummaryInfoLayout;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SummaryTabComponent extends CartBaseComponent<com.aliexpress.android.aeaicart.viewmodel.floor.j> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/floor/SummaryTabComponent$SummaryTabVH;", "Lcom/aliexpress/android/aeaicart/ui/base/CartBaseComponent$CartBaseViewHolder;", "Lcom/aliexpress/android/aeaicart/viewmodel/floor/j;", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public final class SummaryTabVH extends CartBaseComponent.CartBaseViewHolder<com.aliexpress.android.aeaicart.viewmodel.floor.j> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final TagView b;
        public final ViewGroup c;
        public final ViewGroup d;
        public final TextView e;
        public final ViewGroup f;

        public SummaryTabVH(@NotNull View view) {
            super(view);
            this.b = (TagView) view.findViewById(2131368031);
            this.c = (ViewGroup) view.findViewById(2131368487);
            this.d = (ViewGroup) view.findViewById(2131368488);
            this.e = (TextView) view.findViewById(2131364217);
            this.f = (ViewGroup) view.findViewById(2131368471);
        }

        public static void X(SummaryTabVH summaryTabVH, com.aliexpress.android.aeaicart.viewmodel.floor.j jVar, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1914624371")) {
                iSurgeon.surgeon$dispatch("-1914624371", new Object[]{summaryTabVH, jVar, view});
                return;
            }
            kotlin.jvm.internal.i.f(summaryTabVH, "this$0");
            kotlin.jvm.internal.i.f(jVar, "$vm");
            ViewGroup viewGroup = summaryTabVH.f;
            int visibility = viewGroup.getVisibility();
            ViewGroup viewGroup2 = summaryTabVH.c;
            TextView textView = summaryTabVH.e;
            if (visibility == 0) {
                viewGroup.setVisibility(8);
                textView.setText(((RecyclerView.ViewHolder) summaryTabVH).itemView.getContext().getResources().getString(2131888233));
                textView.setContentDescription("Expand");
                viewGroup2.setContentDescription("Expand");
                return;
            }
            viewGroup.setVisibility(0);
            textView.setText(((RecyclerView.ViewHolder) summaryTabVH).itemView.getContext().getResources().getString(2131888250));
            textView.setContentDescription("Collapse");
            viewGroup2.setContentDescription("Collapse");
            summaryTabVH.Y(jVar);
        }

        public final void Y(com.aliexpress.android.aeaicart.viewmodel.floor.j jVar) {
            List<PriceBlockItem> priceBlockList;
            List<PriceBlockItem> priceBlockList2;
            PriceBlockItem priceBlockItem;
            List<SummaryLineItem> summaryLines;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1739302088")) {
                iSurgeon.surgeon$dispatch("-1739302088", new Object[]{this, jVar});
                return;
            }
            Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
            kotlin.jvm.internal.i.e(context, "itemView.context");
            ChoiceSummaryInfoLayout choiceSummaryInfoLayout = new ChoiceSummaryInfoLayout(context);
            JSONObject fields = jVar.getData().getFields();
            SummaryItemInfo summaryItemInfoA = fields != null ? SummaryItemInfo.INSTANCE.a(fields) : null;
            if (summaryItemInfoA != null && (priceBlockList2 = summaryItemInfoA.getPriceBlockList()) != null && (priceBlockItem = (PriceBlockItem) y.I(priceBlockList2)) != null && (summaryLines = priceBlockItem.getSummaryLines()) != null) {
                summaryLines.remove(0);
            }
            if (summaryItemInfoA != null && (priceBlockList = summaryItemInfoA.getPriceBlockList()) != null) {
                for (PriceBlockItem priceBlockItem2 : priceBlockList) {
                    if (priceBlockItem2 != null) {
                        priceBlockItem2.setChosenCartLines(null);
                    }
                }
            }
            choiceSummaryInfoLayout.setData(summaryItemInfoA);
            ViewGroup viewGroup = this.f;
            viewGroup.removeAllViews();
            viewGroup.addView(choiceSummaryInfoLayout);
        }

        @Override // com.aliexpress.android.aeaicart.ui.base.CartBaseComponent.CartBaseViewHolder, com.aliexpress.anc.core.container.vh.ANCHolder
        /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
        public final void onBind(@Nullable com.aliexpress.android.aeaicart.viewmodel.floor.j jVar) {
            List<PriceBlockItem> priceBlockList;
            PriceBlockItem priceBlockItem;
            List<SummaryLineItem> summaryLines;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2133520113")) {
                iSurgeon.surgeon$dispatch("-2133520113", new Object[]{this, jVar});
                return;
            }
            super.onBind(jVar);
            if (jVar != null) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1900234406")) {
                    iSurgeon2.surgeon$dispatch("1900234406", new Object[]{this, jVar});
                    return;
                }
                ViewGroup viewGroup = this.d;
                viewGroup.removeAllViews();
                SummaryItemInfo summaryItemInfoA = SummaryItemInfo.INSTANCE.a(jVar.getData().getFields());
                if (summaryItemInfoA == null || (priceBlockList = summaryItemInfoA.getPriceBlockList()) == null || (priceBlockItem = (PriceBlockItem) y.J(0, priceBlockList)) == null || (summaryLines = priceBlockItem.getSummaryLines()) == null) {
                    return;
                }
                View viewA = ag0.i.a(viewGroup, 2131559453, viewGroup, false);
                SummaryLineItem summaryLineItem = (SummaryLineItem) y.J(0, summaryLines);
                if (summaryLineItem != null) {
                    Title title = summaryLineItem.getTitle();
                    wu.f fVar = wu.f.a;
                    if (title != null) {
                        TagView tagView = this.b;
                        kotlin.jvm.internal.i.e(tagView, "tvSummaryTitle");
                        fVar.d(tagView, title);
                    }
                    Content content = summaryLineItem.getContent();
                    if (content != null) {
                        TagView tagView2 = (TagView) viewA.findViewById(2131367211);
                        JSONObject jSONObjectA = wu.i.a.a();
                        String string = jSONObjectA != null ? jSONObjectA.getString(content.getCurrency()) : null;
                        String str = InitSecurityBridge.BLANK_STRING;
                        if (string == null) {
                            string = InitSecurityBridge.BLANK_STRING;
                        }
                        String formatPriceInfo = content.getFormatPriceInfo();
                        if (formatPriceInfo != null) {
                            str = formatPriceInfo;
                        }
                        vh0.d dVar = new vh0.d("shopCart", string, str);
                        if (dVar.g()) {
                            kotlin.jvm.internal.i.e(tagView2, "tvContent");
                            fVar.c(tagView2, content, dVar);
                        } else {
                            kotlin.jvm.internal.i.e(tagView2, "tvContent");
                            fVar.b(tagView2, content);
                        }
                    }
                }
                viewGroup.addView(viewA);
                int size = summaryLines.size();
                ViewGroup viewGroup2 = this.f;
                TextView textView = this.e;
                ViewGroup viewGroup3 = this.c;
                if (size <= 1) {
                    viewGroup3.setClickable(false);
                    viewGroup3.setOnClickListener(null);
                    viewGroup3.setContentDescription(null);
                    textView.setText(((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getString(2131888233));
                    textView.setVisibility(8);
                    viewGroup2.setVisibility(8);
                    return;
                }
                viewGroup3.setClickable(true);
                textView.setVisibility(0);
                if (kotlin.jvm.internal.i.a(jVar.b1(), Boolean.TRUE)) {
                    viewGroup2.setVisibility(0);
                    textView.setText(((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getString(2131888250));
                    textView.setContentDescription("Collapse");
                    viewGroup3.setContentDescription("Collapse");
                } else {
                    viewGroup2.setVisibility(8);
                    textView.setText(((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getString(2131888233));
                    textView.setContentDescription("Expand");
                    viewGroup3.setContentDescription("Expand");
                }
                if (viewGroup2.getVisibility() == 0) {
                    Y(jVar);
                }
                viewGroup3.setOnClickListener(new o(this, jVar, 0));
            }
        }
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-214906733")) {
            return (CartBaseComponent.CartBaseViewHolder) iSurgeon.surgeon$dispatch("-214906733", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131559452, viewGroup, viewGroup, "parent", false);
        kotlin.jvm.internal.i.e(viewB, "itemView");
        return new SummaryTabVH(viewB);
    }
}
