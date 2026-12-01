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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f69442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f69443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f69444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final rl1.b f69445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f69446e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f69447f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f69448g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f69449h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f69450i = new HashMap();

    public d(Context context, InputStream inputStream, HashMap map, ArrayList arrayList) {
        context = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f69443b = context;
        String packageName = context.getPackageName();
        this.f69444c = packageName;
        if (inputStream != null) {
            this.f69446e = new i(inputStream, packageName);
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        } else {
            this.f69446e = new l(context, packageName);
        }
        this.f69447f = new g(this.f69446e);
        this.f69445d = b.b(this.f69446e.a("/region", null), this.f69446e.a("/agcgw/url", null));
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            map2.put(b.a((String) entry.getKey()), entry.getValue());
        }
        this.f69448g = map2;
        this.f69449h = arrayList;
        this.f69442a = String.valueOf(("{packageName='" + this.f69444c + "', routePolicy=" + this.f69445d + ", reader=" + this.f69446e.toString().hashCode() + ", customConfigMap=" + new JSONObject(map2).toString().hashCode() + '}').hashCode());
    }

    @Override // rl1.e
    public final rl1.b a() {
        rl1.b bVar = this.f69445d;
        return bVar == null ? rl1.b.f67528b : bVar;
    }

    @Override // rl1.e
    public final Context getContext() {
        return this.f69443b;
    }

    @Override // rl1.e
    public final String getIdentifier() {
        return this.f69442a;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    @Override // rl1.e
    public final String getString(String str) {
        String strA;
        if (str == null) {
            return null;
        }
        String strA2 = b.a(str);
        String str2 = (String) this.f69448g.get(strA2);
        if (str2 != null) {
            return str2;
        }
        HashMap map = rl1.f.f67534a;
        if (map.containsKey(strA2)) {
            HashMap map2 = this.f69450i;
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
        String strA3 = this.f69446e.a(strA2, null);
        return g.b(strA3) ? this.f69447f.a(strA3) : strA3;
    }
}
