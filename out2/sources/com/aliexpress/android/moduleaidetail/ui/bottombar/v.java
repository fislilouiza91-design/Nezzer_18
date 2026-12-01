package com.aliexpress.android.moduleaidetail.ui.bottombar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.types.bottombar.ButtonType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class v {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final v a = new v();

    @Nullable
    public final MessageAnchor a(@NotNull z50.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1484244934")) {
            return (MessageAnchor) iSurgeon.surgeon$dispatch("-1484244934", new Object[]{this, dVar});
        }
        ButtonType buttonTypeI = dVar.h().i();
        ButtonType buttonType = ButtonType.Message;
        if (buttonTypeI == buttonType) {
            return MessageAnchor.First;
        }
        if (dVar.o().i() == buttonType) {
            return MessageAnchor.Second;
        }
        if (dVar.r().i() == buttonType) {
            return MessageAnchor.Third;
        }
        return null;
    }
}
