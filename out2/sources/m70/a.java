package m70;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class a extends RecyclerView.Adapter<b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ArrayList<GalaxySKUPropertyValue> a = new ArrayList<>();

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "4604717") ? ((Integer) iSurgeon.surgeon$dispatch("4604717", new Object[]{this})).intValue() : this.a.size();
    }

    public final int getItemViewType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1644420948")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1644420948", new Object[]{this, Integer.valueOf(i)})).intValue();
        }
        ArrayList<GalaxySKUPropertyValue> arrayList = this.a;
        return (arrayList.size() <= 0 || !arrayList.get(0).useImageType()) ? t() : s();
    }

    @NotNull
    public abstract b p(@NotNull View view);

    @NotNull
    public abstract b q(@NotNull View view);

    public abstract int s();

    public abstract int t();

    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(@NotNull b bVar, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1224569744")) {
            iSurgeon.surgeon$dispatch("1224569744", new Object[]{this, bVar, Integer.valueOf(i)});
            return;
        }
        i.f(bVar, "holder");
        if (i >= 0) {
            ArrayList<GalaxySKUPropertyValue> arrayList = this.a;
            if (i < arrayList.size()) {
                GalaxySKUPropertyValue galaxySKUPropertyValue = arrayList.get(i);
                i.e(galaxySKUPropertyValue, "items[position]");
                bVar.S(galaxySKUPropertyValue);
            }
        }
    }

    @NotNull
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public final b onCreateViewHolder(@NotNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2095983706")) {
            return (b) iSurgeon.surgeon$dispatch("-2095983706", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        i.f(viewGroup, "parent");
        if (i == t()) {
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(t(), viewGroup, false);
            i.e(viewInflate, "view");
            return q(viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(s(), viewGroup, false);
        i.e(viewInflate2, "view");
        return p(viewInflate2);
    }

    public final void w(@NotNull List<GalaxySKUPropertyValue> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1153258929")) {
            iSurgeon.surgeon$dispatch("-1153258929", new Object[]{this, list});
            return;
        }
        i.f(list, "skuPropertyData");
        ArrayList<GalaxySKUPropertyValue> arrayList = this.a;
        arrayList.clear();
        arrayList.addAll(list);
    }
}
