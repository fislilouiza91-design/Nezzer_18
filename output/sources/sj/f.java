package sj;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import dp0.k;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @JvmField
    @Nullable
    public static Context f68316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @JvmField
    @Nullable
    public static String f68317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @JvmField
    @Nullable
    public static String f68318d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final f f68315a = new f();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final LinkedHashMap f68319e = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static a f68320f = new a();

    @NotNull
    public final a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "552701932") ? (a) iSurgeon.surgeon$dispatch("552701932", new Object[]{this}) : f68320f;
    }

    @NotNull
    public final Map<String, Object> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "228349368") ? (Map) iSurgeon.surgeon$dispatch("228349368", new Object[]{this}) : f68319e;
    }

    public final void c(@NotNull k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1146443876")) {
            iSurgeon.surgeon$dispatch("-1146443876", new Object[]{this, kVar});
        } else {
            f68320f = kVar;
        }
    }
}
