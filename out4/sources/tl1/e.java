package tl1;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e extends sl1.a {
    public final Context c;
    public final String d;
    public volatile l e;
    public final Object f = new Object();
    public rl1.b g = rl1.b.b;
    public final HashMap h = new HashMap();
    public volatile g i;

    public e(Context context, String str) {
        this.c = context;
        this.d = str;
    }

    @Override // rl1.e
    public final rl1.b a() {
        rl1.b bVar = this.g;
        rl1.b bVar2 = rl1.b.b;
        if (bVar == null) {
            this.g = bVar2;
        }
        if (this.g == bVar2 && this.e == null) {
            d();
        }
        rl1.b bVar3 = this.g;
        return bVar3 == null ? bVar2 : bVar3;
    }

    public final void d() {
        if (this.e == null) {
            synchronized (this.f) {
                try {
                    if (this.e == null) {
                        this.e = new l(this.c, this.d);
                        this.i = new g(this.e);
                    }
                    if (this.g == rl1.b.b && this.e != null) {
                        this.g = b.b(this.e.a("/region", null), this.e.a("/agcgw/url", null));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // rl1.e
    public final Context getContext() {
        return this.c;
    }

    @Override // rl1.e
    public final String getIdentifier() {
        return "DEFAULT_INSTANCE";
    }

    @Override // rl1.e
    public final String getString(String str) {
        rl1.f.a aVar;
        if (this.e == null) {
            d();
        }
        int i = 0;
        if (str.length() > 0) {
            while (str.charAt(i) == '/') {
                i++;
            }
        }
        String str2 = "/" + str.substring(i);
        String str3 = (String) this.h.get(str2);
        if (str3 != null) {
            return str3;
        }
        HashMap map = rl1.f.a;
        String strA = (map.containsKey(str2) && (aVar = (rl1.f.a) map.get(str2)) != null) ? aVar.a(this) : null;
        if (strA != null) {
            return strA;
        }
        String strA2 = this.e.a(str2, null);
        return g.b(strA2) ? this.i.a(strA2) : strA2;
    }
}
