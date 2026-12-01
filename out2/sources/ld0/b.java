package ld0;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.bean.ImageItem;
import com.aliexpress.component.photopickerv2.presenter.IPickerPresenter;
import com.aliexpress.component.photopickerv2.widget.ShowTypeImageView;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends RecyclerView.Adapter<a> implements sd0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public ArrayList<ImageItem> a;
    public Context b;
    public IPickerPresenter c;
    public ImageItem d;

    public static class a extends RecyclerView.ViewHolder {
        public ShowTypeImageView a;
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-732930398") ? ((Integer) iSurgeon.surgeon$dispatch("-732930398", new Object[]{this})).intValue() : this.a.size();
    }

    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        a aVar = (a) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "94671699")) {
            iSurgeon.surgeon$dispatch("94671699", new Object[]{this, aVar, Integer.valueOf(i)});
            return;
        }
        ImageItem imageItem = this.a.get(i);
        ImageItem imageItem2 = this.d;
        aVar.a.setSelect(imageItem2 != null && imageItem2.equals(imageItem), id0.a.b());
        ShowTypeImageView showTypeImageView = aVar.a;
        showTypeImageView.setTypeFromImage(imageItem);
        showTypeImageView.setOnClickListener(new ld0.a(this, imageItem));
        this.c.displayImage(showTypeImageView, imageItem, 0, true);
    }

    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1741140925")) {
            return (a) iSurgeon.surgeon$dispatch("-1741140925", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        this.b = viewGroup.getContext();
        ShowTypeImageView showTypeImageView = new ShowTypeImageView(this.b);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(p(60.0f), p(60.0f));
        marginLayoutParams.leftMargin = p(8.0f);
        marginLayoutParams.rightMargin = p(8.0f);
        marginLayoutParams.topMargin = p(15.0f);
        marginLayoutParams.bottomMargin = p(15.0f);
        showTypeImageView.setLayoutParams(marginLayoutParams);
        showTypeImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        a aVar = new a(showTypeImageView);
        aVar.a = showTypeImageView;
        return aVar;
    }

    public final int p(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1790874262")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1790874262", new Object[]{this, Float.valueOf(f)})).intValue();
        }
        Context context = this.b;
        if (context == null) {
            return 0;
        }
        return (int) (((double) (f * context.getResources().getDisplayMetrics().density)) + 0.5d);
    }

    public final boolean q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1293354128")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1293354128", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void s(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "128170694")) {
            iSurgeon.surgeon$dispatch("128170694", new Object[]{this, Integer.valueOf(i)});
        }
    }

    public final boolean t(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1558705142")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1558705142", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)})).booleanValue();
        }
        ArrayList<ImageItem> arrayList = this.a;
        if (arrayList != null) {
            try {
                if (i < arrayList.size() && i2 < arrayList.size()) {
                    Collections.swap(arrayList, i, i2);
                    notifyItemMoved(i, i2);
                    return true;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return true;
    }

    public final void u(ImageItem imageItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1904336303")) {
            iSurgeon.surgeon$dispatch("-1904336303", new Object[]{this, imageItem});
        } else {
            this.d = imageItem;
            notifyDataSetChanged();
        }
    }

    public final void v(ArrayList<ImageItem> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1172726108")) {
            iSurgeon.surgeon$dispatch("1172726108", new Object[]{this, arrayList});
            return;
        }
        ArrayList<ImageItem> arrayList2 = this.a;
        arrayList2.clear();
        for (ImageItem imageItem : arrayList) {
            if (imageItem.isLocal) {
                arrayList2.add(imageItem);
            }
        }
        notifyDataSetChanged();
    }
}
