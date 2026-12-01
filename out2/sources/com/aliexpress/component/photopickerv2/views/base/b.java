package com.aliexpress.component.photopickerv2.views.base;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.activity.product.ProductListFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean a = false;
    public final RecyclerView b;
    public ProductListFragment c;

    public b(RecyclerView recyclerView) {
        this.b = recyclerView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1319492154")) {
            iSurgeon.surgeon$dispatch("1319492154", new Object[]{this});
        } else {
            recyclerView.addOnScrollListener(new a(this));
        }
    }

    public static void a(b bVar, RecyclerView recyclerView, int i, int i2) {
        bVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1351827918")) {
            iSurgeon.surgeon$dispatch("-1351827918", new Object[]{bVar, recyclerView, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        RecyclerView recyclerView2 = bVar.b;
        LinearLayoutManager layoutManager = recyclerView2.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager ? layoutManager.findLastVisibleItemPosition() : ((GridLayoutManager) layoutManager).findLastVisibleItemPosition()) >= layoutManager.getItemCount() - 5) {
            if ((i2 > 0 || i > 0) && !bVar.a) {
                bVar.a = true;
                ProductListFragment productListFragment = bVar.c;
                if (productListFragment != null) {
                    productListFragment.G2(recyclerView2);
                }
            }
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1869726539")) {
            iSurgeon.surgeon$dispatch("1869726539", new Object[]{this});
        } else {
            this.a = false;
        }
    }

    public final void c(ProductListFragment productListFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2125117161")) {
            iSurgeon.surgeon$dispatch("-2125117161", new Object[]{this, productListFragment});
        } else {
            this.c = productListFragment;
        }
    }
}
