package n5;

import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHEDataParserLinearGradient;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // n5.f
    public final Object a(Object obj) {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1151218741")) {
            return iSurgeon.surgeon$dispatch("-1151218741", new Object[]{this, obj});
        }
        if (obj instanceof String) {
            try {
                JSONObject object = JSON.parseObject((String) obj);
                if (object != null && object.containsKey("type") && object.containsKey("colors")) {
                    String string = object.getString("type");
                    String string2 = object.getString("direction");
                    JSONArray jSONArray = object.getJSONArray("colors");
                    if ("linearGradient".equals(string) && string2 != null && jSONArray != null && !jSONArray.isEmpty()) {
                        Object[] objArr = new Object[jSONArray.size() + 1];
                        objArr[0] = string2;
                        while (i10 < jSONArray.size()) {
                            int i11 = i10 + 1;
                            objArr[i11] = jSONArray.getString(i10);
                            i10 = i11;
                        }
                        return AHEDataParserLinearGradient.aheEvalWithArgs(objArr, null);
                    }
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
