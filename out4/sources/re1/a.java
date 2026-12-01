package re1;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.setting.bean.SettingItemDTO;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends RecyclerView.Adapter<c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ArrayList a = new ArrayList();

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-654345041") ? ((Integer) iSurgeon.surgeon$dispatch("-654345041", new Object[]{this})).intValue() : this.a.size();
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        c cVar = (c) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1486585356")) {
            iSurgeon.surgeon$dispatch("-1486585356", new Object[]{this, cVar, Integer.valueOf(i)});
        } else {
            i.f(cVar, "holder");
            cVar.T((SettingItemDTO) this.a.get(i));
        }
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "842274498")) {
            return (c) iSurgeon.surgeon$dispatch("842274498", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        View viewB = c8.a.b(2131560077, viewGroup, viewGroup, "parent", false);
        i.e(viewB, AKPopConfig.ATTACH_MODE_VIEW);
        return new c(viewB);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void p(@NotNull List<SettingItemDTO> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-621687923")) {
            iSurgeon.surgeon$dispatch("-621687923", new Object[]{this, list});
            return;
        }
        List<SettingItemDTO> list2 = list;
        if (list2.isEmpty()) {
            return;
        }
        ArrayList arrayList = this.a;
        arrayList.clear();
        arrayList.addAll(list2);
        notifyDataSetChanged();
    }
}
