package zv1;

import cw1.x;
import cw1.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class m implements o {

    @NotNull
    public final k a;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.j b;
    public final int c;

    @NotNull
    public final LinkedHashMap d;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.h<x, q0> e;

    public m(@NotNull k c, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.j jVar, @NotNull y typeParameterOwner, int i) {
        kotlin.jvm.internal.i.f(c, "c");
        kotlin.jvm.internal.i.f(typeParameterOwner, "typeParameterOwner");
        this.a = c;
        this.b = jVar;
        this.c = i;
        ArrayList typeParameters = typeParameterOwner.getTypeParameters();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = typeParameters.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            linkedHashMap.put(it.next(), Integer.valueOf(i2));
            i2++;
        }
        this.d = linkedHashMap;
        this.e = this.a.a.a.f(new l(this));
    }

    @Override // zv1.o
    @Nullable
    public final z0 a(@NotNull x javaTypeParameter) {
        kotlin.jvm.internal.i.f(javaTypeParameter, "javaTypeParameter");
        q0 q0VarInvoke = this.e.invoke(javaTypeParameter);
        return q0VarInvoke != null ? q0VarInvoke : this.a.b.a(javaTypeParameter);
    }
}
