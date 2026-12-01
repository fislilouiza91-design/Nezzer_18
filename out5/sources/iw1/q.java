package iw1;

import android.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\noverridingUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 overridingUtils.kt\norg/jetbrains/kotlin/resolve/OverridingUtilsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,84:1\n1634#2,3:85\n855#2,2:88\n*S KotlinDebug\n*F\n+ 1 overridingUtils.kt\norg/jetbrains/kotlin/resolve/OverridingUtilsKt\n*L\n40#1:85,3\n72#1:88,2\n*E\n"})
public final class q {
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <H> Collection<H> a(@NotNull Collection<? extends H> collection, @NotNull kv1.l<? super H, ? extends kotlin.reflect.jvm.internal.impl.descriptors.a> lVar) {
        kotlin.jvm.internal.i.f(collection, "<this>");
        if (collection.size() <= 1) {
            return collection;
        }
        LinkedList linkedList = new LinkedList(collection);
        xw1.g gVar = new xw1.g();
        while (!linkedList.isEmpty()) {
            Object objG = y.G(linkedList);
            xw1.g gVar2 = new xw1.g();
            ArrayList<R.bool> arrayListG = OverridingUtil.g(objG, linkedList, lVar, new aw1.g(gVar2));
            if (arrayListG.size() == 1 && gVar2.isEmpty()) {
                Object objY = y.Y(arrayListG);
                kotlin.jvm.internal.i.e(objY, "single(...)");
                gVar.add(objY);
            } else {
                R.color colorVar = (Object) OverridingUtil.s(arrayListG, lVar);
                kotlin.reflect.jvm.internal.impl.descriptors.a aVarInvoke = lVar.invoke(colorVar);
                for (R.bool boolVar : arrayListG) {
                    kotlin.jvm.internal.i.c(boolVar);
                    if (!OverridingUtil.k(aVarInvoke, lVar.invoke(boolVar))) {
                        gVar2.add(boolVar);
                    }
                }
                if (!gVar2.isEmpty()) {
                    gVar.addAll(gVar2);
                }
                gVar.add(colorVar);
            }
        }
        return gVar;
    }
}
