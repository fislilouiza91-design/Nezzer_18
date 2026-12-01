package com.taobao.metrickit.event.instrument;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.app.k;
import androidx.core.app.l;
import androidx.core.app.m;
import com.taobao.metrickit.context.MetricContext;
import com.taobao.metrickit.context.Switcher;
import com.taobao.metrickit.event.EventSource;
import com.taobao.process.interaction.ipc.IpcMessageConstants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import m1.o0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class BluetoothLeScannerProxy extends EventSource {
    private static final String TAG = "MetricKit.BluetoothLeScannerProxy";
    private static BluetoothLeScannerProxy sProxy;

    public BluetoothLeScannerProxy(@NonNull Handler handler) {
        super(handler);
    }

    private static void dispatch(int i, @NonNull Map<String, ?> map) {
        if (sProxy == null || !Switcher.isSwitchOn(Switcher.SWITCH_BLUETOOTH_LE_SCANNER_PROXY_EVENT)) {
            return;
        }
        sProxy.dispatchEvent(i, map);
    }

    @RequiresApi(api = 21)
    @SuppressLint({"MissingPermission"})
    public static void startScan(BluetoothLeScanner bluetoothLeScanner, ScanCallback scanCallback) {
        if (Switcher.isSwitchOn(Switcher.SWITCH_BLUETOOTH_LE_SCANNER_PROXY_EVENT)) {
            HashMap map = new HashMap();
            map.put("uniqueKey", Integer.toHexString(System.identityHashCode(scanCallback)));
            map.put("callback", scanCallback.getClass().getName());
            map.put(IpcMessageConstants.EXTRA_START_TIME, Long.valueOf(SystemClock.uptimeMillis()));
            dispatch(31, map);
        }
        bluetoothLeScanner.startScan(scanCallback);
    }

    @RequiresApi(api = 21)
    @SuppressLint({"MissingPermission"})
    public static void stopScan(BluetoothLeScanner bluetoothLeScanner, ScanCallback scanCallback) {
        if (Switcher.isSwitchOn(Switcher.SWITCH_BLUETOOTH_LE_SCANNER_PROXY_EVENT)) {
            HashMap map = new HashMap();
            map.put("uniqueKey", Integer.toHexString(System.identityHashCode(scanCallback)));
            map.put("callback", scanCallback.getClass().getName());
            map.put("endTime", Long.valueOf(SystemClock.uptimeMillis()));
            dispatch(32, map);
        }
        bluetoothLeScanner.stopScan(scanCallback);
    }

    @Override // com.taobao.metrickit.event.EventSource
    @NonNull
    public int[] dispatchTypes() {
        return new int[]{31, 32};
    }

    @Override // com.taobao.metrickit.event.EventSource
    @NonNull
    public String geTag() {
        return Switcher.SWITCH_BLUETOOTH_LE_SCANNER_PROXY_EVENT;
    }

    @Override // com.taobao.metrickit.event.EventSource
    public void onStart(MetricContext metricContext) {
        sProxy = this;
    }

    @Override // com.taobao.metrickit.event.EventSource
    public void onStop() {
        sProxy = null;
    }

    @SuppressLint({"MissingPermission", "NewApi"})
    public static void startScan(BluetoothLeScanner bluetoothLeScanner, List<ScanFilter> list, ScanSettings scanSettings, ScanCallback scanCallback) {
        if (Switcher.isSwitchOn(Switcher.SWITCH_BLUETOOTH_LE_SCANNER_PROXY_EVENT)) {
            HashMap map = new HashMap();
            map.put("uniqueKey", Integer.toHexString(System.identityHashCode(scanCallback)));
            map.put("filters", list.toString());
            map.put("callback", scanCallback.getClass().getName());
            map.put(IpcMessageConstants.EXTRA_START_TIME, Long.valueOf(SystemClock.uptimeMillis()));
            dispatch(31, map);
        }
        bluetoothLeScanner.startScan(list, scanSettings, scanCallback);
    }

    @RequiresApi(api = 26)
    @SuppressLint({"MissingPermission"})
    public static void stopScan(BluetoothLeScanner bluetoothLeScanner, PendingIntent pendingIntent) {
        if (Switcher.isSwitchOn(Switcher.SWITCH_BLUETOOTH_LE_SCANNER_PROXY_EVENT)) {
            HashMap map = new HashMap();
            map.put("uniqueKey", Integer.toHexString(System.identityHashCode(pendingIntent)));
            map.put("callbackIntent", pendingIntent.toString());
            map.put("endTime", Long.valueOf(SystemClock.uptimeMillis()));
            dispatch(32, map);
        }
        o0.a(bluetoothLeScanner, pendingIntent);
    }

    @RequiresApi(api = 26)
    @SuppressLint({"MissingPermission"})
    public static int startScan(BluetoothLeScanner bluetoothLeScanner, List<ScanFilter> list, ScanSettings scanSettings, PendingIntent pendingIntent) {
        if (Switcher.isSwitchOn(Switcher.SWITCH_BLUETOOTH_LE_SCANNER_PROXY_EVENT)) {
            HashMap map = new HashMap();
            map.put("uniqueKey", Integer.toHexString(System.identityHashCode(pendingIntent)));
            map.put("filters", list.toString());
            map.put("scanMode", Integer.valueOf(scanSettings.getScanMode()));
            map.put("callbackType", Integer.valueOf(scanSettings.getCallbackType()));
            map.put("reportDelayMillis", Long.valueOf(scanSettings.getReportDelayMillis()));
            map.put("legacy", Boolean.valueOf(k.b(scanSettings)));
            map.put("phy", Integer.valueOf(l.a(scanSettings)));
            map.put("callbackIntent", pendingIntent.toString());
            map.put(IpcMessageConstants.EXTRA_START_TIME, Long.valueOf(SystemClock.uptimeMillis()));
            dispatch(31, map);
        }
        return m.a(bluetoothLeScanner, list, scanSettings, pendingIntent);
    }
}
