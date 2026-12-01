package com.taobao.pexode;

import android.graphics.BitmapFactory;
import com.taobao.accs.data.Message;
import com.taobao.pexode.common.DegradeEventListener;
import com.taobao.pexode.entity.IncrementalStaging;
import com.taobao.tcommon.core.BytesPool;
import com.taobao.tcommon.log.FLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DecodeHelper implements DegradeEventListener {
    private static final int THRESHOLD_OF_NO_ASHMEM_FOREVER = 8;
    private static final int THRESHOLD_OF_NO_IN_BITMAP_FOREVER = 8;
    private static final int THRESHOLD_OF_SYSTEM_FOREVER = 8;
    private BytesPool bytesPool;
    public boolean forcedDegrade2NoAshmem;
    public boolean forcedDegrade2NoInBitmap;
    int historyOfDegrade2NoAshmem;
    int historyOfDegrade2NoInBitmap;
    int historyOfDegrade2System;

    public static class Singleton {
        private static final DecodeHelper INSTANCE = new DecodeHelper();

        private Singleton() {
        }
    }

    private int calculateNewBinary(int i12, boolean z12) {
        return ((i12 << 1) + (z12 ? 1 : 0)) & Message.EXT_HEADER_VALUE_MAX_LEN;
    }

    public static boolean cancelledInOptions(PexodeOptions pexodeOptions) {
        return pexodeOptions.cancelled;
    }

    private int countBinaryBit(int i12) {
        int i13 = (i12 - ((i12 >> 1) & (-613566757))) - ((i12 >> 2) & 1227133513);
        return ((-954437177) & (i13 + (i13 >> 3))) % 63;
    }

    public static IncrementalStaging getIncrementalStaging(PexodeOptions pexodeOptions) {
        return pexodeOptions.mIncrementalStaging;
    }

    public static int getLastSampleSizeInOptions(PexodeOptions pexodeOptions) {
        return pexodeOptions.lastSampleSize;
    }

    public static DecodeHelper instance() {
        return Singleton.INSTANCE;
    }

    public static boolean resultEnd(PexodeResult pexodeResult, PexodeOptions pexodeOptions) {
        return pexodeOptions.cancelled || resultOK(pexodeResult, pexodeOptions);
    }

    public static boolean resultOK(PexodeResult pexodeResult, PexodeOptions pexodeOptions) {
        if (pexodeOptions.justDecodeBounds && pexodeOptions.isSizeAvailable()) {
            return true;
        }
        if (pexodeOptions.incrementalDecode && pexodeOptions.mIncrementalStaging != null) {
            return true;
        }
        if (pexodeResult != null) {
            return (pexodeResult.bitmap == null && pexodeResult.animated == null) ? false : true;
        }
        return false;
    }

    public static void setIncrementalStaging(PexodeOptions pexodeOptions, IncrementalStaging incrementalStaging) {
        pexodeOptions.mIncrementalStaging = incrementalStaging;
    }

    public static void setLastSampleSizeInOptions(PexodeOptions pexodeOptions, int i12) {
        pexodeOptions.lastSampleSize = i12;
    }

    public static void setUponSysOptions(PexodeOptions pexodeOptions, BitmapFactory.Options options) {
        pexodeOptions.setUponSysOptions(options);
    }

    public byte[] offerBytes(int i12) {
        BytesPool bytesPool = this.bytesPool;
        byte[] bArrOffer = bytesPool != null ? bytesPool.offer(i12) : null;
        return bArrOffer == null ? new byte[i12] : bArrOffer;
    }

    @Override // com.taobao.pexode.common.DegradeEventListener
    public synchronized void onDegraded2NoAshmem(boolean z12) {
        if (!this.forcedDegrade2NoAshmem) {
            int iCalculateNewBinary = calculateNewBinary(this.historyOfDegrade2NoAshmem, z12);
            this.historyOfDegrade2NoAshmem = iCalculateNewBinary;
            if (countBinaryBit(iCalculateNewBinary) >= 8) {
                this.forcedDegrade2NoAshmem = true;
                FLog.w(Pexode.TAG, "auto degrading to no ashmem, history=%d", Integer.valueOf(this.historyOfDegrade2NoAshmem));
                Pexode.ForcedDegradationListener forcedDegradationListener = Pexode.getForcedDegradationListener();
                if (forcedDegradationListener != null) {
                    forcedDegradationListener.onForcedDegrade2NoAshmem();
                }
            }
        }
    }

    @Override // com.taobao.pexode.common.DegradeEventListener
    public synchronized void onDegraded2NoInBitmap(boolean z12) {
        if (!this.forcedDegrade2NoInBitmap) {
            int iCalculateNewBinary = calculateNewBinary(this.historyOfDegrade2NoInBitmap, z12);
            this.historyOfDegrade2NoInBitmap = iCalculateNewBinary;
            if (countBinaryBit(iCalculateNewBinary) >= 8) {
                this.forcedDegrade2NoInBitmap = true;
                FLog.w(Pexode.TAG, "auto degrading to no inBitmap, history=%d", Integer.valueOf(this.historyOfDegrade2NoInBitmap));
                Pexode.ForcedDegradationListener forcedDegradationListener = Pexode.getForcedDegradationListener();
                if (forcedDegradationListener != null) {
                    forcedDegradationListener.onForcedDegrade2NoInBitmap();
                }
            }
        }
    }

    @Override // com.taobao.pexode.common.DegradeEventListener
    public synchronized void onDegraded2System(boolean z12) {
        if (!Pexode.isForcedDegrade2System()) {
            int iCalculateNewBinary = calculateNewBinary(this.historyOfDegrade2System, z12);
            this.historyOfDegrade2System = iCalculateNewBinary;
            if (countBinaryBit(iCalculateNewBinary) >= 8) {
                Pexode.forceDegrade2System(true);
                Pexode.ForcedDegradationListener forcedDegradationListener = Pexode.getForcedDegradationListener();
                if (forcedDegradationListener != null) {
                    forcedDegradationListener.onForcedDegrade2System();
                }
            }
        }
    }

    public void releaseBytes(byte[] bArr) {
        BytesPool bytesPool = this.bytesPool;
        if (bytesPool != null) {
            bytesPool.release(bArr);
        }
    }

    public void setBytesPool(BytesPool bytesPool) {
        this.bytesPool = bytesPool;
    }
}
