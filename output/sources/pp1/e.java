package pp1;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.AEViewHolderHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class e<T> extends RecyclerView.ViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public T f65943a;

    public e(@NonNull ViewGroup viewGroup, @LayoutRes int i12) {
        super(ag0.i.a(viewGroup, i12, viewGroup, false));
    }

    public void J() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1572964844")) {
            iSurgeon.surgeon$dispatch("1572964844", new Object[]{this});
        }
    }

    public final void S(@NonNull RecyclerView.Adapter<?> adapter, @Nullable T t7, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1988676998")) {
            iSurgeon.surgeon$dispatch("-1988676998", new Object[]{this, adapter, t7, Integer.valueOf(i12)});
        } else {
            W(adapter, t7, i12);
            this.f65943a = t7;
        }
    }

    public final void T(@NonNull RecyclerView.Adapter<?> adapter, @Nullable T t7, int i12, @NonNull List<Object> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "79006571")) {
            iSurgeon.surgeon$dispatch("79006571", new Object[]{this, adapter, t7, Integer.valueOf(i12), list});
        } else {
            X(adapter, t7, i12, list);
            this.f65943a = t7;
        }
    }

    public final <V extends View> V U(@IdRes int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-936897543") ? (V) iSurgeon.surgeon$dispatch("-936897543", new Object[]{this, Integer.valueOf(i12)}) : (V) this.itemView.findViewById(i12);
    }

    @Nullable
    public final RecyclerView.Adapter<?> V() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-154141000") ? (RecyclerView.Adapter) iSurgeon.surgeon$dispatch("-154141000", new Object[]{this}) : AEViewHolderHelper.getOwnerAdapter(this);
    }

    public abstract void W(@NonNull RecyclerView.Adapter<?> adapter, @Nullable T t7, int i12);

    public void X(@NonNull RecyclerView.Adapter<?> adapter, @Nullable T t7, int i12, @NonNull List<Object> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1834881036")) {
            iSurgeon.surgeon$dispatch("1834881036", new Object[]{this, adapter, t7, Integer.valueOf(i12), list});
        } else {
            W(adapter, t7, i12);
        }
    }

    public final boolean Y() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1014742641")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1014742641", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public void Z() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-553655129")) {
            iSurgeon.surgeon$dispatch("-553655129", new Object[]{this});
        }
    }

    public void z() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1530375927")) {
            iSurgeon.surgeon$dispatch("-1530375927", new Object[]{this});
        }
    }
}
