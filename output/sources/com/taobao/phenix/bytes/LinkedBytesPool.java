package com.taobao.phenix.bytes;

import com.taobao.phenix.common.UnitedLog;
import com.taobao.tcommon.core.BytesPool;
import com.taobao.tcommon.log.FLog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class LinkedBytesPool implements BytesPool {
    protected static final Comparator<byte[]> BUF_COMPARATOR = new Comparator<byte[]>() { // from class: com.taobao.phenix.bytes.LinkedBytesPool.1
        @Override // java.util.Comparator
        public int compare(byte[] bArr, byte[] bArr2) {
            return bArr.length - bArr2.length;
        }
    };
    private List<byte[]> mBuffersByLastUse = new LinkedList();
    private List<byte[]> mBuffersBySize = new ArrayList(64);
    private int mCurrentSize = 0;
    private int mEvicts;
    private int mHits;
    private int mMisses;
    private int mPuts;
    private int mSizeLimit;

    public LinkedBytesPool(int i12) {
        this.mSizeLimit = i12;
    }

    private void report() {
        if (FLog.isLoggable(3)) {
            UnitedLog.d("BytesPool", "%d/%d , puts:%d, misses:%d, hits:%d, evicts:%d", Integer.valueOf(this.mCurrentSize), Integer.valueOf(this.mSizeLimit), Integer.valueOf(this.mPuts), Integer.valueOf(this.mMisses), Integer.valueOf(this.mHits), Integer.valueOf(this.mEvicts));
        }
    }

    private synchronized void trim(int i12) {
        while (this.mCurrentSize > i12) {
            byte[] bArrRemove = this.mBuffersByLastUse.remove(0);
            this.mBuffersBySize.remove(bArrRemove);
            this.mCurrentSize -= bArrRemove.length;
            this.mEvicts++;
        }
    }

    @Override // com.taobao.tcommon.core.BytesPool
    public void clear() {
        trim(0);
    }

    @Override // com.taobao.tcommon.core.BytesPool
    public synchronized byte[] offer(int i12) {
        for (int i13 = 0; i13 < this.mBuffersBySize.size(); i13++) {
            byte[] bArr = this.mBuffersBySize.get(i13);
            if (bArr.length >= i12) {
                this.mCurrentSize -= bArr.length;
                this.mBuffersBySize.remove(i13);
                this.mBuffersByLastUse.remove(bArr);
                this.mHits++;
                UnitedLog.d("BytesPool", "success get buffer from pool, request=%d, result=%d", Integer.valueOf(i12), Integer.valueOf(bArr.length));
                report();
                return bArr;
            }
        }
        this.mMisses++;
        UnitedLog.d("BytesPool", "failed get buffer from pool, request=%d", Integer.valueOf(i12));
        report();
        return new byte[i12];
    }

    @Override // com.taobao.tcommon.core.BytesPool
    public synchronized byte[] offerMaxAvailable() {
        byte[] bArrRemove;
        try {
            if (this.mBuffersBySize.size() > 0) {
                List<byte[]> list = this.mBuffersBySize;
                bArrRemove = list.remove(list.size() - 1);
                this.mCurrentSize -= bArrRemove.length;
                this.mBuffersByLastUse.remove(bArrRemove);
                this.mHits++;
                UnitedLog.d("BytesPool", "offer available max successfully from pool, result=%d", Integer.valueOf(bArrRemove.length));
                report();
            } else {
                this.mMisses++;
                UnitedLog.d("BytesPool", "offer available max failed from pool, the linked list is empty", new Object[0]);
                report();
                bArrRemove = new byte[32768];
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return bArrRemove;
    }

    @Override // com.taobao.tcommon.core.BytesPool
    public synchronized void release(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length <= this.mSizeLimit && !this.mBuffersByLastUse.contains(bArr)) {
                this.mPuts++;
                this.mBuffersByLastUse.add(bArr);
                int iBinarySearch = Collections.binarySearch(this.mBuffersBySize, bArr, BUF_COMPARATOR);
                if (iBinarySearch < 0) {
                    iBinarySearch = (-iBinarySearch) - 1;
                }
                this.mBuffersBySize.add(iBinarySearch, bArr);
                this.mCurrentSize += bArr.length;
                trim(this.mSizeLimit);
                UnitedLog.d("BytesPool", "release a buffer into pool, length=%d", Integer.valueOf(bArr.length));
            }
        }
    }

    @Override // com.taobao.tcommon.core.BytesPool
    public synchronized void resize(int i12) {
        this.mSizeLimit = i12;
    }
}
