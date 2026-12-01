package androidx.room;

import com.google.android.gms.internal.measurement.zzbl;
import com.google.android.gms.internal.measurement.zzh;
import com.google.firebase.components.q;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class j implements com.google.firebase.components.d, d61.f.a {
    public static Object a(zzbl zzblVar, int i12, List list, int i13) {
        zzh.zzh(zzblVar.name(), i12, list);
        return list.get(i13);
    }

    public static String c(char c12, String str, String str2) {
        return str + str2 + c12;
    }

    public static String d(int i12, String str, int i13, String str2, String str3) {
        return str + i12 + str2 + i13 + str3;
    }

    public static String e(StringBuilder sb2, String str, String str2) {
        sb2.append(kotlin.jvm.internal.i.l(str2, str));
        return sb2.toString();
    }

    @Override // com.google.firebase.components.d
    public Object create(com.google.firebase.components.b bVar) {
        Set setF = ((q) bVar).f(dl1.d.class);
        dl1.c cVar = dl1.c.f51385b;
        if (cVar == null) {
            synchronized (dl1.c.class) {
                try {
                    cVar = dl1.c.f51385b;
                    if (cVar == null) {
                        cVar = new dl1.c();
                        dl1.c.f51385b = cVar;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return new dl1.b(setF, cVar);
    }

    @Override // d61.f.a
    public Object run(d61.f.b bVar) {
        return h40.b.b((d61.f.e) bVar);
    }
}
