package com.taobao.phenix.intf;

import com.taobao.phenix.chain.PrefetchChainProducerSupplier;
import com.taobao.phenix.chain.PrefetchLastConsumer;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.entity.PrefetchImage;
import com.taobao.phenix.intf.event.IPhenixListener;
import com.taobao.phenix.intf.event.PrefetchEvent;
import com.taobao.phenix.request.ImageFlowMonitor;
import com.taobao.phenix.request.ImageRequest;
import com.taobao.phenix.strategy.ModuleStrategy;
import com.taobao.rxm.produce.Producer;
import com.taobao.tcommon.core.Preconditions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PrefetchCreator {
    public static final int MAX_PREFETCH_COUNT_ONCE = 100;
    private IPhenixListener<PrefetchEvent> mCompleteListener;
    private final PrefetchEvent mPrefetchEvent;
    private IPhenixListener<PrefetchEvent> mProgressListener;
    private final ModuleStrategy mStrategy;
    private List<String> mUrls;

    public PrefetchCreator(ModuleStrategy moduleStrategy, List<String> list) {
        Preconditions.checkNotNull(moduleStrategy, "module strategy for prefetch cannot be null");
        Preconditions.checkArgument(list != null && list.size() > 0, "Urls of prefetch cannot be empty");
        this.mStrategy = moduleStrategy;
        this.mUrls = list;
        PrefetchEvent prefetchEvent = new PrefetchEvent(new ArrayList(), new ArrayList());
        this.mPrefetchEvent = prefetchEvent;
        int size = this.mUrls.size();
        if (size > 100) {
            prefetchEvent.listOfFailed.addAll(this.mUrls.subList(100, size));
            this.mUrls = this.mUrls.subList(0, 100);
            UnitedLog.w("Prefetch", "fetch count exceed MAX_PREFETCH_COUNT_ONCE(%d), slice the part exceeding to list of failed", 100);
        }
        prefetchEvent.totalCount = this.mUrls.size();
    }

    private ImageRequest newRequest(String str) {
        ImageRequest imageRequest = new ImageRequest(str, Phenix.instance().getCacheKeyInspector(), Phenix.instance().isGenericTypeCheckEnabled());
        imageRequest.setModuleName(this.mStrategy.name);
        imageRequest.setSchedulePriority(1);
        imageRequest.setMemoryCachePriority(this.mStrategy.memoryCachePriority);
        imageRequest.setDiskCachePriority(this.mStrategy.diskCachePriority);
        imageRequest.allowSizeLevel(this.mStrategy.preloadWithSmall, 2);
        imageRequest.allowSizeLevel(this.mStrategy.scaleFromLarge, 4);
        return imageRequest;
    }

    public PrefetchCreator completeListener(IPhenixListener<PrefetchEvent> iPhenixListener) {
        this.mCompleteListener = iPhenixListener;
        return this;
    }

    public void fetch() {
        UnitedLog.d("Prefetch", "Start to prefetch with business=%s, total=%d", this.mStrategy.name, Integer.valueOf(this.mPrefetchEvent.totalCount));
        PrefetchChainProducerSupplier prefetchProducerSupplier = Phenix.instance().getPrefetchProducerSupplier();
        Producer<PrefetchImage, ImageRequest> producer = prefetchProducerSupplier.get();
        if (producer == null) {
            UnitedLog.e("Prefetch", "Cannot prefetch before Phenix.build() calling", new Object[0]);
            this.mPrefetchEvent.listOfFailed.addAll(this.mUrls);
            this.mCompleteListener.onHappen(this.mPrefetchEvent);
        } else {
            ImageFlowMonitor imageFlowMonitor = Phenix.instance().getImageFlowMonitor();
            Iterator<String> it = this.mUrls.iterator();
            while (it.hasNext()) {
                PrefetchLastConsumer prefetchLastConsumer = new PrefetchLastConsumer(newRequest(it.next()), this);
                prefetchLastConsumer.setMonitor(imageFlowMonitor);
                producer.produceResults(prefetchLastConsumer.consumeOn(prefetchProducerSupplier.getSchedulerSupplierUsedInProducer().forUiThread()));
            }
        }
    }

    public void onImageComplete(ImageRequest imageRequest, PrefetchImage prefetchImage, Throwable th) {
        if (prefetchImage != null) {
            this.mPrefetchEvent.listOfSucceeded.add(imageRequest.getPath());
            PrefetchEvent prefetchEvent = this.mPrefetchEvent;
            long j = prefetchEvent.completeSize;
            long j2 = prefetchImage.length;
            prefetchEvent.completeSize = (int) (j + j2);
            long j3 = prefetchEvent.downloadSize;
            boolean z = prefetchImage.fromDisk;
            if (z) {
                j2 = 0;
            }
            prefetchEvent.downloadSize = (int) (j3 + j2);
            prefetchEvent.downloadCount += !z ? 1 : 0;
        } else {
            this.mPrefetchEvent.listOfFailed.add(imageRequest.getPath());
            if (th != null) {
                this.mPrefetchEvent.listOfThrowable.add(th);
            }
        }
        PrefetchEvent prefetchEvent2 = this.mPrefetchEvent;
        prefetchEvent2.completeCount++;
        if (this.mProgressListener != null) {
            UnitedLog.d("Prefetch", "Progress on happen with business=%s, event=%s", this.mStrategy.name, prefetchEvent2);
            this.mProgressListener.onHappen(this.mPrefetchEvent);
        }
        if (this.mCompleteListener != null) {
            PrefetchEvent prefetchEvent3 = this.mPrefetchEvent;
            if (prefetchEvent3.completeCount == prefetchEvent3.totalCount) {
                prefetchEvent3.allSucceeded = prefetchEvent3.listOfFailed.size() == 0;
                UnitedLog.d("Prefetch", "Complete on happen with business=%s, event=%s", this.mStrategy.name, this.mPrefetchEvent);
                this.mCompleteListener.onHappen(this.mPrefetchEvent);
            }
        }
    }

    public PrefetchCreator progressListener(IPhenixListener<PrefetchEvent> iPhenixListener) {
        this.mProgressListener = iPhenixListener;
        return this;
    }
}
