package rz0;

import ag0.i;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.share.service.unit.IShareUnit;
import com.aliexpress.module.share.service.unit.UnitInfo;
import com.aliexpress.module.widget.service.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d extends RecyclerView.Adapter<b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f67767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f67768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f67769c = false;

    public interface a {
        void a();

        void b(int i12, IShareUnit iShareUnit);

        void c(UnitInfo unitInfo);
    }

    public static class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ImageView f67770a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final TextView f67771b;

        public b(View view) {
            super(view);
            this.f67770a = (ImageView) view.findViewById(R.id.iv_app_icon);
            this.f67771b = (TextView) view.findViewById(2131367049);
        }
    }

    public d(List<IShareUnit> list, a aVar) {
        ArrayList arrayList = new ArrayList();
        this.f67767a = arrayList;
        if (list != null && !list.isEmpty()) {
            arrayList.addAll(list);
        }
        this.f67768b = aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2063053571") ? ((Integer) iSurgeon.surgeon$dispatch("-2063053571", new Object[]{this})).intValue() : this.f67767a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @SuppressLint({"RecyclerView"})
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i12) {
        b bVar = (b) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1204739217")) {
            iSurgeon.surgeon$dispatch("1204739217", new Object[]{this, bVar, Integer.valueOf(i12)});
            return;
        }
        ArrayList arrayList = this.f67767a;
        IShareUnit iShareUnit = (IShareUnit) arrayList.get(i12);
        a aVar = this.f67768b;
        if (iShareUnit != null && iShareUnit.getUnitInfo() != null) {
            UnitInfo unitInfo = iShareUnit.getUnitInfo();
            bVar.f67771b.setText(unitInfo.getDisplayName());
            bVar.f67770a.setImageDrawable(unitInfo.getIconDrawable());
            bVar.itemView.setTag(unitInfo.getPkgId());
            if (aVar != null) {
                aVar.c(unitInfo);
            }
        }
        bVar.itemView.setOnClickListener(new c(this, i12, iShareUnit));
        if (this.f67769c && i12 == arrayList.size() - 1 && aVar != null) {
            aVar.a();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "149203717") ? (b) iSurgeon.surgeon$dispatch("149203717", new Object[]{this, viewGroup, Integer.valueOf(i12)}) : new b(i.a(viewGroup, 2131559721, viewGroup, false));
    }

    public final void p(ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "350241963")) {
            iSurgeon.surgeon$dispatch("350241963", new Object[]{this, arrayList});
            return;
        }
        ArrayList arrayList2 = this.f67767a;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        notifyDataSetChanged();
    }

    public final void q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "158556539")) {
            iSurgeon.surgeon$dispatch("158556539", new Object[]{this, Boolean.TRUE});
        } else {
            this.f67769c = true;
        }
    }
}
