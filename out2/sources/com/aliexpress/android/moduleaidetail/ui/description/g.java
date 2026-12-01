package com.aliexpress.android.moduleaidetail.ui.description;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ArrayList a = new ArrayList();

    @Nullable
    public kv1.q<? super ImageView, ? super List<String>, ? super Integer, kotlin.l> b;

    @Nullable
    public kv1.p<? super String, ? super String, kotlin.l> c;

    @Nullable
    public j50.a d;

    @Nullable
    public Integer e;

    public static final class a extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final RemoteImageView a;

        public a(@NotNull View view) {
            super(view);
            RemoteImageView remoteImageViewFindViewById = view.findViewById(2131364294);
            kotlin.jvm.internal.i.e(remoteImageViewFindViewById, "itemView.findViewById(R.id.iv_media_image)");
            this.a = remoteImageViewFindViewById;
        }

        public static void S(a aVar, ArrayList arrayList, j50.a aVar2, kv1.q qVar, View view) {
            int i;
            int i2 = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-597776724")) {
                iSurgeon.surgeon$dispatch("-597776724", new Object[]{aVar, arrayList, aVar2, qVar, view});
                return;
            }
            kotlin.jvm.internal.i.f(aVar, "this$0");
            kotlin.jvm.internal.i.f(arrayList, "$items");
            int adapterPosition = aVar.getAdapterPosition();
            if (adapterPosition == -1 || (i = adapterPosition + 1) > arrayList.size()) {
                return;
            }
            if (aVar2 != null) {
                j50.a.f(aVar2, "BDG_BrandStory_Pic_Click", "BrandStory_pic", null, null, 28);
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((i) obj).b() == 1) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(kotlin.collections.s.m(arrayList2));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(((i) it.next()).a());
            }
            List listSubList = arrayList.subList(0, i);
            if (!(listSubList instanceof Collection) || !listSubList.isEmpty()) {
                Iterator it2 = listSubList.iterator();
                while (it2.hasNext()) {
                    if (((i) it2.next()).b() == 1 && (i2 = i2 + 1) < 0) {
                        kotlin.collections.r.k();
                        throw null;
                    }
                }
            }
            int i3 = i2 - 1;
            if (arrayList3.isEmpty() || i3 < 0 || qVar == null) {
                return;
            }
            qVar.invoke(aVar.a, arrayList3, Integer.valueOf(i3));
        }

        public final void T(@NotNull i iVar, @NotNull final ArrayList arrayList, @Nullable final kv1.q qVar, @Nullable j50.a aVar) {
            final j50.a aVar2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1954815897")) {
                iSurgeon.surgeon$dispatch("1954815897", new Object[]{this, iVar, arrayList, qVar, aVar});
                return;
            }
            kotlin.jvm.internal.i.f(iVar, "item");
            kotlin.jvm.internal.i.f(arrayList, "items");
            this.a.load(iVar.a());
            if (aVar != null) {
                aVar2 = aVar;
                j50.a.b(aVar2, "BDG_BrandStory_Pic_Exposure", "BrandStory_pic", null, null, null, 28);
            } else {
                aVar2 = aVar;
            }
            ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaidetail.ui.description.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    g.a.S(this.a, arrayList, aVar2, qVar, view);
                }
            });
        }
    }

    public static final class b extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final RemoteImageView a;

        public b(@NotNull View view) {
            super(view);
            RemoteImageView remoteImageViewFindViewById = view.findViewById(2131364293);
            kotlin.jvm.internal.i.e(remoteImageViewFindViewById, "itemView.findViewById(R.id.iv_media_cover)");
            this.a = remoteImageViewFindViewById;
        }

        public static void S(j50.a aVar, kv1.p pVar, i iVar, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1743710113")) {
                iSurgeon.surgeon$dispatch("-1743710113", new Object[]{aVar, pVar, iVar, view});
                return;
            }
            kotlin.jvm.internal.i.f(iVar, "$item");
            if (aVar != null) {
                j50.a.f(aVar, "BDG_BrandStory_Video_Click", "BrandStory_video", null, null, 28);
            }
            if (pVar != null) {
                pVar.invoke(iVar.a(), iVar.c());
            }
        }

        public final void T(@NotNull final i iVar, @Nullable j50.a aVar, @Nullable final kv1.p pVar) {
            final j50.a aVar2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2104169975")) {
                iSurgeon.surgeon$dispatch("-2104169975", new Object[]{this, iVar, pVar, aVar});
                return;
            }
            kotlin.jvm.internal.i.f(iVar, "item");
            this.a.load(iVar.a());
            if (aVar != null) {
                aVar2 = aVar;
                j50.a.b(aVar2, "BDG_BrandStory_Video_Exposure", "BrandStory_video", null, null, null, 28);
            } else {
                aVar2 = aVar;
            }
            ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaidetail.ui.description.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    g.b.S(aVar2, pVar, iVar, view);
                }
            });
        }
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1756814905") ? ((Integer) iSurgeon.surgeon$dispatch("-1756814905", new Object[]{this})).intValue() : this.a.size();
    }

    public final int getItemViewType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-387850002") ? ((Integer) iSurgeon.surgeon$dispatch("-387850002", new Object[]{this, Integer.valueOf(i)})).intValue() : ((i) this.a.get(i)).b();
    }

    public final void onBindViewHolder(@NotNull RecyclerView.ViewHolder viewHolder, int i) {
        StaggeredGridLayoutManager.LayoutParams layoutParams;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "422443730")) {
            iSurgeon.surgeon$dispatch("422443730", new Object[]{this, viewHolder, Integer.valueOf(i)});
            return;
        }
        kotlin.jvm.internal.i.f(viewHolder, "holder");
        ArrayList arrayList = this.a;
        i iVar = (i) arrayList.get(i);
        Integer num = this.e;
        if (num != null) {
            int iIntValue = num.intValue();
            ViewGroup.LayoutParams layoutParams2 = viewHolder.itemView.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = iIntValue;
            }
            viewHolder.itemView.requestLayout();
        }
        if (viewHolder instanceof b) {
            ViewGroup.LayoutParams layoutParams3 = viewHolder.itemView.getLayoutParams();
            layoutParams = layoutParams3 instanceof StaggeredGridLayoutManager.LayoutParams ? (StaggeredGridLayoutManager.LayoutParams) layoutParams3 : null;
            if (layoutParams != null) {
                layoutParams.setFullSpan(true);
            }
            ((b) viewHolder).T(iVar, this.d, this.c);
            return;
        }
        if (viewHolder instanceof a) {
            ViewGroup.LayoutParams layoutParams4 = viewHolder.itemView.getLayoutParams();
            layoutParams = layoutParams4 instanceof StaggeredGridLayoutManager.LayoutParams ? (StaggeredGridLayoutManager.LayoutParams) layoutParams4 : null;
            if (layoutParams != null) {
                layoutParams.setFullSpan(false);
            }
            ((a) viewHolder).T(iVar, arrayList, this.b, this.d);
        }
    }

    @NotNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-198479516")) {
            return (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("-198479516", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        kotlin.jvm.internal.i.f(viewGroup, "parent");
        if (i == 0) {
            View viewA = ag0.i.a(viewGroup, 2131558673, viewGroup, false);
            kotlin.jvm.internal.i.e(viewA, "view");
            return new b(viewA);
        }
        View viewA2 = ag0.i.a(viewGroup, 2131558672, viewGroup, false);
        kotlin.jvm.internal.i.e(viewA2, "view");
        return new a(viewA2);
    }

    public final void p(@Nullable j50.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "502925447")) {
            iSurgeon.surgeon$dispatch("502925447", new Object[]{this, aVar});
        } else {
            this.d = aVar;
        }
    }

    public final void q(@Nullable Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "224200872")) {
            iSurgeon.surgeon$dispatch("224200872", new Object[]{this, num});
        } else {
            this.e = num;
        }
    }

    public final void s(@Nullable kv1.q<? super ImageView, ? super List<String>, ? super Integer, kotlin.l> qVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1706492998")) {
            iSurgeon.surgeon$dispatch("1706492998", new Object[]{this, qVar});
        } else {
            this.b = qVar;
        }
    }

    public final void t(@Nullable kv1.p<? super String, ? super String, kotlin.l> pVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1399479047")) {
            iSurgeon.surgeon$dispatch("1399479047", new Object[]{this, pVar});
        } else {
            this.c = pVar;
        }
    }

    public final void u(@NotNull List<i> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1766290984")) {
            iSurgeon.surgeon$dispatch("-1766290984", new Object[]{this, list});
            return;
        }
        ArrayList arrayList = this.a;
        arrayList.clear();
        arrayList.addAll(list);
        notifyDataSetChanged();
    }
}
