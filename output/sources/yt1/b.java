package yt1;

import com.ugc.aaf.base.util.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f74886h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinkedBlockingQueue f74887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LinkedBlockingQueue f74888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ScheduledThreadPoolExecutor f74889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ScheduledFuture<?> f74890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ScheduledFuture<?> f74891e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f74892f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RunnableC1108b f74893g;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            b bVar;
            HashMap map;
            try {
                HashMap map2 = new HashMap(1);
                HashMap map3 = new HashMap();
                int i12 = 0;
                while (true) {
                    bVar = b.this;
                    if (i12 >= 100 || (map = (HashMap) bVar.f74887a.poll()) == null) {
                        break;
                        break;
                    }
                    for (String str : map.keySet()) {
                        byte[] bArr = (byte[]) map.get(str);
                        if (bArr != null) {
                            if (!yt1.a.f74882d.f74884b.containsKey(str)) {
                                map2.clear();
                                ArrayList arrayList = new ArrayList(1);
                                arrayList.add(bArr);
                                map2.put(str, arrayList);
                                bVar.f74888b.add(map2);
                            } else if (map3.containsKey(str)) {
                                ((ArrayList) map3.get(str)).add(bArr);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(bArr);
                                map3.put(str, arrayList2);
                            }
                        }
                    }
                    i12++;
                }
                if (map3.keySet().isEmpty()) {
                    return;
                }
                bVar.f74888b.add(map3);
            } catch (Exception e12) {
                j.e("UGCModule.MessageQueHandler", "Combine: take message interrupted ");
                j.f("UGCModule.MessageQueHandler", e12);
            }
        }
    }

    /* JADX INFO: renamed from: yt1.b$b, reason: collision with other inner class name */
    public class RunnableC1108b implements Runnable {
        public RunnableC1108b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                HashMap map = (HashMap) b.this.f74888b.take();
                if (map == null) {
                    j.d("UGCModule.MessageQueHandler", "Buff: deliver null msg");
                    return;
                }
                Set<String> setKeySet = map.keySet();
                j.d("UGCModule.MessageQueHandler", "Buff: deliver msg key: " + setKeySet);
                for (String str : setKeySet) {
                    yt1.a aVar = yt1.a.f74882d;
                    ArrayList<byte[]> arrayList = (ArrayList) map.get(str);
                    au1.b bVar = aVar.f74883a.get(str);
                    if (bVar == null) {
                        bVar = aVar.f74884b.get(str);
                    }
                    if (bVar != null && arrayList != null) {
                        bVar.a(arrayList);
                    }
                }
            } catch (Exception e12) {
                j.e("UGCModule.MessageQueHandler", "Buff: take message interrupted ");
                j.f("UGCModule.MessageQueHandler", e12);
            }
        }
    }

    static {
        b bVar = new b();
        bVar.f74887a = new LinkedBlockingQueue(10240);
        bVar.f74888b = new LinkedBlockingQueue(1024);
        bVar.f74889c = new ScheduledThreadPoolExecutor(2);
        bVar.f74890d = null;
        bVar.f74891e = null;
        bVar.f74892f = bVar.new a();
        bVar.f74893g = bVar.new RunnableC1108b();
        f74886h = bVar;
    }
}
