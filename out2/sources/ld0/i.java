package ld0;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.photopickerv2.activity.product.ProductImagePickerFragment;
import com.aliexpress.component.photopickerv2.bean.ImageItem;
import com.aliexpress.component.photopickerv2.bean.product.Product;
import com.aliexpress.component.photopickerv2.bean.selectconfig.MultiSelectConfig;
import com.aliexpress.component.photopickerv2.presenter.IPickerPresenter;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TypeCastException;
import od0.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i extends RecyclerView.Adapter<a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final Resources a;
    public final ArrayList<Product> b;
    public final MultiSelectConfig c;
    public final IPickerPresenter d;
    public final ProductImagePickerFragment e;

    public final class a extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public CheckBox a;

        @NotNull
        public RemoteImageView b;

        @NotNull
        public TextView c;

        @NotNull
        public TextView d;

        @NotNull
        public TextView e;

        @NotNull
        public TextView f;

        @NotNull
        public TextView g;

        @NotNull
        public RecyclerView h;

        @NotNull
        public View i;

        public a() {
            throw null;
        }

        @NotNull
        public final CheckBox S() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1657028786") ? (CheckBox) iSurgeon.surgeon$dispatch("1657028786", new Object[]{this}) : this.a;
        }

        @NotNull
        public final RemoteImageView T() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1865852191") ? (RemoteImageView) iSurgeon.surgeon$dispatch("1865852191", new Object[]{this}) : this.b;
        }

        @NotNull
        public final RecyclerView U() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1550361024") ? (RecyclerView) iSurgeon.surgeon$dispatch("1550361024", new Object[]{this}) : this.h;
        }

        @NotNull
        public final TextView V() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-971480501") ? (TextView) iSurgeon.surgeon$dispatch("-971480501", new Object[]{this}) : this.f;
        }

        @NotNull
        public final TextView W() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1665884733") ? (TextView) iSurgeon.surgeon$dispatch("-1665884733", new Object[]{this}) : this.e;
        }

        @NotNull
        public final TextView X() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2035191639") ? (TextView) iSurgeon.surgeon$dispatch("-2035191639", new Object[]{this}) : this.d;
        }

        @NotNull
        public final View Y() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2001017230") ? (View) iSurgeon.surgeon$dispatch("-2001017230", new Object[]{this}) : this.i;
        }

        @NotNull
        public final TextView Z() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1373914144") ? (TextView) iSurgeon.surgeon$dispatch("1373914144", new Object[]{this}) : this.g;
        }

        @NotNull
        public final TextView a0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2088827732") ? (TextView) iSurgeon.surgeon$dispatch("2088827732", new Object[]{this}) : this.c;
        }
    }

    public static final class b implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Product a;
        public final /* synthetic */ a b;

        public b(Product product, a aVar) {
            this.a = product;
            this.b = aVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) throws TypeCastException {
            int i = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1559958068")) {
                iSurgeon.surgeon$dispatch("1559958068", new Object[]{this, view});
                return;
            }
            RecyclerView recyclerViewU = this.b.U();
            int visibility = recyclerViewU.getVisibility();
            Product product = this.a;
            if (visibility == 0) {
                product.setExpand(false);
                i = 8;
            } else {
                product.setExpand(true);
                RecyclerView.Adapter adapter = recyclerViewU.getAdapter();
                if (adapter == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.aliexpress.component.photopickerv2.adapter.PickerItemAdapter");
                }
                ((h) adapter).s(product.getItemsList());
            }
            recyclerViewU.setVisibility(i);
        }
    }

    public i(@NotNull Resources resources, @NotNull MultiSelectConfig multiSelectConfig, @NotNull IPickerPresenter iPickerPresenter, @NotNull ProductImagePickerFragment productImagePickerFragment) {
        kotlin.jvm.internal.i.g(multiSelectConfig, ManifestProperty.FetchType.CONFIG);
        kotlin.jvm.internal.i.g(iPickerPresenter, "presenter");
        kotlin.jvm.internal.i.g(productImagePickerFragment, "onActionResult");
        this.a = resources;
        this.b = new ArrayList<>();
        this.c = multiSelectConfig;
        this.d = iPickerPresenter;
        this.e = productImagePickerFragment;
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "888144062") ? ((Integer) iSurgeon.surgeon$dispatch("888144062", new Object[]{this})).intValue() : this.b.size();
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1441113241")) {
            return (a) iSurgeon.surgeon$dispatch("-1441113241", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        kotlin.jvm.internal.i.g(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(2131560473, viewGroup, false);
        kotlin.jvm.internal.i.b(viewInflate, "inflater.inflate(R.layou…m_product, parent, false)");
        a aVar = new a(viewInflate);
        View viewFindViewById = viewInflate.findViewById(2131362751);
        kotlin.jvm.internal.i.b(viewFindViewById, "itemView.findViewById(R.id.checked)");
        aVar.a = (CheckBox) viewFindViewById;
        RemoteImageView remoteImageViewFindViewById = viewInflate.findViewById(2131363901);
        kotlin.jvm.internal.i.b(remoteImageViewFindViewById, "itemView.findViewById(R.id.image)");
        aVar.b = remoteImageViewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(2131366812);
        kotlin.jvm.internal.i.b(viewFindViewById2, "itemView.findViewById(R.id.title)");
        aVar.c = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(2131365565);
        kotlin.jvm.internal.i.b(viewFindViewById3, "itemView.findViewById(R.id.promotion)");
        aVar.d = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(2131365489);
        kotlin.jvm.internal.i.b(viewFindViewById4, "itemView.findViewById(R.id.price)");
        aVar.e = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(2131365264);
        kotlin.jvm.internal.i.b(viewFindViewById5, "itemView.findViewById(R.id.original_price)");
        aVar.f = (TextView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(2131366181);
        kotlin.jvm.internal.i.b(viewFindViewById6, "itemView.findViewById(R.id.sales)");
        aVar.g = (TextView) viewFindViewById6;
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(2131366152);
        kotlin.jvm.internal.i.b(recyclerViewFindViewById, "itemView.findViewById(R.id.rv_images)");
        aVar.h = recyclerViewFindViewById;
        View viewFindViewById7 = viewInflate.findViewById(2131365416);
        kotlin.jvm.internal.i.b(viewFindViewById7, "itemView.findViewById(R.…r_item_product_root_view)");
        aVar.i = viewFindViewById7;
        h hVar = new h(k.b.a(), new ArrayList(), this.c, this.d);
        hVar.setHasStableIds(true);
        hVar.t(this.e);
        RecyclerView recyclerViewU = aVar.U();
        recyclerViewU.setLayoutManager(new LinearLayoutManager(recyclerViewU.getContext(), 0, false));
        recyclerViewU.setAdapter(hVar);
        recyclerViewU.setHasFixedSize(true);
        return aVar;
    }

    @NotNull
    public final ArrayList<Product> p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "269055800") ? (ArrayList) iSurgeon.surgeon$dispatch("269055800", new Object[]{this}) : this.b;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(@NotNull a aVar, int i) throws TypeCastException {
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2136913263")) {
            iSurgeon.surgeon$dispatch("2136913263", new Object[]{this, aVar, Integer.valueOf(i)});
            return;
        }
        kotlin.jvm.internal.i.g(aVar, "holder");
        Product product = this.b.get(i);
        RemoteImageView remoteImageViewT = aVar.T();
        Product.Pic mainPic = product.getMainPic();
        remoteImageViewT.load(mainPic != null ? mainPic.getPicUrl() : null);
        aVar.a0().setText(product.getProductName());
        aVar.X().setText(product.getFansPromotionDisplayPrice());
        aVar.W().setText(product.getDisplayPrice());
        aVar.V().setText(product.getOriginDisplayPrice());
        TextView textViewZ = aVar.Z();
        Integer sales = product.getSales();
        textViewZ.setText((sales != null ? sales.intValue() : 0) != 0 ? MessageFormat.format(this.a.getString(2131891510), product.getSales()) : InitSecurityBridge.BLANK_STRING);
        aVar.Y().setOnClickListener(new b(product, aVar));
        RecyclerView recyclerViewU = aVar.U();
        if (product.isExpand()) {
            RecyclerView.Adapter adapter = recyclerViewU.getAdapter();
            if (adapter == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.aliexpress.component.photopickerv2.adapter.PickerItemAdapter");
            }
            ((h) adapter).s(product.getItemsList());
            recyclerViewU.setVisibility(0);
        } else {
            recyclerViewU.setVisibility(8);
        }
        Iterator<ImageItem> it = k.b.a().iterator();
        while (it.hasNext()) {
            long j = it.next().belong2ProductId;
            Long productId = product.getProductId();
            if (productId != null && j == productId.longValue()) {
                aVar.S().setChecked(z);
            }
        }
        z = false;
        aVar.S().setChecked(z);
    }

    public final void s(@NotNull ArrayList<Product> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2088988800")) {
            iSurgeon.surgeon$dispatch("2088988800", new Object[]{this, arrayList});
            return;
        }
        kotlin.jvm.internal.i.g(arrayList, AHEWrapperView.DATA);
        ArrayList<Product> arrayList2 = this.b;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) throws TypeCastException {
        a aVar = (a) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1041595296")) {
            iSurgeon.surgeon$dispatch("-1041595296", new Object[]{this, aVar, Integer.valueOf(i), list});
            return;
        }
        kotlin.jvm.internal.i.g(aVar, "holder");
        kotlin.jvm.internal.i.g(list, "payloads");
        onBindViewHolder(aVar, i);
    }
}
