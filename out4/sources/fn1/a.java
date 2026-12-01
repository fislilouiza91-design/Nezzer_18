package fn1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends b<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // fn1.d
    public final Object b(String str, @NonNull Map<String, Object> map, @Nullable Map<String, String> map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1459058352") ? iSurgeon.surgeon$dispatch("1459058352", new Object[]{this, str, map, map2}) : map;
    }
}
