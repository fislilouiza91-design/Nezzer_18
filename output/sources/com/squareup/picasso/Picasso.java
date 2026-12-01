package com.squareup.picasso;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.widget.ImageView;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import okio.ByteString;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class Picasso {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f48719h = new a(Looper.getMainLooper());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    public static volatile Picasso f48720i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<q> f48721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f48722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f48723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f48724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s f48725e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final WeakHashMap f48726f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final WeakHashMap f48727g;

    public enum LoadedFrom {
        MEMORY(-16711936),
        DISK(-16776961),
        NETWORK(-65536);

        final int debugColor;

        LoadedFrom(int i12) {
            this.debugColor = i12;
        }
    }

    public enum Priority {
        LOW,
        NORMAL,
        HIGH
    }

    public static class a extends Handler {
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i12 = message.what;
            if (i12 == 3) {
                ((com.squareup.picasso.a) message.obj).getClass();
                throw null;
            }
            if (i12 != 8) {
                if (i12 != 13) {
                    throw new AssertionError("Unknown handler message received: " + message.what);
                }
                List list = (List) message.obj;
                if (list.size() <= 0) {
                    return;
                }
                ((com.squareup.picasso.a) list.get(0)).getClass();
                throw null;
            }
            List list2 = (List) message.obj;
            int size = list2.size();
            for (int i13 = 0; i13 < size; i13++) {
                c cVar = (c) list2.get(i13);
                cVar.f48741b.getClass();
                com.squareup.picasso.a aVar = cVar.f48748i;
                ArrayList arrayList = cVar.f48749j;
                boolean z12 = (arrayList == null || arrayList.isEmpty()) ? false : true;
                if (aVar != null || z12) {
                    throw null;
                }
            }
        }
    }

    public static class b extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ReferenceQueue<Object> f48728a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a f48729b;

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Exception f48730a;

            public a(Exception exc) {
                this.f48730a = exc;
            }

            @Override // java.lang.Runnable
            public final void run() {
                throw new RuntimeException(this.f48730a);
            }
        }

        public b(ReferenceQueue referenceQueue, a aVar) {
            this.f48728a = referenceQueue;
            this.f48729b = aVar;
            setDaemon(true);
            setName("Picasso-refQueue");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            a aVar = this.f48729b;
            Process.setThreadPriority(10);
            while (true) {
                try {
                    com.squareup.picasso.a.C0396a c0396a = (com.squareup.picasso.a.C0396a) this.f48728a.remove(1000L);
                    Message messageObtainMessage = aVar.obtainMessage();
                    if (c0396a != null) {
                        messageObtainMessage.what = 3;
                        messageObtainMessage.obj = null;
                        aVar.sendMessage(messageObtainMessage);
                    } else {
                        messageObtainMessage.recycle();
                    }
                } catch (InterruptedException unused) {
                    return;
                } catch (Exception e12) {
                    aVar.post(new a(e12));
                    return;
                }
            }
        }
    }

    public Picasso(Context context, g gVar, j jVar, s sVar) {
        this.f48722b = context;
        this.f48723c = gVar;
        this.f48724d = jVar;
        ArrayList arrayList = new ArrayList(7);
        arrayList.add(new r(context));
        arrayList.add(new d(context));
        arrayList.add(new MediaStoreRequestHandler(context));
        arrayList.add(new e(context));
        arrayList.add(new com.squareup.picasso.b(context));
        arrayList.add(new h(context));
        l lVar = gVar.f48767c;
        arrayList.add(new NetworkRequestHandler());
        this.f48721a = Collections.unmodifiableList(arrayList);
        this.f48725e = sVar;
        this.f48726f = new WeakHashMap();
        this.f48727g = new WeakHashMap();
        new b(new ReferenceQueue(), f48719h).start();
    }

    public static Picasso d() {
        if (f48720i == null) {
            synchronized (Picasso.class) {
                try {
                    if (f48720i == null) {
                        Context context = PicassoProvider.context;
                        if (context == null) {
                            throw new IllegalStateException("context == null");
                        }
                        Context applicationContext = context.getApplicationContext();
                        l lVar = new l(applicationContext);
                        j jVar = new j(applicationContext);
                        n nVar = new n(3, 3, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new w.b());
                        s sVar = new s(jVar);
                        f48720i = new Picasso(applicationContext, new g(applicationContext, nVar, f48719h, lVar, jVar, sVar), jVar, sVar);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f48720i;
    }

    public final void a(Object obj) {
        ByteString byteString = w.f48829a;
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Method call should happen from the main thread.");
        }
        com.squareup.picasso.a aVar = (com.squareup.picasso.a) this.f48726f.remove(obj);
        if (aVar != null) {
            aVar.f48732b = true;
            g.a aVar2 = this.f48723c.f48772h;
            aVar2.sendMessage(aVar2.obtainMessage(2, aVar));
        }
        if (obj instanceof ImageView) {
            if (((f) this.f48727g.remove((ImageView) obj)) != null) {
                throw null;
            }
        }
    }

    public final void b(Bitmap bitmap, LoadedFrom loadedFrom, com.squareup.picasso.a aVar, Exception exc) {
        if (aVar.f48732b) {
            return;
        }
        if (!aVar.f48731a) {
            this.f48726f.remove(aVar.c());
        }
        if (bitmap == null) {
            aVar.b();
        } else {
            if (loadedFrom == null) {
                throw new AssertionError("LoadedFrom cannot be null.");
            }
            aVar.a(bitmap, loadedFrom);
        }
    }

    public final void c(com.squareup.picasso.a aVar) {
        Object objC = aVar.c();
        if (objC != null) {
            WeakHashMap weakHashMap = this.f48726f;
            if (weakHashMap.get(objC) != aVar) {
                a(objC);
                weakHashMap.put(objC, aVar);
            }
        }
        g.a aVar2 = this.f48723c.f48772h;
        aVar2.sendMessage(aVar2.obtainMessage(1, aVar));
    }
}
