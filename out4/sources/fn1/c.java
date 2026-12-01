package fn1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.util.TypeUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.cmd.content.commanddata.BurnUpdateCommandData;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements d<BurnUpdateCommandData, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // fn1.d
    public final Object a(String str, @NonNull Map<String, Object> map, @Nullable Map<String, String> map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2089552841") ? iSurgeon.surgeon$dispatch("-2089552841", new Object[]{this, str, map, map2}) : map;
    }

    @Override // fn1.d
    public final BurnUpdateCommandData b(String str, @NonNull Map map, @Nullable Map map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "432107042")) {
            return (BurnUpdateCommandData) iSurgeon.surgeon$dispatch("432107042", new Object[]{this, str, map, map2});
        }
        BurnUpdateCommandData burnUpdateCommandData = new BurnUpdateCommandData();
        try {
            Long lCastToLong = TypeUtils.castToLong(map.get("burnEndTime"));
            burnUpdateCommandData.burnEndTime = lCastToLong != null ? lCastToLong.longValue() : 0L;
            return burnUpdateCommandData;
        } catch (Exception e) {
            e.printStackTrace();
            return burnUpdateCommandData;
        }
    }
}
