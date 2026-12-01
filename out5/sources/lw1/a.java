package lw1;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.v;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.m;
import kotlin.reflect.jvm.internal.impl.name.f;
import org.jetbrains.annotations.NotNull;
import tv1.m0;
import zv1.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nSyntheticJavaPartsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyntheticJavaPartsProvider.kt\norg/jetbrains/kotlin/resolve/jvm/CompositeSyntheticJavaPartsProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,108:1\n1374#2:109\n1460#2,5:110\n1869#2,2:115\n1374#2:117\n1460#2,5:118\n1869#2,2:123\n1869#2,2:125\n1374#2:127\n1460#2,5:128\n1869#2,2:133\n1803#2,3:135\n*S KotlinDebug\n*F\n+ 1 SyntheticJavaPartsProvider.kt\norg/jetbrains/kotlin/resolve/jvm/CompositeSyntheticJavaPartsProvider\n*L\n55#1:109\n55#1:110,5\n64#1:115,2\n68#1:117\n68#1:118,5\n76#1:123,2\n84#1:125,2\n88#1:127\n88#1:128,5\n97#1:133,2\n105#1:135,3\n*E\n"})
public final class a implements e {

    @NotNull
    public final EmptyList b;

    public a(@NotNull EmptyList inner) {
        i.f(inner, "inner");
        this.b = inner;
    }

    @Override // lw1.e
    public final void a(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d thisDescriptor, @NotNull ArrayList arrayList, @NotNull k c) {
        i.f(thisDescriptor, "thisDescriptor");
        i.f(c, "c");
        Iterator<E> it = this.b.iterator();
        while (it.hasNext()) {
            ((e) it.next()).a(thisDescriptor, arrayList, c);
        }
    }

    @Override // lw1.e
    @NotNull
    public final m0 b(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar, @NotNull m0 propertyDescriptor, @NotNull k c) {
        i.f(propertyDescriptor, "propertyDescriptor");
        i.f(c, "c");
        Iterator<E> it = this.b.iterator();
        while (it.hasNext()) {
            propertyDescriptor = ((e) it.next()).b(dVar, propertyDescriptor, c);
        }
        return propertyDescriptor;
    }

    @Override // lw1.e
    public final void c(@NotNull m thisDescriptor, @NotNull f name, @NotNull ArrayList arrayList, @NotNull k c) {
        i.f(thisDescriptor, "thisDescriptor");
        i.f(name, "name");
        i.f(c, "c");
        Iterator<E> it = this.b.iterator();
        while (it.hasNext()) {
            ((e) it.next()).c(thisDescriptor, name, arrayList, c);
        }
    }

    @Override // lw1.e
    public final void d(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d thisDescriptor, @NotNull f name, @NotNull ListBuilder listBuilder, @NotNull k c) {
        i.f(thisDescriptor, "thisDescriptor");
        i.f(name, "name");
        i.f(c, "c");
        Iterator<E> it = this.b.iterator();
        while (it.hasNext()) {
            ((e) it.next()).d(thisDescriptor, name, listBuilder, c);
        }
    }

    @Override // lw1.e
    @NotNull
    public final ArrayList e(@NotNull m thisDescriptor, @NotNull k c) {
        i.f(thisDescriptor, "thisDescriptor");
        i.f(c, "c");
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = this.b.iterator();
        while (it.hasNext()) {
            v.q(arrayList, ((e) it.next()).e(thisDescriptor, c));
        }
        return arrayList;
    }

    @Override // lw1.e
    @NotNull
    public final ArrayList f(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d thisDescriptor, @NotNull k c) {
        i.f(thisDescriptor, "thisDescriptor");
        i.f(c, "c");
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = this.b.iterator();
        while (it.hasNext()) {
            v.q(arrayList, ((e) it.next()).f(thisDescriptor, c));
        }
        return arrayList;
    }

    @Override // lw1.e
    public final void g(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d thisDescriptor, @NotNull f name, @NotNull ArrayList arrayList, @NotNull k c) {
        i.f(thisDescriptor, "thisDescriptor");
        i.f(name, "name");
        i.f(c, "c");
        Iterator<E> it = this.b.iterator();
        while (it.hasNext()) {
            ((e) it.next()).g(thisDescriptor, name, arrayList, c);
        }
    }

    @Override // lw1.e
    @NotNull
    public final ArrayList h(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d thisDescriptor, @NotNull k c) {
        i.f(thisDescriptor, "thisDescriptor");
        i.f(c, "c");
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = this.b.iterator();
        while (it.hasNext()) {
            v.q(arrayList, ((e) it.next()).h(thisDescriptor, c));
        }
        return arrayList;
    }
}
