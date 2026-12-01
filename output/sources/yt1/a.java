package yt1;

import com.ugc.aaf.base.util.j;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f74882d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap<String, au1.b> f74883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HashMap<String, au1.b> f74884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HashMap<String, au1.b> f74885c;

    static {
        a aVar = new a();
        aVar.f74883a = new HashMap<>();
        aVar.f74884b = new HashMap<>();
        aVar.f74885c = new HashMap<>();
        f74882d = aVar;
    }

    public final void a(long j12, String str, int i12, byte[] bArr, int i13) {
        String strI = bu1.b.i(i12, i13);
        j.j("MessageDispatcher", "dispatchMsg--msgKey: " + strI);
        HashMap<String, au1.b> map = this.f74885c;
        if (map.containsKey(strI)) {
            au1.b bVar = map.get(strI);
            if (bVar != null) {
                ArrayList<byte[]> arrayList = new ArrayList<>(1);
                arrayList.add(bArr);
                bVar.a(arrayList);
            }
            bu1.a.C0075a.a(true, str, i12, bArr, j12);
            return;
        }
        if (this.f74884b.containsKey(strI) || this.f74883a.containsKey(strI)) {
            HashMap map2 = new HashMap();
            map2.put(strI, bArr);
            b bVar2 = b.f74886h;
            bVar2.getClass();
            try {
                bVar2.f74887a.add(map2);
            } catch (Exception e12) {
                j.e("UGCModule.MessageQueHandler", "add message " + map2 + " failed");
                j.f("UGCModule.MessageQueHandler", e12);
            }
            bu1.a.C0075a.a(false, str, i12, bArr, j12);
        }
    }
}
