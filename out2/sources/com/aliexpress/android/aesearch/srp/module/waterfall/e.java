package com.aliexpress.android.aesearch.srp.module.waterfall;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.waterfall.types.LoadMoreState;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements dt.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ItemListModule a;

    public static final class a implements dt.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ ItemListModule a;

        public a(ItemListModule itemListModule) {
            this.a = itemListModule;
        }

        @Override // dt.b
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-389198573")) {
                iSurgeon.surgeon$dispatch("-389198573", new Object[]{this});
                return;
            }
            ItemListModule itemListModule = this.a;
            ItemListModuleViewModel itemListModuleViewModel = itemListModule.d;
            if (itemListModuleViewModel == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            List<wx.a> listB1 = itemListModuleViewModel.b1();
            if (!(listB1 instanceof Collection) || !listB1.isEmpty()) {
                Iterator<T> it = listB1.iterator();
                while (it.hasNext()) {
                    if (((wx.a) it.next()) instanceof dy.b) {
                        return;
                    }
                }
            }
            ItemListModuleViewModel itemListModuleViewModel2 = itemListModule.d;
            if (itemListModuleViewModel2 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            if (!itemListModuleViewModel2.m1()) {
                ItemListModuleViewModel itemListModuleViewModel3 = itemListModule.d;
                if (itemListModuleViewModel3 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                if (itemListModuleViewModel3.a1() == LoadMoreState.IDLE) {
                    itemListModule.q.A(true);
                }
            }
            itemListModule.k(Long.valueOf(System.currentTimeMillis()), "event_waterfall_render_complete");
            ItemListModule.y(itemListModule);
        }
    }

    public e(ItemListModule itemListModule) {
        this.a = itemListModule;
    }

    @Override // dt.c
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1032588281")) {
            iSurgeon.surgeon$dispatch("-1032588281", new Object[]{this});
        } else {
            ItemListModule itemListModule = this.a;
            itemListModule.q.u().f(new a(itemListModule));
        }
    }
}
