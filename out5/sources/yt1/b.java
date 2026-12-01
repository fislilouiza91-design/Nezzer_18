package yt1;

import com.taobao.tao.messagekit.base.network.AccsConnection;
import com.ugc.aaf.base.util.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {
    public static final b h;
    public LinkedBlockingQueue a;
    public LinkedBlockingQueue b;
    public ScheduledThreadPoolExecutor c;
    public ScheduledFuture<?> d;
    public ScheduledFuture<?> e;
    public a f;
    public RunnableC0164b g;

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
                int i = 0;
                while (true) {
                    bVar = b.this;
                    if (i >= 100 || (map = (HashMap) bVar.a.poll()) == null) {
                        break;
                        break;
                    }
                    for (String str : map.keySet()) {
                        byte[] bArr = (byte[]) map.get(str);
                        if (bArr != null) {
                            if (!yt1.a.d.b.containsKey(str)) {
                                map2.clear();
                                ArrayList arrayList = new ArrayList(1);
                                arrayList.add(bArr);
                                map2.put(str, arrayList);
                                bVar.b.add(map2);
                            } else if (map3.containsKey(str)) {
                                ((ArrayList) map3.get(str)).add(bArr);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(bArr);
                                map3.put(str, arrayList2);
                            }
                        }
                    }
                    i++;
                }
                if (map3.keySet().isEmpty()) {
                    return;
                }
                bVar.b.add(map3);
            } catch (Exception e) {
                j.e("UGCModule.MessageQueHandler", "Combine: take message interrupted ");
                j.f("UGCModule.MessageQueHandler", e);
            }
        }
    }

    /* JADX INFO: renamed from: yt1.b$b, reason: collision with other inner class name */
    public class RunnableC0164b implements Runnable {
        public RunnableC0164b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                HashMap map = (HashMap) b.this.b.take();
                if (map == null) {
                    j.d("UGCModule.MessageQueHandler", "Buff: deliver null msg");
                    return;
                }
                Set<String> setKeySet = map.keySet();
                j.d("UGCModule.MessageQueHandler", "Buff: deliver msg key: " + setKeySet);
                for (String str : setKeySet) {
                    yt1.a aVar = yt1.a.d;
                    ArrayList<byte[]> arrayList = (ArrayList) map.get(str);
                    au1.b bVar = aVar.a.get(str);
                    if (bVar == null) {
                        bVar = aVar.b.get(str);
                    }
                    if (bVar != null && arrayList != null) {
                        bVar.a(arrayList);
                    }
                }
            } catch (Exception e) {
                j.e("UGCModule.MessageQueHandler", "Buff: take message interrupted ");
                j.f("UGCModule.MessageQueHandler", e);
            }
        }
    }

    static {
        b bVar = new b();
        bVar.a = new LinkedBlockingQueue(AccsConnection.DATA_PACKAGE_MAX);
        bVar.b = new LinkedBlockingQueue(1024);
        bVar.c = new ScheduledThreadPoolExecutor(2);
        bVar.d = null;
        bVar.e = null;
        bVar.f = bVar.new a();
        bVar.g = bVar.new RunnableC0164b();
        h = bVar;
    }
}
