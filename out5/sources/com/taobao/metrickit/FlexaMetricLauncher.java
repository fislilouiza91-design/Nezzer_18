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

    public static void init(Application application, MetricContext metricContext, long j, int i) {
        if (installed) {
            try {
                Bundle bundle = new Bundle();
                bundle.putSerializable("context", metricContext);
                bundle.putLong("lastLaunchSession", j);
                bundle.putInt("lastPid", i);
                ((IFeatureInitial) Class.forName(METRICKIT_HONOR_LAUNCHER_CLASSNAME).newInstance()).init(application, bundle);
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
                TLog.loge(TAG, "init fail.", e);
            } catch (IllegalAccessException e2) {
                e2.printStackTrace();
                TLog.loge(TAG, "init fail.", e2);
            } catch (InstantiationException e3) {
                e3.printStackTrace();
                TLog.loge(TAG, "init fail.", e3);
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
            } catch (Exception e) {
                e.printStackTrace();
                TLog.loge(TAG, "install fail.", e);
            }
            TLog.loge(TAG, "install: " + installed);
        }
    }

    private static boolean isSupportHonorKit() {
        return sNeedHonorKit && "HONOR".equalsIgnoreCase(Build.BRAND) && Switcher.isSwitchOn(Switcher.SWITCH_OPEN_HONOR);
    }
}
