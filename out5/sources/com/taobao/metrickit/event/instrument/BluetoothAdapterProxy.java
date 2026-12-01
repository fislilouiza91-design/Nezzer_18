package com.taobao.metrickit.event.instrument;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.taobao.metrickit.context.MetricContext;
import com.taobao.metrickit.context.Switcher;
import com.taobao.metrickit.event.EventSource;
import com.taobao.metrickit.utils.StackUtil;
import com.taobao.process.interaction.ipc.IpcMessageConstants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class BluetoothAdapterProxy extends EventSource {
    private static final String TAG = "MetricKit.BluetoothAdapterProxy";
    private static BluetoothAdapterProxy sProxy;

    public BluetoothAdapterProxy(@NonNull Handler handler) {
        super(handler);
    }

    @SuppressLint({"MissingPermission"})
    public static boolean cancelDiscovery(BluetoothAdapter bluetoothAdapter) {
        if (Switcher.isSwitchOn(Switcher.SWITCH_BLUETOOTH_ADAPTER_PROXY_EVENT)) {
            HashMap map = new HashMap();
            map.put("endTime", Long.valueOf(SystemClock.uptimeMillis()));
            map.put("caller", StackUtil.callerClass());
            dispatch(26, map);
        }
        return bluetoothAdapter.cancelDiscovery();
    }

    private static void dispatch(int i, @NonNull Map<String, ?> map) {
        if (sProxy == null || !Switcher.isSwitchOn(Switcher.SWITCH_BLUETOOTH_ADAPTER_PROXY_EVENT)) {
            return;
        }
        sProxy.dispatchEvent(i, map);
    }

    @SuppressLint({"MissingPermission"})
    public static boolean startDiscovery(BluetoothAdapter bluetoothAdapter) {
        if (Switcher.isSwitchOn(Switcher.SWITCH_BLUETOOTH_ADAPTER_PROXY_EVENT)) {
            HashMap map = new HashMap();
            map.put(IpcMessageConstants.EXTRA_START_TIME, Long.valueOf(SystemClock.uptimeMillis()));
            map.put("caller", StackUtil.callerClass());
            dispatch(25, map);
        }
        return bluetoothAdapter.startDiscovery();
    }

    @RequiresApi(api = 18)
    @SuppressLint({"MissingPermission"})
    public static boolean startLeScan(BluetoothAdapter bluetoothAdapter, BluetoothAdapter.LeScanCallback leScanCallback) {
        if (Switcher.isSwitchOn(Switcher.SWITCH_BLUETOOTH_ADAPTER_PROXY_EVENT)) {
            HashMap map = new HashMap();
            map.put("uniqueKey", Integer.toHexString(System.identityHashCode(leScanCallback)));
            map.put(IpcMessageConstants.EXTRA_START_TIME, Long.valueOf(SystemClock.uptimeMillis()));
            map.put("callback", leScanCallback.getClass().getName());
            dispatch(27, map);
        }
        return bluetoothAdapter.startLeScan(leScanCallback);
    }

    @RequiresApi(api = 18)
    @SuppressLint({"MissingPermission"})
    public static void stopLeScan(BluetoothAdapter bluetoothAdapter, BluetoothAdapter.LeScanCallback leScanCallback) {
        if (Switcher.isSwitchOn(Switcher.SWITCH_BLUETOOTH_ADAPTER_PROXY_EVENT)) {
            HashMap map = new HashMap();
            map.put("uniqueKey", Integer.toHexString(System.identityHashCode(leScanCallback)));
            map.put("endTime", Long.valueOf(SystemClock.uptimeMillis()));
            map.put("callback", leScanCallback.getClass().getName());
            dispatch(28, map);
        }
        bluetoothAdapter.stopLeScan(leScanCallback);
    }

    @Override // com.taobao.metrickit.event.EventSource
    @NonNull
    public int[] dispatchTypes() {
        return new int[]{25, 26, 27, 28};
    }

    @Override // com.taobao.metrickit.event.EventSource
    @NonNull
    public String geTag() {
        return Switcher.SWITCH_BLUETOOTH_ADAPTER_PROXY_EVENT;
    }

    @Override // com.taobao.metrickit.event.EventSource
    public void onStart(MetricContext metricContext) {
        sProxy = this;
    }

    @Override // com.taobao.metrickit.event.EventSource
    public void onStop() {
        sProxy = null;
    }

    @RequiresApi(api = 18)
    @SuppressLint({"MissingPermission"})
    public static boolean startLeScan(BluetoothAdapter bluetoothAdapter, UUID[] uuidArr, BluetoothAdapter.LeScanCallback leScanCallback) {
        if (Switcher.isSwitchOn(Switcher.SWITCH_BLUETOOTH_ADAPTER_PROXY_EVENT)) {
            HashMap map = new HashMap();
            map.put("uniqueKey", Integer.toHexString(System.identityHashCode(leScanCallback)));
            map.put("endTime", Long.valueOf(SystemClock.uptimeMillis()));
            map.put("callback", leScanCallback.getClass().getName());
            map.put("serviceUuids", Arrays.asList(uuidArr).toString());
            dispatch(27, map);
        }
        return bluetoothAdapter.startLeScan(uuidArr, leScanCallback);
    }
}
