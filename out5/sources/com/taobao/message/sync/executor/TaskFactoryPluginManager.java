package com.taobao.message.sync.executor;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.sync.executor.inter.BaseTask;
import com.taobao.message.sync.executor.inter.BaseTaskFactory;
import com.taobao.message.sync.util.SyncContext;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TaskFactoryPluginManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "TaskFactoryPluginManager";
    private List<BaseTaskFactory> taskFactories = new ArrayList();

    public List<BaseTask> getTasks(int i, int i2, String str, String str2, List<BizModel> list, @Nullable SyncContext syncContext) {
        List<BaseTask> listCreateTasks;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "231064126")) {
            return (List) iSurgeon.surgeon$dispatch("231064126", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), str, str2, list, syncContext});
        }
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        BaseTaskFactory baseTaskFactory = null;
        for (BizModel bizModel : list) {
            if (baseTaskFactory != null) {
                if (baseTaskFactory.isSupportType(i, i2, str, bizModel)) {
                    arrayList2.add(bizModel);
                } else {
                    List<BaseTask> listCreateTasks2 = baseTaskFactory.createTasks(arrayList2);
                    if (listCreateTasks2 != null && !listCreateTasks2.isEmpty()) {
                        for (BaseTask baseTask : listCreateTasks2) {
                            baseTask.setNamespace(i);
                            baseTask.setAccountType(i2);
                            baseTask.setAccountId(str);
                            baseTask.setSyncDataType(str2);
                            baseTask.setBizModels(arrayList2);
                            baseTask.setSyncContext(syncContext);
                        }
                        arrayList.addAll(listCreateTasks2);
                    }
                    arrayList2 = new ArrayList();
                    baseTaskFactory = null;
                }
            }
            for (BaseTaskFactory baseTaskFactory2 : this.taskFactories) {
                if (baseTaskFactory2.isSupportType(i, i2, str, bizModel)) {
                    baseTaskFactory = baseTaskFactory2;
                    break;
                }
            }
            if (baseTaskFactory != null) {
                arrayList2.add(bizModel);
            }
        }
        if (baseTaskFactory != null && !arrayList2.isEmpty() && (listCreateTasks = baseTaskFactory.createTasks(arrayList2)) != null && !listCreateTasks.isEmpty()) {
            for (BaseTask baseTask2 : listCreateTasks) {
                baseTask2.setNamespace(i);
                baseTask2.setAccountType(i2);
                baseTask2.setAccountId(str);
                baseTask2.setSyncDataType(str2);
                baseTask2.setBizModels(arrayList2);
                baseTask2.setSyncContext(syncContext);
            }
            arrayList.addAll(listCreateTasks);
        }
        return arrayList;
    }

    public void registerTaskFactory(BaseTaskFactory baseTaskFactory) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1320970292")) {
            iSurgeon.surgeon$dispatch("-1320970292", new Object[]{this, baseTaskFactory});
        } else {
            if (baseTaskFactory == null) {
                return;
            }
            this.taskFactories.add(baseTaskFactory);
        }
    }
}
