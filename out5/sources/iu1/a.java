package iu1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.message.sync.constant.SyncConstants;
import hu1.e;
import hu1.g;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import ju1.d;
import ju1.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class a implements e, d {
    public int a;
    public final ArrayList<i> b;
    public final ArrayList<Pair<Integer, String>> c;
    public SparseArray<ArrayList<Pair<i, qu1.a>>> d;
    public final ArrayList<Pair<i, qu1.a>> e;
    public ou1.b f;
    public b g;
    public volatile Handler h;
    public volatile boolean i;
    public RunnableC0082a j;
    public boolean k;
    public String l;
    public final int m;
    public c n;
    public final byte[] o;
    public final int p;

    /* JADX INFO: renamed from: iu1.a$a, reason: collision with other inner class name */
    public static class RunnableC0082a implements Runnable {
        public final a a;
        public final int b;
        public final Object[] c;

        public RunnableC0082a(int i, @NonNull a aVar, Object... objArr) {
            this.b = i;
            this.a = aVar;
            this.c = objArr;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean zRemove;
            NetworkInfo activeNetworkInfo;
            String extraInfo;
            boolean zIsConnected;
            boolean zEquals;
            int i = this.b;
            boolean z = true;
            if (i == 1) {
                a aVar = this.a;
                Object[] objArr = this.c;
                aVar.f((g) objArr[0], (hu1.b) objArr[1], (Handler) objArr[2]);
                return;
            }
            if (i != 2) {
                if (i == 3) {
                    a aVar2 = this.a;
                    Handler handler = aVar2.h;
                    if (handler == null) {
                        return;
                    }
                    Context applicationContext = aVar2.n.c.getApplicationContext();
                    b bVar = aVar2.g;
                    try {
                        if (bVar != null) {
                            try {
                                applicationContext.unregisterReceiver(bVar);
                            } catch (Exception e) {
                                if (iu1.b.b(16)) {
                                    iu1.b.a(16, "UploaderManager", "doClean unregisterReceiver", e);
                                }
                            }
                            aVar2.g = null;
                        }
                        handler.removeCallbacksAndMessages(null);
                        handler.getLooper().quit();
                        aVar2.j = null;
                        aVar2.h = null;
                        aVar2.d = new SparseArray<>(2);
                        aVar2.e.trimToSize();
                        aVar2.c.trimToSize();
                        aVar2.b.trimToSize();
                        ou1.b bVar2 = aVar2.f;
                        if (bVar2 != null) {
                            bVar2.c();
                            aVar2.f = null;
                        }
                        if (iu1.b.b(2)) {
                            iu1.b.a(2, "UploaderManager", com.alibaba.fastjson.serializer.b.c(aVar2.m, " doClean and release", new StringBuilder()), null);
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        aVar2.g = null;
                        throw th;
                    }
                }
                if (i != 4) {
                    if (i != 5) {
                        return;
                    }
                    a aVar3 = this.a;
                    try {
                        activeNetworkInfo = ((ConnectivityManager) aVar3.n.c.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
                    } catch (Throwable unused) {
                        activeNetworkInfo = null;
                    }
                    if (activeNetworkInfo != null) {
                        zIsConnected = activeNetworkInfo.isConnected();
                        extraInfo = activeNetworkInfo.getExtraInfo();
                    } else {
                        extraInfo = null;
                        zIsConnected = false;
                    }
                    boolean z2 = aVar3.k;
                    String str = aVar3.l;
                    if (z2 == zIsConnected) {
                        if (str != null) {
                            zEquals = str.equals(extraInfo);
                        } else if (extraInfo != null) {
                            zEquals = extraInfo.equals(str);
                        } else {
                            z = false;
                        }
                        z = true ^ zEquals;
                    }
                    boolean zB = iu1.b.b(8);
                    int i2 = aVar3.m;
                    if (zB) {
                        iu1.b.a(8, "UploaderManager", i2 + " doNetworkChanged, extraInfo(new|old):" + extraInfo + "|" + str + " isConnected(new|old):" + zIsConnected + "|" + z2 + " changed:" + z, null);
                    }
                    if (z) {
                        aVar3.k = zIsConnected;
                        aVar3.l = extraInfo;
                        if (!zIsConnected) {
                            ou1.b bVar3 = aVar3.f;
                            if (bVar3 != null) {
                                bVar3.c();
                                return;
                            }
                            return;
                        }
                        ArrayList<Pair<i, qu1.a>> arrayList = aVar3.e;
                        int size = arrayList.size();
                        int i3 = 0;
                        for (int i4 = 0; i4 < size; i4++) {
                            Pair<i, qu1.a> pair = arrayList.get(i4);
                            ((i) pair.first).h((qu1.a) pair.second);
                            i3++;
                        }
                        int i5 = aVar3.i();
                        if (iu1.b.b(2)) {
                            iu1.b.a(2, "UploaderManager", i2 + " restartedCount:" + i3 + " suppliedCount:" + i5, null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                a aVar4 = this.a;
                ju1.g gVar = (ju1.g) this.c[0];
                aVar4.getClass();
                i iVar = (i) gVar;
                int i6 = iVar.p;
                ArrayList<Pair<i, qu1.a>> arrayList2 = aVar4.d.get(i6);
                if (arrayList2 == null) {
                    if (iu1.b.b(8)) {
                        iu1.b.a(8, "UploaderManager", com.alibaba.fastjson.serializer.b.c(aVar4.m, " doFinish no concurrent", new StringBuilder()), null);
                        return;
                    }
                    return;
                }
                int size2 = arrayList2.size() - 1;
                while (true) {
                    if (size2 < 0) {
                        zRemove = false;
                        break;
                    } else {
                        if (((i) arrayList2.get(size2).first).equals(iVar)) {
                            zRemove = aVar4.e.remove(arrayList2.remove(size2));
                            break;
                        }
                        size2--;
                    }
                }
                if (!zRemove) {
                    if (iu1.b.b(8)) {
                        iu1.b.a(8, "UploaderManager", com.alibaba.fastjson.serializer.b.c(aVar4.m, " doFinish !removed", new StringBuilder()), null);
                        return;
                    }
                    return;
                }
                if (arrayList2.size() == 0) {
                    aVar4.d.remove(i6);
                    if (iu1.b.b(4)) {
                        iu1.b.a(4, "UploaderManager", aVar4.m + " onFinish remove concurrent task:" + iVar.m.hashCode(), null);
                    }
                }
                if (!com.alibaba.felin.motion.flyto.c.a(aVar4.n.c.getApplicationContext())) {
                    if (iu1.b.b(8)) {
                        iu1.b.a(8, "UploaderManager", com.alibaba.fastjson.serializer.b.c(aVar4.m, " doFinish no network", new StringBuilder()), null);
                        return;
                    }
                    return;
                }
                aVar4.i();
                if (aVar4.d.size() != 0 || aVar4.b.size() != 0) {
                    if (iu1.b.b(8)) {
                        iu1.b.a(8, "UploaderManager", com.alibaba.fastjson.serializer.b.c(aVar4.m, " doFinish has more data", new StringBuilder()), null);
                        return;
                    }
                    return;
                }
                synchronized (aVar4.o) {
                    try {
                        Handler handler2 = aVar4.h;
                        if (iu1.b.b(8)) {
                            iu1.b.a(8, "UploaderManager", aVar4.m + " start count down:" + SyncConstants.SMART_HEARTBEAT_INIT_TIME, null);
                        }
                        if (handler2 == null) {
                            return;
                        }
                        RunnableC0082a runnableC0082a = new RunnableC0082a(3, aVar4, new Object[0]);
                        aVar4.j = runnableC0082a;
                        handler2.postDelayed(runnableC0082a, 90000L);
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            a aVar5 = this.a;
            g gVar2 = (g) this.c[0];
            aVar5.getClass();
            int iE = aVar5.e(gVar2.getBizType());
            ArrayList<i> arrayList3 = aVar5.b;
            int size3 = arrayList3.size() - 1;
            while (true) {
                int i7 = aVar5.m;
                if (size3 < 0) {
                    ArrayList<Pair<i, qu1.a>> arrayList4 = aVar5.d.get(iE);
                    if (arrayList4 == null) {
                        return;
                    }
                    for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
                        if (((i) arrayList4.get(size4).first).m.equals(gVar2)) {
                            Pair<i, qu1.a> pair2 = arrayList4.get(size4);
                            ((i) pair2.first).j((qu1.a) pair2.second);
                            if (iu1.b.b(4)) {
                                iu1.b.a(4, "UploaderManager", i7 + " doCancel cancel concurrent task:" + gVar2, null);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                if (arrayList3.get(size3).m.equals(gVar2)) {
                    arrayList3.remove(size3).j(null);
                    if (iu1.b.b(4)) {
                        iu1.b.a(4, "UploaderManager", i7 + " doCancel cancel waiting task:" + gVar2, null);
                        return;
                    }
                    return;
                }
                size3--;
            }
        }
    }

    public static class b extends BroadcastReceiver {
        public final WeakReference<a> a;

        public b(a aVar) {
            this.a = new WeakReference<>(aVar);
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (context == null || intent == null) {
                return;
            }
            try {
                intent.getBooleanExtra("noConnectivity", false);
                intent.getStringExtra("extraInfo");
                a aVar = this.a.get();
                if (aVar == null) {
                    return;
                }
                synchronized (aVar.o) {
                    try {
                        Handler handler = aVar.h;
                        if (handler == null) {
                            return;
                        }
                        handler.post(new RunnableC0082a(5, aVar, new Object[0]));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public a() {
        this(0);
    }

    @Override // hu1.e
    public final boolean a(@NonNull Context context, @NonNull hu1.d dVar) {
        if (context == null) {
            if (iu1.b.b(16)) {
                iu1.b.a(16, "UploaderManager", com.alibaba.fastjson.serializer.b.c(this.m, " initialize fail, context null", new StringBuilder()), null);
                return false;
            }
        } else {
            if (!this.i) {
                synchronized (this.o) {
                    try {
                        if (this.i) {
                            if (iu1.b.b(4)) {
                                iu1.b.a(4, "UploaderManager", this.m + " initialize, is initialized !", null);
                            }
                            return false;
                        }
                        if (this.p != dVar.getEnvironment().getInstanceType()) {
                            if (iu1.b.b(16)) {
                                iu1.b.a(16, "UploaderManager", this.m + " initialize, FAILED! environment not equals instance in instanceType", null);
                            }
                            return false;
                        }
                        this.n = new c(context, dVar);
                        this.i = true;
                        if (iu1.b.b(4)) {
                            iu1.b.a(4, "UploaderManager", this.m + " initialize !!!", null);
                        }
                        return true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (iu1.b.b(4)) {
                iu1.b.a(4, "UploaderManager", com.alibaba.fastjson.serializer.b.c(this.m, " initialize, is initialized !", new StringBuilder()), null);
            }
        }
        return false;
    }

    @Override // ju1.d
    public final void b(ju1.a aVar) {
        synchronized (this.o) {
            try {
                Handler handler = this.h;
                if (handler == null) {
                    return;
                }
                handler.post(new RunnableC0082a(4, this, aVar));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // hu1.e
    public final boolean c(@NonNull g gVar) {
        boolean z = true;
        if (gVar == null) {
            if (iu1.b.b(8)) {
                iu1.b.a(8, "UploaderManager", com.alibaba.fastjson.serializer.b.c(this.m, " cancelAsync fail,task null", new StringBuilder()), null);
                return false;
            }
        } else if (this.i) {
            synchronized (this.o) {
                try {
                    if (!this.i) {
                        return false;
                    }
                    Handler handler = this.h;
                    if (handler == null || !handler.post(new RunnableC0082a(2, this, gVar))) {
                        z = false;
                    }
                    return z;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return false;
    }

    @Override // hu1.e
    public final boolean d(@NonNull g gVar, @NonNull hu1.b bVar, Handler handler) {
        if (gVar == null) {
            if (iu1.b.b(8)) {
                iu1.b.a(8, "UploaderManager", com.alibaba.fastjson.serializer.b.c(this.m, " uploadAsync fail,task null", new StringBuilder()), null);
            }
            return false;
        }
        synchronized (this.o) {
            try {
                if (!this.i) {
                    return false;
                }
                return h().post(new RunnableC0082a(1, this, gVar, bVar, handler));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int e(String str) {
        if (str == null) {
            str = "";
        }
        ArrayList<Pair<Integer, String>> arrayList = this.c;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                size = -1;
                break;
            }
            if (((String) arrayList.get(size).second).equals(str)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            int i = this.a + 1;
            this.a = i;
            arrayList.add(new Pair<>(Integer.valueOf(i), str));
            size = arrayList.size() - 1;
        }
        return ((Integer) arrayList.get(size).first).intValue();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0071  */
    /* JADX WARN: Code duplicated, block: B:20:0x007f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0083  */
    public final void f(g gVar, hu1.b bVar, Handler handler) {
        NetworkInfo activeNetworkInfo;
        if (this.g == null) {
            Context applicationContext = this.n.c.getApplicationContext();
            b bVar2 = new b(this);
            this.g = bVar2;
            this.n.c.registerReceiver(bVar2, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            try {
                activeNetworkInfo = ((ConnectivityManager) applicationContext.getSystemService("connectivity")).getActiveNetworkInfo();
            } catch (Throwable unused) {
                activeNetworkInfo = null;
            }
            if (activeNetworkInfo != null) {
                this.k = activeNetworkInfo.isConnected();
                this.l = activeNetworkInfo.getExtraInfo();
            }
        }
        int iE = e(gVar.getBizType());
        ArrayList<Pair<i, qu1.a>> arrayList = this.d.get(iE);
        i iVar = new i(this.n, gVar, iE, bVar, handler);
        boolean z = true;
        int i = 2;
        if (arrayList != null) {
            if (arrayList.size() == 2) {
                z = false;
                i = 1;
            } else if (com.alibaba.felin.motion.flyto.c.a(this.n.c.getApplicationContext())) {
                g(iVar, arrayList);
                i = 0;
            } else {
                z = false;
                i = 3;
            }
        } else if (this.d.size() == 2) {
            z = false;
        } else if (com.alibaba.felin.motion.flyto.c.a(this.n.c.getApplicationContext())) {
            z = false;
            i = 3;
        } else {
            g(iVar, arrayList);
            i = 0;
        }
        synchronized (this.o) {
            try {
                Handler handler2 = this.h;
                if (handler2 == null) {
                    return;
                }
                handler2.removeCallbacks(this.j);
                if (z) {
                    if (iu1.b.b(4)) {
                        iu1.b.a(4, "UploaderManager", this.m + " doUpload, remove count down, start, task:" + gVar.hashCode(), null);
                        return;
                    }
                    return;
                }
                this.b.add(0, iVar);
                iVar.d(7, null);
                if (iu1.b.b(4)) {
                    iu1.b.a(4, "UploaderManager", this.m + " doUpload, remove count down, wait, stopReason:" + i + " task:" + gVar.hashCode(), null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(i iVar, @Nullable ArrayList<Pair<i, qu1.a>> arrayList) {
        int i = iVar.p;
        if (this.f == null) {
            this.f = new ou1.b(this.n, this.h.getLooper());
        }
        qu1.b bVar = new qu1.b(this.n, this.f, this.h.getLooper());
        if (arrayList == null) {
            arrayList = new ArrayList<>(2);
            this.d.append(i, arrayList);
        }
        Pair<i, qu1.a> pairCreate = Pair.create(iVar, bVar);
        arrayList.add(pairCreate);
        this.e.add(pairCreate);
        iVar.c = new WeakReference<>(this);
        iVar.h(bVar);
        if (iu1.b.b(4)) {
            iu1.b.a(4, "UploaderManager", this.m + " startAction task:" + iVar.m.hashCode(), null);
        }
    }

    public final Handler h() {
        Handler handler = this.h;
        if (handler != null) {
            return handler;
        }
        if (iu1.b.b(2)) {
            iu1.b.a(2, "UploaderManager", com.alibaba.fastjson.serializer.b.c(this.m, " doRetrieve and register", new StringBuilder()), null);
        }
        HandlerThread handlerThread = new HandlerThread("[aus]");
        handlerThread.start();
        Handler handler2 = new Handler(handlerThread.getLooper());
        this.h = handler2;
        return handler2;
    }

    public final int i() {
        ArrayList<i> arrayList = this.b;
        int i = 0;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            i iVar = arrayList.get(size);
            ArrayList<Pair<i, qu1.a>> arrayList2 = this.d.get(iVar.p);
            if (arrayList2 == null) {
                if (this.d.size() < 2) {
                    arrayList.remove(size);
                    g(iVar, arrayList2);
                    i++;
                }
            } else if (arrayList2.size() < 2) {
                arrayList.remove(size);
                g(iVar, arrayList2);
                i++;
            }
        }
        if (iu1.b.b(2)) {
            iu1.b.a(2, "UploaderManager", this.m + " suppliedCount:" + i, null);
        }
        return i;
    }

    @Override // hu1.e
    public final boolean isInitialized() {
        return this.i;
    }

    public a(int i) {
        this.a = 0;
        this.i = false;
        this.o = new byte[0];
        this.d = new SparseArray<>(2);
        this.e = new ArrayList<>();
        this.c = new ArrayList<>();
        this.b = new ArrayList<>();
        this.m = hashCode();
        this.p = i;
    }
}
