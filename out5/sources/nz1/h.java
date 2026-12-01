package nz1;

import java.util.ArrayList;
import org.greenrobot.greendao.DaoException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h<T> {
    public final org.greenrobot.greendao.a<T, ?> a;
    public final ArrayList b = new ArrayList();

    public h(org.greenrobot.greendao.a aVar) {
        this.a = aVar;
    }

    public final void a(i iVar, i... iVarArr) {
        if (iVar instanceof i.b) {
            b(((i.b) iVar).d);
        }
        ArrayList arrayList = this.b;
        arrayList.add(iVar);
        for (i iVar2 : iVarArr) {
            if (iVar2 instanceof i.b) {
                b(((i.b) iVar2).d);
            }
            arrayList.add(iVar2);
        }
    }

    public final void b(org.greenrobot.greendao.e eVar) {
        org.greenrobot.greendao.a<T, ?> aVar = this.a;
        if (aVar != null) {
            for (org.greenrobot.greendao.e eVar2 : aVar.getProperties()) {
                if (eVar == eVar2) {
                    return;
                }
            }
            throw new DaoException("Property '" + eVar.c + "' is not part of " + aVar);
        }
    }

    public final i.c c(String str, i iVar, i iVar2, i... iVarArr) {
        StringBuilder sb = new StringBuilder("(");
        ArrayList arrayList = new ArrayList();
        if (iVar instanceof i.b) {
            b(((i.b) iVar).d);
        }
        iVar.b(sb);
        iVar.a(arrayList);
        sb.append(str);
        if (iVar2 instanceof i.b) {
            b(((i.b) iVar2).d);
        }
        iVar2.b(sb);
        iVar2.a(arrayList);
        for (i iVar3 : iVarArr) {
            sb.append(str);
            if (iVar3 instanceof i.b) {
                b(((i.b) iVar3).d);
            }
            iVar3.b(sb);
            iVar3.a(arrayList);
        }
        sb.append(')');
        return new i.c(sb.toString(), arrayList.toArray());
    }
}
