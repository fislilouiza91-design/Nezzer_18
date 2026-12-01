package com.aliexpress.android.aeaicart.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.beans.Content;
import com.aliexpress.android.aeaicart.types.beans.Title;
import com.aliexpress.android.aeaicart.types.summary.PriceBlockItem;
import com.aliexpress.android.aeaicart.types.summary.SummaryItemInfo;
import com.aliexpress.android.aeaicart.types.summary.SummaryLineItem;
import com.aliexpress.android.aeaicart.ui.CartPageFragment$showSplitOrderDialog$1;
import com.aliexpress.android.aeaicart.ui.dialog.base.CartBaseDialogFragment;
import com.aliexpress.android.aeaicart.ui.widget.TagView;
import com.aliexpress.android.aeaicart.ui.widget.combineorder.CombineProgressBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/dialog/AEGCartOrderLocalizeFragment;", "Lcom/aliexpress/android/aeaicart/ui/dialog/base/CartBaseDialogFragment;", "<init>", "()V", "a", "b", "c", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AEGCartOrderLocalizeFragment extends CartBaseDialogFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b p = new b();
    public RecyclerView g;
    public TextView h;
    public TextView i;

    @Nullable
    public SummaryItemInfo j;

    @Nullable
    public List<PriceBlockItem> k;

    @Nullable
    public String l;

    @Nullable
    public String m;

    @Nullable
    public String n;

    @Nullable
    public CartPageFragment$showSplitOrderDialog$1 o;

    public static final class a extends RecyclerView.Adapter<c> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final List<PriceBlockItem> a;

        @Nullable
        public d b;

        public a(@Nullable List<PriceBlockItem> list) {
            this.a = list;
        }

        public static void p(a aVar, int i, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1132602312")) {
                iSurgeon.surgeon$dispatch("-1132602312", new Object[]{aVar, Integer.valueOf(i), view});
                return;
            }
            d dVar = aVar.b;
            if (dVar != null) {
                dVar.a(i);
            }
        }

        public final int getItemCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1559354061")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1559354061", new Object[]{this})).intValue();
            }
            List<PriceBlockItem> list = this.a;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r8v3, types: [android.view.View, com.aliexpress.android.aeaicart.ui.widget.TagView] */
        /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View, com.aliexpress.android.aeaicart.ui.widget.TagView] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
            PriceBlockItem priceBlockItem;
            String content;
            String icon;
            String title;
            String icon2;
            c cVar = (c) viewHolder;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1741891049")) {
                iSurgeon.surgeon$dispatch("1741891049", new Object[]{this, cVar, Integer.valueOf(i)});
                return;
            }
            kotlin.jvm.internal.i.f(cVar, "holder");
            List<PriceBlockItem> list = this.a;
            if (list == null || i > list.size() - 1 || (priceBlockItem = list.get(i)) == null) {
                return;
            }
            cVar.V().setVisibility(8);
            StringBuilder sb = new StringBuilder();
            String title2 = priceBlockItem.getTitle();
            if (title2 != null && title2.length() != 0) {
                cVar.V().setVisibility(0);
                sb.append(priceBlockItem.getTitle());
            }
            String icon3 = priceBlockItem.getIcon();
            wu.f fVar = wu.f.a;
            if (icon3 == null || kotlin.text.w.E(icon3)) {
                cVar.V().setText(sb.toString());
            } else {
                ArrayList arrayList = new ArrayList();
                String icon4 = priceBlockItem.getIcon();
                if (icon4 == null) {
                    icon4 = InitSecurityBridge.BLANK_STRING;
                }
                arrayList.add(icon4);
                TextView textViewV = cVar.V();
                Context context = cVar.V().getContext();
                kotlin.jvm.internal.i.e(context, "holder.tvSellerMark.context");
                textViewV.setText(fVar.e(context, sb.toString(), arrayList));
            }
            cVar.U().removeAllViews();
            List<String> chosenSkuImgs = priceBlockItem.getChosenSkuImgs();
            if (chosenSkuImgs != null && (!chosenSkuImgs.isEmpty())) {
                List<String> chosenSkuImgs2 = priceBlockItem.getChosenSkuImgs();
                kotlin.jvm.internal.i.c(chosenSkuImgs2);
                for (String str : chosenSkuImgs2) {
                    View viewInflate = LayoutInflater.from(cVar.U().getContext()).inflate(2131559479, (ViewGroup) cVar.U(), false);
                    cVar.U().addView(viewInflate);
                    viewInflate.findViewById(2131365866).load(str);
                }
            }
            cVar.W().removeAllViews();
            List<SummaryLineItem> summaryLines = priceBlockItem.getSummaryLines();
            if (summaryLines != null) {
                for (SummaryLineItem summaryLineItem : summaryLines) {
                    if (summaryLineItem != null) {
                        View viewInflate2 = LayoutInflater.from(cVar.W().getContext()).inflate(2131559445, (ViewGroup) cVar.W(), false);
                        ?? r8 = (TagView) viewInflate2.findViewById(2131367660);
                        r8.setVisibility(8);
                        Title title3 = summaryLineItem.getTitle();
                        if (title3 != null && (((title = title3.getTitle()) != null && !kotlin.text.w.E(title)) || ((icon2 = title3.getIcon()) != null && !kotlin.text.w.E(icon2)))) {
                            r8.setVisibility(0);
                            fVar.d(r8, title3);
                        }
                        ?? r9 = (TagView) viewInflate2.findViewById(2131367888);
                        r9.setVisibility(8);
                        Content content2 = summaryLineItem.getContent();
                        if (content2 != null && (((content = content2.getContent()) != null && !kotlin.text.w.E(content)) || ((icon = content2.getIcon()) != null && !kotlin.text.w.E(icon)))) {
                            r9.setVisibility(0);
                            fVar.b(r9, content2);
                        }
                        cVar.W().addView(viewInflate2);
                    }
                }
            }
            String checkoutText = priceBlockItem.getCheckoutText();
            if (checkoutText != null && !kotlin.text.w.E(checkoutText)) {
                cVar.S().setText(priceBlockItem.getCheckoutText());
            }
            String checkoutColor = priceBlockItem.getCheckoutColor();
            if (checkoutColor != null && !kotlin.text.w.E(checkoutColor)) {
                cVar.S().setBackgroundColor(fVar.f(Color.parseColor(CombineProgressBar.END_COLOR), priceBlockItem.getCheckoutColor()));
            }
            cVar.S().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.aeaicart.ui.dialog.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AEGCartOrderLocalizeFragment.a.p(this.a, i, view);
                }
            });
            if (i == getItemCount() - 1) {
                cVar.T().setVisibility(8);
            } else {
                cVar.T().setVisibility(0);
            }
        }

        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-185587731")) {
                return (c) iSurgeon.surgeon$dispatch("-185587731", new Object[]{this, viewGroup, Integer.valueOf(i)});
            }
            View viewB = c8.a.b(2131559444, viewGroup, viewGroup, "parent", false);
            kotlin.jvm.internal.i.e(viewB, "v");
            return new c(viewB);
        }

        public final void q(@Nullable d dVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1094833451")) {
                iSurgeon.surgeon$dispatch("1094833451", new Object[]{this, dVar});
            } else {
                this.b = dVar;
            }
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final AEGCartOrderLocalizeFragment a(@NotNull Bundle bundle) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "538528010")) {
                return (AEGCartOrderLocalizeFragment) iSurgeon.surgeon$dispatch("538528010", new Object[]{this, bundle});
            }
            AEGCartOrderLocalizeFragment aEGCartOrderLocalizeFragment = new AEGCartOrderLocalizeFragment();
            aEGCartOrderLocalizeFragment.setArguments(bundle);
            return aEGCartOrderLocalizeFragment;
        }
    }

    public static final class c extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final TextView a;

        @NotNull
        public final LinearLayout b;

        @NotNull
        public final TextView c;

        @NotNull
        public final LinearLayout d;

        @NotNull
        public final View e;

        public c(@NotNull View view) {
            super(view);
            View viewFindViewById = view.findViewById(2131367884);
            kotlin.jvm.internal.i.e(viewFindViewById, "v.findViewById(R.id.tv_seller_mark)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(2131366438);
            kotlin.jvm.internal.i.e(viewFindViewById2, "v.findViewById(R.id.sku_image_linearLayout)");
            this.b = (LinearLayout) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(2131362406);
            kotlin.jvm.internal.i.e(viewFindViewById3, "v.findViewById(R.id.bt_continue)");
            this.c = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(2131368429);
            kotlin.jvm.internal.i.e(viewFindViewById4, "v.findViewById(R.id.view_price_container)");
            this.d = (LinearLayout) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(2131363143);
            kotlin.jvm.internal.i.e(viewFindViewById5, "v.findViewById(R.id.divider_line)");
            this.e = viewFindViewById5;
        }

        @NotNull
        public final TextView S() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "842410655") ? (TextView) iSurgeon.surgeon$dispatch("842410655", new Object[]{this}) : this.c;
        }

        @NotNull
        public final View T() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-767710693") ? (View) iSurgeon.surgeon$dispatch("-767710693", new Object[]{this}) : this.e;
        }

        @NotNull
        public final LinearLayout U() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "691142606") ? (LinearLayout) iSurgeon.surgeon$dispatch("691142606", new Object[]{this}) : this.b;
        }

        @NotNull
        public final TextView V() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-877821494") ? (TextView) iSurgeon.surgeon$dispatch("-877821494", new Object[]{this}) : this.a;
        }

        @NotNull
        public final LinearLayout W() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "383749726") ? (LinearLayout) iSurgeon.surgeon$dispatch("383749726", new Object[]{this}) : this.d;
        }
    }

    public static final class d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
        }

        public final void a(int i) {
            PriceBlockItem priceBlockItem;
            List<String> splitOrderItemsIds;
            String strN;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1918964218")) {
                iSurgeon.surgeon$dispatch("1918964218", new Object[]{this, Integer.valueOf(i)});
                return;
            }
            AEGCartOrderLocalizeFragment aEGCartOrderLocalizeFragment = AEGCartOrderLocalizeFragment.this;
            List<PriceBlockItem> list = aEGCartOrderLocalizeFragment.k;
            if (list == null || (priceBlockItem = list.get(i)) == null || (splitOrderItemsIds = priceBlockItem.getSplitOrderItemsIds()) == null || splitOrderItemsIds.isEmpty()) {
                return;
            }
            List<String> splitOrderItemsIds2 = priceBlockItem.getSplitOrderItemsIds();
            if (splitOrderItemsIds2 == null || (strN = kotlin.collections.y.N(splitOrderItemsIds2, ",", (String) null, (String) null, (kv1.l) null, 62)) == null) {
                strN = InitSecurityBridge.BLANK_STRING;
            }
            kv1.l<String, kotlin.l> lVarG2 = aEGCartOrderLocalizeFragment.G2();
            if (lVarG2 != null) {
                lVarG2.invoke(strN);
            }
            aEGCartOrderLocalizeFragment.dismissAllowingStateLoss();
        }
    }

    public static void E2(AEGCartOrderLocalizeFragment aEGCartOrderLocalizeFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1043544499")) {
            iSurgeon.surgeon$dispatch("1043544499", new Object[]{aEGCartOrderLocalizeFragment, view});
        } else {
            aEGCartOrderLocalizeFragment.dismiss();
        }
    }

    public final void F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-770236406")) {
            iSurgeon.surgeon$dispatch("-770236406", new Object[]{this});
            return;
        }
        Dialog dialog = getDialog();
        Window window = dialog != null ? dialog.getWindow() : null;
        if (window == null) {
            return;
        }
        window.setGravity(80);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.dimAmount = 0.55f;
        attributes.height = com.aliexpress.service.utils.a.a(getContext(), 440.0f);
        attributes.width = -1;
        attributes.windowAnimations = 2131953131;
        window.setAttributes(attributes);
    }

    @Nullable
    public final kv1.l<String, kotlin.l> G2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1761733556") ? (kv1.l) iSurgeon.surgeon$dispatch("1761733556", new Object[]{this}) : this.o;
    }

    public final void H2(@Nullable CartPageFragment$showSplitOrderDialog$1 cartPageFragment$showSplitOrderDialog$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2066812386")) {
            iSurgeon.surgeon$dispatch("2066812386", new Object[]{this, cartPageFragment$showSplitOrderDialog$1});
        } else {
            this.o = cartPageFragment$showSplitOrderDialog$1;
        }
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-546332229") ? (String) iSurgeon.surgeon$dispatch("-546332229", new Object[]{this}) : "OrderSplit";
    }

    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-604355331") ? (String) iSurgeon.surgeon$dispatch("-604355331", new Object[]{this}) : "ordersplit";
    }

    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2078037753")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2078037753", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void onActivityCreated(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1961685412")) {
            iSurgeon.surgeon$dispatch("1961685412", new Object[]{this, bundle});
        } else {
            super.onActivityCreated(bundle);
            F2();
        }
    }

    public final void onConfigurationChanged(@NotNull Configuration configuration) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "617911789")) {
            iSurgeon.surgeon$dispatch("617911789", new Object[]{this, configuration});
            return;
        }
        kotlin.jvm.internal.i.f(configuration, "newConfig");
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        F2();
    }

    public final void onCreate(@Nullable Bundle bundle) {
        List<PriceBlockItem> priceBlockList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "563517295")) {
            iSurgeon.surgeon$dispatch("563517295", new Object[]{this, bundle});
            return;
        }
        super/*tf0.a*/.onCreate(bundle);
        setHasOptionsMenu(false);
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable("splitOrderDataKey");
            SummaryItemInfo summaryItemInfo = serializable instanceof SummaryItemInfo ? (SummaryItemInfo) serializable : null;
            this.j = summaryItemInfo;
            if (summaryItemInfo != null) {
                this.l = summaryItemInfo.getTitle();
                this.m = summaryItemInfo.getTip();
                this.n = summaryItemInfo.getTipBgColor();
            }
            SummaryItemInfo summaryItemInfo2 = this.j;
            if (summaryItemInfo2 == null || (priceBlockList = summaryItemInfo2.getPriceBlockList()) == null) {
                return;
            }
            this.k = priceBlockList;
        }
    }

    @NotNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1464829352")) {
            return (Dialog) iSurgeon.surgeon$dispatch("-1464829352", new Object[]{this, bundle});
        }
        Dialog dialog = new Dialog(requireActivity(), 2131952029);
        dialog.requestWindowFeature(1);
        dialog.setContentView(new FrameLayout(requireActivity()));
        return dialog;
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Window window;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1274944331")) {
            return (View) iSurgeon.surgeon$dispatch("-1274944331", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            androidx.fragment.app.h0.c(0, window);
        }
        return layoutInflater.inflate(2131559462, (ViewGroup) null);
    }

    @Override // com.aliexpress.android.aeaicart.ui.dialog.base.CartBaseDialogFragment
    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1585486456")) {
            iSurgeon.surgeon$dispatch("-1585486456", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        super.onViewCreated(view, bundle);
        view.findViewById(2131364161).setOnClickListener(new com.aliexpress.android.aeaicart.ui.dialog.a(this, 0));
        View viewFindViewById = view.findViewById(2131367981);
        kotlin.jvm.internal.i.e(viewFindViewById, "view.findViewById(R.id.tv_split_order_title)");
        this.i = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131367561);
        kotlin.jvm.internal.i.e(viewFindViewById2, "view.findViewById(R.id.tv_localize_introduction)");
        this.h = (TextView) viewFindViewById2;
        TextView textView = this.i;
        if (textView == null) {
            kotlin.jvm.internal.i.o("tvSplitOrderTitle");
            throw null;
        }
        textView.setText(this.l);
        String str = this.m;
        if (str == null || str.length() == 0) {
            TextView textView2 = this.h;
            if (textView2 == null) {
                kotlin.jvm.internal.i.o("tvLocalizeIntroduction");
                throw null;
            }
            textView2.setVisibility(8);
        } else {
            TextView textView3 = this.h;
            if (textView3 == null) {
                kotlin.jvm.internal.i.o("tvLocalizeIntroduction");
                throw null;
            }
            textView3.setVisibility(0);
            TextView textView4 = this.h;
            if (textView4 == null) {
                kotlin.jvm.internal.i.o("tvLocalizeIntroduction");
                throw null;
            }
            textView4.setText(this.m);
            TextView textView5 = this.h;
            if (textView5 == null) {
                kotlin.jvm.internal.i.o("tvLocalizeIntroduction");
                throw null;
            }
            textView5.setBackgroundColor(wu.f.a.f(Color.parseColor("#F5F5F5"), this.n));
        }
        RecyclerView recyclerViewFindViewById = view.findViewById(2131366059);
        kotlin.jvm.internal.i.e(recyclerViewFindViewById, "view.findViewById(R.id.rl_seller_summary)");
        this.g = recyclerViewFindViewById;
        a aVar = new a(this.k);
        aVar.q(new d());
        RecyclerView recyclerView = this.g;
        if (recyclerView == null) {
            kotlin.jvm.internal.i.o("mRecyclerView");
            throw null;
        }
        recyclerView.setAdapter(aVar);
        RecyclerView recyclerView2 = this.g;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getActivity()));
        } else {
            kotlin.jvm.internal.i.o("mRecyclerView");
            throw null;
        }
    }
}
