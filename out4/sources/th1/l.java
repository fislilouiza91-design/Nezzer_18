package th1;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class l implements n.a, d61.f.a {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l(Object obj, Object obj2, Object obj3) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
    }

    @Override // th1.n.a
    public Object apply(Object obj) {
        Cursor cursor = (Cursor) obj;
        n nVar = (n) this.a;
        nVar.getClass();
        while (cursor.moveToNext()) {
            long j = cursor.getLong(0);
            boolean z = cursor.getInt(7) != 0;
            nh1.h.a aVar = new nh1.h.a();
            aVar.f = new HashMap();
            String string = cursor.getString(1);
            if (string == null) {
                throw new NullPointerException("Null transportName");
            }
            aVar.a = string;
            aVar.d = Long.valueOf(cursor.getLong(2));
            aVar.e = Long.valueOf(cursor.getLong(3));
            if (z) {
                String string2 = cursor.getString(4);
                aVar.c = new nh1.l(string2 == null ? n.f : new kh1.b(string2), cursor.getBlob(5));
            } else {
                String string3 = cursor.getString(4);
                kh1.b bVar = string3 == null ? n.f : new kh1.b(string3);
                Cursor cursorQuery = nVar.n().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
                try {
                    ArrayList arrayList = new ArrayList();
                    int length = 0;
                    while (cursorQuery.moveToNext()) {
                        byte[] blob = cursorQuery.getBlob(0);
                        arrayList.add(blob);
                        length += blob.length;
                    }
                    byte[] bArr = new byte[length];
                    int length2 = 0;
                    for (int i = 0; i < arrayList.size(); i++) {
                        byte[] bArr2 = (byte[]) arrayList.get(i);
                        System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
                        length2 += bArr2.length;
                    }
                    cursorQuery.close();
                    aVar.c = new nh1.l(bVar, bArr);
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
            if (!cursor.isNull(6)) {
                aVar.b = Integer.valueOf(cursor.getInt(6));
            }
            ((ArrayList) this.b).add(new b(j, (nh1.j) this.c, aVar.b()));
        }
        return null;
    }

    public Object run(d61.f.b bVar) {
        Boolean bool = (Boolean) this.c;
        return up0.c.c((up0.c) this.a, (pt.e.a) this.b, bool, (d61.f.e) bVar);
    }
}
