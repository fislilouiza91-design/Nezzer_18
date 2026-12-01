package if0;

import android.util.Pair;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.trade.expr.Expression;
import com.taobao.android.trade.expr.ExpressionExt;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.lang.reflect.Array;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashSet f55931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f55932b = Pattern.compile("\\$\\{[a-zA-Z()\\. _\\-\\[\\]0-9]*(?!\\$\\{[a-zA-Z()\\. \\_\\-\\[\\]0-9]*\\})[a-zA-Z()\\. \\_\\-\\[\\]0-9]*\\}");

    /* JADX INFO: renamed from: if0.a$a, reason: collision with other inner class name */
    public static class C0631a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f55933a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f55934b;
    }

    static {
        HashSet hashSet = new HashSet();
        f55931a = hashSet;
        hashSet.add("empty");
        hashSet.add("not");
        hashSet.add("deleteifnull");
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00a8 A[RETURN] */
    public static int a(JSONObject jSONObject, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1599882671")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1599882671", new Object[]{jSONObject, obj})).intValue();
        }
        if (obj instanceof String) {
            Object objEvaluate = ExpressionExt.evaluate(jSONObject, "${" + obj + "}");
            if (!(objEvaluate instanceof String)) {
                return a(jSONObject, objEvaluate);
            }
            String strTrim = ((String) objEvaluate).trim();
            if (!MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(strTrim) && ("false".equalsIgnoreCase(strTrim) || strTrim.length() <= 0)) {
                return 1;
            }
            return 0;
        }
        if (obj != null) {
            if (!(obj instanceof Number)) {
                if (obj instanceof Boolean) {
                    return !((Boolean) obj).booleanValue() ? 1 : 0;
                }
                if (obj instanceof List) {
                    return ((List) obj).isEmpty() ? 1 : 0;
                }
                if (obj.getClass().isArray()) {
                    try {
                        if (Array.getLength(obj) > 0) {
                        }
                    } catch (Exception unused) {
                    }
                } else if (obj instanceof Map) {
                    return ((Map) obj).isEmpty() ? 1 : 0;
                }
                return 0;
            }
            if (((Number) obj).intValue() != 0) {
                return 0;
            }
        }
        return 1;
    }

    public static int b(JSONObject jSONObject, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1915872885")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1915872885", new Object[]{jSONObject, obj})).intValue();
        }
        if (!(obj instanceof String)) {
            if (obj instanceof Number) {
                if (((Number) obj).intValue() != 0) {
                    return 0;
                }
            } else if (obj instanceof Boolean) {
                return !((Boolean) obj).booleanValue() ? 1 : 0;
            }
            return 1;
        }
        String str = "${" + obj + "}";
        Object objEvaluate = ExpressionExt.evaluate(jSONObject, str);
        if (!(objEvaluate instanceof String)) {
            return b(jSONObject, objEvaluate);
        }
        String str2 = (String) objEvaluate;
        if (!MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(str2)) {
            if (!"false".equalsIgnoreCase(str2)) {
                try {
                    if (Integer.parseInt(str2) == 0) {
                    }
                } catch (Exception unused) {
                    return str.length() > 0 ? 0 : 1;
                }
            }
            return 1;
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:36:0x0102  */
    /* JADX WARN: Code duplicated, block: B:38:0x010b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0115  */
    /* JADX WARN: Code duplicated, block: B:41:0x0121  */
    /* JADX WARN: Code duplicated, block: B:43:0x0141  */
    /* JADX WARN: Code duplicated, block: B:44:0x0143  */
    /* JADX WARN: Code duplicated, block: B:46:0x0147  */
    /* JADX WARN: Code duplicated, block: B:50:0x0151  */
    /* JADX WARN: Code duplicated, block: B:55:0x015c  */
    /* JADX WARN: Code duplicated, block: B:56:0x015f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0150 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x0121, please report this as an issue */
    public static Object c(JSONObject jSONObject, String str) {
        char c12;
        boolean zContains;
        Pair pair;
        Object value;
        String string;
        String str2;
        Object obj;
        ISurgeon iSurgeon;
        C0631a c0631a;
        ISurgeon iSurgeon2;
        boolean z12;
        C0631a c0631a2;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1332036163")) {
            return iSurgeon3.surgeon$dispatch("1332036163", new Object[]{jSONObject, str});
        }
        if (jSONObject == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder(str);
        Pattern pattern = f55932b;
        for (Matcher matcher = pattern.matcher(sb2); matcher.find(); matcher = pattern.matcher(sb2)) {
            int iStart = matcher.start();
            int iEnd = matcher.end();
            int length = sb2.length();
            String strGroup = matcher.group();
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-486149144")) {
                pair = (Pair) iSurgeon4.surgeon$dispatch("-486149144", new Object[]{strGroup});
            } else {
                String strTrim = strGroup.substring(strGroup.indexOf("{") + 1, strGroup.length() - 1).trim();
                String[] strArrSplit = strTrim.split(" ");
                if (strArrSplit.length <= 0) {
                    pair = null;
                } else {
                    String str3 = strArrSplit[0];
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "510712782")) {
                        c12 = 2;
                        zContains = ((Boolean) iSurgeon5.surgeon$dispatch("510712782", new Object[]{str3})).booleanValue();
                    } else {
                        c12 = 2;
                        zContains = f55931a.contains(str3.toLowerCase());
                    }
                    pair = zContains ? new Pair(str3, strTrim.substring(str3.length())) : null;
                }
                if (pair != null) {
                    str2 = (String) pair.first;
                    obj = pair.second;
                    iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-192671978")) {
                        Object[] objArr = new Object[3];
                        objArr[0] = str2;
                        objArr[1] = obj;
                        objArr[c12] = jSONObject;
                        c0631a2 = (C0631a) iSurgeon.surgeon$dispatch("-192671978", objArr);
                    } else {
                        c0631a = new C0631a();
                        if ("empty".equalsIgnoreCase(str2)) {
                            c0631a.f55934b = Integer.valueOf(a(jSONObject, obj));
                        } else if ("not".equalsIgnoreCase(str2)) {
                            c0631a.f55934b = Integer.valueOf(b(jSONObject, obj));
                        } else if ("deleteIfNull".equalsIgnoreCase(str2)) {
                            iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "-2015865899")) {
                                Object[] objArr2 = new Object[3];
                                objArr2[0] = jSONObject;
                                objArr2[1] = obj;
                                objArr2[c12] = c0631a;
                                iSurgeon2.surgeon$dispatch("-2015865899", objArr2);
                            } else {
                                c0631a.f55934b = ExpressionExt.evaluate(jSONObject, "${" + obj + "}");
                                if (a(jSONObject, obj) > 0) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                c0631a.f55933a = z12;
                            }
                        } else {
                            c0631a.f55934b = obj;
                        }
                        c0631a2 = c0631a;
                    }
                    value = c0631a2.f55934b;
                    if (c0631a2.f55933a) {
                        return value;
                    }
                } else {
                    value = Expression.getValue(jSONObject, strGroup);
                }
                if (iStart != 0 && iEnd == length) {
                    return value;
                }
                if (value == null) {
                    string = "";
                } else {
                    string = value.toString();
                }
                sb2.replace(iStart, iEnd, string);
            }
            c12 = 2;
            if (pair != null) {
                str2 = (String) pair.first;
                obj = pair.second;
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-192671978")) {
                    Object[] objArr3 = new Object[3];
                    objArr3[0] = str2;
                    objArr3[1] = obj;
                    objArr3[c12] = jSONObject;
                    c0631a2 = (C0631a) iSurgeon.surgeon$dispatch("-192671978", objArr3);
                } else {
                    c0631a = new C0631a();
                    if ("empty".equalsIgnoreCase(str2)) {
                        c0631a.f55934b = Integer.valueOf(a(jSONObject, obj));
                    } else if ("not".equalsIgnoreCase(str2)) {
                        c0631a.f55934b = Integer.valueOf(b(jSONObject, obj));
                    } else if ("deleteIfNull".equalsIgnoreCase(str2)) {
                        iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-2015865899")) {
                            Object[] objArr4 = new Object[3];
                            objArr4[0] = jSONObject;
                            objArr4[1] = obj;
                            objArr4[c12] = c0631a;
                            iSurgeon2.surgeon$dispatch("-2015865899", objArr4);
                        } else {
                            c0631a.f55934b = ExpressionExt.evaluate(jSONObject, "${" + obj + "}");
                            if (a(jSONObject, obj) > 0) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            c0631a.f55933a = z12;
                        }
                    } else {
                        c0631a.f55934b = obj;
                    }
                    c0631a2 = c0631a;
                }
                value = c0631a2.f55934b;
                if (c0631a2.f55933a) {
                    return value;
                }
            } else {
                value = Expression.getValue(jSONObject, strGroup);
            }
            if (iStart != 0) {
            }
            if (value == null) {
                string = "";
            } else {
                string = value.toString();
            }
            sb2.replace(iStart, iEnd, string);
        }
        return sb2.toString();
    }
}
