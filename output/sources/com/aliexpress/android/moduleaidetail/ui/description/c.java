package com.aliexpress.android.moduleaidetail.ui.description;

import android.widget.ImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements we.h<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b.a f21303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f21304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f21305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f21306d;

    public c(b.a aVar, String str, b bVar, int i12) {
        this.f21303a = aVar;
        this.f21304b = str;
        this.f21305c = bVar;
        this.f21306d = i12;
    }

    @Override // we.h
    public final boolean a(@Nullable ImageView imageView, @Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1585816411")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1585816411", new Object[]{this, imageView, obj})).booleanValue();
        }
        b.a aVar = this.f21303a;
        String str = this.f21304b;
        if (aVar.V(str)) {
            aVar.S().setVisibility(0);
            this.f21305c.s(aVar.U(), this.f21306d);
            aVar.X(str);
        }
        return false;
    }

    @Override // we.h
    public final boolean b(@Nullable ImageView imageView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "89155013")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("89155013", new Object[]{this, imageView})).booleanValue();
        }
        String str = this.f21304b;
        b.a aVar = this.f21303a;
        if (aVar.V(str)) {
            aVar.S().setVisibility(8);
            this.f21305c.s(aVar.U(), 0);
            aVar.X(null);
        }
        return false;
    }
}
