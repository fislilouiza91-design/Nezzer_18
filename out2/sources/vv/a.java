package vv;

import android.taobao.windvane.extra.uc.m;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements com.aliexpress.android.aehome.modules.base.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Map<String, Object> a;

    public a(@NotNull Map<String, ? extends Object> map) {
        i.f(map, "atmosphereFields");
        this.a = map;
    }

    @NotNull
    public final Map<String, Object> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1935252813") ? (Map) iSurgeon.surgeon$dispatch("-1935252813", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-937095972")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-937095972", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && i.a(this.a, ((a) obj).a);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2017576813") ? ((Integer) iSurgeon.surgeon$dispatch("-2017576813", new Object[]{this})).intValue() : this.a.hashCode();
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2126472145") ? (String) iSurgeon.surgeon$dispatch("2126472145", new Object[]{this}) : m.b(new StringBuilder("AppBarData(atmosphereFields="), this.a, ')');
    }
}
