package com.taobao.message.sync.executor;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import com.taobao.message.sync.executor.inter.BaseTaskFactory;
import com.taobao.message.sync.util.KeyGenerator;
import com.taobao.message.sync.util.SyncContext;
import com.taobao.message.sync.util.SyncReqScene;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TaskExecutorFacade {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private static TaskExecutorFacade instance;
    private Map<String, TaskExecutor> taskExecutorMap = new HashMap();
    private TaskFactoryPluginManager taskFactoryPluginManager = new TaskFactoryPluginManager();

    private TaskExecutorFacade() {
    }

    public static TaskExecutorFacade getInstance() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "495435211")) {
            return (TaskExecutorFacade) iSurgeon.surgeon$dispatch("495435211", new Object[0]);
        }
        if (instance == null) {
            synchronized (TaskExecutorFacade.class) {
                try {
                    if (instance == null) {
                        instance = new TaskExecutorFacade();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return instance;
    }

    private TaskExecutor getTaskExecutor(int i, int i2, String str, String str2) {
        TaskExecutor taskExecutor;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1665889738")) {
            return (TaskExecutor) iSurgeon.surgeon$dispatch("-1665889738", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), str, str2});
        }
        String strGenerate = KeyGenerator.generate(Integer.valueOf(i), Integer.valueOf(i2), str, str2);
        TaskExecutor taskExecutor2 = this.taskExecutorMap.get(strGenerate);
        if (taskExecutor2 != null) {
            return taskExecutor2;
        }
        synchronized (TaskExecutorFacade.class) {
            try {
                taskExecutor = this.taskExecutorMap.get(strGenerate);
                if (taskExecutor == null) {
                    TaskExecutor taskExecutor3 = new TaskExecutor(i, i2, str, str2, this.taskFactoryPluginManager);
                    this.taskExecutorMap.put(strGenerate, taskExecutor3);
                    taskExecutor = taskExecutor3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return taskExecutor;
    }

    @Deprecated
    public void execute(int i, int i2, String str, String str2, List<BizModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "854718154")) {
            iSurgeon.surgeon$dispatch("854718154", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), str, str2, list});
        } else {
            execute(i, i2, str, str2, list, false, "", SyncReqScene.UNKNOWN, null);
        }
    }

    public void registerTaskFactory(BaseTaskFactory baseTaskFactory) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1304102327")) {
            iSurgeon.surgeon$dispatch("-1304102327", new Object[]{this, baseTaskFactory});
        } else {
            this.taskFactoryPluginManager.registerTaskFactory(baseTaskFactory);
        }
    }

    public void execute(int i, int i2, String str, String str2, List<BizModel> list, boolean z, String str3, SyncReqScene syncReqScene, @Nullable SyncContext syncContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-983695905")) {
            iSurgeon.surgeon$dispatch("-983695905", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), str, str2, list, Boolean.valueOf(z), str3, syncReqScene, syncContext});
        } else if (!TextUtils.isEmpty(str2)) {
            getTaskExecutor(i, i2, str, str2).execute(list, z, str3, syncReqScene, syncContext);
        } else if (Env.isDebug()) {
            throw new RuntimeException("syncDataType is null");
        }
    }
}
