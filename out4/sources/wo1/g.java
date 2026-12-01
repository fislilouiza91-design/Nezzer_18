package wo1;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.network.JsonObjectConvert;
import com.taobao.message.kit.result.Result;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.sessionid.SessionIdPolicy;
import com.taobao.message.kit.sessionid.SessionIdWireProtocol;
import com.taobao.message.msgboxtree.remote.mtop.querySessionList.SessionObjectConvert;
import com.taobao.message.msgboxtree.remote.mtop.querymessagelist.MessageData;
import com.taobao.message.msgboxtree.remote.mtop.querymessagelist.QueryMessageListData;
import com.taobao.message.ripple.network.fetchofficialmessage.QueryOfficialMessageListData;
import com.taobao.message.ripple.protocol.body.ProtocolMessageBody;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static Object a(JsonObjectConvert jsonObjectConvert, JSONObject jSONObject, h hVar) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1726824208")) {
            return iSurgeon.surgeon$dispatch("-1726824208", new Object[]{jsonObjectConvert, jSONObject, hVar});
        }
        return (d(hVar) && (jsonObjectConvert instanceof SessionObjectConvert)) ? ((SessionObjectConvert) jsonObjectConvert).convert(jSONObject, SessionIdPolicy.Mode.CIPHER) : jsonObjectConvert.convert(jSONObject);
    }

    public static Object b(Object obj, h hVar) {
        int i;
        ProtocolMessageBody.TypeData typeData;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1606367894")) {
            return iSurgeon.surgeon$dispatch("-1606367894", new Object[]{obj, hVar});
        }
        if (!d(hVar) || obj == null) {
            return obj;
        }
        String name = obj.getClass().getName();
        try {
            if (obj instanceof QueryOfficialMessageListData) {
                QueryOfficialMessageListData queryOfficialMessageListData = (QueryOfficialMessageListData) obj;
                if (queryOfficialMessageListData.getResult() == null) {
                    return c(name);
                }
                for (ProtocolMessageBody protocolMessageBody : queryOfficialMessageListData.getResult()) {
                    if (protocolMessageBody != null && (typeData = protocolMessageBody.typeData) != null) {
                        String str = typeData.secSid;
                        if (str != null && !str.isEmpty()) {
                            typeData.sessionId = typeData.secSid;
                        }
                        String str2 = typeData.sessionId;
                        i = (str2 == null || str2.isEmpty()) ? 0 : i + 1;
                        return c(name);
                    }
                    return c(name);
                }
            }
            if (obj instanceof QueryMessageListData) {
                QueryMessageListData queryMessageListData = (QueryMessageListData) obj;
                if (queryMessageListData.getResult() == null) {
                    return c(name);
                }
                i = 0;
                for (MessageData messageData : queryMessageListData.getResult()) {
                    if (messageData == null) {
                        return c(name);
                    }
                    com.alibaba.fastjson.JSONObject object = JSON.parseObject(messageData.getHeader());
                    if (object != null && object.getIntValue("type") == 1) {
                        Result resultNormalizeBody = SessionIdWireProtocol.normalizeBody(JSON.parseObject(messageData.getBody()), 1, SessionIdPolicy.Mode.CIPHER);
                        if (!resultNormalizeBody.isSuccess()) {
                            return c(name);
                        }
                        messageData.setBody(((com.alibaba.fastjson.JSONObject) resultNormalizeBody.getData()).toJSONString());
                        i++;
                    }
                    return c(name);
                }
            }
            return obj;
            SessionIdDiagnostics.detail("response_convert", "SUCCESS", "原历史 DTO 解析及双 ID 选择完成，尚未入库", new Object[]{"parser", name, "rows", Integer.valueOf(i)});
            return obj;
        } catch (Exception e) {
            SessionIdDiagnostics.exception("response_convert", e, true);
            return c(name);
        }
    }

    public static Object c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1499058288")) {
            return iSurgeon.surgeon$dispatch("-1499058288", new Object[]{str});
        }
        SessionIdDiagnostics.detail("response_convert", "ERROR", "历史消息字段不完整，不返回部分成功", new Object[]{"parser", str});
        SessionIdDiagnostics.record("response_fields", "ERROR");
        return null;
    }

    public static boolean d(h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "847776874")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("847776874", new Object[]{hVar})).booleanValue();
        }
        return hVar != null && hVar.a == SessionIdPolicy.Mode.CIPHER;
    }
}
