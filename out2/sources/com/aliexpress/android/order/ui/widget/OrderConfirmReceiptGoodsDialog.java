package com.aliexpress.android.order.ui.widget;

import aa0.b0;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSON;
import com.alibaba.felin.core.button.TouchDelegateCheckBox;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.order.types.ConfirmReceiptGoodsInfo;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.AEBasicDialogFragment;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/aliexpress/android/order/ui/widget/OrderConfirmReceiptGoodsDialog;", "Lcom/aliexpress/framework/base/AEBasicDialogFragment;", "<init>", "()V", "a", "b", "c", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OrderConfirmReceiptGoodsDialog extends AEBasicDialogFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a A = new a();
    public RecyclerView g;
    public TextView h;
    public TextView i;
    public TouchDelegateCheckBox j;
    public TextView k;
    public TextView l;
    public AppCompatTextView m;

    @Nullable
    public ConfirmReceiptGoodsInfo n;

    @Nullable
    public List<ConfirmReceiptGoodsInfo.SubOrderItem> o;
    public b p;

    @Nullable
    public k u;

    @Nullable
    public String v;

    @Nullable
    public String z;

    @NotNull
    public final LinkedHashSet q = new LinkedHashSet();

    @NotNull
    public final LinkedHashSet r = new LinkedHashSet();

    @NotNull
    public final LinkedHashSet s = new LinkedHashSet();

    @NotNull
    public final LinkedHashSet t = new LinkedHashSet();

    @Nullable
    public String w = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public String x = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public String y = InitSecurityBridge.BLANK_STRING;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: com.aliexpress.android.order.ui.widget.OrderConfirmReceiptGoodsDialog$a$a, reason: collision with other inner class name */
        public static final class C0072a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final LinkedHashSet a;

            @NotNull
            public final LinkedHashSet b;

            @NotNull
            public final LinkedHashSet c;

            @NotNull
            public final LinkedHashSet d;

            public C0072a(@NotNull LinkedHashSet linkedHashSet, @NotNull LinkedHashSet linkedHashSet2, @NotNull LinkedHashSet linkedHashSet3, @NotNull LinkedHashSet linkedHashSet4) {
                this.a = linkedHashSet;
                this.b = linkedHashSet2;
                this.c = linkedHashSet3;
                this.d = linkedHashSet4;
            }

            @NotNull
            public final Set<String> a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1481852029") ? (Set) iSurgeon.surgeon$dispatch("1481852029", new Object[]{this}) : this.a;
            }

            @NotNull
            public final Set<String> b() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "295598734") ? (Set) iSurgeon.surgeon$dispatch("295598734", new Object[]{this}) : this.c;
            }

            @NotNull
            public final Set<String> c() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1719096948") ? (Set) iSurgeon.surgeon$dispatch("1719096948", new Object[]{this}) : this.b;
            }

            @NotNull
            public final Set<String> d() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1020273743") ? (Set) iSurgeon.surgeon$dispatch("1020273743", new Object[]{this}) : this.d;
            }
        }

        public static final class b implements k {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ Lambda a;
            public final /* synthetic */ String b;
            public final /* synthetic */ IGalaxyComponent c;

            public b(IGalaxyComponent iGalaxyComponent, String str, kv1.l lVar) {
                this.a = (Lambda) lVar;
                this.b = str;
                this.c = iGalaxyComponent;
            }

            @Override // com.aliexpress.android.order.ui.widget.k
            public final void a(@NotNull String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1838245726")) {
                    iSurgeon.surgeon$dispatch("1838245726", new Object[]{this, str});
                } else {
                    kotlin.jvm.internal.i.f(str, "selectedSubOrderIds");
                    this.a.invoke(new com.aliexpress.android.order.viewmodel.q.b(str, this.b, "CONFIRM_GOODS", this.c));
                }
            }
        }

        public final void a(@NotNull LinkedHashSet linkedHashSet, @NotNull LinkedHashSet linkedHashSet2, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "311692165")) {
                iSurgeon.surgeon$dispatch("311692165", new Object[]{this, linkedHashSet, linkedHashSet2, Boolean.valueOf(z)});
                return;
            }
            kotlin.jvm.internal.i.f(linkedHashSet, "selected");
            kotlin.jvm.internal.i.f(linkedHashSet2, "selectable");
            linkedHashSet.clear();
            if (z) {
                linkedHashSet.addAll(linkedHashSet2);
            }
        }

        public final void b(@NotNull RemoteImageView remoteImageView, @NotNull TextView textView, @NotNull TextView textView2, @NotNull TextView textView3, @NotNull TextView textView4, @NotNull TouchDelegateCheckBox touchDelegateCheckBox, @NotNull ConfirmReceiptGoodsInfo.SubOrderItem subOrderItem, boolean z, boolean z2) {
            Integer numH;
            String string;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1358076350")) {
                iSurgeon.surgeon$dispatch("1358076350", new Object[]{this, remoteImageView, textView, textView2, textView3, textView4, touchDelegateCheckBox, subOrderItem, Boolean.valueOf(z), Boolean.valueOf(z2)});
                return;
            }
            kotlin.jvm.internal.i.f(remoteImageView, "riv");
            kotlin.jvm.internal.i.f(textView, "title");
            kotlin.jvm.internal.i.f(textView2, "sku");
            kotlin.jvm.internal.i.f(textView3, "price");
            kotlin.jvm.internal.i.f(textView4, "quantity");
            kotlin.jvm.internal.i.f(touchDelegateCheckBox, "checkbox");
            float f = subOrderItem.getDisableConfirmDelivery() ? 0.5f : 1.0f;
            String imageUrl = subOrderItem.getImageUrl();
            if (imageUrl == null || kotlin.text.w.E(imageUrl)) {
                remoteImageView.setVisibility(4);
            } else {
                remoteImageView.setVisibility(0);
                remoteImageView.load(subOrderItem.getImageUrl());
                remoteImageView.setAlpha(f);
            }
            String title = subOrderItem.getTitle();
            if (title == null || kotlin.text.w.E(title)) {
                textView.setVisibility(4);
            } else {
                textView.setVisibility(0);
                textView.setText(subOrderItem.getTitle());
                textView.setAlpha(f);
            }
            List<ConfirmReceiptGoodsInfo.SubOrderItem.SkuAttr> skuAttrs = subOrderItem.getSkuAttrs();
            if (skuAttrs == null || skuAttrs.isEmpty()) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                List<ConfirmReceiptGoodsInfo.SubOrderItem.SkuAttr> skuAttrs2 = subOrderItem.getSkuAttrs();
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "775147448")) {
                    string = (String) iSurgeon2.surgeon$dispatch("775147448", new Object[]{this, skuAttrs2});
                } else {
                    List<ConfirmReceiptGoodsInfo.SubOrderItem.SkuAttr> list = skuAttrs2;
                    if (list == null || list.isEmpty()) {
                        string = InitSecurityBridge.BLANK_STRING;
                    } else {
                        int size = skuAttrs2.size();
                        StringBuilder sb = new StringBuilder();
                        int i = 0;
                        for (Object obj : skuAttrs2) {
                            int i2 = i + 1;
                            if (i < 0) {
                                kotlin.collections.r.l();
                                throw null;
                            }
                            String text = ((ConfirmReceiptGoodsInfo.SubOrderItem.SkuAttr) obj).getText();
                            if (text == null) {
                                text = InitSecurityBridge.BLANK_STRING;
                            }
                            sb.append(text);
                            if (i < size - 1) {
                                sb.append(", ");
                            }
                            i = i2;
                        }
                        string = sb.toString();
                        kotlin.jvm.internal.i.e(string, "sb.toString()");
                    }
                }
                textView2.setText(string);
                textView2.setAlpha(f);
            }
            String price = subOrderItem.getPrice();
            if (price == null || kotlin.text.w.E(price)) {
                textView3.setVisibility(4);
            } else {
                textView3.setVisibility(0);
                textView3.setText(subOrderItem.getPrice());
                textView3.setAlpha(f);
            }
            String quantity = subOrderItem.getQuantity();
            int iIntValue = (quantity == null || (numH = kotlin.text.s.h(quantity)) == null) ? 0 : numH.intValue();
            if (iIntValue > 0) {
                textView4.setVisibility(0);
                textView4.setText("x" + iIntValue);
                textView4.setAlpha(f);
            } else {
                textView4.setVisibility(4);
            }
            if (z) {
                touchDelegateCheckBox.setBackgroundResource(2131233566);
            }
            touchDelegateCheckBox.setEnabled(!subOrderItem.getDisableConfirmDelivery());
            touchDelegateCheckBox.setChecked(z2);
        }

        @NotNull
        public final k c(@Nullable IGalaxyComponent iGalaxyComponent, @NotNull String str, @NotNull kv1.l lVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1636725570")) {
                return (k) iSurgeon.surgeon$dispatch("-1636725570", new Object[]{this, str, iGalaxyComponent, lVar});
            }
            kotlin.jvm.internal.i.f(str, "orderId");
            return new b(iGalaxyComponent, str, lVar);
        }

        @NotNull
        public final String d(@NotNull LinkedHashSet linkedHashSet) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1051649850")) {
                return (String) iSurgeon.surgeon$dispatch("-1051649850", new Object[]{this, linkedHashSet});
            }
            kotlin.jvm.internal.i.f(linkedHashSet, "selected");
            return linkedHashSet.isEmpty() ? InitSecurityBridge.BLANK_STRING : kotlin.collections.y.N(linkedHashSet, ",", (String) null, (String) null, (kv1.l) null, 62);
        }

        @NotNull
        public final C0072a e(@Nullable ConfirmReceiptGoodsInfo confirmReceiptGoodsInfo) {
            List<ConfirmReceiptGoodsInfo.SubOrderItem> subList;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "582394082")) {
                return (C0072a) iSurgeon.surgeon$dispatch("582394082", new Object[]{this, confirmReceiptGoodsInfo});
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            LinkedHashSet linkedHashSet3 = new LinkedHashSet();
            LinkedHashSet linkedHashSet4 = new LinkedHashSet();
            if (confirmReceiptGoodsInfo != null && (subList = confirmReceiptGoodsInfo.getSubList()) != null) {
                for (ConfirmReceiptGoodsInfo.SubOrderItem subOrderItem : subList) {
                    String subOrderId = subOrderItem.getSubOrderId();
                    if (subOrderId != null) {
                        linkedHashSet.add(subOrderId);
                        if (subOrderItem.getDisableConfirmDelivery()) {
                            linkedHashSet3.add(subOrderId);
                        } else {
                            linkedHashSet2.add(subOrderId);
                        }
                    }
                }
            }
            if (linkedHashSet2.size() == 1) {
                linkedHashSet4.addAll(linkedHashSet2);
            }
            return new C0072a(linkedHashSet, linkedHashSet2, linkedHashSet3, linkedHashSet4);
        }

        @NotNull
        public final Map f(@Nullable String str, boolean z, @NotNull LinkedHashSet linkedHashSet, @NotNull LinkedHashSet linkedHashSet2, @NotNull LinkedHashSet linkedHashSet3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1425856045")) {
                return (Map) iSurgeon.surgeon$dispatch("1425856045", new Object[]{this, str, Boolean.valueOf(z), linkedHashSet, linkedHashSet2, linkedHashSet3});
            }
            kotlin.jvm.internal.i.f(linkedHashSet, "selected");
            kotlin.jvm.internal.i.f(linkedHashSet2, "selectable");
            kotlin.jvm.internal.i.f(linkedHashSet3, "disabled");
            return i0.i(new Pair[]{new Pair("orderId", str == null ? InitSecurityBridge.BLANK_STRING : str), new Pair("selectAll", String.valueOf(z)), new Pair("selected", linkedHashSet.toString()), new Pair("selectable", linkedHashSet2.toString()), new Pair("disabled", linkedHashSet3.toString())});
        }

        public final boolean g(@NotNull LinkedHashSet linkedHashSet, @NotNull LinkedHashSet linkedHashSet2, @NotNull LinkedHashSet linkedHashSet3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-603800158")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-603800158", new Object[]{this, linkedHashSet, linkedHashSet2, linkedHashSet3})).booleanValue();
            }
            kotlin.jvm.internal.i.f(linkedHashSet, "disabled");
            kotlin.jvm.internal.i.f(linkedHashSet2, "selectable");
            kotlin.jvm.internal.i.f(linkedHashSet3, "selected");
            return linkedHashSet.isEmpty() && linkedHashSet2.size() == linkedHashSet3.size() && linkedHashSet2.containsAll(linkedHashSet3);
        }

        public final boolean h(@NotNull LinkedHashSet linkedHashSet) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "734952663")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("734952663", new Object[]{this, linkedHashSet})).booleanValue();
            }
            kotlin.jvm.internal.i.f(linkedHashSet, "selected");
            return !linkedHashSet.isEmpty();
        }

        public final boolean i(@NotNull LinkedHashSet linkedHashSet, @NotNull LinkedHashSet linkedHashSet2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1091167420")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1091167420", new Object[]{this, linkedHashSet, linkedHashSet2})).booleanValue();
            }
            kotlin.jvm.internal.i.f(linkedHashSet, "selectable");
            kotlin.jvm.internal.i.f(linkedHashSet2, "selected");
            return (linkedHashSet.isEmpty() || linkedHashSet2.isEmpty()) ? false : true;
        }

        public final boolean j(@NotNull LinkedHashSet linkedHashSet, @NotNull LinkedHashSet linkedHashSet2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "768479023")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("768479023", new Object[]{this, linkedHashSet, linkedHashSet2})).booleanValue();
            }
            kotlin.jvm.internal.i.f(linkedHashSet, "selected");
            kotlin.jvm.internal.i.f(linkedHashSet2, "selectable");
            return linkedHashSet.containsAll(linkedHashSet2);
        }

        public final boolean k(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-232465855") ? ((Boolean) iSurgeon.surgeon$dispatch("-232465855", new Object[]{this, str})).booleanValue() : "US".equalsIgnoreCase(str);
        }

        @NotNull
        public final OrderConfirmReceiptGoodsDialog l(@NotNull Bundle bundle) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1337208770")) {
                return (OrderConfirmReceiptGoodsDialog) iSurgeon.surgeon$dispatch("-1337208770", new Object[]{this, bundle});
            }
            OrderConfirmReceiptGoodsDialog orderConfirmReceiptGoodsDialog = new OrderConfirmReceiptGoodsDialog();
            orderConfirmReceiptGoodsDialog.setArguments(bundle);
            return orderConfirmReceiptGoodsDialog;
        }

        public final void m(@NotNull LinkedHashSet linkedHashSet, @Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1847515325")) {
                iSurgeon.surgeon$dispatch("1847515325", new Object[]{this, linkedHashSet, str});
                return;
            }
            kotlin.jvm.internal.i.f(linkedHashSet, "selected");
            if (str == null) {
                return;
            }
            if (linkedHashSet.contains(str)) {
                linkedHashSet.remove(str);
            } else {
                linkedHashSet.add(str);
            }
        }
    }

    public final class b extends RecyclerView.Adapter<c> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public static void p(OrderConfirmReceiptGoodsDialog orderConfirmReceiptGoodsDialog, ConfirmReceiptGoodsInfo.SubOrderItem subOrderItem, b bVar, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "603483505")) {
                iSurgeon.surgeon$dispatch("603483505", new Object[]{orderConfirmReceiptGoodsDialog, subOrderItem, bVar, view});
                return;
            }
            a aVar = OrderConfirmReceiptGoodsDialog.A;
            LinkedHashSet linkedHashSet = orderConfirmReceiptGoodsDialog.s;
            aVar.m(linkedHashSet, subOrderItem.getSubOrderId());
            TouchDelegateCheckBox touchDelegateCheckBox = orderConfirmReceiptGoodsDialog.j;
            if (touchDelegateCheckBox == null) {
                kotlin.jvm.internal.i.o("omCkSelectAll");
                throw null;
            }
            touchDelegateCheckBox.setChecked(aVar.j(linkedHashSet, orderConfirmReceiptGoodsDialog.r));
            AppCompatTextView appCompatTextView = orderConfirmReceiptGoodsDialog.m;
            if (appCompatTextView == null) {
                kotlin.jvm.internal.i.o("btConfirmDelivery");
                throw null;
            }
            appCompatTextView.setEnabled(aVar.h(linkedHashSet));
            bVar.notifyDataSetChanged();
        }

        public final int getItemCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1991641023")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1991641023", new Object[]{this})).intValue();
            }
            List<ConfirmReceiptGoodsInfo.SubOrderItem> list = OrderConfirmReceiptGoodsDialog.this.o;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            ConfirmReceiptGoodsInfo.SubOrderItem subOrderItem;
            c cVar = (c) viewHolder;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1617310134")) {
                iSurgeon.surgeon$dispatch("1617310134", new Object[]{this, cVar, Integer.valueOf(i)});
                return;
            }
            kotlin.jvm.internal.i.f(cVar, "holder");
            OrderConfirmReceiptGoodsDialog orderConfirmReceiptGoodsDialog = OrderConfirmReceiptGoodsDialog.this;
            List<ConfirmReceiptGoodsInfo.SubOrderItem> list = orderConfirmReceiptGoodsDialog.o;
            if (list == null || (subOrderItem = (ConfirmReceiptGoodsInfo.SubOrderItem) kotlin.collections.y.J(i, list)) == null) {
                return;
            }
            a aVar = OrderConfirmReceiptGoodsDialog.A;
            aVar.b(cVar.V(), cVar.X(), cVar.W(), cVar.T(), cVar.U(), cVar.S(), subOrderItem, aVar.k(orderConfirmReceiptGoodsDialog.z), kotlin.collections.y.A(orderConfirmReceiptGoodsDialog.s, subOrderItem.getSubOrderId()));
            if (subOrderItem.getDisableConfirmDelivery()) {
                return;
            }
            cVar.S().setOnCheckedChangeListener(null);
            cVar.S().setOnClickListener(new r(0, orderConfirmReceiptGoodsDialog, subOrderItem, this));
        }

        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1754248704")) {
                return (c) iSurgeon.surgeon$dispatch("-1754248704", new Object[]{this, viewGroup, Integer.valueOf(i)});
            }
            View viewB = c8.a.b(2131558617, viewGroup, viewGroup, "parent", false);
            kotlin.jvm.internal.i.e(viewB, "v");
            return new c(viewB);
        }
    }

    public static final class c extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final TouchDelegateCheckBox a;

        @NotNull
        public final RemoteImageView b;

        @NotNull
        public final TextView c;

        @NotNull
        public final TextView d;

        @NotNull
        public final TextView e;

        @NotNull
        public final TextView f;

        public c(@NotNull View view) {
            super(view);
            TouchDelegateCheckBox touchDelegateCheckBoxFindViewById = view.findViewById(2131362019);
            kotlin.jvm.internal.i.e(touchDelegateCheckBoxFindViewById, "itemView.findViewById(R.…eipt_goods_item_checkbox)");
            this.a = touchDelegateCheckBoxFindViewById;
            RemoteImageView remoteImageViewFindViewById = view.findViewById(2131362034);
            kotlin.jvm.internal.i.e(remoteImageViewFindViewById, "itemView.findViewById(R.id.aeai_riv_product_image)");
            this.b = remoteImageViewFindViewById;
            View viewFindViewById = view.findViewById(2131362063);
            kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.aeai_tv_product_title)");
            this.c = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(2131362062);
            kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.…aeai_tv_product_sku_info)");
            this.d = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(2131362058);
            kotlin.jvm.internal.i.e(viewFindViewById3, "itemView.findViewById(R.…aeai_tv_order_item_price)");
            this.e = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(2131362059);
            kotlin.jvm.internal.i.e(viewFindViewById4, "itemView.findViewById(R.…i_tv_order_item_quantity)");
            this.f = (TextView) viewFindViewById4;
        }

        @NotNull
        public final TouchDelegateCheckBox S() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "643916621") ? (TouchDelegateCheckBox) iSurgeon.surgeon$dispatch("643916621", new Object[]{this}) : this.a;
        }

        @NotNull
        public final TextView T() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "236966586") ? (TextView) iSurgeon.surgeon$dispatch("236966586", new Object[]{this}) : this.e;
        }

        @NotNull
        public final TextView U() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-360707452") ? (TextView) iSurgeon.surgeon$dispatch("-360707452", new Object[]{this}) : this.f;
        }

        @NotNull
        public final RemoteImageView V() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1453253870") ? (RemoteImageView) iSurgeon.surgeon$dispatch("-1453253870", new Object[]{this}) : this.b;
        }

        @NotNull
        public final TextView W() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1172641562") ? (TextView) iSurgeon.surgeon$dispatch("-1172641562", new Object[]{this}) : this.d;
        }

        @NotNull
        public final TextView X() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-303288245") ? (TextView) iSurgeon.surgeon$dispatch("-303288245", new Object[]{this}) : this.c;
        }
    }

    public static void E2(OrderConfirmReceiptGoodsDialog orderConfirmReceiptGoodsDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1118662280")) {
            iSurgeon.surgeon$dispatch("1118662280", new Object[]{orderConfirmReceiptGoodsDialog, view});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-698016344")) {
            iSurgeon2.surgeon$dispatch("-698016344", new Object[]{orderConfirmReceiptGoodsDialog});
            return;
        }
        a aVar = A;
        LinkedHashSet linkedHashSet = orderConfirmReceiptGoodsDialog.s;
        String strD = aVar.d(linkedHashSet);
        if (kotlin.text.w.E(strD)) {
            return;
        }
        try {
            ConfirmReceiptGoodsInfo confirmReceiptGoodsInfo = orderConfirmReceiptGoodsDialog.n;
            String orderId = confirmReceiptGoodsInfo != null ? confirmReceiptGoodsInfo.getOrderId() : null;
            LinkedHashSet linkedHashSet2 = orderConfirmReceiptGoodsDialog.t;
            LinkedHashSet linkedHashSet3 = orderConfirmReceiptGoodsDialog.r;
            ke.i.F("GoodsConfirm", "GoodsListConfirmClick", aVar.f(orderId, aVar.g(linkedHashSet2, linkedHashSet3, linkedHashSet), linkedHashSet, linkedHashSet3, linkedHashSet2));
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        k kVar = orderConfirmReceiptGoodsDialog.u;
        if (kVar != null) {
            kVar.a(strD);
        }
        try {
            orderConfirmReceiptGoodsDialog.dismissAllowingStateLoss();
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public static void F2(OrderConfirmReceiptGoodsDialog orderConfirmReceiptGoodsDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1557330102")) {
            iSurgeon.surgeon$dispatch("-1557330102", new Object[]{orderConfirmReceiptGoodsDialog, view});
        } else {
            orderConfirmReceiptGoodsDialog.dismiss();
        }
    }

    public static void G2(OrderConfirmReceiptGoodsDialog orderConfirmReceiptGoodsDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1928149737")) {
            iSurgeon.surgeon$dispatch("1928149737", new Object[]{orderConfirmReceiptGoodsDialog, view});
            return;
        }
        a aVar = A;
        LinkedHashSet linkedHashSet = orderConfirmReceiptGoodsDialog.s;
        LinkedHashSet linkedHashSet2 = orderConfirmReceiptGoodsDialog.r;
        TouchDelegateCheckBox touchDelegateCheckBox = orderConfirmReceiptGoodsDialog.j;
        if (touchDelegateCheckBox == null) {
            kotlin.jvm.internal.i.o("omCkSelectAll");
            throw null;
        }
        aVar.a(linkedHashSet, linkedHashSet2, touchDelegateCheckBox.isChecked());
        AppCompatTextView appCompatTextView = orderConfirmReceiptGoodsDialog.m;
        if (appCompatTextView == null) {
            kotlin.jvm.internal.i.o("btConfirmDelivery");
            throw null;
        }
        appCompatTextView.setEnabled(aVar.h(linkedHashSet));
        b bVar = orderConfirmReceiptGoodsDialog.p;
        if (bVar != null) {
            bVar.notifyDataSetChanged();
        } else {
            kotlin.jvm.internal.i.o("receiptGoodsAdapter");
            throw null;
        }
    }

    public final void H2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-749683816")) {
            iSurgeon.surgeon$dispatch("-749683816", new Object[]{this});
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
        attributes.height = getResources().getDisplayMetrics().heightPixels / 2;
        attributes.width = -1;
        attributes.windowAnimations = 2131953131;
        window.setAttributes(attributes);
    }

    public final void I2(@Nullable k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "716570435")) {
            iSurgeon.surgeon$dispatch("716570435", new Object[]{this, kVar});
        } else {
            this.u = kVar;
        }
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1959155785") ? (String) iSurgeon.surgeon$dispatch("1959155785", new Object[]{this}) : "ConfirmReceipt";
    }

    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-243638225") ? (String) iSurgeon.surgeon$dispatch("-243638225", new Object[]{this}) : "ConfirmReceipt";
    }

    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1938626091")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1938626091", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void onActivityCreated(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "747651890")) {
            iSurgeon.surgeon$dispatch("747651890", new Object[]{this, bundle});
        } else {
            super.onActivityCreated(bundle);
            H2();
        }
    }

    public final void onConfigurationChanged(@NotNull Configuration configuration) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1890883297")) {
            iSurgeon.surgeon$dispatch("-1890883297", new Object[]{this, configuration});
            return;
        }
        kotlin.jvm.internal.i.f(configuration, "newConfig");
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        H2();
    }

    public final void onCreate(@Nullable Bundle bundle) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-679694815")) {
            iSurgeon.surgeon$dispatch("-679694815", new Object[]{this, bundle});
            return;
        }
        super/*tf0.a*/.onCreate(bundle);
        setHasOptionsMenu(false);
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        try {
            this.n = (ConfirmReceiptGoodsInfo) JSON.parseObject(arguments.getString("confirm_receipt_goods_data"), ConfirmReceiptGoodsInfo.class);
            this.z = arguments.getString("custom_type");
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            HashMap mapC = com.alibaba.sky.auth.user.pojo.a.c("OrderConfirmReceiptGoodsDialog", i.a.a(th2, new StringBuilder("parseConfirmReceiptGoodsData failed: ")), new Object[0]);
            mapC.put("print", th2.toString());
            mapC.put("tag", "ConfirmReceiptGoodsFloatFragment");
            ke.i.u("OrderJSONParseError", mapC);
        }
        ConfirmReceiptGoodsInfo confirmReceiptGoodsInfo = this.n;
        if (confirmReceiptGoodsInfo != null) {
            this.v = confirmReceiptGoodsInfo.getSelectTip();
            this.w = confirmReceiptGoodsInfo.getAllText();
            this.x = confirmReceiptGoodsInfo.getConfirmText();
            this.y = confirmReceiptGoodsInfo.getTitle();
        }
        ConfirmReceiptGoodsInfo confirmReceiptGoodsInfo2 = this.n;
        this.o = confirmReceiptGoodsInfo2 != null ? confirmReceiptGoodsInfo2.getSubList() : null;
        a.C0072a c0072aE = A.e(this.n);
        this.q.addAll(c0072aE.a());
        this.r.addAll(c0072aE.c());
        this.t.addAll(c0072aE.b());
        this.s.addAll(c0072aE.d());
    }

    @NotNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "936046566")) {
            return (Dialog) iSurgeon.surgeon$dispatch("936046566", new Object[]{this, bundle});
        }
        Dialog dialog = new Dialog(requireActivity(), 2131952301);
        dialog.requestWindowFeature(1);
        dialog.setContentView(new FrameLayout(requireActivity()));
        return dialog;
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1805673789")) {
            return (View) iSurgeon.surgeon$dispatch("-1805673789", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131558625, (ViewGroup) null);
        e.a.d(viewInflate);
        return viewInflate;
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
    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1785133510")) {
            iSurgeon.surgeon$dispatch("-1785133510", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        view.findViewById(2131362012).setOnClickListener(new com.alibaba.aliexpress.android.search.widget.a(this, 3));
        View viewFindViewById = view.findViewById(2131362066);
        kotlin.jvm.internal.i.e(viewFindViewById, "view.findViewById(R.id.aeai_tv_receipt_goods_tips)");
        this.h = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131362065);
        kotlin.jvm.internal.i.e(viewFindViewById2, "view.findViewById(R.id.a…pt_goods_select_item_tip)");
        this.i = (TextView) viewFindViewById2;
        TouchDelegateCheckBox touchDelegateCheckBoxFindViewById = view.findViewById(2131362018);
        kotlin.jvm.internal.i.e(touchDelegateCheckBoxFindViewById, "view.findViewById(R.id.aeai_om_ck_select_all)");
        this.j = touchDelegateCheckBoxFindViewById;
        View viewFindViewById3 = view.findViewById(2131362057);
        kotlin.jvm.internal.i.e(viewFindViewById3, "view.findViewById(R.id.aeai_tv_om_select_all_text)");
        this.k = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(2131362064);
        kotlin.jvm.internal.i.e(viewFindViewById4, "view.findViewById(R.id.a…ceipt_goods_dialog_title)");
        this.l = (TextView) viewFindViewById4;
        AppCompatTextView appCompatTextViewFindViewById = view.findViewById(2131361990);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById, "view.findViewById(R.id.aeai_bt_confirm_delivery)");
        this.m = appCompatTextViewFindViewById;
        TextView textView = this.h;
        if (textView == null) {
            kotlin.jvm.internal.i.o("tvReceiptGoodsTips");
            throw null;
        }
        textView.setVisibility(8);
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-1569205143");
        a aVar = A;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("-1569205143", new Object[]{this});
        } else if (aVar.k(this.z)) {
            AppCompatTextView appCompatTextView = this.m;
            if (appCompatTextView == null) {
                kotlin.jvm.internal.i.o("btConfirmDelivery");
                throw null;
            }
            appCompatTextView.setBackgroundResource(2131233556);
        }
        RecyclerView recyclerViewFindViewById = view.findViewById(2131362036);
        kotlin.jvm.internal.i.e(recyclerViewFindViewById, "view.findViewById(R.id.a…i_rv_receipt_goods_items)");
        this.g = recyclerViewFindViewById;
        b bVar = new b();
        this.p = bVar;
        RecyclerView recyclerView = this.g;
        if (recyclerView == null) {
            kotlin.jvm.internal.i.o("mRecyclerView");
            throw null;
        }
        recyclerView.setAdapter(bVar);
        RecyclerView recyclerView2 = this.g;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.i.o("mRecyclerView");
            throw null;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(getActivity()));
        String str = this.v;
        if (str == null || str.length() == 0) {
            TextView textView2 = this.i;
            if (textView2 == null) {
                kotlin.jvm.internal.i.o("tvReceiptGoodsSelectItemTip");
                throw null;
            }
            textView2.setVisibility(8);
        } else {
            TextView textView3 = this.i;
            if (textView3 == null) {
                kotlin.jvm.internal.i.o("tvReceiptGoodsSelectItemTip");
                throw null;
            }
            textView3.setVisibility(0);
            TextView textView4 = this.i;
            if (textView4 == null) {
                kotlin.jvm.internal.i.o("tvReceiptGoodsSelectItemTip");
                throw null;
            }
            textView4.setText(this.v);
        }
        TextView textView5 = this.k;
        if (textView5 == null) {
            kotlin.jvm.internal.i.o("tvOmSelectAllText");
            throw null;
        }
        textView5.setText(this.w);
        AppCompatTextView appCompatTextView2 = this.m;
        if (appCompatTextView2 == null) {
            kotlin.jvm.internal.i.o("btConfirmDelivery");
            throw null;
        }
        appCompatTextView2.setText(this.x);
        TouchDelegateCheckBox touchDelegateCheckBox = this.j;
        if (touchDelegateCheckBox == null) {
            kotlin.jvm.internal.i.o("omCkSelectAll");
            throw null;
        }
        LinkedHashSet linkedHashSet = this.r;
        touchDelegateCheckBox.setEnabled(!linkedHashSet.isEmpty());
        AppCompatTextView appCompatTextView3 = this.m;
        if (appCompatTextView3 == null) {
            kotlin.jvm.internal.i.o("btConfirmDelivery");
            throw null;
        }
        LinkedHashSet linkedHashSet2 = this.s;
        appCompatTextView3.setEnabled(aVar.i(linkedHashSet, linkedHashSet2));
        Context context = view.getContext();
        kotlin.jvm.internal.i.e(context, "view.context");
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-2121867193")) {
            iSurgeon3.surgeon$dispatch("-2121867193", new Object[]{this, context});
        } else {
            try {
                String str2 = this.y;
                if (str2 == null || str2.length() == 0) {
                    TextView textView6 = this.l;
                    if (textView6 == null) {
                        kotlin.jvm.internal.i.o("tvReceiptGoodsDialogTitle");
                        throw null;
                    }
                    textView6.setText(context.getString(2131889878));
                } else {
                    TextView textView7 = this.l;
                    if (textView7 == null) {
                        kotlin.jvm.internal.i.o("tvReceiptGoodsDialogTitle");
                        throw null;
                    }
                    textView7.setText(this.y);
                }
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
        if (linkedHashSet.size() == 1 && linkedHashSet.containsAll(linkedHashSet2)) {
            TouchDelegateCheckBox touchDelegateCheckBox2 = this.j;
            if (touchDelegateCheckBox2 == null) {
                kotlin.jvm.internal.i.o("omCkSelectAll");
                throw null;
            }
            touchDelegateCheckBox2.setChecked(true);
            TouchDelegateCheckBox touchDelegateCheckBox3 = this.j;
            if (touchDelegateCheckBox3 == null) {
                kotlin.jvm.internal.i.o("omCkSelectAll");
                throw null;
            }
            touchDelegateCheckBox3.setVisibility(8);
            TextView textView8 = this.k;
            if (textView8 == null) {
                kotlin.jvm.internal.i.o("tvOmSelectAllText");
                throw null;
            }
            textView8.setVisibility(8);
        }
        TouchDelegateCheckBox touchDelegateCheckBox4 = this.j;
        if (touchDelegateCheckBox4 == null) {
            kotlin.jvm.internal.i.o("omCkSelectAll");
            throw null;
        }
        touchDelegateCheckBox4.setOnCheckedChangeListener(null);
        TouchDelegateCheckBox touchDelegateCheckBox5 = this.j;
        if (touchDelegateCheckBox5 == null) {
            kotlin.jvm.internal.i.o("omCkSelectAll");
            throw null;
        }
        touchDelegateCheckBox5.setOnClickListener(new com.alibaba.aliexpress.android.search.widget.b(this, 1));
        AppCompatTextView appCompatTextView4 = this.m;
        if (appCompatTextView4 != null) {
            appCompatTextView4.setOnClickListener(new b0(this, 2));
        } else {
            kotlin.jvm.internal.i.o("btConfirmDelivery");
            throw null;
        }
    }
}
