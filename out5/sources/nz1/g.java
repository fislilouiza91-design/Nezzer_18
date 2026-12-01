package nz1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import org.greenrobot.greendao.DaoException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g<T> {
    public final h<T> a;
    public StringBuilder b;
    public final org.greenrobot.greendao.a<T, ?> e;
    public Integer g;
    public final String f = "T";
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final String h = " COLLATE NOCASE";

    public g(org.greenrobot.greendao.a<T, ?> aVar) {
        this.e = aVar;
        this.a = new h<>(aVar);
    }

    public final void a(StringBuilder sb) {
        ArrayList arrayList = this.c;
        arrayList.clear();
        ArrayList arrayList2 = this.d;
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            ((e) it.next()).getClass();
            sb.append(" JOIN ");
            throw null;
        }
        h<T> hVar = this.a;
        if (!hVar.b.isEmpty()) {
            sb.append(" WHERE ");
            ListIterator listIterator = hVar.b.listIterator();
            while (listIterator.hasNext()) {
                if (listIterator.hasPrevious()) {
                    sb.append(" AND ");
                }
                i iVar = (i) listIterator.next();
                iVar.b(sb);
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
        if (!this.d.isEmpty()) {
            throw new DaoException("JOINs are not supported for DELETE queries");
        }
        org.greenrobot.greendao.a<T, ?> aVar = this.e;
        String tablename = aVar.getTablename();
        StringBuilder sb = new StringBuilder(mz1.d.b(tablename, null));
        a(sb);
        String strReplace = sb.toString().replace("T.\"", "\"" + tablename + "\".\"");
        Object[] array = this.c.toArray();
        int length = array.length;
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            Object obj = array[i];
            if (obj != null) {
                strArr[i] = obj.toString();
            } else {
                strArr[i] = null;
            }
        }
        return (d) new d.a(aVar, strReplace, strArr).b();
    }

    public final void c(int i) {
        this.g = Integer.valueOf(i);
    }

    public final List<T> d() {
        int size;
        org.greenrobot.greendao.a<T, ?> aVar = this.e;
        StringBuilder sb = new StringBuilder(mz1.d.d(aVar.getTablename(), aVar.getAllColumns()));
        a(sb);
        StringBuilder sb2 = this.b;
        if (sb2 != null && sb2.length() > 0) {
            sb.append(" ORDER BY ");
            sb.append((CharSequence) this.b);
        }
        Integer num = this.g;
        ArrayList arrayList = this.c;
        if (num != null) {
            sb.append(" LIMIT ?");
            arrayList.add(this.g);
            size = arrayList.size() - 1;
        } else {
            size = -1;
        }
        String string = sb.toString();
        Object[] array = arrayList.toArray();
        int length = array.length;
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            Object obj = array[i];
            if (obj != null) {
                strArr[i] = obj.toString();
            } else {
                strArr[i] = null;
            }
        }
        f fVarB = new f.a(aVar, string, strArr, size).b();
        if (Thread.currentThread() != fVarB.e) {
            throw new DaoException("Method may be called only in owner thread, use forCurrentThread to get an instance for this thread");
        }
        return fVarB.b.a.loadAllAndCloseCursor(fVarB.a.getDatabase().n(fVarB.c, fVarB.d));
    }

    public final void e(String str, org.greenrobot.greendao.e... eVarArr) {
        String str2;
        for (org.greenrobot.greendao.e eVar : eVarArr) {
            StringBuilder sb = this.b;
            if (sb == null) {
                this.b = new StringBuilder();
            } else if (sb.length() > 0) {
                this.b.append(",");
            }
            StringBuilder sb2 = this.b;
            this.a.b(eVar);
            sb2.append(this.f);
            sb2.append('.');
            sb2.append('\'');
            sb2.append(eVar.e);
            sb2.append('\'');
            if (String.class.equals(eVar.b) && (str2 = this.h) != null) {
                this.b.append(str2);
            }
            this.b.append(str);
        }
    }

    public final void f(i iVar, i... iVarArr) {
        this.a.a(iVar, iVarArr);
    }

    public final void g(i.b bVar, i.a aVar, i... iVarArr) {
        h<T> hVar = this.a;
        hVar.a(hVar.c(" OR ", bVar, aVar, iVarArr), new i[0]);
    }
}
