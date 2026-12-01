package qh0;

import android.content.Context;
import android.content.SharedPreferences;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f66487a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static SharedPreferences f66488b;

    public final void a(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "525436913")) {
            iSurgeon.surgeon$dispatch("525436913", new Object[]{this, context});
        } else {
            f66488b = context.getSharedPreferences("painter_gab_task_sp", 0);
            rh0.a.f67443a.a(f66488b);
        }
    }

    public final void b(@NotNull LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "244436493")) {
            iSurgeon.surgeon$dispatch("244436493", new Object[]{this, linkedHashMap});
        } else {
            rh0.a.f67443a.b(linkedHashMap);
        }
    }
}
