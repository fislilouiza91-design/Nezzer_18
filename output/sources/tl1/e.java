package tl1;

import android.content.Context;
import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e extends sl1.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f69451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f69452d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile l f69453e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f69454f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public rl1.b f69455g = rl1.b.f67528b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f69456h = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile g f69457i;

    public e(Context context, String str) {
        this.f69451c = context;
        this.f69452d = str;
    }

    @Override // rl1.e
    public final rl1.b a() {
        rl1.b bVar = this.f69455g;
        rl1.b bVar2 = rl1.b.f67528b;
        if (bVar == null) {
            this.f69455g = bVar2;
        }
        if (this.f69455g == bVar2 && this.f69453e == null) {
            d();
        }
        rl1.b bVar3 = this.f69455g;
        return bVar3 == null ? bVar2 : bVar3;
    }

    public final void d() {
        if (this.f69453e == null) {
            synchronized (this.f69454f) {
                try {
                    if (this.f69453e == null) {
                        this.f69453e = new l(this.f69451c, this.f69452d);
                        this.f69457i = new g(this.f69453e);
                    }
                    if (this.f69455g == rl1.b.f67528b && this.f69453e != null) {
                        this.f69455g = b.b(this.f69453e.a("/region", null), this.f69453e.a("/agcgw/url", null));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // rl1.e
    public final Context getContext() {
        return this.f69451c;
    }

    @Override // rl1.e
    public final String getIdentifier() {
        return "DEFAULT_INSTANCE";
    }

    @Override // rl1.e
    public final String getString(String str) {
        rl1.f.a aVar;
        if (this.f69453e == null) {
            d();
        }
        int i12 = 0;
        if (str.length() > 0) {
            while (str.charAt(i12) == '/') {
                i12++;
            }
        }
        String str2 = MMYYInputEditText.Separator + str.substring(i12);
        String str3 = (String) this.f69456h.get(str2);
        if (str3 != null) {
            return str3;
        }
        HashMap map = rl1.f.f67534a;
        String strA = (map.containsKey(str2) && (aVar = (rl1.f.a) map.get(str2)) != null) ? aVar.a(this) : null;
        if (strA != null) {
            return strA;
        }
        String strA2 = this.f69453e.a(str2, null);
        return g.b(strA2) ? this.f69457i.a(strA2) : strA2;
    }
}
