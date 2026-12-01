package c90;

import android.content.Context;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final TextView a(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1338263070") ? (TextView) iSurgeon.surgeon$dispatch("1338263070", new Object[]{context}) : new TextView(context, null, 0, 2131952405);
    }

    @NotNull
    public static final TextView b(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1620633030") ? (TextView) iSurgeon.surgeon$dispatch("-1620633030", new Object[]{context}) : new TextView(context, null, 0, 2131952407);
    }
}
