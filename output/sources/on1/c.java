package on1;

import android.graphics.drawable.ColorDrawable;
import androidx.appcompat.graphics.drawable.DrawableWrapperCompat;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c extends DrawableWrapperCompat {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f64945a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull ColorDrawable colorDrawable, @NotNull String mSource) {
        super(colorDrawable);
        i.f(mSource, "mSource");
        this.f64945a = mSource;
    }

    @NotNull
    public final String getSource() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1506246371") ? (String) iSurgeon.surgeon$dispatch("1506246371", new Object[]{this}) : this.f64945a;
    }
}
