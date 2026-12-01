package com.aliexpress.android.placeorder.ui.floors.productitem;

import android.R;
import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.image.scale.PainterScaleType;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.aliexpresshd.push.ui.NotificationEditTextForPhone;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.android.placeorder.types.productitem.Product;
import com.aliexpress.android.placeorder.types.productitem.Sku;
import com.aliexpress.android.placeorder.ui.popup.POBaseDialogFragment;
import com.aliexpress.android.placeorder.ui.widget.PoCounterView;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.module.qrcode.album.ImageSearchAlbumFragment;
import com.aliexpress.module.qrcode.history.QRHistoryConfirmDialog;
import com.aliexpress.sky.user.ui.fragments.SkyDetainUserDialogFragment;
import com.aliexpress.w.library.page.setting.UpdatePwdActivity;
import com.aliexpress.w.library.page.setting.fragment.WalletSettingFragment;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.collections.r;
import kotlin.l;
import kotlin.text.s;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/floors/productitem/ProductListDialogFragment;", "Lcom/aliexpress/android/placeorder/ui/popup/POBaseDialogFragment;", "<init>", "()V", "ProductListAdapter", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ProductListDialogFragment extends POBaseDialogFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String j;

    @Nullable
    public List<? extends Product> k;

    @Nullable
    public String l;

    @Nullable
    public String m;

    @Nullable
    public String n;

    @Nullable
    public String o;

    @Nullable
    public ProductListAdapter q;

    @NotNull
    public final ArrayList i = new ArrayList();

    @NotNull
    public final a p = new a();

    public static final class ProductListAdapter extends RecyclerView.Adapter<ItemViewHolder> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final ArrayList a;

        @NotNull
        public final com.aliexpress.android.placeorder.ui.floors.productitem.a.InterfaceC0077a b;

        @Nullable
        public final String c;

        @Nullable
        public final String d;

        @Nullable
        public final String e;

        @Nullable
        public final String f;

        public final class ItemViewHolder extends RecyclerView.ViewHolder {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final com.aliexpress.android.placeorder.ui.floors.productitem.a.InterfaceC0077a a;

            @NotNull
            public final RemoteImageView b;

            @NotNull
            public final TextView c;

            @NotNull
            public final LinearLayout d;

            @NotNull
            public final TextView e;

            @NotNull
            public final PoCounterView f;

            @NotNull
            public final TextView g;

            @NotNull
            public final ViewGroup h;

            @NotNull
            public final ViewGroup i;

            @NotNull
            public final ViewGroup j;

            @NotNull
            public final LinearLayout k;

            @NotNull
            public final TextView l;

            @NotNull
            public final TextView m;
            public final /* synthetic */ ProductListAdapter n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ItemViewHolder(@NotNull ProductListAdapter productListAdapter, @NotNull View view, com.aliexpress.android.placeorder.ui.floors.productitem.a.InterfaceC0077a interfaceC0077a) {
                super(view);
                kotlin.jvm.internal.i.f(interfaceC0077a, "quantityChangeCallback");
                this.n = productListAdapter;
                this.a = interfaceC0077a;
                RemoteImageView remoteImageViewFindViewById = view.findViewById(2131365866);
                kotlin.jvm.internal.i.e(remoteImageViewFindViewById, "view.findViewById(R.id.riv_product_image)");
                this.b = remoteImageViewFindViewById;
                View viewFindViewById = view.findViewById(2131367764);
                kotlin.jvm.internal.i.e(viewFindViewById, "view.findViewById(R.id.tv_product_title)");
                this.c = (TextView) viewFindViewById;
                View viewFindViewById2 = view.findViewById(2131368429);
                kotlin.jvm.internal.i.e(viewFindViewById2, "view.findViewById(R.id.view_price_container)");
                this.d = (LinearLayout) viewFindViewById2;
                View viewFindViewById3 = view.findViewById(2131367759);
                kotlin.jvm.internal.i.e(viewFindViewById3, "view.findViewById(R.id.tv_product_mask)");
                this.e = (TextView) viewFindViewById3;
                View viewFindViewById4 = view.findViewById(2131362249);
                kotlin.jvm.internal.i.e(viewFindViewById4, "view.findViewById(R.id.area_quantity)");
                this.f = (PoCounterView) viewFindViewById4;
                View viewFindViewById5 = view.findViewById(2131365533);
                kotlin.jvm.internal.i.e(viewFindViewById5, "view.findViewById(R.id.product_sku_info)");
                this.g = (TextView) viewFindViewById5;
                View viewFindViewById6 = view.findViewById(2131365516);
                kotlin.jvm.internal.i.e(viewFindViewById6, "view.findViewById(R.id.p…_icon_tag_area_container)");
                this.h = (ViewGroup) viewFindViewById6;
                View viewFindViewById7 = view.findViewById(2131365534);
                kotlin.jvm.internal.i.e(viewFindViewById7, "view.findViewById(R.id.p…_text_tag_area_container)");
                this.i = (ViewGroup) viewFindViewById7;
                View viewFindViewById8 = view.findViewById(2131365514);
                kotlin.jvm.internal.i.e(viewFindViewById8, "view.findViewById(R.id.p…_text_tag_area_container)");
                this.j = (ViewGroup) viewFindViewById8;
                View viewFindViewById9 = view.findViewById(2131364648);
                kotlin.jvm.internal.i.e(viewFindViewById9, "view.findViewById(R.id.ll_customInfo)");
                this.k = (LinearLayout) viewFindViewById9;
                View viewFindViewById10 = view.findViewById(2131367264);
                kotlin.jvm.internal.i.e(viewFindViewById10, "view.findViewById(R.id.tv_custom)");
                this.l = (TextView) viewFindViewById10;
                View viewFindViewById11 = view.findViewById(2131367265);
                kotlin.jvm.internal.i.e(viewFindViewById11, "view.findViewById(R.id.tv_custom_right_arrow)");
                this.m = (TextView) viewFindViewById11;
            }

            public static void S(View view, String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1157216034")) {
                    iSurgeon.surgeon$dispatch("1157216034", new Object[]{str, view});
                } else {
                    androidx.recyclerview.widget.a.c(view, str);
                }
            }

            public final void T(@NotNull final com.aliexpress.android.placeorder.ui.floors.productitem.a aVar, final int i) {
                String string;
                String str;
                final int i2 = 0;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1472913206")) {
                    iSurgeon.surgeon$dispatch("-1472913206", new Object[]{this, aVar, Integer.valueOf(i)});
                    return;
                }
                kotlin.jvm.internal.i.f(aVar, "innerVM");
                if (aVar.c()) {
                    ((RecyclerView.ViewHolder) this).itemView.setVisibility(8);
                    return;
                }
                ((RecyclerView.ViewHolder) this).itemView.setVisibility(0);
                TextView textView = this.c;
                textView.setTextDirection(5);
                TextView textView2 = this.g;
                textView2.setTextDirection(5);
                TextView textView3 = this.l;
                textView3.setTextDirection(5);
                textView2.setGravity(com.aliexpress.service.utils.a.p(((RecyclerView.ViewHolder) this).itemView.getContext()) ? 8388613 : 8388611);
                String strE = aVar.e();
                if (strE != null && strE.length() != 0) {
                    PainterScaleType painterScaleType = PainterScaleType.CENTER_CROP;
                    RemoteImageView remoteImageView = this.b;
                    remoteImageView.setPainterImageScaleType(painterScaleType);
                    remoteImageView.load(aVar.e());
                }
                TextView textView4 = this.e;
                textView4.setVisibility(8);
                String strF = aVar.f();
                if (strF != null && strF.length() != 0) {
                    textView4.setText(aVar.f());
                    textView4.setVisibility(0);
                }
                String strO = aVar.o();
                if (strO == null || strO.length() == 0) {
                    textView.setVisibility(8);
                } else {
                    textView.setVisibility(0);
                    textView.setText(aVar.o());
                }
                JSONObject jSONObjectA = aVar.a();
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1787503997")) {
                    iSurgeon2.surgeon$dispatch("1787503997", new Object[]{this, jSONObjectA});
                } else {
                    LinearLayout linearLayout = this.k;
                    if (jSONObjectA == null || (string = jSONObjectA.getString(AEDetailRichTextBannerItem.TYPE_TEXT)) == null || !(!w.E(string))) {
                        linearLayout.setVisibility(8);
                    } else {
                        linearLayout.setVisibility(0);
                        linearLayout.setLayoutDirection(3);
                        textView3.setTextDirection(5);
                        textView3.setText(jSONObjectA.getString(AEDetailRichTextBannerItem.TYPE_TEXT));
                        final String string2 = jSONObjectA.getString(DialogData.ActionBtn.ACTION_URL);
                        if (string2 == null) {
                            string2 = jSONObjectA.getString("actionTarget");
                        }
                        TextView textView5 = this.m;
                        if (string2 == null || w.E(string2)) {
                            textView5.setVisibility(8);
                            linearLayout.setOnClickListener(null);
                        } else {
                            textView5.setVisibility(0);
                            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.placeorder.ui.floors.productitem.g
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    switch (i2) {
                                        case 0:
                                            ProductListDialogFragment.ProductListAdapter.ItemViewHolder.S(view, (String) string2);
                                            break;
                                        case 1:
                                            WalletSettingFragment.J2((WalletSettingFragment) string2, view);
                                            break;
                                        case 2:
                                            ((ImageSearchAlbumFragment) string2).doBack();
                                            break;
                                        case 3:
                                            SkyDetainUserDialogFragment.G2((SkyDetainUserDialogFragment) string2, view);
                                            break;
                                        default:
                                            NotificationEditTextForPhone.a((NotificationEditTextForPhone) string2, view);
                                            break;
                                    }
                                }
                            });
                        }
                    }
                }
                textView2.setVisibility(8);
                Sku skuM = aVar.m();
                if (skuM != null && (str = skuM.skuInfo) != null && str.length() > 0) {
                    textView2.setVisibility(0);
                    textView2.setText(str);
                }
                d.b(this.d, aVar.g());
                d.c(this.h, aVar.d());
                d.c(this.i, aVar.n());
                d.c(this.j, aVar.b());
                Integer numH = s.h(aVar.l());
                final PoCounterView poCounterView = this.f;
                if (numH != null) {
                    poCounterView.setCount(numH.intValue());
                }
                poCounterView.setMinusEnable(aVar.r());
                poCounterView.setPlusEnable(aVar.s() && aVar.i() < aVar.j());
                if (aVar.p() && aVar.i() == aVar.k()) {
                    poCounterView.setMinusEnable(false);
                }
                final ProductListAdapter productListAdapter = this.n;
                if (productListAdapter.a.size() == 1 && aVar.i() == aVar.k()) {
                    poCounterView.setMinusEnable(false);
                }
                poCounterView.setOnCountChangeListener(new PoCounterView.b() { // from class: com.aliexpress.android.placeorder.ui.floors.productitem.ProductListDialogFragment$ProductListAdapter$ItemViewHolder$bindData$2$2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @Override // com.aliexpress.android.placeorder.ui.widget.PoCounterView.b
                    public final void a(int i3) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-1237720728")) {
                            iSurgeon3.surgeon$dispatch("-1237720728", new Object[]{this, Integer.valueOf(i3)});
                            return;
                        }
                        if (poCounterView.isMinusEnabled()) {
                            final a aVar2 = aVar;
                            if (aVar2.p() && aVar2.i() == aVar2.k()) {
                                return;
                            }
                            ProductListDialogFragment.ProductListAdapter productListAdapter2 = productListAdapter;
                            if (productListAdapter2.a.size() == 1 && aVar2.i() == aVar2.k()) {
                                return;
                            }
                            int i4 = aVar2.i() - 1;
                            int iK = aVar2.k();
                            final int i5 = i;
                            final ProductListDialogFragment.ProductListAdapter.ItemViewHolder itemViewHolder = this;
                            if (i4 >= iK) {
                                itemViewHolder.a.a(aVar2, i5, i4);
                                return;
                            }
                            d90.c cVar = d90.c.a;
                            Context context = ((RecyclerView.ViewHolder) itemViewHolder).itemView.getContext();
                            kotlin.jvm.internal.i.e(context, "itemView.context");
                            cVar.a(context, productListAdapter2.c, productListAdapter2.d, productListAdapter2.e, productListAdapter2.f, new kv1.a<l>() { // from class: com.aliexpress.android.placeorder.ui.floors.productitem.ProductListDialogFragment$ProductListAdapter$ItemViewHolder$bindData$2$2$onMinusClick$1
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m883invoke();
                                    return l.a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m883invoke() {
                                    ISurgeon iSurgeon4 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon4, "919207190")) {
                                        iSurgeon4.surgeon$dispatch("919207190", new Object[]{this});
                                    } else {
                                        itemViewHolder.a.a(aVar2, i5, 0);
                                    }
                                }
                            });
                        }
                    }

                    @Override // com.aliexpress.android.placeorder.ui.widget.PoCounterView.b
                    public final void b(int i3) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-510078357")) {
                            iSurgeon3.surgeon$dispatch("-510078357", new Object[]{this, Integer.valueOf(i3)});
                            return;
                        }
                        a aVar2 = aVar;
                        if (aVar2.q()) {
                            ProductListDialogFragment.ProductListAdapter.ItemViewHolder itemViewHolder = this;
                            int i4 = i;
                            try {
                                j jVar = j.a;
                                Context context = ((RecyclerView.ViewHolder) itemViewHolder).itemView.getContext();
                                kotlin.jvm.internal.i.e(context, "itemView.context");
                                jVar.c(context, aVar2, i4, itemViewHolder.a);
                                Result.constructor-impl(l.a);
                            } catch (Throwable th) {
                                Result.constructor-impl(kotlin.g.a(th));
                            }
                        }
                    }

                    @Override // com.aliexpress.android.placeorder.ui.widget.PoCounterView.b
                    public final void c(int i3) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "793187002")) {
                            iSurgeon3.surgeon$dispatch("793187002", new Object[]{this, Integer.valueOf(i3)});
                            return;
                        }
                        a aVar2 = aVar;
                        int i4 = aVar2.i();
                        int iJ = aVar2.j();
                        ProductListDialogFragment.ProductListAdapter.ItemViewHolder itemViewHolder = this;
                        if (i4 < iJ) {
                            itemViewHolder.a.a(aVar2, i, aVar2.i() + 1);
                            return;
                        }
                        String strH = aVar2.h();
                        if (w.E(strH)) {
                            strH = MessageFormat.format(((RecyclerView.ViewHolder) itemViewHolder).itemView.getContext().getResources().getString(2131890330), Integer.valueOf(aVar2.j()));
                        }
                        Toast.makeText(((RecyclerView.ViewHolder) itemViewHolder).itemView.getContext(), strH, 1).show();
                    }
                });
            }
        }

        public ProductListAdapter(@NotNull ArrayList arrayList, @NotNull com.aliexpress.android.placeorder.ui.floors.productitem.a.InterfaceC0077a interfaceC0077a, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            kotlin.jvm.internal.i.f(arrayList, "dataList");
            kotlin.jvm.internal.i.f(interfaceC0077a, "quantityChangeCallback");
            this.a = arrayList;
            this.b = interfaceC0077a;
            this.c = str;
            this.d = str2;
            this.e = str3;
            this.f = str4;
        }

        public final int getItemCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1324689730") ? ((Integer) iSurgeon.surgeon$dispatch("-1324689730", new Object[]{this})).intValue() : this.a.size();
        }

        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            ItemViewHolder itemViewHolder = (ItemViewHolder) viewHolder;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1068814374")) {
                iSurgeon.surgeon$dispatch("-1068814374", new Object[]{this, itemViewHolder, Integer.valueOf(i)});
            } else {
                kotlin.jvm.internal.i.f(itemViewHolder, "holder");
                itemViewHolder.T((com.aliexpress.android.placeorder.ui.floors.productitem.a) this.a.get(i), i);
            }
        }

        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-814727396")) {
                return (ItemViewHolder) iSurgeon.surgeon$dispatch("-814727396", new Object[]{this, viewGroup, Integer.valueOf(i)});
            }
            View viewB = c8.a.b(2131559520, viewGroup, viewGroup, "parent", false);
            kotlin.jvm.internal.i.e(viewB, "view");
            return new ItemViewHolder(this, viewB, this.b);
        }

        @SuppressLint({"NotifyDataSetChanged"})
        public final void p(@NotNull List<? extends Product> list) {
            int i = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-880148091")) {
                iSurgeon.surgeon$dispatch("-880148091", new Object[]{this, list});
                return;
            }
            kotlin.jvm.internal.i.f(list, "productList");
            ArrayList arrayList = this.a;
            arrayList.clear();
            List<? extends Product> list2 = list;
            ArrayList arrayList2 = new ArrayList(kotlin.collections.s.m(list2));
            for (Object obj : list2) {
                int i2 = i + 1;
                if (i < 0) {
                    r.l();
                    throw null;
                }
                com.aliexpress.android.placeorder.ui.floors.productitem.a aVar = new com.aliexpress.android.placeorder.ui.floors.productitem.a((Product) obj);
                if (list.size() == 1 && aVar.i() == 1) {
                    aVar.t();
                }
                arrayList2.add(aVar);
                i = i2;
            }
            arrayList.addAll(arrayList2);
            notifyDataSetChanged();
        }
    }

    public static final class a implements com.aliexpress.android.placeorder.ui.floors.productitem.a.InterfaceC0077a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // com.aliexpress.android.placeorder.ui.floors.productitem.a.InterfaceC0077a
        public final void a(@NotNull com.aliexpress.android.placeorder.ui.floors.productitem.a aVar, int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "310251183")) {
                iSurgeon.surgeon$dispatch("310251183", new Object[]{this, aVar, Integer.valueOf(i), Integer.valueOf(i2)});
                return;
            }
            kotlin.jvm.internal.i.f(aVar, "pd");
            ProductListDialogFragment productListDialogFragment = ProductListDialogFragment.this;
            productListDialogFragment.H2(i, "quantity_change", i0.i(new Pair[]{new Pair("count", Integer.valueOf(i2)), new Pair("componentKey", productListDialogFragment.j)}));
        }
    }

    public static void K2(ProductListDialogFragment productListDialogFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "405753898")) {
            iSurgeon.surgeon$dispatch("405753898", new Object[]{productListDialogFragment, view});
        } else {
            productListDialogFragment.dismissAllowingStateLoss();
        }
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.POBaseDialogFragment
    public final boolean I2(@NotNull e80.a aVar) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-294616379")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-294616379", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, "event");
        if ((aVar instanceof e80.a.k) && kotlin.jvm.internal.i.a(((e80.a.k) aVar).a(), this.j)) {
            try {
                ArrayList arrayList = (ArrayList) JSON.parseObject(((e80.a.k) aVar).b(), new TypeReference<ArrayList<Product>>() { // from class: com.aliexpress.android.placeorder.ui.floors.productitem.ProductListDialogFragment$onFloorEvent$1$pdList$1
                }, new Feature[0]);
                kotlin.jvm.internal.i.e(arrayList, "pdList");
                String strA = ((e80.a.k) aVar).a();
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1750704145")) {
                    iSurgeon2.surgeon$dispatch("-1750704145", new Object[]{this, arrayList, strA});
                } else if (!isVisible() || strA == null || (str = this.j) == null || str.equals(strA)) {
                    ProductListAdapter productListAdapter = this.q;
                    if (productListAdapter != null) {
                        productListAdapter.p(arrayList);
                    }
                    this.j = strA;
                }
                Result.constructor-impl(l.a);
                return false;
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
        return false;
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.POBaseDialogFragment
    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-153351938")) {
            iSurgeon.surgeon$dispatch("-153351938", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setStyle(1, 2131952269);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.l = arguments.getString("deleteDialogTitle");
            this.m = arguments.getString("deleteDialogContent");
            this.n = arguments.getString("deleteConfirmText");
            this.o = arguments.getString("deleteCancelText");
            this.j = arguments.getString("componentKey");
            try {
                this.k = (List) JSON.parseObject(arguments.getString("productList"), new TypeReference<ArrayList<Product>>() { // from class: com.aliexpress.android.placeorder.ui.floors.productitem.ProductListDialogFragment$onCreate$1$1$1
                }, new Feature[0]);
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }

    @NotNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-786327639")) {
            return (Dialog) iSurgeon.surgeon$dispatch("-786327639", new Object[]{this, bundle});
        }
        Dialog dialogOnCreateDialog = super/*androidx.fragment.app.n*/.onCreateDialog(bundle);
        kotlin.jvm.internal.i.e(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setWindowAnimations(2131952012);
        }
        return dialogOnCreateDialog;
    }

    @NotNull
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        String string;
        ProductListAdapter productListAdapter;
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "529935302")) {
            return (View) iSurgeon.surgeon$dispatch("529935302", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131559521, viewGroup, false);
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(2131365530);
        ProductListAdapter productListAdapter2 = new ProductListAdapter(this.i, this.p, this.l, this.m, this.n, this.o);
        this.q = productListAdapter2;
        recyclerViewFindViewById.setAdapter(productListAdapter2);
        List<? extends Product> list = this.k;
        if (list != null && (productListAdapter = this.q) != null) {
            productListAdapter.p(list);
        }
        TextView textView = (TextView) viewInflate.findViewById(2131367294);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("title")) == null) {
            string = "Item details";
        }
        textView.setText(string);
        viewInflate.findViewById(2131362576).setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.placeorder.ui.floors.productitem.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        ProductListDialogFragment.K2((ProductListDialogFragment) this, view);
                        break;
                    case 1:
                        UpdatePwdActivity.u((UpdatePwdActivity) this, view);
                        break;
                    case 2:
                        QRHistoryConfirmDialog.E2((QRHistoryConfirmDialog) this, view);
                        break;
                    default:
                        NotificationEditTextForPhone.c((NotificationEditTextForPhone) this, view);
                        break;
                }
            }
        });
        return viewInflate;
    }

    public final void onDismiss(@NotNull DialogInterface dialogInterface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-565564680")) {
            iSurgeon.surgeon$dispatch("-565564680", new Object[]{this, dialogInterface});
            return;
        }
        kotlin.jvm.internal.i.f(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        this.j = null;
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.POBaseDialogFragment
    public final void onStart() {
        Window window;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "87543062")) {
            iSurgeon.surgeon$dispatch("87543062", new Object[]{this});
            return;
        }
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(-1, -2);
        window.setGravity(80);
        window.setBackgroundDrawableResource(R.color.transparent);
    }

    public final void show(@NotNull FragmentManager fragmentManager, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1635562465")) {
            iSurgeon.surgeon$dispatch("1635562465", new Object[]{this, fragmentManager, str});
            return;
        }
        kotlin.jvm.internal.i.f(fragmentManager, "manager");
        try {
            androidx.fragment.app.b bVar = new androidx.fragment.app.b(fragmentManager);
            Fragment fragmentB = fragmentManager.B(str);
            if (fragmentB != null) {
                bVar.i(fragmentB);
            }
            bVar.d((String) null);
            bVar.o(true);
            if (isAdded()) {
                dismissAllowingStateLoss();
            }
            super.show(fragmentManager, str);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
