package hh;

import com.alibaba.analytics.core.db.annotation.Column;
import com.alibaba.analytics.core.db.annotation.Ingore;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class b {

    @Ingore
    private static boolean hasCheckdb = false;

    @Column("_id")
    public long _id = -1;

    public void delete() {
        a aVar = fh.c.E.f13375r;
        aVar.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this);
        aVar.f(arrayList);
    }

    public void store() {
        a aVar = fh.c.E.f13375r;
        aVar.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this);
        aVar.k(arrayList);
    }
}
