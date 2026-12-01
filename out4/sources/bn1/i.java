package bn1;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.util.TypeUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.cmd.content.CMDMessageContent;
import com.taobao.message.opensdk.component.msgflow.message.MessageContentConverter;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i implements MessageContentConverter<CMDMessageContent<?, ?>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final HashMap a = new HashMap();

    public i() {
        a(CMDMessageContent.CMD_TYPE_OPEN_URL, new fn1.e());
        a(CMDMessageContent.CMD_TYPE_REFRESH_TOP_FLOAT, new fn1.a());
        a(CMDMessageContent.CMD_TYPE_BURN_UPDATE, new fn1.c());
        a(CMDMessageContent.CMD_TYPE_OTHER_ENTER, new fn1.f());
    }

    public final void a(String str, fn1.d<?, ?> dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1430626468")) {
            iSurgeon.surgeon$dispatch("1430626468", new Object[]{this, str, dVar});
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.a.put(str, dVar);
        }
    }

    @Nullable
    public final Object convert(Map map, Map map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-333073621")) {
            return (CMDMessageContent) iSurgeon.surgeon$dispatch("-333073621", new Object[]{this, map, map2});
        }
        String strCastToString = TypeUtils.castToString(map.get("cmdType"));
        if (TextUtils.isEmpty(strCastToString)) {
            return null;
        }
        fn1.d dVar = (fn1.d) this.a.get(strCastToString);
        Object objB = map.get("commandData");
        Object objA = map.get("actions");
        if (dVar == null) {
            return CMDMessageContent.parser(strCastToString, objB, objA, map);
        }
        if (objB instanceof Map) {
            objB = dVar.b(strCastToString, (Map) objB, map2);
        }
        if (objA instanceof Map) {
            objA = dVar.a(strCastToString, (Map) objA, map2);
        }
        return CMDMessageContent.parser(strCastToString, objB, objA, map);
    }
}
