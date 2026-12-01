package an1;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.lazada.msg.ui.component.messageflow.cmd.content.action.ReqInfo;
import com.taobao.message.common.constant.EventConstants;
import java.util.Map;
import kotlin.Result;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@JvmName(name = "ParamsHelper")
@SourceDebugExtension({"SMAP\nParamsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParamsHelper.kt\ncom/lazada/msg/ui/component/messageflow/action/ParamsHelper\n*L\n1#1,91:1\n36#1,7:92\n36#1,7:99\n36#1,7:106\n45#1,7:113\n60#1,31:120\n64#1,27:151\n*S KotlinDebug\n*F\n+ 1 ParamsHelper.kt\ncom/lazada/msg/ui/component/messageflow/action/ParamsHelper\n*L\n18#1:92,7\n24#1:99,7\n30#1:106,7\n55#1:113,7\n56#1:120,31\n60#1:151,27\n*E\n"})
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static final JSONObject a(@NotNull ReqInfo reqInfo, @Nullable String str, @Nullable String str2) {
        Object obj;
        Object obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "814041709")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("814041709", new Object[]{reqInfo, str, str2});
        }
        i.f(reqInfo, "<this>");
        androidx.collection.a aVar = new androidx.collection.a();
        if (str2 != null && str2.length() != 0) {
            aVar.put(RemoteMessageConst.MSGID, str2);
        }
        if (str != null && str.length() != 0) {
            aVar.put("targetAccountId", str);
        }
        Map<String, Object> map = reqInfo.params;
        Map map2 = null;
        map2 = null;
        map2 = null;
        if (aVar.isEmpty()) {
            return null;
        }
        if (map != null && (obj = map.get("actionParams")) != null) {
            if (obj instanceof JSONObject) {
                map2 = (JSONObject) obj;
            } else if (obj instanceof String) {
                try {
                    obj2 = Result.constructor-impl(JSON.parseObject((String) obj));
                } catch (Throwable th) {
                    obj2 = Result.constructor-impl(kotlin.g.a(th));
                }
                map2 = (JSONObject) (Result.isFailure-impl(obj2) ? null : obj2);
            }
        }
        JSONObject jSONObject = new JSONObject(aVar.size() + (map2 != null ? map2.size() : 0));
        if (map2 != null && !map2.isEmpty()) {
            jSONObject.putAll(map2);
        }
        jSONObject.putAll(aVar);
        return jSONObject;
    }

    public static final void b(@NotNull androidx.collection.a aVar, @Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1867307606")) {
            iSurgeon.surgeon$dispatch("1867307606", new Object[]{aVar, str, str2});
            return;
        }
        if (str2 != null && str2.length() != 0) {
            aVar.put(EventConstants.EVENT_KEY_MESSAGE_CODE, str2);
        }
        if (str == null || str.length() == 0) {
            return;
        }
        aVar.put("targetAccountId", str);
    }
}
