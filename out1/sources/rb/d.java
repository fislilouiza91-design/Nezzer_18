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
    public final String f15646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Object f15647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final l<Object, kotlin.l> f15648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Object[] f15649d;

    public d(@NotNull String str, @Nullable Object obj, @Nullable l<Object, kotlin.l> lVar, @NotNull Object... objArr) {
        i.f(str, "eventName");
        this.f15646a = str;
        this.f15647b = obj;
        this.f15648c = lVar;
        this.f15649d = objArr;
    }

    @Nullable
    public final l<Object, kotlin.l> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1464237771") ? (l) iSurgeon.surgeon$dispatch("-1464237771", new Object[]{this}) : this.f15648c;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1613987079") ? (String) iSurgeon.surgeon$dispatch("1613987079", new Object[]{this}) : this.f15646a;
    }

    @Nullable
    public final Object c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2049511762") ? iSurgeon.surgeon$dispatch("-2049511762", new Object[]{this}) : this.f15647b;
    }

    @NotNull
    public final Object[] d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-743297551") ? (Object[]) iSurgeon.surgeon$dispatch("-743297551", new Object[]{this}) : this.f15649d;
    }

    public /* synthetic */ d(String str, Object obj, l lVar, Object[] objArr, int i10) {
        this(str, (i10 & 2) != 0 ? null : obj, (i10 & 4) != 0 ? null : lVar, objArr);
    }
}
