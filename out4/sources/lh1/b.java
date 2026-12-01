package lh1;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.Log;
import androidx.annotation.Nullable;
import com.aliexpress.module.navigation.ahe.n;
import com.google.android.datatransport.cct.internal.ClientInfo;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo;
import com.google.android.datatransport.cct.internal.QosTier;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.taobao.accs.common.Constants;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import mh1.c;
import nh1.h;
import nh1.l;
import nh1.m;
import oh1.k;
import rk1.d;
import rk1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements k {
    public final d a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final vh1.a e;
    public final vh1.a f;
    public final int g;

    public static final class a {
        public final URL a;
        public final c b;

        @Nullable
        public final String c;

        public a(URL url, c cVar, @Nullable String str) {
            this.a = url;
            this.b = cVar;
            this.c = str;
        }
    }

    /* JADX INFO: renamed from: lh1.b$b, reason: collision with other inner class name */
    public static final class C0097b {
        public final int a;

        @Nullable
        public final URL b;
        public final long c;

        public C0097b(int i, @Nullable URL url, long j) {
            this.a = i;
            this.b = url;
            this.c = j;
        }
    }

    public b(Context context, vh1.a aVar, vh1.a aVar2) {
        e eVar = new e();
        com.google.android.datatransport.cct.internal.a.a.configure(eVar);
        eVar.d = true;
        this.a = new d(eVar);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = c(lh1.a.c);
        this.e = aVar2;
        this.f = aVar;
        this.g = 130000;
    }

    public static URL c(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(android.taobao.windvane.embed.a.c("Invalid url: ", str), e);
        }
    }

    @Override // oh1.k
    public final com.google.android.datatransport.runtime.backends.a a(oh1.a aVar) {
        String str;
        C0097b c0097bA;
        Integer numValueOf;
        String str2;
        mh1.d.a aVar2;
        HashMap map = new HashMap();
        for (m mVar : aVar.a) {
            String strG = mVar.g();
            if (map.containsKey(strG)) {
                ((List) map.get(strG)).add(mVar);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(mVar);
                map.put(strG, arrayList);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            m mVar2 = (m) ((List) entry.getValue()).get(0);
            QosTier qosTier = QosTier.DEFAULT;
            long jC = this.f.c();
            long jC2 = this.e.c();
            com.google.android.datatransport.cct.internal.b bVar = new com.google.android.datatransport.cct.internal.b(ClientInfo.ClientType.ANDROID_FIREBASE, new mh1.b(Integer.valueOf(mVar2.f("sdk-version")), mVar2.a(Constants.KEY_MODEL), mVar2.a("hardware"), mVar2.a("device"), mVar2.a("product"), mVar2.a("os-uild"), mVar2.a("manufacturer"), mVar2.a("fingerprint"), mVar2.a("locale"), mVar2.a("country"), mVar2.a("mcc_mnc"), mVar2.a("application_build")));
            try {
                str2 = null;
                numValueOf = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
            } catch (NumberFormatException unused) {
                numValueOf = null;
                str2 = (String) entry.getKey();
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = ((List) entry.getValue()).iterator();
            while (it2.hasNext()) {
                m mVar3 = (m) it2.next();
                l lVarD = mVar3.d();
                kh1.b bVar2 = lVarD.a;
                Iterator it3 = it;
                Iterator it4 = it2;
                boolean zEquals = bVar2.equals(new kh1.b("proto"));
                byte[] bArr = lVarD.b;
                if (zEquals) {
                    aVar2 = new mh1.d.a();
                    aVar2.d = bArr;
                } else {
                    if (bVar2.equals(new kh1.b("json"))) {
                        String str3 = new String(bArr, Charset.forName("UTF-8"));
                        mh1.d.a aVar3 = new mh1.d.a();
                        aVar3.e = str3;
                        aVar2 = aVar3;
                    } else if (Log.isLoggable(qh1.a.b("CctTransportBackend"), 5)) {
                        bVar2.toString();
                    }
                    it = it3;
                    it2 = it4;
                }
                aVar2.a = Long.valueOf(mVar3.e());
                aVar2.c = Long.valueOf(mVar3.h());
                String str4 = mVar3.b().get("tz-offset");
                aVar2.f = Long.valueOf(str4 == null ? 0L : Long.valueOf(str4).longValue());
                aVar2.g = new com.google.android.datatransport.cct.internal.c(NetworkConnectionInfo.NetworkType.forNumber(mVar3.f("net-type")), NetworkConnectionInfo.MobileSubtype.forNumber(mVar3.f("mobile-subtype")));
                if (mVar3.c() != null) {
                    aVar2.b = mVar3.c();
                }
                String strB = aVar2.a == null ? " eventTimeMs" : "";
                if (aVar2.c == null) {
                    strB = strB.concat(" eventUptimeMs");
                }
                if (aVar2.f == null) {
                    strB = android.taobao.windvane.jsbridge.api.d.b(strB, " timezoneOffsetSeconds");
                }
                if (!strB.isEmpty()) {
                    throw new IllegalStateException("Missing required properties:".concat(strB));
                }
                arrayList3.add(new mh1.d(aVar2.a.longValue(), aVar2.b, aVar2.c.longValue(), aVar2.d, aVar2.e, aVar2.f.longValue(), aVar2.g));
                it = it3;
                it2 = it4;
            }
            arrayList2.add(new mh1.e(jC, jC2, bVar, numValueOf, str2, arrayList3, qosTier));
            it = it;
        }
        c cVar = new c(arrayList2);
        byte[] bArr2 = aVar.b;
        URL urlC = this.d;
        if (bArr2 != null) {
            try {
                lh1.a aVarA = lh1.a.a(bArr2);
                str = aVarA.b;
                if (str == null) {
                    str = null;
                }
                String str5 = aVarA.a;
                if (str5 != null) {
                    urlC = c(str5);
                }
            } catch (IllegalArgumentException unused2) {
                return new com.google.android.datatransport.runtime.backends.a(BackendResponse.Status.FATAL_ERROR, -1L);
            }
        } else {
            str = null;
        }
        try {
            a aVar4 = new a(urlC, cVar, str);
            n nVar = new n(this);
            int i = 5;
            do {
                c0097bA = nVar.a(aVar4);
                URL url = c0097bA.b;
                if (url != null) {
                    qh1.a.a("CctTransportBackend", "Following redirect to: %s", url);
                    aVar4 = new a(url, aVar4.b, aVar4.c);
                } else {
                    aVar4 = null;
                }
                if (aVar4 == null) {
                    break;
                }
                i--;
            } while (i >= 1);
            int i2 = c0097bA.a;
            if (i2 == 200) {
                return new com.google.android.datatransport.runtime.backends.a(BackendResponse.Status.OK, c0097bA.c);
            }
            if (i2 < 500 && i2 != 404) {
                return i2 == 400 ? new com.google.android.datatransport.runtime.backends.a(BackendResponse.Status.INVALID_PAYLOAD, -1L) : new com.google.android.datatransport.runtime.backends.a(BackendResponse.Status.FATAL_ERROR, -1L);
            }
            return new com.google.android.datatransport.runtime.backends.a(BackendResponse.Status.TRANSIENT_ERROR, -1L);
        } catch (IOException unused3) {
            qh1.a.b("CctTransportBackend");
            return new com.google.android.datatransport.runtime.backends.a(BackendResponse.Status.TRANSIENT_ERROR, -1L);
        }
    }

    @Override // oh1.k
    public final h b(h hVar) {
        int subtype;
        NetworkInfo activeNetworkInfo = this.b.getActiveNetworkInfo();
        h.a aVarI = hVar.i();
        int i = Build.VERSION.SDK_INT;
        HashMap map = aVarI.f;
        if (map == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map.put("sdk-version", String.valueOf(i));
        aVarI.a(Constants.KEY_MODEL, Build.MODEL);
        aVarI.a("hardware", Build.HARDWARE);
        aVarI.a("device", Build.DEVICE);
        aVarI.a("product", Build.PRODUCT);
        aVarI.a("os-uild", Build.ID);
        aVarI.a("manufacturer", Build.MANUFACTURER);
        aVarI.a("fingerprint", Build.FINGERPRINT);
        Calendar.getInstance();
        long offset = TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
        HashMap map2 = aVarI.f;
        if (map2 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map2.put("tz-offset", String.valueOf(offset));
        int value = activeNetworkInfo == null ? NetworkConnectionInfo.NetworkType.NONE.getValue() : activeNetworkInfo.getType();
        HashMap map3 = aVarI.f;
        if (map3 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map3.put("net-type", String.valueOf(value));
        int i2 = -1;
        if (activeNetworkInfo == null) {
            subtype = NetworkConnectionInfo.MobileSubtype.UNKNOWN_MOBILE_SUBTYPE.getValue();
        } else {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                subtype = NetworkConnectionInfo.MobileSubtype.COMBINED.getValue();
            } else if (NetworkConnectionInfo.MobileSubtype.forNumber(subtype) == null) {
                subtype = 0;
            }
        }
        HashMap map4 = aVarI.f;
        if (map4 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map4.put("mobile-subtype", String.valueOf(subtype));
        aVarI.a("country", Locale.getDefault().getCountry());
        aVarI.a("locale", Locale.getDefault().getLanguage());
        Context context = this.c;
        aVarI.a("mcc_mnc", ((TelephonyManager) context.getSystemService("phone")).getSimOperator());
        try {
            i2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            qh1.a.b("CctTransportBackend");
        }
        aVarI.a("application_build", Integer.toString(i2));
        return aVarI.b();
    }
}
