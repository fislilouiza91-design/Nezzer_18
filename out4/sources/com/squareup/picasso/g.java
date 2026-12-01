package com.squareup.picasso;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import androidx.fragment.app.g0;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import java.util.concurrent.Future;
import okio.ByteString;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g {
    public final Context a;
    public final n b;
    public final l c;
    public final LinkedHashMap d;
    public final WeakHashMap e;
    public final WeakHashMap f;
    public final LinkedHashSet g;
    public final a h;
    public final Picasso.a i;
    public final j j;
    public final s k;
    public final ArrayList l;
    public final boolean m;

    public static class a extends Handler {
        public final g a;

        /* JADX INFO: renamed from: com.squareup.picasso.g$a$a, reason: collision with other inner class name */
        public class RunnableC0053a implements Runnable {
            public final /* synthetic */ Message a;

            public RunnableC0053a(Message message) {
                this.a = message;
            }

            @Override // java.lang.Runnable
            public final void run() {
                throw new AssertionError("Unknown handler message received: " + this.a.what);
            }
        }

        public a(Looper looper, g gVar) {
            super(looper);
            this.a = gVar;
        }

        /* JADX WARN: Code duplicated, block: B:108:0x01b6  */
        /* JADX WARN: Code duplicated, block: B:64:0x00e9  */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            boolean zRemove;
            boolean zF;
            boolean z;
            Object objC;
            int size;
            int i = message.what;
            g gVar = this.a;
            NetworkInfo activeNetworkInfo = null;
            switch (i) {
                case 1:
                    com.squareup.picasso.a aVar = (com.squareup.picasso.a) message.obj;
                    LinkedHashSet linkedHashSet = gVar.g;
                    aVar.getClass();
                    if (linkedHashSet.contains(null)) {
                        gVar.f.put(aVar.c(), aVar);
                        throw null;
                    }
                    com.squareup.picasso.c cVar = (com.squareup.picasso.c) gVar.d.get(null);
                    if (cVar == null) {
                        if (gVar.b.isShutdown()) {
                            throw null;
                        }
                        Object obj = com.squareup.picasso.c.r;
                        throw null;
                    }
                    cVar.b.getClass();
                    if (cVar.i == null) {
                        cVar.i = aVar;
                        return;
                    }
                    if (cVar.j == null) {
                        cVar.j = new ArrayList(3);
                    }
                    cVar.j.add(aVar);
                    throw null;
                case 2:
                    com.squareup.picasso.a aVar2 = (com.squareup.picasso.a) message.obj;
                    gVar.getClass();
                    aVar2.getClass();
                    LinkedHashMap linkedHashMap = gVar.d;
                    com.squareup.picasso.c cVar2 = (com.squareup.picasso.c) linkedHashMap.get(null);
                    if (cVar2 != null) {
                        if (cVar2.i == aVar2) {
                            cVar2.i = null;
                            zRemove = true;
                        } else {
                            ArrayList arrayList = cVar2.j;
                            zRemove = arrayList != null ? arrayList.remove(aVar2) : false;
                        }
                        if (zRemove) {
                            aVar2.getClass();
                            if (cVar2.q == null) {
                                Picasso.Priority priority = Picasso.Priority.LOW;
                                ArrayList arrayList2 = cVar2.j;
                                boolean z2 = (arrayList2 == null || arrayList2.isEmpty()) ? false : true;
                                com.squareup.picasso.a aVar3 = cVar2.i;
                                if (aVar3 != null || z2) {
                                    if (aVar3 != null) {
                                        priority = null;
                                    }
                                    if (z2 && cVar2.j.size() > 0) {
                                        ((com.squareup.picasso.a) cVar2.j.get(0)).getClass();
                                        throw null;
                                    }
                                }
                                cVar2.q = priority;
                            }
                        }
                        cVar2.b.getClass();
                        if (cVar2.b()) {
                            linkedHashMap.remove(null);
                            throw null;
                        }
                    }
                    if (gVar.g.contains(null)) {
                        gVar.f.remove(aVar2.c());
                        throw null;
                    }
                    if (((com.squareup.picasso.a) gVar.e.remove(aVar2.c())) != null) {
                        throw null;
                    }
                    return;
                case 3:
                case 8:
                default:
                    Picasso.h.post(new RunnableC0053a(message));
                    return;
                case 4:
                    com.squareup.picasso.c cVar3 = (com.squareup.picasso.c) message.obj;
                    gVar.getClass();
                    cVar3.getClass();
                    boolean zShouldWriteToMemoryCache = MemoryPolicy.shouldWriteToMemoryCache(0);
                    String str = cVar3.f;
                    if (zShouldWriteToMemoryCache) {
                        Bitmap bitmap = cVar3.k;
                        j jVar = gVar.j;
                        jVar.getClass();
                        if (str == null || bitmap == null) {
                            throw new NullPointerException("key == null || bitmap == null");
                        }
                        ByteString byteString = w.a;
                        int allocationByteCount = bitmap.getAllocationByteCount();
                        if (allocationByteCount < 0) {
                            throw new IllegalStateException("Negative size: " + bitmap);
                        }
                        i iVar = jVar.a;
                        if (allocationByteCount > iVar.maxSize()) {
                            iVar.remove(str);
                        } else {
                            iVar.put(str, new j.a(bitmap, allocationByteCount));
                        }
                    }
                    gVar.d.remove(str);
                    gVar.a(cVar3);
                    cVar3.b.getClass();
                    return;
                case 5:
                    com.squareup.picasso.c cVar4 = (com.squareup.picasso.c) message.obj;
                    gVar.getClass();
                    Future<?> future = cVar4.l;
                    if (future == null || !future.isCancelled()) {
                        n nVar = gVar.b;
                        if (nVar.isShutdown()) {
                            gVar.c(cVar4, false);
                            return;
                        }
                        boolean z3 = gVar.m;
                        if (z3) {
                            ByteString byteString2 = w.a;
                            activeNetworkInfo = ((ConnectivityManager) gVar.a.getSystemService("connectivity")).getActiveNetworkInfo();
                        }
                        int i2 = cVar4.p;
                        q qVar = cVar4.h;
                        if (i2 > 0) {
                            cVar4.p = i2 - 1;
                            zF = qVar.f(activeNetworkInfo);
                        } else {
                            zF = false;
                        }
                        if (zF) {
                            cVar4.b.getClass();
                            if (cVar4.n instanceof NetworkRequestHandler.ContentLengthException) {
                                cVar4.g |= NetworkPolicy.NO_CACHE.index;
                            }
                            cVar4.l = nVar.submit(cVar4);
                            return;
                        }
                        if (z3) {
                            qVar.getClass();
                            if (qVar instanceof NetworkRequestHandler) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                        gVar.c(cVar4, z);
                        if (z) {
                            com.squareup.picasso.a aVar4 = cVar4.i;
                            WeakHashMap weakHashMap = gVar.e;
                            if (aVar4 != null && (objC = aVar4.c()) != null) {
                                aVar4.a = true;
                                weakHashMap.put(objC, aVar4);
                            }
                            ArrayList arrayList3 = cVar4.j;
                            if (arrayList3 != null) {
                                int size2 = arrayList3.size();
                                for (int i3 = 0; i3 < size2; i3++) {
                                    com.squareup.picasso.a aVar5 = (com.squareup.picasso.a) arrayList3.get(i3);
                                    Object objC2 = aVar5.c();
                                    if (objC2 != null) {
                                        aVar5.a = true;
                                        weakHashMap.put(objC2, aVar5);
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                case 6:
                    gVar.c((com.squareup.picasso.c) message.obj, false);
                    return;
                case 7:
                    gVar.getClass();
                    ArrayList arrayList4 = gVar.l;
                    ArrayList arrayList5 = new ArrayList(arrayList4);
                    arrayList4.clear();
                    Picasso.a aVar6 = gVar.i;
                    aVar6.sendMessage(aVar6.obtainMessage(8, arrayList5));
                    if (arrayList5.isEmpty()) {
                        return;
                    }
                    ((com.squareup.picasso.c) arrayList5.get(0)).b.getClass();
                    return;
                case 9:
                    NetworkInfo networkInfo = (NetworkInfo) message.obj;
                    n nVar2 = gVar.b;
                    if (g0.b(nVar2)) {
                        if (networkInfo != null) {
                            nVar2.getClass();
                            if (networkInfo.isConnectedOrConnecting()) {
                                int type = networkInfo.getType();
                                if (type == 0) {
                                    int subtype = networkInfo.getSubtype();
                                    switch (subtype) {
                                        case 1:
                                        case 2:
                                            nVar2.f(1);
                                            break;
                                        default:
                                            switch (subtype) {
                                                case 12:
                                                    break;
                                                case 13:
                                                case 14:
                                                case 15:
                                                    nVar2.f(3);
                                                    break;
                                                default:
                                                    nVar2.f(3);
                                                    break;
                                            }
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                            nVar2.f(2);
                                            break;
                                    }
                                } else if (type == 1 || type == 6 || type == 9) {
                                    nVar2.f(4);
                                } else {
                                    nVar2.f(3);
                                }
                            } else {
                                nVar2.f(3);
                            }
                        } else {
                            nVar2.f(3);
                        }
                    }
                    if (networkInfo == null || !networkInfo.isConnected()) {
                        return;
                    }
                    WeakHashMap weakHashMap2 = gVar.e;
                    if (weakHashMap2.isEmpty()) {
                        return;
                    }
                    Iterator it = weakHashMap2.values().iterator();
                    if (it.hasNext()) {
                        com.squareup.picasso.a aVar7 = (com.squareup.picasso.a) it.next();
                        it.remove();
                        aVar7.getClass();
                        throw null;
                    }
                    return;
                case 10:
                    gVar.getClass();
                    return;
                case 11:
                    if (gVar.g.add(message.obj)) {
                        Iterator it2 = gVar.d.values().iterator();
                        while (it2.hasNext()) {
                            com.squareup.picasso.c cVar5 = (com.squareup.picasso.c) it2.next();
                            cVar5.b.getClass();
                            com.squareup.picasso.a aVar8 = cVar5.i;
                            ArrayList arrayList6 = cVar5.j;
                            boolean z4 = (arrayList6 == null || arrayList6.isEmpty()) ? false : true;
                            if (aVar8 != null || z4) {
                                if (aVar8 != null) {
                                    throw null;
                                }
                                if (z4 && (size = arrayList6.size() - 1) >= 0) {
                                    ((com.squareup.picasso.a) arrayList6.get(size)).getClass();
                                    throw null;
                                }
                                if (cVar5.b()) {
                                    it2.remove();
                                }
                            }
                        }
                        return;
                    }
                    return;
                case 12:
                    if (gVar.g.remove(message.obj)) {
                        Iterator it3 = gVar.f.values().iterator();
                        if (it3.hasNext()) {
                            ((com.squareup.picasso.a) it3.next()).getClass();
                            throw null;
                        }
                        return;
                    }
                    return;
            }
        }
    }

    public static class b extends HandlerThread {
    }

    public static class c extends BroadcastReceiver {
        public final g a;

        public c(g gVar) {
            this.a = gVar;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.content.BroadcastReceiver
        @SuppressLint({"MissingPermission"})
        public final void onReceive(Context context, Intent intent) {
            if (intent == null) {
                return;
            }
            String action = intent.getAction();
            boolean zEquals = "android.intent.action.AIRPLANE_MODE".equals(action);
            g gVar = this.a;
            if (zEquals) {
                if (intent.hasExtra(CommonConstant.ReqAccessTokenParam.STATE_LABEL)) {
                    boolean booleanExtra = intent.getBooleanExtra(CommonConstant.ReqAccessTokenParam.STATE_LABEL, false);
                    a aVar = gVar.h;
                    aVar.sendMessage(aVar.obtainMessage(10, booleanExtra ? 1 : 0, 0));
                    return;
                }
                return;
            }
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
                ByteString byteString = w.a;
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
                a aVar2 = gVar.h;
                aVar2.sendMessage(aVar2.obtainMessage(9, activeNetworkInfo));
            }
        }
    }

    public g(Context context, n nVar, Picasso.a aVar, l lVar, j jVar, s sVar) {
        b bVar = new b("Picasso-Dispatcher", 10);
        bVar.start();
        Looper looper = bVar.getLooper();
        ByteString byteString = w.a;
        v vVar = new v(looper);
        vVar.sendMessageDelayed(vVar.obtainMessage(), 1000L);
        this.a = context;
        this.b = nVar;
        this.d = new LinkedHashMap();
        this.e = new WeakHashMap();
        this.f = new WeakHashMap();
        this.g = new LinkedHashSet();
        this.h = new a(bVar.getLooper(), this);
        this.c = lVar;
        this.i = aVar;
        this.j = jVar;
        this.k = sVar;
        this.l = new ArrayList(4);
        try {
            Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0);
        } catch (NullPointerException | SecurityException unused) {
        }
        this.m = context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0;
        c cVar = new c(this);
        IntentFilter intentFilterA = androidx.appcompat.app.p.a("android.intent.action.AIRPLANE_MODE");
        g gVar = cVar.a;
        if (gVar.m) {
            intentFilterA.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        }
        gVar.a.registerReceiver(cVar, intentFilterA);
    }

    public final void a(com.squareup.picasso.c cVar) {
        Future<?> future = cVar.l;
        if (future == null || !future.isCancelled()) {
            Bitmap bitmap = cVar.k;
            if (bitmap != null) {
                bitmap.prepareToDraw();
            }
            this.l.add(cVar);
            a aVar = this.h;
            if (aVar.hasMessages(7)) {
                return;
            }
            aVar.sendEmptyMessageDelayed(7, 200L);
        }
    }

    public final void b(com.squareup.picasso.c cVar) {
        a aVar = this.h;
        aVar.sendMessage(aVar.obtainMessage(4, cVar));
    }

    public final void c(com.squareup.picasso.c cVar, boolean z) {
        cVar.b.getClass();
        this.d.remove(cVar.f);
        a(cVar);
    }
}
