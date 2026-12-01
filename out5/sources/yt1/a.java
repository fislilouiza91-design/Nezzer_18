package yt1;

import com.ugc.aaf.base.util.j;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {
    public static final a d;
    public HashMap<String, au1.b> a;
    public HashMap<String, au1.b> b;
    public HashMap<String, au1.b> c;

    static {
        a aVar = new a();
        aVar.a = new HashMap<>();
        aVar.b = new HashMap<>();
        aVar.c = new HashMap<>();
        d = aVar;
    }

    public final void a(long j, String str, int i, byte[] bArr, int i2) {
        String strI = bu1.b.i(i, i2);
        j.j("MessageDispatcher", "dispatchMsg--msgKey: " + strI);
        HashMap<String, au1.b> map = this.c;
        if (map.containsKey(strI)) {
            au1.b bVar = map.get(strI);
            if (bVar != null) {
                ArrayList<byte[]> arrayList = new ArrayList<>(1);
                arrayList.add(bArr);
                bVar.a(arrayList);
            }
            bu1.a.C0003a.a(true, str, i, bArr, j);
            return;
        }
        if (this.b.containsKey(strI) || this.a.containsKey(strI)) {
            HashMap map2 = new HashMap();
            map2.put(strI, bArr);
            b bVar2 = b.h;
            bVar2.getClass();
            try {
                bVar2.a.add(map2);
            } catch (Exception e) {
                j.e("UGCModule.MessageQueHandler", "add message " + map2 + " failed");
                j.f("UGCModule.MessageQueHandler", e);
            }
            bu1.a.C0003a.a(false, str, i, bArr, j);
        }
    }
}
