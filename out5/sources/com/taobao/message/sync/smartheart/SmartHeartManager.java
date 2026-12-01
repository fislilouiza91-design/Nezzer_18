package com.taobao.message.sync.smartheart;

import androidx.core.app.q;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.sync.MessageSyncFacade;
import com.taobao.message.sync.constant.SyncConstants;
import com.taobao.tao.messagekit.core.Contants.ResultCode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SmartHeartManager implements OnSyncTaskCallBack {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "SmartHeartManager";
    private static SmartHeartManager mInstance;
    private int curSmartHeartFrequency = SyncConstants.SMART_HEARTBEAT_INIT_TIME;
    private int successCount = 0;
    private int continousFailcount = 0;
    private volatile boolean openSmartHeart = false;

    private SmartHeartManager() {
    }

    public static SmartHeartManager getInstance() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1806193605")) {
            return (SmartHeartManager) iSurgeon.surgeon$dispatch("-1806193605", new Object[0]);
        }
        if (mInstance == null) {
            synchronized (SmartHeartManager.class) {
                mInstance = new SmartHeartManager();
            }
        }
        return mInstance;
    }

    private int getSmartHeartFrequencyDecrease(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1209221615")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1209221615", new Object[]{this, Integer.valueOf(i)})).intValue();
        }
        int i2 = this.curSmartHeartFrequency;
        if (i2 <= 45000) {
            this.curSmartHeartFrequency = SyncConstants.SMART_HEARTBEAT_SMALLEST;
        } else {
            this.curSmartHeartFrequency = i2 + ResultCode.RESPONSE_SUCCESS;
        }
        return this.curSmartHeartFrequency;
    }

    private int getSmartHeartFrequencyIncrease(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "443498933")) {
            return ((Integer) iSurgeon.surgeon$dispatch("443498933", new Object[]{this, Integer.valueOf(i)})).intValue();
        }
        int i2 = this.curSmartHeartFrequency;
        if (i2 >= 270000) {
            this.curSmartHeartFrequency = SyncConstants.SMART_HEARTBEAT_BIGGEST;
            return SyncConstants.SMART_HEARTBEAT_BIGGEST;
        }
        int i3 = i2 + SyncConstants.SMART_HEARTBEAT_STEP;
        this.curSmartHeartFrequency = i3;
        return i3;
    }

    public void clearTag() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1233741663")) {
            iSurgeon.surgeon$dispatch("1233741663", new Object[]{this});
            return;
        }
        this.successCount = 0;
        this.continousFailcount = 0;
        this.curSmartHeartFrequency = SyncConstants.SMART_HEARTBEAT_INIT_TIME;
    }

    public boolean isOpenSmartHeart() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "787843647") ? ((Boolean) iSurgeon.surgeon$dispatch("787843647", new Object[]{this})).booleanValue() : this.openSmartHeart;
    }

    @Override // com.taobao.message.sync.smartheart.OnSyncTaskCallBack
    public void onError(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1189018066")) {
            iSurgeon.surgeon$dispatch("-1189018066", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        StringBuilder sbA = q.a(i, "onError() fromType:", " isOpenSmartHeart: ");
        sbA.append(isOpenSmartHeart());
        MessageLog.e(TAG, sbA.toString());
        if (this.openSmartHeart) {
            MessageLog.e(TAG, "onError() fromType:" + i);
            int i2 = this.continousFailcount + 1;
            this.continousFailcount = i2;
            this.successCount = 0;
            if (i2 > 3) {
                MessageSyncFacade.getInstance().getSmartHeartRrefreshHandler().scheduleSmartHeartBeatFrequency(45000L, 45000L);
            } else {
                long smartHeartFrequencyDecrease = getSmartHeartFrequencyDecrease(i2);
                MessageSyncFacade.getInstance().getSmartHeartRrefreshHandler().scheduleSmartHeartBeatFrequency(smartHeartFrequencyDecrease, smartHeartFrequencyDecrease);
            }
        }
    }

    @Override // com.taobao.message.sync.smartheart.OnSyncTaskCallBack
    public void onStart(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "647117704")) {
            iSurgeon.surgeon$dispatch("647117704", new Object[]{this, Integer.valueOf(i)});
        }
    }

    @Override // com.taobao.message.sync.smartheart.OnSyncTaskCallBack
    public void onSuccess(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "979329193")) {
            iSurgeon.surgeon$dispatch("979329193", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        StringBuilder sbA = q.a(i, "onSuccess() fromType:", " isOpenSmartHeart: ");
        sbA.append(isOpenSmartHeart());
        MessageLog.e(TAG, sbA.toString());
        if (this.openSmartHeart) {
            int i2 = this.successCount;
            int i3 = 1 + i2;
            this.successCount = i3;
            this.continousFailcount = 0;
            if (i3 <= 3) {
                MessageSyncFacade.getInstance().getSmartHeartRrefreshHandler().scheduleSmartHeartBeatFrequency(90000L, 90000L);
            } else {
                long smartHeartFrequencyIncrease = getSmartHeartFrequencyIncrease(i2 - 2);
                MessageSyncFacade.getInstance().getSmartHeartRrefreshHandler().scheduleSmartHeartBeatFrequency(smartHeartFrequencyIncrease, smartHeartFrequencyIncrease);
            }
        }
    }

    public void setOpenSmartHeart(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1608822975")) {
            iSurgeon.surgeon$dispatch("1608822975", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.openSmartHeart = z;
        }
    }
}
