package y10;

import com.alibaba.global.payment.cards.d;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.i0;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import w10.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final b a = new b();

    @Nullable
    public ArrayList b;
    public boolean c;

    /* JADX WARN: Code duplicated, block: B:11:0x0044  */
    @NotNull
    public final Map<String, String> a(@NotNull String str, @NotNull Set<String> set) {
        String strN;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1782620558")) {
            return (Map) iSurgeon.surgeon$dispatch("1782620558", new Object[]{this, str, set});
        }
        i.f(set, "clickedProductIds");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1788111188")) {
            strN = (String) iSurgeon2.surgeon$dispatch("-1788111188", new Object[]{this, str, set});
        } else if (str.length() == 0) {
            strN = null;
        } else {
            List<x10.a> listC = c(str);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listC) {
                if (i.a(((x10.a) obj).b(), str)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(s.m(arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((x10.a) it.next()).a());
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : arrayList2) {
                if (!set.contains((String) obj2)) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = !arrayList3.isEmpty() ? arrayList3 : null;
            if (arrayList4 != null) {
                strN = y.N(arrayList4, ",", (String) null, (String) null, (l) null, 62);
            } else {
                strN = null;
            }
        }
        return strN == null ? i0.e() : d.a("pv_feature", strN);
    }

    public final void b() {
        ArrayList arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1698986772")) {
            iSurgeon.surgeon$dispatch("-1698986772", new Object[]{this});
            return;
        }
        if (this.c && (arrayList = this.b) != null) {
            this.a.c(arrayList);
        }
        this.b = null;
        this.c = false;
    }

    public final List<x10.a> c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2037480616")) {
            return (List) iSurgeon.surgeon$dispatch("2037480616", new Object[]{this, str});
        }
        ArrayList arrayList = this.b;
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayListJ0 = y.j0(this.a.b(str));
        this.b = arrayListJ0;
        return arrayListJ0;
    }

    public final void d(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1096816711")) {
            iSurgeon.surgeon$dispatch("-1096816711", new Object[]{this, str, str2});
            return;
        }
        i.f(str, "query");
        List<x10.a> listC = c(str);
        listC.add(new x10.a(str, str2));
        this.c = true;
        if (listC.size() > 40) {
            int size = listC.size();
            if (20 <= size) {
                size = 20;
            }
            for (int i = 0; i < size; i++) {
                listC.remove(0);
            }
        }
    }
}
