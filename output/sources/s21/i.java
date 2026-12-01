package s21;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.text.MessageFormat;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String a(String str, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2100998635")) {
            return (String) iSurgeon.surgeon$dispatch("2100998635", new Object[]{str, objArr});
        }
        try {
            return MessageFormat.format(str, objArr);
        } catch (Exception e12) {
            e12.printStackTrace();
            return "";
        }
    }
}
