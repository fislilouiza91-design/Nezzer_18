package com.aliexpress.android.aesearch.category.module.categorynav;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.global.payment.ui.widgets.a1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import hx.m;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends RecyclerView.Adapter<C0039a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final CategoryNavModule$onCreate$adapter$1 a;

    @NotNull
    public List<m> b = EmptyList.INSTANCE;
    public int c;

    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.category.module.categorynav.a$a, reason: collision with other inner class name */
    public final class C0039a extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final iy.a a;

        public C0039a(View view) {
            super(view);
            this.a = new iy.a(view);
        }

        public static void S(a aVar, m mVar, C0039a c0039a, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2051879742")) {
                iSurgeon.surgeon$dispatch("-2051879742", new Object[]{aVar, mVar, c0039a, view});
                return;
            }
            i.f(mVar, "$item");
            i.f(c0039a, "this$1");
            aVar.a.invoke(mVar, Integer.valueOf(c0039a.getBindingAdapterPosition()));
        }

        public final void T(@NotNull m mVar, boolean z) {
            RemoteImageView remoteImageViewB;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-251053506")) {
                iSurgeon.surgeon$dispatch("-251053506", new Object[]{this, mVar, Boolean.valueOf(z)});
                return;
            }
            i.f(mVar, "item");
            String strE = mVar.e();
            iy.a aVar = this.a;
            aVar.q(2131362672, strE);
            boolean z2 = mVar.d().length() > 0;
            aVar.t(2131362671, z2);
            if (z2) {
                aVar.q(2131362671, mVar.d());
            }
            boolean z3 = mVar.b().length() > 0;
            aVar.t(2131362669, z3);
            if (z3 && (remoteImageViewB = aVar.b(2131362669)) != null) {
                remoteImageViewB.load(mVar.b());
            }
            aVar.g(z ? CommonSearchBar.FOREGROUND_LIGHT : "#F5F5F5");
            aVar.s(2131362672, z ? "#E82139" : "#191919");
            aVar.h(z);
            ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new a1(1, a.this, mVar, this));
        }
    }

    public a(@NotNull CategoryNavModule$onCreate$adapter$1 categoryNavModule$onCreate$adapter$1) {
        this.a = categoryNavModule$onCreate$adapter$1;
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1482330104") ? ((Integer) iSurgeon.surgeon$dispatch("1482330104", new Object[]{this})).intValue() : this.b.size();
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C0039a c0039a = (C0039a) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1809373408")) {
            iSurgeon.surgeon$dispatch("1809373408", new Object[]{this, c0039a, Integer.valueOf(i)});
        } else {
            i.f(c0039a, "holder");
            c0039a.T(this.b.get(i), i == this.c);
        }
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-431301994")) {
            return (C0039a) iSurgeon.surgeon$dispatch("-431301994", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        View viewB = c8.a.b(2131559580, viewGroup, viewGroup, "parent", false);
        i.e(viewB, "view");
        return new C0039a(viewB);
    }

    public final void p(int i, @NotNull List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-709495011")) {
            iSurgeon.surgeon$dispatch("-709495011", new Object[]{this, list, Integer.valueOf(i)});
            return;
        }
        i.f(list, "newItems");
        this.b = list;
        this.c = i;
        notifyDataSetChanged();
    }

    public final void q(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "794865052")) {
            iSurgeon.surgeon$dispatch("794865052", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        int i2 = this.c;
        if (i == i2) {
            return;
        }
        this.c = i;
        notifyItemChanged(i2);
        notifyItemChanged(i);
    }
}
