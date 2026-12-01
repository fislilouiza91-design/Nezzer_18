package com.aliexpress.anc.adapter.multitype;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final Class<? extends T> a;

    @NotNull
    public final c<T, ?> b;

    @NotNull
    public final b c;

    @NotNull
    public final String d;
    public final int e;

    public f(@Nullable Class cls, @NotNull c cVar, @NotNull b bVar, @NotNull String str, int i) {
        i.f(cVar, "delegate");
        i.f(str, "viewTypeId");
        this.a = cls;
        this.b = cVar;
        this.c = bVar;
        this.d = str;
        this.e = i;
    }

    @Nullable
    public final Class<? extends T> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2032638188") ? (Class) iSurgeon.surgeon$dispatch("-2032638188", new Object[]{this}) : this.a;
    }

    @NotNull
    public final c<T, ?> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1585537718") ? (c) iSurgeon.surgeon$dispatch("1585537718", new Object[]{this}) : this.b;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2098905944") ? ((Integer) iSurgeon.surgeon$dispatch("2098905944", new Object[]{this})).intValue() : this.e;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-95160177") ? (String) iSurgeon.surgeon$dispatch("-95160177", new Object[]{this}) : this.d;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1392573814")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1392573814", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof f) {
                f fVar = (f) obj;
                if (i.a(this.a, fVar.a) && i.a(this.b, fVar.b) && i.a(this.c, fVar.c) && i.a(this.d, fVar.d) && this.e == fVar.e) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2137344577")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2137344577", new Object[]{this})).intValue();
        }
        Class<? extends T> cls = this.a;
        return d1.a((this.c.hashCode() + ((this.b.hashCode() + ((cls != null ? cls.hashCode() : 0) * 31)) * 31)) * 31, 31, this.d) + this.e;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "891560931")) {
            return (String) iSurgeon.surgeon$dispatch("891560931", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("Type(clazz=");
        sb.append(this.a);
        sb.append(", delegate=");
        sb.append(this.b);
        sb.append(", linker=");
        sb.append(this.c);
        sb.append(", viewTypeId=");
        sb.append(this.d);
        sb.append(", subType=");
        return android.taobao.windvane.webview.c.a(sb, this.e, ')');
    }

    public /* synthetic */ f(Class cls, c cVar, b bVar, String str, int i, int i2) {
        this(cls, cVar, bVar, (i & 8) != 0 ? InitSecurityBridge.BLANK_STRING : str, -1);
    }
}
