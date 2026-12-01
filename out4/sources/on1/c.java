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

    @NotNull
    public final String a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull ColorDrawable colorDrawable, @NotNull String str) {
        super(colorDrawable);
        i.f(str, "mSource");
        this.a = str;
    }

    @NotNull
    public final String getSource() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1506246371") ? (String) iSurgeon.surgeon$dispatch("1506246371", new Object[]{this}) : this.a;
    }
}
