package com.taobao.message.platform.dataprovider.dataprocessor;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.listener.GetFinalResultCacheListener;
import com.taobao.message.common.inter.service.listener.GetResultCacheListener;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.common.inter.service.type.FetchType;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.core.BaseMsgRunnable;
import com.taobao.message.kit.core.Scheduler;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.platform.dataprovider.DataManager;
import com.taobao.message.platform.dataprovider.RefreshToAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class MsgBaseDataProcessor implements TaskObserver<List<ContentNode>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    protected DataManager mDataManager;
    protected GetResultListener<List<Code>, Void> mListener;
    private Scheduler mScheduler;
    protected List<Code> result;
    private final String TAG = getClass().getSimpleName();
    private String mIdentifier = ConfigManager.getInstance().getLoginAdapter().getIdentifier();

    public MsgBaseDataProcessor(DataManager dataManager, Scheduler scheduler, GetResultListener<List<Code>, Void> getResultListener) {
        this.mDataManager = dataManager;
        this.mScheduler = scheduler;
        this.mListener = getResultListener;
    }

    private List<Code> processData(List<ContentNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "800384347")) {
            return (List) iSurgeon.surgeon$dispatch("800384347", new Object[]{this, list});
        }
        addData(list, FetchType.FetchTypeOld);
        ArrayList arrayList = new ArrayList();
        this.mDataManager.sortData(list);
        Iterator<ContentNode> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getNodeCode());
        }
        return arrayList;
    }

    public boolean addData(List<ContentNode> list, FetchType fetchType) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "631472888") ? ((Boolean) iSurgeon.surgeon$dispatch("631472888", new Object[]{this, list, fetchType})).booleanValue() : this.mDataManager.addData(list, fetchType);
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
    public void onCompleted() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "829372200")) {
            iSurgeon.surgeon$dispatch("829372200", new Object[]{this});
        } else {
            MessageLog.e(this.TAG, "onCompleted:");
            this.mScheduler.run(new BaseMsgRunnable() { // from class: com.taobao.message.platform.dataprovider.dataprocessor.MsgBaseDataProcessor.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void execute() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "61810125")) {
                        iSurgeon2.surgeon$dispatch("61810125", new Object[]{this});
                    } else {
                        MsgBaseDataProcessor.this.mDataManager.notifyDataSetChanged(new RefreshToAdapter() { // from class: com.taobao.message.platform.dataprovider.dataprocessor.MsgBaseDataProcessor.2.1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            @Override // com.taobao.message.platform.dataprovider.RefreshToAdapter
                            public void notifyDataSetChanged() {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "375932086")) {
                                    iSurgeon3.surgeon$dispatch("375932086", new Object[]{this});
                                    return;
                                }
                                MsgBaseDataProcessor msgBaseDataProcessor = MsgBaseDataProcessor.this;
                                GetFinalResultCacheListener getFinalResultCacheListener = msgBaseDataProcessor.mListener;
                                if (getFinalResultCacheListener instanceof GetFinalResultCacheListener) {
                                    getFinalResultCacheListener.onFinalSuccess(msgBaseDataProcessor.result, (Object) null);
                                }
                            }
                        });
                    }
                }
            });
        }
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
    public void onError(String str, String str2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1634351365")) {
            iSurgeon.surgeon$dispatch("-1634351365", new Object[]{this, str, str2, obj});
        }
    }

    public void onProcessData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1989739398")) {
            iSurgeon.surgeon$dispatch("-1989739398", new Object[]{this});
        }
    }

    public List<Code> processLoadMoreLocal(List<ContentNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1030204703") ? (List) iSurgeon.surgeon$dispatch("-1030204703", new Object[]{this, list}) : processData(list);
    }

    public List<Code> processLoadMoreRemote(List<ContentNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "811037042") ? (List) iSurgeon.surgeon$dispatch("811037042", new Object[]{this, list}) : processData(list);
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
    public void onData(final List<ContentNode> list, final DataInfo dataInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1178611366")) {
            iSurgeon.surgeon$dispatch("1178611366", new Object[]{this, list, dataInfo});
        } else {
            if (list == null || list.isEmpty()) {
                return;
            }
            MessageLog.e(this.TAG, "onData");
            this.mScheduler.run(new BaseMsgRunnable() { // from class: com.taobao.message.platform.dataprovider.dataprocessor.MsgBaseDataProcessor.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void execute() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "355213132")) {
                        iSurgeon2.surgeon$dispatch("355213132", new Object[]{this});
                        return;
                    }
                    MessageLog.d(MsgBaseDataProcessor.this.TAG, "dataSize: " + list.size() + "desc: " + dataInfo.getSource());
                    MsgBaseDataProcessor.this.onProcessData();
                    ArrayList arrayList = new ArrayList(list);
                    if (dataInfo.getSource() == 0) {
                        MsgBaseDataProcessor msgBaseDataProcessor = MsgBaseDataProcessor.this;
                        msgBaseDataProcessor.result = msgBaseDataProcessor.processLoadMoreLocal(arrayList);
                    } else if (dataInfo.getSource() == 1) {
                        MsgBaseDataProcessor msgBaseDataProcessor2 = MsgBaseDataProcessor.this;
                        msgBaseDataProcessor2.result = msgBaseDataProcessor2.processLoadMoreRemote(arrayList);
                    } else if (dataInfo.getSource() == 2) {
                        MsgBaseDataProcessor.this.addData(arrayList, FetchType.FetchTypeOld);
                    }
                    MsgBaseDataProcessor.this.mDataManager.notifyDataSetChanged(new RefreshToAdapter() { // from class: com.taobao.message.platform.dataprovider.dataprocessor.MsgBaseDataProcessor.1.1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        @Override // com.taobao.message.platform.dataprovider.RefreshToAdapter
                        public void notifyDataSetChanged() {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "630668631")) {
                                iSurgeon3.surgeon$dispatch("630668631", new Object[]{this});
                                return;
                            }
                            if (dataInfo.getSource() == 0) {
                                MsgBaseDataProcessor msgBaseDataProcessor3 = MsgBaseDataProcessor.this;
                                GetResultCacheListener getResultCacheListener = msgBaseDataProcessor3.mListener;
                                if (getResultCacheListener instanceof GetResultCacheListener) {
                                    getResultCacheListener.onCache(msgBaseDataProcessor3.result, (Object) null);
                                }
                            }
                            MsgBaseDataProcessor msgBaseDataProcessor4 = MsgBaseDataProcessor.this;
                            if (msgBaseDataProcessor4.mListener != null) {
                                MessageLog.d(msgBaseDataProcessor4.TAG, "BaseDataProcessor call onData  ");
                                MsgBaseDataProcessor msgBaseDataProcessor5 = MsgBaseDataProcessor.this;
                                msgBaseDataProcessor5.mListener.onSuccess(msgBaseDataProcessor5.result, (Object) null);
                            }
                        }
                    });
                }
            });
        }
    }
}
