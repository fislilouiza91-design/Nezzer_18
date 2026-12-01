package ju;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import kotlin.text.s;
import kotlin.text.t;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean a(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1548804550")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1548804550", new Object[]{obj, false})).booleanValue();
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof String) {
            return t.m((String) obj, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, true);
        }
        return false;
    }

    public static int b(Object obj) {
        Integer numH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1353970841")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1353970841", new Object[]{obj, 0})).intValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        if (!(obj instanceof String) || (numH = s.h((String) obj)) == null) {
            return 0;
        }
        return numH.intValue();
    }

    public static final long c(@Nullable Object obj) {
        Long lI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1403584184")) {
            return ((Long) iSurgeon.surgeon$dispatch("1403584184", new Object[]{obj, -1L})).longValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        if (!(obj instanceof String) || (lI = s.i((String) obj)) == null) {
            return -1L;
        }
        return lI.longValue();
    }
}
