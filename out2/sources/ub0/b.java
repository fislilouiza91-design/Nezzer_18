package ub0;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.widget.AHEImageWidgetNode;
import com.ahe.android.hybridengine.widget.z;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements z {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final String a(@NonNull String str, int i, int i2, @NonNull AHEImageWidgetNode.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1281565516")) {
            return (String) iSurgeon.surgeon$dispatch("1281565516", new Object[]{this, str, Integer.valueOf(i), Integer.valueOf(i2), eVar});
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return te.g.n().e(str, i, i2, com.alibaba.aliexpress.painter.util.f.a(eVar.b));
        } catch (Throwable unused) {
            return str;
        }
    }
}
