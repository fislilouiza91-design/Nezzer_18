package com.aliexpress.component.ahe.dataparser;

import com.ahe.android.annotation.DataParser;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import kotlin.Metadata;
import kotlin.text.w;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@DataParser(id = AHEDataParseFilterArrayByPath.AHE_DATA_PARSE_FILTER_ARRAY_BY_PATH)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\t\u001a\u0004\u0018\u00010\u00052\u0012\u0010\u0006\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/aliexpress/component/ahe/dataparser/AHEDataParseFilterArrayByPath;", "Lcom/ahe/android/hybridengine/expression/parser/AHEAbsDataParser;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "operationList", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeParam", "evalWithArgs", "([Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)Ljava/lang/Object;", "Companion", "a", "component_ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AHEDataParseFilterArrayByPath extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_DATA_PARSE_FILTER_ARRAY_BY_PATH = 971278377649768926L;

    @Nullable
    public Object evalWithArgs(@Nullable Object[] operationList, @Nullable AHERuntimeContext runtimeParam) {
        int size;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-682288675")) {
            return iSurgeon.surgeon$dispatch("-682288675", new Object[]{this, operationList, runtimeParam});
        }
        if (operationList != null && operationList.length >= 3) {
            try {
                Object obj = operationList[0];
                JSONArray jSONArray = obj instanceof JSONArray ? (JSONArray) obj : null;
                if (jSONArray != null) {
                    Object obj2 = operationList[1];
                    String str = obj2 instanceof String ? (String) obj2 : null;
                    if (str != null && operationList[2] != null) {
                        List<String> listM = w.M(str, new String[]{","}, 0, 6);
                        JSONArray jSONArray2 = new JSONArray();
                        if (!jSONArray.isEmpty() && (size = jSONArray.size()) > 0) {
                            while (true) {
                                int i2 = i + 1;
                                Object obj3 = jSONArray.get(i);
                                if (listM.isEmpty()) {
                                    if (obj3.equals(operationList[2])) {
                                        jSONArray2.add(obj3);
                                    }
                                } else if (obj3 instanceof JSONObject) {
                                    Object obj4 = obj3;
                                    for (String str2 : listM) {
                                        if (obj4 == null) {
                                            break;
                                        }
                                        if (obj4 instanceof JSONObject) {
                                            obj4 = ((JSONObject) obj4).get(str2);
                                        }
                                    }
                                    Object obj5 = operationList[2];
                                    if (obj5 != null && obj5.equals(obj4)) {
                                        jSONArray2.add(obj3);
                                    }
                                }
                                if (i2 >= size) {
                                    break;
                                }
                                i = i2;
                            }
                        }
                        return jSONArray2;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
