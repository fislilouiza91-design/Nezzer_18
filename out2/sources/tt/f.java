package tt;

import android.graphics.drawable.Drawable;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Drawable b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-736074435")) {
            return (Drawable) iSurgeon.surgeon$dispatch("-736074435", new Object[]{this});
        }
        return null;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "424277693")) {
            return ((Integer) iSurgeon.surgeon$dispatch("424277693", new Object[]{this})).intValue();
        }
        return 0;
    }

    @Nullable
    public final d d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2121700568")) {
            return (d) iSurgeon.surgeon$dispatch("-2121700568", new Object[]{this});
        }
        return null;
    }

    @Nullable
    public final g e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-716457325")) {
            return (g) iSurgeon.surgeon$dispatch("-716457325", new Object[]{this});
        }
        return null;
    }

    public final int f(@NotNull RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "86470669") ? ((Integer) iSurgeon.surgeon$dispatch("86470669", new Object[]{this, recyclerView})).intValue() : recyclerView.getPaddingBottom();
    }

    public final int g(@NotNull RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "788470129") ? ((Integer) iSurgeon.surgeon$dispatch("788470129", new Object[]{this, recyclerView})).intValue() : recyclerView.getPaddingLeft();
    }

    public final int h(@NotNull RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1652183790") ? ((Integer) iSurgeon.surgeon$dispatch("1652183790", new Object[]{this, recyclerView})).intValue() : recyclerView.getPaddingRight();
    }

    public final int i(@NotNull RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1733206165") ? ((Integer) iSurgeon.surgeon$dispatch("1733206165", new Object[]{this, recyclerView})).intValue() : recyclerView.getPaddingTop();
    }

    public final int j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "783481652")) {
            return ((Integer) iSurgeon.surgeon$dispatch("783481652", new Object[]{this})).intValue();
        }
        return 0;
    }

    public final int k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "29839716")) {
            return ((Integer) iSurgeon.surgeon$dispatch("29839716", new Object[]{this})).intValue();
        }
        return 0;
    }

    public final int l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1681874067")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1681874067", new Object[]{this})).intValue();
        }
        return 0;
    }

    public final boolean m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1455195298")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1455195298", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-303290767")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-303290767", new Object[]{this})).booleanValue();
        }
        return false;
    }
}
