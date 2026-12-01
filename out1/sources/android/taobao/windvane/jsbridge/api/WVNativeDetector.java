package android.taobao.windvane.jsbridge.api;

import android.app.Application;
import android.content.ContextWrapper;
import android.os.Build;
import android.support.v4.media.session.PlaybackStateCompat;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.jsbridge.utils.DeviceInfo;
import android.taobao.windvane.jsbridge.utils.StatusBarUtils;
import android.taobao.windvane.jsbridge.utils.YearClass;
import c1.n;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.taobao.application.common.ApmManager;
import com.taobao.application.common.IAppPreferences;
import com.taobao.wireless.security.sdk.SecurityGuardManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVNativeDetector extends WVApiPlugin {
    private void detectYearClass(String str, WVCallBackContext wVCallBackContext) {
        int i10 = YearClass.get(this.mContext);
        if (i10 == -1) {
            wVCallBackContext.error();
            return;
        }
        WVResult wVResult = new WVResult();
        wVResult.addData("deviceYear", Integer.toString(i10));
        wVCallBackContext.success(wVResult);
    }

    private void getCurrentUsage(String str, WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        Application application = y.a.f16949n;
        if (application == null) {
            wVCallBackContext.error();
            return;
        }
        float totalMemory = DeviceInfo.getTotalMemory(application) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        float processCpuRate = DeviceInfo.getProcessCpuRate();
        float freeMemorySize = totalMemory - (DeviceInfo.getFreeMemorySize(y.a.f16949n) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
        wVResult.addData("cpuUsage", Float.toString(processCpuRate));
        wVResult.addData("memoryUsage", Float.toString(freeMemorySize / totalMemory));
        wVResult.addData("totalMemory", Float.toString(totalMemory));
        wVResult.addData("usedMemory", Float.toString(freeMemorySize));
        wVCallBackContext.success(wVResult);
    }

    private void getPerformanceInfo(String str, WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        try {
            IAppPreferences appPreferences = ApmManager.getAppPreferences();
            appPreferences.getBoolean("isApm", false);
            int i10 = appPreferences.getInt("deviceScore", -1);
            int i11 = appPreferences.getInt("cpuScore", -1);
            int i12 = appPreferences.getInt("memScore", -1);
            wVResult.addData("deviceScore", Integer.valueOf(i10));
            wVResult.addData("cpuScore", Integer.valueOf(i11));
            wVResult.addData("memScore", Integer.valueOf(i12));
            wVCallBackContext.success(wVResult);
        } catch (Throwable th2) {
            wVResult.addData("errMsg", th2.getMessage());
            wVCallBackContext.error(wVResult);
        }
    }

    private void getSafeAreaInsets(String str, WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        wVResult.addData("top", Integer.valueOf(StatusBarUtils.getStatusBarHeight(this.mContext)));
        wVResult.addData("bottom", SplashScreen.track.spmD);
        wVResult.addData(Constants.Event.PARAM_DIRECTION_LEFT, SplashScreen.track.spmD);
        wVResult.addData(Constants.Event.PARAM_DIRECTION_RIGHT, SplashScreen.track.spmD);
        wVCallBackContext.success(wVResult);
    }

    private void isSimulator(String str, WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        try {
            boolean zIsSimulator = SecurityGuardManager.getInstance(new ContextWrapper(getContext())).getSimulatorDetectComp().isSimulator();
            n.f();
            wVResult.addData("isSimulator", Boolean.valueOf(zIsSimulator));
            wVCallBackContext.success(wVResult);
        } catch (Throwable th2) {
            wVResult.addData("errMsg", th2.getMessage());
            wVCallBackContext.error(wVResult);
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("getDeviceYear".equals(str)) {
            detectYearClass(str2, wVCallBackContext);
            return true;
        }
        if ("getCurrentUsage".equals(str)) {
            getCurrentUsage(str2, wVCallBackContext);
            return true;
        }
        if ("getModelInfo".equals(str)) {
            getModelInfo(wVCallBackContext, str2);
            return true;
        }
        if ("isSimulator".equals(str)) {
            isSimulator(str2, wVCallBackContext);
            return true;
        }
        if ("getPerformanceInfo".equals(str)) {
            getPerformanceInfo(str2, wVCallBackContext);
            return true;
        }
        if (!"getSafeAreaInsets".equals(str)) {
            return false;
        }
        getSafeAreaInsets(str2, wVCallBackContext);
        return true;
    }

    public void getModelInfo(WVCallBackContext wVCallBackContext, String str) {
        WVResult wVResult = new WVResult();
        wVResult.addData("model", Build.MODEL);
        wVResult.addData("brand", Build.BRAND);
        wVCallBackContext.success(wVResult);
    }
}
