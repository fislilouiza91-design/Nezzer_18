package com.taobao.monitor.impl.trace;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ImageStageDispatcher extends AbsDispatcher<IImageStageListener> {

    public interface IImageStageListener {
        void onImageStage(int i12);
    }

    public void dispatchImageStage(final int i12) {
        foreach(new AbsDispatcher.ListenerCaller<IImageStageListener>() { // from class: com.taobao.monitor.impl.trace.ImageStageDispatcher.1
            @Override // com.taobao.monitor.impl.trace.AbsDispatcher.ListenerCaller
            public void callListener(IImageStageListener iImageStageListener) {
                iImageStageListener.onImageStage(i12);
            }
        });
    }
}
