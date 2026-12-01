package com.taobao.android.ultron.expr;

import android.util.Pair;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.lang.reflect.Array;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ExpressionExt {
    private static final Set<String> OPS;
    private static Pattern sPattern = Pattern.compile("\\$\\{[a-zA-Z()\\. _\\-\\[\\]0-9]*(?!\\$\\{[a-zA-Z()\\. \\_\\-\\[\\]0-9]*\\})[a-zA-Z()\\. \\_\\-\\[\\]0-9]*\\}");

    public static class OpsResult {
        public boolean interrupt;
        public Object result;

        private OpsResult() {
        }
    }

    static {
        HashSet hashSet = new HashSet();
        OPS = hashSet;
        hashSet.add("empty");
        hashSet.add("not");
        hashSet.add("deleteifnull");
    }

    private static void doDeleteIfNull(Object obj, Object obj2, OpsResult opsResult) {
        opsResult.result = evaluate(obj, "${" + obj2 + "}");
        opsResult.interrupt = doEmpty(obj, obj2) > 0;
    }

    private static int doEmpty(Object obj, Object obj2) {
        if (obj2 instanceof String) {
            Object objEvaluate = evaluate(obj, "${" + obj2 + "}");
            if (!(objEvaluate instanceof String)) {
                return doEmpty(obj, objEvaluate);
            }
            String strTrim = ((String) objEvaluate).trim();
            if (MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(strTrim)) {
                return 0;
            }
            return (!"false".equalsIgnoreCase(strTrim) && strTrim.length() > 0) ? 0 : 1;
        }
        if (obj2 == null) {
            return 1;
        }
        if (obj2 instanceof Number) {
            return ((Number) obj2).intValue() != 0 ? 0 : 1;
        }
        if (obj2 instanceof Boolean) {
            return !((Boolean) obj2).booleanValue() ? 1 : 0;
        }
        if (obj2 instanceof List) {
            return ((List) obj2).isEmpty() ? 1 : 0;
        }
        if (obj2.getClass().isArray()) {
            try {
                return Array.getLength(obj2) > 0 ? 0 : 1;
            } catch (Exception unused) {
                return 0;
            }
        }
        if (obj2 instanceof Map) {
            return ((Map) obj2).isEmpty() ? 1 : 0;
        }
        return 0;
    }

    private static int doNot(Object obj, Object obj2) {
        if (!(obj2 instanceof String)) {
            if (obj2 instanceof Number) {
                return ((Number) obj2).intValue() != 0 ? 0 : 1;
            }
            if (obj2 instanceof Boolean) {
                return !((Boolean) obj2).booleanValue() ? 1 : 0;
            }
            return 0;
        }
        String str = "${" + obj2 + "}";
        Object objEvaluate = evaluate(obj, str);
        if (!(objEvaluate instanceof String)) {
            return doNot(obj, objEvaluate);
        }
        String str2 = (String) objEvaluate;
        if (MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(str2)) {
            return 0;
        }
        if ("false".equalsIgnoreCase(str2)) {
            return 1;
        }
        try {
            return Integer.parseInt(str2) == 0 ? 1 : 0;
        } catch (Exception unused) {
            return str.length() > 0 ? 0 : 1;
        }
    }

    public static Object evaluate(Object obj, String str) {
        Object value;
        if (obj == null || str == null) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder(str);
        for (Matcher matcher = sPattern.matcher(sb2); matcher.find(); matcher = sPattern.matcher(sb2)) {
            int iStart = matcher.start();
            int iEnd = matcher.end();
            int length = sb2.length();
            String strGroup = matcher.group();
            Pair<String, String> extendOperator = getExtendOperator(strGroup);
            if (extendOperator != null) {
                OpsResult opsResultEvaluateOps = evaluateOps((String) extendOperator.first, extendOperator.second, obj);
                value = opsResultEvaluateOps.result;
                if (opsResultEvaluateOps.interrupt) {
                    return value;
                }
            } else {
                value = Expression.getValue(obj, strGroup);
            }
            if (iStart == 0 && iEnd == length) {
                return value;
            }
            sb2.replace(iStart, iEnd, value == null ? "" : value.toString());
        }
        return sb2.toString();
    }

    private static OpsResult evaluateOps(String str, Object obj, Object obj2) {
        OpsResult opsResult = new OpsResult();
        if ("empty".equalsIgnoreCase(str)) {
            opsResult.result = Integer.valueOf(doEmpty(obj2, obj));
            return opsResult;
        }
        if ("not".equalsIgnoreCase(str)) {
            opsResult.result = Integer.valueOf(doNot(obj2, obj));
            return opsResult;
        }
        if ("deleteIfNull".equalsIgnoreCase(str)) {
            doDeleteIfNull(obj2, obj, opsResult);
            return opsResult;
        }
        opsResult.result = obj;
        return opsResult;
    }

    private static Pair<String, String> getExtendOperator(String str) {
        String strTrim = str.substring(str.indexOf("{") + 1, str.length() - 1).trim();
        String[] strArrSplit = strTrim.split(" ");
        if (strArrSplit.length <= 0) {
            return null;
        }
        String str2 = strArrSplit[0];
        if (isOps(str2)) {
            return new Pair<>(str2, strTrim.substring(str2.length()));
        }
        return null;
    }

    private static boolean isOps(String str) {
        return OPS.contains(str.toLowerCase());
    }
}
