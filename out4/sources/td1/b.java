package td1;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import hd1.j0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends RecyclerView.ViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final j0 a;

    public b(@NotNull View view) {
        super(view);
        j0 j0VarA = j0.a(view);
        i.e(j0VarA, "bind(item)");
        this.a = j0VarA;
    }

    @NotNull
    public final j0 S() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1311197903") ? (j0) iSurgeon.surgeon$dispatch("-1311197903", new Object[]{this}) : this.a;
    }
}
