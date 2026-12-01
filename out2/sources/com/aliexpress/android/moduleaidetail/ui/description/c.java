package com.aliexpress.android.moduleaidetail.ui.description;

import android.widget.ImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements we.h<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ b.a a;
    public final /* synthetic */ String b;
    public final /* synthetic */ b c;
    public final /* synthetic */ int d;

    public c(b.a aVar, String str, b bVar, int i) {
        this.a = aVar;
        this.b = str;
        this.c = bVar;
        this.d = i;
    }

    public final boolean a(@Nullable ImageView imageView, @Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1585816411")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1585816411", new Object[]{this, imageView, obj})).booleanValue();
        }
        b.a aVar = this.a;
        String str = this.b;
        if (aVar.V(str)) {
            aVar.S().setVisibility(0);
            this.c.s(aVar.U(), this.d);
            aVar.X(str);
        }
        return false;
    }

    public final boolean b(@Nullable ImageView imageView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "89155013")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("89155013", new Object[]{this, imageView})).booleanValue();
        }
        String str = this.b;
        b.a aVar = this.a;
        if (aVar.V(str)) {
            aVar.S().setVisibility(8);
            this.c.s(aVar.U(), 0);
            aVar.X(null);
        }
        return false;
    }
}
