package th1;

import android.database.Cursor;
import android.util.Base64;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class h implements n.a {
    @Override // th1.n.a
    public final Object apply(Object obj) {
        Cursor cursor = (Cursor) obj;
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            nh1.j.a aVarA = nh1.s.a();
            aVarA.b(cursor.getString(1));
            aVarA.c = wh1.a.b(cursor.getInt(2));
            String string = cursor.getString(3);
            aVarA.b = string == null ? null : Base64.decode(string, 0);
            arrayList.add(aVarA.a());
        }
        return arrayList;
    }
}
