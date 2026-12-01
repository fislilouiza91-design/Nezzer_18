package com.taobao.phenix.builder;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import com.taobao.phenix.bytes.LinkedBytesPool;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.intf.Phenix;
import com.taobao.tcommon.core.BytesPool;
import com.taobao.tcommon.core.Preconditions;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class BytesPoolBuilder implements Builder<BytesPool> {
    private BytesPool mBytesPool;
    private ComponentCallbacks2 mComponentCallbacks;
    private boolean mHaveBuilt;
    private Integer mMaxSize;

    private BytesPool registerComponentCallbacks(final BytesPool bytesPool) {
        Context contextApplicationContext = Phenix.instance().applicationContext();
        if (contextApplicationContext != null) {
            ComponentCallbacks2 componentCallbacks2 = new ComponentCallbacks2() { // from class: com.taobao.phenix.builder.BytesPoolBuilder.1
                @Override // android.content.ComponentCallbacks
                public void onConfigurationChanged(Configuration configuration) {
                }

                @Override // android.content.ComponentCallbacks
                public void onLowMemory() {
                }

                @Override // android.content.ComponentCallbacks2
                public void onTrimMemory(int i) {
                    UnitedLog.d("BytesPool", "ComponentCallbacks2 onTrimMemory, level=%d", Integer.valueOf(i));
                    if (i >= 60) {
                        bytesPool.clear();
                        UnitedLog.w("BytesPool", "clear all at TRIM_MEMORY_MODERATE", new Object[0]);
                    }
                }
            };
            this.mComponentCallbacks = componentCallbacks2;
            contextApplicationContext.registerComponentCallbacks(componentCallbacks2);
        }
        return bytesPool;
    }

    public void finalize() {
        ComponentCallbacks2 componentCallbacks2;
        ComponentCallbacks2 componentCallbacks3;
        try {
            super.finalize();
            Context contextApplicationContext = Phenix.instance().applicationContext();
            if (contextApplicationContext == null || (componentCallbacks3 = this.mComponentCallbacks) == null) {
                return;
            }
            contextApplicationContext.unregisterComponentCallbacks(componentCallbacks3);
        } catch (Throwable unused) {
            Context contextApplicationContext2 = Phenix.instance().applicationContext();
            if (contextApplicationContext2 == null || (componentCallbacks2 = this.mComponentCallbacks) == null) {
                return;
            }
            contextApplicationContext2.unregisterComponentCallbacks(componentCallbacks2);
        }
    }

    public BytesPoolBuilder maxSize(Integer num) {
        Preconditions.checkState(!this.mHaveBuilt, "BytesPoolBuilder has been built, not allow maxSize() now");
        this.mMaxSize = num;
        return this;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.taobao.phenix.builder.Builder
    public synchronized BytesPool build() {
        if (this.mHaveBuilt) {
            return this.mBytesPool;
        }
        this.mHaveBuilt = true;
        BytesPool bytesPool = this.mBytesPool;
        if (bytesPool == null) {
            Integer num = this.mMaxSize;
            this.mBytesPool = new LinkedBytesPool(num != null ? num.intValue() : 1048576);
        } else {
            Integer num2 = this.mMaxSize;
            if (num2 != null) {
                bytesPool.resize(num2.intValue());
            }
        }
        return registerComponentCallbacks(this.mBytesPool);
    }

    @Override // com.taobao.phenix.builder.Builder
    public BytesPoolBuilder with(BytesPool bytesPool) {
        Preconditions.checkState(!this.mHaveBuilt, "BytesPoolBuilder has been built, not allow with() now");
        this.mBytesPool = bytesPool;
        return this;
    }
}
