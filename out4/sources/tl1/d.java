package tl1;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements rl1.e {
    public final String a;
    public final Context b;
    public final String c;
    public final rl1.b d;
    public final f e;
    public final g f;
    public final HashMap g;
    public final ArrayList h;
    public final HashMap i = new HashMap();

    public d(Context context, InputStream inputStream, HashMap map, ArrayList arrayList) {
        context = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.b = context;
        String packageName = context.getPackageName();
        this.c = packageName;
        if (inputStream != null) {
            this.e = new i(inputStream, packageName);
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        } else {
            this.e = new l(context, packageName);
        }
        this.f = new g(this.e);
        this.d = b.b(this.e.a("/region", null), this.e.a("/agcgw/url", null));
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            map2.put(b.a((String) entry.getKey()), entry.getValue());
        }
        this.g = map2;
        this.h = arrayList;
        this.a = String.valueOf(("{packageName='" + this.c + "', routePolicy=" + this.d + ", reader=" + this.e.toString().hashCode() + ", customConfigMap=" + new JSONObject(map2).toString().hashCode() + '}').hashCode());
    }

    @Override // rl1.e
    public final rl1.b a() {
        rl1.b bVar = this.d;
        return bVar == null ? rl1.b.b : bVar;
    }

    @Override // rl1.e
    public final Context getContext() {
        return this.b;
    }

    @Override // rl1.e
    public final String getIdentifier() {
        return this.a;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    @Override // rl1.e
    public final String getString(String str) {
        String strA;
        if (str == null) {
            return null;
        }
        String strA2 = b.a(str);
        String str2 = (String) this.g.get(strA2);
        if (str2 != null) {
            return str2;
        }
        HashMap map = rl1.f.a;
        if (map.containsKey(strA2)) {
            HashMap map2 = this.i;
            if (map2.containsKey(strA2)) {
                strA = (String) map2.get(strA2);
            } else {
                rl1.f.a aVar = (rl1.f.a) map.get(strA2);
                if (aVar == null) {
                    strA = null;
                } else {
                    strA = aVar.a(this);
                    map2.put(strA2, strA);
                }
            }
        } else {
            strA = null;
        }
        if (strA != null) {
            return strA;
        }
        String strA3 = this.e.a(strA2, null);
        return g.b(strA3) ? this.f.a(strA3) : strA3;
    }
}
