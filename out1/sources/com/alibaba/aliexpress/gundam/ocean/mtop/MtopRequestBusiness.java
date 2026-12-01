package com.alibaba.aliexpress.gundam.ocean.mtop;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import mtopsdk.mtop.common.MtopCacheEvent;
import mtopsdk.mtop.common.MtopCallback;
import mtopsdk.mtop.common.MtopFinishEvent;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class MtopRequestBusiness implements lc.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public enum MtopCallbackType {
        NONE,
        OnCached,
        OnFinished
    }

    public class MtopListenerImpl implements MtopCallback.MtopFinishListener, MtopCallback.MtopCacheListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public Boolean hasCallbackAlready = Boolean.FALSE;
        private MtopCallbackType lastCallbackType = MtopCallbackType.NONE;
        public MtopResponse mtopResponse;
        final /* synthetic */ MtopRequestBusiness this$0;
        public Boolean useCache;

        public MtopListenerImpl(MtopRequestBusiness mtopRequestBusiness, boolean z10) {
            this.useCache = Boolean.valueOf(z10);
        }

        public void onCached(MtopCacheEvent mtopCacheEvent, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1454177018")) {
                iSurgeon.surgeon$dispatch("-1454177018", new Object[]{this, mtopCacheEvent, obj});
                return;
            }
            l.e("Network.MtopRequestBusiness", "AsyncReq: [onCached]lastCallbackType: " + this.lastCallbackType, new Object[0]);
            if (!this.useCache.booleanValue()) {
                l.c("Network.MtopRequestBusiness", "AsyncReq: [onCached] don't use cache", new Object[0]);
                this.hasCallbackAlready = Boolean.FALSE;
                this.lastCallbackType = MtopCallbackType.NONE;
                this.mtopResponse = null;
                return;
            }
            if (this.hasCallbackAlready.booleanValue() && this.lastCallbackType == MtopCallbackType.OnFinished) {
                l.c("Network.MtopRequestBusiness", "AsyncReq: [onCached] hasCallbackAlready", new Object[0]);
                this.hasCallbackAlready = Boolean.FALSE;
                this.lastCallbackType = MtopCallbackType.NONE;
                this.mtopResponse = null;
                return;
            }
            this.mtopResponse = mtopCacheEvent.getMtopResponse();
            synchronized (this) {
                try {
                    try {
                        l.e("Network.MtopRequestBusiness", "AsyncReq: [onCached] notify[fromCache] " + this.mtopResponse.getSource(), new Object[0]);
                        notifyAll();
                        MtopCallbackType mtopCallbackType = this.lastCallbackType;
                        if (mtopCallbackType == MtopCallbackType.OnFinished || mtopCallbackType == MtopCallbackType.NONE) {
                            this.hasCallbackAlready = Boolean.TRUE;
                        }
                        this.lastCallbackType = MtopCallbackType.OnCached;
                    } catch (Exception unused) {
                        l.c("Network.MtopRequestBusiness", "AsyncReq: [onCached] notify error", new Object[0]);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void onFinished(MtopFinishEvent mtopFinishEvent, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "799832755")) {
                iSurgeon.surgeon$dispatch("799832755", new Object[]{this, mtopFinishEvent, obj});
                return;
            }
            l.e("Network.MtopRequestBusiness", "AsyncReq: [onFinished]lastCallbackType: " + this.lastCallbackType, new Object[0]);
            if (this.hasCallbackAlready.booleanValue() && this.lastCallbackType == MtopCallbackType.OnCached) {
                l.c("Network.MtopRequestBusiness", "AsyncReq: [onFinished] hasCallbackAlready", new Object[0]);
                this.hasCallbackAlready = Boolean.FALSE;
                this.lastCallbackType = MtopCallbackType.NONE;
                this.mtopResponse = null;
                return;
            }
            this.mtopResponse = mtopFinishEvent.getMtopResponse();
            synchronized (this) {
                try {
                    try {
                        l.e("Network.MtopRequestBusiness", "AsyncReq: [onFinished] notify from: " + this.mtopResponse.getSource(), new Object[0]);
                        notifyAll();
                        MtopCallbackType mtopCallbackType = this.lastCallbackType;
                        if (mtopCallbackType == MtopCallbackType.OnCached || mtopCallbackType == MtopCallbackType.NONE) {
                            this.hasCallbackAlready = Boolean.TRUE;
                        }
                        this.lastCallbackType = MtopCallbackType.OnFinished;
                    } catch (Exception unused) {
                        l.c("Network.MtopRequestBusiness", "AsyncReq: [onFinished] notify error", new Object[0]);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
