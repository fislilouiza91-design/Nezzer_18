package kd1;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.bonus.bean.BonusItemDTO;
import com.aliexpress.w.library.page.bonus.bean.LoadSate;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import java.util.ArrayList;
import kotlin.collections.r;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import rd1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends a<BonusItemDTO> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ArrayList d;

    public b(@NotNull Context context) {
        Resources resources = context.getResources();
        ThreadLocal threadLocal = androidx.core.content.res.a.a;
        this.d = r.i(new Drawable[]{androidx.core.content.res.a.a.a(resources, 2131233103, (Resources.Theme) null), new ColorDrawable(-1), androidx.core.content.res.a.a.a(context.getResources(), 2131233065, (Resources.Theme) null), androidx.core.content.res.a.a.a(context.getResources(), 2131233095, (Resources.Theme) null)});
    }

    @NotNull
    public final String E(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "752254003")) {
            return (String) iSurgeon.surgeon$dispatch("752254003", new Object[]{this, Integer.valueOf(i)});
        }
        String timeGroupFlag = z().get(i).getTimeGroupFlag();
        return timeGroupFlag == null ? "" : timeGroupFlag;
    }

    public final boolean F(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1301913125")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1301913125", new Object[]{this, Integer.valueOf(i)})).booleanValue();
        }
        if (i == 0) {
            return true;
        }
        if (i == z().size() - 1 && w() == LoadSate.Loading) {
            return false;
        }
        return !(i == z().size() - 1 && w() == LoadSate.LoadEnd) && i >= 0 && i < z().size() && !i.a(z().get(i - 1).getTimeGroupFlag(), z().get(i).getTimeGroupFlag());
    }

    public final void onBindViewHolder(@NotNull RecyclerView.ViewHolder viewHolder, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "66693698")) {
            iSurgeon.surgeon$dispatch("66693698", new Object[]{this, viewHolder, Integer.valueOf(i)});
            return;
        }
        i.f(viewHolder, "holder");
        if (viewHolder instanceof rd1.a) {
            ((rd1.a) viewHolder).U(z(), i, this.d, w());
        } else if (viewHolder instanceof rd1.d) {
            ((rd1.d) viewHolder).S(y());
        }
    }

    @Override // kd1.a
    public final BonusItemDTO s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1370526007") ? (BonusItemDTO) iSurgeon.surgeon$dispatch("-1370526007", new Object[]{this}) : new BonusItemDTO();
    }

    @Override // kd1.a
    @NotNull
    public final RecyclerView.ViewHolder t(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1716221364")) {
            return (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("1716221364", new Object[]{this, viewGroup});
        }
        View viewA = ag0.i.a(viewGroup, 2131560069, viewGroup, false);
        i.e(viewA, AKPopConfig.ATTACH_MODE_VIEW);
        return new e(viewA);
    }

    @Override // kd1.a
    @NotNull
    public final RecyclerView.ViewHolder u(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-970963313")) {
            return (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("-970963313", new Object[]{this, viewGroup});
        }
        View viewA = ag0.i.a(viewGroup, 2131560068, viewGroup, false);
        i.e(viewA, AKPopConfig.ATTACH_MODE_VIEW);
        return new rd1.d(viewA);
    }

    @Override // kd1.a
    @NotNull
    public final RecyclerView.ViewHolder v(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2021303296")) {
            return (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("-2021303296", new Object[]{this, viewGroup});
        }
        View viewA = ag0.i.a(viewGroup, 2131560067, viewGroup, false);
        i.e(viewA, AKPopConfig.ATTACH_MODE_VIEW);
        return new rd1.a(viewA);
    }
}
