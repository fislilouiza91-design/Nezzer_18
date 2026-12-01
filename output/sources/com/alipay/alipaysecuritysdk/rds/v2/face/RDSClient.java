package com.alipay.alipaysecuritysdk.rds.v2.face;

import android.content.Context;
import com.ahe.jscore.sdk.env.EnvManager;
import com.alibaba.global.payment.ui.widgets.TextInputWithPrefixSelectLayout;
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
        aVarA.f66074b.execute(new Runnable() { // from class: com.alipay.alipaysecuritysdk.rds.v2.face.RDSClient.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JNIBridge.getNativeProp(context2, "AD104", "");
                    JNIBridge.getNativeProp(context2, "AD107", "");
                } catch (Throwable th2) {
                    b.e("SEC_SDK-rds", th2);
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
            i iVar = aVar.f66963f;
            synchronized (iVar) {
                try {
                    String strB = i.b(str, str2);
                    iVar.f67792c.incrementAndGet();
                    s.a aVar2 = iVar.f67795f;
                    if (aVar2 != null) {
                        if (aVar2 instanceof t.a) {
                            iVar.f67794e.b("", 0.0d, false);
                        } else {
                            t.a aVar3 = new t.a(str, str2, strB, iVar.f67793d.incrementAndGet());
                            synchronized (aVar3) {
                                HashMap map = new HashMap();
                                map.put("t", String.valueOf(System.currentTimeMillis()));
                                aVar3.f68649b.add(map);
                            }
                            iVar.f67794e.f68656a.add(aVar3);
                            iVar.f67795f = aVar3;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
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
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void onKeyDown(String str, String str2, String str3) {
        try {
            a aVar = this.manager;
            if (aVar != null) {
                i iVar = aVar.f66963f;
                synchronized (iVar) {
                    try {
                        String strB = i.b(str, str2);
                        iVar.f67792c.incrementAndGet();
                        s.a aVar2 = iVar.f67795f;
                        if (aVar2 != null) {
                            if (aVar2 instanceof t.b) {
                                iVar.f67794e.b(str3, 0.0d, false);
                            } else {
                                t.b bVar = new t.b(str, str2, strB, iVar.f67793d.incrementAndGet());
                                bVar.b(str3);
                                iVar.f67794e.f68656a.add(bVar);
                                iVar.f67795f = bVar;
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } else {
                b.c("SEC_SDK-rds", "onKeyDown manager is null");
            }
        } catch (Throwable th3) {
            throw th3;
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
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public synchronized boolean onPage(Context context2, Map<String, String> map, boolean z12) {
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
                a aVar = new a(context2, str4, str6, str7, str8, str5, str9, str10, str11, str12, str13, z12);
                this.manager = aVar;
                i iVar = aVar.f66963f;
                iVar.f67792c.incrementAndGet();
                eVar = new e(str14, iVar.f67793d.incrementAndGet());
                synchronized (eVar) {
                    HashMap map2 = new HashMap();
                    map2.put("pr", str);
                    map2.put("t", String.valueOf(System.currentTimeMillis()));
                    eVar.f68659b.add(map2);
                    iVar.f67794e.f68656a.add(eVar);
                    iVar.f67795f = eVar;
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
            a aVar2 = new a(context2, str15, str17, str18, str19, str16, str20, str110, str111, str112, str113, z12);
            this.manager = aVar2;
            i iVar2 = aVar2.f66963f;
            iVar2.f67792c.incrementAndGet();
            eVar = new e(str114, iVar2.f67793d.incrementAndGet());
            synchronized (eVar) {
                HashMap map3 = new HashMap();
                map3.put("pr", str);
                map3.put("t", String.valueOf(System.currentTimeMillis()));
                eVar.f68659b.add(map3);
            }
            iVar2.f67794e.f68656a.add(eVar);
            iVar2.f67795f = eVar;
            return true;
        } catch (Throwable th2) {
            b.e("SEC_SDK-rds", th2);
        }
        throw th;
    }

    public synchronized String onPageEnd(Context context2, String str) {
        return onPageEndAndZip(context2, str, false);
    }

    public synchronized String onPageEndAndZip(Context context2, String str) {
        return onPageEndAndZip(context2, str, true);
    }

    public synchronized void onTouchScreen(String str, String str2, double d12, double d13) {
        try {
            a aVar = this.manager;
            if (aVar != null) {
                i iVar = aVar.f66963f;
                iVar.getClass();
                String strB = i.b(str, str2);
                iVar.f67792c.incrementAndGet();
                s.a aVar2 = iVar.f67795f;
                if (aVar2 != null) {
                    if (aVar2 instanceof f) {
                        iVar.f67794e.b("", d12, false);
                    } else {
                        f fVar = new f(str, str2, strB, iVar.f67793d.incrementAndGet());
                        fVar.b(d12);
                        iVar.f67794e.f68656a.add(fVar);
                        iVar.f67795f = fVar;
                    }
                }
            } else {
                b.c("SEC_SDK-rds", "onTouchScreen manager is null");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private String onPageEndAndZip(Context context2, String str, boolean z12) {
        String str2;
        a aVar = this.manager;
        if (aVar == null) {
            b.c("SEC_SDK-rds", "onPageEndAndZip manager is null");
            return null;
        }
        aVar.f66964g.f67797a.put(DictionaryKeys.V2_USER, str);
        i iVar = this.manager.f66963f;
        Integer numValueOf = Integer.valueOf(iVar.f67792c.get());
        if (iVar.f67795f != null) {
            iVar.f67790a.put(TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE, String.valueOf(numValueOf));
            iVar.f67795f = null;
        }
        if (getContext() == null) {
            return null;
        }
        a aVar2 = this.manager;
        s.b bVar = aVar2.f66958a;
        bVar.getClass();
        bVar.f67773a.put("sensor", aVar2.f66962e);
        j jVar = aVar2.f66964g;
        jVar.getClass();
        jVar.f67797a.put("ua", aVar2.f66963f);
        s.e eVar = aVar2.f66961d;
        eVar.getClass();
        eVar.f67780b = aVar2.f66960c;
        eVar.f67781c = aVar2.f66959b;
        eVar.f67782d = jVar;
        HashMap map = eVar.f67779a;
        map.put("dev", bVar);
        map.put("loc", eVar.f67780b);
        map.put(EnvManager.ENV, eVar.f67781c);
        map.put("usr", eVar.f67782d);
        String string = eVar.a().toString();
        String str3 = z12 ? "2" : "1";
        try {
            str2 = new String(JNIBridge.zipAndEncryptData(getContext(), string), "UTF-8");
        } catch (Throwable th2) {
            b.e("SEC_SDK-rds", th2);
            str2 = "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("version", str3);
            jSONObject.put("data", str2);
            jSONObject.toString();
            return jSONObject.toString();
        } catch (JSONException e12) {
            b.e("SEC_SDK-rds", e12);
            return "";
        }
    }

    public synchronized void onLostFocus(String str, String str2, boolean z12) {
        try {
            a aVar = this.manager;
            if (aVar != null) {
                aVar.a(str, str2, z12);
            } else {
                b.c("SEC_SDK-rds", "onLostFocus manager is null");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
