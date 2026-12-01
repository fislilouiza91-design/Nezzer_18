package dp;

import android.text.TextUtils;
import androidx.credentials.e;
import com.alibaba.ut.abtest.internal.ABContext;
import com.alibaba.ut.abtest.internal.bucketing.model.ExperimentBetaDevice;
import com.alibaba.ut.abtest.internal.bucketing.model.ExperimentGroupPO;
import com.alibaba.ut.abtest.internal.bucketing.model.ExperimentResponseData;
import com.alibaba.ut.abtest.internal.util.Analytics;
import com.alibaba.ut.abtest.internal.util.JsonUtil;
import com.alibaba.ut.abtest.internal.util.LogUtils;
import com.alibaba.ut.abtest.internal.util.SystemInformation;
import com.alibaba.ut.abtest.internal.util.TaskExecutor;
import com.alibaba.ut.abtest.internal.util.Utils;
import com.alibaba.ut.abtest.push.ABPushConfigData;
import com.alibaba.ut.abtest.push.model.WhitelistItem;
import com.alibaba.ut.abtest.push.model.WhitelistResponse;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import sf.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements OConfigListener {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static c f51456g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f51457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile String f51458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile String f51459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f51460d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f51461e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f51462f = new AtomicBoolean(false);

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f51463a;

        /* JADX INFO: renamed from: dp.c$a$a, reason: collision with other inner class name */
        public class RunnableC0495a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ABPushConfigData f51465a;

            public RunnableC0495a(ABPushConfigData aBPushConfigData) {
                this.f51465a = aBPushConfigData;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ep.a aVarC = ep.a.c();
                ABPushConfigData aBPushConfigData = this.f51465a;
                long jA = aVarC.a(aBPushConfigData.expVersion, aBPushConfigData.expFile, aBPushConfigData.expFileMd5);
                if (jA <= 0) {
                    LogUtils.logWAndReport("ABOrangeService", e.b(jA, "添加实验数据文件下载任务失败。taskId="));
                }
            }
        }

        public a(boolean z12) {
            this.f51463a = z12;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AtomicBoolean atomicBoolean;
            c cVar = c.this;
            try {
                Map<String, String> configs = OrangeConfig.getInstance().getConfigs("v4_abtest_config");
                if (configs == null) {
                    LogUtils.logWAndReport("ABOrangeService", "实验数据配置文件内容为空！namespace=v4_abtest_config");
                    AtomicBoolean atomicBoolean2 = cVar.f51461e;
                    if (atomicBoolean2 != null) {
                        atomicBoolean2.set(false);
                        return;
                    }
                    return;
                }
                String str = configs.get("abtest_config");
                if (TextUtils.isEmpty(str)) {
                    LogUtils.logWAndReport("ABOrangeService", "实验数据配置文件内容为空！namespace=v4_abtest_config");
                    AtomicBoolean atomicBoolean3 = cVar.f51461e;
                    if (atomicBoolean3 != null) {
                        atomicBoolean3.set(false);
                        return;
                    }
                    return;
                }
                ABPushConfigData aBPushConfigData = (ABPushConfigData) JsonUtil.fromJson(str, ABPushConfigData.class);
                if (aBPushConfigData == null) {
                    LogUtils.logEAndReport("ABOrangeService", "实验数据配置文件内容不合法！content=" + str);
                } else if (this.f51463a || aBPushConfigData.expVersion != ABContext.getInstance().getDecisionService().getExperimentDataVersion()) {
                    if (aBPushConfigData.expVersion != ABContext.getInstance().getDecisionService().getExperimentDataVersion()) {
                        Analytics.commitCounter("ExperimentDataReachOrange", String.valueOf(aBPushConfigData.expVersion));
                    }
                    LogUtils.logDAndReport("ABOrangeService", "实验数据文件发现新版本或强制更新数据。服务端版本=" + aBPushConfigData.expVersion + ", 本地版本=" + ABContext.getInstance().getDecisionService().getExperimentDataVersion());
                    try {
                        cVar.getClass();
                        long jG = c.g();
                        if (jG == 0 || ABContext.getInstance().getDecisionService().getExperimentDataVersion() == 0) {
                            long jA = ep.a.c().a(aBPushConfigData.expVersion, aBPushConfigData.expFile, aBPushConfigData.expFileMd5);
                            if (jA <= 0) {
                                LogUtils.logWAndReport("ABOrangeService", "添加实验数据文件下载任务失败。taskId=" + jA);
                            }
                        } else if (TaskExecutor.hasBackgroundCallbacks(1002)) {
                            LogUtils.logDAndReport("ABOrangeService", "已有实验数据文件下载任务等待，取消本次下载。");
                        } else {
                            int iNextRandomInt = Utils.nextRandomInt((int) jG);
                            LogUtils.logDAndReport("ABOrangeService", iNextRandomInt + "毫秒后开始下载实验数据文件。实验数据文件下载最大延迟时间配置：" + jG);
                            TaskExecutor.executeBackgroundDelayed(1002, new RunnableC0495a(aBPushConfigData), (long) iNextRandomInt);
                        }
                    } catch (Throwable unused) {
                        long jA2 = ep.a.c().a(aBPushConfigData.expVersion, aBPushConfigData.expFile, aBPushConfigData.expFileMd5);
                        if (jA2 <= 0) {
                            LogUtils.logWAndReport("ABOrangeService", "添加实验数据文件下载任务失败。taskId=" + jA2);
                        }
                    }
                } else {
                    LogUtils.logDAndReport("ABOrangeService", "实验数据文件未发现新版本。服务端版本=" + aBPushConfigData.expVersion + ", 本地版本=" + ABContext.getInstance().getDecisionService().getExperimentDataVersion());
                }
                atomicBoolean = cVar.f51461e;
                if (atomicBoolean == null) {
                    return;
                }
            } catch (Throwable th2) {
                try {
                    LogUtils.logE("ABOrangeService", th2.getMessage(), th2);
                    atomicBoolean = cVar.f51461e;
                    if (atomicBoolean == null) {
                        return;
                    }
                } catch (Throwable th3) {
                    AtomicBoolean atomicBoolean4 = cVar.f51461e;
                    if (atomicBoolean4 != null) {
                        atomicBoolean4.set(false);
                    }
                    throw th3;
                }
            }
            atomicBoolean.set(false);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f51466a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f51467b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f51468c;

        public b(boolean z12, boolean z13, boolean z14) {
            this.f51466a = z12;
            this.f51467b = z13;
            this.f51468c = z14;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AtomicBoolean atomicBoolean;
            try {
                Map<String, String> configs = OrangeConfig.getInstance().getConfigs("beta_abtest_config");
                if (configs == null) {
                    if (atomicBoolean != null) {
                        return;
                    } else {
                        return;
                    }
                }
                String str = configs.get("abtest_config");
                if (TextUtils.isEmpty(str)) {
                    if (atomicBoolean != null) {
                        return;
                    } else {
                        return;
                    }
                }
                ExperimentResponseData experimentResponseData = (ExperimentResponseData) JsonUtil.fromJson(str, ExperimentResponseData.class);
                if (experimentResponseData != null && !TextUtils.isEmpty(experimentResponseData.sign)) {
                    if (!this.f51466a && TextUtils.equals(experimentResponseData.sign, c.this.f51458b)) {
                        LogUtils.logDAndReport("ABOrangeService", "接收到BETA实验数据，数据未发生变化。数据签名=" + experimentResponseData.sign);
                        if (this.f51467b) {
                            c.this.b(this.f51468c);
                        }
                        if (atomicBoolean != null) {
                            return;
                        } else {
                            return;
                        }
                    }
                    ArrayList arrayListE = c.this.e(experimentResponseData);
                    int size = arrayListE == null ? 0 : arrayListE.size();
                    int size2 = dp.b.a().f51455a.size();
                    LogUtils.logDAndReport("ABOrangeService", "属于当前设备的BETA实验数据共有" + size + "条。");
                    CopyOnWriteArrayList copyOnWriteArrayList = dp.b.a().f51455a;
                    copyOnWriteArrayList.clear();
                    if (arrayListE != null) {
                        copyOnWriteArrayList.addAll(arrayListE);
                    }
                    boolean z12 = true;
                    boolean z13 = size > 0 || size != size2;
                    if (this.f51467b || z13) {
                        c cVar = c.this;
                        if (!z13) {
                            z12 = this.f51468c;
                        }
                        cVar.b(z12);
                    }
                    if (atomicBoolean != null) {
                        return;
                    } else {
                        return;
                    }
                }
                LogUtils.logDAndReport("ABOrangeService", "BETA实验数据解析错误。\n" + str);
            } catch (Exception e12) {
                LogUtils.logE("ABOrangeService", e12.getMessage(), e12);
            } finally {
                atomicBoolean = c.this.f51462f;
                if (atomicBoolean != null) {
                    atomicBoolean.set(false);
                }
            }
        }
    }

    /* JADX INFO: renamed from: dp.c$c, reason: collision with other inner class name */
    public class RunnableC0496c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f51470a;

        public RunnableC0496c(boolean z12) {
            this.f51470a = z12;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                HashMap mapF = null;
                String customConfig = OrangeConfig.getInstance().getCustomConfig("v2_whitelist_abtest_config", null);
                if (customConfig == null) {
                    LogUtils.logW("ABOrangeService", "白名单数据为空。");
                    AtomicBoolean atomicBoolean = c.this.f51460d;
                    if (atomicBoolean != null) {
                        atomicBoolean.set(false);
                        return;
                    }
                    return;
                }
                WhitelistResponse whitelistResponse = (WhitelistResponse) JsonUtil.fromJson(customConfig, WhitelistResponse.class);
                if (whitelistResponse == null) {
                    LogUtils.logW("ABOrangeService", "白名单数据为空或格式错误。");
                    AtomicBoolean atomicBoolean2 = c.this.f51460d;
                    if (atomicBoolean2 != null) {
                        atomicBoolean2.set(false);
                        return;
                    }
                    return;
                }
                if (!this.f51470a && TextUtils.equals(c.this.f51459c, whitelistResponse.sign)) {
                    LogUtils.logD("ABOrangeService", "白名单数据无变化，忽略本次处理");
                    AtomicBoolean atomicBoolean3 = c.this.f51460d;
                    if (atomicBoolean3 != null) {
                        atomicBoolean3.set(false);
                        return;
                    }
                    return;
                }
                List<WhitelistItem> list = whitelistResponse.items;
                if (list != null && !list.isEmpty()) {
                    c cVar = c.this;
                    List<WhitelistItem> list2 = whitelistResponse.items;
                    cVar.getClass();
                    mapF = c.f(list2);
                }
                ABContext.getInstance().getDebugService().setWhitelist(mapF);
                c.this.f51459c = whitelistResponse.sign;
                AtomicBoolean atomicBoolean4 = c.this.f51460d;
                if (atomicBoolean4 != null) {
                    atomicBoolean4.set(false);
                }
            } catch (Throwable th2) {
                try {
                    LogUtils.logE("ABOrangeService", th2.getMessage(), th2);
                } finally {
                    AtomicBoolean atomicBoolean5 = c.this.f51460d;
                    if (atomicBoolean5 != null) {
                        atomicBoolean5.set(false);
                    }
                }
            }
        }
    }

    public static HashMap f(List list) {
        Map<String, Long> map;
        HashMap map2 = new HashMap();
        String[] strArr = {SystemInformation.getInstance().getUtdid(), ABContext.getInstance().getUserNick(), ABContext.getInstance().getUserId()};
        Iterator it = list.iterator();
        while (it.hasNext()) {
            WhitelistItem whitelistItem = (WhitelistItem) it.next();
            if (whitelistItem.type == 1 && whitelistItem.data != null) {
                for (int i12 = 0; i12 < 3; i12++) {
                    String str = strArr[i12];
                    if (!TextUtils.isEmpty(str) && (map = whitelistItem.data.get(str)) != null) {
                        for (Map.Entry<String, Long> entry : map.entrySet()) {
                            long j12 = Utils.toLong(entry.getKey());
                            if (j12 > 0 && entry.getValue() != null) {
                                map2.put(Long.valueOf(j12), entry.getValue());
                            }
                        }
                    }
                }
            }
        }
        return map2;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0034  */
    public static long g() {
        long j12;
        try {
            Map<String, String> configs = OrangeConfig.getInstance().getConfigs("yixiu_sdk_config");
            if (configs == null || configs.isEmpty()) {
                j12 = 60000;
            } else {
                String str = configs.get("download_experiment_data_delay_time");
                if (TextUtils.isEmpty(str)) {
                    j12 = 60000;
                } else {
                    j12 = Utils.toLong(str, 60000L);
                }
            }
        } catch (Exception e12) {
            LogUtils.logE("ABOrangeService", e12.getMessage(), e12);
        }
        if (j12 < 0) {
            return 60000L;
        }
        return j12;
    }

    public static c h() {
        if (f51456g == null) {
            synchronized (c.class) {
                try {
                    if (f51456g == null) {
                        f51456g = new c();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f51456g;
    }

    public static boolean j(List list) {
        String[] strArr = {SystemInformation.getInstance().getUtdid(), ABContext.getInstance().getUserNick(), ABContext.getInstance().getUserId()};
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                return false;
            }
            ExperimentBetaDevice experimentBetaDevice = (ExperimentBetaDevice) it.next();
            if (experimentBetaDevice.data != null && !experimentBetaDevice.data.isEmpty() && experimentBetaDevice.type == 1) {
                for (int i12 = 0; i12 < 3; i12++) {
                    String str = strArr[i12];
                    if (!TextUtils.isEmpty(str) && experimentBetaDevice.data.contains(str)) {
                        return true;
                    }
                }
            }
        }
    }

    public final void a(boolean z12, boolean z13, boolean z14) {
        StringBuilder sb2 = new StringBuilder("checkBetaExperimentUpdate, forceUpdate=");
        sb2.append(z12);
        sb2.append(", checkExperimentUpdate=");
        sb2.append(z13);
        sb2.append(", experimentForceUpdate=");
        sb2.append(z14);
        sb2.append(", isBetaExperimentChecking=");
        AtomicBoolean atomicBoolean = this.f51462f;
        sb2.append(atomicBoolean);
        LogUtils.logD("ABOrangeService", sb2.toString());
        if (atomicBoolean == null || atomicBoolean.compareAndSet(false, true)) {
            TaskExecutor.executeBackground(new b(z12, z13, z14));
        }
    }

    public final void b(boolean z12) {
        StringBuilder sbA = g.a("checkExperimentUpdate, forceUpdate=", ", isExperimentChecking=", z12);
        AtomicBoolean atomicBoolean = this.f51461e;
        sbA.append(atomicBoolean);
        LogUtils.logD("ABOrangeService", sbA.toString());
        if (atomicBoolean == null || atomicBoolean.compareAndSet(false, true)) {
            TaskExecutor.executeBackground(new a(z12));
        }
    }

    public final void c(boolean z12) {
        StringBuilder sbA = g.a("checkWhitelistUpdate, forceUpdate=", ", isWhitelistChecking=", z12);
        AtomicBoolean atomicBoolean = this.f51460d;
        sbA.append(atomicBoolean);
        LogUtils.logD("ABOrangeService", sbA.toString());
        if (atomicBoolean == null || atomicBoolean.compareAndSet(false, true)) {
            TaskExecutor.executeBackground(new RunnableC0496c(z12));
        }
    }

    public final void d() {
        LogUtils.logD("ABOrangeService", "destory");
        synchronized (this) {
            try {
                if (!this.f51457a) {
                    LogUtils.logW("ABOrangeService", "The ABOrangeService is not bind.");
                    return;
                }
                try {
                    OrangeConfig.getInstance().unregisterListener(new String[]{"v4_abtest_config"}, this);
                    OrangeConfig.getInstance().unregisterListener(new String[]{"beta_abtest_config", "v2_whitelist_abtest_config"}, this);
                } catch (Exception unused) {
                }
                this.f51457a = false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final ArrayList e(ExperimentResponseData experimentResponseData) {
        this.f51458b = experimentResponseData.sign;
        if (experimentResponseData.groups == null || experimentResponseData.groups.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (ExperimentGroupPO experimentGroupPO : experimentResponseData.groups) {
            if (experimentGroupPO.betaDevices != null && j(experimentGroupPO.betaDevices)) {
                arrayList.add(experimentGroupPO);
            }
        }
        return arrayList;
    }

    public final void i() {
        LogUtils.logD("ABOrangeService", "initialize");
        synchronized (this) {
            try {
                if (this.f51457a) {
                    LogUtils.logW("ABOrangeService", "The ABOrangeService has been initialized.");
                    return;
                }
                OrangeConfig.getInstance().registerListener(new String[]{"v4_abtest_config", "beta_abtest_config"}, this, true);
                OrangeConfig.getInstance().registerListener(new String[]{"beta_abtest_config", "v2_whitelist_abtest_config"}, this, true);
                this.f51457a = true;
                a(true, true, false);
                c(true);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.taobao.orange.OConfigListener
    public final void onConfigUpdate(String str, Map<String, String> map) {
        LogUtils.logD("ABOrangeService", "onConfigUpdate. namespace=" + str + ", map=" + map);
        if (TextUtils.equals(str, "v4_abtest_config")) {
            b(false);
        } else if (TextUtils.equals(str, "beta_abtest_config")) {
            a(false, false, false);
        } else if (TextUtils.equals(str, "v2_whitelist_abtest_config")) {
            c(false);
        }
    }
}
