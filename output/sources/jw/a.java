package jw;

import android.content.SharedPreferences;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final SharedPreferences f57292a;

    public a(@NotNull SharedPreferences sharedPreferences) {
        this.f57292a = sharedPreferences;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "519866301") ? (String) iSurgeon.surgeon$dispatch("519866301", new Object[]{this}) : this.f57292a.getString("coin_entry_last_animation_date", null);
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "961487436") ? ((Boolean) iSurgeon.surgeon$dispatch("961487436", new Object[]{this})).booleanValue() : ib0.a.c().a("is_home_coin_fatigue_disable", false);
    }

    public final void c(@NotNull String date) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-53019047")) {
            iSurgeon.surgeon$dispatch("-53019047", new Object[]{this, date});
        } else {
            i.f(date, "date");
            this.f57292a.edit().putString("coin_entry_last_animation_date", date).apply();
        }
    }
}
