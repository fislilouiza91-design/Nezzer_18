package com.alibaba.aliexpresshd.home.manager;

import android.widget.ImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g implements we.h<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // we.h
    public final boolean a(@Nullable ImageView imageView, @Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-378794597")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-378794597", new Object[]{this, imageView, obj})).booleanValue();
        }
        nf1.c cVar = obj instanceof nf1.c ? (nf1.c) obj : null;
        if (cVar != null) {
            cVar.setLoopCount(1);
        }
        return false;
    }

    @Override // we.h
    public final boolean b(@Nullable ImageView imageView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2037561585")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2037561585", new Object[]{this, imageView})).booleanValue();
        }
        return false;
    }
}
