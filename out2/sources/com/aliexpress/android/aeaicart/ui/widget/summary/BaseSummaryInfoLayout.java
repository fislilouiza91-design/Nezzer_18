package com.aliexpress.android.aeaicart.ui.widget.summary;

import aa0.z0;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.global.payment.ui.viewholder2.s0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.beans.Content;
import com.aliexpress.android.aeaicart.types.beans.Title;
import com.aliexpress.android.aeaicart.types.summary.ChosenCartLineItem;
import com.aliexpress.android.aeaicart.types.summary.PriceBlockItem;
import com.aliexpress.android.aeaicart.types.summary.SummaryItemInfo;
import com.aliexpress.android.aeaicart.types.summary.SummaryLineItem;
import com.aliexpress.android.aeaicart.ui.widget.TagView;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\b&\u0018\u0000 \"2\u00020\u0001:\u000f#$%\u0016\u001d&'()*+,-./B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u001c\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010!\u001a\u00020\t8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u00060"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/widget/summary/BaseSummaryInfoLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/aliexpress/android/aeaicart/types/summary/SummaryItemInfo;", "summaryInfo", "Lkotlin/l;", "setData", "(Lcom/aliexpress/android/aeaicart/types/summary/SummaryItemInfo;)V", InitSecurityBridge.BLANK_STRING, "title", "onTitleChange", "(Ljava/lang/String;)V", "Lcom/aliexpress/android/aeaicart/ui/widget/summary/BaseSummaryInfoLayout$e;", "d", "Lcom/aliexpress/android/aeaicart/ui/widget/summary/BaseSummaryInfoLayout$e;", "getExtraDiscountTrackListener", "()Lcom/aliexpress/android/aeaicart/ui/widget/summary/BaseSummaryInfoLayout$e;", "setExtraDiscountTrackListener", "(Lcom/aliexpress/android/aeaicart/ui/widget/summary/BaseSummaryInfoLayout$e;)V", "extraDiscountTrackListener", "e", "I", "getLayoutId", "()I", "layoutId", "Companion", "a", "b", "c", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class BaseSummaryInfoLayout extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int EMPTY_VIEW_TYPE = -1;
    public static final int SUMMARY_DIVIDER_VIEW_TYPE = 3;
    public static final int SUMMARY_PRICE_ITEM_VIEW_TYPE = 1;
    public static final int SUMMARY_SELLER_LOCALIZE_VIEW_TYPE = 2;
    public static final int SUMMARY_SKU_IMG_TYPE = 4;
    public static final int SUMMARY_TIPS_VIEW_TYPE = 0;

    @NotNull
    public final RecyclerView a;

    @NotNull
    public final Context b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public e extraDiscountTrackListener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int layoutId;

    public static final class a extends RecyclerView.Adapter<i> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final ArrayList a;
        public final boolean b;

        @Nullable
        public final e c;

        public a(@NotNull ArrayList arrayList, boolean z, @Nullable e eVar) {
            this.a = arrayList;
            this.b = z;
            this.c = eVar;
        }

        public final int getItemCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1513911466") ? ((Integer) iSurgeon.surgeon$dispatch("-1513911466", new Object[]{this})).intValue() : this.a.size();
        }

        public final int getItemViewType(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-102831363") ? ((Integer) iSurgeon.surgeon$dispatch("-102831363", new Object[]{this, Integer.valueOf(i)})).intValue() : ((j) this.a.get(i)).b();
        }

        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            i iVar = (i) viewHolder;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "451553154")) {
                iSurgeon.surgeon$dispatch("451553154", new Object[]{this, iVar, Integer.valueOf(i)});
                return;
            }
            kotlin.jvm.internal.i.f(iVar, "holder");
            if (iVar instanceof f) {
                ((f) iVar).V(this.c);
            }
            iVar.S((j) this.a.get(i), this.b);
        }

        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1556867980")) {
                return (i) iSurgeon.surgeon$dispatch("-1556867980", new Object[]{this, viewGroup, Integer.valueOf(i)});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            if (i == 0) {
                View viewInflate = layoutInflaterFrom.inflate(2131559475, viewGroup, false);
                kotlin.jvm.internal.i.e(viewInflate, "inflater.inflate(R.layou…tips_item, parent, false)");
                return new o(viewInflate);
            }
            if (i == 1) {
                View viewInflate2 = layoutInflaterFrom.inflate(2131559473, viewGroup, false);
                kotlin.jvm.internal.i.e(viewInflate2, "inflater.inflate(R.layou…em_layout, parent, false)");
                return new f(viewInflate2);
            }
            if (i == 2) {
                View viewInflate3 = layoutInflaterFrom.inflate(2131559474, viewGroup, false);
                kotlin.jvm.internal.i.e(viewInflate3, "inflater.inflate(R.layou…lize_item, parent, false)");
                return new g(viewInflate3);
            }
            if (i == 3) {
                View viewInflate4 = layoutInflaterFrom.inflate(2131559470, viewGroup, false);
                kotlin.jvm.internal.i.e(viewInflate4, "inflater.inflate(R.layou…ider_item, parent, false)");
                return new c(viewInflate4);
            }
            if (i != 4) {
                View viewInflate5 = layoutInflaterFrom.inflate(2131559471, viewGroup, false);
                kotlin.jvm.internal.i.e(viewInflate5, "inflater.inflate(R.layou…mpty_item, parent, false)");
                return new d(viewInflate5);
            }
            HorizontalScrollView horizontalScrollView = new HorizontalScrollView(viewGroup.getContext());
            horizontalScrollView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            return new h(horizontalScrollView);
        }
    }

    public static final class c extends i {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.android.aeaicart.ui.widget.summary.BaseSummaryInfoLayout.i
        public final void S(@NotNull j jVar, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1951306197")) {
                iSurgeon.surgeon$dispatch("1951306197", new Object[]{this, jVar, Boolean.valueOf(z)});
                return;
            }
            kotlin.jvm.internal.i.f(jVar, "summaryData");
            if (jVar.a() instanceof k) {
                Object objA = jVar.a();
                kotlin.jvm.internal.i.d(objA, "null cannot be cast to non-null type com.aliexpress.android.aeaicart.ui.widget.summary.BaseSummaryInfoLayout.SummaryDividerItemData");
                k kVar = (k) objA;
                ViewGroup.LayoutParams layoutParams = ((RecyclerView.ViewHolder) this).itemView.getLayoutParams();
                if (layoutParams == null) {
                    return;
                }
                layoutParams.height = com.aliexpress.service.utils.a.a(((RecyclerView.ViewHolder) this).itemView.getContext(), kVar.a());
            }
        }
    }

    public static final class d extends i {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.android.aeaicart.ui.widget.summary.BaseSummaryInfoLayout.i
        public final void S(@NotNull j jVar, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-946724639")) {
                iSurgeon.surgeon$dispatch("-946724639", new Object[]{this, jVar, Boolean.valueOf(z)});
            } else {
                kotlin.jvm.internal.i.f(jVar, "summaryData");
            }
        }
    }

    public interface e {
        void a(boolean z);

        void b();
    }

    public static final class f extends i {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final ViewGroup a;

        @NotNull
        public final TagView b;

        @NotNull
        public final TagView c;

        @NotNull
        public final TextView d;

        @NotNull
        public final LinearLayout e;

        @Nullable
        public e f;

        public f(@NotNull View view) {
            super(view);
            View viewFindViewById = view.findViewById(2131368472);
            kotlin.jvm.internal.i.e(viewFindViewById, "v.findViewById(R.id.view…ary_price_item_container)");
            this.a = (ViewGroup) viewFindViewById;
            Object objFindViewById = view.findViewById(2131367541);
            kotlin.jvm.internal.i.e(objFindViewById, "v.findViewById(R.id.tv_left_with_tag)");
            this.b = (TagView) objFindViewById;
            Object objFindViewById2 = view.findViewById(2131367846);
            kotlin.jvm.internal.i.e(objFindViewById2, "v.findViewById(R.id.tv_right)");
            this.c = (TagView) objFindViewById2;
            View viewFindViewById2 = view.findViewById(2131364278);
            kotlin.jvm.internal.i.e(viewFindViewById2, "v.findViewById(R.id.iv_item_expand_img)");
            this.d = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(2131368346);
            kotlin.jvm.internal.i.e(viewFindViewById3, "v.findViewById(R.id.view…iscount_expand_container)");
            this.e = (LinearLayout) viewFindViewById3;
        }

        public static void T(SummaryLineItem summaryLineItem, f fVar, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1807832339")) {
                iSurgeon.surgeon$dispatch("-1807832339", new Object[]{summaryLineItem, fVar, view});
                return;
            }
            kotlin.jvm.internal.i.f(fVar, "this$0");
            boolean zIsDetailExpand = summaryLineItem.isDetailExpand();
            TextView textView = fVar.d;
            LinearLayout linearLayout = fVar.e;
            if (zIsDetailExpand) {
                linearLayout.setVisibility(8);
                textView.setText(((RecyclerView.ViewHolder) fVar).itemView.getContext().getResources().getString(2131888413));
                summaryLineItem.setDetailExpand(false);
                linearLayout.removeAllViews();
                e eVar = fVar.f;
                if (eVar != null) {
                    eVar.a(false);
                    return;
                }
                return;
            }
            linearLayout.setVisibility(0);
            textView.setText(((RecyclerView.ViewHolder) fVar).itemView.getContext().getResources().getString(2131888423));
            summaryLineItem.setDetailExpand(true);
            fVar.U(linearLayout, summaryLineItem.getChildren());
            e eVar2 = fVar.f;
            if (eVar2 != null) {
                eVar2.a(true);
            }
            e eVar3 = fVar.f;
            if (eVar3 != null) {
                eVar3.b();
            }
        }

        @Override // com.aliexpress.android.aeaicart.ui.widget.summary.BaseSummaryInfoLayout.i
        public final void S(@NotNull j jVar, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1916522770")) {
                iSurgeon.surgeon$dispatch("1916522770", new Object[]{this, jVar, Boolean.valueOf(z)});
                return;
            }
            kotlin.jvm.internal.i.f(jVar, "summaryData");
            if (jVar.a() instanceof l) {
                Object objA = jVar.a();
                kotlin.jvm.internal.i.d(objA, "null cannot be cast to non-null type com.aliexpress.android.aeaicart.ui.widget.summary.BaseSummaryInfoLayout.SummaryPriceItemData");
                SummaryLineItem summaryLineItemA = ((l) objA).a();
                if (summaryLineItemA != null) {
                    Title title = summaryLineItemA.getTitle();
                    wu.f fVar = wu.f.a;
                    if (title != null) {
                        fVar.d(this.b, title);
                    }
                    Content content = summaryLineItemA.getContent();
                    if (content != null) {
                        fVar.b(this.c, content);
                    }
                    List<SummaryLineItem> children = summaryLineItemA.getChildren();
                    LinearLayout linearLayout = this.e;
                    TextView textView = this.d;
                    if (children == null || children.isEmpty()) {
                        textView.setVisibility(z ? 4 : 8);
                        linearLayout.setVisibility(8);
                        return;
                    }
                    textView.setVisibility(0);
                    this.a.setOnClickListener(new s0(summaryLineItemA, this, 2));
                    if (!summaryLineItemA.isDetailExpand()) {
                        linearLayout.setVisibility(8);
                        textView.setText(((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getString(2131888413));
                        return;
                    }
                    linearLayout.setVisibility(0);
                    textView.setText(((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getString(2131888423));
                    U(linearLayout, summaryLineItemA.getChildren());
                    e eVar = this.f;
                    if (eVar != null) {
                        eVar.b();
                    }
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v4, types: [android.view.View, com.aliexpress.android.aeaicart.ui.widget.TagView] */
        /* JADX WARN: Type inference failed for: r4v2, types: [android.view.View, com.aliexpress.android.aeaicart.ui.widget.TagView] */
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
        public final void U(LinearLayout linearLayout, List list) {
            List list2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-372376893")) {
                iSurgeon.surgeon$dispatch("-372376893", new Object[]{this, list, linearLayout});
                return;
            }
            if (linearLayout == null || (list2 = list) == null || list2.isEmpty()) {
                return;
            }
            linearLayout.removeAllViews();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                SummaryLineItem summaryLineItem = (SummaryLineItem) it.next();
                View viewInflate = LayoutInflater.from(linearLayout.getContext()).inflate(2131559468, (ViewGroup) linearLayout, false);
                ?? r3 = (TagView) viewInflate.findViewById(2131368014);
                ?? r4 = (TagView) viewInflate.findViewById(2131368015);
                r3.setVisibility(4);
                r4.setVisibility(4);
                if (summaryLineItem != null) {
                    Title title = summaryLineItem.getTitle();
                    wu.f fVar = wu.f.a;
                    if (title != null) {
                        r3.setVisibility(0);
                        fVar.d(r3, title);
                    }
                    Content content = summaryLineItem.getContent();
                    if (content != null) {
                        r4.setVisibility(0);
                        fVar.b(r4, content);
                    }
                }
                linearLayout.addView(viewInflate);
            }
        }

        public final void V(@Nullable e eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1208583718")) {
                iSurgeon.surgeon$dispatch("-1208583718", new Object[]{this, eVar});
            } else {
                this.f = eVar;
            }
        }
    }

    public static final class g extends i {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final TextView a;
        public final int b;

        public g(@NotNull View view) {
            super(view);
            View viewFindViewById = view.findViewById(2131367560);
            kotlin.jvm.internal.i.e(viewFindViewById, "v.findViewById(R.id.tv_localize_info)");
            this.a = (TextView) viewFindViewById;
            this.b = com.aliexpress.service.utils.a.a(view.getContext(), 4.0f);
        }

        @Override // com.aliexpress.android.aeaicart.ui.widget.summary.BaseSummaryInfoLayout.i
        public final void S(@NotNull j jVar, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2127322866")) {
                iSurgeon.surgeon$dispatch("2127322866", new Object[]{this, jVar, Boolean.valueOf(z)});
                return;
            }
            kotlin.jvm.internal.i.f(jVar, "summaryData");
            View view = ((RecyclerView.ViewHolder) this).itemView;
            int i = this.b;
            view.setPadding(0, i, 0, i);
            if (jVar.a() instanceof m) {
                Object objA = jVar.a();
                kotlin.jvm.internal.i.d(objA, "null cannot be cast to non-null type com.aliexpress.android.aeaicart.ui.widget.summary.BaseSummaryInfoLayout.SummarySellerLocalizeData");
                m mVar = (m) objA;
                TextView textView = this.a;
                textView.setVisibility(8);
                StringBuilder sb = new StringBuilder();
                String strB = mVar.b();
                if (strB != null && strB.length() != 0) {
                    textView.setVisibility(0);
                    sb.append(mVar.b());
                }
                String strA = mVar.a();
                if (strA == null || w.E(strA)) {
                    textView.setText(sb.toString());
                    return;
                }
                String strA2 = mVar.a();
                if (strA2 == null) {
                    strA2 = InitSecurityBridge.BLANK_STRING;
                }
                ArrayList arrayListI = r.i(new String[]{strA2});
                wu.f fVar = wu.f.a;
                Context context = textView.getContext();
                kotlin.jvm.internal.i.e(context, "tvLocalizeInfo.context");
                textView.setText(fVar.e(context, sb.toString(), arrayListI));
            }
        }
    }

    public static final class h extends i {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final LinearLayout a;

        public h(@NotNull HorizontalScrollView horizontalScrollView) {
            super(horizontalScrollView);
            LinearLayout linearLayout = new LinearLayout(((RecyclerView.ViewHolder) this).itemView.getContext());
            linearLayout.setOrientation(0);
            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            this.a = linearLayout;
            horizontalScrollView.addView(linearLayout);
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
        @Override // com.aliexpress.android.aeaicart.ui.widget.summary.BaseSummaryInfoLayout.i
        public final void S(@NotNull j jVar, boolean z) {
            char c;
            char c2;
            char c3;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1556802812")) {
                iSurgeon.surgeon$dispatch("-1556802812", new Object[]{this, jVar, Boolean.valueOf(z)});
                return;
            }
            kotlin.jvm.internal.i.f(jVar, "summaryData");
            LinearLayout linearLayout = this.a;
            linearLayout.removeAllViews();
            int iA = com.aliexpress.service.utils.a.a(linearLayout.getContext(), 80.0f);
            if (jVar.a() instanceof List) {
                Object objA = jVar.a();
                kotlin.jvm.internal.i.d(objA, "null cannot be cast to non-null type kotlin.collections.List<*>");
                ArrayList arrayList = new ArrayList();
                for (Object obj : (List) objA) {
                    if (obj instanceof ChosenCartLineItem) {
                        arrayList.add(obj);
                    }
                }
                int i = 0;
                for (Object obj2 : arrayList) {
                    int i2 = i + 1;
                    if (i < 0) {
                        r.l();
                        throw null;
                    }
                    ChosenCartLineItem chosenCartLineItem = (ChosenCartLineItem) obj2;
                    LinearLayout linearLayout2 = new LinearLayout(linearLayout.getContext());
                    linearLayout2.setOrientation(1);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iA, -2);
                    layoutParams.setMarginStart(com.aliexpress.service.utils.a.a(linearLayout.getContext(), 12.0f));
                    layoutParams.topMargin = com.aliexpress.service.utils.a.a(linearLayout.getContext(), 8.0f);
                    linearLayout2.setLayoutParams(layoutParams);
                    CardView cardView = new CardView(((RecyclerView.ViewHolder) this).itemView.getContext());
                    cardView.setLayoutParams(new LinearLayout.LayoutParams(iA, iA));
                    cardView.setRadius(12.0f);
                    cardView.setCardElevation(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                    View remoteImageView = new RemoteImageView(linearLayout.getContext());
                    remoteImageView.load(chosenCartLineItem.getSkuImageMix());
                    remoteImageView.cornerRadius(12);
                    remoteImageView.setLayoutParams(new FrameLayout.LayoutParams(iA, iA));
                    cardView.addView(remoteImageView);
                    View view = new View(((RecyclerView.ViewHolder) this).itemView.getContext());
                    view.setLayoutParams(new FrameLayout.LayoutParams(iA, iA));
                    try {
                        c = 2;
                        try {
                            view.setBackground(((RecyclerView.ViewHolder) this).itemView.getContext().getDrawable(2131231162));
                            Result.constructor-impl(kotlin.l.a);
                        } catch (Throwable th) {
                            th = th;
                            Result.constructor-impl(kotlin.g.a(th));
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        c = 2;
                    }
                    cardView.addView(view);
                    if (chosenCartLineItem.canDelete) {
                        TextView textView = new TextView(((RecyclerView.ViewHolder) this).itemView.getContext());
                        c2 = 3;
                        c3 = 0;
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(com.aliexpress.service.utils.a.a(linearLayout.getContext(), 24.0f), com.aliexpress.service.utils.a.a(linearLayout.getContext(), 24.0f));
                        layoutParams2.gravity = 8388693;
                        textView.setLayoutParams(layoutParams2);
                        try {
                            textView.setBackground(((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getDrawable(2131231406));
                            Result.constructor-impl(kotlin.l.a);
                        } catch (Throwable th3) {
                            Result.constructor-impl(kotlin.g.a(th3));
                        }
                        textView.setGravity(17);
                        textView.setTextColor(AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR);
                        cardView.addView(textView);
                    } else {
                        c2 = 3;
                        c3 = 0;
                    }
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "110272568")) {
                        Object objValueOf = Integer.valueOf(iA);
                        Object[] objArr = new Object[4];
                        objArr[c3] = this;
                        objArr[1] = chosenCartLineItem;
                        objArr[c] = cardView;
                        objArr[c2] = objValueOf;
                        iSurgeon2.surgeon$dispatch("110272568", objArr);
                    } else {
                        TextView textView2 = new TextView(((RecyclerView.ViewHolder) this).itemView.getContext());
                        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
                        layoutParams3.gravity = 80;
                        textView2.setLayoutParams(layoutParams3);
                        textView2.setBackgroundColor(Color.parseColor("#99000000"));
                        textView2.setEllipsize(TextUtils.TruncateAt.END);
                        textView2.setGravity(17);
                        textView2.setMaxLines(1);
                        textView2.setMinHeight(com.aliexpress.service.utils.a.a(textView2.getContext(), 20.0f));
                        textView2.setTextColor(-1);
                        textView2.setTextSize(9.0f);
                        String str = chosenCartLineItem.lowStockTip;
                        if (str == null || w.E(str)) {
                            textView2.setVisibility(8);
                        } else {
                            textView2.setText(chosenCartLineItem.lowStockTip);
                            textView2.setVisibility(0);
                        }
                        cardView.addView(textView2);
                    }
                    linearLayout2.addView(cardView);
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-1986687510")) {
                        Object[] objArr2 = new Object[3];
                        objArr2[0] = this;
                        objArr2[1] = chosenCartLineItem;
                        objArr2[c] = linearLayout2;
                        iSurgeon3.surgeon$dispatch("-1986687510", objArr2);
                    } else {
                        Context context = linearLayout2.getContext();
                        LinearLayout linearLayout3 = new LinearLayout(context);
                        linearLayout3.setOrientation(0);
                        linearLayout3.setGravity(16);
                        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams4.topMargin = com.aliexpress.service.utils.a.a(context, 6.0f);
                        linearLayout3.setLayoutParams(layoutParams4);
                        int color = Color.parseColor("#191919");
                        TextView textView3 = new TextView(context);
                        textView3.setText(chosenCartLineItem.retailPriceStr);
                        textView3.setTextSize(10.0f);
                        textView3.setMaxLines(1);
                        textView3.setEllipsize(TextUtils.TruncateAt.END);
                        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, -2);
                        layoutParams5.weight = 1.0f;
                        layoutParams5.setMarginEnd(com.aliexpress.service.utils.a.a(context, 8.0f));
                        textView3.setLayoutParams(layoutParams5);
                        textView3.getPaint().setFakeBoldText(true);
                        textView3.setTextColor(color);
                        TextView textView4 = new TextView(context);
                        textView4.setText(chosenCartLineItem.quantityStr);
                        textView4.setTextSize(10.0f);
                        textView4.setMaxLines(1);
                        textView4.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                        textView4.getPaint().setFakeBoldText(true);
                        textView4.setTextColor(color);
                        linearLayout3.addView(textView3);
                        linearLayout3.addView(textView4);
                        linearLayout2.addView(linearLayout3);
                    }
                    linearLayout.addView(linearLayout2);
                    i = i2;
                }
            }
        }
    }

    public static abstract class i extends RecyclerView.ViewHolder {
        public abstract void S(@NotNull j jVar, boolean z);
    }

    public static final class j {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public int a;

        @NotNull
        public Object b;

        @NotNull
        public final Object a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-850699438") ? iSurgeon.surgeon$dispatch("-850699438", new Object[]{this}) : this.b;
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-518986127") ? ((Integer) iSurgeon.surgeon$dispatch("-518986127", new Object[]{this})).intValue() : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-230675880")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-230675880", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof j) {
                    j jVar = (j) obj;
                    if (this.a == jVar.a && this.b.equals(jVar.b)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1688482289") ? ((Integer) iSurgeon.surgeon$dispatch("-1688482289", new Object[]{this})).intValue() : this.b.hashCode() + (this.a * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1744308779")) {
                return (String) iSurgeon.surgeon$dispatch("-1744308779", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("SummaryData(viewType=");
            sb.append(this.a);
            sb.append(", itemData=");
            return anet.channel.session.h.c(sb, this.b, ')');
        }
    }

    public static final class k {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final int a;

        public k(int i) {
            this.a = i;
        }

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "760477263") ? ((Integer) iSurgeon.surgeon$dispatch("760477263", new Object[]{this})).intValue() : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "37382418")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("37382418", new Object[]{this, obj})).booleanValue();
            }
            return this == obj || ((obj instanceof k) && this.a == ((k) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "537837769") ? ((Integer) iSurgeon.surgeon$dispatch("537837769", new Object[]{this})).intValue() : this.a;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2024436133") ? (String) iSurgeon.surgeon$dispatch("-2024436133", new Object[]{this}) : android.taobao.windvane.webview.c.a(new StringBuilder("SummaryDividerItemData(height="), this.a, ')');
        }
    }

    public static final class l {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public SummaryLineItem a;

        @Nullable
        public final SummaryLineItem a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1053041294") ? (SummaryLineItem) iSurgeon.surgeon$dispatch("-1053041294", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1662653022")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1662653022", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof l) {
                    l lVar = (l) obj;
                    lVar.getClass();
                    if (!this.a.equals(lVar.a)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "351626585") ? ((Integer) iSurgeon.surgeon$dispatch("351626585", new Object[]{this})).intValue() : this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1109040075")) {
                return (String) iSurgeon.surgeon$dispatch("1109040075", new Object[]{this});
            }
            return "SummaryPriceItemData(priceKey=, priceItem=" + this.a + ')';
        }
    }

    public static final class m {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public String a;
        public int b;

        @Nullable
        public String c;

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1748394518") ? (String) iSurgeon.surgeon$dispatch("-1748394518", new Object[]{this}) : this.c;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-489919433") ? (String) iSurgeon.surgeon$dispatch("-489919433", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-805603888")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-805603888", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof m)) {
                return false;
            }
            m mVar = (m) obj;
            return kotlin.jvm.internal.i.a(this.a, mVar.a) && this.b == mVar.b && kotlin.jvm.internal.i.a(this.c, mVar.c);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2058548857")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-2058548857", new Object[]{this})).intValue();
            }
            String str = this.a;
            int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.b) * 31;
            String str2 = this.c;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1907759453")) {
                return (String) iSurgeon.surgeon$dispatch("1907759453", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("SummarySellerLocalizeData(description=");
            sb.append(this.a);
            sb.append(", itemNum=");
            sb.append(this.b);
            sb.append(", countryIcon=");
            return z0.b(sb, this.c, ')');
        }
    }

    public static final class n {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public String a;

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "131644483") ? (String) iSurgeon.surgeon$dispatch("131644483", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1365366912")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1365366912", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof n) && kotlin.jvm.internal.i.a(this.a, ((n) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1600723767")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1600723767", new Object[]{this})).intValue();
            }
            String str = this.a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1734974893") ? (String) iSurgeon.surgeon$dispatch("1734974893", new Object[]{this}) : z0.b(new StringBuilder("SummaryTipsData(tips="), this.a, ')');
        }
    }

    public static final class o extends i {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final TextView a;

        public o(@NotNull View view) {
            super(view);
            View viewFindViewById = view.findViewById(2131368060);
            kotlin.jvm.internal.i.e(viewFindViewById, "v.findViewById(R.id.tv_tips_info)");
            this.a = (TextView) viewFindViewById;
        }

        @Override // com.aliexpress.android.aeaicart.ui.widget.summary.BaseSummaryInfoLayout.i
        public final void S(@NotNull j jVar, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1166387088")) {
                iSurgeon.surgeon$dispatch("1166387088", new Object[]{this, jVar, Boolean.valueOf(z)});
                return;
            }
            kotlin.jvm.internal.i.f(jVar, "summaryData");
            if (jVar.a() instanceof n) {
                Object objA = jVar.a();
                kotlin.jvm.internal.i.d(objA, "null cannot be cast to non-null type com.aliexpress.android.aeaicart.ui.widget.summary.BaseSummaryInfoLayout.SummaryTipsData");
                this.a.setText(((n) objA).a());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSummaryInfoLayout(@NotNull Context context) {
        super(context);
        kotlin.jvm.internal.i.f(context, "context");
        this.layoutId = 2131559469;
        LayoutInflater.from(getContext()).inflate(getLayoutId(), (ViewGroup) this, true);
        RecyclerView recyclerViewFindViewById = findViewById(2131366177);
        kotlin.jvm.internal.i.e(recyclerViewFindViewById, "findViewById(R.id.rv_summary_item_container)");
        this.a = recyclerViewFindViewById;
        this.b = context;
    }

    @Nullable
    public final e getExtraDiscountTrackListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-27768784") ? (e) iSurgeon.surgeon$dispatch("-27768784", new Object[]{this}) : this.extraDiscountTrackListener;
    }

    public int getLayoutId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1722230303") ? ((Integer) iSurgeon.surgeon$dispatch("1722230303", new Object[]{this})).intValue() : this.layoutId;
    }

    public void onTitleChange(@Nullable String title) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-755765304")) {
            iSurgeon.surgeon$dispatch("-755765304", new Object[]{this, title});
        }
    }

    public final void setData(@Nullable SummaryItemInfo summaryInfo) {
        int i2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1249305234")) {
            iSurgeon.surgeon$dispatch("1249305234", new Object[]{this, summaryInfo});
            return;
        }
        RecyclerView recyclerView = this.a;
        recyclerView.removeAllViews();
        if (summaryInfo != null) {
            onTitleChange(summaryInfo.getTitle());
            ArrayList arrayList = new ArrayList();
            String tip = summaryInfo.getTip();
            if (tip != null && tip.length() != 0) {
                String tip2 = summaryInfo.getTip();
                n nVar = new n();
                nVar.a = tip2;
                j jVar = new j();
                jVar.a = 0;
                jVar.b = nVar;
                arrayList.add(jVar);
            }
            List<PriceBlockItem> priceBlockList = summaryInfo.getPriceBlockList();
            if (priceBlockList != null) {
                for (Object obj : priceBlockList) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        r.l();
                        throw null;
                    }
                    PriceBlockItem priceBlockItem = (PriceBlockItem) obj;
                    if (priceBlockItem != null) {
                        String title = priceBlockItem.getTitle();
                        if (title != null && title.length() != 0) {
                            String title2 = priceBlockItem.getTitle();
                            int itemNum = priceBlockItem.getItemNum();
                            String icon = priceBlockItem.getIcon();
                            m mVar = new m();
                            mVar.a = title2;
                            mVar.b = itemNum;
                            mVar.c = icon;
                            j jVar2 = new j();
                            jVar2.a = 2;
                            jVar2.b = mVar;
                            arrayList.add(jVar2);
                        }
                        List<ChosenCartLineItem> chosenCartLines = priceBlockItem.getChosenCartLines();
                        if (chosenCartLines != null) {
                            j jVar3 = new j();
                            jVar3.a = 4;
                            jVar3.b = chosenCartLines;
                            arrayList.add(jVar3);
                        }
                        List<SummaryLineItem> summaryLines = priceBlockItem.getSummaryLines();
                        if (summaryLines != null) {
                            for (SummaryLineItem summaryLineItem : summaryLines) {
                                if (summaryLineItem != null) {
                                    if (summaryLineItem.getDisplayTopDivider()) {
                                        k kVar = new k(1);
                                        j jVar4 = new j();
                                        jVar4.a = 3;
                                        jVar4.b = kVar;
                                        arrayList.add(jVar4);
                                    }
                                    l lVar = new l();
                                    lVar.a = summaryLineItem;
                                    j jVar5 = new j();
                                    jVar5.a = 1;
                                    jVar5.b = lVar;
                                    arrayList.add(jVar5);
                                    List<SummaryLineItem> children = summaryLineItem.getChildren();
                                    if (children != null && !children.isEmpty()) {
                                        this.c = true;
                                    }
                                }
                            }
                        }
                    }
                    if (i2 >= 0 && i2 < priceBlockList.size() - 1) {
                        k kVar2 = new k(8);
                        j jVar6 = new j();
                        jVar6.a = 3;
                        jVar6.b = kVar2;
                        arrayList.add(jVar6);
                    }
                    i2 = i3;
                }
                recyclerView.setLayoutManager(new LinearLayoutManager(this.b));
                recyclerView.setAdapter(new a(arrayList, this.c, this.extraDiscountTrackListener));
                RecyclerView.Adapter adapter = recyclerView.getAdapter();
                if (adapter != null) {
                    adapter.notifyDataSetChanged();
                }
            }
        }
    }

    public final void setExtraDiscountTrackListener(@Nullable e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1941720140")) {
            iSurgeon.surgeon$dispatch("-1941720140", new Object[]{this, eVar});
        } else {
            this.extraDiscountTrackListener = eVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSummaryInfoLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        this.layoutId = 2131559469;
        LayoutInflater.from(getContext()).inflate(getLayoutId(), (ViewGroup) this, true);
        RecyclerView recyclerViewFindViewById = findViewById(2131366177);
        kotlin.jvm.internal.i.e(recyclerViewFindViewById, "findViewById(R.id.rv_summary_item_container)");
        this.a = recyclerViewFindViewById;
        this.b = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSummaryInfoLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        kotlin.jvm.internal.i.f(context, "context");
        this.layoutId = 2131559469;
        LayoutInflater.from(getContext()).inflate(getLayoutId(), (ViewGroup) this, true);
        RecyclerView recyclerViewFindViewById = findViewById(2131366177);
        kotlin.jvm.internal.i.e(recyclerViewFindViewById, "findViewById(R.id.rv_summary_item_container)");
        this.a = recyclerViewFindViewById;
        this.b = context;
    }
}
