package kd1;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.bonus.bean.BonusItemDTO;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import rd1.e;
import rd1.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c extends a<BonusItemDTO> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void onBindViewHolder(@NotNull RecyclerView.ViewHolder viewHolder, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1180199869")) {
            iSurgeon.surgeon$dispatch("1180199869", new Object[]{this, viewHolder, Integer.valueOf(i)});
            return;
        }
        i.f(viewHolder, "holder");
        if (viewHolder instanceof rd1.c) {
            ((rd1.c) viewHolder).U(z().get(i), i, getItemCount(), w());
        } else if (viewHolder instanceof f) {
            ((f) viewHolder).S(y());
        }
    }

    @Override // kd1.a
    public final BonusItemDTO s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1229957252") ? (BonusItemDTO) iSurgeon.surgeon$dispatch("1229957252", new Object[]{this}) : new BonusItemDTO();
    }

    @Override // kd1.a
    @NotNull
    public final RecyclerView.ViewHolder t(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-605276625")) {
            return (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("-605276625", new Object[]{this, viewGroup});
        }
        View viewA = ag0.i.a(viewGroup, 2131560069, viewGroup, false);
        i.e(viewA, AKPopConfig.ATTACH_MODE_VIEW);
        return new e(viewA);
    }

    @Override // kd1.a
    @NotNull
    public final RecyclerView.ViewHolder u(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1002505994")) {
            return (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("1002505994", new Object[]{this, viewGroup});
        }
        View viewA = ag0.i.a(viewGroup, 2131560070, viewGroup, false);
        i.e(viewA, AKPopConfig.ATTACH_MODE_VIEW);
        return new f(viewA);
    }

    @Override // kd1.a
    @NotNull
    public final RecyclerView.ViewHolder v(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-47833989")) {
            return (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("-47833989", new Object[]{this, viewGroup});
        }
        View viewA = ag0.i.a(viewGroup, 2131560071, viewGroup, false);
        i.e(viewA, AKPopConfig.ATTACH_MODE_VIEW);
        return new rd1.c(viewA);
    }
}
