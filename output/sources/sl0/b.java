package sl0;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f68347a = new b();

    public final String a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1001368678") ? (String) iSurgeon.surgeon$dispatch("-1001368678", new Object[]{this, str}) : android.taobao.windvane.embed.a.c("toast_last_showtime_", str);
    }

    public final boolean b(@NotNull Context context, int i12, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2132716526")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2132716526", new Object[]{this, str, Integer.valueOf(i12), context})).booleanValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        long jLongValue = InstrumentAPI.support(iSurgeon2, "-1203696602") ? ((Long) iSurgeon2.surgeon$dispatch("-1203696602", new Object[]{this, str, context})).longValue() : context.getSharedPreferences("cart_cod", 0).getLong(a(str), 0L);
        return jLongValue != 0 && System.currentTimeMillis() - jLongValue < ((long) (i12 * 3600000));
    }

    public final void c(@NotNull Context context, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-127212943")) {
            iSurgeon.surgeon$dispatch("-127212943", new Object[]{this, str, context});
        } else {
            context.getSharedPreferences("cart_cod", 0).edit().putLong(a(str), System.currentTimeMillis()).apply();
        }
    }
}
