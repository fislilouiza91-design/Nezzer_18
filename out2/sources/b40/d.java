package b40;

import android.os.SystemClock;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(DimensionSet dimensionSet) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1493728828")) {
            iSurgeon.surgeon$dispatch("-1493728828", new Object[]{dimensionSet});
            return;
        }
        dimensionSet.addDimension("uuid");
        dimensionSet.addDimension("indexId");
        dimensionSet.addDimension("pageName");
        dimensionSet.addDimension("pageUrl");
        dimensionSet.addDimension("triggerEvent");
        dimensionSet.addDimension("sceneId");
        dimensionSet.addDimension("bizId");
        dimensionSet.addDimension("orangeVersion");
        dimensionSet.addDimension("embed");
        dimensionSet.addDimension("popTimeStamp");
        dimensionSet.addDimension("popTraceId");
        dimensionSet.addDimension("mainProcess");
        dimensionSet.addDimension("abGroupID");
        dimensionSet.addDimension("cacheEnable");
        dimensionSet.addDimension("hitCache");
        dimensionSet.addDimension("useFileHelperFix");
    }

    public static void b(DimensionSet dimensionSet) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1933450626")) {
            iSurgeon.surgeon$dispatch("-1933450626", new Object[]{dimensionSet});
            return;
        }
        dimensionSet.addDimension("startTimeStamp");
        dimensionSet.addDimension("configCheckSuccess");
        dimensionSet.addDimension("LMCheckSuccess");
        dimensionSet.addDimension("crowdCheckSuccess");
        dimensionSet.addDimension("mtopCheckSuccess");
        dimensionSet.addDimension("viewCreated");
        dimensionSet.addDimension("displayed");
        dimensionSet.addDimension("continuousDisplayIndex");
        dimensionSet.addDimension("crowdCheckSuccessReason");
        dimensionSet.addDimension("mtopCheckSuccessReason");
        dimensionSet.addDimension("mtopCheckTraceId");
        dimensionSet.addDimension("pageSwitchToStartCostTime");
        dimensionSet.addDimension("LMEnqueueWaitTime");
        dimensionSet.addDimension("LMEnqueueWaitEachTime");
        dimensionSet.addDimension("viewLoadDelayTime");
        dimensionSet.addDimension("crowdCheckTime");
        dimensionSet.addDimension("preCheckTime");
        dimensionSet.addDimension("prepareLoadTime");
        dimensionSet.addDimension("loadTime");
        dimensionSet.addDimension("invisibleTime");
        dimensionSet.addDimension("retainTime");
        dimensionSet.addDimension("viewPrepareCostTime");
        dimensionSet.addDimension("viewRequestCostTime");
        dimensionSet.addDimension("viewLoadMaterialCostTime");
        dimensionSet.addDimension("viewMtopCostTime");
        dimensionSet.addDimension("increaseTimes");
        dimensionSet.addDimension("jumpTimes");
        dimensionSet.addDimension("jumpUrl");
        dimensionSet.addDimension("finished");
        dimensionSet.addDimension("loseReasonCode");
        dimensionSet.addDimension("loseSubErrorCode");
        dimensionSet.addDimension("contentId");
        dimensionSet.addDimension("extras");
    }

    public static void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "9503056")) {
            iSurgeon.surgeon$dispatch("9503056", new Object[0]);
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "966037090")) {
            iSurgeon2.surgeon$dispatch("966037090", new Object[0]);
        } else {
            DimensionSet dimensionSetCreate = DimensionSet.create();
            a(dimensionSetCreate);
            b(dimensionSetCreate);
            AppMonitor.register("PopLayer", "OnePop", MeasureSet.create(), dimensionSetCreate);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "312047739")) {
            iSurgeon3.surgeon$dispatch("312047739", new Object[0]);
        } else {
            DimensionSet dimensionSetCreate2 = DimensionSet.create();
            a(dimensionSetCreate2);
            dimensionSetCreate2.addDimension("startTimeStamp");
            dimensionSetCreate2.addDimension(INoCaptchaComponent.errorCode);
            dimensionSetCreate2.addDimension("subErrorCode");
            dimensionSetCreate2.addDimension("errorMessage");
            dimensionSetCreate2.addDimension("errorInfo");
            AppMonitor.register("PopLayer", "PopError", MeasureSet.create(), dimensionSetCreate2);
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1353938334")) {
            iSurgeon4.surgeon$dispatch("-1353938334", new Object[0]);
        } else {
            DimensionSet dimensionSetCreate3 = DimensionSet.create();
            a(dimensionSetCreate3);
            b(dimensionSetCreate3);
            AppMonitor.register("PopLayer", "PopProcess", MeasureSet.create(), dimensionSetCreate3);
        }
        t30.f.a(androidx.credentials.e.b(SystemClock.elapsedRealtime() - jElapsedRealtime, "registerAppMonitorPoint cost "), new Object[0]);
    }
}
