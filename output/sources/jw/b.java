package jw;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "462714811")) {
            return (String) iSurgeon.surgeon$dispatch("462714811", new Object[]{this});
        }
        String str = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
        i.e(str, "SimpleDateFormat(DATE_PA…Locale.US).format(Date())");
        return str;
    }
}
