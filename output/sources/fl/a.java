package fl;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ExecutorService f52863g = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cl.e f52864a = cl.e.a.f6799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final cl.c f52865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f52866c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final cl.d<cl.b> f52867d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f52868e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f52869f;

    /* JADX INFO: renamed from: fl.a$a, reason: collision with other inner class name */
    public class RunnableC0538a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f52870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f52871b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f52872c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f52873d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Context f52874e;

        public RunnableC0538a(String str, String str2, int i12, String str3, Context context) {
            this.f52870a = str;
            this.f52871b = str2;
            this.f52872c = i12;
            this.f52873d = str3;
            this.f52874e = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String str;
            a aVar = a.this;
            cl.c cVar = aVar.f52865b;
            cVar.getClass();
            StringBuilder sb2 = new StringBuilder();
            String str2 = this.f52870a;
            sb2.append(str2);
            String str3 = this.f52871b;
            sb2.append(str3);
            String string = sb2.toString();
            HashMap map = cVar.f6785a;
            cl.c.a aVar2 = (cl.c.a) map.get(string);
            if (aVar2 == null) {
                aVar2 = new cl.c.a(str2, str3);
                map.put(string, aVar2);
            }
            String strValueOf = String.valueOf(this.f52872c);
            if (strValueOf == null || (str = this.f52873d) == null) {
                throw new IllegalArgumentException();
            }
            HashMap map2 = aVar2.f6786a;
            StringBuilder sb3 = (StringBuilder) map2.get(strValueOf);
            if (sb3 == null) {
                map2.put(strValueOf, new StringBuilder(str));
            } else {
                sb3.append((char) 1);
                sb3.append(str);
            }
            int length = str.length() + aVar2.f6787b;
            aVar2.f6787b = length;
            int i12 = aVar2.f6790e + 1;
            aVar2.f6790e = i12;
            cl.e eVar = aVar.f52864a;
            int i13 = eVar.f6794a;
            if (i13 <= 0 || i13 > 1048576) {
                i13 = 40960;
            }
            if (length < i13) {
                int i14 = eVar.f6798e;
                if (i14 <= 0 || i14 > 500) {
                    i14 = 50;
                }
                if (i12 < i14) {
                    return;
                }
            }
            a.a(aVar, aVar2, this.f52874e);
            cl.c cVar2 = aVar.f52865b;
            cVar2.getClass();
        }
    }

    public a() {
        cl.c cVar = new cl.c();
        cVar.f6785a = new HashMap();
        this.f52865b = cVar;
        h hVar = new h();
        hVar.f52886a = new h.c();
        this.f52866c = hVar;
        this.f52867d = new cl.d<>();
        this.f52868e = 0;
        this.f52869f = 0;
    }

    public static void a(a aVar, cl.c.a aVar2, Context context) {
        byte[] bArrA;
        aVar.getClass();
        String str = aVar2.f6788c;
        HashMap map = new HashMap();
        for (Map.Entry entry : aVar2.f6786a.entrySet()) {
            map.put(entry.getKey(), ((StringBuilder) entry.getValue()).toString());
        }
        try {
            bArrA = el.a.a(context, str, map);
        } catch (Exception e12) {
            e12.printStackTrace();
            bArrA = null;
        }
        if (bArrA != null) {
            aVar.f52866c.a(new cl.b(aVar2.f6790e, aVar2.f6788c, bArrA, aVar2.f6789d), new b(aVar));
        }
    }

    public final boolean b(Context context, String str, String str2, String str3, int i12) {
        float fNextFloat = hl.f.f55064a.nextFloat();
        String strValueOf = String.valueOf(i12);
        cl.e eVar = this.f52864a;
        Float f12 = (Float) eVar.f6796c.get(strValueOf);
        if (fNextFloat >= (f12 != null ? Math.min(f12.floatValue(), eVar.f6795b) : Math.min(1.0f, eVar.f6795b))) {
            return false;
        }
        f52863g.execute(new RunnableC0538a(str, str2, i12, str3, context));
        return true;
    }
}
