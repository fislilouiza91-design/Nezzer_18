package ip1;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f extends a<f> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // ip1.a
    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1322725492")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1322725492", new Object[]{this})).intValue();
        }
        return 1;
    }

    @Override // ip1.a
    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-727631206")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-727631206", new Object[]{this})).intValue();
        }
        return 1;
    }

    public final f f(@NonNull String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-692671816")) {
            return (f) iSurgeon.surgeon$dispatch("-692671816", new Object[]{this, str, str2});
        }
        HashMap map = this.f56522a;
        map.put("txt", str);
        if (!TextUtils.isEmpty(str2)) {
            map.put("translateTxt", str2);
        }
        return this;
    }
}
