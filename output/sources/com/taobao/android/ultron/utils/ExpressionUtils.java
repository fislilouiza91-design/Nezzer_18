package com.taobao.android.ultron.utils;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.expr.Expression;
import com.taobao.android.ultron.expr.ExpressionExt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ExpressionUtils {

    public static class Evaluation {
        public Object mData;
        public Pattern mPattern;

        public Evaluation(Pattern pattern, Object obj) {
            this.mPattern = pattern;
            this.mData = obj;
        }

        public Object evaluate(Object obj, String str) {
            if (this.mPattern == null || obj == null || str == null) {
                return str;
            }
            StringBuilder sb2 = new StringBuilder(str);
            Matcher matcher = this.mPattern.matcher(sb2);
            while (matcher.find()) {
                int iStart = matcher.start();
                int iEnd = matcher.end();
                int length = sb2.length();
                Object value = Expression.getValue(obj, matcher.group());
                if (iStart == 0 && iEnd == length) {
                    return value;
                }
                sb2.replace(iStart, iEnd, value == null ? "" : value.toString());
                matcher = this.mPattern.matcher(sb2);
            }
            return sb2.toString();
        }
    }

    public static Object parseExpressionObj(JSONObject jSONObject, Object obj) {
        return parseExpressionObj(jSONObject, obj, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.alibaba.fastjson.JSONArray] */
    public static Object parseExpressionObj(JSONObject jSONObject, Object obj, Evaluation... evaluationArr) {
        if ((jSONObject != null || evaluationArr != null) && obj != 0) {
            if (obj instanceof String) {
                String str = (String) obj;
                Object objEvaluate = ExpressionExt.evaluate(jSONObject, str);
                if (str.equals(objEvaluate) && evaluationArr != null) {
                    for (Evaluation evaluation : evaluationArr) {
                        if (evaluation != null && evaluation.mPattern != null) {
                            objEvaluate = evaluation.evaluate(evaluation.mData, str);
                            if (!str.equals(objEvaluate)) {
                                return objEvaluate;
                            }
                        }
                    }
                }
                return objEvaluate;
            }
            if (obj instanceof JSONObject) {
                JSONObject jSONObject2 = (JSONObject) obj;
                for (Map.Entry<String, Object> entry : jSONObject2.entrySet()) {
                    entry.setValue(parseExpressionObj(jSONObject, entry.getValue()));
                }
                return jSONObject2;
            }
            if (obj instanceof JSONArray) {
                obj = (JSONArray) obj;
                ArrayList arrayList = new ArrayList();
                Iterator<Object> it = obj.iterator();
                while (it.hasNext()) {
                    Object expressionObj = parseExpressionObj(jSONObject, it.next());
                    if (expressionObj != null) {
                        arrayList.add(expressionObj);
                    }
                }
                obj.clear();
                obj.addAll(arrayList);
            }
        }
        return obj;
    }
}
