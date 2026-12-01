package com.aliexpress.android.placeorder.ui.floors.errorproducts;

import android.os.SystemClock;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.placeorder.types.productitem.Product;
import com.aliexpress.android.placeorder.ui.floors.errorproducts.ErrorProductsHolder;
import dt.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import m80.b;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/floors/errorproducts/ErrorProductsHolder;", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Lm80/b;", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ErrorProductsHolder extends ANCHolder<b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final TextView a;

    @NotNull
    public final TextView b;

    @NotNull
    public final List<RemoteImageView> c;
    public long d;
    public boolean e;

    public ErrorProductsHolder(@NotNull View view) {
        super(view);
        View viewFindViewById = view.findViewById(2131367351);
        i.e(viewFindViewById, "itemView.findViewById(R.….tv_error_products_title)");
        this.a = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131367350);
        i.e(viewFindViewById2, "itemView.findViewById(R.…_error_products_subtitle)");
        this.b = (TextView) viewFindViewById2;
        RemoteImageView remoteImageViewFindViewById = view.findViewById(2131364212);
        i.e(remoteImageViewFindViewById, "itemView.findViewById(R.id.iv_error_product_0)");
        RemoteImageView remoteImageViewFindViewById2 = view.findViewById(2131364213);
        i.e(remoteImageViewFindViewById2, "itemView.findViewById(R.id.iv_error_product_1)");
        RemoteImageView remoteImageViewFindViewById3 = view.findViewById(2131364214);
        i.e(remoteImageViewFindViewById3, "itemView.findViewById(R.id.iv_error_product_2)");
        this.c = r.g(new RemoteImageView[]{remoteImageViewFindViewById, remoteImageViewFindViewById2, remoteImageViewFindViewById3});
    }

    public static void S(ErrorProductsHolder errorProductsHolder, b bVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-897949862")) {
            iSurgeon.surgeon$dispatch("-897949862", new Object[]{errorProductsHolder, bVar, view});
            return;
        }
        i.f(bVar, "$vm");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - errorProductsHolder.d < 500) {
            return;
        }
        errorProductsHolder.d = jElapsedRealtime;
        bVar.c1();
    }

    @Override // com.aliexpress.anc.core.container.vh.ANCHolder
    public final void onBind(a aVar) {
        final b bVar = (b) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2087924274")) {
            iSurgeon.surgeon$dispatch("-2087924274", new Object[]{this, bVar});
            return;
        }
        if (bVar == null) {
            return;
        }
        this.a.setText(bVar.getTitle());
        String strB1 = bVar.b1();
        TextView textView = this.b;
        if (strB1 == null || strB1.length() == 0) {
            textView.setVisibility(8);
        } else {
            textView.setText(bVar.b1());
            textView.setVisibility(0);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-693628618")) {
            iSurgeon2.surgeon$dispatch("-693628618", new Object[]{this, bVar});
        } else {
            int i = 0;
            for (Object obj : this.c) {
                int i2 = i + 1;
                if (i < 0) {
                    r.l();
                    throw null;
                }
                RemoteImageView remoteImageView = (RemoteImageView) obj;
                Product product = (Product) y.J(i, bVar.a1());
                String str = product != null ? product.img : null;
                if (str == null || str.length() == 0) {
                    remoteImageView.setVisibility(8);
                } else {
                    remoteImageView.setVisibility(0);
                    remoteImageView.load(str);
                }
                i = i2;
            }
        }
        ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: m80.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ErrorProductsHolder.S(this.a, bVar, view);
            }
        });
        if (this.e) {
            return;
        }
        bVar.d1();
        this.e = true;
    }
}
