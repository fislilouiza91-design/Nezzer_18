package com.ahe.android.hybridengine.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEPools {

    public interface AHEPool<T extends AHEPoolItem> {
        @Nullable
        T acquire();

        @Nullable
        T acquire(Object obj);

        boolean release(@NonNull T t7);
    }

    public interface AHEPoolItem {
        Object getKey();
    }

    private AHEPools() {
    }

    public static class AHESynchronizedPool<T extends AHEPoolItem> extends AHESimplePool<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private final Object mLock;

        public AHESynchronizedPool(int i10) {
            super(i10);
            this.mLock = new Object();
        }

        @Override // com.ahe.android.hybridengine.model.AHEPools.AHESimplePool, com.ahe.android.hybridengine.model.AHEPools.AHEPool
        public T acquire() {
            T t7;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-920240797")) {
                return (T) iSurgeon.surgeon$dispatch("-920240797", new Object[]{this});
            }
            synchronized (this.mLock) {
                t7 = (T) super.acquire();
            }
            return t7;
        }

        @Override // com.ahe.android.hybridengine.model.AHEPools.AHESimplePool, com.ahe.android.hybridengine.model.AHEPools.AHEPool
        public boolean release(@NonNull T t7) {
            boolean zRelease;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2053401424")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("2053401424", new Object[]{this, t7})).booleanValue();
            }
            synchronized (this.mLock) {
                zRelease = super.release(t7);
            }
            return zRelease;
        }

        @Override // com.ahe.android.hybridengine.model.AHEPools.AHESimplePool, com.ahe.android.hybridengine.model.AHEPools.AHEPool
        public T acquire(Object obj) {
            T t7;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-173459905")) {
                return (T) iSurgeon.surgeon$dispatch("-173459905", new Object[]{this, obj});
            }
            synchronized (this.mLock) {
                t7 = (T) super.acquire(obj);
            }
            return t7;
        }
    }

    public static class AHESimplePool<T extends AHEPoolItem> implements AHEPool<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private int mMaxPoolSize;
        private final ArrayList<T> mPool;
        private int mPoolSize;

        public AHESimplePool(int i10) {
            if (i10 <= 0) {
                throw new IllegalArgumentException("The max pool size must be > 0");
            }
            this.mMaxPoolSize = i10;
            this.mPool = new ArrayList<>(i10);
        }

        private boolean isInPool(@NonNull T t7) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1198667212")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1198667212", new Object[]{this, t7})).booleanValue();
            }
            for (int i10 = 0; i10 < this.mPoolSize; i10++) {
                if (this.mPool.get(i10) == t7) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.ahe.android.hybridengine.model.AHEPools.AHEPool
        public T acquire() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-834530047")) {
                return (T) iSurgeon.surgeon$dispatch("-834530047", new Object[]{this});
            }
            int i10 = this.mPoolSize;
            if (i10 <= 0) {
                return null;
            }
            T t7 = this.mPool.get(i10 - 1);
            this.mPool.remove(t7);
            this.mPoolSize--;
            return t7;
        }

        @Override // com.ahe.android.hybridengine.model.AHEPools.AHEPool
        public boolean release(@NonNull T t7) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "415467378")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("415467378", new Object[]{this, t7})).booleanValue();
            }
            if (isInPool(t7) || this.mPoolSize >= this.mMaxPoolSize) {
                return false;
            }
            this.mPool.add(t7);
            this.mPoolSize++;
            return true;
        }

        @Override // com.ahe.android.hybridengine.model.AHEPools.AHEPool
        public T acquire(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "289776221")) {
                return (T) iSurgeon.surgeon$dispatch("289776221", new Object[]{this, obj});
            }
            if (this.mPoolSize <= 0) {
                return null;
            }
            for (T t7 : this.mPool) {
                if (t7.getKey() == obj) {
                    this.mPool.remove(t7);
                    this.mPoolSize--;
                    return t7;
                }
            }
            return null;
        }
    }
}
