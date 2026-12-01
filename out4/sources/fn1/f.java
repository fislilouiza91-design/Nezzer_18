package fn1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.util.TypeUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.cmd.content.commanddata.OtherEnterCommandData;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements d<OtherEnterCommandData, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // fn1.d
    public final Object a(String str, @NonNull Map<String, Object> map, @Nullable Map<String, String> map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1515086439") ? iSurgeon.surgeon$dispatch("1515086439", new Object[]{this, str, map, map2}) : map;
    }

    @Override // fn1.d
    public final OtherEnterCommandData b(String str, @NonNull Map map, @Nullable Map map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-207193470")) {
            return (OtherEnterCommandData) iSurgeon.surgeon$dispatch("-207193470", new Object[]{this, str, map, map2});
        }
        OtherEnterCommandData otherEnterCommandData = new OtherEnterCommandData();
        otherEnterCommandData.loginDeviceId = TypeUtils.castToString(map.get("loginDeviceId"));
        otherEnterCommandData.logoutTitle = TypeUtils.castToString(map.get("logoutTitle"));
        otherEnterCommandData.logoutMsg = TypeUtils.castToString(map.get("logoutMsg"));
        otherEnterCommandData.logoutButton = TypeUtils.castToString(map.get("logoutButton"));
        return otherEnterCommandData;
    }
}
