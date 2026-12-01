package com.taobao.monitor.impl.processor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface IProcessor {

    public interface IProcessorLifeCycle {
        void processorOnEnd(IProcessor iProcessor);

        void processorOnStart(IProcessor iProcessor);
    }
}
