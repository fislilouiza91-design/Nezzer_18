package com.taobao.message.ripple.network.fetchofficialsessions;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.core.Module;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.util.SharedPreferencesUtil;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.engine.TreeEngine;
import com.taobao.message.msgboxtree.task.NodeTaskType;
import com.taobao.message.msgboxtree.tree.NodeConstant;
import com.taobao.message.sync.util.KeyGenerator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FetchOfficialSessionsUtils {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void fetchOfficialSessions(String str, TaskObserver<Object> taskObserver) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "936792440")) {
            iSurgeon.surgeon$dispatch("936792440", new Object[]{str, taskObserver});
            return;
        }
        Task taskObtain = Task.obtain(NodeTaskType.EVENT_OFFICIAL_SESSION_UPDATE, NodeConstant.IM_NODE_CODE);
        CallContext callContextObtain = CallContext.obtain(str);
        TreeEngine treeEngine = (TreeEngine) Module.getInstance().get(TreeEngine.class, str);
        if (treeEngine == null) {
            return;
        }
        treeEngine.execute(taskObtain, taskObserver, callContextObtain);
    }

    public static long getInitTime(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1129279194") ? ((Long) iSurgeon.surgeon$dispatch("1129279194", new Object[]{str, str2})).longValue() : SharedPreferencesUtil.getLongSharedPreference(KeyGenerator.generate("official_init_time", Integer.valueOf(ConfigManager.getInstance().getEnvParamsProvider().getNamespace(str)), str2, str));
    }

    public static boolean getPreUseNewIMBAFlags(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "909798335") ? ((Boolean) iSurgeon.surgeon$dispatch("909798335", new Object[]{str, str2})).booleanValue() : SharedPreferencesUtil.getBooleanSharedPreference(KeyGenerator.generate("official_session_pre_use_new_imba_flag", Integer.valueOf(ConfigManager.getInstance().getEnvParamsProvider().getNamespace(str)), str2, str));
    }

    public static void putPreUseNewIMBAFlags(String str, String str2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2138249458")) {
            iSurgeon.surgeon$dispatch("2138249458", new Object[]{str, str2, Boolean.valueOf(z)});
        } else {
            SharedPreferencesUtil.addBooleanSharedPreference(KeyGenerator.generate("official_session_pre_use_new_imba_flag", Integer.valueOf(ConfigManager.getInstance().getEnvParamsProvider().getNamespace(str)), str2, str), z);
        }
    }

    public static void removeInitTime(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-775365992")) {
            iSurgeon.surgeon$dispatch("-775365992", new Object[]{str, str2});
        } else {
            SharedPreferencesUtil.removeLongSharedPreference(KeyGenerator.generate("official_init_time", Integer.valueOf(ConfigManager.getInstance().getEnvParamsProvider().getNamespace(str)), str2, str));
        }
    }

    public static boolean resetForSessionIdSwitch(String str, int i, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-451423347")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-451423347", new Object[]{str, Integer.valueOf(i), str2})).booleanValue();
        }
        if (str != null && str.length() != 0 && str2 != null) {
            try {
                return SharedPreferencesUtil.addSharedPreferenceByCommit(KeyGenerator.generate("official_init_time", Integer.valueOf(i), str2, str), (String) null);
            } catch (Exception e) {
                SessionIdDiagnostics.exception("official_init_reset", e, true);
            }
        }
        return false;
    }

    public static void saveInitTime(String str, String str2, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "278081061")) {
            iSurgeon.surgeon$dispatch("278081061", new Object[]{str, str2, Long.valueOf(j)});
        } else {
            SharedPreferencesUtil.addLongSharedPreference(KeyGenerator.generate("official_init_time", Integer.valueOf(ConfigManager.getInstance().getEnvParamsProvider().getNamespace(str)), str2, str), j);
        }
    }
}
