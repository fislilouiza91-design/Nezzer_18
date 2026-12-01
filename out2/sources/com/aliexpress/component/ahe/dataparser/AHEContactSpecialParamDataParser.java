package com.aliexpress.component.ahe.dataparser;

import android.text.TextUtils;
import com.ahe.android.annotation.DataParser;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.collections.r;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@DataParser(id = AHEContactSpecialParamDataParser.AHE_PARSER_CONTACTSPECIALPARAM)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/aliexpress/component/ahe/dataparser/AHEContactSpecialParamDataParser;", "Lcom/ahe/android/hybridengine/expression/parser/AHEAbsDataParser;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "operationList", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "dinamicParams", "evalWithArgs", "([Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)Ljava/lang/Object;", "Companion", "a", "component_ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AHEContactSpecialParamDataParser extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_CONTACTSPECIALPARAM = 5436442524570465713L;

    @Nullable
    public Object evalWithArgs(@Nullable Object[] operationList, @Nullable AHERuntimeContext dinamicParams) {
        String string;
        Object obj;
        Object obj2;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "539327462")) {
            return iSurgeon.surgeon$dispatch("539327462", new Object[]{this, operationList, dinamicParams});
        }
        if (operationList != null && operationList.length >= 1) {
            try {
                JSONArray jSONArray = (JSONArray) operationList[0];
                JSONObject jSONObject = (JSONObject) operationList[1];
                Object obj3 = jSONObject.get("head");
                Object obj4 = jSONObject.get("tail");
                Object obj5 = jSONObject.get("pairChar");
                if (obj5 == null) {
                    obj5 = ":";
                }
                Object obj6 = jSONObject.get("splitChar");
                if (obj6 == null) {
                    obj6 = ",";
                }
                Object obj7 = jSONObject.get("pairCount");
                int i2 = 4;
                if (obj7 != null && (string = obj7.toString()) != null) {
                    i2 = Integer.parseInt(string);
                }
                if (obj3 != null && obj4 != null) {
                    StringBuilder sb = new StringBuilder();
                    for (Object obj8 : jSONArray) {
                        int i3 = i + 1;
                        String string2 = null;
                        if (i < 0) {
                            r.l();
                            throw null;
                        }
                        if (i < i2) {
                            JSONObject jSONObject2 = obj8 instanceof JSONObject ? (JSONObject) obj8 : null;
                            String string3 = (jSONObject2 == null || (obj = jSONObject2.get(obj3)) == null) ? null : obj.toString();
                            JSONObject jSONObject3 = obj8 instanceof JSONObject ? (JSONObject) obj8 : null;
                            if (jSONObject3 != null && (obj2 = jSONObject3.get(obj4)) != null) {
                                string2 = obj2.toString();
                            }
                            if (!TextUtils.isEmpty(string3) && !TextUtils.isEmpty(string2)) {
                                sb.append(string3);
                                sb.append(obj5);
                                sb.append(string2);
                                sb.append(obj6);
                            }
                        }
                        i = i3;
                    }
                    if (sb.length() > 0) {
                        sb.deleteCharAt(sb.length() - 1);
                        return sb.toString();
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return InitSecurityBridge.BLANK_STRING;
    }
}
