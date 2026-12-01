package com.aliexpress.aepageflash;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.aepageflash.model.PageFlashExtParam;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class a<T extends IDMComponent> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public void a(boolean z12, @Nullable List<? extends T> list, @Nullable PageFlashExtParam pageFlashExtParam) {
        throw null;
    }

    public void b(@Nullable String str, @Nullable PageFlashExtParam pageFlashExtParam) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1376291835")) {
            iSurgeon.surgeon$dispatch("-1376291835", new Object[]{this, str, pageFlashExtParam});
        }
    }

    public void c(boolean z12, @Nullable List<? extends T> list, @Nullable PageFlashExtParam pageFlashExtParam) {
        throw null;
    }
}
