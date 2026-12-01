package nz1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import org.greenrobot.greendao.DaoException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h<T> f63567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public StringBuilder f63568b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final org.greenrobot.greendao.a<T, ?> f63571e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Integer f63573g;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f63572f = "T";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f63569c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f63570d = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f63574h = " COLLATE NOCASE";

    public g(org.greenrobot.greendao.a<T, ?> aVar) {
        this.f63571e = aVar;
        this.f63567a = new h<>(aVar);
    }

    public final void a(StringBuilder sb2) {
        ArrayList arrayList = this.f63569c;
        arrayList.clear();
        ArrayList arrayList2 = this.f63570d;
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            ((e) it.next()).getClass();
            sb2.append(" JOIN ");
            throw null;
        }
        h<T> hVar = this.f63567a;
        if (!hVar.f63576b.isEmpty()) {
            sb2.append(" WHERE ");
            ListIterator listIterator = hVar.f63576b.listIterator();
            while (listIterator.hasNext()) {
                if (listIterator.hasPrevious()) {
                    sb2.append(" AND ");
                }
                i iVar = (i) listIterator.next();
                iVar.b(sb2);
                iVar.a(arrayList);
            }
        }
        Iterator it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            ((e) it2.next()).getClass();
            throw null;
        }
    }

    public final d<T> b() {
        if (!this.f63570d.isEmpty()) {
            throw new DaoException("JOINs are not supported for DELETE queries");
        }
        org.greenrobot.greendao.a<T, ?> aVar = this.f63571e;
        String tablename = aVar.getTablename();
        StringBuilder sb2 = new StringBuilder(mz1.d.b(tablename, null));
        a(sb2);
        String strReplace = sb2.toString().replace("T.\"", "\"" + tablename + "\".\"");
        Object[] array = this.f63569c.toArray();
        int length = array.length;
        String[] strArr = new String[length];
        for (int i12 = 0; i12 < length; i12++) {
            Object obj = array[i12];
            if (obj != null) {
                strArr[i12] = obj.toString();
            } else {
                strArr[i12] = null;
            }
        }
        return (d) new d.a(aVar, strReplace, strArr).b();
    }

    public final void c(int i12) {
        this.f63573g = Integer.valueOf(i12);
    }

    public final List<T> d() {
        int size;
        org.greenrobot.greendao.a<T, ?> aVar = this.f63571e;
        StringBuilder sb2 = new StringBuilder(mz1.d.d(aVar.getTablename(), aVar.getAllColumns()));
        a(sb2);
        StringBuilder sb3 = this.f63568b;
        if (sb3 != null && sb3.length() > 0) {
            sb2.append(" ORDER BY ");
            sb2.append((CharSequence) this.f63568b);
        }
        Integer num = this.f63573g;
        ArrayList arrayList = this.f63569c;
        if (num != null) {
            sb2.append(" LIMIT ?");
            arrayList.add(this.f63573g);
            size = arrayList.size() - 1;
        } else {
            size = -1;
        }
        String string = sb2.toString();
        Object[] array = arrayList.toArray();
        int length = array.length;
        String[] strArr = new String[length];
        for (int i12 = 0; i12 < length; i12++) {
            Object obj = array[i12];
            if (obj != null) {
                strArr[i12] = obj.toString();
            } else {
                strArr[i12] = null;
            }
        }
        f fVarB = new f.a(aVar, string, strArr, size).b();
        if (Thread.currentThread() != fVarB.f63562e) {
            throw new DaoException("Method may be called only in owner thread, use forCurrentThread to get an instance for this thread");
        }
        return fVarB.f63559b.f65053a.loadAllAndCloseCursor(fVarB.f63558a.getDatabase().n(fVarB.f63560c, fVarB.f63561d));
    }

    public final void e(String str, org.greenrobot.greendao.e... eVarArr) {
        String str2;
        for (org.greenrobot.greendao.e eVar : eVarArr) {
            StringBuilder sb2 = this.f63568b;
            if (sb2 == null) {
                this.f63568b = new StringBuilder();
            } else if (sb2.length() > 0) {
                this.f63568b.append(",");
            }
            StringBuilder sb3 = this.f63568b;
            this.f63567a.b(eVar);
            sb3.append(this.f63572f);
            sb3.append('.');
            sb3.append('\'');
            sb3.append(eVar.f65058e);
            sb3.append('\'');
            if (String.class.equals(eVar.f65055b) && (str2 = this.f63574h) != null) {
                this.f63568b.append(str2);
            }
            this.f63568b.append(str);
        }
    }

    public final void f(i iVar, i... iVarArr) {
        this.f63567a.a(iVar, iVarArr);
    }

    public final void g(i.b bVar, i.a aVar, i... iVarArr) {
        h<T> hVar = this.f63567a;
        hVar.a(hVar.c(" OR ", bVar, aVar, iVarArr), new i[0]);
    }
}
