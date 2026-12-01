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
    public ArrayList a;
    public IPickerPresenter b;
    public ud0.b c;
    public com.aliexpress.component.photopickerv2.activity.multi.b d;

    public class a extends RecyclerView.ViewHolder {
        public PickerFolderItemView a;
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-702844433") ? ((Integer) iSurgeon.surgeon$dispatch("-702844433", new Object[]{this})).intValue() : this.a.size();
    }

    public final long getItemId(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-207926989") ? ((Long) iSurgeon.surgeon$dispatch("-207926989", new Object[]{this, Integer.valueOf(i)})).longValue() : i;
    }

    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        a aVar = (a) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1102145363")) {
            iSurgeon.surgeon$dispatch("-1102145363", new Object[]{this, aVar, Integer.valueOf(i)});
            return;
        }
        ImageSet imageSetP = p(i);
        PickerFolderItemView pickerFolderItemView = aVar.a;
        pickerFolderItemView.displayCoverImage(imageSetP, this.b);
        pickerFolderItemView.loadItem(imageSetP);
        pickerFolderItemView.setOnClickListener(new c(this, i));
    }

    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1676875095")) {
            return (a) iSurgeon.surgeon$dispatch("-1676875095", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        View viewA = ag0.i.a(viewGroup, 2131560474, viewGroup, false);
        a aVar = new a(viewA);
        PickerFolderItemView pickerFolderItemViewB = this.c.d().b(viewA.getContext());
        aVar.a = pickerFolderItemViewB;
        FrameLayout frameLayout = (FrameLayout) ((RecyclerView.ViewHolder) aVar).itemView.findViewById(2131364959);
        int itemHeight = pickerFolderItemViewB.getItemHeight();
        if (itemHeight <= 0) {
            itemHeight = -2;
        }
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, itemHeight));
        frameLayout.removeAllViews();
        frameLayout.addView(pickerFolderItemViewB);
        return aVar;
    }

    public final ImageSet p(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "306607023") ? (ImageSet) iSurgeon.surgeon$dispatch("306607023", new Object[]{this, Integer.valueOf(i)}) : (ImageSet) this.a.get(i);
    }

    public final void q(List<ImageSet> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1656454708")) {
            iSurgeon.surgeon$dispatch("1656454708", new Object[]{this, list});
            return;
        }
        ArrayList arrayList = this.a;
        arrayList.clear();
        arrayList.addAll(list);
        notifyDataSetChanged();
    }

    public final void s(com.aliexpress.component.photopickerv2.activity.multi.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1501695434")) {
            iSurgeon.surgeon$dispatch("-1501695434", new Object[]{this, bVar});
        } else {
            this.d = bVar;
        }
    }
}
