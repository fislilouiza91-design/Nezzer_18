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
    public static final a h = new a(Looper.getMainLooper());

    @SuppressLint({"StaticFieldLeak"})
    public static volatile Picasso i = null;
    public final List<q> a;
    public final Context b;
    public final g c;
    public final j d;
    public final s e;
    public final WeakHashMap f;
    public final WeakHashMap g;

    public enum LoadedFrom {
        MEMORY(-16711936),
        DISK(-16776961),
        NETWORK(-65536);

        final int debugColor;

        LoadedFrom(int i) {
            this.debugColor = i;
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
            int i = message.what;
            if (i == 3) {
                ((com.squareup.picasso.a) message.obj).getClass();
                throw null;
            }
            if (i != 8) {
                if (i != 13) {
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
            for (int i2 = 0; i2 < size; i2++) {
                c cVar = (c) list2.get(i2);
                cVar.b.getClass();
                com.squareup.picasso.a aVar = cVar.i;
                ArrayList arrayList = cVar.j;
                boolean z = (arrayList == null || arrayList.isEmpty()) ? false : true;
                if (aVar != null || z) {
                    throw null;
                }
            }
        }
    }

    public static class b extends Thread {
        public final ReferenceQueue<Object> a;
        public final a b;

        public class a implements Runnable {
            public final /* synthetic */ Exception a;

            public a(Exception exc) {
                this.a = exc;
            }

            @Override // java.lang.Runnable
            public final void run() {
                throw new RuntimeException(this.a);
            }
        }

        public b(ReferenceQueue referenceQueue, a aVar) {
            this.a = referenceQueue;
            this.b = aVar;
            setDaemon(true);
            setName("Picasso-refQueue");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            a aVar = this.b;
            Process.setThreadPriority(10);
            while (true) {
                try {
                    com.squareup.picasso.a.C0051a c0051a = (com.squareup.picasso.a.C0051a) this.a.remove(1000L);
                    Message messageObtainMessage = aVar.obtainMessage();
                    if (c0051a != null) {
                        messageObtainMessage.what = 3;
                        messageObtainMessage.obj = null;
                        aVar.sendMessage(messageObtainMessage);
                    } else {
                        messageObtainMessage.recycle();
                    }
                } catch (InterruptedException unused) {
                    return;
                } catch (Exception e) {
                    aVar.post(new a(e));
                    return;
                }
            }
        }
    }

    public Picasso(Context context, g gVar, j jVar, s sVar) {
        this.b = context;
        this.c = gVar;
        this.d = jVar;
        ArrayList arrayList = new ArrayList(7);
        arrayList.add(new r(context));
        arrayList.add(new d(context));
        arrayList.add(new MediaStoreRequestHandler(context));
        arrayList.add(new e(context));
        arrayList.add(new com.squareup.picasso.b(context));
        arrayList.add(new h(context));
        l lVar = gVar.c;
        arrayList.add(new NetworkRequestHandler());
        this.a = Collections.unmodifiableList(arrayList);
        this.e = sVar;
        this.f = new WeakHashMap();
        this.g = new WeakHashMap();
        new b(new ReferenceQueue(), h).start();
    }

    public static Picasso d() {
        if (i == null) {
            synchronized (Picasso.class) {
                try {
                    if (i == null) {
                        Context context = PicassoProvider.context;
                        if (context == null) {
                            throw new IllegalStateException("context == null");
                        }
                        Context applicationContext = context.getApplicationContext();
                        l lVar = new l(applicationContext);
                        j jVar = new j(applicationContext);
                        n nVar = new n(3, 3, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new w.b());
                        s sVar = new s(jVar);
                        i = new Picasso(applicationContext, new g(applicationContext, nVar, h, lVar, jVar, sVar), jVar, sVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return i;
    }

    public final void a(Object obj) {
        ByteString byteString = w.a;
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Method call should happen from the main thread.");
        }
        com.squareup.picasso.a aVar = (com.squareup.picasso.a) this.f.remove(obj);
        if (aVar != null) {
            aVar.b = true;
            g.a aVar2 = this.c.h;
            aVar2.sendMessage(aVar2.obtainMessage(2, aVar));
        }
        if (obj instanceof ImageView) {
            if (((f) this.g.remove((ImageView) obj)) != null) {
                throw null;
            }
        }
    }

    public final void b(Bitmap bitmap, LoadedFrom loadedFrom, com.squareup.picasso.a aVar, Exception exc) {
        if (aVar.b) {
            return;
        }
        if (!aVar.a) {
            this.f.remove(aVar.c());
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
            WeakHashMap weakHashMap = this.f;
            if (weakHashMap.get(objC) != aVar) {
                a(objC);
                weakHashMap.put(objC, aVar);
            }
        }
        g.a aVar2 = this.c.h;
        aVar2.sendMessage(aVar2.obtainMessage(1, aVar));
    }
}
