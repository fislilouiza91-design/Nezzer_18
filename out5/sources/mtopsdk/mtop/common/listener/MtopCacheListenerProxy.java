package mtopsdk.mtop.common.listener;

import mtopsdk.mtop.common.MtopCacheEvent;
import mtopsdk.mtop.common.MtopCallback$MtopCacheListener;
import mtopsdk.mtop.common.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MtopCacheListenerProxy extends MtopBaseListenerProxy implements MtopCallback$MtopCacheListener {
    private static final String TAG = "mtopsdk.MtopCacheListenerProxy";

    public MtopCacheListenerProxy(b bVar) {
        super(bVar);
    }

    @Override // mtopsdk.mtop.common.MtopCallback$MtopCacheListener
    public void onCached(MtopCacheEvent mtopCacheEvent, Object obj) {
        b bVar = this.listener;
        if (bVar instanceof MtopCallback$MtopCacheListener) {
            ((MtopCallback$MtopCacheListener) bVar).onCached(mtopCacheEvent, obj);
            this.isCached = true;
        }
    }
}
