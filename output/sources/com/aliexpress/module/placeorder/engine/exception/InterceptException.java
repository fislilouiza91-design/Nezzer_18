package com.aliexpress.module.placeorder.engine.exception;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0016\u0018\u00002\u00060\u0001j\u0002`\u0002B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006¢\u0006\u0002\u0010\bR!\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/aliexpress/module/placeorder/engine/exception/InterceptException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "from", "", "map", "", "", "(Ljava/lang/String;Ljava/util/Map;)V", "getMap", "()Ljava/util/Map;", "engine_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class InterceptException extends Exception {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private final Map<String, Object> map;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InterceptException(@NotNull String from, @Nullable Map<String, ? extends Object> map) {
        super(from);
        i.f(from, "from");
        this.map = map;
    }

    @Nullable
    public final Map<String, Object> getMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-826475697") ? (Map) iSurgeon.surgeon$dispatch("-826475697", new Object[]{this}) : this.map;
    }

    public /* synthetic */ InterceptException(String str, Map map, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i12 & 2) != 0 ? null : map);
    }
}
