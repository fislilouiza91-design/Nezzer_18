package com.taobao.message.sync.executor.inter;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.sync.common.TaskContext;
import com.taobao.message.sync.common.filter.LoginDataProvider;
import com.taobao.message.sync.executor.BizModel;
import com.taobao.message.sync.util.SyncContext;
import com.taobao.message.sync.util.SyncReqScene;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class BaseTask implements LoginDataProvider {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    protected String accountId;
    protected int accountType;
    protected List<BizModel> bizModels;
    protected SyncReqScene mSyncReqScene;
    protected int namespace;
    protected boolean needBroadcast = false;

    @Nullable
    protected SyncContext syncContext;
    protected String syncDataType;
    protected String taskId;

    public abstract void execute(TaskContext taskContext);

    public String getAccountId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2099027672") ? (String) iSurgeon.surgeon$dispatch("2099027672", new Object[]{this}) : this.accountId;
    }

    @Override // com.taobao.message.sync.common.filter.LoginDataProvider
    public int getAccountType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1231075516") ? ((Integer) iSurgeon.surgeon$dispatch("1231075516", new Object[]{this})).intValue() : this.accountType;
    }

    public List<BizModel> getBizModels() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-599038860") ? (List) iSurgeon.surgeon$dispatch("-599038860", new Object[]{this}) : this.bizModels;
    }

    public long getMaxSyncId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-23032310")) {
            return ((Long) iSurgeon.surgeon$dispatch("-23032310", new Object[]{this})).longValue();
        }
        List<BizModel> list = this.bizModels;
        long syncId = -1;
        if (list != null && !list.isEmpty()) {
            for (BizModel bizModel : this.bizModels) {
                if (bizModel.getSyncId() > syncId) {
                    syncId = bizModel.getSyncId();
                }
            }
        }
        return syncId;
    }

    @Override // com.taobao.message.sync.common.filter.LoginDataProvider
    public int getNamespace() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-326847320") ? ((Integer) iSurgeon.surgeon$dispatch("-326847320", new Object[]{this})).intValue() : this.namespace;
    }

    public SyncReqScene getReqScene() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2108525376") ? (SyncReqScene) iSurgeon.surgeon$dispatch("-2108525376", new Object[]{this}) : this.mSyncReqScene;
    }

    @Nullable
    public SyncContext getSyncContext() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-305895703") ? (SyncContext) iSurgeon.surgeon$dispatch("-305895703", new Object[]{this}) : this.syncContext;
    }

    public String getSyncDataType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "170697477") ? (String) iSurgeon.surgeon$dispatch("170697477", new Object[]{this}) : this.syncDataType;
    }

    public List<Long> getSyncIds() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2009053812")) {
            return (List) iSurgeon.surgeon$dispatch("2009053812", new Object[]{this});
        }
        if (this.bizModels == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<BizModel> it = this.bizModels.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(it.next().getSyncId()));
        }
        return arrayList;
    }

    public String getTaskId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "972587142") ? (String) iSurgeon.surgeon$dispatch("972587142", new Object[]{this}) : this.taskId;
    }

    @Override // com.taobao.message.sync.common.filter.LoginDataProvider
    public String getUserId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-964911540") ? (String) iSurgeon.surgeon$dispatch("-964911540", new Object[]{this}) : String.valueOf(this.accountId);
    }

    public boolean isNeedBroadcast() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1652342771") ? ((Boolean) iSurgeon.surgeon$dispatch("1652342771", new Object[]{this})).booleanValue() : this.needBroadcast;
    }

    public void setAccountId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1319856482")) {
            iSurgeon.surgeon$dispatch("-1319856482", new Object[]{this, str});
        } else {
            this.accountId = str;
        }
    }

    public void setAccountType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "428698830")) {
            iSurgeon.surgeon$dispatch("428698830", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.accountType = i12;
        }
    }

    public void setBizModels(List<BizModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2101042320")) {
            iSurgeon.surgeon$dispatch("-2101042320", new Object[]{this, list});
        } else {
            this.bizModels = list;
        }
    }

    public void setNamespace(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "921221986")) {
            iSurgeon.surgeon$dispatch("921221986", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.namespace = i12;
        }
    }

    public void setNeedBroadcast(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "528212515")) {
            iSurgeon.surgeon$dispatch("528212515", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.needBroadcast = z12;
        }
    }

    public void setReqScene(SyncReqScene syncReqScene) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1846962492")) {
            iSurgeon.surgeon$dispatch("-1846962492", new Object[]{this, syncReqScene});
        } else {
            this.mSyncReqScene = syncReqScene;
        }
    }

    public void setSyncContext(@Nullable SyncContext syncContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "523737751")) {
            iSurgeon.surgeon$dispatch("523737751", new Object[]{this, syncContext});
        } else {
            this.syncContext = syncContext;
        }
    }

    public void setSyncDataType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1394535545")) {
            iSurgeon.surgeon$dispatch("1394535545", new Object[]{this, str});
        } else {
            this.syncDataType = str;
        }
    }

    public void setTaskId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1309661672")) {
            iSurgeon.surgeon$dispatch("-1309661672", new Object[]{this, str});
        } else {
            this.taskId = str;
        }
    }
}
