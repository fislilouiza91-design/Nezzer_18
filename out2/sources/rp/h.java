package rp;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nPreloadResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreloadResult.kt\ncom/aliexpress/adc/adapter/inject/preload/PreloadResult\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,35:1\n1864#2,3:36\n1549#2:39\n1620#2,3:40\n*S KotlinDebug\n*F\n+ 1 PreloadResult.kt\ncom/aliexpress/adc/adapter/inject/preload/PreloadResult\n*L\n22#1:36,3\n31#1:39\n31#1:40,3\n*E\n"})
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final List<String> b;

    @NotNull
    public final List<String> c;

    @NotNull
    public final List<String> d;

    public h(@NotNull String str, @NotNull List<String> list, @NotNull List<String> list2, @NotNull List<String> list3) {
        kotlin.jvm.internal.i.f(str, "content");
        kotlin.jvm.internal.i.f(list, "modules");
        kotlin.jvm.internal.i.f(list2, "names");
        kotlin.jvm.internal.i.f(list3, "modulePaths");
        this.a = str;
        this.b = list;
        this.c = list2;
        this.d = list3;
    }

    @NotNull
    public final List<String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1380170463")) {
            return (List) iSurgeon.surgeon$dispatch("1380170463", new Object[]{this});
        }
        ArrayList arrayListZ = y.z(this.d, 21);
        ArrayList arrayList = new ArrayList(s.m(arrayListZ));
        Iterator it = arrayListZ.iterator();
        while (it.hasNext()) {
            arrayList.add(com.aliexpress.adc.utils.h.c(null, (List) it.next()));
        }
        return arrayList;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1822837409") ? (String) iSurgeon.surgeon$dispatch("-1822837409", new Object[]{this}) : this.a;
    }

    @NotNull
    public final Map<String, String> c() {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1936691404")) {
            return (Map) iSurgeon.surgeon$dispatch("1936691404", new Object[]{this});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<String> list = this.c;
        int size = list.size();
        List<String> list2 = this.b;
        if (size == list2.size()) {
            for (Object obj : list2) {
                int i2 = i + 1;
                if (i < 0) {
                    r.l();
                    throw null;
                }
                linkedHashMap.put(list.get(i), (String) obj);
                i = i2;
            }
        }
        return linkedHashMap;
    }

    @NotNull
    public final List<String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1323744684") ? (List) iSurgeon.surgeon$dispatch("-1323744684", new Object[]{this}) : this.b;
    }

    @NotNull
    public final List<String> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1595916651") ? (List) iSurgeon.surgeon$dispatch("-1595916651", new Object[]{this}) : this.c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2118909061")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2118909061", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.i.a(this.a, hVar.a) && kotlin.jvm.internal.i.a(this.b, hVar.b) && kotlin.jvm.internal.i.a(this.c, hVar.c) && kotlin.jvm.internal.i.a(this.d, hVar.d);
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1883547288")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1883547288", new Object[]{this})).booleanValue();
        }
        return this.a.length() > 0 && !this.b.isEmpty();
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "178494012") ? ((Integer) iSurgeon.surgeon$dispatch("178494012", new Object[]{this})).intValue() : this.d.hashCode() + android.taobao.windvane.embed.a.b(android.taobao.windvane.embed.a.b(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1921619640")) {
            return (String) iSurgeon.surgeon$dispatch("-1921619640", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("PreloadResult(content=");
        sb.append(this.a);
        sb.append(", modules=");
        sb.append(this.b);
        sb.append(", names=");
        sb.append(this.c);
        sb.append(", modulePaths=");
        return d20.c.a(sb, this.d, ')');
    }

    public h(String str, List list, List list2, int i) {
        this(str, (List<String>) list, (List<String>) ((i & 4) != 0 ? EmptyList.INSTANCE : list2), (List<String>) EmptyList.INSTANCE);
    }
}
