package q01;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class g extends h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final FragmentActivity f66128i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(@NotNull FragmentActivity context) {
        super(context);
        i.f(context, "context");
        this.f66128i = context;
    }

    @Override // q01.h
    @NotNull
    public final Context b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-443883572") ? (Context) iSurgeon.surgeon$dispatch("-443883572", new Object[]{this}) : this.f66128i;
    }

    @Override // q01.h
    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1874626635")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1874626635", new Object[]{this})).intValue();
        }
        return 2131560697;
    }
}
