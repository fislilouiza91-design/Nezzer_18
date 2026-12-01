package wr;

import android.content.SharedPreferences;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nFiFoKvStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FiFoKvStore.kt\ncom/aliexpress/adc/ssr/store/FiFoKvStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,102:1\n1855#2,2:103\n1855#2,2:105\n215#3,2:107\n*S KotlinDebug\n*F\n+ 1 FiFoKvStore.kt\ncom/aliexpress/adc/ssr/store/FiFoKvStore\n*L\n28#1:103,2\n55#1:105,2\n94#1:107,2\n*E\n"})
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final ab0.a a;

    @NotNull
    public final List<String> b;

    @NotNull
    public final HashMap c;

    public a(@NotNull String str) {
        List<String> listJ0;
        ab0.a aVarA = ab0.b.a(com.aidc.immortal.a.a, str);
        this.a = aVarA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-230992059")) {
            listJ0 = (List) iSurgeon.surgeon$dispatch("-230992059", new Object[]{this});
        } else {
            String string = aVarA.getString("KeyQueue", null);
            listJ0 = string != null ? y.j0(w.M(string, new String[]{","}, 0, 6)) : new ArrayList<>();
        }
        this.b = listJ0;
        this.c = new HashMap();
        l.b bVar = new l.b();
        bVar.f("init FiFoKvStore");
        for (String str2 : listJ0) {
            String string2 = this.a.getString(str2, null);
            if (string2 != null) {
                this.c.put(str2, string2);
            }
        }
        bVar.g("readAll key");
        bVar.d();
    }

    @Nullable
    public final synchronized String a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1972964994")) {
            return (String) iSurgeon.surgeon$dispatch("1972964994", new Object[]{this, str});
        }
        i.f(str, "key");
        return (String) this.c.get(str);
    }

    public final synchronized void b(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-287647153")) {
            iSurgeon.surgeon$dispatch("-287647153", new Object[]{this, str, str2});
            return;
        }
        i.f(str, "key");
        i.f(str2, "value");
        this.c.put(str, str2);
        c(str);
        this.b.add(str);
        if (this.b.size() > 100) {
            this.c.remove(this.b.remove(0));
        }
        d();
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1938055519")) {
            iSurgeon.surgeon$dispatch("1938055519", new Object[]{this, str});
            return;
        }
        ArrayList arrayList = new ArrayList();
        List<String> list = this.b;
        for (String str2 : list) {
            if (!i.a(str, str2)) {
                arrayList.add(str2);
            }
        }
        list.clear();
        list.addAll(arrayList);
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-582044049")) {
            iSurgeon.surgeon$dispatch("-582044049", new Object[]{this});
            return;
        }
        SharedPreferences.Editor editorEdit = this.a.c().edit();
        for (Map.Entry entry : this.c.entrySet()) {
            editorEdit.putString((String) entry.getKey(), (String) entry.getValue());
        }
        editorEdit.putString("KeyQueue", y.N(this.b, ",", (String) null, (String) null, (kv1.l) null, 62));
        editorEdit.apply();
    }
}
