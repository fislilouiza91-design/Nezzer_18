package rb;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f67150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Object f67151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final l<Object, kotlin.l> f67152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Object[] f67153d;

    public d(@NotNull String eventName, @Nullable Object obj, @Nullable l<Object, kotlin.l> lVar, @NotNull Object... objArr) {
        i.f(eventName, "eventName");
        this.f67150a = eventName;
        this.f67151b = obj;
        this.f67152c = lVar;
        this.f67153d = objArr;
    }

    @Nullable
    public final l<Object, kotlin.l> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1464237771") ? (l) iSurgeon.surgeon$dispatch("-1464237771", new Object[]{this}) : this.f67152c;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1613987079") ? (String) iSurgeon.surgeon$dispatch("1613987079", new Object[]{this}) : this.f67150a;
    }

    @Nullable
    public final Object c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2049511762") ? iSurgeon.surgeon$dispatch("-2049511762", new Object[]{this}) : this.f67151b;
    }

    @NotNull
    public final Object[] d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-743297551") ? (Object[]) iSurgeon.surgeon$dispatch("-743297551", new Object[]{this}) : this.f67153d;
    }

    public /* synthetic */ d(String str, Object obj, l lVar, Object[] objArr, int i12) {
        this(str, (i12 & 2) != 0 ? null : obj, (i12 & 4) != 0 ? null : lVar, objArr);
    }
}
