package com.alibaba.global.payment.ui.viewholder2;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.global.payment.ui.pojo.IconListFieldData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004\u0003\u0004\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentIconListViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewholder2/PaymentIconListViewHolder$d;", "a", "b", "c", "d", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaymentIconListViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<d> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final TextView f11418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final GridView f11419d;

    public static final class a extends BaseAdapter {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Context f11420a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final List<String> f11421b;

        /* JADX INFO: renamed from: com.alibaba.global.payment.ui.viewholder2.PaymentIconListViewHolder$a$a, reason: collision with other inner class name */
        public static final class C0096a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @Nullable
            public ImageView f11422a;

            @Nullable
            public final ImageView a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1778006194") ? (ImageView) iSurgeon.surgeon$dispatch("-1778006194", new Object[]{this}) : this.f11422a;
            }

            public final void b(@Nullable ImageView imageView) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "296014536")) {
                    iSurgeon.surgeon$dispatch("296014536", new Object[]{this, imageView});
                } else {
                    this.f11422a = imageView;
                }
            }
        }

        public a(@NotNull Context context, @Nullable List<String> list) {
            this.f11420a = context;
            this.f11421b = list;
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1709337967")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1709337967", new Object[]{this})).intValue();
            }
            List<String> list = this.f11421b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        @Override // android.widget.Adapter
        @Nullable
        public final Object getItem(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "418864633")) {
                return iSurgeon.surgeon$dispatch("418864633", new Object[]{this, Integer.valueOf(i10)});
            }
            List<String> list = this.f11421b;
            if (list != null) {
                return list.get(i10);
            }
            return null;
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "788900680") ? ((Long) iSurgeon.surgeon$dispatch("788900680", new Object[]{this, Integer.valueOf(i10)})).longValue() : i10;
        }

        @Override // android.widget.Adapter
        @Nullable
        public final View getView(int i10, @Nullable View view, @Nullable ViewGroup viewGroup) {
            String str;
            C0096a c0096a;
            dp0.f fVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1944313848")) {
                return (View) iSurgeon.surgeon$dispatch("-1944313848", new Object[]{this, Integer.valueOf(i10), view, viewGroup});
            }
            List<String> list = this.f11421b;
            if (list == null || (str = list.get(i10)) == null || str.length() <= 0) {
                return null;
            }
            if (view == null) {
                view = LayoutInflater.from(this.f11420a).inflate(2131560362, viewGroup, false);
                c0096a = new C0096a();
                c0096a.b((ImageView) view.findViewById(2131364269));
                view.setTag(c0096a);
            } else {
                Object tag = view.getTag();
                kotlin.jvm.internal.i.d(tag, "null cannot be cast to non-null type com.alibaba.global.payment.ui.viewholder2.PaymentIconListViewHolder.IconAdapter.ViewHolder");
                c0096a = (C0096a) tag;
            }
            String str2 = list.get(i10);
            ImageView imageViewA = c0096a.a();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "182122082")) {
                iSurgeon2.surgeon$dispatch("182122082", new Object[]{this, str2, imageViewA});
                return view;
            }
            if (imageViewA != null && (fVar = yj.a.f17348b) != null) {
                fVar.b(imageViewA, str2);
            }
            return view;
        }
    }

    public static final class b implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2044012691")) {
                return (hk.a) iSurgeon.surgeon$dispatch("-2044012691", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$iconList")) {
                return new d(iDMComponent);
            }
            return null;
        }
    }

    public static final class c extends PaymentBaseComponent<d> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-652559494")) {
                return (PaymentIconListViewHolder) iSurgeon.surgeon$dispatch("-652559494", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            return new PaymentIconListViewHolder(com.alibaba.aliexpress.android.search.widget.j.a(2131560363, viewGroup, viewGroup, "from(parent.context).inf…iewholder, parent, false)", false));
        }
    }

    public static final class d extends hk.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final String f11423c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f11424d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public final List<String> f11425e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull IDMComponent iDMComponent) {
            Object obj;
            super(iDMComponent, "native$iconList");
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            try {
                obj = Result.constructor-impl((IconListFieldData) JSON.parseObject(iDMComponent.getFields().toString(), IconListFieldData.class));
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
            IconListFieldData iconListFieldData = (IconListFieldData) (Result.isFailure-impl(obj) ? null : obj);
            this.f11423c = iconListFieldData != null ? iconListFieldData.title : null;
            this.f11424d = iconListFieldData != null ? iconListFieldData.rowSize : 0;
            this.f11425e = iconListFieldData != null ? iconListFieldData.iconUrlList : null;
        }

        @Nullable
        public final List<String> X0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1766103407") ? (List) iSurgeon.surgeon$dispatch("-1766103407", new Object[]{this}) : this.f11425e;
        }

        public final int Y0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1169100034") ? ((Integer) iSurgeon.surgeon$dispatch("1169100034", new Object[]{this})).intValue() : this.f11424d;
        }

        @Nullable
        public final String getTitle() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "472192782") ? (String) iSurgeon.surgeon$dispatch("472192782", new Object[]{this}) : this.f11423c;
        }
    }

    public PaymentIconListViewHolder(@NotNull View view) {
        super(view, 0);
        View viewFindViewById = view.findViewById(2131368062);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.tv_title)");
        this.f11418c = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131363739);
        kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.id.gv_grid_view)");
        this.f11419d = (GridView) viewFindViewById2;
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(hk.a aVar) {
        d dVar = (d) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1443031136")) {
            iSurgeon.surgeon$dispatch("-1443031136", new Object[]{this, dVar});
            return;
        }
        kotlin.jvm.internal.i.f(dVar, "viewModel");
        boolean zIsEmpty = TextUtils.isEmpty(dVar.getTitle());
        TextView textView = this.f11418c;
        if (zIsEmpty) {
            textView.setVisibility(8);
        } else {
            textView.setText(dVar.getTitle());
            textView.setVisibility(0);
        }
        int iY0 = dVar.Y0() > 0 ? dVar.Y0() : 2;
        GridView gridView = this.f11419d;
        gridView.setNumColumns(iY0);
        Context context = this.itemView.getContext();
        kotlin.jvm.internal.i.e(context, "itemView.context");
        gridView.setAdapter((ListAdapter) new a(context, dVar.X0()));
    }
}
