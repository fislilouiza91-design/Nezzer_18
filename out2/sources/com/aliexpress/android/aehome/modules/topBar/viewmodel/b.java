package com.aliexpress.android.aehome.modules.topBar.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.topBar.usecase.TopBarUseCase;
import jw.e;
import kw.c;
import kw.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static volatile TopBarViewModel b;

    @NotNull
    public static final b a = new b();

    @NotNull
    public static final Object c = new Object();

    @NotNull
    public final TopBarViewModel a(@NotNull c cVar, @NotNull d dVar, @NotNull jw.c cVar2, @NotNull jw.b bVar, @NotNull jw.a aVar, @NotNull e eVar) {
        TopBarViewModel topBarViewModel;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1315331722")) {
            return (TopBarViewModel) iSurgeon.surgeon$dispatch("-1315331722", new Object[]{this, cVar, dVar, cVar2, bVar, aVar, eVar});
        }
        TopBarViewModel topBarViewModel2 = b;
        if (topBarViewModel2 != null) {
            return topBarViewModel2;
        }
        synchronized (c) {
            topBarViewModel = b;
            if (topBarViewModel == null) {
                topBarViewModel = new TopBarViewModel(new TopBarUseCase(cVar, dVar, cVar2, bVar, aVar, eVar));
                b = topBarViewModel;
            }
        }
        return topBarViewModel;
    }
}
