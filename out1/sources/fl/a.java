package fl;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ExecutorService f13388g = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cl.e f13389a = cl.e.a.f4763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final cl.c f13390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f13391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final cl.d<cl.b> f13392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13393e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13394f;

    /* JADX INFO: renamed from: fl.a$a, reason: collision with other inner class name */
    public class RunnableC0119a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f13395a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f13396b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f13397c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f13398d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Context f13399e;

        public RunnableC0119a(String str, String str2, int i10, String str3, Context context) {
            this.f13395a = str;
            this.f13396b = str2;
            this.f13397c = i10;
            this.f13398d = str3;
            this.f13399e = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String str;
            a aVar = a.this;
            cl.c cVar = aVar.f13390b;
            cVar.getClass();
            StringBuilder sb2 = new StringBuilder();
            String str2 = this.f13395a;
            sb2.append(str2);
            String str3 = this.f13396b;
            sb2.append(str3);
            String string = sb2.toString();
            HashMap map = cVar.f4749a;
            cl.c.a aVar2 = (cl.c.a) map.get(string);
            if (aVar2 == null) {
                aVar2 = new cl.c.a(str2, str3);
                map.put(string, aVar2);
            }
            String strValueOf = String.valueOf(this.f13397c);
            if (strValueOf == null || (str = this.f13398d) == null) {
                throw new IllegalArgumentException();
            }
            HashMap map2 = aVar2.f4750a;
            StringBuilder sb3 = (StringBuilder) map2.get(strValueOf);
            if (sb3 == null) {
                map2.put(strValueOf, new StringBuilder(str));
            } else {
                sb3.append((char) 1);
                sb3.append(str);
            }
            int length = str.length() + aVar2.f4751b;
            aVar2.f4751b = length;
            int i10 = aVar2.f4754e + 1;
            aVar2.f4754e = i10;
            cl.e eVar = aVar.f13389a;
            int i11 = eVar.f4758a;
            if (i11 <= 0 || i11 > 1048576) {
                i11 = 40960;
            }
            if (length < i11) {
                int i12 = eVar.f4762e;
                if (i12 <= 0 || i12 > 500) {
                    i12 = 50;
                }
                if (i10 < i12) {
                    return;
                }
            }
            a.a(aVar, aVar2, this.f13399e);
            cl.c cVar2 = aVar.f13390b;
            cVar2.getClass();
        }
    }

    public a() {
        cl.c cVar = new cl.c();
        cVar.f4749a = new HashMap();
        this.f13390b = cVar;
        h hVar = new h();
        hVar.f13411a = new h.c();
        this.f13391c = hVar;
        this.f13392d = new cl.d<>();
        this.f13393e = 0;
        this.f13394f = 0;
    }

    public static void a(a aVar, cl.c.a aVar2, Context context) {
        byte[] bArrA;
        aVar.getClass();
        String str = aVar2.f4752c;
        HashMap map = new HashMap();
        for (Map.Entry entry : aVar2.f4750a.entrySet()) {
            map.put(entry.getKey(), ((StringBuilder) entry.getValue()).toString());
        }
        try {
            bArrA = el.a.a(context, str, map);
        } catch (Exception e10) {
            e10.printStackTrace();
            bArrA = null;
        }
        if (bArrA != null) {
            aVar.f13391c.a(new cl.b(aVar2.f4754e, aVar2.f4752c, bArrA, aVar2.f4753d), new b(aVar));
        }
    }

    public final boolean b(Context context, String str, String str2, String str3, int i10) {
        float fNextFloat = hl.f.f13841a.nextFloat();
        String strValueOf = String.valueOf(i10);
        cl.e eVar = this.f13389a;
        Float f10 = (Float) eVar.f4760c.get(strValueOf);
        if (fNextFloat >= (f10 != null ? Math.min(f10.floatValue(), eVar.f4759b) : Math.min(1.0f, eVar.f4759b))) {
            return false;
        }
        f13388g.execute(new RunnableC0119a(str, str2, i10, str3, context));
        return true;
    }
}
