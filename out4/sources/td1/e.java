package td1;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import hd1.k0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e extends RecyclerView.ViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final k0 a;

    public e(@NotNull View view) {
        super(view);
        k0 k0VarA = k0.a(view);
        i.e(k0VarA, "bind(item)");
        this.a = k0VarA;
    }

    @NotNull
    public final k0 S() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-376970449") ? (k0) iSurgeon.surgeon$dispatch("-376970449", new Object[]{this}) : this.a;
    }
}
