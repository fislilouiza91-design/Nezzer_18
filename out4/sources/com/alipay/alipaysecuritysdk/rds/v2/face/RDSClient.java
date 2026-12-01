package com.alipay.alipaysecuritysdk.rds.v2.face;

import android.content.Context;
import com.alipay.alipaysecuritysdk.apdid.bridge.JNIBridge;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import java.util.HashMap;
import java.util.Map;
import o.b;
import org.json.JSONException;
import org.json.JSONObject;
import r.a;
import s.i;
import s.j;
import t.e;
import t.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class RDSClient {
    private static final String RDS_VERSION = "1";
    private static final String RDS_ZIP_VERSION = "2";
    private static Context context = null;
    private static boolean debug = false;
    private a manager;

    public static synchronized void enableLog() {
        debug = true;
    }

    public static Context getContext() {
        return context;
    }

    public static void init(final Context context2) {
        if (context2 == null) {
            return;
        }
        isDebug();
        q.a aVarA = q.a.a();
        aVarA.b.execute(new Runnable() { // from class: com.alipay.alipaysecuritysdk.rds.v2.face.RDSClient.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JNIBridge.getNativeProp(context2, "AD104", "");
                    JNIBridge.getNativeProp(context2, "AD107", "");
                } catch (Throwable th) {
                    b.e("SEC_SDK-rds", th);
                }
            }
        });
    }

    public static boolean isDebug() {
        return debug;
    }

    public static void setContext(Context context2) {
        context = context2;
    }

    public synchronized void onControlClick(String str, String str2) {
        a aVar = this.manager;
        if (aVar != null) {
            i iVar = aVar.f;
            synchronized (iVar) {
                try {
                    String strB = i.b(str, str2);
                    iVar.c.incrementAndGet();
                    s.a aVar2 = iVar.f;
                    if (aVar2 != null) {
                        if (aVar2 instanceof t.a) {
                            iVar.e.b("", 0.0d, false);
                        } else {
                            t.a aVar3 = new t.a(str, str2, strB, iVar.d.incrementAndGet());
                            synchronized (aVar3) {
                                HashMap map = new HashMap();
                                map.put("t", String.valueOf(System.currentTimeMillis()));
                                aVar3.b.add(map);
                            }
                            iVar.e.a.add(aVar3);
                            iVar.f = aVar3;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            b.c("SEC_SDK-rds", "onControlClick manager is null");
        }
    }

    public synchronized void onGetFocus(String str, String str2) {
        try {
            a aVar = this.manager;
            if (aVar != null) {
                aVar.a(str, str2, true);
            } else {
                b.c("SEC_SDK-rds", "onGetFocus manager is null");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void onKeyDown(String str, String str2, String str3) {
        try {
            a aVar = this.manager;
            if (aVar != null) {
                i iVar = aVar.f;
                synchronized (iVar) {
                    try {
                        String strB = i.b(str, str2);
                        iVar.c.incrementAndGet();
                        s.a aVar2 = iVar.f;
                        if (aVar2 != null) {
                            if (aVar2 instanceof t.b) {
                                iVar.e.b(str3, 0.0d, false);
                            } else {
                                t.b bVar = new t.b(str, str2, strB, iVar.d.incrementAndGet());
                                bVar.b(str3);
                                iVar.e.a.add(bVar);
                                iVar.f = bVar;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else {
                b.c("SEC_SDK-rds", "onKeyDown manager is null");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void onLostFocus(String str, String str2) {
        try {
            a aVar = this.manager;
            if (aVar != null) {
                aVar.a(str, str2, false);
            } else {
                b.c("SEC_SDK-rds", "onLostFocus manager is null");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public synchronized boolean onPage(Context context2, Map<String, String> map, boolean z) {
        String str;
        e eVar;
        if (context2 == null) {
            return false;
        }
        setContext(context2);
        String str2 = "";
        String str3 = "";
        try {
            APSecuritySdk.TokenResult tokenResult = APSecuritySdk.getInstance(context2).getTokenResult();
            if (tokenResult == null) {
                String str4 = str2;
                String str5 = str3;
                String str6 = map.get(DictionaryKeys.V2_UMID);
                String str7 = map.get("utdid");
                String str8 = map.get("tid");
                String str9 = map.get(DictionaryKeys.V2_APPVER);
                String str10 = map.get(DictionaryKeys.V2_USER);
                String str11 = map.get(DictionaryKeys.V2_APPNAME);
                String str12 = map.get("appkey");
                String str13 = map.get(DictionaryKeys.V2_PACKAGENAME);
                String str14 = map.get(DictionaryKeys.V2_PAGENAME);
                str = map.get(DictionaryKeys.V2_REFPAGENAME);
                a aVar = new a(context2, str4, str6, str7, str8, str5, str9, str10, str11, str12, str13, z);
                this.manager = aVar;
                i iVar = aVar.f;
                iVar.c.incrementAndGet();
                eVar = new e(str14, iVar.d.incrementAndGet());
                synchronized (eVar) {
                    HashMap map2 = new HashMap();
                    map2.put("pr", str);
                    map2.put("t", String.valueOf(System.currentTimeMillis()));
                    eVar.b.add(map2);
                    iVar.e.a.add(eVar);
                    iVar.f = eVar;
                    return true;
                }
            }
            str2 = tokenResult.apdid;
            str3 = tokenResult.apdidToken;
            String str15 = str2;
            String str16 = str3;
            String str17 = map.get(DictionaryKeys.V2_UMID);
            String str18 = map.get("utdid");
            String str19 = map.get("tid");
            String str20 = map.get(DictionaryKeys.V2_APPVER);
            String str110 = map.get(DictionaryKeys.V2_USER);
            String str111 = map.get(DictionaryKeys.V2_APPNAME);
            String str112 = map.get("appkey");
            String str113 = map.get(DictionaryKeys.V2_PACKAGENAME);
            String str114 = map.get(DictionaryKeys.V2_PAGENAME);
            str = map.get(DictionaryKeys.V2_REFPAGENAME);
            a aVar2 = new a(context2, str15, str17, str18, str19, str16, str20, str110, str111, str112, str113, z);
            this.manager = aVar2;
            i iVar2 = aVar2.f;
            iVar2.c.incrementAndGet();
            eVar = new e(str114, iVar2.d.incrementAndGet());
            synchronized (eVar) {
                HashMap map3 = new HashMap();
                map3.put("pr", str);
                map3.put("t", String.valueOf(System.currentTimeMillis()));
                eVar.b.add(map3);
            }
            iVar2.e.a.add(eVar);
            iVar2.f = eVar;
            return true;
        } catch (Throwable th) {
            b.e("SEC_SDK-rds", th);
        }
        throw th;
    }

    public synchronized String onPageEnd(Context context2, String str) {
        return onPageEndAndZip(context2, str, false);
    }

    public synchronized String onPageEndAndZip(Context context2, String str) {
        return onPageEndAndZip(context2, str, true);
    }

    public synchronized void onTouchScreen(String str, String str2, double d, double d2) {
        try {
            a aVar = this.manager;
            if (aVar != null) {
                i iVar = aVar.f;
                iVar.getClass();
                String strB = i.b(str, str2);
                iVar.c.incrementAndGet();
                s.a aVar2 = iVar.f;
                if (aVar2 != null) {
                    if (aVar2 instanceof f) {
                        iVar.e.b("", d, false);
                    } else {
                        f fVar = new f(str, str2, strB, iVar.d.incrementAndGet());
                        fVar.b(d);
                        iVar.e.a.add(fVar);
                        iVar.f = fVar;
                    }
                }
            } else {
                b.c("SEC_SDK-rds", "onTouchScreen manager is null");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private String onPageEndAndZip(Context context2, String str, boolean z) {
        String str2;
        a aVar = this.manager;
        if (aVar == null) {
            b.c("SEC_SDK-rds", "onPageEndAndZip manager is null");
            return null;
        }
        aVar.g.a.put(DictionaryKeys.V2_USER, str);
        i iVar = this.manager.f;
        Integer numValueOf = Integer.valueOf(iVar.c.get());
        if (iVar.f != null) {
            iVar.a.put("num", String.valueOf(numValueOf));
            iVar.f = null;
        }
        if (getContext() == null) {
            return null;
        }
        a aVar2 = this.manager;
        s.b bVar = aVar2.a;
        bVar.getClass();
        bVar.a.put("sensor", aVar2.e);
        j jVar = aVar2.g;
        jVar.getClass();
        jVar.a.put("ua", aVar2.f);
        s.e eVar = aVar2.d;
        eVar.getClass();
        eVar.b = aVar2.c;
        eVar.c = aVar2.b;
        eVar.d = jVar;
        HashMap map = eVar.a;
        map.put("dev", bVar);
        map.put("loc", eVar.b);
        map.put("env", eVar.c);
        map.put("usr", eVar.d);
        String string = eVar.b().toString();
        String str3 = z ? "2" : "1";
        try {
            str2 = new String(JNIBridge.zipAndEncryptData(getContext(), string), "UTF-8");
        } catch (Throwable th) {
            b.e("SEC_SDK-rds", th);
            str2 = "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("version", str3);
            jSONObject.put("data", str2);
            jSONObject.toString();
            return jSONObject.toString();
        } catch (JSONException e) {
            b.e("SEC_SDK-rds", e);
            return "";
        }
    }

    public synchronized void onLostFocus(String str, String str2, boolean z) {
        try {
            a aVar = this.manager;
            if (aVar != null) {
                aVar.a(str, str2, z);
            } else {
                b.c("SEC_SDK-rds", "onLostFocus manager is null");
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
