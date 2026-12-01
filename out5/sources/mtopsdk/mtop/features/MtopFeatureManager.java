package mtopsdk.mtop.features;

import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.intf.Mtop;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class MtopFeatureManager {

    public enum MtopFeatureEnum {
        SUPPORT_RELATIVE_URL(1),
        UNIT_INFO_FEATURE(2),
        DISABLE_WHITEBOX_SIGN(3),
        SUPPORT_UTDID_UNIT(4),
        DISABLE_X_COMMAND(5),
        SUPPORT_OPEN_ACCOUNT(6);

        long feature;

        MtopFeatureEnum(long j) {
            this.feature = j;
        }

        public long getFeature() {
            return this.feature;
        }
    }

    public static void a(int i, Mtop mtop) {
        if (mtop == null) {
            mtop = Mtop.instance(null);
        }
        mtop.d.w.add(Integer.valueOf(i));
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g("mtopsdk.MtopFeatureManager", null, mtop.c + " [setMtopFeatureFlag] set feature=" + i + " , openFlag=true");
        }
    }
}
