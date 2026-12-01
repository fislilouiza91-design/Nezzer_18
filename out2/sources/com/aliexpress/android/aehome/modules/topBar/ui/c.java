package com.aliexpress.android.aehome.modules.topBar.ui;

import android.widget.ImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.l;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements we.h<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;
    public final /* synthetic */ int b;

    public c(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean a(@Nullable ImageView imageView, @Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2003074978")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2003074978", new Object[]{this, imageView, obj})).booleanValue();
        }
        tw.f fVar = tw.f.a;
        String str = this.a;
        int i = this.b;
        o40.f fVar2 = new o40.f(str, i, i);
        fVar2.f = ImageView.ScaleType.FIT_CENTER.ordinal();
        fVar2.g = false;
        l lVar = l.a;
        fVar.e(str, fVar2);
        return false;
    }

    public final boolean b(@Nullable ImageView imageView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1991786604")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1991786604", new Object[]{this, imageView})).booleanValue();
        }
        return false;
    }
}
