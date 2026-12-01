package d;

import a.a.b.a.a.a.r;
import ag0.i;
import android.app.KeyguardManager;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import android.provider.Settings;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.telephony.TelephonyManager;
import android.util.Base64;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHEDataParserDeviceLevel;
import com.ahe.android.hybridengine.widget.AHERecyclerLayout;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alipay.alipaysecuritysdk.apdid.bridge.JNIBridge;
import com.alipay.alipaysecuritysdk.apdid.rpc.service.DeviceDataReportService;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import com.alipay.apmobilesecuritysdk.face.Configuration;
import com.ut.device.UTDevice;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPOutputStream;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tj1.k;
import u.l;
import v.e;
import v.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    public static boolean A(String str) {
        return !y(str);
    }

    public static String B(String str) {
        try {
            return i(str.getBytes("UTF-8"));
        } catch (Exception e10) {
            o.b.e("SEC_SDK-tool", e10);
            return null;
        }
    }

    public static j.a a(Context context, Map<String, String> map) {
        if (map == null) {
            return null;
        }
        j.a aVar = new j.a();
        aVar.f14062a = "android";
        aVar.f14064c = f.a.c(context, map.get("appName"));
        HashMap map2 = new HashMap(2);
        map2.put("dynamicTrace", map.get("dynamicTrace"));
        map2.put("dynamicNum", map.get("dynamicNum"));
        aVar.f14071j = map2;
        HashMap map3 = new HashMap();
        map3.put("dynamicData", map.get("dynamicData"));
        aVar.f14070i = map3;
        return aVar;
    }

    public static j.b b(Context context, int i10, Map<String, String> map) {
        j.a aVarQ;
        Configuration configurationA = c.a.a();
        String str = configurationA.gateway;
        List list = configurationA.headers;
        i.b bVar = new i.b();
        bVar.f13842a = null;
        bVar.f13843b = null;
        k kVar = new k();
        kVar.a = str;
        kVar.b = list;
        u.c cVar = new u.c();
        cVar.f16235a = context;
        u.b bVar2 = new u.b(cVar, kVar);
        u.k kVar2 = new u.k();
        kVar2.f16273a = bVar2;
        l lVar = new l();
        lVar.f16277b = kVar2;
        lVar.f16276a = new AtomicInteger();
        r rVar = new r();
        rVar.f4a = lVar;
        bVar.f13842a = (DeviceDataReportService) Proxy.newProxyInstance(DeviceDataReportService.class.getClassLoader(), new Class[]{DeviceDataReportService.class}, rVar);
        if (i10 == 0) {
            try {
                aVarQ = q(context, map);
            } catch (Exception e10) {
                o.a.a("rpc_request", AHERecyclerLayout.LOAD_MORE_FAIL_STRING, e10.getMessage());
                o.b.d("SEC_SDK-apdid", "send device data error", e10);
                return null;
            }
        } else {
            aVarQ = null;
        }
        if (i10 == 1) {
            aVarQ = a(context, map);
        }
        j.b bVarA = bVar.a(aVarQ);
        bVarA.toString();
        return bVarA;
    }

    public static Class<?> c(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return c(((ParameterizedType) type).getRawType());
        }
        throw new IllegalArgumentException("TODO");
    }

    public static final Object d(String str, Type type) {
        ArrayList arrayList = e.f16542a;
        if (str == null || str.length() == 0) {
            return null;
        }
        String strTrim = str.trim();
        if (strTrim.startsWith("[") && strTrim.endsWith("]")) {
            return e.a(new e4.a(new e4.c(strTrim)), type);
        }
        return (strTrim.startsWith("{") && strTrim.endsWith("}")) ? e.a(new e4.b(new e4.c(strTrim)), type) : e.a(strTrim, type);
    }

    public static String e(Context context) {
        long j10;
        try {
            String nativeProp = JNIBridge.getNativeProp(context, "AD107", (String) null);
            if (nativeProp == null) {
                j10 = 0;
            } else {
                try {
                    j10 = Long.parseLong(nativeProp);
                } catch (NumberFormatException unused) {
                    j10 = 0;
                }
            }
            return CodeInputView.EMPTY_TEXT + j10;
        } catch (Throwable th2) {
            o.b.e("SEC_SDK-apdid", th2);
            return SplashScreen.track.spmD;
        }
    }

    public static String f(Object obj) {
        ArrayList arrayList = f.f16543a;
        if (obj == null) {
            return null;
        }
        Object objA = f.a(obj);
        if (m(objA.getClass())) {
            return e4.b.d(objA.toString());
        }
        if (Collection.class.isAssignableFrom(objA.getClass())) {
            return new e4.a((List) objA).toString();
        }
        if (Map.class.isAssignableFrom(objA.getClass())) {
            return new e4.b((Map) objA).toString();
        }
        throw new IllegalArgumentException("Unsupported Class : " + objA.getClass());
    }

    public static String g(String str, String str2) {
        if (!y(str) && !y(str2)) {
            try {
                PBEKeySpec pBEKeySpecJ = j(str);
                int length = str2.length() / 2;
                byte[] bArr = new byte[length];
                for (int i10 = 0; i10 < length; i10++) {
                    int i11 = i10 * 2;
                    bArr[i10] = Integer.valueOf(str2.substring(i11, i11 + 2), 16).byteValue();
                }
                byte[] bArrP = p(pBEKeySpecJ, bArr, o());
                if (bArrP == null) {
                    o.b.c("SEC_SDK-tool", "decrypt data failed, return data is null");
                    return null;
                }
                String str3 = new String(bArrP);
                for (byte b10 : str3.getBytes()) {
                    if ((b10 < 0 || b10 > 31) && b10 < 127) {
                    }
                }
                return str3;
            } catch (Exception e10) {
                o.b.d("SEC_SDK-tool", "Decrypt by new method ", e10);
            }
        }
        return null;
    }

    public static String h(String str, Map map) {
        String str2;
        return (map == null || (str2 = (String) map.get(str)) == null) ? CodeInputView.EMPTY_TEXT : str2;
    }

    public static String i(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return CodeInputView.EMPTY_TEXT;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
            messageDigest.update(bArr);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb2 = new StringBuilder();
            for (byte b10 : bArrDigest) {
                sb2.append(String.format("%02x", Byte.valueOf(b10)));
            }
            return sb2.toString();
        } catch (Exception e10) {
            o.b.e("SEC_SDK-tool", e10);
            return null;
        }
    }

    public static PBEKeySpec j(String str) throws IllegalAccessException, NoSuchMethodException, InstantiationException, ClassNotFoundException, InvocationTargetException {
        Class<?> cls = Class.forName(new String(n.a.a("amF2YS5zZWN1cml0eS5TZWN1cmVSYW5kb20=")));
        Object objNewInstance = cls.newInstance();
        byte[] bArr = new byte[16];
        Method method = cls.getMethod("nextBytes", bArr.getClass());
        method.setAccessible(true);
        method.invoke(objNewInstance, bArr);
        return new PBEKeySpec(str.toCharArray(), bArr, 10, 128);
    }

    public static JSONObject k(Map<String, String> map) {
        JSONObject jSONObject = new JSONObject();
        if (map != null && map.size() > 0) {
            try {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            } catch (JSONException e10) {
                o.b.e("SEC_SDK-tool", e10);
            }
        }
        return jSONObject;
    }

    public static void l(Context context, String str, String str2) throws InterruptedException {
        int i10;
        JSONObject jSONObject = new JSONObject(str2);
        o.b.b("SEC_SDK-apdid", 1, "dynamicJson:" + jSONObject.toString(), true);
        a aVar = new a();
        try {
            if (jSONObject.has("resultType")) {
                aVar.f12680a = jSONObject.getString("resultType");
            }
            if (jSONObject.has("dynamicTrace")) {
                aVar.f12681b = jSONObject.getString("dynamicTrace");
            }
            if (jSONObject.has("dynamicNum")) {
                aVar.f12682c = jSONObject.getString("dynamicNum");
            }
            if (jSONObject.has("dynamicInterval")) {
                aVar.f12683d = jSONObject.getString("dynamicInterval");
            }
            if (jSONObject.has("aDynamicSwi")) {
                aVar.f12684e = jSONObject.getString("aDynamicSwi");
            }
        } catch (Exception e10) {
            o.b.e("SEC_SDK-apdid", e10);
        }
        aVar.toString();
        String str3 = aVar.f12684e;
        int i11 = -1;
        if (str3 == null) {
            i10 = -1;
        } else {
            try {
                i10 = Integer.parseInt(str3);
            } catch (NumberFormatException unused) {
                i10 = -1;
            }
        }
        String str4 = aVar.f12683d;
        if (str4 != null) {
            try {
                i11 = Integer.parseInt(str4);
            } catch (NumberFormatException unused2) {
            }
        }
        aVar.a();
        if (aVar.a()) {
            while (i11 > 0) {
                Thread.sleep(50L);
                i11 -= 50;
            }
            String nativeProp = JNIBridge.getNativeProp(context, "dynData", i10 + CodeInputView.EMPTY_TEXT);
            aVar.f12685f = nativeProp;
            HashMap mapB = androidx.appcompat.widget.k.b("appName", str);
            mapB.put("dynamicTrace", aVar.f12681b);
            mapB.put("dynamicNum", aVar.f12682c);
            mapB.put("dynamicData", nativeProp);
            j.b bVarB = b(context, 1, mapB);
            if (bVarB != null) {
                l(context, str, k(bVarB.f14079h).toString());
            }
        }
    }

    public static boolean m(Class<?> cls) {
        return cls.isPrimitive() || cls.equals(String.class) || cls.equals(Integer.class) || cls.equals(Long.class) || cls.equals(Double.class) || cls.equals(Float.class) || cls.equals(Boolean.class) || cls.equals(Short.class) || cls.equals(Character.class) || cls.equals(Byte.class) || cls.equals(Void.class);
    }

    public static boolean n(ArrayList arrayList) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        simpleDateFormat.setLenient(false);
        int iRandom = (int) (Math.random() * 24.0d * 60.0d * 60.0d);
        try {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (str != null) {
                    String[] strArrSplit = str.split("&");
                    if (strArrSplit.length == 2) {
                        Date date = new Date();
                        Date date2 = simpleDateFormat.parse(strArrSplit[0] + " 00:00:00");
                        Date date3 = simpleDateFormat.parse(strArrSplit[1] + " 23:59:59");
                        simpleDateFormat.format(date2);
                        simpleDateFormat.format(date3);
                        Calendar calendar = Calendar.getInstance();
                        calendar.setTime(date3);
                        calendar.add(13, iRandom);
                        Date time = calendar.getTime();
                        simpleDateFormat.format(time);
                        if (date.after(date2) && date.before(time)) {
                            return true;
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            o.b.d("SEC_SDK-tool", "unexpected error happened while judge whether now is in rush hour.", th2);
        }
        return false;
    }

    public static byte[] o() {
        try {
            StringBuilder sb2 = new StringBuilder();
            for (int i10 = 0; i10 < 48; i10 += 2) {
                sb2.append("AsAgAtA5A6AdAgABABACADAfAsAdAfAsAgAaAgA3A5A6=8=0".charAt(i10));
            }
            return n.a.a(sb2.toString());
        } catch (Exception e10) {
            o.b.e("SEC_SDK-tool", e10);
            return null;
        }
    }

    public static byte[] p(PBEKeySpec pBEKeySpec, byte[] bArr, byte[] bArr2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (bArr.length <= 16) {
            return null;
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(new PBEKeySpec(pBEKeySpec.getPassword(), Arrays.copyOf(bArr, 16), 10, 128)).getEncoded(), "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, new IvParameterSpec(bArr2));
        return cipher.doFinal(bArr, 16, bArr.length - 16);
    }

    public static j.a q(Context context, Map<String, String> map) {
        TreeMap treeMap;
        j.a aVar = new j.a();
        String strH = h("appName", map);
        String strH2 = h("sessionId", map);
        String strH3 = h("rpcVersion", map);
        String strC = f.a.c(context, strH);
        String strA = p.a.a(context, "vkeyid_settings", "dynamic_key");
        aVar.f14065d = c.a.a().needUmid ? h.a.a(context) : CodeInputView.EMPTY_TEXT;
        aVar.f14066e = strA;
        aVar.f14062a = "android";
        aVar.f14069h = strH3;
        if (A(strH2)) {
            aVar.f14064c = strH2;
        } else {
            aVar.f14064c = strC;
        }
        l.a aVarA = k.a.a(context);
        if (aVarA != null) {
            String str = aVarA.f14476a;
            aVar.f14063b = str;
            aVar.f14067f = str;
            aVar.f14068g = aVarA.f14478c;
        }
        synchronized (g.c.class) {
            try {
                if (g.c.f13415a == null) {
                    g.c.b(context, map);
                }
                treeMap = g.c.f13415a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c.a.a().secret == null) {
            aVar.f14070i = treeMap;
            return aVar;
        }
        try {
            String strAesEncrypt = JNIBridge.aesEncrypt(k(treeMap).toString());
            if (strAesEncrypt == null) {
                strAesEncrypt = CodeInputView.EMPTY_TEXT;
            }
            HashMap map2 = new HashMap(2);
            map2.put("default", strAesEncrypt);
            map2.put("wbType", c.a.a().secret);
            aVar.f14070i = map2;
            return aVar;
        } catch (Throwable th3) {
            o.b.e("SEC_SDK-apdid", th3);
            aVar.f14070i = treeMap;
            return aVar;
        }
    }

    public static String r() {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < 58; i10 += 4) {
            sb2.append("idnjfhncnsfuobcnt847y929o449u474w7j3h22aoddc98euk#%&&)*&^%#".charAt(i10));
        }
        return sb2.toString();
    }

    public static String s(String str, String str2) {
        if (!y(str) && !y(str2)) {
            try {
                byte[] bArrW = w(j(str), str2.getBytes(), o());
                if (bArrW == null) {
                    return CodeInputView.EMPTY_TEXT;
                }
                StringBuffer stringBuffer = new StringBuffer(bArrW.length * 2);
                for (byte b10 : bArrW) {
                    stringBuffer.append("0123456789ABCDEF".charAt((b10 >> 4) & 15));
                    stringBuffer.append("0123456789ABCDEF".charAt(b10 & 15));
                }
                return stringBuffer.toString();
            } catch (Exception e10) {
                o.b.d("SEC_SDK-tool", "Encrypt by new method ", e10);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:101:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:104:0x01be  */
    /* JADX WARN: Code duplicated, block: B:106:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:107:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:110:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:112:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:113:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:116:0x01db  */
    /* JADX WARN: Code duplicated, block: B:118:0x01df  */
    /* JADX WARN: Code duplicated, block: B:121:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:122:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:125:0x0217  */
    /* JADX WARN: Code duplicated, block: B:126:0x0219  */
    /* JADX WARN: Code duplicated, block: B:134:0x0248 A[Catch: all -> 0x027f, TryCatch #57 {all -> 0x027f, blocks: (B:132:0x0240, B:134:0x0248, B:136:0x024e, B:138:0x0254, B:139:0x025d, B:141:0x0263, B:144:0x0281), top: B:632:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x028d A[PHI: r12
      0x028d: PHI (r12v2 ??) = (r12v33 ??), (r12v34 ??), (r12v35 ??), (r12v36 ??) binds: [B:146:0x028a, B:133:0x0246, B:135:0x024c, B:137:0x0252] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:149:0x0290  */
    /* JADX WARN: Code duplicated, block: B:155:0x02ca A[Catch: all -> 0x02d8, TRY_LEAVE, TryCatch #43 {all -> 0x02d8, blocks: (B:153:0x02c2, B:155:0x02ca), top: B:604:0x02c2 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:175:0x030a A[Catch: all -> 0x032d, TRY_LEAVE, TryCatch #8 {all -> 0x032d, blocks: (B:173:0x0304, B:175:0x030a), top: B:534:0x0304 }] */
    /* JADX WARN: Code duplicated, block: B:182:0x0327 A[LOOP:1: B:171:0x0300->B:182:0x0327, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:212:0x0367 A[Catch: all -> 0x033d, TRY_ENTER, TRY_LEAVE, TryCatch #21 {all -> 0x033d, blocks: (B:188:0x0339, B:212:0x0367), top: B:561:0x02e9 }] */
    /* JADX WARN: Code duplicated, block: B:214:0x036c  */
    /* JADX WARN: Code duplicated, block: B:220:0x0398 A[Catch: all -> 0x03aa, TRY_LEAVE, TryCatch #7 {all -> 0x03aa, blocks: (B:218:0x0392, B:220:0x0398), top: B:532:0x0392 }] */
    /* JADX WARN: Code duplicated, block: B:228:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:253:0x0425 A[Catch: all -> 0x0441, TRY_LEAVE, TryCatch #24 {all -> 0x0441, blocks: (B:251:0x0418, B:253:0x0425), top: B:567:0x0418 }] */
    /* JADX WARN: Code duplicated, block: B:257:0x0445  */
    /* JADX WARN: Code duplicated, block: B:261:0x0465 A[Catch: all -> 0x046e, TRY_LEAVE, TryCatch #50 {all -> 0x046e, blocks: (B:259:0x045d, B:261:0x0465), top: B:618:0x045d }] */
    /* JADX WARN: Code duplicated, block: B:265:0x0472  */
    /* JADX WARN: Code duplicated, block: B:272:0x0489  */
    /* JADX WARN: Code duplicated, block: B:276:0x0495  */
    /* JADX WARN: Code duplicated, block: B:277:0x0497  */
    /* JADX WARN: Code duplicated, block: B:279:0x049b A[Catch: all -> 0x04a6, TryCatch #5 {all -> 0x04a6, blocks: (B:274:0x048f, B:279:0x049b, B:281:0x04a1, B:284:0x04a8), top: B:528:0x048f }] */
    /* JADX WARN: Code duplicated, block: B:281:0x04a1 A[Catch: all -> 0x04a6, TryCatch #5 {all -> 0x04a6, blocks: (B:274:0x048f, B:279:0x049b, B:281:0x04a1, B:284:0x04a8), top: B:528:0x048f }] */
    /* JADX WARN: Code duplicated, block: B:284:0x04a8 A[Catch: all -> 0x04a6, TRY_LEAVE, TryCatch #5 {all -> 0x04a6, blocks: (B:274:0x048f, B:279:0x049b, B:281:0x04a1, B:284:0x04a8), top: B:528:0x048f }] */
    /* JADX WARN: Code duplicated, block: B:288:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:292:0x04c4 A[Catch: all -> 0x050a, TryCatch #61 {all -> 0x050a, blocks: (B:290:0x04bc, B:292:0x04c4, B:294:0x04cb, B:296:0x04d1, B:297:0x04d5, B:299:0x04db, B:301:0x04e3, B:303:0x04eb, B:305:0x04f5, B:307:0x04ff), top: B:640:0x04bc }] */
    /* JADX WARN: Code duplicated, block: B:299:0x04db A[Catch: all -> 0x050a, TryCatch #61 {all -> 0x050a, blocks: (B:290:0x04bc, B:292:0x04c4, B:294:0x04cb, B:296:0x04d1, B:297:0x04d5, B:299:0x04db, B:301:0x04e3, B:303:0x04eb, B:305:0x04f5, B:307:0x04ff), top: B:640:0x04bc }] */
    /* JADX WARN: Code duplicated, block: B:317:0x053c A[Catch: Exception -> 0x0540, LOOP:9: B:315:0x0534->B:317:0x053c, LOOP_END, TryCatch #62 {Exception -> 0x0540, blocks: (B:314:0x051a, B:315:0x0534, B:317:0x053c, B:320:0x0542), top: B:642:0x051a }] */
    /* JADX WARN: Code duplicated, block: B:323:0x0562  */
    /* JADX WARN: Code duplicated, block: B:327:0x0570 A[Catch: all -> 0x0575, TRY_LEAVE, TryCatch #56 {all -> 0x0575, blocks: (B:325:0x0568, B:327:0x0570), top: B:630:0x0568 }] */
    /* JADX WARN: Code duplicated, block: B:331:0x0579  */
    /* JADX WARN: Code duplicated, block: B:333:0x057c  */
    /* JADX WARN: Code duplicated, block: B:335:0x0585  */
    /* JADX WARN: Code duplicated, block: B:340:0x05ae A[Catch: all -> 0x05d7, TRY_LEAVE, TryCatch #42 {all -> 0x05d7, blocks: (B:337:0x058d, B:340:0x05ae), top: B:602:0x058d }] */
    /* JADX WARN: Code duplicated, block: B:342:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:347:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:360:0x0614  */
    /* JADX WARN: Code duplicated, block: B:364:0x062f A[Catch: all -> 0x0642, TRY_LEAVE, TryCatch #25 {all -> 0x0642, blocks: (B:362:0x0629, B:364:0x062f), top: B:569:0x0629 }] */
    /* JADX WARN: Code duplicated, block: B:382:0x06b4  */
    /* JADX WARN: Code duplicated, block: B:384:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:387:0x06cf  */
    /* JADX WARN: Code duplicated, block: B:396:0x0732  */
    /* JADX WARN: Code duplicated, block: B:399:0x074d A[Catch: all -> 0x0752, TryCatch #36 {all -> 0x0752, blocks: (B:397:0x0738, B:399:0x074d, B:404:0x0757), top: B:590:0x0738 }] */
    /* JADX WARN: Code duplicated, block: B:402:0x0754  */
    /* JADX WARN: Code duplicated, block: B:404:0x0757 A[Catch: all -> 0x0752, TRY_LEAVE, TryCatch #36 {all -> 0x0752, blocks: (B:397:0x0738, B:399:0x074d, B:404:0x0757), top: B:590:0x0738 }] */
    /* JADX WARN: Code duplicated, block: B:407:0x0760  */
    /* JADX WARN: Code duplicated, block: B:422:0x07b5 A[Catch: all -> 0x07f3, TryCatch #53 {all -> 0x07f3, blocks: (B:420:0x07ab, B:422:0x07b5, B:425:0x07be, B:427:0x07d1, B:431:0x07e1, B:428:0x07d3), top: B:624:0x07ab, inners: #47 }] */
    /* JADX WARN: Code duplicated, block: B:424:0x07bb  */
    /* JADX WARN: Code duplicated, block: B:445:0x0827  */
    /* JADX WARN: Code duplicated, block: B:446:0x0829 A[Catch: all -> 0x0857, TryCatch #41 {all -> 0x0857, blocks: (B:443:0x0819, B:446:0x0829, B:452:0x0840, B:456:0x0849), top: B:600:0x0819 }] */
    /* JADX WARN: Code duplicated, block: B:448:0x083a  */
    /* JADX WARN: Code duplicated, block: B:454:0x0847  */
    /* JADX WARN: Code duplicated, block: B:455:0x0848  */
    /* JADX WARN: Code duplicated, block: B:466:0x087b  */
    /* JADX WARN: Code duplicated, block: B:474:0x0892  */
    /* JADX WARN: Code duplicated, block: B:482:0x08ad  */
    /* JADX WARN: Code duplicated, block: B:483:0x08b0  */
    /* JADX WARN: Code duplicated, block: B:534:0x0304 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:581:0x03c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:588:0x03cf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:604:0x02c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:610:0x0359 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:614:0x0360 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:642:0x051a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:649:0x0312 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x012c  */
    /* JADX WARN: Code duplicated, block: B:650:0x0331 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:651:0x0331 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:653:0x04e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:655:0x04d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:663:0x0644 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:664:0x063f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:665:? A[LOOP:5: B:569:0x0629->B:665:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:675:0x0542 A[EDGE_INSN: B:675:0x0542->B:320:0x0542 BREAK  A[LOOP:9: B:315:0x0534->B:317:0x053c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x0134 A[Catch: all -> 0x013d, TryCatch #20 {all -> 0x013d, blocks: (B:66:0x012e, B:68:0x0134, B:73:0x013f), top: B:558:0x012e }] */
    /* JADX WARN: Code duplicated, block: B:73:0x013f A[Catch: all -> 0x013d, TRY_LEAVE, TryCatch #20 {all -> 0x013d, blocks: (B:66:0x012e, B:68:0x0134, B:73:0x013f), top: B:558:0x012e }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0036  */
    /* JADX WARN: Code duplicated, block: B:82:0x0162  */
    /* JADX WARN: Code duplicated, block: B:85:0x0183  */
    /* JADX WARN: Code duplicated, block: B:86:0x0186  */
    /* JADX WARN: Code duplicated, block: B:89:0x0196  */
    /* JADX WARN: Code duplicated, block: B:91:0x019c  */
    /* JADX WARN: Code duplicated, block: B:93:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:94:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:97:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v159, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r15v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v60, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v65 */
    /* JADX WARN: Type inference failed for: r2v66 */
    /* JADX WARN: Type inference failed for: r2v67 */
    /* JADX WARN: Type inference failed for: r2v68 */
    /* JADX WARN: Type inference failed for: r3v40, types: [java.lang.StringBuilder] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:286:0x04ab -> B:276:0x0495). Please report as a decompilation issue!!! */
    public static HashMap t(Context context) {
        Object obj;
        l.b bVar;
        Object obj2;
        BluetoothAdapter defaultAdapter;
        String str;
        HashMap map;
        String string;
        String address;
        BluetoothAdapter bluetoothAdapter;
        String str2;
        String string2;
        String nativeProp;
        String str3;
        int i10;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        HashMap map2;
        ?? r6;
        ?? r12;
        String strB;
        ?? r13;
        String simSerialNumber;
        TelephonyManager telephonyManager;
        String strTrim;
        ?? r14;
        FileInputStream fileInputStream;
        ?? r15;
        Object obj3;
        InputStreamReader inputStreamReader;
        LineNumberReader lineNumberReader;
        boolean z10;
        FileReader fileReader;
        BufferedReader bufferedReader;
        long j10;
        long blockCount;
        long blockCount2;
        String strValueOf;
        String strA;
        String serial;
        JSONArray jSONArray;
        String string3;
        ByteArrayInputStream byteArrayInputStream;
        GZIPOutputStream gZIPOutputStream;
        byte[] bArr;
        int i11;
        String str9;
        String networkOperatorName;
        String str10;
        String str11;
        String string4;
        StringBuilder sb2;
        LinkedHashMap linkedHashMapD;
        StringBuilder sb3;
        LinkedHashMap linkedHashMapD2;
        StringBuilder sb4;
        StringBuilder sb5;
        LinkedHashMap linkedHashMapD3;
        String str12;
        HashMap map3;
        String str13;
        String string5;
        String displayName;
        String string6;
        int i12;
        String str14;
        long availableBlocks;
        Intent intentRegisterReceiver;
        int intExtra;
        KeyguardManager keyguardManager;
        long jLastModified;
        String str15;
        String lowerCase;
        char c10;
        String strA2;
        char c11;
        LineNumberReader lineNumberReader2;
        String line;
        char c12;
        ?? sb6;
        String[] strArr;
        int i13;
        TelephonyManager telephonyManager2;
        SensorManager sensorManager;
        List<Sensor> sensorList;
        int i14;
        TelephonyManager telephonyManager3;
        String line2;
        int i15;
        ?? r10;
        ?? line3;
        SensorManager sensorManager2;
        List<Sensor> sensorList2;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        Object obj4;
        String str22 = "sensor";
        HashMap map4 = new HashMap();
        String str23 = CodeInputView.EMPTY_TEXT;
        ?? r16 = "mac";
        String str24 = SplashScreen.track.spmD;
        String str25 = "1";
        if (context == null) {
            obj = ":";
            bVar = null;
            obj2 = obj;
        } else {
            String strA3 = p.a.a(context, "device_feature_prefs_name", "device_feature_prefs_key");
            if (y(strA3)) {
                obj = ":";
            } else {
                try {
                    JSONObject jSONObject = new JSONObject(strA3);
                    l.b bVar2 = new l.b();
                    bVar2.f14481a = CodeInputView.EMPTY_TEXT;
                    bVar2.f14482b = CodeInputView.EMPTY_TEXT;
                    bVar2.f14483c = CodeInputView.EMPTY_TEXT;
                    bVar2.f14484d = CodeInputView.EMPTY_TEXT;
                    bVar2.f14485e = CodeInputView.EMPTY_TEXT;
                    obj4 = ":";
                    try {
                        bVar2.f14481a = jSONObject.getString("imei");
                        bVar2.f14482b = jSONObject.getString("imsi");
                        bVar2.f14483c = jSONObject.getString("mac");
                        bVar2.f14484d = jSONObject.getString("bluetoothmac");
                        bVar2.f14485e = jSONObject.getString("gsi");
                        bVar = bVar2;
                        obj2 = obj4;
                    } catch (Exception e10) {
                        e = e10;
                        o.b.e("SEC_SDK-apdid", e);
                        obj = obj4;
                        bVar = null;
                        obj2 = obj;
                    }
                } catch (Exception e11) {
                    e = e11;
                    obj4 = ":";
                }
            }
            bVar = null;
            obj2 = obj;
        }
        String strD = m.a.d(context);
        String strG = m.a.g(context);
        String strI = m.a.i(context);
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    if (v(context, "android.permission.BLUETOOTH")) {
                                                                                                                                        try {
                                                                                                                                            defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                                                                                                                                            try {
                                                                                                                                                if (defaultAdapter != null) {
                                                                                                                                                    try {
                                                                                                                                                        if (defaultAdapter.isEnabled()) {
                                                                                                                                                            address = defaultAdapter.getAddress();
                                                                                                                                                        } else {
                                                                                                                                                            map = map4;
                                                                                                                                                            str = "SEC_SDK-apdid";
                                                                                                                                                            string = CodeInputView.EMPTY_TEXT;
                                                                                                                                                        }
                                                                                                                                                        while (true) {
                                                                                                                                                            if (i15 < 100) {
                                                                                                                                                                try {
                                                                                                                                                                    line3 = lineNumberReader.readLine();
                                                                                                                                                                    if (line3 != 0) {
                                                                                                                                                                        if (line3.contains("Serial")) {
                                                                                                                                                                            r6 = obj2;
                                                                                                                                                                            try {
                                                                                                                                                                                strTrim = line3.substring(line3.indexOf(r6) + 1).trim();
                                                                                                                                                                                r10 = r6;
                                                                                                                                                                                break;
                                                                                                                                                                            } catch (Throwable th2) {
                                                                                                                                                                                th = th2;
                                                                                                                                                                                try {
                                                                                                                                                                                    o.b.e("SEC_SDK-tool", th);
                                                                                                                                                                                    if (lineNumberReader != null) {
                                                                                                                                                                                        try {
                                                                                                                                                                                            lineNumberReader.close();
                                                                                                                                                                                        } catch (Throwable unused) {
                                                                                                                                                                                        }
                                                                                                                                                                                    }
                                                                                                                                                                                    if (inputStreamReader != null) {
                                                                                                                                                                                        try {
                                                                                                                                                                                            inputStreamReader.close();
                                                                                                                                                                                        } catch (Throwable unused2) {
                                                                                                                                                                                        }
                                                                                                                                                                                    }
                                                                                                                                                                                    if (fileInputStream != null) {
                                                                                                                                                                                        fileInputStream.close();
                                                                                                                                                                                        r6 = r6;
                                                                                                                                                                                        r13 = r13;
                                                                                                                                                                                    }
                                                                                                                                                                                    if (strTrim == null) {
                                                                                                                                                                                        strTrim = CodeInputView.EMPTY_TEXT;
                                                                                                                                                                                    }
                                                                                                                                                                                    map2.put("AD11", strTrim);
                                                                                                                                                                                    map2.put("AD12", m.a.h());
                                                                                                                                                                                    map2.put("AD13", m.a.j());
                                                                                                                                                                                    fileReader = new FileReader("/proc/meminfo");
                                                                                                                                                                                    bufferedReader = new BufferedReader(fileReader, AHEWidgetNode.AHE_WIDGET_NODE_IS_PRE_RENDERED);
                                                                                                                                                                                    line2 = bufferedReader.readLine();
                                                                                                                                                                                    if (line2 != null) {
                                                                                                                                                                                        z10 = true;
                                                                                                                                                                                        try {
                                                                                                                                                                                            j10 = Integer.parseInt(line2.split("\\s+")[1]);
                                                                                                                                                                                        } catch (Throwable th3) {
                                                                                                                                                                                            th = th3;
                                                                                                                                                                                            try {
                                                                                                                                                                                                o.b.e("SEC_SDK-tool", th);
                                                                                                                                                                                                if (fileReader != null) {
                                                                                                                                                                                                    try {
                                                                                                                                                                                                        fileReader.close();
                                                                                                                                                                                                    } catch (Throwable unused3) {
                                                                                                                                                                                                    }
                                                                                                                                                                                                }
                                                                                                                                                                                                if (bufferedReader != null) {
                                                                                                                                                                                                    try {
                                                                                                                                                                                                        bufferedReader.close();
                                                                                                                                                                                                    } catch (Throwable unused4) {
                                                                                                                                                                                                    }
                                                                                                                                                                                                }
                                                                                                                                                                                                j10 = 0;
                                                                                                                                                                                            } catch (Throwable th4) {
                                                                                                                                                                                                if (fileReader != null) {
                                                                                                                                                                                                    try {
                                                                                                                                                                                                        fileReader.close();
                                                                                                                                                                                                    } catch (Throwable unused5) {
                                                                                                                                                                                                    }
                                                                                                                                                                                                }
                                                                                                                                                                                                if (bufferedReader == null) {
                                                                                                                                                                                                    throw th4;
                                                                                                                                                                                                }
                                                                                                                                                                                                try {
                                                                                                                                                                                                    bufferedReader.close();
                                                                                                                                                                                                    throw th4;
                                                                                                                                                                                                } catch (Throwable unused6) {
                                                                                                                                                                                                    throw th4;
                                                                                                                                                                                                }
                                                                                                                                                                                            }
                                                                                                                                                                                        }
                                                                                                                                                                                    } else {
                                                                                                                                                                                        z10 = true;
                                                                                                                                                                                        j10 = 0;
                                                                                                                                                                                    }
                                                                                                                                                                                    fileReader.close();
                                                                                                                                                                                    bufferedReader.close();
                                                                                                                                                                                    map2.put("AD14", CodeInputView.EMPTY_TEXT + j10);
                                                                                                                                                                                    StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
                                                                                                                                                                                    blockCount = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
                                                                                                                                                                                    map2.put("AD15", CodeInputView.EMPTY_TEXT + blockCount);
                                                                                                                                                                                    if ("mounted".equals(Environment.getExternalStorageState())) {
                                                                                                                                                                                        StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getPath());
                                                                                                                                                                                        blockCount2 = ((long) statFs2.getBlockCount()) * ((long) statFs2.getBlockSize());
                                                                                                                                                                                    } else {
                                                                                                                                                                                        blockCount2 = 0;
                                                                                                                                                                                    }
                                                                                                                                                                                    map2.put("AD16", CodeInputView.EMPTY_TEXT + blockCount2);
                                                                                                                                                                                    map2.put("AD18", str7);
                                                                                                                                                                                    telephonyManager3 = (TelephonyManager) context.getSystemService("phone");
                                                                                                                                                                                    if (telephonyManager3 != null) {
                                                                                                                                                                                        strValueOf = String.valueOf(telephonyManager3.getNetworkType());
                                                                                                                                                                                    } else {
                                                                                                                                                                                        strValueOf = CodeInputView.EMPTY_TEXT;
                                                                                                                                                                                    }
                                                                                                                                                                                    map2.put("AD19", strValueOf);
                                                                                                                                                                                    strA = m.a.a("gsm.version.baseband", "no message");
                                                                                                                                                                                    if (strA == null) {
                                                                                                                                                                                        strA = CodeInputView.EMPTY_TEXT;
                                                                                                                                                                                    }
                                                                                                                                                                                    map2.put("AD20", strA);
                                                                                                                                                                                    i14 = Build.VERSION.SDK_INT;
                                                                                                                                                                                    if (i14 < 29) {
                                                                                                                                                                                        serial = CodeInputView.EMPTY_TEXT;
                                                                                                                                                                                    } else if (i14 >= 28) {
                                                                                                                                                                                        serial = Build.SERIAL;
                                                                                                                                                                                    } else if (v(context, "android.permission.READ_PHONE_STATE")) {
                                                                                                                                                                                        serial = Build.getSerial();
                                                                                                                                                                                    } else {
                                                                                                                                                                                        serial = CodeInputView.EMPTY_TEXT;
                                                                                                                                                                                    }
                                                                                                                                                                                    if (serial == null) {
                                                                                                                                                                                        serial = CodeInputView.EMPTY_TEXT;
                                                                                                                                                                                    }
                                                                                                                                                                                    map2.put("AD23", serial);
                                                                                                                                                                                    jSONArray = new JSONArray();
                                                                                                                                                                                    sensorManager = (SensorManager) context.getSystemService(str);
                                                                                                                                                                                    if (sensorManager != null) {
                                                                                                                                                                                        for (Sensor sensor : sensorList) {
                                                                                                                                                                                            if (sensor != null) {
                                                                                                                                                                                                JSONObject jSONObject2 = new JSONObject();
                                                                                                                                                                                                jSONObject2.put(WVPluginManager.KEY_NAME, sensor.getName());
                                                                                                                                                                                                jSONObject2.put("version", sensor.getVersion());
                                                                                                                                                                                                jSONObject2.put("vendor", sensor.getVendor());
                                                                                                                                                                                                jSONArray.put(jSONObject2);
                                                                                                                                                                                            }
                                                                                                                                                                                        }
                                                                                                                                                                                    }
                                                                                                                                                                                    string3 = jSONArray.toString();
                                                                                                                                                                                    if (y(string3)) {
                                                                                                                                                                                        str9 = CodeInputView.EMPTY_TEXT;
                                                                                                                                                                                    } else {
                                                                                                                                                                                        try {
                                                                                                                                                                                            byteArrayInputStream = new ByteArrayInputStream(string3.getBytes("utf-8"));
                                                                                                                                                                                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                                                                                                                                                                            gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                                                                                                                                                                                            bArr = new byte[1024];
                                                                                                                                                                                            while (true) {
                                                                                                                                                                                                i11 = byteArrayInputStream.read(bArr, 0, 1024);
                                                                                                                                                                                                if (i11 != -1) {
                                                                                                                                                                                                    break;
                                                                                                                                                                                                }
                                                                                                                                                                                                gZIPOutputStream.write(bArr, 0, i11);
                                                                                                                                                                                            }
                                                                                                                                                                                            gZIPOutputStream.flush();
                                                                                                                                                                                            gZIPOutputStream.close();
                                                                                                                                                                                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                                                                                                                                                                                            byteArrayOutputStream.flush();
                                                                                                                                                                                            byteArrayOutputStream.close();
                                                                                                                                                                                            byteArrayInputStream.close();
                                                                                                                                                                                            str9 = new String(Base64.encode(byteArray, 2));
                                                                                                                                                                                        } catch (Exception e12) {
                                                                                                                                                                                            o.b.e("SEC_SDK-tool", e12);
                                                                                                                                                                                            str9 = CodeInputView.EMPTY_TEXT;
                                                                                                                                                                                        }
                                                                                                                                                                                    }
                                                                                                                                                                                    map2.put("AD24", str9);
                                                                                                                                                                                    telephonyManager2 = (TelephonyManager) context.getSystemService("phone");
                                                                                                                                                                                    if (telephonyManager2 != null) {
                                                                                                                                                                                        networkOperatorName = telephonyManager2.getNetworkOperatorName();
                                                                                                                                                                                    } else {
                                                                                                                                                                                        networkOperatorName = null;
                                                                                                                                                                                    }
                                                                                                                                                                                    if (networkOperatorName != null) {
                                                                                                                                                                                        networkOperatorName = CodeInputView.EMPTY_TEXT;
                                                                                                                                                                                    } else {
                                                                                                                                                                                        networkOperatorName = CodeInputView.EMPTY_TEXT;
                                                                                                                                                                                    }
                                                                                                                                                                                    map2.put("AD26", networkOperatorName);
                                                                                                                                                                                    sb6 = new StringBuilder();
                                                                                                                                                                                    strArr = new String[]{"/dev/qemu_pipe", "/dev/socket/qemud", "/system/lib/libc_malloc_debug_qemu.so", "/sys/qemu_trace", "/system/bin/qemu-props", "/dev/socket/genyd", "/dev/socket/baseband_genyd"};
                                                                                                                                                                                    sb6.append("00");
                                                                                                                                                                                    sb6.append(r6);
                                                                                                                                                                                    i13 = 0;
                                                                                                                                                                                    while (i13 < 7) {
                                                                                                                                                                                        if (new File(strArr[i13]).exists()) {
                                                                                                                                                                                            str11 = str25;
                                                                                                                                                                                            try {
                                                                                                                                                                                                sb6.append(str11);
                                                                                                                                                                                                str10 = str24;
                                                                                                                                                                                            } catch (Throwable th5) {
                                                                                                                                                                                                th = th5;
                                                                                                                                                                                                str10 = str24;
                                                                                                                                                                                                o.b.e("SEC_SDK-tool", th);
                                                                                                                                                                                                string4 = CodeInputView.EMPTY_TEXT;
                                                                                                                                                                                                map2.put("AD27", string4);
                                                                                                                                                                                                sb2 = new StringBuilder("00:");
                                                                                                                                                                                                linkedHashMapD = i.d("/system/build.prop", "ro.product.name=sdk", "/proc/tty/drivers", "goldfish");
                                                                                                                                                                                                linkedHashMapD.put(r13, "goldfish");
                                                                                                                                                                                                for (String str26 : linkedHashMapD.keySet()) {
                                                                                                                                                                                                    try {
                                                                                                                                                                                                        lineNumberReader2 = new LineNumberReader(new InputStreamReader(new FileInputStream(str26)));
                                                                                                                                                                                                        while (true) {
                                                                                                                                                                                                            try {
                                                                                                                                                                                                                line = lineNumberReader2.readLine();
                                                                                                                                                                                                                if (line != null) {
                                                                                                                                                                                                                    c12 = '0';
                                                                                                                                                                                                                    break;
                                                                                                                                                                                                                }
                                                                                                                                                                                                                if (line.toLowerCase().contains((CharSequence) linkedHashMapD.get(str26))) {
                                                                                                                                                                                                                    c12 = '1';
                                                                                                                                                                                                                    break;
                                                                                                                                                                                                                }
                                                                                                                                                                                                            } catch (Throwable unused7) {
                                                                                                                                                                                                                sb2.append('0');
                                                                                                                                                                                                                if (lineNumberReader2 != null) {
                                                                                                                                                                                                                    lineNumberReader2.close();
                                                                                                                                                                                                                }
                                                                                                                                                                                                            }
                                                                                                                                                                                                        }
                                                                                                                                                                                                        sb2.append(c12);
                                                                                                                                                                                                        try {
                                                                                                                                                                                                            lineNumberReader2.close();
                                                                                                                                                                                                        } catch (Throwable unused8) {
                                                                                                                                                                                                        }
                                                                                                                                                                                                    } catch (Throwable unused9) {
                                                                                                                                                                                                        lineNumberReader2 = null;
                                                                                                                                                                                                    }
                                                                                                                                                                                                }
                                                                                                                                                                                                map2.put("AD28", sb2.toString());
                                                                                                                                                                                                sb3 = new StringBuilder("00:");
                                                                                                                                                                                                linkedHashMapD2 = i.d("ro.hardware", "goldfish", "ro.kernel.qemu", str11);
                                                                                                                                                                                                linkedHashMapD2.put("ro.product.device", "generic");
                                                                                                                                                                                                linkedHashMapD2.put("ro.product.model", "sdk");
                                                                                                                                                                                                linkedHashMapD2.put("ro.product.brand", "generic");
                                                                                                                                                                                                linkedHashMapD2.put("ro.product.name", "sdk");
                                                                                                                                                                                                linkedHashMapD2.put("ro.build.fingerprint", "test-keys");
                                                                                                                                                                                                linkedHashMapD2.put("ro.product.manufacturer", "unknow");
                                                                                                                                                                                                for (String str27 : linkedHashMapD2.keySet()) {
                                                                                                                                                                                                    String str28 = (String) linkedHashMapD2.get(str27);
                                                                                                                                                                                                    strA2 = m.a.a(str27, CodeInputView.EMPTY_TEXT);
                                                                                                                                                                                                    if (strA2 == null) {
                                                                                                                                                                                                        c11 = '0';
                                                                                                                                                                                                    } else {
                                                                                                                                                                                                        c11 = '0';
                                                                                                                                                                                                    }
                                                                                                                                                                                                    sb3.append(c11);
                                                                                                                                                                                                }
                                                                                                                                                                                                map2.put("AD29", sb3.toString());
                                                                                                                                                                                                sb4 = new StringBuilder("00:");
                                                                                                                                                                                                Class.forName(new String[]{"dalvik.system.Taint"}[0]);
                                                                                                                                                                                                sb4.append(str11);
                                                                                                                                                                                                map2.put("AD30", sb4.toString());
                                                                                                                                                                                                sb5 = new StringBuilder("00:");
                                                                                                                                                                                                linkedHashMapD3 = i.d("BRAND", "generic", "BOARD", AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN);
                                                                                                                                                                                                linkedHashMapD3.put("DEVICE", "generic");
                                                                                                                                                                                                linkedHashMapD3.put("HARDWARE", "goldfish");
                                                                                                                                                                                                linkedHashMapD3.put("PRODUCT", "sdk");
                                                                                                                                                                                                linkedHashMapD3.put("MODEL", "sdk");
                                                                                                                                                                                                for (String str29 : linkedHashMapD3.keySet()) {
                                                                                                                                                                                                    try {
                                                                                                                                                                                                        str15 = (String) Build.class.getField(str29).get(null);
                                                                                                                                                                                                        String str30 = (String) linkedHashMapD3.get(str29);
                                                                                                                                                                                                        if (str15 != null) {
                                                                                                                                                                                                            lowerCase = str15.toLowerCase();
                                                                                                                                                                                                        } else {
                                                                                                                                                                                                            lowerCase = null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        if (lowerCase == null) {
                                                                                                                                                                                                            c10 = '0';
                                                                                                                                                                                                        } else {
                                                                                                                                                                                                            c10 = '0';
                                                                                                                                                                                                        }
                                                                                                                                                                                                        sb5.append(c10);
                                                                                                                                                                                                    } catch (Throwable th6) {
                                                                                                                                                                                                        try {
                                                                                                                                                                                                            o.b.e("SEC_SDK-tool", th6);
                                                                                                                                                                                                            sb5.append('0');
                                                                                                                                                                                                        } catch (Throwable th7) {
                                                                                                                                                                                                            sb5.append('0');
                                                                                                                                                                                                            throw th7;
                                                                                                                                                                                                        }
                                                                                                                                                                                                    }
                                                                                                                                                                                                }
                                                                                                                                                                                                map2.put("AD31", sb5.toString());
                                                                                                                                                                                                map2.put("AD32", String.valueOf(m.a.p()));
                                                                                                                                                                                                str12 = SystemClock.elapsedRealtime() + CodeInputView.EMPTY_TEXT;
                                                                                                                                                                                                map2.put("AD33", str12);
                                                                                                                                                                                                keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
                                                                                                                                                                                                if (keyguardManager == null) {
                                                                                                                                                                                                    map3 = map2;
                                                                                                                                                                                                    str13 = "0:0";
                                                                                                                                                                                                } else {
                                                                                                                                                                                                    map3 = map2;
                                                                                                                                                                                                    str13 = "0:0";
                                                                                                                                                                                                }
                                                                                                                                                                                                HashMap map5 = map3;
                                                                                                                                                                                                map5.put("AD34", str13);
                                                                                                                                                                                                intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                                                                                                                                                                                                if (intentRegisterReceiver == null) {
                                                                                                                                                                                                    string5 = CodeInputView.EMPTY_TEXT;
                                                                                                                                                                                                } else {
                                                                                                                                                                                                    int intExtra2 = intentRegisterReceiver.getIntExtra("level", -1);
                                                                                                                                                                                                    intExtra = intentRegisterReceiver.getIntExtra(AHEScrollableLayout.MSG_PROPERTY_status, -1);
                                                                                                                                                                                                    if (intExtra != 2) {
                                                                                                                                                                                                        z10 = false;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    ?? sb7 = new StringBuilder();
                                                                                                                                                                                                    if (z10) {
                                                                                                                                                                                                        str11 = str10;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    sb7.append(str11);
                                                                                                                                                                                                    sb7.append(r6);
                                                                                                                                                                                                    sb7.append(intExtra2);
                                                                                                                                                                                                    string5 = sb7.toString();
                                                                                                                                                                                                }
                                                                                                                                                                                                map5.put("AD35", string5);
                                                                                                                                                                                                map5.put("AD36", m.a.k(context));
                                                                                                                                                                                                displayName = TimeZone.getDefault().getDisplayName(false, 0);
                                                                                                                                                                                                if (displayName == null) {
                                                                                                                                                                                                    displayName = CodeInputView.EMPTY_TEXT;
                                                                                                                                                                                                }
                                                                                                                                                                                                map5.put("AD37", displayName);
                                                                                                                                                                                                string6 = Locale.getDefault().toString();
                                                                                                                                                                                                if (string6 != null) {
                                                                                                                                                                                                    str23 = string6;
                                                                                                                                                                                                }
                                                                                                                                                                                                map5.put("AD38", str23);
                                                                                                                                                                                                i12 = 0;
                                                                                                                                                                                                i12 = Settings.System.getInt(context.getContentResolver(), "airplane_mode_on", 0);
                                                                                                                                                                                                if (i12 == 1) {
                                                                                                                                                                                                    str14 = "1";
                                                                                                                                                                                                } else {
                                                                                                                                                                                                    str14 = SplashScreen.track.spmD;
                                                                                                                                                                                                }
                                                                                                                                                                                                map5.put("AD39", str14);
                                                                                                                                                                                                map5.put("AD40", m.a.q(context));
                                                                                                                                                                                                StatFs statFs3 = new StatFs(Environment.getDataDirectory().getPath());
                                                                                                                                                                                                availableBlocks = ((long) statFs3.getAvailableBlocks()) * ((long) statFs3.getBlockSize());
                                                                                                                                                                                                map5.put("AD41", androidx.credentials.e.b(availableBlocks, CodeInputView.EMPTY_TEXT));
                                                                                                                                                                                                map5.put("AD42", m.a.c());
                                                                                                                                                                                                map5.put("AD100", m.a.f());
                                                                                                                                                                                                map5.put("AD102", nativeProp);
                                                                                                                                                                                                map5.put("AD104", nativeProp);
                                                                                                                                                                                                map5.put("AD107", e(context));
                                                                                                                                                                                                map5.put("AD108", nativeProp);
                                                                                                                                                                                                map5.put("AD111", nativeProp);
                                                                                                                                                                                                map5.put("AL3", m.a.r(context));
                                                                                                                                                                                                return map5;
                                                                                                                                                                                            }
                                                                                                                                                                                        } else {
                                                                                                                                                                                            str10 = str24;
                                                                                                                                                                                            str11 = str25;
                                                                                                                                                                                            sb6.append(str10);
                                                                                                                                                                                        }
                                                                                                                                                                                        try {
                                                                                                                                                                                            i13++;
                                                                                                                                                                                            str25 = str11;
                                                                                                                                                                                            str24 = str10;
                                                                                                                                                                                        } catch (Throwable th8) {
                                                                                                                                                                                            th = th8;
                                                                                                                                                                                            o.b.e("SEC_SDK-tool", th);
                                                                                                                                                                                            string4 = CodeInputView.EMPTY_TEXT;
                                                                                                                                                                                            map2.put("AD27", string4);
                                                                                                                                                                                            sb2 = new StringBuilder("00:");
                                                                                                                                                                                            linkedHashMapD = i.d("/system/build.prop", "ro.product.name=sdk", "/proc/tty/drivers", "goldfish");
                                                                                                                                                                                            linkedHashMapD.put(r13, "goldfish");
                                                                                                                                                                                            while (r10.hasNext()) {
                                                                                                                                                                                                lineNumberReader2 = new LineNumberReader(new InputStreamReader(new FileInputStream(str26)));
                                                                                                                                                                                                while (true) {
                                                                                                                                                                                                    line = lineNumberReader2.readLine();
                                                                                                                                                                                                    if (line != null) {
                                                                                                                                                                                                        c12 = '0';
                                                                                                                                                                                                        break;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    if (line.toLowerCase().contains((CharSequence) linkedHashMapD.get(str26))) {
                                                                                                                                                                                                        c12 = '1';
                                                                                                                                                                                                        break;
                                                                                                                                                                                                    }
                                                                                                                                                                                                }
                                                                                                                                                                                                sb2.append(c12);
                                                                                                                                                                                                lineNumberReader2.close();
                                                                                                                                                                                            }
                                                                                                                                                                                            map2.put("AD28", sb2.toString());
                                                                                                                                                                                            sb3 = new StringBuilder("00:");
                                                                                                                                                                                            linkedHashMapD2 = i.d("ro.hardware", "goldfish", "ro.kernel.qemu", str11);
                                                                                                                                                                                            linkedHashMapD2.put("ro.product.device", "generic");
                                                                                                                                                                                            linkedHashMapD2.put("ro.product.model", "sdk");
                                                                                                                                                                                            linkedHashMapD2.put("ro.product.brand", "generic");
                                                                                                                                                                                            linkedHashMapD2.put("ro.product.name", "sdk");
                                                                                                                                                                                            linkedHashMapD2.put("ro.build.fingerprint", "test-keys");
                                                                                                                                                                                            linkedHashMapD2.put("ro.product.manufacturer", "unknow");
                                                                                                                                                                                            while (r7.hasNext()) {
                                                                                                                                                                                                String str210 = (String) linkedHashMapD2.get(str27);
                                                                                                                                                                                                strA2 = m.a.a(str27, CodeInputView.EMPTY_TEXT);
                                                                                                                                                                                                if (strA2 == null) {
                                                                                                                                                                                                    c11 = '0';
                                                                                                                                                                                                } else {
                                                                                                                                                                                                    c11 = '0';
                                                                                                                                                                                                }
                                                                                                                                                                                                sb3.append(c11);
                                                                                                                                                                                            }
                                                                                                                                                                                            map2.put("AD29", sb3.toString());
                                                                                                                                                                                            sb4 = new StringBuilder("00:");
                                                                                                                                                                                            Class.forName(new String[]{"dalvik.system.Taint"}[0]);
                                                                                                                                                                                            sb4.append(str11);
                                                                                                                                                                                            map2.put("AD30", sb4.toString());
                                                                                                                                                                                            sb5 = new StringBuilder("00:");
                                                                                                                                                                                            linkedHashMapD3 = i.d("BRAND", "generic", "BOARD", AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN);
                                                                                                                                                                                            linkedHashMapD3.put("DEVICE", "generic");
                                                                                                                                                                                            linkedHashMapD3.put("HARDWARE", "goldfish");
                                                                                                                                                                                            linkedHashMapD3.put("PRODUCT", "sdk");
                                                                                                                                                                                            linkedHashMapD3.put("MODEL", "sdk");
                                                                                                                                                                                            while (r7.hasNext()) {
                                                                                                                                                                                                str15 = (String) Build.class.getField(str29).get(null);
                                                                                                                                                                                                String str31 = (String) linkedHashMapD3.get(str29);
                                                                                                                                                                                                if (str15 != null) {
                                                                                                                                                                                                    lowerCase = str15.toLowerCase();
                                                                                                                                                                                                } else {
                                                                                                                                                                                                    lowerCase = null;
                                                                                                                                                                                                }
                                                                                                                                                                                                if (lowerCase == null) {
                                                                                                                                                                                                    c10 = '0';
                                                                                                                                                                                                } else {
                                                                                                                                                                                                    c10 = '0';
                                                                                                                                                                                                }
                                                                                                                                                                                                sb5.append(c10);
                                                                                                                                                                                            }
                                                                                                                                                                                            map2.put("AD31", sb5.toString());
                                                                                                                                                                                            map2.put("AD32", String.valueOf(m.a.p()));
                                                                                                                                                                                            str12 = SystemClock.elapsedRealtime() + CodeInputView.EMPTY_TEXT;
                                                                                                                                                                                            map2.put("AD33", str12);
                                                                                                                                                                                            keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
                                                                                                                                                                                            if (keyguardManager == null) {
                                                                                                                                                                                                map3 = map2;
                                                                                                                                                                                                str13 = "0:0";
                                                                                                                                                                                            } else {
                                                                                                                                                                                                map3 = map2;
                                                                                                                                                                                                str13 = "0:0";
                                                                                                                                                                                            }
                                                                                                                                                                                            HashMap map6 = map3;
                                                                                                                                                                                            map6.put("AD34", str13);
                                                                                                                                                                                            intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                                                                                                                                                                                            if (intentRegisterReceiver == null) {
                                                                                                                                                                                                string5 = CodeInputView.EMPTY_TEXT;
                                                                                                                                                                                            } else {
                                                                                                                                                                                                int intExtra3 = intentRegisterReceiver.getIntExtra("level", -1);
                                                                                                                                                                                                intExtra = intentRegisterReceiver.getIntExtra(AHEScrollableLayout.MSG_PROPERTY_status, -1);
                                                                                                                                                                                                if (intExtra != 2) {
                                                                                                                                                                                                    z10 = false;
                                                                                                                                                                                                }
                                                                                                                                                                                                ?? sb8 = new StringBuilder();
                                                                                                                                                                                                if (z10) {
                                                                                                                                                                                                    str11 = str10;
                                                                                                                                                                                                }
                                                                                                                                                                                                sb8.append(str11);
                                                                                                                                                                                                sb8.append(r6);
                                                                                                                                                                                                sb8.append(intExtra3);
                                                                                                                                                                                                string5 = sb8.toString();
                                                                                                                                                                                            }
                                                                                                                                                                                            map6.put("AD35", string5);
                                                                                                                                                                                            map6.put("AD36", m.a.k(context));
                                                                                                                                                                                            displayName = TimeZone.getDefault().getDisplayName(false, 0);
                                                                                                                                                                                            if (displayName == null) {
                                                                                                                                                                                                displayName = CodeInputView.EMPTY_TEXT;
                                                                                                                                                                                            }
                                                                                                                                                                                            map6.put("AD37", displayName);
                                                                                                                                                                                            string6 = Locale.getDefault().toString();
                                                                                                                                                                                            if (string6 != null) {
                                                                                                                                                                                                str23 = string6;
                                                                                                                                                                                            }
                                                                                                                                                                                            map6.put("AD38", str23);
                                                                                                                                                                                            i12 = 0;
                                                                                                                                                                                            i12 = Settings.System.getInt(context.getContentResolver(), "airplane_mode_on", 0);
                                                                                                                                                                                            if (i12 == 1) {
                                                                                                                                                                                                str14 = "1";
                                                                                                                                                                                            } else {
                                                                                                                                                                                                str14 = SplashScreen.track.spmD;
                                                                                                                                                                                            }
                                                                                                                                                                                            map6.put("AD39", str14);
                                                                                                                                                                                            map6.put("AD40", m.a.q(context));
                                                                                                                                                                                            StatFs statFs4 = new StatFs(Environment.getDataDirectory().getPath());
                                                                                                                                                                                            availableBlocks = ((long) statFs4.getAvailableBlocks()) * ((long) statFs4.getBlockSize());
                                                                                                                                                                                            map6.put("AD41", androidx.credentials.e.b(availableBlocks, CodeInputView.EMPTY_TEXT));
                                                                                                                                                                                            map6.put("AD42", m.a.c());
                                                                                                                                                                                            map6.put("AD100", m.a.f());
                                                                                                                                                                                            map6.put("AD102", nativeProp);
                                                                                                                                                                                            map6.put("AD104", nativeProp);
                                                                                                                                                                                            map6.put("AD107", e(context));
                                                                                                                                                                                            map6.put("AD108", nativeProp);
                                                                                                                                                                                            map6.put("AD111", nativeProp);
                                                                                                                                                                                            map6.put("AL3", m.a.r(context));
                                                                                                                                                                                            return map6;
                                                                                                                                                                                        }
                                                                                                                                                                                    }
                                                                                                                                                                                    str10 = str24;
                                                                                                                                                                                    str11 = str25;
                                                                                                                                                                                    string4 = sb6.toString();
                                                                                                                                                                                    map2.put("AD27", string4);
                                                                                                                                                                                    sb2 = new StringBuilder("00:");
                                                                                                                                                                                    linkedHashMapD = i.d("/system/build.prop", "ro.product.name=sdk", "/proc/tty/drivers", "goldfish");
                                                                                                                                                                                    linkedHashMapD.put(r13, "goldfish");
                                                                                                                                                                                    while (r10.hasNext()) {
                                                                                                                                                                                        lineNumberReader2 = new LineNumberReader(new InputStreamReader(new FileInputStream(str26)));
                                                                                                                                                                                        while (true) {
                                                                                                                                                                                            line = lineNumberReader2.readLine();
                                                                                                                                                                                            if (line != null) {
                                                                                                                                                                                                c12 = '0';
                                                                                                                                                                                                break;
                                                                                                                                                                                            }
                                                                                                                                                                                            if (line.toLowerCase().contains((CharSequence) linkedHashMapD.get(str26))) {
                                                                                                                                                                                                c12 = '1';
                                                                                                                                                                                                break;
                                                                                                                                                                                            }
                                                                                                                                                                                        }
                                                                                                                                                                                        sb2.append(c12);
                                                                                                                                                                                        lineNumberReader2.close();
                                                                                                                                                                                    }
                                                                                                                                                                                    map2.put("AD28", sb2.toString());
                                                                                                                                                                                    sb3 = new StringBuilder("00:");
                                                                                                                                                                                    linkedHashMapD2 = i.d("ro.hardware", "goldfish", "ro.kernel.qemu", str11);
                                                                                                                                                                                    linkedHashMapD2.put("ro.product.device", "generic");
                                                                                                                                                                                    linkedHashMapD2.put("ro.product.model", "sdk");
                                                                                                                                                                                    linkedHashMapD2.put("ro.product.brand", "generic");
                                                                                                                                                                                    linkedHashMapD2.put("ro.product.name", "sdk");
                                                                                                                                                                                    linkedHashMapD2.put("ro.build.fingerprint", "test-keys");
                                                                                                                                                                                    linkedHashMapD2.put("ro.product.manufacturer", "unknow");
                                                                                                                                                                                    while (r7.hasNext()) {
                                                                                                                                                                                        String str211 = (String) linkedHashMapD2.get(str27);
                                                                                                                                                                                        strA2 = m.a.a(str27, CodeInputView.EMPTY_TEXT);
                                                                                                                                                                                        if (strA2 == null) {
                                                                                                                                                                                            c11 = '0';
                                                                                                                                                                                        } else {
                                                                                                                                                                                            c11 = '0';
                                                                                                                                                                                        }
                                                                                                                                                                                        sb3.append(c11);
                                                                                                                                                                                    }
                                                                                                                                                                                    map2.put("AD29", sb3.toString());
                                                                                                                                                                                    sb4 = new StringBuilder("00:");
                                                                                                                                                                                    Class.forName(new String[]{"dalvik.system.Taint"}[0]);
                                                                                                                                                                                    sb4.append(str11);
                                                                                                                                                                                    map2.put("AD30", sb4.toString());
                                                                                                                                                                                    sb5 = new StringBuilder("00:");
                                                                                                                                                                                    linkedHashMapD3 = i.d("BRAND", "generic", "BOARD", AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN);
                                                                                                                                                                                    linkedHashMapD3.put("DEVICE", "generic");
                                                                                                                                                                                    linkedHashMapD3.put("HARDWARE", "goldfish");
                                                                                                                                                                                    linkedHashMapD3.put("PRODUCT", "sdk");
                                                                                                                                                                                    linkedHashMapD3.put("MODEL", "sdk");
                                                                                                                                                                                    while (r7.hasNext()) {
                                                                                                                                                                                        str15 = (String) Build.class.getField(str29).get(null);
                                                                                                                                                                                        String str32 = (String) linkedHashMapD3.get(str29);
                                                                                                                                                                                        if (str15 != null) {
                                                                                                                                                                                            lowerCase = str15.toLowerCase();
                                                                                                                                                                                        } else {
                                                                                                                                                                                            lowerCase = null;
                                                                                                                                                                                        }
                                                                                                                                                                                        if (lowerCase == null) {
                                                                                                                                                                                            c10 = '0';
                                                                                                                                                                                        } else {
                                                                                                                                                                                            c10 = '0';
                                                                                                                                                                                        }
                                                                                                                                                                                        sb5.append(c10);
                                                                                                                                                                                    }
                                                                                                                                                                                    map2.put("AD31", sb5.toString());
                                                                                                                                                                                    map2.put("AD32", String.valueOf(m.a.p()));
                                                                                                                                                                                    str12 = SystemClock.elapsedRealtime() + CodeInputView.EMPTY_TEXT;
                                                                                                                                                                                    map2.put("AD33", str12);
                                                                                                                                                                                    keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
                                                                                                                                                                                    if (keyguardManager == null) {
                                                                                                                                                                                        map3 = map2;
                                                                                                                                                                                        str13 = "0:0";
                                                                                                                                                                                    } else {
                                                                                                                                                                                        map3 = map2;
                                                                                                                                                                                        str13 = "0:0";
                                                                                                                                                                                    }
                                                                                                                                                                                    HashMap map7 = map3;
                                                                                                                                                                                    map7.put("AD34", str13);
                                                                                                                                                                                    intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                                                                                                                                                                                    if (intentRegisterReceiver == null) {
                                                                                                                                                                                        string5 = CodeInputView.EMPTY_TEXT;
                                                                                                                                                                                    } else {
                                                                                                                                                                                        int intExtra4 = intentRegisterReceiver.getIntExtra("level", -1);
                                                                                                                                                                                        intExtra = intentRegisterReceiver.getIntExtra(AHEScrollableLayout.MSG_PROPERTY_status, -1);
                                                                                                                                                                                        if (intExtra != 2) {
                                                                                                                                                                                            z10 = false;
                                                                                                                                                                                        }
                                                                                                                                                                                        ?? sb9 = new StringBuilder();
                                                                                                                                                                                        if (z10) {
                                                                                                                                                                                            str11 = str10;
                                                                                                                                                                                        }
                                                                                                                                                                                        sb9.append(str11);
                                                                                                                                                                                        sb9.append(r6);
                                                                                                                                                                                        sb9.append(intExtra4);
                                                                                                                                                                                        string5 = sb9.toString();
                                                                                                                                                                                    }
                                                                                                                                                                                    map7.put("AD35", string5);
                                                                                                                                                                                    map7.put("AD36", m.a.k(context));
                                                                                                                                                                                    displayName = TimeZone.getDefault().getDisplayName(false, 0);
                                                                                                                                                                                    if (displayName == null) {
                                                                                                                                                                                        displayName = CodeInputView.EMPTY_TEXT;
                                                                                                                                                                                    }
                                                                                                                                                                                    map7.put("AD37", displayName);
                                                                                                                                                                                    string6 = Locale.getDefault().toString();
                                                                                                                                                                                    if (string6 != null) {
                                                                                                                                                                                        str23 = string6;
                                                                                                                                                                                    }
                                                                                                                                                                                    map7.put("AD38", str23);
                                                                                                                                                                                    i12 = 0;
                                                                                                                                                                                    i12 = Settings.System.getInt(context.getContentResolver(), "airplane_mode_on", 0);
                                                                                                                                                                                    if (i12 == 1) {
                                                                                                                                                                                        str14 = "1";
                                                                                                                                                                                    } else {
                                                                                                                                                                                        str14 = SplashScreen.track.spmD;
                                                                                                                                                                                    }
                                                                                                                                                                                    map7.put("AD39", str14);
                                                                                                                                                                                    map7.put("AD40", m.a.q(context));
                                                                                                                                                                                    StatFs statFs5 = new StatFs(Environment.getDataDirectory().getPath());
                                                                                                                                                                                    availableBlocks = ((long) statFs5.getAvailableBlocks()) * ((long) statFs5.getBlockSize());
                                                                                                                                                                                    map7.put("AD41", androidx.credentials.e.b(availableBlocks, CodeInputView.EMPTY_TEXT));
                                                                                                                                                                                    map7.put("AD42", m.a.c());
                                                                                                                                                                                    map7.put("AD100", m.a.f());
                                                                                                                                                                                    map7.put("AD102", nativeProp);
                                                                                                                                                                                    map7.put("AD104", nativeProp);
                                                                                                                                                                                    map7.put("AD107", e(context));
                                                                                                                                                                                    map7.put("AD108", nativeProp);
                                                                                                                                                                                    map7.put("AD111", nativeProp);
                                                                                                                                                                                    map7.put("AL3", m.a.r(context));
                                                                                                                                                                                    return map7;
                                                                                                                                                                                } catch (Throwable th9) {
                                                                                                                                                                                    if (lineNumberReader != null) {
                                                                                                                                                                                        try {
                                                                                                                                                                                            lineNumberReader.close();
                                                                                                                                                                                        } catch (Throwable unused10) {
                                                                                                                                                                                        }
                                                                                                                                                                                    }
                                                                                                                                                                                    if (inputStreamReader != null) {
                                                                                                                                                                                        try {
                                                                                                                                                                                            inputStreamReader.close();
                                                                                                                                                                                        } catch (Throwable unused11) {
                                                                                                                                                                                        }
                                                                                                                                                                                    }
                                                                                                                                                                                    if (fileInputStream == null) {
                                                                                                                                                                                        throw th9;
                                                                                                                                                                                    }
                                                                                                                                                                                    try {
                                                                                                                                                                                        fileInputStream.close();
                                                                                                                                                                                        throw th9;
                                                                                                                                                                                    } catch (Throwable unused12) {
                                                                                                                                                                                        throw th9;
                                                                                                                                                                                    }
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                        i15++;
                                                                                                                                                                    }
                                                                                                                                                                } catch (Throwable th10) {
                                                                                                                                                                    th = th10;
                                                                                                                                                                    r6 = obj2;
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                            r10 = obj2;
                                                                                                                                                            break;
                                                                                                                                                        }
                                                                                                                                                    } catch (Throwable th11) {
                                                                                                                                                        th = th11;
                                                                                                                                                        o.b.e("SEC_SDK-tool", th);
                                                                                                                                                        address = CodeInputView.EMPTY_TEXT;
                                                                                                                                                    }
                                                                                                                                                    if (y(string) || "02:00:00:00:00:00".equals(string)) {
                                                                                                                                                        string = Settings.Secure.getString(context.getContentResolver(), "bluetooth_address");
                                                                                                                                                    }
                                                                                                                                                    if (string == null) {
                                                                                                                                                    }
                                                                                                                                                    string2 = Settings.Secure.getString(context.getContentResolver(), "android_id");
                                                                                                                                                    if (string2 == null) {
                                                                                                                                                        string2 = CodeInputView.EMPTY_TEXT;
                                                                                                                                                    }
                                                                                                                                                    nativeProp = JNIBridge.getNativeProp(context, "AD102", (String) null);
                                                                                                                                                    str3 = string;
                                                                                                                                                    String nativeProp2 = JNIBridge.getNativeProp(context, "AD104", CodeInputView.EMPTY_TEXT);
                                                                                                                                                    String nativeProp3 = JNIBridge.getNativeProp(context, "AD108", (String) null);
                                                                                                                                                    if (APSecuritySdk.getMediaId) {
                                                                                                                                                        i10 = 145;
                                                                                                                                                    } else {
                                                                                                                                                        i10 = 129;
                                                                                                                                                    }
                                                                                                                                                    str4 = string2;
                                                                                                                                                    String nativeProp4 = JNIBridge.getNativeProp(context, "dynData", String.valueOf(i10));
                                                                                                                                                    if (bVar != null) {
                                                                                                                                                        if (y(strD)) {
                                                                                                                                                            str17 = bVar.f14481a;
                                                                                                                                                            if (str17 == null) {
                                                                                                                                                                str17 = CodeInputView.EMPTY_TEXT;
                                                                                                                                                            }
                                                                                                                                                        } else {
                                                                                                                                                            str17 = strD;
                                                                                                                                                        }
                                                                                                                                                        if (y(strG)) {
                                                                                                                                                            str18 = str17;
                                                                                                                                                            str21 = bVar.f14482b;
                                                                                                                                                            if (str21 == null) {
                                                                                                                                                                strG = CodeInputView.EMPTY_TEXT;
                                                                                                                                                            } else {
                                                                                                                                                                strG = str21;
                                                                                                                                                            }
                                                                                                                                                        } else {
                                                                                                                                                            str18 = str17;
                                                                                                                                                        }
                                                                                                                                                        if (y(strI)) {
                                                                                                                                                            str20 = bVar.f14483c;
                                                                                                                                                            if (str20 == null) {
                                                                                                                                                                strI = CodeInputView.EMPTY_TEXT;
                                                                                                                                                            } else {
                                                                                                                                                                strI = str20;
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        if (y(str3)) {
                                                                                                                                                            str19 = bVar.f14484d;
                                                                                                                                                            if (str19 == null) {
                                                                                                                                                                str19 = CodeInputView.EMPTY_TEXT;
                                                                                                                                                            }
                                                                                                                                                        } else {
                                                                                                                                                            str19 = str3;
                                                                                                                                                        }
                                                                                                                                                        if (y(str4)) {
                                                                                                                                                            str8 = bVar.f14485e;
                                                                                                                                                            if (str8 == null) {
                                                                                                                                                                str8 = CodeInputView.EMPTY_TEXT;
                                                                                                                                                            }
                                                                                                                                                        } else {
                                                                                                                                                            str8 = str4;
                                                                                                                                                        }
                                                                                                                                                        str5 = str18;
                                                                                                                                                        str6 = strG;
                                                                                                                                                        str7 = str19;
                                                                                                                                                    } else {
                                                                                                                                                        str5 = strD;
                                                                                                                                                        str6 = strG;
                                                                                                                                                        str7 = str3;
                                                                                                                                                        nativeProp = nativeProp;
                                                                                                                                                        strI = strI;
                                                                                                                                                        str8 = str4;
                                                                                                                                                    }
                                                                                                                                                    JSONObject jSONObject3 = new JSONObject();
                                                                                                                                                    jSONObject3.put("imei", str5);
                                                                                                                                                    jSONObject3.put("imsi", str6);
                                                                                                                                                    if (strI == null) {
                                                                                                                                                        str16 = CodeInputView.EMPTY_TEXT;
                                                                                                                                                    } else {
                                                                                                                                                        str16 = strI;
                                                                                                                                                    }
                                                                                                                                                    jSONObject3.put("mac", str16);
                                                                                                                                                    jSONObject3.put("bluetoothmac", str7);
                                                                                                                                                    jSONObject3.put("gsi", str8);
                                                                                                                                                    p.a.b(context, "device_feature_prefs_name", "device_feature_prefs_key", jSONObject3.toString());
                                                                                                                                                    map2 = map;
                                                                                                                                                    map2.put("AD1", str5);
                                                                                                                                                    map2.put("AD2", str6);
                                                                                                                                                    r6 = -1;
                                                                                                                                                    String str33 = str22;
                                                                                                                                                    sensorManager2 = (SensorManager) context.getSystemService(str33);
                                                                                                                                                    r12 = r16;
                                                                                                                                                    if (sensorManager2 != null || (sensorList2 = sensorManager2.getSensorList(-1)) == null || sensorList2.size() <= 0) {
                                                                                                                                                        r12 = r16;
                                                                                                                                                        r12 = r16;
                                                                                                                                                        r12 = r16;
                                                                                                                                                        strB = null;
                                                                                                                                                        r13 = r12;
                                                                                                                                                    } else {
                                                                                                                                                        r12 = r16;
                                                                                                                                                        r12 = r16;
                                                                                                                                                        StringBuilder sb10 = new StringBuilder();
                                                                                                                                                        r16 = r16;
                                                                                                                                                        for (Sensor sensor2 : sensorList2) {
                                                                                                                                                            sb10.append(sensor2.getName());
                                                                                                                                                            int version = sensor2.getVersion();
                                                                                                                                                            sb10.append(version);
                                                                                                                                                            sb10.append(sensor2.getVendor());
                                                                                                                                                            r16 = version;
                                                                                                                                                        }
                                                                                                                                                        strB = B(sb10.toString());
                                                                                                                                                        r13 = r16;
                                                                                                                                                    }
                                                                                                                                                    if (strB == null) {
                                                                                                                                                        strB = CodeInputView.EMPTY_TEXT;
                                                                                                                                                    }
                                                                                                                                                    map2.put("AD3", strB);
                                                                                                                                                    map2.put("AD5", m.a.m(context));
                                                                                                                                                    map2.put("AD6", m.a.o(context));
                                                                                                                                                    map2.put("AD7", m.a.l(context));
                                                                                                                                                    map2.put("AD8", strI);
                                                                                                                                                    if (v(context, "android.permission.READ_PHONE_STATE")) {
                                                                                                                                                        try {
                                                                                                                                                            telephonyManager = (TelephonyManager) context.getSystemService("phone");
                                                                                                                                                            if (telephonyManager != null) {
                                                                                                                                                                simSerialNumber = telephonyManager.getSimSerialNumber();
                                                                                                                                                                try {
                                                                                                                                                                    if (y(simSerialNumber)) {
                                                                                                                                                                        simSerialNumber = CodeInputView.EMPTY_TEXT;
                                                                                                                                                                    }
                                                                                                                                                                } catch (Throwable th12) {
                                                                                                                                                                    th = th12;
                                                                                                                                                                    o.b.e("SEC_SDK-tool", th);
                                                                                                                                                                }
                                                                                                                                                            } else {
                                                                                                                                                                simSerialNumber = CodeInputView.EMPTY_TEXT;
                                                                                                                                                            }
                                                                                                                                                        } catch (Throwable th13) {
                                                                                                                                                            th = th13;
                                                                                                                                                            simSerialNumber = CodeInputView.EMPTY_TEXT;
                                                                                                                                                        }
                                                                                                                                                    } else {
                                                                                                                                                        simSerialNumber = CodeInputView.EMPTY_TEXT;
                                                                                                                                                    }
                                                                                                                                                    map2.put("AD9", simSerialNumber);
                                                                                                                                                    map2.put("AD10", str8);
                                                                                                                                                    strTrim = "0000000000000000";
                                                                                                                                                    r13 = "/proc/cpuinfo";
                                                                                                                                                    fileInputStream = new FileInputStream(new File((String) r13));
                                                                                                                                                    inputStreamReader = new InputStreamReader(fileInputStream);
                                                                                                                                                    lineNumberReader = new LineNumberReader(inputStreamReader);
                                                                                                                                                    i15 = 1;
                                                                                                                                                    lineNumberReader.close();
                                                                                                                                                    inputStreamReader.close();
                                                                                                                                                    fileInputStream.close();
                                                                                                                                                    r6 = r10;
                                                                                                                                                    r13 = r13;
                                                                                                                                                    if (strTrim == null) {
                                                                                                                                                        strTrim = CodeInputView.EMPTY_TEXT;
                                                                                                                                                    }
                                                                                                                                                    map2.put("AD11", strTrim);
                                                                                                                                                    map2.put("AD12", m.a.h());
                                                                                                                                                    map2.put("AD13", m.a.j());
                                                                                                                                                    fileReader = new FileReader("/proc/meminfo");
                                                                                                                                                    bufferedReader = new BufferedReader(fileReader, AHEWidgetNode.AHE_WIDGET_NODE_IS_PRE_RENDERED);
                                                                                                                                                    line2 = bufferedReader.readLine();
                                                                                                                                                    if (line2 != null) {
                                                                                                                                                        z10 = true;
                                                                                                                                                        j10 = Integer.parseInt(line2.split("\\s+")[1]);
                                                                                                                                                    } else {
                                                                                                                                                        z10 = true;
                                                                                                                                                        j10 = 0;
                                                                                                                                                    }
                                                                                                                                                    fileReader.close();
                                                                                                                                                    bufferedReader.close();
                                                                                                                                                    map2.put("AD14", CodeInputView.EMPTY_TEXT + j10);
                                                                                                                                                    StatFs statFs6 = new StatFs(Environment.getDataDirectory().getPath());
                                                                                                                                                    blockCount = ((long) statFs6.getBlockCount()) * ((long) statFs6.getBlockSize());
                                                                                                                                                    map2.put("AD15", CodeInputView.EMPTY_TEXT + blockCount);
                                                                                                                                                    if ("mounted".equals(Environment.getExternalStorageState())) {
                                                                                                                                                        StatFs statFs7 = new StatFs(Environment.getExternalStorageDirectory().getPath());
                                                                                                                                                        blockCount2 = ((long) statFs7.getBlockCount()) * ((long) statFs7.getBlockSize());
                                                                                                                                                    } else {
                                                                                                                                                        blockCount2 = 0;
                                                                                                                                                    }
                                                                                                                                                    map2.put("AD16", CodeInputView.EMPTY_TEXT + blockCount2);
                                                                                                                                                    map2.put("AD18", str7);
                                                                                                                                                    telephonyManager3 = (TelephonyManager) context.getSystemService("phone");
                                                                                                                                                    if (telephonyManager3 != null) {
                                                                                                                                                        strValueOf = String.valueOf(telephonyManager3.getNetworkType());
                                                                                                                                                    } else {
                                                                                                                                                        strValueOf = CodeInputView.EMPTY_TEXT;
                                                                                                                                                    }
                                                                                                                                                    map2.put("AD19", strValueOf);
                                                                                                                                                    strA = m.a.a("gsm.version.baseband", "no message");
                                                                                                                                                    if (strA == null) {
                                                                                                                                                        strA = CodeInputView.EMPTY_TEXT;
                                                                                                                                                    }
                                                                                                                                                    map2.put("AD20", strA);
                                                                                                                                                    i14 = Build.VERSION.SDK_INT;
                                                                                                                                                    if (i14 < 29) {
                                                                                                                                                        serial = CodeInputView.EMPTY_TEXT;
                                                                                                                                                    } else if (i14 >= 28) {
                                                                                                                                                        serial = Build.SERIAL;
                                                                                                                                                    } else if (v(context, "android.permission.READ_PHONE_STATE")) {
                                                                                                                                                        serial = Build.getSerial();
                                                                                                                                                    } else {
                                                                                                                                                        serial = CodeInputView.EMPTY_TEXT;
                                                                                                                                                    }
                                                                                                                                                    if (serial == null) {
                                                                                                                                                        serial = CodeInputView.EMPTY_TEXT;
                                                                                                                                                    }
                                                                                                                                                    map2.put("AD23", serial);
                                                                                                                                                    jSONArray = new JSONArray();
                                                                                                                                                    sensorManager = (SensorManager) context.getSystemService(str33);
                                                                                                                                                    if (sensorManager != null && (sensorList = sensorManager.getSensorList(-1)) != null && sensorList.size() > 0) {
                                                                                                                                                        while (r0.hasNext()) {
                                                                                                                                                            if (sensor != null) {
                                                                                                                                                                JSONObject jSONObject4 = new JSONObject();
                                                                                                                                                                jSONObject4.put(WVPluginManager.KEY_NAME, sensor.getName());
                                                                                                                                                                jSONObject4.put("version", sensor.getVersion());
                                                                                                                                                                jSONObject4.put("vendor", sensor.getVendor());
                                                                                                                                                                jSONArray.put(jSONObject4);
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    string3 = jSONArray.toString();
                                                                                                                                                    if (y(string3)) {
                                                                                                                                                        str9 = CodeInputView.EMPTY_TEXT;
                                                                                                                                                    } else {
                                                                                                                                                        byteArrayInputStream = new ByteArrayInputStream(string3.getBytes("utf-8"));
                                                                                                                                                        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                                                                                                                                        gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream2);
                                                                                                                                                        bArr = new byte[1024];
                                                                                                                                                        while (true) {
                                                                                                                                                            i11 = byteArrayInputStream.read(bArr, 0, 1024);
                                                                                                                                                            if (i11 != -1) {
                                                                                                                                                                break;
                                                                                                                                                                break;
                                                                                                                                                            }
                                                                                                                                                            gZIPOutputStream.write(bArr, 0, i11);
                                                                                                                                                        }
                                                                                                                                                        gZIPOutputStream.flush();
                                                                                                                                                        gZIPOutputStream.close();
                                                                                                                                                        byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                                                                                                                                                        byteArrayOutputStream2.flush();
                                                                                                                                                        byteArrayOutputStream2.close();
                                                                                                                                                        byteArrayInputStream.close();
                                                                                                                                                        str9 = new String(Base64.encode(byteArray2, 2));
                                                                                                                                                    }
                                                                                                                                                    map2.put("AD24", str9);
                                                                                                                                                    telephonyManager2 = (TelephonyManager) context.getSystemService("phone");
                                                                                                                                                    if (telephonyManager2 != null) {
                                                                                                                                                        networkOperatorName = telephonyManager2.getNetworkOperatorName();
                                                                                                                                                    } else {
                                                                                                                                                        networkOperatorName = null;
                                                                                                                                                    }
                                                                                                                                                    if (networkOperatorName != null || "null".equals(networkOperatorName)) {
                                                                                                                                                        networkOperatorName = CodeInputView.EMPTY_TEXT;
                                                                                                                                                    }
                                                                                                                                                    map2.put("AD26", networkOperatorName);
                                                                                                                                                    sb6 = new StringBuilder();
                                                                                                                                                    strArr = new String[]{"/dev/qemu_pipe", "/dev/socket/qemud", "/system/lib/libc_malloc_debug_qemu.so", "/sys/qemu_trace", "/system/bin/qemu-props", "/dev/socket/genyd", "/dev/socket/baseband_genyd"};
                                                                                                                                                    sb6.append("00");
                                                                                                                                                    sb6.append(r6);
                                                                                                                                                    i13 = 0;
                                                                                                                                                    while (i13 < 7) {
                                                                                                                                                        if (new File(strArr[i13]).exists()) {
                                                                                                                                                            str11 = str25;
                                                                                                                                                            sb6.append(str11);
                                                                                                                                                            str10 = str24;
                                                                                                                                                        } else {
                                                                                                                                                            str10 = str24;
                                                                                                                                                            str11 = str25;
                                                                                                                                                            sb6.append(str10);
                                                                                                                                                        }
                                                                                                                                                        i13++;
                                                                                                                                                        str25 = str11;
                                                                                                                                                        str24 = str10;
                                                                                                                                                    }
                                                                                                                                                    str10 = str24;
                                                                                                                                                    str11 = str25;
                                                                                                                                                    string4 = sb6.toString();
                                                                                                                                                    map2.put("AD27", string4);
                                                                                                                                                    sb2 = new StringBuilder("00:");
                                                                                                                                                    linkedHashMapD = i.d("/system/build.prop", "ro.product.name=sdk", "/proc/tty/drivers", "goldfish");
                                                                                                                                                    linkedHashMapD.put(r13, "goldfish");
                                                                                                                                                    while (r10.hasNext()) {
                                                                                                                                                        lineNumberReader2 = new LineNumberReader(new InputStreamReader(new FileInputStream(str26)));
                                                                                                                                                        while (true) {
                                                                                                                                                            line = lineNumberReader2.readLine();
                                                                                                                                                            if (line != null) {
                                                                                                                                                                c12 = '0';
                                                                                                                                                                break;
                                                                                                                                                            }
                                                                                                                                                            if (line.toLowerCase().contains((CharSequence) linkedHashMapD.get(str26))) {
                                                                                                                                                                c12 = '1';
                                                                                                                                                                break;
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        sb2.append(c12);
                                                                                                                                                        lineNumberReader2.close();
                                                                                                                                                    }
                                                                                                                                                    map2.put("AD28", sb2.toString());
                                                                                                                                                    sb3 = new StringBuilder("00:");
                                                                                                                                                    linkedHashMapD2 = i.d("ro.hardware", "goldfish", "ro.kernel.qemu", str11);
                                                                                                                                                    linkedHashMapD2.put("ro.product.device", "generic");
                                                                                                                                                    linkedHashMapD2.put("ro.product.model", "sdk");
                                                                                                                                                    linkedHashMapD2.put("ro.product.brand", "generic");
                                                                                                                                                    linkedHashMapD2.put("ro.product.name", "sdk");
                                                                                                                                                    linkedHashMapD2.put("ro.build.fingerprint", "test-keys");
                                                                                                                                                    linkedHashMapD2.put("ro.product.manufacturer", "unknow");
                                                                                                                                                    while (r7.hasNext()) {
                                                                                                                                                        String str212 = (String) linkedHashMapD2.get(str27);
                                                                                                                                                        strA2 = m.a.a(str27, CodeInputView.EMPTY_TEXT);
                                                                                                                                                        if (strA2 == null && strA2.contains(str212)) {
                                                                                                                                                            c11 = '1';
                                                                                                                                                        } else {
                                                                                                                                                            c11 = '0';
                                                                                                                                                        }
                                                                                                                                                        sb3.append(c11);
                                                                                                                                                    }
                                                                                                                                                    map2.put("AD29", sb3.toString());
                                                                                                                                                    sb4 = new StringBuilder("00:");
                                                                                                                                                    Class.forName(new String[]{"dalvik.system.Taint"}[0]);
                                                                                                                                                    sb4.append(str11);
                                                                                                                                                    map2.put("AD30", sb4.toString());
                                                                                                                                                    sb5 = new StringBuilder("00:");
                                                                                                                                                    linkedHashMapD3 = i.d("BRAND", "generic", "BOARD", AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN);
                                                                                                                                                    linkedHashMapD3.put("DEVICE", "generic");
                                                                                                                                                    linkedHashMapD3.put("HARDWARE", "goldfish");
                                                                                                                                                    linkedHashMapD3.put("PRODUCT", "sdk");
                                                                                                                                                    linkedHashMapD3.put("MODEL", "sdk");
                                                                                                                                                    while (r7.hasNext()) {
                                                                                                                                                        str15 = (String) Build.class.getField(str29).get(null);
                                                                                                                                                        String str34 = (String) linkedHashMapD3.get(str29);
                                                                                                                                                        if (str15 != null) {
                                                                                                                                                            lowerCase = str15.toLowerCase();
                                                                                                                                                        } else {
                                                                                                                                                            lowerCase = null;
                                                                                                                                                        }
                                                                                                                                                        if (lowerCase == null && lowerCase.contains(str34)) {
                                                                                                                                                            c10 = '1';
                                                                                                                                                        } else {
                                                                                                                                                            c10 = '0';
                                                                                                                                                        }
                                                                                                                                                        sb5.append(c10);
                                                                                                                                                    }
                                                                                                                                                    map2.put("AD31", sb5.toString());
                                                                                                                                                    map2.put("AD32", String.valueOf(m.a.p()));
                                                                                                                                                    str12 = SystemClock.elapsedRealtime() + CodeInputView.EMPTY_TEXT;
                                                                                                                                                    map2.put("AD33", str12);
                                                                                                                                                    keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
                                                                                                                                                    if (keyguardManager == null && keyguardManager.isKeyguardSecure()) {
                                                                                                                                                        String[] strArr2 = {"/data/system/password.key", "/data/system/gesture.key", "/data/system/gatekeeper.password.key", "/data/system/gatekeeper.gesture.key", "/data/system/gatekeeper.pattern.key"};
                                                                                                                                                        int i16 = 0;
                                                                                                                                                        long jMax = 0;
                                                                                                                                                        for (int i17 = 5; i16 < i17; i17 = 5) {
                                                                                                                                                            try {
                                                                                                                                                                jLastModified = new File(strArr2[i16]).lastModified();
                                                                                                                                                            } catch (Throwable th14) {
                                                                                                                                                                o.b.e("SEC_SDK-tool", th14);
                                                                                                                                                                jLastModified = -1;
                                                                                                                                                            }
                                                                                                                                                            map3 = map2;
                                                                                                                                                            try {
                                                                                                                                                                jMax = Math.max(jLastModified, jMax);
                                                                                                                                                                i16++;
                                                                                                                                                                map2 = map3;
                                                                                                                                                            } catch (Throwable th15) {
                                                                                                                                                                th = th15;
                                                                                                                                                                o.b.e("SEC_SDK-tool", th);
                                                                                                                                                                str13 = CodeInputView.EMPTY_TEXT;
                                                                                                                                                                HashMap map8 = map3;
                                                                                                                                                                map8.put("AD34", str13);
                                                                                                                                                                intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                                                                                                                                                                if (intentRegisterReceiver == null) {
                                                                                                                                                                    string5 = CodeInputView.EMPTY_TEXT;
                                                                                                                                                                } else {
                                                                                                                                                                    int intExtra5 = intentRegisterReceiver.getIntExtra("level", -1);
                                                                                                                                                                    intExtra = intentRegisterReceiver.getIntExtra(AHEScrollableLayout.MSG_PROPERTY_status, -1);
                                                                                                                                                                    if (intExtra != 2) {
                                                                                                                                                                        z10 = false;
                                                                                                                                                                    }
                                                                                                                                                                    ?? sb11 = new StringBuilder();
                                                                                                                                                                    if (z10) {
                                                                                                                                                                        str11 = str10;
                                                                                                                                                                    }
                                                                                                                                                                    sb11.append(str11);
                                                                                                                                                                    sb11.append(r6);
                                                                                                                                                                    sb11.append(intExtra5);
                                                                                                                                                                    string5 = sb11.toString();
                                                                                                                                                                }
                                                                                                                                                                map8.put("AD35", string5);
                                                                                                                                                                map8.put("AD36", m.a.k(context));
                                                                                                                                                                displayName = TimeZone.getDefault().getDisplayName(false, 0);
                                                                                                                                                                if (displayName == null) {
                                                                                                                                                                    displayName = CodeInputView.EMPTY_TEXT;
                                                                                                                                                                }
                                                                                                                                                                map8.put("AD37", displayName);
                                                                                                                                                                string6 = Locale.getDefault().toString();
                                                                                                                                                                if (string6 != null) {
                                                                                                                                                                    str23 = string6;
                                                                                                                                                                }
                                                                                                                                                                map8.put("AD38", str23);
                                                                                                                                                                i12 = 0;
                                                                                                                                                                i12 = Settings.System.getInt(context.getContentResolver(), "airplane_mode_on", 0);
                                                                                                                                                                if (i12 == 1) {
                                                                                                                                                                    str14 = "1";
                                                                                                                                                                } else {
                                                                                                                                                                    str14 = SplashScreen.track.spmD;
                                                                                                                                                                }
                                                                                                                                                                map8.put("AD39", str14);
                                                                                                                                                                map8.put("AD40", m.a.q(context));
                                                                                                                                                                StatFs statFs8 = new StatFs(Environment.getDataDirectory().getPath());
                                                                                                                                                                availableBlocks = ((long) statFs8.getAvailableBlocks()) * ((long) statFs8.getBlockSize());
                                                                                                                                                                map8.put("AD41", androidx.credentials.e.b(availableBlocks, CodeInputView.EMPTY_TEXT));
                                                                                                                                                                map8.put("AD42", m.a.c());
                                                                                                                                                                map8.put("AD100", m.a.f());
                                                                                                                                                                map8.put("AD102", nativeProp);
                                                                                                                                                                map8.put("AD104", nativeProp2);
                                                                                                                                                                map8.put("AD107", e(context));
                                                                                                                                                                map8.put("AD108", nativeProp3);
                                                                                                                                                                map8.put("AD111", nativeProp4);
                                                                                                                                                                map8.put("AL3", m.a.r(context));
                                                                                                                                                                return map8;
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        map3 = map2;
                                                                                                                                                        str13 = "1:" + jMax;
                                                                                                                                                    } else {
                                                                                                                                                        map3 = map2;
                                                                                                                                                        str13 = "0:0";
                                                                                                                                                    }
                                                                                                                                                    HashMap map9 = map3;
                                                                                                                                                    map9.put("AD34", str13);
                                                                                                                                                    intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                                                                                                                                                    if (intentRegisterReceiver == null) {
                                                                                                                                                        string5 = CodeInputView.EMPTY_TEXT;
                                                                                                                                                    } else {
                                                                                                                                                        int intExtra6 = intentRegisterReceiver.getIntExtra("level", -1);
                                                                                                                                                        intExtra = intentRegisterReceiver.getIntExtra(AHEScrollableLayout.MSG_PROPERTY_status, -1);
                                                                                                                                                        if (intExtra != 2 && intExtra != 5) {
                                                                                                                                                            z10 = false;
                                                                                                                                                        }
                                                                                                                                                        ?? sb12 = new StringBuilder();
                                                                                                                                                        if (z10) {
                                                                                                                                                            str11 = str10;
                                                                                                                                                        }
                                                                                                                                                        sb12.append(str11);
                                                                                                                                                        sb12.append(r6);
                                                                                                                                                        sb12.append(intExtra6);
                                                                                                                                                        string5 = sb12.toString();
                                                                                                                                                    }
                                                                                                                                                    map9.put("AD35", string5);
                                                                                                                                                    map9.put("AD36", m.a.k(context));
                                                                                                                                                    displayName = TimeZone.getDefault().getDisplayName(false, 0);
                                                                                                                                                    if (displayName == null) {
                                                                                                                                                        displayName = CodeInputView.EMPTY_TEXT;
                                                                                                                                                    }
                                                                                                                                                    map9.put("AD37", displayName);
                                                                                                                                                    string6 = Locale.getDefault().toString();
                                                                                                                                                    if (string6 != null) {
                                                                                                                                                        str23 = string6;
                                                                                                                                                    }
                                                                                                                                                    map9.put("AD38", str23);
                                                                                                                                                    i12 = 0;
                                                                                                                                                    i12 = Settings.System.getInt(context.getContentResolver(), "airplane_mode_on", 0);
                                                                                                                                                    if (i12 == 1) {
                                                                                                                                                        str14 = "1";
                                                                                                                                                    } else {
                                                                                                                                                        str14 = SplashScreen.track.spmD;
                                                                                                                                                    }
                                                                                                                                                    map9.put("AD39", str14);
                                                                                                                                                    map9.put("AD40", m.a.q(context));
                                                                                                                                                    StatFs statFs9 = new StatFs(Environment.getDataDirectory().getPath());
                                                                                                                                                    availableBlocks = ((long) statFs9.getAvailableBlocks()) * ((long) statFs9.getBlockSize());
                                                                                                                                                    map9.put("AD41", androidx.credentials.e.b(availableBlocks, CodeInputView.EMPTY_TEXT));
                                                                                                                                                    map9.put("AD42", m.a.c());
                                                                                                                                                    map9.put("AD100", m.a.f());
                                                                                                                                                    map9.put("AD102", nativeProp);
                                                                                                                                                    map9.put("AD104", nativeProp2);
                                                                                                                                                    map9.put("AD107", e(context));
                                                                                                                                                    map9.put("AD108", nativeProp3);
                                                                                                                                                    map9.put("AD111", nativeProp4);
                                                                                                                                                    map9.put("AL3", m.a.r(context));
                                                                                                                                                    return map9;
                                                                                                                                                }
                                                                                                                                                address = CodeInputView.EMPTY_TEXT;
                                                                                                                                                if (address == null || address.endsWith("00:00:00:00:00")) {
                                                                                                                                                    try {
                                                                                                                                                        Field declaredField = BluetoothAdapter.class.getDeclaredField("mService");
                                                                                                                                                        declaredField.setAccessible(true);
                                                                                                                                                        Object obj5 = declaredField.get(bluetoothAdapter);
                                                                                                                                                        if (obj5 != null) {
                                                                                                                                                            map = map4;
                                                                                                                                                            str = "SEC_SDK-apdid";
                                                                                                                                                            try {
                                                                                                                                                                Method declaredMethod = obj5.getClass().getDeclaredMethod("getAddress", new Class[0]);
                                                                                                                                                                declaredMethod.setAccessible(true);
                                                                                                                                                                Object objInvoke = declaredMethod.invoke(obj5, new Object[0]);
                                                                                                                                                                if (objInvoke instanceof String) {
                                                                                                                                                                    str2 = (String) objInvoke;
                                                                                                                                                                }
                                                                                                                                                                while (true) {
                                                                                                                                                                    if (i15 < 100) {
                                                                                                                                                                        line3 = lineNumberReader.readLine();
                                                                                                                                                                        if (line3 != 0) {
                                                                                                                                                                            if (line3.contains("Serial")) {
                                                                                                                                                                                r6 = obj2;
                                                                                                                                                                                strTrim = line3.substring(line3.indexOf(r6) + 1).trim();
                                                                                                                                                                                r10 = r6;
                                                                                                                                                                                break;
                                                                                                                                                                            }
                                                                                                                                                                            i15++;
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                    r10 = obj2;
                                                                                                                                                                    break;
                                                                                                                                                                }
                                                                                                                                                            } catch (Throwable th16) {
                                                                                                                                                                th = th16;
                                                                                                                                                                try {
                                                                                                                                                                    th.getMessage();
                                                                                                                                                                } catch (Throwable th17) {
                                                                                                                                                                    o.b.e("SEC_SDK-tool", th17);
                                                                                                                                                                    str2 = address;
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                            if (str2 == null) {
                                                                                                                                                                str2 = CodeInputView.EMPTY_TEXT;
                                                                                                                                                            }
                                                                                                                                                            string = str2;
                                                                                                                                                            if (y(string)) {
                                                                                                                                                                string = Settings.Secure.getString(context.getContentResolver(), "bluetooth_address");
                                                                                                                                                            } else {
                                                                                                                                                                string = Settings.Secure.getString(context.getContentResolver(), "bluetooth_address");
                                                                                                                                                            }
                                                                                                                                                            if (string == null) {
                                                                                                                                                            }
                                                                                                                                                            string2 = Settings.Secure.getString(context.getContentResolver(), "android_id");
                                                                                                                                                            if (string2 == null) {
                                                                                                                                                                string2 = CodeInputView.EMPTY_TEXT;
                                                                                                                                                            }
                                                                                                                                                            nativeProp = JNIBridge.getNativeProp(context, "AD102", (String) null);
                                                                                                                                                            str3 = string;
                                                                                                                                                            String nativeProp5 = JNIBridge.getNativeProp(context, "AD104", CodeInputView.EMPTY_TEXT);
                                                                                                                                                            String nativeProp6 = JNIBridge.getNativeProp(context, "AD108", (String) null);
                                                                                                                                                            if (APSecuritySdk.getMediaId) {
                                                                                                                                                                i10 = 145;
                                                                                                                                                            } else {
                                                                                                                                                                i10 = 129;
                                                                                                                                                            }
                                                                                                                                                            str4 = string2;
                                                                                                                                                            String nativeProp7 = JNIBridge.getNativeProp(context, "dynData", String.valueOf(i10));
                                                                                                                                                            if (bVar != null) {
                                                                                                                                                                if (y(strD)) {
                                                                                                                                                                    str17 = bVar.f14481a;
                                                                                                                                                                    if (str17 == null) {
                                                                                                                                                                        str17 = CodeInputView.EMPTY_TEXT;
                                                                                                                                                                    }
                                                                                                                                                                } else {
                                                                                                                                                                    str17 = strD;
                                                                                                                                                                }
                                                                                                                                                                if (y(strG)) {
                                                                                                                                                                    str18 = str17;
                                                                                                                                                                    str21 = bVar.f14482b;
                                                                                                                                                                    if (str21 == null) {
                                                                                                                                                                        strG = CodeInputView.EMPTY_TEXT;
                                                                                                                                                                    } else {
                                                                                                                                                                        strG = str21;
                                                                                                                                                                    }
                                                                                                                                                                } else {
                                                                                                                                                                    str18 = str17;
                                                                                                                                                                }
                                                                                                                                                                if (y(strI)) {
                                                                                                                                                                    str20 = bVar.f14483c;
                                                                                                                                                                    if (str20 == null) {
                                                                                                                                                                        strI = CodeInputView.EMPTY_TEXT;
                                                                                                                                                                    } else {
                                                                                                                                                                        strI = str20;
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                if (y(str3)) {
                                                                                                                                                                    str19 = bVar.f14484d;
                                                                                                                                                                    if (str19 == null) {
                                                                                                                                                                        str19 = CodeInputView.EMPTY_TEXT;
                                                                                                                                                                    }
                                                                                                                                                                } else {
                                                                                                                                                                    str19 = str3;
                                                                                                                                                                }
                                                                                                                                                                if (y(str4)) {
                                                                                                                                                                    str8 = bVar.f14485e;
                                                                                                                                                                    if (str8 == null) {
                                                                                                                                                                        str8 = CodeInputView.EMPTY_TEXT;
                                                                                                                                                                    }
                                                                                                                                                                } else {
                                                                                                                                                                    str8 = str4;
                                                                                                                                                                }
                                                                                                                                                                str5 = str18;
                                                                                                                                                                str6 = strG;
                                                                                                                                                                str7 = str19;
                                                                                                                                                            } else {
                                                                                                                                                                str5 = strD;
                                                                                                                                                                str6 = strG;
                                                                                                                                                                str7 = str3;
                                                                                                                                                                nativeProp = nativeProp;
                                                                                                                                                                strI = strI;
                                                                                                                                                                str8 = str4;
                                                                                                                                                            }
                                                                                                                                                            JSONObject jSONObject5 = new JSONObject();
                                                                                                                                                            jSONObject5.put("imei", str5);
                                                                                                                                                            jSONObject5.put("imsi", str6);
                                                                                                                                                            if (strI == null) {
                                                                                                                                                                str16 = CodeInputView.EMPTY_TEXT;
                                                                                                                                                            } else {
                                                                                                                                                                str16 = strI;
                                                                                                                                                            }
                                                                                                                                                            jSONObject5.put("mac", str16);
                                                                                                                                                            jSONObject5.put("bluetoothmac", str7);
                                                                                                                                                            jSONObject5.put("gsi", str8);
                                                                                                                                                            p.a.b(context, "device_feature_prefs_name", "device_feature_prefs_key", jSONObject5.toString());
                                                                                                                                                            map2 = map;
                                                                                                                                                            map2.put("AD1", str5);
                                                                                                                                                            map2.put("AD2", str6);
                                                                                                                                                            r6 = -1;
                                                                                                                                                            String str35 = str22;
                                                                                                                                                            sensorManager2 = (SensorManager) context.getSystemService(str35);
                                                                                                                                                            r12 = r16;
                                                                                                                                                            if (sensorManager2 != null) {
                                                                                                                                                                r12 = r16;
                                                                                                                                                                r12 = r16;
                                                                                                                                                                r12 = r16;
                                                                                                                                                                strB = null;
                                                                                                                                                                r13 = r12;
                                                                                                                                                            } else {
                                                                                                                                                                r12 = r16;
                                                                                                                                                                r12 = r16;
                                                                                                                                                                r12 = r16;
                                                                                                                                                                strB = null;
                                                                                                                                                                r13 = r12;
                                                                                                                                                            }
                                                                                                                                                            if (strB == null) {
                                                                                                                                                                strB = CodeInputView.EMPTY_TEXT;
                                                                                                                                                            }
                                                                                                                                                            map2.put("AD3", strB);
                                                                                                                                                            map2.put("AD5", m.a.m(context));
                                                                                                                                                            map2.put("AD6", m.a.o(context));
                                                                                                                                                            map2.put("AD7", m.a.l(context));
                                                                                                                                                            map2.put("AD8", strI);
                                                                                                                                                            if (v(context, "android.permission.READ_PHONE_STATE")) {
                                                                                                                                                                simSerialNumber = CodeInputView.EMPTY_TEXT;
                                                                                                                                                            } else {
                                                                                                                                                                telephonyManager = (TelephonyManager) context.getSystemService("phone");
                                                                                                                                                                if (telephonyManager != null) {
                                                                                                                                                                    simSerialNumber = telephonyManager.getSimSerialNumber();
                                                                                                                                                                    if (y(simSerialNumber)) {
                                                                                                                                                                        simSerialNumber = CodeInputView.EMPTY_TEXT;
                                                                                                                                                                    }
                                                                                                                                                                } else {
                                                                                                                                                                    simSerialNumber = CodeInputView.EMPTY_TEXT;
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                            map2.put("AD9", simSerialNumber);
                                                                                                                                                            map2.put("AD10", str8);
                                                                                                                                                            strTrim = "0000000000000000";
                                                                                                                                                            r13 = "/proc/cpuinfo";
                                                                                                                                                            fileInputStream = new FileInputStream(new File((String) r13));
                                                                                                                                                            inputStreamReader = new InputStreamReader(fileInputStream);
                                                                                                                                                            lineNumberReader = new LineNumberReader(inputStreamReader);
                                                                                                                                                            i15 = 1;
                                                                                                                                                            lineNumberReader.close();
                                                                                                                                                            inputStreamReader.close();
                                                                                                                                                            fileInputStream.close();
                                                                                                                                                            r6 = r10;
                                                                                                                                                            r13 = r13;
                                                                                                                                                            if (strTrim == null) {
                                                                                                                                                                strTrim = CodeInputView.EMPTY_TEXT;
                                                                                                                                                            }
                                                                                                                                                            map2.put("AD11", strTrim);
                                                                                                                                                            map2.put("AD12", m.a.h());
                                                                                                                                                            map2.put("AD13", m.a.j());
                                                                                                                                                            fileReader = new FileReader("/proc/meminfo");
                                                                                                                                                            bufferedReader = new BufferedReader(fileReader, AHEWidgetNode.AHE_WIDGET_NODE_IS_PRE_RENDERED);
                                                                                                                                                            line2 = bufferedReader.readLine();
                                                                                                                                                            if (line2 != null) {
                                                                                                                                                                z10 = true;
                                                                                                                                                                j10 = Integer.parseInt(line2.split("\\s+")[1]);
                                                                                                                                                            } else {
                                                                                                                                                                z10 = true;
                                                                                                                                                                j10 = 0;
                                                                                                                                                            }
                                                                                                                                                            fileReader.close();
                                                                                                                                                            bufferedReader.close();
                                                                                                                                                            map2.put("AD14", CodeInputView.EMPTY_TEXT + j10);
                                                                                                                                                            StatFs statFs10 = new StatFs(Environment.getDataDirectory().getPath());
                                                                                                                                                            blockCount = ((long) statFs10.getBlockCount()) * ((long) statFs10.getBlockSize());
                                                                                                                                                            map2.put("AD15", CodeInputView.EMPTY_TEXT + blockCount);
                                                                                                                                                            if ("mounted".equals(Environment.getExternalStorageState())) {
                                                                                                                                                                StatFs statFs11 = new StatFs(Environment.getExternalStorageDirectory().getPath());
                                                                                                                                                                blockCount2 = ((long) statFs11.getBlockCount()) * ((long) statFs11.getBlockSize());
                                                                                                                                                            } else {
                                                                                                                                                                blockCount2 = 0;
                                                                                                                                                            }
                                                                                                                                                            map2.put("AD16", CodeInputView.EMPTY_TEXT + blockCount2);
                                                                                                                                                            map2.put("AD18", str7);
                                                                                                                                                            telephonyManager3 = (TelephonyManager) context.getSystemService("phone");
                                                                                                                                                            if (telephonyManager3 != null) {
                                                                                                                                                                strValueOf = String.valueOf(telephonyManager3.getNetworkType());
                                                                                                                                                            } else {
                                                                                                                                                                strValueOf = CodeInputView.EMPTY_TEXT;
                                                                                                                                                            }
                                                                                                                                                            map2.put("AD19", strValueOf);
                                                                                                                                                            strA = m.a.a("gsm.version.baseband", "no message");
                                                                                                                                                            if (strA == null) {
                                                                                                                                                                strA = CodeInputView.EMPTY_TEXT;
                                                                                                                                                            }
                                                                                                                                                            map2.put("AD20", strA);
                                                                                                                                                            i14 = Build.VERSION.SDK_INT;
                                                                                                                                                            if (i14 < 29) {
                                                                                                                                                                serial = CodeInputView.EMPTY_TEXT;
                                                                                                                                                            } else if (i14 >= 28) {
                                                                                                                                                                serial = Build.SERIAL;
                                                                                                                                                            } else if (v(context, "android.permission.READ_PHONE_STATE")) {
                                                                                                                                                                serial = Build.getSerial();
                                                                                                                                                            } else {
                                                                                                                                                                serial = CodeInputView.EMPTY_TEXT;
                                                                                                                                                            }
                                                                                                                                                            if (serial == null) {
                                                                                                                                                                serial = CodeInputView.EMPTY_TEXT;
                                                                                                                                                            }
                                                                                                                                                            map2.put("AD23", serial);
                                                                                                                                                            jSONArray = new JSONArray();
                                                                                                                                                            sensorManager = (SensorManager) context.getSystemService(str35);
                                                                                                                                                            if (sensorManager != null) {
                                                                                                                                                                while (r0.hasNext()) {
                                                                                                                                                                    if (sensor != null) {
                                                                                                                                                                        JSONObject jSONObject6 = new JSONObject();
                                                                                                                                                                        jSONObject6.put(WVPluginManager.KEY_NAME, sensor.getName());
                                                                                                                                                                        jSONObject6.put("version", sensor.getVersion());
                                                                                                                                                                        jSONObject6.put("vendor", sensor.getVendor());
                                                                                                                                                                        jSONArray.put(jSONObject6);
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                            string3 = jSONArray.toString();
                                                                                                                                                            if (y(string3)) {
                                                                                                                                                                str9 = CodeInputView.EMPTY_TEXT;
                                                                                                                                                            } else {
                                                                                                                                                                byteArrayInputStream = new ByteArrayInputStream(string3.getBytes("utf-8"));
                                                                                                                                                                ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                                                                                                                                                                gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream3);
                                                                                                                                                                bArr = new byte[1024];
                                                                                                                                                                while (true) {
                                                                                                                                                                    i11 = byteArrayInputStream.read(bArr, 0, 1024);
                                                                                                                                                                    if (i11 != -1) {
                                                                                                                                                                        break;
                                                                                                                                                                        break;
                                                                                                                                                                    }
                                                                                                                                                                    gZIPOutputStream.write(bArr, 0, i11);
                                                                                                                                                                }
                                                                                                                                                                gZIPOutputStream.flush();
                                                                                                                                                                gZIPOutputStream.close();
                                                                                                                                                                byte[] byteArray3 = byteArrayOutputStream3.toByteArray();
                                                                                                                                                                byteArrayOutputStream3.flush();
                                                                                                                                                                byteArrayOutputStream3.close();
                                                                                                                                                                byteArrayInputStream.close();
                                                                                                                                                                str9 = new String(Base64.encode(byteArray3, 2));
                                                                                                                                                            }
                                                                                                                                                            map2.put("AD24", str9);
                                                                                                                                                            telephonyManager2 = (TelephonyManager) context.getSystemService("phone");
                                                                                                                                                            if (telephonyManager2 != null) {
                                                                                                                                                                networkOperatorName = telephonyManager2.getNetworkOperatorName();
                                                                                                                                                            } else {
                                                                                                                                                                networkOperatorName = null;
                                                                                                                                                            }
                                                                                                                                                            if (networkOperatorName != null) {
                                                                                                                                                                networkOperatorName = CodeInputView.EMPTY_TEXT;
                                                                                                                                                            } else {
                                                                                                                                                                networkOperatorName = CodeInputView.EMPTY_TEXT;
                                                                                                                                                            }
                                                                                                                                                            map2.put("AD26", networkOperatorName);
                                                                                                                                                            sb6 = new StringBuilder();
                                                                                                                                                            strArr = new String[]{"/dev/qemu_pipe", "/dev/socket/qemud", "/system/lib/libc_malloc_debug_qemu.so", "/sys/qemu_trace", "/system/bin/qemu-props", "/dev/socket/genyd", "/dev/socket/baseband_genyd"};
                                                                                                                                                            sb6.append("00");
                                                                                                                                                            sb6.append(r6);
                                                                                                                                                            i13 = 0;
                                                                                                                                                            while (i13 < 7) {
                                                                                                                                                                if (new File(strArr[i13]).exists()) {
                                                                                                                                                                    str11 = str25;
                                                                                                                                                                    sb6.append(str11);
                                                                                                                                                                    str10 = str24;
                                                                                                                                                                } else {
                                                                                                                                                                    str10 = str24;
                                                                                                                                                                    str11 = str25;
                                                                                                                                                                    sb6.append(str10);
                                                                                                                                                                }
                                                                                                                                                                i13++;
                                                                                                                                                                str25 = str11;
                                                                                                                                                                str24 = str10;
                                                                                                                                                            }
                                                                                                                                                            str10 = str24;
                                                                                                                                                            str11 = str25;
                                                                                                                                                            string4 = sb6.toString();
                                                                                                                                                            map2.put("AD27", string4);
                                                                                                                                                            sb2 = new StringBuilder("00:");
                                                                                                                                                            linkedHashMapD = i.d("/system/build.prop", "ro.product.name=sdk", "/proc/tty/drivers", "goldfish");
                                                                                                                                                            linkedHashMapD.put(r13, "goldfish");
                                                                                                                                                            while (r10.hasNext()) {
                                                                                                                                                                lineNumberReader2 = new LineNumberReader(new InputStreamReader(new FileInputStream(str26)));
                                                                                                                                                                while (true) {
                                                                                                                                                                    line = lineNumberReader2.readLine();
                                                                                                                                                                    if (line != null) {
                                                                                                                                                                        c12 = '0';
                                                                                                                                                                        break;
                                                                                                                                                                    }
                                                                                                                                                                    if (line.toLowerCase().contains((CharSequence) linkedHashMapD.get(str26))) {
                                                                                                                                                                        c12 = '1';
                                                                                                                                                                        break;
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                sb2.append(c12);
                                                                                                                                                                lineNumberReader2.close();
                                                                                                                                                            }
                                                                                                                                                            map2.put("AD28", sb2.toString());
                                                                                                                                                            sb3 = new StringBuilder("00:");
                                                                                                                                                            linkedHashMapD2 = i.d("ro.hardware", "goldfish", "ro.kernel.qemu", str11);
                                                                                                                                                            linkedHashMapD2.put("ro.product.device", "generic");
                                                                                                                                                            linkedHashMapD2.put("ro.product.model", "sdk");
                                                                                                                                                            linkedHashMapD2.put("ro.product.brand", "generic");
                                                                                                                                                            linkedHashMapD2.put("ro.product.name", "sdk");
                                                                                                                                                            linkedHashMapD2.put("ro.build.fingerprint", "test-keys");
                                                                                                                                                            linkedHashMapD2.put("ro.product.manufacturer", "unknow");
                                                                                                                                                            while (r7.hasNext()) {
                                                                                                                                                                String str213 = (String) linkedHashMapD2.get(str27);
                                                                                                                                                                strA2 = m.a.a(str27, CodeInputView.EMPTY_TEXT);
                                                                                                                                                                if (strA2 == null) {
                                                                                                                                                                    c11 = '0';
                                                                                                                                                                } else {
                                                                                                                                                                    c11 = '0';
                                                                                                                                                                }
                                                                                                                                                                sb3.append(c11);
                                                                                                                                                            }
                                                                                                                                                            map2.put("AD29", sb3.toString());
                                                                                                                                                            sb4 = new StringBuilder("00:");
                                                                                                                                                            Class.forName(new String[]{"dalvik.system.Taint"}[0]);
                                                                                                                                                            sb4.append(str11);
                                                                                                                                                            map2.put("AD30", sb4.toString());
                                                                                                                                                            sb5 = new StringBuilder("00:");
                                                                                                                                                            linkedHashMapD3 = i.d("BRAND", "generic", "BOARD", AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN);
                                                                                                                                                            linkedHashMapD3.put("DEVICE", "generic");
                                                                                                                                                            linkedHashMapD3.put("HARDWARE", "goldfish");
                                                                                                                                                            linkedHashMapD3.put("PRODUCT", "sdk");
                                                                                                                                                            linkedHashMapD3.put("MODEL", "sdk");
                                                                                                                                                            while (r7.hasNext()) {
                                                                                                                                                                str15 = (String) Build.class.getField(str29).get(null);
                                                                                                                                                                String str36 = (String) linkedHashMapD3.get(str29);
                                                                                                                                                                if (str15 != null) {
                                                                                                                                                                    lowerCase = str15.toLowerCase();
                                                                                                                                                                } else {
                                                                                                                                                                    lowerCase = null;
                                                                                                                                                                }
                                                                                                                                                                if (lowerCase == null) {
                                                                                                                                                                    c10 = '0';
                                                                                                                                                                } else {
                                                                                                                                                                    c10 = '0';
                                                                                                                                                                }
                                                                                                                                                                sb5.append(c10);
                                                                                                                                                            }
                                                                                                                                                            map2.put("AD31", sb5.toString());
                                                                                                                                                            map2.put("AD32", String.valueOf(m.a.p()));
                                                                                                                                                            str12 = SystemClock.elapsedRealtime() + CodeInputView.EMPTY_TEXT;
                                                                                                                                                            map2.put("AD33", str12);
                                                                                                                                                            keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
                                                                                                                                                            if (keyguardManager == null) {
                                                                                                                                                                map3 = map2;
                                                                                                                                                                str13 = "0:0";
                                                                                                                                                            } else {
                                                                                                                                                                map3 = map2;
                                                                                                                                                                str13 = "0:0";
                                                                                                                                                            }
                                                                                                                                                            HashMap map10 = map3;
                                                                                                                                                            map10.put("AD34", str13);
                                                                                                                                                            intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                                                                                                                                                            if (intentRegisterReceiver == null) {
                                                                                                                                                                string5 = CodeInputView.EMPTY_TEXT;
                                                                                                                                                            } else {
                                                                                                                                                                int intExtra7 = intentRegisterReceiver.getIntExtra("level", -1);
                                                                                                                                                                intExtra = intentRegisterReceiver.getIntExtra(AHEScrollableLayout.MSG_PROPERTY_status, -1);
                                                                                                                                                                if (intExtra != 2) {
                                                                                                                                                                    z10 = false;
                                                                                                                                                                }
                                                                                                                                                                ?? sb13 = new StringBuilder();
                                                                                                                                                                if (z10) {
                                                                                                                                                                    str11 = str10;
                                                                                                                                                                }
                                                                                                                                                                sb13.append(str11);
                                                                                                                                                                sb13.append(r6);
                                                                                                                                                                sb13.append(intExtra7);
                                                                                                                                                                string5 = sb13.toString();
                                                                                                                                                            }
                                                                                                                                                            map10.put("AD35", string5);
                                                                                                                                                            map10.put("AD36", m.a.k(context));
                                                                                                                                                            displayName = TimeZone.getDefault().getDisplayName(false, 0);
                                                                                                                                                            if (displayName == null) {
                                                                                                                                                                displayName = CodeInputView.EMPTY_TEXT;
                                                                                                                                                            }
                                                                                                                                                            map10.put("AD37", displayName);
                                                                                                                                                            string6 = Locale.getDefault().toString();
                                                                                                                                                            if (string6 != null) {
                                                                                                                                                                str23 = string6;
                                                                                                                                                            }
                                                                                                                                                            map10.put("AD38", str23);
                                                                                                                                                            i12 = 0;
                                                                                                                                                            i12 = Settings.System.getInt(context.getContentResolver(), "airplane_mode_on", 0);
                                                                                                                                                            if (i12 == 1) {
                                                                                                                                                                str14 = "1";
                                                                                                                                                            } else {
                                                                                                                                                                str14 = SplashScreen.track.spmD;
                                                                                                                                                            }
                                                                                                                                                            map10.put("AD39", str14);
                                                                                                                                                            map10.put("AD40", m.a.q(context));
                                                                                                                                                            StatFs statFs12 = new StatFs(Environment.getDataDirectory().getPath());
                                                                                                                                                            availableBlocks = ((long) statFs12.getAvailableBlocks()) * ((long) statFs12.getBlockSize());
                                                                                                                                                            map10.put("AD41", androidx.credentials.e.b(availableBlocks, CodeInputView.EMPTY_TEXT));
                                                                                                                                                            map10.put("AD42", m.a.c());
                                                                                                                                                            map10.put("AD100", m.a.f());
                                                                                                                                                            map10.put("AD102", nativeProp);
                                                                                                                                                            map10.put("AD104", nativeProp5);
                                                                                                                                                            map10.put("AD107", e(context));
                                                                                                                                                            map10.put("AD108", nativeProp6);
                                                                                                                                                            map10.put("AD111", nativeProp7);
                                                                                                                                                            map10.put("AL3", m.a.r(context));
                                                                                                                                                            return map10;
                                                                                                                                                        }
                                                                                                                                                        map = map4;
                                                                                                                                                        str = "SEC_SDK-apdid";
                                                                                                                                                        while (true) {
                                                                                                                                                            if (i15 < 100) {
                                                                                                                                                                line3 = lineNumberReader.readLine();
                                                                                                                                                                if (line3 != 0) {
                                                                                                                                                                    if (line3.contains("Serial")) {
                                                                                                                                                                        r6 = obj2;
                                                                                                                                                                        strTrim = line3.substring(line3.indexOf(r6) + 1).trim();
                                                                                                                                                                        r10 = r6;
                                                                                                                                                                        break;
                                                                                                                                                                    }
                                                                                                                                                                    i15++;
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                            r10 = obj2;
                                                                                                                                                            break;
                                                                                                                                                        }
                                                                                                                                                    } catch (Throwable th18) {
                                                                                                                                                        th = th18;
                                                                                                                                                        map = map4;
                                                                                                                                                        str = "SEC_SDK-apdid";
                                                                                                                                                    }
                                                                                                                                                    str2 = null;
                                                                                                                                                    if (str2 == null) {
                                                                                                                                                        str2 = CodeInputView.EMPTY_TEXT;
                                                                                                                                                    }
                                                                                                                                                    string = str2;
                                                                                                                                                    if (y(string)) {
                                                                                                                                                        string = Settings.Secure.getString(context.getContentResolver(), "bluetooth_address");
                                                                                                                                                    } else {
                                                                                                                                                        string = Settings.Secure.getString(context.getContentResolver(), "bluetooth_address");
                                                                                                                                                    }
                                                                                                                                                    if (string == null) {
                                                                                                                                                    }
                                                                                                                                                    string2 = Settings.Secure.getString(context.getContentResolver(), "android_id");
                                                                                                                                                    if (string2 == null) {
                                                                                                                                                        string2 = CodeInputView.EMPTY_TEXT;
                                                                                                                                                    }
                                                                                                                                                    nativeProp = JNIBridge.getNativeProp(context, "AD102", (String) null);
                                                                                                                                                    str3 = string;
                                                                                                                                                    String nativeProp8 = JNIBridge.getNativeProp(context, "AD104", CodeInputView.EMPTY_TEXT);
                                                                                                                                                    String nativeProp9 = JNIBridge.getNativeProp(context, "AD108", (String) null);
                                                                                                                                                    if (APSecuritySdk.getMediaId) {
                                                                                                                                                        i10 = 145;
                                                                                                                                                    } else {
                                                                                                                                                        i10 = 129;
                                                                                                                                                    }
                                                                                                                                                    str4 = string2;
                                                                                                                                                    String nativeProp10 = JNIBridge.getNativeProp(context, "dynData", String.valueOf(i10));
                                                                                                                                                    if (bVar != null) {
                                                                                                                                                        if (y(strD)) {
                                                                                                                                                            str17 = bVar.f14481a;
                                                                                                                                                            if (str17 == null) {
                                                                                                                                                                str17 = CodeInputView.EMPTY_TEXT;
                                                                                                                                                            }
                                                                                                                                                        } else {
                                                                                                                                                            str17 = strD;
                                                                                                                                                        }
                                                                                                                                                        if (y(strG)) {
                                                                                                                                                            str18 = str17;
                                                                                                                                                            str21 = bVar.f14482b;
                                                                                                                                                            if (str21 == null) {
                                                                                                                                                                strG = CodeInputView.EMPTY_TEXT;
                                                                                                                                                            } else {
                                                                                                                                                                strG = str21;
                                                                                                                                                            }
                                                                                                                                                        } else {
                                                                                                                                                            str18 = str17;
                                                                                                                                                        }
                                                                                                                                                        if (y(strI)) {
                                                                                                                                                            str20 = bVar.f14483c;
                                                                                                                                                            if (str20 == null) {
                                                                                                                                                                strI = CodeInputView.EMPTY_TEXT;
                                                                                                                                                            } else {
                                                                                                                                                                strI = str20;
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        if (y(str3)) {
                                                                                                                                                            str19 = bVar.f14484d;
                                                                                                                                                            if (str19 == null) {
                                                                                                                                                                str19 = CodeInputView.EMPTY_TEXT;
                                                                                                                                                            }
                                                                                                                                                        } else {
                                                                                                                                                            str19 = str3;
                                                                                                                                                        }
                                                                                                                                                        if (y(str4)) {
                                                                                                                                                            str8 = bVar.f14485e;
                                                                                                                                                            if (str8 == null) {
                                                                                                                                                                str8 = CodeInputView.EMPTY_TEXT;
                                                                                                                                                            }
                                                                                                                                                        } else {
                                                                                                                                                            str8 = str4;
                                                                                                                                                        }
                                                                                                                                                        str5 = str18;
                                                                                                                                                        str6 = strG;
                                                                                                                                                        str7 = str19;
                                                                                                                                                    } else {
                                                                                                                                                        str5 = strD;
                                                                                                                                                        str6 = strG;
                                                                                                                                                        str7 = str3;
                                                                                                                                                        nativeProp = nativeProp;
                                                                                                                                                        strI = strI;
                                                                                                                                                        str8 = str4;
                                                                                                                                                    }
                                                                                                                                                    JSONObject jSONObject7 = new JSONObject();
                                                                                                                                                    jSONObject7.put("imei", str5);
                                                                                                                                                    jSONObject7.put("imsi", str6);
                                                                                                                                                    if (strI == null) {
                                                                                                                                                        str16 = CodeInputView.EMPTY_TEXT;
                                                                                                                                                    } else {
                                                                                                                                                        str16 = strI;
                                                                                                                                                    }
                                                                                                                                                    jSONObject7.put("mac", str16);
                                                                                                                                                    jSONObject7.put("bluetoothmac", str7);
                                                                                                                                                    jSONObject7.put("gsi", str8);
                                                                                                                                                    p.a.b(context, "device_feature_prefs_name", "device_feature_prefs_key", jSONObject7.toString());
                                                                                                                                                    map2 = map;
                                                                                                                                                    map2.put("AD1", str5);
                                                                                                                                                    map2.put("AD2", str6);
                                                                                                                                                    r6 = -1;
                                                                                                                                                    String str37 = str22;
                                                                                                                                                    sensorManager2 = (SensorManager) context.getSystemService(str37);
                                                                                                                                                    r12 = r16;
                                                                                                                                                    if (sensorManager2 != null) {
                                                                                                                                                        r12 = r16;
                                                                                                                                                        r12 = r16;
                                                                                                                                                        r12 = r16;
                                                                                                                                                        strB = null;
                                                                                                                                                        r13 = r12;
                                                                                                                                                    } else {
                                                                                                                                                        r12 = r16;
                                                                                                                                                        r12 = r16;
                                                                                                                                                        r12 = r16;
                                                                                                                                                        strB = null;
                                                                                                                                                        r13 = r12;
                                                                                                                                                    }
                                                                                                                                                    if (strB == null) {
                                                                                                                                                        strB = CodeInputView.EMPTY_TEXT;
                                                                                                                                                    }
                                                                                                                                                    map2.put("AD3", strB);
                                                                                                                                                    map2.put("AD5", m.a.m(context));
                                                                                                                                                    map2.put("AD6", m.a.o(context));
                                                                                                                                                    map2.put("AD7", m.a.l(context));
                                                                                                                                                    map2.put("AD8", strI);
                                                                                                                                                    if (v(context, "android.permission.READ_PHONE_STATE")) {
                                                                                                                                                        simSerialNumber = CodeInputView.EMPTY_TEXT;
                                                                                                                                                    } else {
                                                                                                                                                        telephonyManager = (TelephonyManager) context.getSystemService("phone");
                                                                                                                                                        if (telephonyManager != null) {
                                                                                                                                                            simSerialNumber = telephonyManager.getSimSerialNumber();
                                                                                                                                                            if (y(simSerialNumber)) {
                                                                                                                                                                simSerialNumber = CodeInputView.EMPTY_TEXT;
                                                                                                                                                            }
                                                                                                                                                        } else {
                                                                                                                                                            simSerialNumber = CodeInputView.EMPTY_TEXT;
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    map2.put("AD9", simSerialNumber);
                                                                                                                                                    map2.put("AD10", str8);
                                                                                                                                                    strTrim = "0000000000000000";
                                                                                                                                                    r13 = "/proc/cpuinfo";
                                                                                                                                                    fileInputStream = new FileInputStream(new File((String) r13));
                                                                                                                                                    inputStreamReader = new InputStreamReader(fileInputStream);
                                                                                                                                                    lineNumberReader = new LineNumberReader(inputStreamReader);
                                                                                                                                                    i15 = 1;
                                                                                                                                                    lineNumberReader.close();
                                                                                                                                                    inputStreamReader.close();
                                                                                                                                                    fileInputStream.close();
                                                                                                                                                    r6 = r10;
                                                                                                                                                    r13 = r13;
                                                                                                                                                    if (strTrim == null) {
                                                                                                                                                        strTrim = CodeInputView.EMPTY_TEXT;
                                                                                                                                                    }
                                                                                                                                                    map2.put("AD11", strTrim);
                                                                                                                                                    map2.put("AD12", m.a.h());
                                                                                                                                                    map2.put("AD13", m.a.j());
                                                                                                                                                    fileReader = new FileReader("/proc/meminfo");
                                                                                                                                                    bufferedReader = new BufferedReader(fileReader, AHEWidgetNode.AHE_WIDGET_NODE_IS_PRE_RENDERED);
                                                                                                                                                    line2 = bufferedReader.readLine();
                                                                                                                                                    if (line2 != null) {
                                                                                                                                                        z10 = true;
                                                                                                                                                        j10 = Integer.parseInt(line2.split("\\s+")[1]);
                                                                                                                                                    } else {
                                                                                                                                                        z10 = true;
                                                                                                                                                        j10 = 0;
                                                                                                                                                    }
                                                                                                                                                    fileReader.close();
                                                                                                                                                    bufferedReader.close();
                                                                                                                                                    map2.put("AD14", CodeInputView.EMPTY_TEXT + j10);
                                                                                                                                                    StatFs statFs13 = new StatFs(Environment.getDataDirectory().getPath());
                                                                                                                                                    blockCount = ((long) statFs13.getBlockCount()) * ((long) statFs13.getBlockSize());
                                                                                                                                                    map2.put("AD15", CodeInputView.EMPTY_TEXT + blockCount);
                                                                                                                                                    if ("mounted".equals(Environment.getExternalStorageState())) {
                                                                                                                                                        StatFs statFs14 = new StatFs(Environment.getExternalStorageDirectory().getPath());
                                                                                                                                                        blockCount2 = ((long) statFs14.getBlockCount()) * ((long) statFs14.getBlockSize());
                                                                                                                                                    } else {
                                                                                                                                                        blockCount2 = 0;
                                                                                                                                                    }
                                                                                                                                                    map2.put("AD16", CodeInputView.EMPTY_TEXT + blockCount2);
                                                                                                                                                    map2.put("AD18", str7);
                                                                                                                                                    telephonyManager3 = (TelephonyManager) context.getSystemService("phone");
                                                                                                                                                    if (telephonyManager3 != null) {
                                                                                                                                                        strValueOf = String.valueOf(telephonyManager3.getNetworkType());
                                                                                                                                                    } else {
                                                                                                                                                        strValueOf = CodeInputView.EMPTY_TEXT;
                                                                                                                                                    }
                                                                                                                                                    map2.put("AD19", strValueOf);
                                                                                                                                                    strA = m.a.a("gsm.version.baseband", "no message");
                                                                                                                                                    if (strA == null) {
                                                                                                                                                        strA = CodeInputView.EMPTY_TEXT;
                                                                                                                                                    }
                                                                                                                                                    map2.put("AD20", strA);
                                                                                                                                                    i14 = Build.VERSION.SDK_INT;
                                                                                                                                                    if (i14 < 29) {
                                                                                                                                                        serial = CodeInputView.EMPTY_TEXT;
                                                                                                                                                    } else if (i14 >= 28) {
                                                                                                                                                        serial = Build.SERIAL;
                                                                                                                                                    } else if (v(context, "android.permission.READ_PHONE_STATE")) {
                                                                                                                                                        serial = Build.getSerial();
                                                                                                                                                    } else {
                                                                                                                                                        serial = CodeInputView.EMPTY_TEXT;
                                                                                                                                                    }
                                                                                                                                                    if (serial == null) {
                                                                                                                                                        serial = CodeInputView.EMPTY_TEXT;
                                                                                                                                                    }
                                                                                                                                                    map2.put("AD23", serial);
                                                                                                                                                    jSONArray = new JSONArray();
                                                                                                                                                    sensorManager = (SensorManager) context.getSystemService(str37);
                                                                                                                                                    if (sensorManager != null) {
                                                                                                                                                        while (r0.hasNext()) {
                                                                                                                                                            if (sensor != null) {
                                                                                                                                                                JSONObject jSONObject8 = new JSONObject();
                                                                                                                                                                jSONObject8.put(WVPluginManager.KEY_NAME, sensor.getName());
                                                                                                                                                                jSONObject8.put("version", sensor.getVersion());
                                                                                                                                                                jSONObject8.put("vendor", sensor.getVendor());
                                                                                                                                                                jSONArray.put(jSONObject8);
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    string3 = jSONArray.toString();
                                                                                                                                                    if (y(string3)) {
                                                                                                                                                        str9 = CodeInputView.EMPTY_TEXT;
                                                                                                                                                    } else {
                                                                                                                                                        byteArrayInputStream = new ByteArrayInputStream(string3.getBytes("utf-8"));
                                                                                                                                                        ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                                                                                                                                                        gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream4);
                                                                                                                                                        bArr = new byte[1024];
                                                                                                                                                        while (true) {
                                                                                                                                                            i11 = byteArrayInputStream.read(bArr, 0, 1024);
                                                                                                                                                            if (i11 != -1) {
                                                                                                                                                                break;
                                                                                                                                                                break;
                                                                                                                                                            }
                                                                                                                                                            gZIPOutputStream.write(bArr, 0, i11);
                                                                                                                                                        }
                                                                                                                                                        gZIPOutputStream.flush();
                                                                                                                                                        gZIPOutputStream.close();
                                                                                                                                                        byte[] byteArray4 = byteArrayOutputStream4.toByteArray();
                                                                                                                                                        byteArrayOutputStream4.flush();
                                                                                                                                                        byteArrayOutputStream4.close();
                                                                                                                                                        byteArrayInputStream.close();
                                                                                                                                                        str9 = new String(Base64.encode(byteArray4, 2));
                                                                                                                                                    }
                                                                                                                                                    map2.put("AD24", str9);
                                                                                                                                                    telephonyManager2 = (TelephonyManager) context.getSystemService("phone");
                                                                                                                                                    if (telephonyManager2 != null) {
                                                                                                                                                        networkOperatorName = telephonyManager2.getNetworkOperatorName();
                                                                                                                                                    } else {
                                                                                                                                                        networkOperatorName = null;
                                                                                                                                                    }
                                                                                                                                                    if (networkOperatorName != null) {
                                                                                                                                                        networkOperatorName = CodeInputView.EMPTY_TEXT;
                                                                                                                                                    } else {
                                                                                                                                                        networkOperatorName = CodeInputView.EMPTY_TEXT;
                                                                                                                                                    }
                                                                                                                                                    map2.put("AD26", networkOperatorName);
                                                                                                                                                    sb6 = new StringBuilder();
                                                                                                                                                    strArr = new String[]{"/dev/qemu_pipe", "/dev/socket/qemud", "/system/lib/libc_malloc_debug_qemu.so", "/sys/qemu_trace", "/system/bin/qemu-props", "/dev/socket/genyd", "/dev/socket/baseband_genyd"};
                                                                                                                                                    sb6.append("00");
                                                                                                                                                    sb6.append(r6);
                                                                                                                                                    i13 = 0;
                                                                                                                                                    while (i13 < 7) {
                                                                                                                                                        if (new File(strArr[i13]).exists()) {
                                                                                                                                                            str11 = str25;
                                                                                                                                                            sb6.append(str11);
                                                                                                                                                            str10 = str24;
                                                                                                                                                        } else {
                                                                                                                                                            str10 = str24;
                                                                                                                                                            str11 = str25;
                                                                                                                                                            sb6.append(str10);
                                                                                                                                                        }
                                                                                                                                                        i13++;
                                                                                                                                                        str25 = str11;
                                                                                                                                                        str24 = str10;
                                                                                                                                                    }
                                                                                                                                                    str10 = str24;
                                                                                                                                                    str11 = str25;
                                                                                                                                                    string4 = sb6.toString();
                                                                                                                                                    map2.put("AD27", string4);
                                                                                                                                                    sb2 = new StringBuilder("00:");
                                                                                                                                                    linkedHashMapD = i.d("/system/build.prop", "ro.product.name=sdk", "/proc/tty/drivers", "goldfish");
                                                                                                                                                    linkedHashMapD.put(r13, "goldfish");
                                                                                                                                                    while (r10.hasNext()) {
                                                                                                                                                        lineNumberReader2 = new LineNumberReader(new InputStreamReader(new FileInputStream(str26)));
                                                                                                                                                        while (true) {
                                                                                                                                                            line = lineNumberReader2.readLine();
                                                                                                                                                            if (line != null) {
                                                                                                                                                                c12 = '0';
                                                                                                                                                                break;
                                                                                                                                                            }
                                                                                                                                                            if (line.toLowerCase().contains((CharSequence) linkedHashMapD.get(str26))) {
                                                                                                                                                                c12 = '1';
                                                                                                                                                                break;
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        sb2.append(c12);
                                                                                                                                                        lineNumberReader2.close();
                                                                                                                                                    }
                                                                                                                                                    map2.put("AD28", sb2.toString());
                                                                                                                                                    sb3 = new StringBuilder("00:");
                                                                                                                                                    linkedHashMapD2 = i.d("ro.hardware", "goldfish", "ro.kernel.qemu", str11);
                                                                                                                                                    linkedHashMapD2.put("ro.product.device", "generic");
                                                                                                                                                    linkedHashMapD2.put("ro.product.model", "sdk");
                                                                                                                                                    linkedHashMapD2.put("ro.product.brand", "generic");
                                                                                                                                                    linkedHashMapD2.put("ro.product.name", "sdk");
                                                                                                                                                    linkedHashMapD2.put("ro.build.fingerprint", "test-keys");
                                                                                                                                                    linkedHashMapD2.put("ro.product.manufacturer", "unknow");
                                                                                                                                                    while (r7.hasNext()) {
                                                                                                                                                        String str214 = (String) linkedHashMapD2.get(str27);
                                                                                                                                                        strA2 = m.a.a(str27, CodeInputView.EMPTY_TEXT);
                                                                                                                                                        if (strA2 == null) {
                                                                                                                                                            c11 = '0';
                                                                                                                                                        } else {
                                                                                                                                                            c11 = '0';
                                                                                                                                                        }
                                                                                                                                                        sb3.append(c11);
                                                                                                                                                    }
                                                                                                                                                    map2.put("AD29", sb3.toString());
                                                                                                                                                    sb4 = new StringBuilder("00:");
                                                                                                                                                    Class.forName(new String[]{"dalvik.system.Taint"}[0]);
                                                                                                                                                    sb4.append(str11);
                                                                                                                                                    map2.put("AD30", sb4.toString());
                                                                                                                                                    sb5 = new StringBuilder("00:");
                                                                                                                                                    linkedHashMapD3 = i.d("BRAND", "generic", "BOARD", AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN);
                                                                                                                                                    linkedHashMapD3.put("DEVICE", "generic");
                                                                                                                                                    linkedHashMapD3.put("HARDWARE", "goldfish");
                                                                                                                                                    linkedHashMapD3.put("PRODUCT", "sdk");
                                                                                                                                                    linkedHashMapD3.put("MODEL", "sdk");
                                                                                                                                                    while (r7.hasNext()) {
                                                                                                                                                        str15 = (String) Build.class.getField(str29).get(null);
                                                                                                                                                        String str38 = (String) linkedHashMapD3.get(str29);
                                                                                                                                                        if (str15 != null) {
                                                                                                                                                            lowerCase = str15.toLowerCase();
                                                                                                                                                        } else {
                                                                                                                                                            lowerCase = null;
                                                                                                                                                        }
                                                                                                                                                        if (lowerCase == null) {
                                                                                                                                                            c10 = '0';
                                                                                                                                                        } else {
                                                                                                                                                            c10 = '0';
                                                                                                                                                        }
                                                                                                                                                        sb5.append(c10);
                                                                                                                                                    }
                                                                                                                                                    map2.put("AD31", sb5.toString());
                                                                                                                                                    map2.put("AD32", String.valueOf(m.a.p()));
                                                                                                                                                    str12 = SystemClock.elapsedRealtime() + CodeInputView.EMPTY_TEXT;
                                                                                                                                                    map2.put("AD33", str12);
                                                                                                                                                    keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
                                                                                                                                                    if (keyguardManager == null) {
                                                                                                                                                        map3 = map2;
                                                                                                                                                        str13 = "0:0";
                                                                                                                                                    } else {
                                                                                                                                                        map3 = map2;
                                                                                                                                                        str13 = "0:0";
                                                                                                                                                    }
                                                                                                                                                    HashMap map11 = map3;
                                                                                                                                                    map11.put("AD34", str13);
                                                                                                                                                    intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                                                                                                                                                    if (intentRegisterReceiver == null) {
                                                                                                                                                        string5 = CodeInputView.EMPTY_TEXT;
                                                                                                                                                    } else {
                                                                                                                                                        int intExtra8 = intentRegisterReceiver.getIntExtra("level", -1);
                                                                                                                                                        intExtra = intentRegisterReceiver.getIntExtra(AHEScrollableLayout.MSG_PROPERTY_status, -1);
                                                                                                                                                        if (intExtra != 2) {
                                                                                                                                                            z10 = false;
                                                                                                                                                        }
                                                                                                                                                        ?? sb14 = new StringBuilder();
                                                                                                                                                        if (z10) {
                                                                                                                                                            str11 = str10;
                                                                                                                                                        }
                                                                                                                                                        sb14.append(str11);
                                                                                                                                                        sb14.append(r6);
                                                                                                                                                        sb14.append(intExtra8);
                                                                                                                                                        string5 = sb14.toString();
                                                                                                                                                    }
                                                                                                                                                    map11.put("AD35", string5);
                                                                                                                                                    map11.put("AD36", m.a.k(context));
                                                                                                                                                    displayName = TimeZone.getDefault().getDisplayName(false, 0);
                                                                                                                                                    if (displayName == null) {
                                                                                                                                                        displayName = CodeInputView.EMPTY_TEXT;
                                                                                                                                                    }
                                                                                                                                                    map11.put("AD37", displayName);
                                                                                                                                                    string6 = Locale.getDefault().toString();
                                                                                                                                                    if (string6 != null) {
                                                                                                                                                        str23 = string6;
                                                                                                                                                    }
                                                                                                                                                    map11.put("AD38", str23);
                                                                                                                                                    i12 = 0;
                                                                                                                                                    i12 = Settings.System.getInt(context.getContentResolver(), "airplane_mode_on", 0);
                                                                                                                                                    if (i12 == 1) {
                                                                                                                                                        str14 = "1";
                                                                                                                                                    } else {
                                                                                                                                                        str14 = SplashScreen.track.spmD;
                                                                                                                                                    }
                                                                                                                                                    map11.put("AD39", str14);
                                                                                                                                                    map11.put("AD40", m.a.q(context));
                                                                                                                                                    StatFs statFs15 = new StatFs(Environment.getDataDirectory().getPath());
                                                                                                                                                    availableBlocks = ((long) statFs15.getAvailableBlocks()) * ((long) statFs15.getBlockSize());
                                                                                                                                                    map11.put("AD41", androidx.credentials.e.b(availableBlocks, CodeInputView.EMPTY_TEXT));
                                                                                                                                                    map11.put("AD42", m.a.c());
                                                                                                                                                    map11.put("AD100", m.a.f());
                                                                                                                                                    map11.put("AD102", nativeProp);
                                                                                                                                                    map11.put("AD104", nativeProp8);
                                                                                                                                                    map11.put("AD107", e(context));
                                                                                                                                                    map11.put("AD108", nativeProp9);
                                                                                                                                                    map11.put("AD111", nativeProp10);
                                                                                                                                                    map11.put("AL3", m.a.r(context));
                                                                                                                                                    return map11;
                                                                                                                                                }
                                                                                                                                                map = map4;
                                                                                                                                                str = "SEC_SDK-apdid";
                                                                                                                                                if (y(string)) {
                                                                                                                                                    string = Settings.Secure.getString(context.getContentResolver(), "bluetooth_address");
                                                                                                                                                } else {
                                                                                                                                                    string = Settings.Secure.getString(context.getContentResolver(), "bluetooth_address");
                                                                                                                                                }
                                                                                                                                                if (string == null) {
                                                                                                                                                }
                                                                                                                                                while (true) {
                                                                                                                                                    if (i15 < 100) {
                                                                                                                                                        line3 = lineNumberReader.readLine();
                                                                                                                                                        if (line3 != 0) {
                                                                                                                                                            if (line3.contains("Serial")) {
                                                                                                                                                                r6 = obj2;
                                                                                                                                                                strTrim = line3.substring(line3.indexOf(r6) + 1).trim();
                                                                                                                                                                r10 = r6;
                                                                                                                                                                break;
                                                                                                                                                            }
                                                                                                                                                            i15++;
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    r10 = obj2;
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                            } catch (Throwable th19) {
                                                                                                                                                o.b.e("SEC_SDK-tool", th19);
                                                                                                                                            }
                                                                                                                                        } catch (Throwable th20) {
                                                                                                                                            th = th20;
                                                                                                                                            defaultAdapter = null;
                                                                                                                                        }
                                                                                                                                        bluetoothAdapter = defaultAdapter;
                                                                                                                                        str2 = address;
                                                                                                                                        if (str2 == null) {
                                                                                                                                            str2 = CodeInputView.EMPTY_TEXT;
                                                                                                                                        }
                                                                                                                                        string = str2;
                                                                                                                                        string2 = Settings.Secure.getString(context.getContentResolver(), "android_id");
                                                                                                                                        if (string2 == null) {
                                                                                                                                            string2 = CodeInputView.EMPTY_TEXT;
                                                                                                                                        }
                                                                                                                                        nativeProp = JNIBridge.getNativeProp(context, "AD102", (String) null);
                                                                                                                                        str3 = string;
                                                                                                                                        String nativeProp11 = JNIBridge.getNativeProp(context, "AD104", CodeInputView.EMPTY_TEXT);
                                                                                                                                        String nativeProp12 = JNIBridge.getNativeProp(context, "AD108", (String) null);
                                                                                                                                        if (APSecuritySdk.getMediaId) {
                                                                                                                                            i10 = 145;
                                                                                                                                        } else {
                                                                                                                                            i10 = 129;
                                                                                                                                        }
                                                                                                                                        str4 = string2;
                                                                                                                                        String nativeProp13 = JNIBridge.getNativeProp(context, "dynData", String.valueOf(i10));
                                                                                                                                        if (bVar != null) {
                                                                                                                                            if (y(strD)) {
                                                                                                                                                str17 = bVar.f14481a;
                                                                                                                                                if (str17 == null) {
                                                                                                                                                    str17 = CodeInputView.EMPTY_TEXT;
                                                                                                                                                }
                                                                                                                                            } else {
                                                                                                                                                str17 = strD;
                                                                                                                                            }
                                                                                                                                            if (y(strG)) {
                                                                                                                                                str18 = str17;
                                                                                                                                                str21 = bVar.f14482b;
                                                                                                                                                if (str21 == null) {
                                                                                                                                                    strG = CodeInputView.EMPTY_TEXT;
                                                                                                                                                } else {
                                                                                                                                                    strG = str21;
                                                                                                                                                }
                                                                                                                                            } else {
                                                                                                                                                str18 = str17;
                                                                                                                                            }
                                                                                                                                            if (y(strI)) {
                                                                                                                                                str20 = bVar.f14483c;
                                                                                                                                                if (str20 == null) {
                                                                                                                                                    strI = CodeInputView.EMPTY_TEXT;
                                                                                                                                                } else {
                                                                                                                                                    strI = str20;
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                            if (y(str3)) {
                                                                                                                                                str19 = bVar.f14484d;
                                                                                                                                                if (str19 == null) {
                                                                                                                                                    str19 = CodeInputView.EMPTY_TEXT;
                                                                                                                                                }
                                                                                                                                            } else {
                                                                                                                                                str19 = str3;
                                                                                                                                            }
                                                                                                                                            if (y(str4)) {
                                                                                                                                                str8 = bVar.f14485e;
                                                                                                                                                if (str8 == null) {
                                                                                                                                                    str8 = CodeInputView.EMPTY_TEXT;
                                                                                                                                                }
                                                                                                                                            } else {
                                                                                                                                                str8 = str4;
                                                                                                                                            }
                                                                                                                                            str5 = str18;
                                                                                                                                            str6 = strG;
                                                                                                                                            str7 = str19;
                                                                                                                                        } else {
                                                                                                                                            str5 = strD;
                                                                                                                                            str6 = strG;
                                                                                                                                            str7 = str3;
                                                                                                                                            nativeProp = nativeProp;
                                                                                                                                            strI = strI;
                                                                                                                                            str8 = str4;
                                                                                                                                        }
                                                                                                                                        JSONObject jSONObject9 = new JSONObject();
                                                                                                                                        jSONObject9.put("imei", str5);
                                                                                                                                        jSONObject9.put("imsi", str6);
                                                                                                                                        if (strI == null) {
                                                                                                                                            str16 = CodeInputView.EMPTY_TEXT;
                                                                                                                                        } else {
                                                                                                                                            str16 = strI;
                                                                                                                                        }
                                                                                                                                        jSONObject9.put("mac", str16);
                                                                                                                                        jSONObject9.put("bluetoothmac", str7);
                                                                                                                                        jSONObject9.put("gsi", str8);
                                                                                                                                        p.a.b(context, "device_feature_prefs_name", "device_feature_prefs_key", jSONObject9.toString());
                                                                                                                                        map2 = map;
                                                                                                                                        map2.put("AD1", str5);
                                                                                                                                        map2.put("AD2", str6);
                                                                                                                                        r6 = -1;
                                                                                                                                        String str39 = str22;
                                                                                                                                        sensorManager2 = (SensorManager) context.getSystemService(str39);
                                                                                                                                        r12 = r16;
                                                                                                                                        if (sensorManager2 != null) {
                                                                                                                                            r12 = r16;
                                                                                                                                            r12 = r16;
                                                                                                                                            r12 = r16;
                                                                                                                                            strB = null;
                                                                                                                                            r13 = r12;
                                                                                                                                        } else {
                                                                                                                                            r12 = r16;
                                                                                                                                            r12 = r16;
                                                                                                                                            r12 = r16;
                                                                                                                                            strB = null;
                                                                                                                                            r13 = r12;
                                                                                                                                        }
                                                                                                                                        if (strB == null) {
                                                                                                                                            strB = CodeInputView.EMPTY_TEXT;
                                                                                                                                        }
                                                                                                                                        map2.put("AD3", strB);
                                                                                                                                        map2.put("AD5", m.a.m(context));
                                                                                                                                        map2.put("AD6", m.a.o(context));
                                                                                                                                        map2.put("AD7", m.a.l(context));
                                                                                                                                        map2.put("AD8", strI);
                                                                                                                                        if (v(context, "android.permission.READ_PHONE_STATE")) {
                                                                                                                                            simSerialNumber = CodeInputView.EMPTY_TEXT;
                                                                                                                                        } else {
                                                                                                                                            telephonyManager = (TelephonyManager) context.getSystemService("phone");
                                                                                                                                            if (telephonyManager != null) {
                                                                                                                                                simSerialNumber = telephonyManager.getSimSerialNumber();
                                                                                                                                                if (y(simSerialNumber)) {
                                                                                                                                                    simSerialNumber = CodeInputView.EMPTY_TEXT;
                                                                                                                                                }
                                                                                                                                            } else {
                                                                                                                                                simSerialNumber = CodeInputView.EMPTY_TEXT;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        map2.put("AD9", simSerialNumber);
                                                                                                                                        map2.put("AD10", str8);
                                                                                                                                        strTrim = "0000000000000000";
                                                                                                                                        r13 = "/proc/cpuinfo";
                                                                                                                                        fileInputStream = new FileInputStream(new File((String) r13));
                                                                                                                                        inputStreamReader = new InputStreamReader(fileInputStream);
                                                                                                                                        lineNumberReader = new LineNumberReader(inputStreamReader);
                                                                                                                                        i15 = 1;
                                                                                                                                        lineNumberReader.close();
                                                                                                                                        inputStreamReader.close();
                                                                                                                                        fileInputStream.close();
                                                                                                                                        r6 = r10;
                                                                                                                                        r13 = r13;
                                                                                                                                        if (strTrim == null) {
                                                                                                                                            strTrim = CodeInputView.EMPTY_TEXT;
                                                                                                                                        }
                                                                                                                                        map2.put("AD11", strTrim);
                                                                                                                                        map2.put("AD12", m.a.h());
                                                                                                                                        map2.put("AD13", m.a.j());
                                                                                                                                        fileReader = new FileReader("/proc/meminfo");
                                                                                                                                        bufferedReader = new BufferedReader(fileReader, AHEWidgetNode.AHE_WIDGET_NODE_IS_PRE_RENDERED);
                                                                                                                                        line2 = bufferedReader.readLine();
                                                                                                                                        if (line2 != null) {
                                                                                                                                            z10 = true;
                                                                                                                                            j10 = Integer.parseInt(line2.split("\\s+")[1]);
                                                                                                                                        } else {
                                                                                                                                            z10 = true;
                                                                                                                                            j10 = 0;
                                                                                                                                        }
                                                                                                                                        fileReader.close();
                                                                                                                                        bufferedReader.close();
                                                                                                                                        map2.put("AD14", CodeInputView.EMPTY_TEXT + j10);
                                                                                                                                        StatFs statFs16 = new StatFs(Environment.getDataDirectory().getPath());
                                                                                                                                        blockCount = ((long) statFs16.getBlockCount()) * ((long) statFs16.getBlockSize());
                                                                                                                                        map2.put("AD15", CodeInputView.EMPTY_TEXT + blockCount);
                                                                                                                                        if ("mounted".equals(Environment.getExternalStorageState())) {
                                                                                                                                            StatFs statFs17 = new StatFs(Environment.getExternalStorageDirectory().getPath());
                                                                                                                                            blockCount2 = ((long) statFs17.getBlockCount()) * ((long) statFs17.getBlockSize());
                                                                                                                                        } else {
                                                                                                                                            blockCount2 = 0;
                                                                                                                                        }
                                                                                                                                        map2.put("AD16", CodeInputView.EMPTY_TEXT + blockCount2);
                                                                                                                                        map2.put("AD18", str7);
                                                                                                                                        telephonyManager3 = (TelephonyManager) context.getSystemService("phone");
                                                                                                                                        if (telephonyManager3 != null) {
                                                                                                                                            strValueOf = String.valueOf(telephonyManager3.getNetworkType());
                                                                                                                                        } else {
                                                                                                                                            strValueOf = CodeInputView.EMPTY_TEXT;
                                                                                                                                        }
                                                                                                                                        map2.put("AD19", strValueOf);
                                                                                                                                        strA = m.a.a("gsm.version.baseband", "no message");
                                                                                                                                        if (strA == null) {
                                                                                                                                            strA = CodeInputView.EMPTY_TEXT;
                                                                                                                                        }
                                                                                                                                        map2.put("AD20", strA);
                                                                                                                                        i14 = Build.VERSION.SDK_INT;
                                                                                                                                        if (i14 < 29) {
                                                                                                                                            serial = CodeInputView.EMPTY_TEXT;
                                                                                                                                        } else if (i14 >= 28) {
                                                                                                                                            serial = Build.SERIAL;
                                                                                                                                        } else if (v(context, "android.permission.READ_PHONE_STATE")) {
                                                                                                                                            serial = Build.getSerial();
                                                                                                                                        } else {
                                                                                                                                            serial = CodeInputView.EMPTY_TEXT;
                                                                                                                                        }
                                                                                                                                        if (serial == null) {
                                                                                                                                            serial = CodeInputView.EMPTY_TEXT;
                                                                                                                                        }
                                                                                                                                        map2.put("AD23", serial);
                                                                                                                                        jSONArray = new JSONArray();
                                                                                                                                        sensorManager = (SensorManager) context.getSystemService(str39);
                                                                                                                                        if (sensorManager != null) {
                                                                                                                                            while (r0.hasNext()) {
                                                                                                                                                if (sensor != null) {
                                                                                                                                                    JSONObject jSONObject10 = new JSONObject();
                                                                                                                                                    jSONObject10.put(WVPluginManager.KEY_NAME, sensor.getName());
                                                                                                                                                    jSONObject10.put("version", sensor.getVersion());
                                                                                                                                                    jSONObject10.put("vendor", sensor.getVendor());
                                                                                                                                                    jSONArray.put(jSONObject10);
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        string3 = jSONArray.toString();
                                                                                                                                        if (y(string3)) {
                                                                                                                                            str9 = CodeInputView.EMPTY_TEXT;
                                                                                                                                        } else {
                                                                                                                                            byteArrayInputStream = new ByteArrayInputStream(string3.getBytes("utf-8"));
                                                                                                                                            ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                                                                                                                                            gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream5);
                                                                                                                                            bArr = new byte[1024];
                                                                                                                                            while (true) {
                                                                                                                                                i11 = byteArrayInputStream.read(bArr, 0, 1024);
                                                                                                                                                if (i11 != -1) {
                                                                                                                                                    break;
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                gZIPOutputStream.write(bArr, 0, i11);
                                                                                                                                            }
                                                                                                                                            gZIPOutputStream.flush();
                                                                                                                                            gZIPOutputStream.close();
                                                                                                                                            byte[] byteArray5 = byteArrayOutputStream5.toByteArray();
                                                                                                                                            byteArrayOutputStream5.flush();
                                                                                                                                            byteArrayOutputStream5.close();
                                                                                                                                            byteArrayInputStream.close();
                                                                                                                                            str9 = new String(Base64.encode(byteArray5, 2));
                                                                                                                                        }
                                                                                                                                        map2.put("AD24", str9);
                                                                                                                                        telephonyManager2 = (TelephonyManager) context.getSystemService("phone");
                                                                                                                                        if (telephonyManager2 != null) {
                                                                                                                                            networkOperatorName = telephonyManager2.getNetworkOperatorName();
                                                                                                                                        } else {
                                                                                                                                            networkOperatorName = null;
                                                                                                                                        }
                                                                                                                                        if (networkOperatorName != null) {
                                                                                                                                            networkOperatorName = CodeInputView.EMPTY_TEXT;
                                                                                                                                        } else {
                                                                                                                                            networkOperatorName = CodeInputView.EMPTY_TEXT;
                                                                                                                                        }
                                                                                                                                        map2.put("AD26", networkOperatorName);
                                                                                                                                        sb6 = new StringBuilder();
                                                                                                                                        strArr = new String[]{"/dev/qemu_pipe", "/dev/socket/qemud", "/system/lib/libc_malloc_debug_qemu.so", "/sys/qemu_trace", "/system/bin/qemu-props", "/dev/socket/genyd", "/dev/socket/baseband_genyd"};
                                                                                                                                        sb6.append("00");
                                                                                                                                        sb6.append(r6);
                                                                                                                                        i13 = 0;
                                                                                                                                        while (i13 < 7) {
                                                                                                                                            if (new File(strArr[i13]).exists()) {
                                                                                                                                                str11 = str25;
                                                                                                                                                sb6.append(str11);
                                                                                                                                                str10 = str24;
                                                                                                                                            } else {
                                                                                                                                                str10 = str24;
                                                                                                                                                str11 = str25;
                                                                                                                                                sb6.append(str10);
                                                                                                                                            }
                                                                                                                                            i13++;
                                                                                                                                            str25 = str11;
                                                                                                                                            str24 = str10;
                                                                                                                                        }
                                                                                                                                        str10 = str24;
                                                                                                                                        str11 = str25;
                                                                                                                                        string4 = sb6.toString();
                                                                                                                                        map2.put("AD27", string4);
                                                                                                                                        sb2 = new StringBuilder("00:");
                                                                                                                                        linkedHashMapD = i.d("/system/build.prop", "ro.product.name=sdk", "/proc/tty/drivers", "goldfish");
                                                                                                                                        linkedHashMapD.put(r13, "goldfish");
                                                                                                                                        while (r10.hasNext()) {
                                                                                                                                            lineNumberReader2 = new LineNumberReader(new InputStreamReader(new FileInputStream(str26)));
                                                                                                                                            while (true) {
                                                                                                                                                line = lineNumberReader2.readLine();
                                                                                                                                                if (line != null) {
                                                                                                                                                    c12 = '0';
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                if (line.toLowerCase().contains((CharSequence) linkedHashMapD.get(str26))) {
                                                                                                                                                    c12 = '1';
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                            sb2.append(c12);
                                                                                                                                            lineNumberReader2.close();
                                                                                                                                        }
                                                                                                                                        map2.put("AD28", sb2.toString());
                                                                                                                                        sb3 = new StringBuilder("00:");
                                                                                                                                        linkedHashMapD2 = i.d("ro.hardware", "goldfish", "ro.kernel.qemu", str11);
                                                                                                                                        linkedHashMapD2.put("ro.product.device", "generic");
                                                                                                                                        linkedHashMapD2.put("ro.product.model", "sdk");
                                                                                                                                        linkedHashMapD2.put("ro.product.brand", "generic");
                                                                                                                                        linkedHashMapD2.put("ro.product.name", "sdk");
                                                                                                                                        linkedHashMapD2.put("ro.build.fingerprint", "test-keys");
                                                                                                                                        linkedHashMapD2.put("ro.product.manufacturer", "unknow");
                                                                                                                                        while (r7.hasNext()) {
                                                                                                                                            String str215 = (String) linkedHashMapD2.get(str27);
                                                                                                                                            strA2 = m.a.a(str27, CodeInputView.EMPTY_TEXT);
                                                                                                                                            if (strA2 == null) {
                                                                                                                                                c11 = '0';
                                                                                                                                            } else {
                                                                                                                                                c11 = '0';
                                                                                                                                            }
                                                                                                                                            sb3.append(c11);
                                                                                                                                        }
                                                                                                                                        map2.put("AD29", sb3.toString());
                                                                                                                                        sb4 = new StringBuilder("00:");
                                                                                                                                        Class.forName(new String[]{"dalvik.system.Taint"}[0]);
                                                                                                                                        sb4.append(str11);
                                                                                                                                        map2.put("AD30", sb4.toString());
                                                                                                                                        sb5 = new StringBuilder("00:");
                                                                                                                                        linkedHashMapD3 = i.d("BRAND", "generic", "BOARD", AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN);
                                                                                                                                        linkedHashMapD3.put("DEVICE", "generic");
                                                                                                                                        linkedHashMapD3.put("HARDWARE", "goldfish");
                                                                                                                                        linkedHashMapD3.put("PRODUCT", "sdk");
                                                                                                                                        linkedHashMapD3.put("MODEL", "sdk");
                                                                                                                                        while (r7.hasNext()) {
                                                                                                                                            str15 = (String) Build.class.getField(str29).get(null);
                                                                                                                                            String str310 = (String) linkedHashMapD3.get(str29);
                                                                                                                                            if (str15 != null) {
                                                                                                                                                lowerCase = str15.toLowerCase();
                                                                                                                                            } else {
                                                                                                                                                lowerCase = null;
                                                                                                                                            }
                                                                                                                                            if (lowerCase == null) {
                                                                                                                                                c10 = '0';
                                                                                                                                            } else {
                                                                                                                                                c10 = '0';
                                                                                                                                            }
                                                                                                                                            sb5.append(c10);
                                                                                                                                        }
                                                                                                                                        map2.put("AD31", sb5.toString());
                                                                                                                                        map2.put("AD32", String.valueOf(m.a.p()));
                                                                                                                                        str12 = SystemClock.elapsedRealtime() + CodeInputView.EMPTY_TEXT;
                                                                                                                                        map2.put("AD33", str12);
                                                                                                                                        keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
                                                                                                                                        if (keyguardManager == null) {
                                                                                                                                            map3 = map2;
                                                                                                                                            str13 = "0:0";
                                                                                                                                        } else {
                                                                                                                                            map3 = map2;
                                                                                                                                            str13 = "0:0";
                                                                                                                                        }
                                                                                                                                        HashMap map12 = map3;
                                                                                                                                        map12.put("AD34", str13);
                                                                                                                                        intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                                                                                                                                        if (intentRegisterReceiver == null) {
                                                                                                                                            string5 = CodeInputView.EMPTY_TEXT;
                                                                                                                                        } else {
                                                                                                                                            int intExtra9 = intentRegisterReceiver.getIntExtra("level", -1);
                                                                                                                                            intExtra = intentRegisterReceiver.getIntExtra(AHEScrollableLayout.MSG_PROPERTY_status, -1);
                                                                                                                                            if (intExtra != 2) {
                                                                                                                                                z10 = false;
                                                                                                                                            }
                                                                                                                                            ?? sb15 = new StringBuilder();
                                                                                                                                            if (z10) {
                                                                                                                                                str11 = str10;
                                                                                                                                            }
                                                                                                                                            sb15.append(str11);
                                                                                                                                            sb15.append(r6);
                                                                                                                                            sb15.append(intExtra9);
                                                                                                                                            string5 = sb15.toString();
                                                                                                                                        }
                                                                                                                                        map12.put("AD35", string5);
                                                                                                                                        map12.put("AD36", m.a.k(context));
                                                                                                                                        displayName = TimeZone.getDefault().getDisplayName(false, 0);
                                                                                                                                        if (displayName == null) {
                                                                                                                                            displayName = CodeInputView.EMPTY_TEXT;
                                                                                                                                        }
                                                                                                                                        map12.put("AD37", displayName);
                                                                                                                                        string6 = Locale.getDefault().toString();
                                                                                                                                        if (string6 != null) {
                                                                                                                                            str23 = string6;
                                                                                                                                        }
                                                                                                                                        map12.put("AD38", str23);
                                                                                                                                        i12 = 0;
                                                                                                                                        i12 = Settings.System.getInt(context.getContentResolver(), "airplane_mode_on", 0);
                                                                                                                                        if (i12 == 1) {
                                                                                                                                            str14 = "1";
                                                                                                                                        } else {
                                                                                                                                            str14 = SplashScreen.track.spmD;
                                                                                                                                        }
                                                                                                                                        map12.put("AD39", str14);
                                                                                                                                        map12.put("AD40", m.a.q(context));
                                                                                                                                        StatFs statFs18 = new StatFs(Environment.getDataDirectory().getPath());
                                                                                                                                        availableBlocks = ((long) statFs18.getAvailableBlocks()) * ((long) statFs18.getBlockSize());
                                                                                                                                        map12.put("AD41", androidx.credentials.e.b(availableBlocks, CodeInputView.EMPTY_TEXT));
                                                                                                                                        map12.put("AD42", m.a.c());
                                                                                                                                        map12.put("AD100", m.a.f());
                                                                                                                                        map12.put("AD102", nativeProp);
                                                                                                                                        map12.put("AD104", nativeProp11);
                                                                                                                                        map12.put("AD107", e(context));
                                                                                                                                        map12.put("AD108", nativeProp12);
                                                                                                                                        map12.put("AD111", nativeProp13);
                                                                                                                                        map12.put("AL3", m.a.r(context));
                                                                                                                                        return map12;
                                                                                                                                    }
                                                                                                                                    str22 = "sensor";
                                                                                                                                    map = map4;
                                                                                                                                    str = "SEC_SDK-apdid";
                                                                                                                                    sensorManager = (SensorManager) context.getSystemService(str39);
                                                                                                                                    if (sensorManager != null) {
                                                                                                                                        while (r0.hasNext()) {
                                                                                                                                            if (sensor != null) {
                                                                                                                                                JSONObject jSONObject11 = new JSONObject();
                                                                                                                                                jSONObject11.put(WVPluginManager.KEY_NAME, sensor.getName());
                                                                                                                                                jSONObject11.put("version", sensor.getVersion());
                                                                                                                                                jSONObject11.put("vendor", sensor.getVendor());
                                                                                                                                                jSONArray.put(jSONObject11);
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                } catch (Throwable th21) {
                                                                                                                                    o.b.e("SEC_SDK-tool", th21);
                                                                                                                                }
                                                                                                                                string6 = Locale.getDefault().toString();
                                                                                                                            } catch (Throwable th22) {
                                                                                                                                o.b.e("SEC_SDK-tool", th22);
                                                                                                                                string6 = CodeInputView.EMPTY_TEXT;
                                                                                                                            }
                                                                                                                            strA = m.a.a("gsm.version.baseband", "no message");
                                                                                                                        } catch (Throwable th23) {
                                                                                                                            o.b.e("SEC_SDK-tool", th23);
                                                                                                                            strA = CodeInputView.EMPTY_TEXT;
                                                                                                                        }
                                                                                                                        StatFs statFs19 = new StatFs(Environment.getDataDirectory().getPath());
                                                                                                                        blockCount = ((long) statFs19.getBlockCount()) * ((long) statFs19.getBlockSize());
                                                                                                                    } catch (Throwable th24) {
                                                                                                                        o.b.e("SEC_SDK-tool", th24);
                                                                                                                        blockCount = 0;
                                                                                                                    }
                                                                                                                    sensorManager2 = (SensorManager) context.getSystemService(str39);
                                                                                                                    r12 = r16;
                                                                                                                    if (sensorManager2 != null) {
                                                                                                                        r12 = r16;
                                                                                                                        r12 = r16;
                                                                                                                        r12 = r16;
                                                                                                                        strB = null;
                                                                                                                        r13 = r12;
                                                                                                                    } else {
                                                                                                                        r12 = r16;
                                                                                                                        r12 = r16;
                                                                                                                        r12 = r16;
                                                                                                                        strB = null;
                                                                                                                        r13 = r12;
                                                                                                                    }
                                                                                                                    while (true) {
                                                                                                                        if (i15 < 100) {
                                                                                                                            line3 = lineNumberReader.readLine();
                                                                                                                            if (line3 != 0) {
                                                                                                                                if (line3.contains("Serial")) {
                                                                                                                                    r6 = obj2;
                                                                                                                                    strTrim = line3.substring(line3.indexOf(r6) + 1).trim();
                                                                                                                                    r10 = r6;
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                i15++;
                                                                                                                            }
                                                                                                                        }
                                                                                                                        r10 = obj2;
                                                                                                                        break;
                                                                                                                    }
                                                                                                                } catch (Throwable th25) {
                                                                                                                    o.b.e("SEC_SDK-tool", th25);
                                                                                                                    r12 = r16;
                                                                                                                }
                                                                                                                telephonyManager2 = (TelephonyManager) context.getSystemService("phone");
                                                                                                                if (telephonyManager2 != null) {
                                                                                                                    networkOperatorName = telephonyManager2.getNetworkOperatorName();
                                                                                                                } else {
                                                                                                                    networkOperatorName = null;
                                                                                                                }
                                                                                                            } catch (Throwable th26) {
                                                                                                                o.b.e("SEC_SDK-tool", th26);
                                                                                                            }
                                                                                                            Class.forName(new String[]{"dalvik.system.Taint"}[0]);
                                                                                                            sb4.append(str11);
                                                                                                        } catch (Throwable unused13) {
                                                                                                            sb4.append(str10);
                                                                                                        }
                                                                                                        displayName = TimeZone.getDefault().getDisplayName(false, 0);
                                                                                                    } catch (Throwable th27) {
                                                                                                        o.b.e("SEC_SDK-tool", th27);
                                                                                                        displayName = CodeInputView.EMPTY_TEXT;
                                                                                                    }
                                                                                                    keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
                                                                                                    if (keyguardManager == null) {
                                                                                                        map3 = map2;
                                                                                                        str13 = "0:0";
                                                                                                    } else {
                                                                                                        map3 = map2;
                                                                                                        str13 = "0:0";
                                                                                                    }
                                                                                                } catch (Throwable th28) {
                                                                                                    th = th28;
                                                                                                    map3 = map2;
                                                                                                    o.b.e("SEC_SDK-tool", th);
                                                                                                    str13 = CodeInputView.EMPTY_TEXT;
                                                                                                    HashMap map13 = map3;
                                                                                                    map13.put("AD34", str13);
                                                                                                    intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                                                                                                    if (intentRegisterReceiver == null) {
                                                                                                        string5 = CodeInputView.EMPTY_TEXT;
                                                                                                    } else {
                                                                                                        int intExtra10 = intentRegisterReceiver.getIntExtra("level", -1);
                                                                                                        intExtra = intentRegisterReceiver.getIntExtra(AHEScrollableLayout.MSG_PROPERTY_status, -1);
                                                                                                        if (intExtra != 2) {
                                                                                                            z10 = false;
                                                                                                        }
                                                                                                        ?? sb16 = new StringBuilder();
                                                                                                        if (z10) {
                                                                                                            str11 = str10;
                                                                                                        }
                                                                                                        sb16.append(str11);
                                                                                                        sb16.append(r6);
                                                                                                        sb16.append(intExtra10);
                                                                                                        string5 = sb16.toString();
                                                                                                    }
                                                                                                    map13.put("AD35", string5);
                                                                                                    map13.put("AD36", m.a.k(context));
                                                                                                    displayName = TimeZone.getDefault().getDisplayName(false, 0);
                                                                                                    if (displayName == null) {
                                                                                                        displayName = CodeInputView.EMPTY_TEXT;
                                                                                                    }
                                                                                                    map13.put("AD37", displayName);
                                                                                                    string6 = Locale.getDefault().toString();
                                                                                                    if (string6 != null) {
                                                                                                        str23 = string6;
                                                                                                    }
                                                                                                    map13.put("AD38", str23);
                                                                                                    i12 = 0;
                                                                                                    i12 = Settings.System.getInt(context.getContentResolver(), "airplane_mode_on", 0);
                                                                                                    if (i12 == 1) {
                                                                                                        str14 = "1";
                                                                                                    } else {
                                                                                                        str14 = SplashScreen.track.spmD;
                                                                                                    }
                                                                                                    map13.put("AD39", str14);
                                                                                                    map13.put("AD40", m.a.q(context));
                                                                                                    StatFs statFs110 = new StatFs(Environment.getDataDirectory().getPath());
                                                                                                    availableBlocks = ((long) statFs110.getAvailableBlocks()) * ((long) statFs110.getBlockSize());
                                                                                                    map13.put("AD41", androidx.credentials.e.b(availableBlocks, CodeInputView.EMPTY_TEXT));
                                                                                                    map13.put("AD42", m.a.c());
                                                                                                    map13.put("AD100", m.a.f());
                                                                                                    map13.put("AD102", nativeProp);
                                                                                                    map13.put("AD104", nativeProp11);
                                                                                                    map13.put("AD107", e(context));
                                                                                                    map13.put("AD108", nativeProp12);
                                                                                                    map13.put("AD111", nativeProp13);
                                                                                                    map13.put("AL3", m.a.r(context));
                                                                                                    return map13;
                                                                                                }
                                                                                                telephonyManager3 = (TelephonyManager) context.getSystemService("phone");
                                                                                                if (telephonyManager3 != null) {
                                                                                                    strValueOf = String.valueOf(telephonyManager3.getNetworkType());
                                                                                                } else {
                                                                                                    strValueOf = CodeInputView.EMPTY_TEXT;
                                                                                                }
                                                                                            } catch (Throwable th29) {
                                                                                                o.b.e("SEC_SDK-tool", th29);
                                                                                            }
                                                                                            JSONObject jSONObject12 = new JSONObject();
                                                                                            jSONObject12.put("imei", str5);
                                                                                            jSONObject12.put("imsi", str6);
                                                                                            if (strI == null) {
                                                                                                str16 = CodeInputView.EMPTY_TEXT;
                                                                                            } else {
                                                                                                str16 = strI;
                                                                                            }
                                                                                            jSONObject12.put("mac", str16);
                                                                                            jSONObject12.put("bluetoothmac", str7);
                                                                                            jSONObject12.put("gsi", str8);
                                                                                            p.a.b(context, "device_feature_prefs_name", "device_feature_prefs_key", jSONObject12.toString());
                                                                                        } catch (Exception e13) {
                                                                                            o.b.e(str, e13);
                                                                                        }
                                                                                        string2 = Settings.Secure.getString(context.getContentResolver(), "android_id");
                                                                                    } catch (Throwable th30) {
                                                                                        o.b.e("SEC_SDK-tool", th30);
                                                                                        string2 = CodeInputView.EMPTY_TEXT;
                                                                                    }
                                                                                    StatFs statFs111 = new StatFs(Environment.getDataDirectory().getPath());
                                                                                    availableBlocks = ((long) statFs111.getAvailableBlocks()) * ((long) statFs111.getBlockSize());
                                                                                } catch (Throwable th31) {
                                                                                    o.b.e("SEC_SDK-tool", th31);
                                                                                    availableBlocks = 0;
                                                                                }
                                                                                sb6 = new StringBuilder();
                                                                                strArr = new String[]{"/dev/qemu_pipe", "/dev/socket/qemud", "/system/lib/libc_malloc_debug_qemu.so", "/sys/qemu_trace", "/system/bin/qemu-props", "/dev/socket/genyd", "/dev/socket/baseband_genyd"};
                                                                                sb6.append("00");
                                                                                sb6.append(r6);
                                                                                i13 = 0;
                                                                                while (i13 < 7) {
                                                                                    if (new File(strArr[i13]).exists()) {
                                                                                        str11 = str25;
                                                                                        sb6.append(str11);
                                                                                        str10 = str24;
                                                                                    } else {
                                                                                        str10 = str24;
                                                                                        str11 = str25;
                                                                                        sb6.append(str10);
                                                                                    }
                                                                                    i13++;
                                                                                    str25 = str11;
                                                                                    str24 = str10;
                                                                                }
                                                                                str10 = str24;
                                                                                str11 = str25;
                                                                                string4 = sb6.toString();
                                                                            } catch (Throwable th32) {
                                                                                th = th32;
                                                                                str10 = str24;
                                                                                str11 = str25;
                                                                            }
                                                                            intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                                                                            if (intentRegisterReceiver == null) {
                                                                                string5 = CodeInputView.EMPTY_TEXT;
                                                                            } else {
                                                                                int intExtra11 = intentRegisterReceiver.getIntExtra("level", -1);
                                                                                intExtra = intentRegisterReceiver.getIntExtra(AHEScrollableLayout.MSG_PROPERTY_status, -1);
                                                                                if (intExtra != 2) {
                                                                                    z10 = false;
                                                                                }
                                                                                ?? sb17 = new StringBuilder();
                                                                                if (z10) {
                                                                                    str11 = str10;
                                                                                }
                                                                                sb17.append(str11);
                                                                                sb17.append(r6);
                                                                                sb17.append(intExtra11);
                                                                                string5 = sb17.toString();
                                                                            }
                                                                        } catch (Throwable th33) {
                                                                            o.b.e("SEC_SDK-tool", th33);
                                                                        }
                                                                        bufferedReader.close();
                                                                    } catch (Throwable unused14) {
                                                                    }
                                                                    inputStreamReader.close();
                                                                } catch (Throwable unused15) {
                                                                }
                                                                lineNumberReader.close();
                                                            } catch (Throwable unused16) {
                                                            }
                                                            lineNumberReader = new LineNumberReader(inputStreamReader);
                                                            i15 = 1;
                                                            fileInputStream.close();
                                                            r6 = r10;
                                                            r13 = r13;
                                                        } catch (Throwable th34) {
                                                            th = th34;
                                                            r6 = obj2;
                                                            r13 = r13;
                                                            lineNumberReader = null;
                                                            o.b.e("SEC_SDK-tool", th);
                                                            if (lineNumberReader != null) {
                                                                lineNumberReader.close();
                                                            }
                                                            if (inputStreamReader != null) {
                                                                inputStreamReader.close();
                                                            }
                                                            if (fileInputStream != null) {
                                                                fileInputStream.close();
                                                                r6 = r6;
                                                                r13 = r13;
                                                            }
                                                            if (strTrim == null) {
                                                                strTrim = CodeInputView.EMPTY_TEXT;
                                                            }
                                                            map2.put("AD11", strTrim);
                                                            map2.put("AD12", m.a.h());
                                                            map2.put("AD13", m.a.j());
                                                            fileReader = new FileReader("/proc/meminfo");
                                                            bufferedReader = new BufferedReader(fileReader, AHEWidgetNode.AHE_WIDGET_NODE_IS_PRE_RENDERED);
                                                            line2 = bufferedReader.readLine();
                                                            if (line2 != null) {
                                                                z10 = true;
                                                                j10 = Integer.parseInt(line2.split("\\s+")[1]);
                                                            } else {
                                                                z10 = true;
                                                                j10 = 0;
                                                            }
                                                            fileReader.close();
                                                            bufferedReader.close();
                                                            map2.put("AD14", CodeInputView.EMPTY_TEXT + j10);
                                                            StatFs statFs112 = new StatFs(Environment.getDataDirectory().getPath());
                                                            blockCount = ((long) statFs112.getBlockCount()) * ((long) statFs112.getBlockSize());
                                                            map2.put("AD15", CodeInputView.EMPTY_TEXT + blockCount);
                                                            if ("mounted".equals(Environment.getExternalStorageState())) {
                                                                StatFs statFs113 = new StatFs(Environment.getExternalStorageDirectory().getPath());
                                                                blockCount2 = ((long) statFs113.getBlockCount()) * ((long) statFs113.getBlockSize());
                                                            } else {
                                                                blockCount2 = 0;
                                                            }
                                                            map2.put("AD16", CodeInputView.EMPTY_TEXT + blockCount2);
                                                            map2.put("AD18", str7);
                                                            telephonyManager3 = (TelephonyManager) context.getSystemService("phone");
                                                            if (telephonyManager3 != null) {
                                                                strValueOf = String.valueOf(telephonyManager3.getNetworkType());
                                                            } else {
                                                                strValueOf = CodeInputView.EMPTY_TEXT;
                                                            }
                                                            map2.put("AD19", strValueOf);
                                                            strA = m.a.a("gsm.version.baseband", "no message");
                                                            if (strA == null) {
                                                                strA = CodeInputView.EMPTY_TEXT;
                                                            }
                                                            map2.put("AD20", strA);
                                                            i14 = Build.VERSION.SDK_INT;
                                                            if (i14 < 29) {
                                                                serial = CodeInputView.EMPTY_TEXT;
                                                            } else if (i14 >= 28) {
                                                                serial = Build.SERIAL;
                                                            } else if (v(context, "android.permission.READ_PHONE_STATE")) {
                                                                serial = Build.getSerial();
                                                            } else {
                                                                serial = CodeInputView.EMPTY_TEXT;
                                                            }
                                                            if (serial == null) {
                                                                serial = CodeInputView.EMPTY_TEXT;
                                                            }
                                                            map2.put("AD23", serial);
                                                            jSONArray = new JSONArray();
                                                            sensorManager = (SensorManager) context.getSystemService(str39);
                                                            if (sensorManager != null) {
                                                                while (r0.hasNext()) {
                                                                    if (sensor != null) {
                                                                        JSONObject jSONObject13 = new JSONObject();
                                                                        jSONObject13.put(WVPluginManager.KEY_NAME, sensor.getName());
                                                                        jSONObject13.put("version", sensor.getVersion());
                                                                        jSONObject13.put("vendor", sensor.getVendor());
                                                                        jSONArray.put(jSONObject13);
                                                                    }
                                                                }
                                                            }
                                                            string3 = jSONArray.toString();
                                                            if (y(string3)) {
                                                                str9 = CodeInputView.EMPTY_TEXT;
                                                            } else {
                                                                byteArrayInputStream = new ByteArrayInputStream(string3.getBytes("utf-8"));
                                                                ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                                                                gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream6);
                                                                bArr = new byte[1024];
                                                                while (true) {
                                                                    i11 = byteArrayInputStream.read(bArr, 0, 1024);
                                                                    if (i11 != -1) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    gZIPOutputStream.write(bArr, 0, i11);
                                                                }
                                                                gZIPOutputStream.flush();
                                                                gZIPOutputStream.close();
                                                                byte[] byteArray6 = byteArrayOutputStream6.toByteArray();
                                                                byteArrayOutputStream6.flush();
                                                                byteArrayOutputStream6.close();
                                                                byteArrayInputStream.close();
                                                                str9 = new String(Base64.encode(byteArray6, 2));
                                                            }
                                                            map2.put("AD24", str9);
                                                            telephonyManager2 = (TelephonyManager) context.getSystemService("phone");
                                                            if (telephonyManager2 != null) {
                                                                networkOperatorName = telephonyManager2.getNetworkOperatorName();
                                                            } else {
                                                                networkOperatorName = null;
                                                            }
                                                            if (networkOperatorName != null) {
                                                                networkOperatorName = CodeInputView.EMPTY_TEXT;
                                                            } else {
                                                                networkOperatorName = CodeInputView.EMPTY_TEXT;
                                                            }
                                                            map2.put("AD26", networkOperatorName);
                                                            sb6 = new StringBuilder();
                                                            strArr = new String[]{"/dev/qemu_pipe", "/dev/socket/qemud", "/system/lib/libc_malloc_debug_qemu.so", "/sys/qemu_trace", "/system/bin/qemu-props", "/dev/socket/genyd", "/dev/socket/baseband_genyd"};
                                                            sb6.append("00");
                                                            sb6.append(r6);
                                                            i13 = 0;
                                                            while (i13 < 7) {
                                                                if (new File(strArr[i13]).exists()) {
                                                                    str11 = str25;
                                                                    sb6.append(str11);
                                                                    str10 = str24;
                                                                } else {
                                                                    str10 = str24;
                                                                    str11 = str25;
                                                                    sb6.append(str10);
                                                                }
                                                                i13++;
                                                                str25 = str11;
                                                                str24 = str10;
                                                            }
                                                            str10 = str24;
                                                            str11 = str25;
                                                            string4 = sb6.toString();
                                                            map2.put("AD27", string4);
                                                            sb2 = new StringBuilder("00:");
                                                            linkedHashMapD = i.d("/system/build.prop", "ro.product.name=sdk", "/proc/tty/drivers", "goldfish");
                                                            linkedHashMapD.put(r13, "goldfish");
                                                            while (r10.hasNext()) {
                                                                lineNumberReader2 = new LineNumberReader(new InputStreamReader(new FileInputStream(str26)));
                                                                while (true) {
                                                                    line = lineNumberReader2.readLine();
                                                                    if (line != null) {
                                                                        c12 = '0';
                                                                        break;
                                                                    }
                                                                    if (line.toLowerCase().contains((CharSequence) linkedHashMapD.get(str26))) {
                                                                        c12 = '1';
                                                                        break;
                                                                    }
                                                                }
                                                                sb2.append(c12);
                                                                lineNumberReader2.close();
                                                            }
                                                            map2.put("AD28", sb2.toString());
                                                            sb3 = new StringBuilder("00:");
                                                            linkedHashMapD2 = i.d("ro.hardware", "goldfish", "ro.kernel.qemu", str11);
                                                            linkedHashMapD2.put("ro.product.device", "generic");
                                                            linkedHashMapD2.put("ro.product.model", "sdk");
                                                            linkedHashMapD2.put("ro.product.brand", "generic");
                                                            linkedHashMapD2.put("ro.product.name", "sdk");
                                                            linkedHashMapD2.put("ro.build.fingerprint", "test-keys");
                                                            linkedHashMapD2.put("ro.product.manufacturer", "unknow");
                                                            while (r7.hasNext()) {
                                                                String str216 = (String) linkedHashMapD2.get(str27);
                                                                strA2 = m.a.a(str27, CodeInputView.EMPTY_TEXT);
                                                                if (strA2 == null) {
                                                                    c11 = '0';
                                                                } else {
                                                                    c11 = '0';
                                                                }
                                                                sb3.append(c11);
                                                            }
                                                            map2.put("AD29", sb3.toString());
                                                            sb4 = new StringBuilder("00:");
                                                            Class.forName(new String[]{"dalvik.system.Taint"}[0]);
                                                            sb4.append(str11);
                                                            map2.put("AD30", sb4.toString());
                                                            sb5 = new StringBuilder("00:");
                                                            linkedHashMapD3 = i.d("BRAND", "generic", "BOARD", AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN);
                                                            linkedHashMapD3.put("DEVICE", "generic");
                                                            linkedHashMapD3.put("HARDWARE", "goldfish");
                                                            linkedHashMapD3.put("PRODUCT", "sdk");
                                                            linkedHashMapD3.put("MODEL", "sdk");
                                                            while (r7.hasNext()) {
                                                                str15 = (String) Build.class.getField(str29).get(null);
                                                                String str311 = (String) linkedHashMapD3.get(str29);
                                                                if (str15 != null) {
                                                                    lowerCase = str15.toLowerCase();
                                                                } else {
                                                                    lowerCase = null;
                                                                }
                                                                if (lowerCase == null) {
                                                                    c10 = '0';
                                                                } else {
                                                                    c10 = '0';
                                                                }
                                                                sb5.append(c10);
                                                            }
                                                            map2.put("AD31", sb5.toString());
                                                            map2.put("AD32", String.valueOf(m.a.p()));
                                                            str12 = SystemClock.elapsedRealtime() + CodeInputView.EMPTY_TEXT;
                                                            map2.put("AD33", str12);
                                                            keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
                                                            if (keyguardManager == null) {
                                                                map3 = map2;
                                                                str13 = "0:0";
                                                            } else {
                                                                map3 = map2;
                                                                str13 = "0:0";
                                                            }
                                                            HashMap map14 = map3;
                                                            map14.put("AD34", str13);
                                                            intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                                                            if (intentRegisterReceiver == null) {
                                                                string5 = CodeInputView.EMPTY_TEXT;
                                                            } else {
                                                                int intExtra12 = intentRegisterReceiver.getIntExtra("level", -1);
                                                                intExtra = intentRegisterReceiver.getIntExtra(AHEScrollableLayout.MSG_PROPERTY_status, -1);
                                                                if (intExtra != 2) {
                                                                    z10 = false;
                                                                }
                                                                ?? sb18 = new StringBuilder();
                                                                if (z10) {
                                                                    str11 = str10;
                                                                }
                                                                sb18.append(str11);
                                                                sb18.append(r6);
                                                                sb18.append(intExtra12);
                                                                string5 = sb18.toString();
                                                            }
                                                            map14.put("AD35", string5);
                                                            map14.put("AD36", m.a.k(context));
                                                            displayName = TimeZone.getDefault().getDisplayName(false, 0);
                                                            if (displayName == null) {
                                                                displayName = CodeInputView.EMPTY_TEXT;
                                                            }
                                                            map14.put("AD37", displayName);
                                                            string6 = Locale.getDefault().toString();
                                                            if (string6 != null) {
                                                                str23 = string6;
                                                            }
                                                            map14.put("AD38", str23);
                                                            i12 = 0;
                                                            i12 = Settings.System.getInt(context.getContentResolver(), "airplane_mode_on", 0);
                                                            if (i12 == 1) {
                                                                str14 = "1";
                                                            } else {
                                                                str14 = SplashScreen.track.spmD;
                                                            }
                                                            map14.put("AD39", str14);
                                                            map14.put("AD40", m.a.q(context));
                                                            StatFs statFs114 = new StatFs(Environment.getDataDirectory().getPath());
                                                            availableBlocks = ((long) statFs114.getAvailableBlocks()) * ((long) statFs114.getBlockSize());
                                                            map14.put("AD41", androidx.credentials.e.b(availableBlocks, CodeInputView.EMPTY_TEXT));
                                                            map14.put("AD42", m.a.c());
                                                            map14.put("AD100", m.a.f());
                                                            map14.put("AD102", nativeProp);
                                                            map14.put("AD104", nativeProp11);
                                                            map14.put("AD107", e(context));
                                                            map14.put("AD108", nativeProp12);
                                                            map14.put("AD111", nativeProp13);
                                                            map14.put("AL3", m.a.r(context));
                                                            return map14;
                                                        }
                                                        inputStreamReader = new InputStreamReader(fileInputStream);
                                                    } catch (Throwable th35) {
                                                        th = th35;
                                                        obj3 = obj2;
                                                        r15 = r13;
                                                        inputStreamReader = null;
                                                        r6 = obj3;
                                                        r13 = r15;
                                                        lineNumberReader = null;
                                                        o.b.e("SEC_SDK-tool", th);
                                                        if (lineNumberReader != null) {
                                                            lineNumberReader.close();
                                                        }
                                                        if (inputStreamReader != null) {
                                                            inputStreamReader.close();
                                                        }
                                                        if (fileInputStream != null) {
                                                            fileInputStream.close();
                                                            r6 = r6;
                                                            r13 = r13;
                                                        }
                                                        if (strTrim == null) {
                                                            strTrim = CodeInputView.EMPTY_TEXT;
                                                        }
                                                        map2.put("AD11", strTrim);
                                                        map2.put("AD12", m.a.h());
                                                        map2.put("AD13", m.a.j());
                                                        fileReader = new FileReader("/proc/meminfo");
                                                        bufferedReader = new BufferedReader(fileReader, AHEWidgetNode.AHE_WIDGET_NODE_IS_PRE_RENDERED);
                                                        line2 = bufferedReader.readLine();
                                                        if (line2 != null) {
                                                            z10 = true;
                                                            j10 = Integer.parseInt(line2.split("\\s+")[1]);
                                                        } else {
                                                            z10 = true;
                                                            j10 = 0;
                                                        }
                                                        fileReader.close();
                                                        bufferedReader.close();
                                                        map2.put("AD14", CodeInputView.EMPTY_TEXT + j10);
                                                        StatFs statFs115 = new StatFs(Environment.getDataDirectory().getPath());
                                                        blockCount = ((long) statFs115.getBlockCount()) * ((long) statFs115.getBlockSize());
                                                        map2.put("AD15", CodeInputView.EMPTY_TEXT + blockCount);
                                                        if ("mounted".equals(Environment.getExternalStorageState())) {
                                                            StatFs statFs116 = new StatFs(Environment.getExternalStorageDirectory().getPath());
                                                            blockCount2 = ((long) statFs116.getBlockCount()) * ((long) statFs116.getBlockSize());
                                                        } else {
                                                            blockCount2 = 0;
                                                        }
                                                        map2.put("AD16", CodeInputView.EMPTY_TEXT + blockCount2);
                                                        map2.put("AD18", str7);
                                                        telephonyManager3 = (TelephonyManager) context.getSystemService("phone");
                                                        if (telephonyManager3 != null) {
                                                            strValueOf = String.valueOf(telephonyManager3.getNetworkType());
                                                        } else {
                                                            strValueOf = CodeInputView.EMPTY_TEXT;
                                                        }
                                                        map2.put("AD19", strValueOf);
                                                        strA = m.a.a("gsm.version.baseband", "no message");
                                                        if (strA == null) {
                                                            strA = CodeInputView.EMPTY_TEXT;
                                                        }
                                                        map2.put("AD20", strA);
                                                        i14 = Build.VERSION.SDK_INT;
                                                        if (i14 < 29) {
                                                            serial = CodeInputView.EMPTY_TEXT;
                                                        } else if (i14 >= 28) {
                                                            serial = Build.SERIAL;
                                                        } else if (v(context, "android.permission.READ_PHONE_STATE")) {
                                                            serial = Build.getSerial();
                                                        } else {
                                                            serial = CodeInputView.EMPTY_TEXT;
                                                        }
                                                        if (serial == null) {
                                                            serial = CodeInputView.EMPTY_TEXT;
                                                        }
                                                        map2.put("AD23", serial);
                                                        jSONArray = new JSONArray();
                                                        sensorManager = (SensorManager) context.getSystemService(str39);
                                                        if (sensorManager != null) {
                                                            while (r0.hasNext()) {
                                                                if (sensor != null) {
                                                                    JSONObject jSONObject14 = new JSONObject();
                                                                    jSONObject14.put(WVPluginManager.KEY_NAME, sensor.getName());
                                                                    jSONObject14.put("version", sensor.getVersion());
                                                                    jSONObject14.put("vendor", sensor.getVendor());
                                                                    jSONArray.put(jSONObject14);
                                                                }
                                                            }
                                                        }
                                                        string3 = jSONArray.toString();
                                                        if (y(string3)) {
                                                            str9 = CodeInputView.EMPTY_TEXT;
                                                        } else {
                                                            byteArrayInputStream = new ByteArrayInputStream(string3.getBytes("utf-8"));
                                                            ByteArrayOutputStream byteArrayOutputStream7 = new ByteArrayOutputStream();
                                                            gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream7);
                                                            bArr = new byte[1024];
                                                            while (true) {
                                                                i11 = byteArrayInputStream.read(bArr, 0, 1024);
                                                                if (i11 != -1) {
                                                                    break;
                                                                    break;
                                                                }
                                                                gZIPOutputStream.write(bArr, 0, i11);
                                                            }
                                                            gZIPOutputStream.flush();
                                                            gZIPOutputStream.close();
                                                            byte[] byteArray7 = byteArrayOutputStream7.toByteArray();
                                                            byteArrayOutputStream7.flush();
                                                            byteArrayOutputStream7.close();
                                                            byteArrayInputStream.close();
                                                            str9 = new String(Base64.encode(byteArray7, 2));
                                                        }
                                                        map2.put("AD24", str9);
                                                        telephonyManager2 = (TelephonyManager) context.getSystemService("phone");
                                                        if (telephonyManager2 != null) {
                                                            networkOperatorName = telephonyManager2.getNetworkOperatorName();
                                                        } else {
                                                            networkOperatorName = null;
                                                        }
                                                        if (networkOperatorName != null) {
                                                            networkOperatorName = CodeInputView.EMPTY_TEXT;
                                                        } else {
                                                            networkOperatorName = CodeInputView.EMPTY_TEXT;
                                                        }
                                                        map2.put("AD26", networkOperatorName);
                                                        sb6 = new StringBuilder();
                                                        strArr = new String[]{"/dev/qemu_pipe", "/dev/socket/qemud", "/system/lib/libc_malloc_debug_qemu.so", "/sys/qemu_trace", "/system/bin/qemu-props", "/dev/socket/genyd", "/dev/socket/baseband_genyd"};
                                                        sb6.append("00");
                                                        sb6.append(r6);
                                                        i13 = 0;
                                                        while (i13 < 7) {
                                                            if (new File(strArr[i13]).exists()) {
                                                                str11 = str25;
                                                                sb6.append(str11);
                                                                str10 = str24;
                                                            } else {
                                                                str10 = str24;
                                                                str11 = str25;
                                                                sb6.append(str10);
                                                            }
                                                            i13++;
                                                            str25 = str11;
                                                            str24 = str10;
                                                        }
                                                        str10 = str24;
                                                        str11 = str25;
                                                        string4 = sb6.toString();
                                                        map2.put("AD27", string4);
                                                        sb2 = new StringBuilder("00:");
                                                        linkedHashMapD = i.d("/system/build.prop", "ro.product.name=sdk", "/proc/tty/drivers", "goldfish");
                                                        linkedHashMapD.put(r13, "goldfish");
                                                        while (r10.hasNext()) {
                                                            lineNumberReader2 = new LineNumberReader(new InputStreamReader(new FileInputStream(str26)));
                                                            while (true) {
                                                                line = lineNumberReader2.readLine();
                                                                if (line != null) {
                                                                    c12 = '0';
                                                                    break;
                                                                }
                                                                if (line.toLowerCase().contains((CharSequence) linkedHashMapD.get(str26))) {
                                                                    c12 = '1';
                                                                    break;
                                                                }
                                                            }
                                                            sb2.append(c12);
                                                            lineNumberReader2.close();
                                                        }
                                                        map2.put("AD28", sb2.toString());
                                                        sb3 = new StringBuilder("00:");
                                                        linkedHashMapD2 = i.d("ro.hardware", "goldfish", "ro.kernel.qemu", str11);
                                                        linkedHashMapD2.put("ro.product.device", "generic");
                                                        linkedHashMapD2.put("ro.product.model", "sdk");
                                                        linkedHashMapD2.put("ro.product.brand", "generic");
                                                        linkedHashMapD2.put("ro.product.name", "sdk");
                                                        linkedHashMapD2.put("ro.build.fingerprint", "test-keys");
                                                        linkedHashMapD2.put("ro.product.manufacturer", "unknow");
                                                        while (r7.hasNext()) {
                                                            String str217 = (String) linkedHashMapD2.get(str27);
                                                            strA2 = m.a.a(str27, CodeInputView.EMPTY_TEXT);
                                                            if (strA2 == null) {
                                                                c11 = '0';
                                                            } else {
                                                                c11 = '0';
                                                            }
                                                            sb3.append(c11);
                                                        }
                                                        map2.put("AD29", sb3.toString());
                                                        sb4 = new StringBuilder("00:");
                                                        Class.forName(new String[]{"dalvik.system.Taint"}[0]);
                                                        sb4.append(str11);
                                                        map2.put("AD30", sb4.toString());
                                                        sb5 = new StringBuilder("00:");
                                                        linkedHashMapD3 = i.d("BRAND", "generic", "BOARD", AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN);
                                                        linkedHashMapD3.put("DEVICE", "generic");
                                                        linkedHashMapD3.put("HARDWARE", "goldfish");
                                                        linkedHashMapD3.put("PRODUCT", "sdk");
                                                        linkedHashMapD3.put("MODEL", "sdk");
                                                        while (r7.hasNext()) {
                                                            str15 = (String) Build.class.getField(str29).get(null);
                                                            String str312 = (String) linkedHashMapD3.get(str29);
                                                            if (str15 != null) {
                                                                lowerCase = str15.toLowerCase();
                                                            } else {
                                                                lowerCase = null;
                                                            }
                                                            if (lowerCase == null) {
                                                                c10 = '0';
                                                            } else {
                                                                c10 = '0';
                                                            }
                                                            sb5.append(c10);
                                                        }
                                                        map2.put("AD31", sb5.toString());
                                                        map2.put("AD32", String.valueOf(m.a.p()));
                                                        str12 = SystemClock.elapsedRealtime() + CodeInputView.EMPTY_TEXT;
                                                        map2.put("AD33", str12);
                                                        keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
                                                        if (keyguardManager == null) {
                                                            map3 = map2;
                                                            str13 = "0:0";
                                                        } else {
                                                            map3 = map2;
                                                            str13 = "0:0";
                                                        }
                                                        HashMap map15 = map3;
                                                        map15.put("AD34", str13);
                                                        intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                                                        if (intentRegisterReceiver == null) {
                                                            string5 = CodeInputView.EMPTY_TEXT;
                                                        } else {
                                                            int intExtra13 = intentRegisterReceiver.getIntExtra("level", -1);
                                                            intExtra = intentRegisterReceiver.getIntExtra(AHEScrollableLayout.MSG_PROPERTY_status, -1);
                                                            if (intExtra != 2) {
                                                                z10 = false;
                                                            }
                                                            ?? sb19 = new StringBuilder();
                                                            if (z10) {
                                                                str11 = str10;
                                                            }
                                                            sb19.append(str11);
                                                            sb19.append(r6);
                                                            sb19.append(intExtra13);
                                                            string5 = sb19.toString();
                                                        }
                                                        map15.put("AD35", string5);
                                                        map15.put("AD36", m.a.k(context));
                                                        displayName = TimeZone.getDefault().getDisplayName(false, 0);
                                                        if (displayName == null) {
                                                            displayName = CodeInputView.EMPTY_TEXT;
                                                        }
                                                        map15.put("AD37", displayName);
                                                        string6 = Locale.getDefault().toString();
                                                        if (string6 != null) {
                                                            str23 = string6;
                                                        }
                                                        map15.put("AD38", str23);
                                                        i12 = 0;
                                                        i12 = Settings.System.getInt(context.getContentResolver(), "airplane_mode_on", 0);
                                                        if (i12 == 1) {
                                                            str14 = "1";
                                                        } else {
                                                            str14 = SplashScreen.track.spmD;
                                                        }
                                                        map15.put("AD39", str14);
                                                        map15.put("AD40", m.a.q(context));
                                                        StatFs statFs117 = new StatFs(Environment.getDataDirectory().getPath());
                                                        availableBlocks = ((long) statFs117.getAvailableBlocks()) * ((long) statFs117.getBlockSize());
                                                        map15.put("AD41", androidx.credentials.e.b(availableBlocks, CodeInputView.EMPTY_TEXT));
                                                        map15.put("AD42", m.a.c());
                                                        map15.put("AD100", m.a.f());
                                                        map15.put("AD102", nativeProp);
                                                        map15.put("AD104", nativeProp11);
                                                        map15.put("AD107", e(context));
                                                        map15.put("AD108", nativeProp12);
                                                        map15.put("AD111", nativeProp13);
                                                        map15.put("AL3", m.a.r(context));
                                                        return map15;
                                                    }
                                                    fileInputStream = new FileInputStream(new File((String) r13));
                                                } catch (Throwable th36) {
                                                    th = th36;
                                                    r14 = r13;
                                                    fileInputStream = null;
                                                    obj3 = obj2;
                                                    r15 = r14;
                                                    inputStreamReader = null;
                                                    r6 = obj3;
                                                    r13 = r15;
                                                    lineNumberReader = null;
                                                    o.b.e("SEC_SDK-tool", th);
                                                    if (lineNumberReader != null) {
                                                        lineNumberReader.close();
                                                    }
                                                    if (inputStreamReader != null) {
                                                        inputStreamReader.close();
                                                    }
                                                    if (fileInputStream != null) {
                                                        fileInputStream.close();
                                                        r6 = r6;
                                                        r13 = r13;
                                                    }
                                                    if (strTrim == null) {
                                                        strTrim = CodeInputView.EMPTY_TEXT;
                                                    }
                                                    map2.put("AD11", strTrim);
                                                    map2.put("AD12", m.a.h());
                                                    map2.put("AD13", m.a.j());
                                                    fileReader = new FileReader("/proc/meminfo");
                                                    bufferedReader = new BufferedReader(fileReader, AHEWidgetNode.AHE_WIDGET_NODE_IS_PRE_RENDERED);
                                                    line2 = bufferedReader.readLine();
                                                    if (line2 != null) {
                                                        z10 = true;
                                                        j10 = Integer.parseInt(line2.split("\\s+")[1]);
                                                    } else {
                                                        z10 = true;
                                                        j10 = 0;
                                                    }
                                                    fileReader.close();
                                                    bufferedReader.close();
                                                    map2.put("AD14", CodeInputView.EMPTY_TEXT + j10);
                                                    StatFs statFs118 = new StatFs(Environment.getDataDirectory().getPath());
                                                    blockCount = ((long) statFs118.getBlockCount()) * ((long) statFs118.getBlockSize());
                                                    map2.put("AD15", CodeInputView.EMPTY_TEXT + blockCount);
                                                    if ("mounted".equals(Environment.getExternalStorageState())) {
                                                        StatFs statFs119 = new StatFs(Environment.getExternalStorageDirectory().getPath());
                                                        blockCount2 = ((long) statFs119.getBlockCount()) * ((long) statFs119.getBlockSize());
                                                    } else {
                                                        blockCount2 = 0;
                                                    }
                                                    map2.put("AD16", CodeInputView.EMPTY_TEXT + blockCount2);
                                                    map2.put("AD18", str7);
                                                    telephonyManager3 = (TelephonyManager) context.getSystemService("phone");
                                                    if (telephonyManager3 != null) {
                                                        strValueOf = String.valueOf(telephonyManager3.getNetworkType());
                                                    } else {
                                                        strValueOf = CodeInputView.EMPTY_TEXT;
                                                    }
                                                    map2.put("AD19", strValueOf);
                                                    strA = m.a.a("gsm.version.baseband", "no message");
                                                    if (strA == null) {
                                                        strA = CodeInputView.EMPTY_TEXT;
                                                    }
                                                    map2.put("AD20", strA);
                                                    i14 = Build.VERSION.SDK_INT;
                                                    if (i14 < 29) {
                                                        serial = CodeInputView.EMPTY_TEXT;
                                                    } else if (i14 >= 28) {
                                                        serial = Build.SERIAL;
                                                    } else if (v(context, "android.permission.READ_PHONE_STATE")) {
                                                        serial = Build.getSerial();
                                                    } else {
                                                        serial = CodeInputView.EMPTY_TEXT;
                                                    }
                                                    if (serial == null) {
                                                        serial = CodeInputView.EMPTY_TEXT;
                                                    }
                                                    map2.put("AD23", serial);
                                                    jSONArray = new JSONArray();
                                                    sensorManager = (SensorManager) context.getSystemService(str39);
                                                    if (sensorManager != null) {
                                                        while (r0.hasNext()) {
                                                            if (sensor != null) {
                                                                JSONObject jSONObject15 = new JSONObject();
                                                                jSONObject15.put(WVPluginManager.KEY_NAME, sensor.getName());
                                                                jSONObject15.put("version", sensor.getVersion());
                                                                jSONObject15.put("vendor", sensor.getVendor());
                                                                jSONArray.put(jSONObject15);
                                                            }
                                                        }
                                                    }
                                                    string3 = jSONArray.toString();
                                                    if (y(string3)) {
                                                        str9 = CodeInputView.EMPTY_TEXT;
                                                    } else {
                                                        byteArrayInputStream = new ByteArrayInputStream(string3.getBytes("utf-8"));
                                                        ByteArrayOutputStream byteArrayOutputStream8 = new ByteArrayOutputStream();
                                                        gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream8);
                                                        bArr = new byte[1024];
                                                        while (true) {
                                                            i11 = byteArrayInputStream.read(bArr, 0, 1024);
                                                            if (i11 != -1) {
                                                                break;
                                                                break;
                                                            }
                                                            gZIPOutputStream.write(bArr, 0, i11);
                                                        }
                                                        gZIPOutputStream.flush();
                                                        gZIPOutputStream.close();
                                                        byte[] byteArray8 = byteArrayOutputStream8.toByteArray();
                                                        byteArrayOutputStream8.flush();
                                                        byteArrayOutputStream8.close();
                                                        byteArrayInputStream.close();
                                                        str9 = new String(Base64.encode(byteArray8, 2));
                                                    }
                                                    map2.put("AD24", str9);
                                                    telephonyManager2 = (TelephonyManager) context.getSystemService("phone");
                                                    if (telephonyManager2 != null) {
                                                        networkOperatorName = telephonyManager2.getNetworkOperatorName();
                                                    } else {
                                                        networkOperatorName = null;
                                                    }
                                                    if (networkOperatorName != null) {
                                                        networkOperatorName = CodeInputView.EMPTY_TEXT;
                                                    } else {
                                                        networkOperatorName = CodeInputView.EMPTY_TEXT;
                                                    }
                                                    map2.put("AD26", networkOperatorName);
                                                    sb6 = new StringBuilder();
                                                    strArr = new String[]{"/dev/qemu_pipe", "/dev/socket/qemud", "/system/lib/libc_malloc_debug_qemu.so", "/sys/qemu_trace", "/system/bin/qemu-props", "/dev/socket/genyd", "/dev/socket/baseband_genyd"};
                                                    sb6.append("00");
                                                    sb6.append(r6);
                                                    i13 = 0;
                                                    while (i13 < 7) {
                                                        if (new File(strArr[i13]).exists()) {
                                                            str11 = str25;
                                                            sb6.append(str11);
                                                            str10 = str24;
                                                        } else {
                                                            str10 = str24;
                                                            str11 = str25;
                                                            sb6.append(str10);
                                                        }
                                                        i13++;
                                                        str25 = str11;
                                                        str24 = str10;
                                                    }
                                                    str10 = str24;
                                                    str11 = str25;
                                                    string4 = sb6.toString();
                                                    map2.put("AD27", string4);
                                                    sb2 = new StringBuilder("00:");
                                                    linkedHashMapD = i.d("/system/build.prop", "ro.product.name=sdk", "/proc/tty/drivers", "goldfish");
                                                    linkedHashMapD.put(r13, "goldfish");
                                                    while (r10.hasNext()) {
                                                        lineNumberReader2 = new LineNumberReader(new InputStreamReader(new FileInputStream(str26)));
                                                        while (true) {
                                                            line = lineNumberReader2.readLine();
                                                            if (line != null) {
                                                                c12 = '0';
                                                                break;
                                                            }
                                                            if (line.toLowerCase().contains((CharSequence) linkedHashMapD.get(str26))) {
                                                                c12 = '1';
                                                                break;
                                                            }
                                                        }
                                                        sb2.append(c12);
                                                        lineNumberReader2.close();
                                                    }
                                                    map2.put("AD28", sb2.toString());
                                                    sb3 = new StringBuilder("00:");
                                                    linkedHashMapD2 = i.d("ro.hardware", "goldfish", "ro.kernel.qemu", str11);
                                                    linkedHashMapD2.put("ro.product.device", "generic");
                                                    linkedHashMapD2.put("ro.product.model", "sdk");
                                                    linkedHashMapD2.put("ro.product.brand", "generic");
                                                    linkedHashMapD2.put("ro.product.name", "sdk");
                                                    linkedHashMapD2.put("ro.build.fingerprint", "test-keys");
                                                    linkedHashMapD2.put("ro.product.manufacturer", "unknow");
                                                    while (r7.hasNext()) {
                                                        String str218 = (String) linkedHashMapD2.get(str27);
                                                        strA2 = m.a.a(str27, CodeInputView.EMPTY_TEXT);
                                                        if (strA2 == null) {
                                                            c11 = '0';
                                                        } else {
                                                            c11 = '0';
                                                        }
                                                        sb3.append(c11);
                                                    }
                                                    map2.put("AD29", sb3.toString());
                                                    sb4 = new StringBuilder("00:");
                                                    Class.forName(new String[]{"dalvik.system.Taint"}[0]);
                                                    sb4.append(str11);
                                                    map2.put("AD30", sb4.toString());
                                                    sb5 = new StringBuilder("00:");
                                                    linkedHashMapD3 = i.d("BRAND", "generic", "BOARD", AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN);
                                                    linkedHashMapD3.put("DEVICE", "generic");
                                                    linkedHashMapD3.put("HARDWARE", "goldfish");
                                                    linkedHashMapD3.put("PRODUCT", "sdk");
                                                    linkedHashMapD3.put("MODEL", "sdk");
                                                    while (r7.hasNext()) {
                                                        str15 = (String) Build.class.getField(str29).get(null);
                                                        String str313 = (String) linkedHashMapD3.get(str29);
                                                        if (str15 != null) {
                                                            lowerCase = str15.toLowerCase();
                                                        } else {
                                                            lowerCase = null;
                                                        }
                                                        if (lowerCase == null) {
                                                            c10 = '0';
                                                        } else {
                                                            c10 = '0';
                                                        }
                                                        sb5.append(c10);
                                                    }
                                                    map2.put("AD31", sb5.toString());
                                                    map2.put("AD32", String.valueOf(m.a.p()));
                                                    str12 = SystemClock.elapsedRealtime() + CodeInputView.EMPTY_TEXT;
                                                    map2.put("AD33", str12);
                                                    keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
                                                    if (keyguardManager == null) {
                                                        map3 = map2;
                                                        str13 = "0:0";
                                                    } else {
                                                        map3 = map2;
                                                        str13 = "0:0";
                                                    }
                                                    HashMap map16 = map3;
                                                    map16.put("AD34", str13);
                                                    intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                                                    if (intentRegisterReceiver == null) {
                                                        string5 = CodeInputView.EMPTY_TEXT;
                                                    } else {
                                                        int intExtra14 = intentRegisterReceiver.getIntExtra("level", -1);
                                                        intExtra = intentRegisterReceiver.getIntExtra(AHEScrollableLayout.MSG_PROPERTY_status, -1);
                                                        if (intExtra != 2) {
                                                            z10 = false;
                                                        }
                                                        ?? sb110 = new StringBuilder();
                                                        if (z10) {
                                                            str11 = str10;
                                                        }
                                                        sb110.append(str11);
                                                        sb110.append(r6);
                                                        sb110.append(intExtra14);
                                                        string5 = sb110.toString();
                                                    }
                                                    map16.put("AD35", string5);
                                                    map16.put("AD36", m.a.k(context));
                                                    displayName = TimeZone.getDefault().getDisplayName(false, 0);
                                                    if (displayName == null) {
                                                        displayName = CodeInputView.EMPTY_TEXT;
                                                    }
                                                    map16.put("AD37", displayName);
                                                    string6 = Locale.getDefault().toString();
                                                    if (string6 != null) {
                                                        str23 = string6;
                                                    }
                                                    map16.put("AD38", str23);
                                                    i12 = 0;
                                                    i12 = Settings.System.getInt(context.getContentResolver(), "airplane_mode_on", 0);
                                                    if (i12 == 1) {
                                                        str14 = "1";
                                                    } else {
                                                        str14 = SplashScreen.track.spmD;
                                                    }
                                                    map16.put("AD39", str14);
                                                    map16.put("AD40", m.a.q(context));
                                                    StatFs statFs1110 = new StatFs(Environment.getDataDirectory().getPath());
                                                    availableBlocks = ((long) statFs1110.getAvailableBlocks()) * ((long) statFs1110.getBlockSize());
                                                    map16.put("AD41", androidx.credentials.e.b(availableBlocks, CodeInputView.EMPTY_TEXT));
                                                    map16.put("AD42", m.a.c());
                                                    map16.put("AD100", m.a.f());
                                                    map16.put("AD102", nativeProp);
                                                    map16.put("AD104", nativeProp11);
                                                    map16.put("AD107", e(context));
                                                    map16.put("AD108", nativeProp12);
                                                    map16.put("AD111", nativeProp13);
                                                    map16.put("AL3", m.a.r(context));
                                                    return map16;
                                                }
                                                r13 = "/proc/cpuinfo";
                                            } catch (Throwable unused17) {
                                            }
                                        } catch (Throwable th37) {
                                            th = th37;
                                            r14 = "/proc/cpuinfo";
                                        }
                                        if ("mounted".equals(Environment.getExternalStorageState())) {
                                            StatFs statFs1111 = new StatFs(Environment.getExternalStorageDirectory().getPath());
                                            blockCount2 = ((long) statFs1111.getBlockCount()) * ((long) statFs1111.getBlockSize());
                                        } else {
                                            blockCount2 = 0;
                                        }
                                    } catch (Throwable th38) {
                                        o.b.e("SEC_SDK-tool", th38);
                                    }
                                    fileReader.close();
                                } catch (Throwable unused18) {
                                }
                                line2 = bufferedReader.readLine();
                                if (line2 != null) {
                                    z10 = true;
                                    j10 = Integer.parseInt(line2.split("\\s+")[1]);
                                } else {
                                    z10 = true;
                                    j10 = 0;
                                }
                            } catch (Throwable th39) {
                                th = th39;
                                z10 = true;
                            }
                            bufferedReader = new BufferedReader(fileReader, AHEWidgetNode.AHE_WIDGET_NODE_IS_PRE_RENDERED);
                        } catch (Throwable th40) {
                            th = th40;
                            z10 = true;
                            bufferedReader = null;
                            o.b.e("SEC_SDK-tool", th);
                            if (fileReader != null) {
                                fileReader.close();
                            }
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            j10 = 0;
                            map2.put("AD14", CodeInputView.EMPTY_TEXT + j10);
                            StatFs statFs1112 = new StatFs(Environment.getDataDirectory().getPath());
                            blockCount = ((long) statFs1112.getBlockCount()) * ((long) statFs1112.getBlockSize());
                            map2.put("AD15", CodeInputView.EMPTY_TEXT + blockCount);
                            if ("mounted".equals(Environment.getExternalStorageState())) {
                                StatFs statFs1113 = new StatFs(Environment.getExternalStorageDirectory().getPath());
                                blockCount2 = ((long) statFs1113.getBlockCount()) * ((long) statFs1113.getBlockSize());
                            } else {
                                blockCount2 = 0;
                            }
                            map2.put("AD16", CodeInputView.EMPTY_TEXT + blockCount2);
                            map2.put("AD18", str7);
                            telephonyManager3 = (TelephonyManager) context.getSystemService("phone");
                            if (telephonyManager3 != null) {
                                strValueOf = String.valueOf(telephonyManager3.getNetworkType());
                            } else {
                                strValueOf = CodeInputView.EMPTY_TEXT;
                            }
                            map2.put("AD19", strValueOf);
                            strA = m.a.a("gsm.version.baseband", "no message");
                            if (strA == null) {
                                strA = CodeInputView.EMPTY_TEXT;
                            }
                            map2.put("AD20", strA);
                            i14 = Build.VERSION.SDK_INT;
                            if (i14 < 29) {
                                serial = CodeInputView.EMPTY_TEXT;
                            } else if (i14 >= 28) {
                                serial = Build.SERIAL;
                            } else if (v(context, "android.permission.READ_PHONE_STATE")) {
                                serial = Build.getSerial();
                            } else {
                                serial = CodeInputView.EMPTY_TEXT;
                            }
                            if (serial == null) {
                                serial = CodeInputView.EMPTY_TEXT;
                            }
                            map2.put("AD23", serial);
                            jSONArray = new JSONArray();
                            sensorManager = (SensorManager) context.getSystemService(str39);
                            if (sensorManager != null) {
                                while (r0.hasNext()) {
                                    if (sensor != null) {
                                        JSONObject jSONObject16 = new JSONObject();
                                        jSONObject16.put(WVPluginManager.KEY_NAME, sensor.getName());
                                        jSONObject16.put("version", sensor.getVersion());
                                        jSONObject16.put("vendor", sensor.getVendor());
                                        jSONArray.put(jSONObject16);
                                    }
                                }
                            }
                            string3 = jSONArray.toString();
                            if (y(string3)) {
                                str9 = CodeInputView.EMPTY_TEXT;
                            } else {
                                byteArrayInputStream = new ByteArrayInputStream(string3.getBytes("utf-8"));
                                ByteArrayOutputStream byteArrayOutputStream9 = new ByteArrayOutputStream();
                                gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream9);
                                bArr = new byte[1024];
                                while (true) {
                                    i11 = byteArrayInputStream.read(bArr, 0, 1024);
                                    if (i11 != -1) {
                                        break;
                                        break;
                                    }
                                    gZIPOutputStream.write(bArr, 0, i11);
                                }
                                gZIPOutputStream.flush();
                                gZIPOutputStream.close();
                                byte[] byteArray9 = byteArrayOutputStream9.toByteArray();
                                byteArrayOutputStream9.flush();
                                byteArrayOutputStream9.close();
                                byteArrayInputStream.close();
                                str9 = new String(Base64.encode(byteArray9, 2));
                            }
                            map2.put("AD24", str9);
                            telephonyManager2 = (TelephonyManager) context.getSystemService("phone");
                            if (telephonyManager2 != null) {
                                networkOperatorName = telephonyManager2.getNetworkOperatorName();
                            } else {
                                networkOperatorName = null;
                            }
                            if (networkOperatorName != null) {
                                networkOperatorName = CodeInputView.EMPTY_TEXT;
                            } else {
                                networkOperatorName = CodeInputView.EMPTY_TEXT;
                            }
                            map2.put("AD26", networkOperatorName);
                            sb6 = new StringBuilder();
                            strArr = new String[]{"/dev/qemu_pipe", "/dev/socket/qemud", "/system/lib/libc_malloc_debug_qemu.so", "/sys/qemu_trace", "/system/bin/qemu-props", "/dev/socket/genyd", "/dev/socket/baseband_genyd"};
                            sb6.append("00");
                            sb6.append(r6);
                            i13 = 0;
                            while (i13 < 7) {
                                if (new File(strArr[i13]).exists()) {
                                    str11 = str25;
                                    sb6.append(str11);
                                    str10 = str24;
                                } else {
                                    str10 = str24;
                                    str11 = str25;
                                    sb6.append(str10);
                                }
                                i13++;
                                str25 = str11;
                                str24 = str10;
                            }
                            str10 = str24;
                            str11 = str25;
                            string4 = sb6.toString();
                            map2.put("AD27", string4);
                            sb2 = new StringBuilder("00:");
                            linkedHashMapD = i.d("/system/build.prop", "ro.product.name=sdk", "/proc/tty/drivers", "goldfish");
                            linkedHashMapD.put(r13, "goldfish");
                            while (r10.hasNext()) {
                                lineNumberReader2 = new LineNumberReader(new InputStreamReader(new FileInputStream(str26)));
                                while (true) {
                                    line = lineNumberReader2.readLine();
                                    if (line != null) {
                                        c12 = '0';
                                        break;
                                    }
                                    if (line.toLowerCase().contains((CharSequence) linkedHashMapD.get(str26))) {
                                        c12 = '1';
                                        break;
                                    }
                                }
                                sb2.append(c12);
                                lineNumberReader2.close();
                            }
                            map2.put("AD28", sb2.toString());
                            sb3 = new StringBuilder("00:");
                            linkedHashMapD2 = i.d("ro.hardware", "goldfish", "ro.kernel.qemu", str11);
                            linkedHashMapD2.put("ro.product.device", "generic");
                            linkedHashMapD2.put("ro.product.model", "sdk");
                            linkedHashMapD2.put("ro.product.brand", "generic");
                            linkedHashMapD2.put("ro.product.name", "sdk");
                            linkedHashMapD2.put("ro.build.fingerprint", "test-keys");
                            linkedHashMapD2.put("ro.product.manufacturer", "unknow");
                            while (r7.hasNext()) {
                                String str219 = (String) linkedHashMapD2.get(str27);
                                strA2 = m.a.a(str27, CodeInputView.EMPTY_TEXT);
                                if (strA2 == null) {
                                    c11 = '0';
                                } else {
                                    c11 = '0';
                                }
                                sb3.append(c11);
                            }
                            map2.put("AD29", sb3.toString());
                            sb4 = new StringBuilder("00:");
                            Class.forName(new String[]{"dalvik.system.Taint"}[0]);
                            sb4.append(str11);
                            map2.put("AD30", sb4.toString());
                            sb5 = new StringBuilder("00:");
                            linkedHashMapD3 = i.d("BRAND", "generic", "BOARD", AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN);
                            linkedHashMapD3.put("DEVICE", "generic");
                            linkedHashMapD3.put("HARDWARE", "goldfish");
                            linkedHashMapD3.put("PRODUCT", "sdk");
                            linkedHashMapD3.put("MODEL", "sdk");
                            while (r7.hasNext()) {
                                str15 = (String) Build.class.getField(str29).get(null);
                                String str314 = (String) linkedHashMapD3.get(str29);
                                if (str15 != null) {
                                    lowerCase = str15.toLowerCase();
                                } else {
                                    lowerCase = null;
                                }
                                if (lowerCase == null) {
                                    c10 = '0';
                                } else {
                                    c10 = '0';
                                }
                                sb5.append(c10);
                            }
                            map2.put("AD31", sb5.toString());
                            map2.put("AD32", String.valueOf(m.a.p()));
                            str12 = SystemClock.elapsedRealtime() + CodeInputView.EMPTY_TEXT;
                            map2.put("AD33", str12);
                            keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
                            if (keyguardManager == null) {
                                map3 = map2;
                                str13 = "0:0";
                            } else {
                                map3 = map2;
                                str13 = "0:0";
                            }
                            HashMap map17 = map3;
                            map17.put("AD34", str13);
                            intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                            if (intentRegisterReceiver == null) {
                                string5 = CodeInputView.EMPTY_TEXT;
                            } else {
                                int intExtra15 = intentRegisterReceiver.getIntExtra("level", -1);
                                intExtra = intentRegisterReceiver.getIntExtra(AHEScrollableLayout.MSG_PROPERTY_status, -1);
                                if (intExtra != 2) {
                                    z10 = false;
                                }
                                ?? sb111 = new StringBuilder();
                                if (z10) {
                                    str11 = str10;
                                }
                                sb111.append(str11);
                                sb111.append(r6);
                                sb111.append(intExtra15);
                                string5 = sb111.toString();
                            }
                            map17.put("AD35", string5);
                            map17.put("AD36", m.a.k(context));
                            displayName = TimeZone.getDefault().getDisplayName(false, 0);
                            if (displayName == null) {
                                displayName = CodeInputView.EMPTY_TEXT;
                            }
                            map17.put("AD37", displayName);
                            string6 = Locale.getDefault().toString();
                            if (string6 != null) {
                                str23 = string6;
                            }
                            map17.put("AD38", str23);
                            i12 = 0;
                            i12 = Settings.System.getInt(context.getContentResolver(), "airplane_mode_on", 0);
                            if (i12 == 1) {
                                str14 = "1";
                            } else {
                                str14 = SplashScreen.track.spmD;
                            }
                            map17.put("AD39", str14);
                            map17.put("AD40", m.a.q(context));
                            StatFs statFs1114 = new StatFs(Environment.getDataDirectory().getPath());
                            availableBlocks = ((long) statFs1114.getAvailableBlocks()) * ((long) statFs1114.getBlockSize());
                            map17.put("AD41", androidx.credentials.e.b(availableBlocks, CodeInputView.EMPTY_TEXT));
                            map17.put("AD42", m.a.c());
                            map17.put("AD100", m.a.f());
                            map17.put("AD102", nativeProp);
                            map17.put("AD104", nativeProp11);
                            map17.put("AD107", e(context));
                            map17.put("AD108", nativeProp12);
                            map17.put("AD111", nativeProp13);
                            map17.put("AL3", m.a.r(context));
                            return map17;
                        }
                        fileReader = new FileReader("/proc/meminfo");
                    } catch (Throwable th41) {
                        th = th41;
                        z10 = true;
                        fileReader = null;
                    }
                    i14 = Build.VERSION.SDK_INT;
                    if (i14 < 29) {
                        serial = CodeInputView.EMPTY_TEXT;
                    } else if (i14 >= 28) {
                        serial = Build.SERIAL;
                    } else if (v(context, "android.permission.READ_PHONE_STATE")) {
                        serial = Build.getSerial();
                    } else {
                        serial = CodeInputView.EMPTY_TEXT;
                    }
                } catch (Throwable th42) {
                    o.b.e("SEC_SDK-tool", th42);
                }
                i12 = Settings.System.getInt(context.getContentResolver(), "airplane_mode_on", 0);
            } catch (Throwable th43) {
                o.b.e("SEC_SDK-tool", th43);
            }
            str12 = SystemClock.elapsedRealtime() + CodeInputView.EMPTY_TEXT;
        } catch (Throwable th44) {
            o.b.e("SEC_SDK-tool", th44);
            str12 = CodeInputView.EMPTY_TEXT;
        }
        string = CodeInputView.EMPTY_TEXT;
        if (string2 == null) {
            string2 = CodeInputView.EMPTY_TEXT;
        }
        nativeProp = JNIBridge.getNativeProp(context, "AD102", (String) null);
        str3 = string;
        String nativeProp14 = JNIBridge.getNativeProp(context, "AD104", CodeInputView.EMPTY_TEXT);
        String nativeProp15 = JNIBridge.getNativeProp(context, "AD108", (String) null);
        if (APSecuritySdk.getMediaId) {
            i10 = 145;
        } else {
            i10 = 129;
        }
        str4 = string2;
        String nativeProp16 = JNIBridge.getNativeProp(context, "dynData", String.valueOf(i10));
        if (bVar != null) {
            if (y(strD)) {
                str17 = bVar.f14481a;
                if (str17 == null) {
                    str17 = CodeInputView.EMPTY_TEXT;
                }
            } else {
                str17 = strD;
            }
            if (y(strG)) {
                str18 = str17;
                str21 = bVar.f14482b;
                if (str21 == null) {
                    strG = CodeInputView.EMPTY_TEXT;
                } else {
                    strG = str21;
                }
            } else {
                str18 = str17;
            }
            if (y(strI)) {
                str20 = bVar.f14483c;
                if (str20 == null) {
                    strI = CodeInputView.EMPTY_TEXT;
                } else {
                    strI = str20;
                }
            }
            if (y(str3)) {
                str19 = bVar.f14484d;
                if (str19 == null) {
                    str19 = CodeInputView.EMPTY_TEXT;
                }
            } else {
                str19 = str3;
            }
            if (y(str4)) {
                str8 = bVar.f14485e;
                if (str8 == null) {
                    str8 = CodeInputView.EMPTY_TEXT;
                }
            } else {
                str8 = str4;
            }
            str5 = str18;
            str6 = strG;
            str7 = str19;
        } else {
            str5 = strD;
            str6 = strG;
            str7 = str3;
            nativeProp = nativeProp;
            strI = strI;
            str8 = str4;
        }
        map2 = map;
        map2.put("AD1", str5);
        map2.put("AD2", str6);
        r6 = -1;
        String str315 = str22;
        if (strB == null) {
            strB = CodeInputView.EMPTY_TEXT;
        }
        map2.put("AD3", strB);
        map2.put("AD5", m.a.m(context));
        map2.put("AD6", m.a.o(context));
        map2.put("AD7", m.a.l(context));
        map2.put("AD8", strI);
        if (v(context, "android.permission.READ_PHONE_STATE")) {
            simSerialNumber = CodeInputView.EMPTY_TEXT;
        } else {
            telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null) {
                simSerialNumber = telephonyManager.getSimSerialNumber();
                if (y(simSerialNumber)) {
                    simSerialNumber = CodeInputView.EMPTY_TEXT;
                }
            } else {
                simSerialNumber = CodeInputView.EMPTY_TEXT;
            }
        }
        map2.put("AD9", simSerialNumber);
        map2.put("AD10", str8);
        strTrim = "0000000000000000";
        if (strTrim == null) {
            strTrim = CodeInputView.EMPTY_TEXT;
        }
        map2.put("AD11", strTrim);
        map2.put("AD12", m.a.h());
        map2.put("AD13", m.a.j());
        map2.put("AD14", CodeInputView.EMPTY_TEXT + j10);
        map2.put("AD15", CodeInputView.EMPTY_TEXT + blockCount);
        map2.put("AD16", CodeInputView.EMPTY_TEXT + blockCount2);
        map2.put("AD18", str7);
        map2.put("AD19", strValueOf);
        if (strA == null) {
            strA = CodeInputView.EMPTY_TEXT;
        }
        map2.put("AD20", strA);
        if (serial == null) {
            serial = CodeInputView.EMPTY_TEXT;
        }
        map2.put("AD23", serial);
        jSONArray = new JSONArray();
        string3 = jSONArray.toString();
        if (y(string3)) {
            str9 = CodeInputView.EMPTY_TEXT;
        } else {
            byteArrayInputStream = new ByteArrayInputStream(string3.getBytes("utf-8"));
            ByteArrayOutputStream byteArrayOutputStream10 = new ByteArrayOutputStream();
            gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream10);
            bArr = new byte[1024];
            while (true) {
                i11 = byteArrayInputStream.read(bArr, 0, 1024);
                if (i11 != -1) {
                    break;
                    break;
                }
                gZIPOutputStream.write(bArr, 0, i11);
            }
            gZIPOutputStream.flush();
            gZIPOutputStream.close();
            byte[] byteArray10 = byteArrayOutputStream10.toByteArray();
            byteArrayOutputStream10.flush();
            byteArrayOutputStream10.close();
            byteArrayInputStream.close();
            str9 = new String(Base64.encode(byteArray10, 2));
        }
        map2.put("AD24", str9);
        if (networkOperatorName != null) {
            networkOperatorName = CodeInputView.EMPTY_TEXT;
        } else {
            networkOperatorName = CodeInputView.EMPTY_TEXT;
        }
        map2.put("AD26", networkOperatorName);
        map2.put("AD27", string4);
        sb2 = new StringBuilder("00:");
        linkedHashMapD = i.d("/system/build.prop", "ro.product.name=sdk", "/proc/tty/drivers", "goldfish");
        linkedHashMapD.put(r13, "goldfish");
        while (r10.hasNext()) {
            lineNumberReader2 = new LineNumberReader(new InputStreamReader(new FileInputStream(str26)));
            while (true) {
                line = lineNumberReader2.readLine();
                if (line != null) {
                    c12 = '0';
                    break;
                }
                if (line.toLowerCase().contains((CharSequence) linkedHashMapD.get(str26))) {
                    c12 = '1';
                    break;
                }
            }
            sb2.append(c12);
            lineNumberReader2.close();
        }
        map2.put("AD28", sb2.toString());
        sb3 = new StringBuilder("00:");
        linkedHashMapD2 = i.d("ro.hardware", "goldfish", "ro.kernel.qemu", str11);
        linkedHashMapD2.put("ro.product.device", "generic");
        linkedHashMapD2.put("ro.product.model", "sdk");
        linkedHashMapD2.put("ro.product.brand", "generic");
        linkedHashMapD2.put("ro.product.name", "sdk");
        linkedHashMapD2.put("ro.build.fingerprint", "test-keys");
        linkedHashMapD2.put("ro.product.manufacturer", "unknow");
        while (r7.hasNext()) {
            String str2110 = (String) linkedHashMapD2.get(str27);
            strA2 = m.a.a(str27, CodeInputView.EMPTY_TEXT);
            if (strA2 == null) {
                c11 = '0';
            } else {
                c11 = '0';
            }
            sb3.append(c11);
        }
        map2.put("AD29", sb3.toString());
        sb4 = new StringBuilder("00:");
        map2.put("AD30", sb4.toString());
        sb5 = new StringBuilder("00:");
        linkedHashMapD3 = i.d("BRAND", "generic", "BOARD", AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN);
        linkedHashMapD3.put("DEVICE", "generic");
        linkedHashMapD3.put("HARDWARE", "goldfish");
        linkedHashMapD3.put("PRODUCT", "sdk");
        linkedHashMapD3.put("MODEL", "sdk");
        while (r7.hasNext()) {
            str15 = (String) Build.class.getField(str29).get(null);
            String str316 = (String) linkedHashMapD3.get(str29);
            if (str15 != null) {
                lowerCase = str15.toLowerCase();
            } else {
                lowerCase = null;
            }
            if (lowerCase == null) {
                c10 = '0';
            } else {
                c10 = '0';
            }
            sb5.append(c10);
        }
        map2.put("AD31", sb5.toString());
        map2.put("AD32", String.valueOf(m.a.p()));
        map2.put("AD33", str12);
        HashMap map18 = map3;
        map18.put("AD34", str13);
        map18.put("AD35", string5);
        map18.put("AD36", m.a.k(context));
        if (displayName == null) {
            displayName = CodeInputView.EMPTY_TEXT;
        }
        map18.put("AD37", displayName);
        if (string6 != null) {
            str23 = string6;
        }
        map18.put("AD38", str23);
        i12 = 0;
        if (i12 == 1) {
            str14 = "1";
        } else {
            str14 = SplashScreen.track.spmD;
        }
        map18.put("AD39", str14);
        map18.put("AD40", m.a.q(context));
        map18.put("AD41", androidx.credentials.e.b(availableBlocks, CodeInputView.EMPTY_TEXT));
        map18.put("AD42", m.a.c());
        map18.put("AD100", m.a.f());
        map18.put("AD102", nativeProp);
        map18.put("AD104", nativeProp14);
        map18.put("AD107", e(context));
        map18.put("AD108", nativeProp15);
        map18.put("AD111", nativeProp16);
        map18.put("AL3", m.a.r(context));
        return map18;
    }

    public static JSONArray u(List<Map<String, String>> list) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        if (list != null && list.size() > 0) {
            for (int size = list.size() - 1; size >= 0; size--) {
                Map<String, String> map = list.get(size);
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
                jSONArray.put(jSONObject);
            }
        }
        return jSONArray;
    }

    public static boolean v(Context context, String str) {
        return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
    }

    public static byte[] w(PBEKeySpec pBEKeySpec, byte[] bArr, byte[] bArr2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException, ShortBufferException {
        SecretKeySpec secretKeySpec = new SecretKeySpec(SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(pBEKeySpec).getEncoded(), "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(1, secretKeySpec, new IvParameterSpec(bArr2));
        byte[] salt = pBEKeySpec.getSalt();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(cipher.getOutputSize(bArr.length) + salt.length);
        byteBufferAllocate.put(salt);
        cipher.doFinal(ByteBuffer.wrap(bArr), byteBufferAllocate);
        return byteBufferAllocate.array();
    }

    public static String x(Context context) {
        try {
            return (String) UTDevice.class.getMethod("getUtdid", Context.class).invoke(null, context);
        } catch (Exception e10) {
            o.b.d("SEC_SDK-apdid", "utdid error.", e10);
            return CodeInputView.EMPTY_TEXT;
        }
    }

    public static boolean y(String str) {
        if (str != null) {
            try {
                int length = str.length();
                if (length != 0) {
                    for (int i10 = 0; i10 < length; i10++) {
                        if (!Character.isWhitespace(str.charAt(i10))) {
                            return false;
                        }
                    }
                }
            } catch (Throwable th2) {
                o.b.e("SEC_SDK-tool", th2);
            }
        }
        return true;
    }

    public static boolean z(Context context) {
        NetworkInfo[] allNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getAllNetworkInfo();
        if (allNetworkInfo == null) {
            return false;
        }
        for (NetworkInfo networkInfo : allNetworkInfo) {
            if (networkInfo != null && networkInfo.isAvailable() && networkInfo.isConnectedOrConnecting()) {
                return true;
            }
        }
        return false;
    }
}
