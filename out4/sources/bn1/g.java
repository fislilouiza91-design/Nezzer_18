package bn1;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static Map<String, Object> a(MessageDO<?> messageDO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-986223597")) {
            return (Map) iSurgeon.surgeon$dispatch("-986223597", new Object[]{messageDO});
        }
        String str = messageDO.templateInfo;
        String str2 = messageDO.templateData;
        if (!TextUtils.isEmpty(str) && !str.equals("{}")) {
            try {
                JSONObject object = JSON.parseObject(str);
                if (object != null && !object.isEmpty()) {
                    return object;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        try {
            return JSON.parseObject(str2);
        } catch (Exception unused) {
            return new JSONObject();
        }
    }
}
