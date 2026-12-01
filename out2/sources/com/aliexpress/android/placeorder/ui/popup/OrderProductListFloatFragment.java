package com.aliexpress.android.placeorder.ui.popup;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.android.placeorder.types.productitem.Product;
import com.aliexpress.android.placeorder.types.productitem.Sku;
import com.aliexpress.android.placeorder.ui.popup.compliance.HtmlNavUtils;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/popup/OrderProductListFloatFragment;", "Lcom/aliexpress/android/placeorder/ui/popup/UseCouponDialogFragment;", "<init>", "()V", "OrderProductListAdapter", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OrderProductListFloatFragment extends UseCouponDialogFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public ArrayList<Product> l = new ArrayList<>();

    @NotNull
    public String m = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public String n = InitSecurityBridge.BLANK_STRING;
    public boolean o;

    public final class OrderProductListAdapter extends RecyclerView.Adapter<ItemViewHolder> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final List<Product> a;
        public final /* synthetic */ OrderProductListFloatFragment b;

        public final class ItemViewHolder extends RecyclerView.ViewHolder {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final RemoteImageView a;

            @NotNull
            public final TextView b;

            @NotNull
            public final ViewGroup c;

            @NotNull
            public final ViewGroup d;

            @NotNull
            public final ViewGroup e;

            @NotNull
            public final TextView f;

            @NotNull
            public final TextView g;

            @NotNull
            public final RemoteImageView h;

            public ItemViewHolder(View view) {
                super(view);
                RemoteImageView remoteImageViewFindViewById = view.findViewById(2131365838);
                kotlin.jvm.internal.i.e(remoteImageViewFindViewById, "view.findViewById(R.id.riv_consolidation_icon)");
                this.a = remoteImageViewFindViewById;
                View viewFindViewById = view.findViewById(2131367764);
                kotlin.jvm.internal.i.e(viewFindViewById, "view.findViewById(R.id.tv_product_title)");
                this.b = (TextView) viewFindViewById;
                View viewFindViewById2 = view.findViewById(2131368429);
                kotlin.jvm.internal.i.e(viewFindViewById2, "view.findViewById(R.id.view_price_container)");
                this.c = (ViewGroup) viewFindViewById2;
                View viewFindViewById3 = view.findViewById(2131365516);
                kotlin.jvm.internal.i.e(viewFindViewById3, "view.findViewById(R.id.p…_icon_tag_area_container)");
                this.d = (ViewGroup) viewFindViewById3;
                View viewFindViewById4 = view.findViewById(2131365534);
                kotlin.jvm.internal.i.e(viewFindViewById4, "view.findViewById(R.id.p…_text_tag_area_container)");
                this.e = (ViewGroup) viewFindViewById4;
                View viewFindViewById5 = view.findViewById(2131365533);
                kotlin.jvm.internal.i.e(viewFindViewById5, "view.findViewById(R.id.product_sku_info)");
                this.f = (TextView) viewFindViewById5;
                View viewFindViewById6 = view.findViewById(2131365513);
                kotlin.jvm.internal.i.e(viewFindViewById6, "view.findViewById(R.id.product_desc_info)");
                this.g = (TextView) viewFindViewById6;
                RemoteImageView remoteImageViewFindViewById2 = view.findViewById(2131365866);
                kotlin.jvm.internal.i.e(remoteImageViewFindViewById2, "view.findViewById(R.id.riv_product_image)");
                this.h = remoteImageViewFindViewById2;
            }

            public final void S(@Nullable Product product) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-11155709")) {
                    iSurgeon.surgeon$dispatch("-11155709", new Object[]{this, product});
                    return;
                }
                if (product == null) {
                    return;
                }
                String str = product.img;
                if (str != null) {
                    this.h.load(str);
                }
                String str2 = product.bottomRightIconUrl;
                RemoteImageView remoteImageView = this.a;
                if (str2 != null) {
                    remoteImageView.setVisibility(0);
                    remoteImageView.load(product.bottomRightIconUrl);
                } else {
                    remoteImageView.setVisibility(8);
                }
                String str3 = product.title;
                TextView textView = this.b;
                if (str3 == null || str3.length() == 0) {
                    textView.setVisibility(8);
                } else {
                    textView.setVisibility(0);
                    textView.setText(product.title);
                }
                com.aliexpress.android.placeorder.ui.floors.productitem.d.b(this.c, product.prices);
                com.aliexpress.android.placeorder.ui.floors.productitem.d.c(this.d, product.iconTagContainer);
                com.aliexpress.android.placeorder.ui.floors.productitem.d.c(this.e, product.textTagContainer);
                Sku sku = product.sku;
                if (sku != null) {
                    String str4 = sku.skuInfo;
                    TextView textView2 = this.f;
                    if (str4 == null || str4.length() == 0) {
                        textView2.setVisibility(8);
                    } else {
                        textView2.setVisibility(0);
                        textView2.setText(sku.skuInfo);
                    }
                }
                String str5 = product.invalidRichText;
                String str6 = product.invalidText;
                int color = Color.parseColor("#F9832E");
                TextView textView3 = this.g;
                textView3.setTextColor(color);
                if ((str5 == null || w.E(str5)) && (str6 == null || w.E(str6))) {
                    textView3.setVisibility(8);
                    return;
                }
                textView3.setVisibility(0);
                if (str5 == null || w.E(str5)) {
                    textView3.setText(str6);
                    return;
                }
                textView3.setText(com.aliexpress.htmlspannable.a.a(textView3, str5));
                textView3.setMovementMethod(LinkMovementMethod.getInstance());
                HtmlNavUtils htmlNavUtils = HtmlNavUtils.a;
                final OrderProductListFloatFragment orderProductListFloatFragment = OrderProductListAdapter.this.b;
                htmlNavUtils.b(textView3, new kv1.l<String, kotlin.l>() { // from class: com.aliexpress.android.placeorder.ui.popup.OrderProductListFloatFragment$OrderProductListAdapter$ItemViewHolder$bindData$3
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((String) obj);
                        return kotlin.l.a;
                    }

                    public final void invoke(@NotNull String str7) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "734428270")) {
                            iSurgeon2.surgeon$dispatch("734428270", new Object[]{this, str7});
                            return;
                        }
                        kotlin.jvm.internal.i.f(str7, DialogData.ActionBtn.ACTION_URL);
                        if (w.u(str7, "address", false)) {
                            orderProductListFloatFragment.H2(0, "address_edit_from_float", h0.b(new Pair(DialogData.ActionBtn.ACTION_URL, str7)));
                        }
                    }
                });
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public OrderProductListAdapter(@NotNull OrderProductListFloatFragment orderProductListFloatFragment, List<? extends Product> list) {
            kotlin.jvm.internal.i.f(list, "dataList");
            this.b = orderProductListFloatFragment;
            this.a = list;
        }

        public final int getItemCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-110188453") ? ((Integer) iSurgeon.surgeon$dispatch("-110188453", new Object[]{this})).intValue() : this.a.size();
        }

        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            ItemViewHolder itemViewHolder = (ItemViewHolder) viewHolder;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-980599849")) {
                iSurgeon.surgeon$dispatch("-980599849", new Object[]{this, itemViewHolder, Integer.valueOf(i)});
            } else {
                kotlin.jvm.internal.i.f(itemViewHolder, "holder");
                itemViewHolder.S(this.a.get(i));
            }
        }

        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-558835265")) {
                return (ItemViewHolder) iSurgeon.surgeon$dispatch("-558835265", new Object[]{this, viewGroup, Integer.valueOf(i)});
            }
            View viewB = c8.a.b(2131559528, viewGroup, viewGroup, "parent", false);
            kotlin.jvm.internal.i.e(viewB, "view");
            return new ItemViewHolder(viewB);
        }
    }

    public static void Q2(OrderProductListFloatFragment orderProductListFloatFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1518726421")) {
            iSurgeon.surgeon$dispatch("1518726421", new Object[]{orderProductListFloatFragment, view});
            return;
        }
        kotlin.jvm.internal.i.f(orderProductListFloatFragment, "this$0");
        orderProductListFloatFragment.H2(10095, "order_product_remove_event", h0.b(new Pair("needRemove", Boolean.TRUE)));
        ke.i.F("PlaceOrder", "UnableItem_Remove", (Map) null);
        orderProductListFloatFragment.dismiss();
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.UseCouponDialogFragment
    @NotNull
    public final View N2(@NotNull LayoutInflater layoutInflater) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1178674240")) {
            return (View) iSurgeon.surgeon$dispatch("1178674240", new Object[]{this, layoutInflater});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "mInflater");
        View viewInflate = layoutInflater.inflate(2131559514, (ViewGroup) null);
        kotlin.jvm.internal.i.e(viewInflate, "mInflater.inflate(R.layo…order_product_list, null)");
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(2131365530);
        kotlin.jvm.internal.i.e(recyclerViewFindViewById, "view.findViewById(R.id.product_recyclerview)");
        View viewFindViewById = viewInflate.findViewById(2131366583);
        kotlin.jvm.internal.i.e(viewFindViewById, "view.findViewById(R.id.subtitle)");
        TextView textView = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(2131362500);
        kotlin.jvm.internal.i.e(viewFindViewById2, "view.findViewById(R.id.btn_done)");
        TextView textView2 = (TextView) viewFindViewById2;
        recyclerViewFindViewById.setAdapter(new OrderProductListAdapter(this, this.l));
        if (!TextUtils.isEmpty(this.n)) {
            textView.setText(this.n);
            textView.setVisibility(0);
        }
        if (this.o) {
            Context context = getContext();
            textView2.setText(context != null ? context.getString(2131887320) : null);
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
        textView2.setOnClickListener(new d(this, 0));
        if (this.o) {
            ke.i.f("Page_PlaceOrder", "UnableItem_Window", (Map) null);
        }
        return viewInflate;
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.UseCouponDialogFragment
    @NotNull
    public final String P2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-3051576") ? (String) iSurgeon.surgeon$dispatch("-3051576", new Object[]{this}) : this.m;
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.UseCouponDialogFragment, com.aliexpress.android.placeorder.ui.popup.POBaseDialogFragment
    public final void onCreate(@Nullable Bundle bundle) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "814488661")) {
            iSurgeon.surgeon$dispatch("814488661", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("title");
            String str = InitSecurityBridge.BLANK_STRING;
            if (string == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            this.m = string;
            String string2 = arguments.getString("subtitle");
            if (string2 != null) {
                str = string2;
            }
            this.n = str;
            this.o = arguments.getBoolean("canRemove");
            try {
                Object object = JSON.parseObject(arguments.getString("floatFragDataKey"), new TypeReference<ArrayList<Product>>() { // from class: com.aliexpress.android.placeorder.ui.popup.OrderProductListFloatFragment$onCreate$1$1$1
                }, new Feature[0]);
                kotlin.jvm.internal.i.e(object, "parseObject(productListJ…ArrayList<Product>>() {})");
                this.l = (ArrayList) object;
                obj = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Result.box-impl(obj);
        }
    }

    public final void onDismiss(@NotNull DialogInterface dialogInterface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1968955711")) {
            iSurgeon.surgeon$dispatch("-1968955711", new Object[]{this, dialogInterface});
            return;
        }
        kotlin.jvm.internal.i.f(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        if (this.o) {
            ke.i.F("PlaceOrder", "UnableItem_close", (Map) null);
        }
    }
}
