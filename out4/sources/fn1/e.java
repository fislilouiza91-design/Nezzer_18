package fn1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.util.TypeUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.cmd.content.CMDMessageContent;
import com.lazada.msg.ui.component.messageflow.cmd.content.action.RedirectInfo;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements d<Object, RedirectInfo> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // fn1.d
    public final RedirectInfo a(String str, @NonNull Map map, @Nullable Map map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1428016656")) {
            return (RedirectInfo) iSurgeon.surgeon$dispatch("-1428016656", new Object[]{this, str, map, map2});
        }
        Object obj = map.get("redirectInfo");
        if (obj instanceof Map) {
            return new RedirectInfo(TypeUtils.castToString(((Map) obj).get(CMDMessageContent.CMD_TYPE_OPEN_URL)));
        }
        return null;
    }

    @Override // fn1.d
    public final Object b(String str, @NonNull Map<String, Object> map, @Nullable Map<String, String> map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1931907035") ? iSurgeon.surgeon$dispatch("-1931907035", new Object[]{this, str, map, map2}) : map;
    }
}
