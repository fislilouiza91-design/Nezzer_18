package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class w implements u0 {

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.w b;

    public w(@NotNull kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.w packageFragment) {
        kotlin.jvm.internal.i.f(packageFragment, "packageFragment");
        this.b = packageFragment;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.w wVar = this.b;
        sb.append(wVar);
        sb.append(": ");
        wVar.getClass();
        sb.append(((Map) kotlin.reflect.jvm.internal.impl.storage.m.a(wVar.j, kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.w.n[0])).keySet());
        return sb.toString();
    }
}
