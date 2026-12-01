package vu;

import android.content.Context;
import android.content.SharedPreferences;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final e f71750a = new e();

    public final boolean a(int i12, @Nullable Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2121771673")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2121771673", new Object[]{this, Integer.valueOf(i12), context})).booleanValue();
        }
        if (context == null) {
            return true;
        }
        e(context);
        ISurgeon iSurgeon2 = $surgeonFlag;
        return (InstrumentAPI.support(iSurgeon2, "-693442214") ? ((Integer) iSurgeon2.surgeon$dispatch("-693442214", new Object[]{this, context})).intValue() : context.getSharedPreferences("cart_wd_fatigue", 0).getInt("dialog_show_count", 0)) >= i12;
    }

    public final boolean b(@Nullable Context context, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "486754092")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("486754092", new Object[]{this, str, context})).booleanValue();
        }
        if (context == null || str == null || str.length() == 0) {
            return false;
        }
        return i.a(context.getSharedPreferences("cart_wd_fatigue", 0).getString("dialog_last_unique_key", null), str);
    }

    public final void c(@Nullable Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "444186105")) {
            iSurgeon.surgeon$dispatch("444186105", new Object[]{this, context});
        } else {
            if (context == null) {
                return;
            }
            e(context);
            SharedPreferences sharedPreferences = context.getSharedPreferences("cart_wd_fatigue", 0);
            sharedPreferences.edit().putInt("dialog_show_count", sharedPreferences.getInt("dialog_show_count", 0) + 1).apply();
        }
    }

    public final void d(@Nullable Context context, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-311443890")) {
            iSurgeon.surgeon$dispatch("-311443890", new Object[]{this, str, context});
        } else {
            if (context == null || str == null || str.length() == 0) {
                return;
            }
            context.getSharedPreferences("cart_wd_fatigue", 0).edit().putString("dialog_last_unique_key", str).apply();
        }
    }

    public final void e(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "478483805")) {
            iSurgeon.surgeon$dispatch("478483805", new Object[]{this, context});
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
