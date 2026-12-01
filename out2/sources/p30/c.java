package p30;

import android.text.TextUtils;
import android.util.Pair;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;
import t30.f;
import t30.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final SimpleDateFormat a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);

    /* JADX WARN: Code duplicated, block: B:38:0x0093  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d2 A[PHI: r5
      0x00d2: PHI (r5v1 ??) = (r5v8 ??), (r5v9 ??), (r5v10 ??), (r5v11 ??), (r5v12 ??) binds: [B:78:0x0100, B:80:0x0109, B:67:0x00da, B:69:0x00e3, B:62:0x00cd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v39, types: [java.text.DateFormat, java.text.SimpleDateFormat] */
    public static boolean a(JSONObject jSONObject) {
        byte b;
        JSONObject object;
        ?? r5;
        boolean zD;
        ?? r6;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1877426110")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1877426110", new Object[]{jSONObject})).booleanValue();
        }
        if (jSONObject != null) {
            try {
                for (String str : jSONObject.keySet()) {
                    ?? ValueOf = jSONObject.get(str);
                    if (!TextUtils.isEmpty(str) && ValueOf != 0) {
                        switch (str.hashCode()) {
                            case -2129294769:
                                if (str.equals("startTime")) {
                                    b = 3;
                                } else {
                                    b = -1;
                                }
                                break;
                            case -1607243192:
                                if (str.equals("endTime")) {
                                    b = 4;
                                } else {
                                    b = -1;
                                }
                                break;
                            case -1165461084:
                                if (str.equals("priority")) {
                                    b = 2;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 3151480:
                                if (str.equals("freq")) {
                                    b = 0;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 3575610:
                                if (str.equals("type")) {
                                    b = 5;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 110364486:
                                if (str.equals("times")) {
                                    b = 1;
                                } else {
                                    b = -1;
                                }
                                break;
                            default:
                                b = -1;
                                break;
                        }
                        if (b == 0) {
                            if (ValueOf instanceof JSONObject) {
                                object = (JSONObject) ValueOf;
                            } else if (ValueOf instanceof String) {
                                object = JSON.parseObject((String) ValueOf);
                            }
                            r5 = ValueOf;
                            if (object.containsKey("freqSecs") && object.containsKey("freqMaxCount")) {
                                r5 = ValueOf;
                                zD = true;
                                r6 = ValueOf;
                            } else {
                                r5 = ValueOf;
                                r5 = ValueOf;
                                r5 = ValueOf;
                                r5 = ValueOf;
                                zD = false;
                                r6 = r5;
                            }
                        } else if (b == 1 || b == 2) {
                            if (!(ValueOf instanceof Number)) {
                                if ((ValueOf instanceof String) && TextUtils.isDigitsOnly((String) ValueOf)) {
                                    r5 = ValueOf;
                                    r5 = ValueOf;
                                } else {
                                    r5 = ValueOf;
                                    r5 = ValueOf;
                                    r5 = ValueOf;
                                    r5 = ValueOf;
                                    zD = false;
                                    r6 = r5;
                                }
                            }
                            zD = true;
                            r6 = ValueOf;
                        } else {
                            if (b == 3 || b == 4) {
                                ValueOf = String.valueOf((Object) ValueOf);
                                try {
                                    try {
                                        ?? r7 = a;
                                        synchronized (r7) {
                                            try {
                                                r7.parse(ValueOf).getTime();
                                            } catch (Throwable th) {
                                                throw th;
                                            }
                                        }
                                    } catch (ParseException unused) {
                                        Long.parseLong(ValueOf);
                                    }
                                } catch (NumberFormatException e) {
                                    j.b("ConfigUtil_configValueCheck_error", e);
                                    r5 = ValueOf;
                                    r5 = ValueOf;
                                    r5 = ValueOf;
                                    r5 = ValueOf;
                                    r5 = ValueOf;
                                    zD = false;
                                    r6 = r5;
                                }
                            } else if (b == 5) {
                                if (ValueOf instanceof String) {
                                    zD = z20.a.c().d((String) ValueOf);
                                }
                            }
                            zD = true;
                            r6 = ValueOf;
                        }
                        if (zD) {
                            r6 = ValueOf;
                        } else {
                            r6 = ValueOf;
                            f.f("ConfigUtils.configValueCheck.checkFail.%s.%s.", new Object[]{str, r6});
                        }
                    }
                }
            } catch (Throwable th2) {
                f.h("ConfigUtils.configValueCheck.error.", th2);
            }
            return true;
        }
        return false;
    }

    public static Pair<String, String> b(String str) {
        Pair<String, JSONObject> pairReWriteConfigForABTest;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1404849714")) {
            return (Pair) iSurgeon.surgeon$dispatch("1404849714", new Object[]{str});
        }
        try {
            if (x20.a.f().a() != null && (pairReWriteConfigForABTest = x20.a.f().a().reWriteConfigForABTest(str)) != null && a((JSONObject) pairReWriteConfigForABTest.second)) {
                return new Pair<>((String) pairReWriteConfigForABTest.first, JSON.toJSONString(pairReWriteConfigForABTest.second));
            }
            return null;
        } catch (Throwable th) {
            f.h("ConfigUtils.reWriteConfigForABTest.error.", th);
            return null;
        }
    }
}
