package com.taobao.aranger.mit;

import androidx.appcompat.view.menu.a;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.taobao.aranger.logs.IPCLog;
import com.taobao.aranger.utils.IPCThreadCaller;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class IPCMonitor {
    private static final String MODULE_NAME = "ARanger";
    private static final String TAG = "IPCMonitor";
    private static boolean isAppMonitorValid = true;

    public static class IpcState {
        private static final String DIMENSION_DEGRADE = "degrade";
        private static final String DIMENSION_METHOD_NAME = "methodName";
        private static final String DIMENSION_RESULT = "result";
        private static final String DIMENSION_SERVICE_NAME = "serviceName";
        private static final String DIMENSION_TYPE = "type";
        private static final String MEASURE_COST_TIME = "costTime";
        private static final String MEASURE_DATA_SIZE = "dataSize";
        private static final String MEASURE_INVOKE_TIME = "invokeTime";
        private static final String MONITOR_POINT = "ipcState";
        private static boolean isRegistered = false;
        private long costTime;
        private long dataSize;
        private int degrade;
        private long invokeTime;
        private String methodName;
        private int result;
        private String serviceName;
        private int type;

        public IpcState(int i12) {
            this.type = i12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean register() {
            if (!IPCMonitor.isAppMonitorValid) {
                return false;
            }
            synchronized (this) {
                if (isRegistered) {
                    return true;
                }
                try {
                    DimensionSet dimensionSetCreate = DimensionSet.create();
                    dimensionSetCreate.addDimension("type");
                    dimensionSetCreate.addDimension(DIMENSION_DEGRADE);
                    dimensionSetCreate.addDimension("result");
                    dimensionSetCreate.addDimension(DIMENSION_SERVICE_NAME);
                    dimensionSetCreate.addDimension(DIMENSION_METHOD_NAME);
                    MeasureSet measureSetCreate = MeasureSet.create();
                    measureSetCreate.addMeasure("costTime");
                    measureSetCreate.addMeasure(MEASURE_INVOKE_TIME);
                    measureSetCreate.addMeasure(MEASURE_DATA_SIZE);
                    AppMonitor.register(IPCMonitor.MODULE_NAME, MONITOR_POINT, measureSetCreate, dimensionSetCreate, true);
                    isRegistered = true;
                } catch (Exception e12) {
                    IPCLog.e(IPCMonitor.TAG, "[register][AppMonitor register]", e12, new Object[0]);
                }
                return isRegistered;
            }
        }

        public void commit() {
            if (IPCMonitor.isAppMonitorValid) {
                IPCThreadCaller.post(false, true, new Runnable() { // from class: com.taobao.aranger.mit.IPCMonitor.IpcState.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (IpcState.this.register()) {
                            IPCLog.i(IPCMonitor.TAG, "[commit]", "IpcState", IpcState.this.toString());
                            try {
                                DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
                                dimensionValueSetCreate.setValue("type", String.valueOf(IpcState.this.type));
                                dimensionValueSetCreate.setValue(IpcState.DIMENSION_DEGRADE, String.valueOf(IpcState.this.degrade));
                                dimensionValueSetCreate.setValue("result", String.valueOf(IpcState.this.result));
                                dimensionValueSetCreate.setValue(IpcState.DIMENSION_SERVICE_NAME, IpcState.this.serviceName);
                                dimensionValueSetCreate.setValue(IpcState.DIMENSION_METHOD_NAME, IpcState.this.methodName);
                                MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
                                measureValueSetCreate.setValue("costTime", IpcState.this.costTime);
                                measureValueSetCreate.setValue(IpcState.MEASURE_INVOKE_TIME, IpcState.this.invokeTime);
                                measureValueSetCreate.setValue(IpcState.MEASURE_DATA_SIZE, IpcState.this.dataSize);
                                AppMonitor.Stat.commit(IPCMonitor.MODULE_NAME, IpcState.MONITOR_POINT, dimensionValueSetCreate, measureValueSetCreate);
                            } catch (Exception e12) {
                                IPCLog.e(IPCMonitor.TAG, "[commit][AppMonitor Stat commit]", e12, new Object[0]);
                            }
                        }
                    }
                });
            }
        }

        public void setCostTime(long j12) {
            this.costTime = j12;
        }

        public void setDataSize(long j12) {
            this.dataSize = j12;
        }

        public void setDegrade(boolean z12) {
            this.degrade = z12 ? 1 : 0;
        }

        public void setInvokeTime(long j12) {
            this.invokeTime = j12;
        }

        public void setMethodName(String str) {
            this.methodName = str;
        }

        public void setResult(int i12) {
            this.result = i12;
        }

        public void setServiceName(String str) {
            this.serviceName = str;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("IpcState{serviceName='");
            sb2.append(this.serviceName);
            sb2.append("', methodName='");
            sb2.append(this.methodName);
            sb2.append("', type=");
            sb2.append(this.type);
            sb2.append(", result=");
            sb2.append(this.result);
            sb2.append(", degrade=");
            sb2.append(this.degrade);
            sb2.append(", costTime=");
            sb2.append(this.costTime);
            sb2.append(", invokeTime=");
            sb2.append(this.invokeTime);
            sb2.append(", dataSize=");
            return a.b(sb2, this.dataSize, '}');
        }
    }
}
