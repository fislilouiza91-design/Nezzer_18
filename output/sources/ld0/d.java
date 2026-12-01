package ld0;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.bean.ImageSet;
import com.aliexpress.component.photopickerv2.presenter.IPickerPresenter;
import com.aliexpress.component.photopickerv2.views.base.PickerFolderItemView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d extends RecyclerView.Adapter<a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f60669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IPickerPresenter f60670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ud0.b f60671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.aliexpress.component.photopickerv2.activity.multi.b f60672d;

    public class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public PickerFolderItemView f60673a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-702844433") ? ((Integer) iSurgeon.surgeon$dispatch("-702844433", new Object[]{this})).intValue() : this.f60669a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-207926989") ? ((Long) iSurgeon.surgeon$dispatch("-207926989", new Object[]{this, Integer.valueOf(i12)})).longValue() : i12;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i12) {
        a aVar = (a) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1102145363")) {
            iSurgeon.surgeon$dispatch("-1102145363", new Object[]{this, aVar, Integer.valueOf(i12)});
            return;
        }
        ImageSet imageSetP = p(i12);
        PickerFolderItemView pickerFolderItemView = aVar.f60673a;
        pickerFolderItemView.displayCoverImage(imageSetP, this.f60670b);
        pickerFolderItemView.loadItem(imageSetP);
        pickerFolderItemView.setOnClickListener(new c(this, i12));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1676875095")) {
            return (a) iSurgeon.surgeon$dispatch("-1676875095", new Object[]{this, viewGroup, Integer.valueOf(i12)});
        }
        View viewA = ag0.i.a(viewGroup, 2131560474, viewGroup, false);
        a aVar = new a(viewA);
        PickerFolderItemView pickerFolderItemViewB = this.f60671c.d().b(viewA.getContext());
        aVar.f60673a = pickerFolderItemViewB;
        FrameLayout frameLayout = (FrameLayout) aVar.itemView.findViewById(2131364959);
        int itemHeight = pickerFolderItemViewB.getItemHeight();
        if (itemHeight <= 0) {
            itemHeight = -2;
        }
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, itemHeight));
        frameLayout.removeAllViews();
        frameLayout.addView(pickerFolderItemViewB);
        return aVar;
    }

    public final ImageSet p(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "306607023") ? (ImageSet) iSurgeon.surgeon$dispatch("306607023", new Object[]{this, Integer.valueOf(i12)}) : (ImageSet) this.f60669a.get(i12);
    }

    public final void q(List<ImageSet> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1656454708")) {
            iSurgeon.surgeon$dispatch("1656454708", new Object[]{this, list});
            return;
        }
        ArrayList arrayList = this.f60669a;
        arrayList.clear();
        arrayList.addAll(list);
        notifyDataSetChanged();
    }

    public final void s(com.aliexpress.component.photopickerv2.activity.multi.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1501695434")) {
            iSurgeon.surgeon$dispatch("-1501695434", new Object[]{this, bVar});
        } else {
            this.f60672d = bVar;
        }
    }
}
