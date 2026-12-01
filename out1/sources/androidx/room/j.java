package androidx.room;

import com.google.android.gms.internal.measurement.zzbl;
import com.google.android.gms.internal.measurement.zzh;
import com.google.firebase.components.q;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class j implements com.google.firebase.components.d, d61.f.a {
    public static Object a(zzbl zzblVar, int i10, List list, int i11) {
        zzh.zzh(zzblVar.name(), i10, list);
        return list.get(i11);
    }

    public static String c(char c10, String str, String str2) {
        return str + str2 + c10;
    }

    public static String d(int i10, String str, int i11, String str2, String str3) {
        return str + i10 + str2 + i11 + str3;
    }

    public static String e(StringBuilder sb2, String str, String str2) {
        sb2.append(kotlin.jvm.internal.i.l(str2, str));
        return sb2.toString();
    }

    public Object create(com.google.firebase.components.b bVar) {
        Set setF = ((q) bVar).f(dl1.d.class);
        dl1.c cVar = dl1.c.b;
        if (cVar == null) {
            synchronized (dl1.c.class) {
                try {
                    cVar = dl1.c.b;
                    if (cVar == null) {
                        cVar = new dl1.c();
                        dl1.c.b = cVar;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return new dl1.b(setF, cVar);
    }

    public Object run(d61.f.b bVar) {
        return h40.b.b((d61.f.e) bVar);
    }
}
