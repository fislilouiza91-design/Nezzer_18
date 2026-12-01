package com.taobao.metrickit;

import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import com.alibaba.android.split.SplitCompatHolder;
import com.alibaba.android.split.core.splitinstall.SplitInstallManager;
import com.alibaba.android.split.core.splitinstall.SplitInstallManagerFactory;
import com.alibaba.android.split.core.splitinstall.SplitInstallRequest;
import com.alibaba.android.split.request.InitialRequest;
import com.alibaba.split.api.IFeatureInitial;
import com.android.tools.bundleInfo.BundleInfoManager;
import com.taobao.appbundle.AppBundle;
import com.taobao.metrickit.context.MetricContext;
import com.taobao.metrickit.context.Switcher;
import com.taobao.phenix.request.ImageStatistics;
import com.taobao.tao.log.TLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FlexaMetricLauncher {
    private static final String METRICKIT_HONOR_LAUNCHER_CLASSNAME = "com.taobao.metrickit.honor.FlexaLauncher";
    private static final String TAG = "MetricKit.FlexaMetricLauncher";
    private static boolean installed = false;
    public static boolean sNeedHonorKit = true;

    public static void download(Application application) {
        if (isSupportHonorKit() || installed) {
            SplitInstallManager fakeManager = AppBundle.Companion.instance().getFakeManager();
            SplitInstallRequest splitInstallRequestBuild = SplitInstallRequest.newBuilder().addInitialRequest(InitialRequest.newBuilder(application, METRICKIT_HONOR_LAUNCHER_CLASSNAME).build()).build();
            if (fakeManager != null) {
                fakeManager.startInstall(splitInstallRequestBuild);
            }
            TLog.loge(TAG, ImageStatistics.KEY_NETWORK_DOWNLOAD);
        }
    }

    public static void init(Application application, MetricContext metricContext, long j12, int i12) {
        if (installed) {
            try {
                Bundle bundle = new Bundle();
                bundle.putSerializable("context", metricContext);
                bundle.putLong("lastLaunchSession", j12);
                bundle.putInt("lastPid", i12);
                ((IFeatureInitial) Class.forName(METRICKIT_HONOR_LAUNCHER_CLASSNAME).newInstance()).init(application, bundle);
            } catch (ClassNotFoundException e12) {
                e12.printStackTrace();
                TLog.loge(TAG, "init fail.", e12);
            } catch (IllegalAccessException e13) {
                e13.printStackTrace();
                TLog.loge(TAG, "init fail.", e13);
            } catch (InstantiationException e14) {
                e14.printStackTrace();
                TLog.loge(TAG, "init fail.", e14);
            }
            TLog.loge(TAG, "inited");
        }
    }

    public static void install(Application application) {
        if (isSupportHonorKit()) {
            try {
                String strQueryFeatureFromInitalClass = BundleInfoManager.instance().queryFeatureFromInitalClass(METRICKIT_HONOR_LAUNCHER_CLASSNAME);
                SplitCompatHolder.get().load(application, false, new String[]{strQueryFeatureFromInitalClass});
                installed = SplitInstallManagerFactory.create(application).getInstalledModules().contains(strQueryFeatureFromInitalClass);
            } catch (Exception e12) {
                e12.printStackTrace();
                TLog.loge(TAG, "install fail.", e12);
            }
            TLog.loge(TAG, "install: " + installed);
        }
    }

    private static boolean isSupportHonorKit() {
        return sNeedHonorKit && "HONOR".equalsIgnoreCase(Build.BRAND) && Switcher.isSwitchOn(Switcher.SWITCH_OPEN_HONOR);
    }
}
