package zk0;

import android.content.Context;
import android.content.SharedPreferences;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final g f75457a = new g();

    public final boolean a(int i12, @Nullable Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "710699936")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("710699936", new Object[]{this, Integer.valueOf(i12), context})).booleanValue();
        }
        if (context == null) {
            return true;
        }
        c(context);
        ISurgeon iSurgeon2 = $surgeonFlag;
        return (InstrumentAPI.support(iSurgeon2, "-1486993101") ? ((Integer) iSurgeon2.surgeon$dispatch("-1486993101", new Object[]{this, context})).intValue() : context.getSharedPreferences("cart_wd_fatigue", 0).getInt("dialog_show_count", 0)) >= i12;
    }

    public final void b(@Nullable Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "537214994")) {
            iSurgeon.surgeon$dispatch("537214994", new Object[]{this, context});
        } else {
            if (context == null) {
                return;
            }
            c(context);
            SharedPreferences sharedPreferences = context.getSharedPreferences("cart_wd_fatigue", 0);
            sharedPreferences.edit().putInt("dialog_show_count", sharedPreferences.getInt("dialog_show_count", 0) + 1).apply();
        }
    }

    public final void c(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1575129482")) {
            iSurgeon.surgeon$dispatch("-1575129482", new Object[]{this, context});
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("cart_wd_fatigue", 0);
        long j12 = sharedPreferences.getLong("dialog_last_reset", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - j12 >= 86400000) {
            sharedPreferences.edit().putLong("dialog_last_reset", jCurrentTimeMillis).putInt("dialog_show_count", 0).apply();
        }
    }
}
