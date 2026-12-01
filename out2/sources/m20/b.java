package m20;

import android.widget.Toast;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.downgrade.util.AppStatesUtils;
import java.util.HashMap;
import ke.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final b a = new b();

    public final void a(@Nullable String str, @NotNull HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-763087017")) {
            iSurgeon.surgeon$dispatch("-763087017", new Object[]{this, map, str});
            return;
        }
        try {
            map.put("api_cost_time", String.valueOf(c.b.a()));
            map.put("biz_name", str);
            i.v("19999", "AEDowngradeSDK", map);
            AppStatesUtils.a aVar = AppStatesUtils.f;
            if (aVar.a().f()) {
                Toast.makeText(aVar.a().d(), "DowngradeUTWrapper " + str, 1).show();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
