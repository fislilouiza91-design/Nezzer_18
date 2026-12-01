package mtopsdk.mtop.common;

import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DefaultMtopListener extends DefaultMtopCallback implements MtopCallback$MtopCacheListener {
    private static final String TAG = "mtopsdk.DefaultMtopListener";

    @Override // mtopsdk.mtop.common.MtopCallback$MtopCacheListener
    public void onCached(MtopCacheEvent mtopCacheEvent, Object obj) {
        if (mtopCacheEvent == null || mtopCacheEvent.getMtopResponse() == null || !TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
            return;
        }
        TBSdkLog.b(TAG, mtopCacheEvent.seqNo, "[onCached]" + mtopCacheEvent.getMtopResponse().toString());
    }
}
