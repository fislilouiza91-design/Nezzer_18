package com.taobao.monitor.impl.trace;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NetworkStageDispatcher extends AbsDispatcher<INetworkStageListener> {

    public interface INetworkStageListener {
        void onNetworkStage(int i12);
    }

    public void dispatchNetworkStage(final int i12) {
        foreach(new AbsDispatcher.ListenerCaller<INetworkStageListener>() { // from class: com.taobao.monitor.impl.trace.NetworkStageDispatcher.1
            @Override // com.taobao.monitor.impl.trace.AbsDispatcher.ListenerCaller
            public void callListener(INetworkStageListener iNetworkStageListener) {
                iNetworkStageListener.onNetworkStage(i12);
            }
        });
    }
}
