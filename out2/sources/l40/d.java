package l40;

import android.content.Context;
import androidx.lifecycle.v0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ll40/d;", "Landroidx/lifecycle/v0;", "<init>", "()V", "biz-home-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class d extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ArrayList<a.b> N0(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-371698360")) {
            return (ArrayList) iSurgeon.surgeon$dispatch("-371698360", new Object[]{this, context});
        }
        ArrayList<a.b> arrayListC = c.a().c(context, tg0.e.q().g());
        i.e(arrayListC, "getInstance().getWrapper…etInstance().countryCode)");
        return arrayListC;
    }
}
