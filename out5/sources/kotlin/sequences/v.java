package kotlin.sequences;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\n_Sequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,3224:1\n183#1,2:3225\n320#1,7:3227\n1332#1,3:3235\n747#1,4:3238\n712#1,4:3242\n730#1,4:3246\n783#1,4:3250\n1025#1,3:3254\n1028#1,3:3264\n1045#1,3:3267\n1048#1,3:3277\n1332#1,3:3294\n1321#1,2:3297\n1#2:3234\n384#3,7:3257\n384#3,7:3270\n384#3,7:3280\n384#3,7:3287\n*S KotlinDebug\n*F\n+ 1 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n91#1:3225,2\n103#1:3227,7\n462#1:3235,3\n666#1:3238,4\n682#1:3242,4\n697#1:3246,4\n768#1:3250,4\n996#1:3254,3\n996#1:3264,3\n1011#1:3267,3\n1011#1:3277,3\n1114#1:3294,3\n1152#1:3297,2\n996#1:3257,7\n1011#1:3270,7\n1027#1:3280,7\n1047#1:3287,7\n*E\n"})
public class v extends s {
    public static <T> int d(@NotNull i<? extends T> iVar) {
        Iterator<? extends T> it = iVar.iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next();
            i++;
            if (i < 0) {
                kotlin.collections.r.k();
                throw null;
            }
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static <T> i<T> e(@NotNull i<? extends T> iVar, int i) {
        if (i < 0) {
            throw new IllegalArgumentException(androidx.core.os.l.c(i, "Requested element count ", " is less than zero.").toString());
        }
        if (i == 0) {
            return iVar;
        }
        return iVar instanceof c ? ((c) iVar).a(i) : new b(iVar, i);
    }

    @NotNull
    public static e f(@NotNull i iVar, @NotNull kv1.l predicate) {
        kotlin.jvm.internal.i.f(predicate, "predicate");
        return new e(iVar, true, predicate);
    }

    @NotNull
    public static e g(@NotNull i iVar, @NotNull kv1.l predicate) {
        kotlin.jvm.internal.i.f(predicate, "predicate");
        return new e(iVar, false, predicate);
    }

    @Nullable
    public static <T> T h(@NotNull i<? extends T> iVar) {
        kotlin.jvm.internal.i.f(iVar, "<this>");
        Iterator<? extends T> it = iVar.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    @NotNull
    public static f i(@NotNull i iVar, @NotNull kv1.l lVar) {
        return new f(iVar, lVar, SequencesKt___SequencesKt$flatMap$2.INSTANCE);
    }

    @NotNull
    public static x j(@NotNull i iVar, @NotNull kv1.l transform) {
        kotlin.jvm.internal.i.f(transform, "transform");
        return new x(iVar, transform);
    }

    @NotNull
    public static e k(@NotNull i iVar, @NotNull kv1.l transform) {
        kotlin.jvm.internal.i.f(transform, "transform");
        return g(new x(iVar, transform), new t());
    }

    @NotNull
    public static <T> List<T> l(@NotNull i<? extends T> iVar) {
        Iterator<? extends T> it = iVar.iterator();
        if (!it.hasNext()) {
            return EmptyList.INSTANCE;
        }
        T next = it.next();
        if (!it.hasNext()) {
            return kotlin.collections.q.b(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
