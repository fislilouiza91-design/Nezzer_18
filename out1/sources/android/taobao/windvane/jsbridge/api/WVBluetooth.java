package android.taobao.windvane.jsbridge.api;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.content.Context;
import android.os.Build;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.webview.h;
import android.text.TextUtils;
import android.util.Base64;
import c1.n;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVBluetooth extends WVApiPlugin {
    private static final String TAG = "WVBluetooth";
    private BluetoothAdapter mBTAdapter = null;
    private BluetoothGatt mBluetoothGatt = null;
    private WVCallBackContext mConnectCallback = null;
    private WVCallBackContext mReadValueCallback = null;
    private WVCallBackContext mWriteValueCallback = null;
    private BluetoothAdapter.LeScanCallback mLeScanCallback = null;
    private Set<String> mKnownDevices = new HashSet();
    private WVCallBackContext mGetServiceCallback = null;
    private int mCurrentConnectionState = -1;
    private final BluetoothGattCallback mGattCallback = new d();

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WVCallBackContext f480a;

        public a(WVCallBackContext wVCallBackContext) {
            this.f480a = wVCallBackContext;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f480a.error(android.taobao.windvane.jsbridge.api.a.b("msg", "HY_USER_DENIED"));
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WVCallBackContext f481a;

        public b(WVCallBackContext wVCallBackContext) {
            this.f481a = wVCallBackContext;
        }

        @Override // java.lang.Runnable
        public final void run() {
            WVResult wVResult = new WVResult();
            JSONObject jSONObject = new JSONObject();
            WVBluetooth wVBluetooth = WVBluetooth.this;
            BluetoothAdapter bluetoothAdapter = wVBluetooth.mBTAdapter;
            WVCallBackContext wVCallBackContext = this.f481a;
            if (bluetoothAdapter == null) {
                wVResult.addData("msg", "DEVICE_NOT_SUPPORT");
                wVCallBackContext.error(wVResult);
            } else {
                if (!wVBluetooth.mBTAdapter.isEnabled() && !wVBluetooth.mBTAdapter.enable()) {
                    wVResult.addData("msg", "BLUETOOTH_POWERED_OFF");
                    wVCallBackContext.error(wVResult);
                    return;
                }
                try {
                    jSONObject.put("state", "poweredOn");
                    wVResult.addData("value", jSONObject);
                    wVCallBackContext.success(wVResult);
                } catch (Throwable unused) {
                    wVCallBackContext.error();
                }
            }
        }
    }

    public class c implements BluetoothAdapter.LeScanCallback {
        public c() {
        }

        @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
        public final void onLeScan(BluetoothDevice bluetoothDevice, int i10, byte[] bArr) {
            WVBluetooth wVBluetooth = WVBluetooth.this;
            try {
                String address = bluetoothDevice.getAddress();
                if (wVBluetooth.mKnownDevices.contains(address)) {
                    return;
                }
                wVBluetooth.mKnownDevices.add(address);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(WVPluginManager.KEY_NAME, bluetoothDevice.getName());
                jSONObject.put("deviceId", bluetoothDevice.getAddress());
                ((WVApiPlugin) wVBluetooth).mWebView.fireEvent("WV.Event.WVBluetooth.discoverDevice", jSONObject.toString());
                bluetoothDevice.getName();
                bluetoothDevice.getAddress();
                n.f();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public class d extends BluetoothGattCallback {
        public d() {
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public final void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            WVBluetooth wVBluetooth = WVBluetooth.this;
            Objects.toString(bluetoothGattCharacteristic.getUuid());
            n.f();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("deviceId", wVBluetooth.mBluetoothGatt.getDevice().getAddress());
                jSONObject.put("serviceId", bluetoothGattCharacteristic.getService().getUuid().toString());
                jSONObject.put("characteristicId", bluetoothGattCharacteristic.getUuid().toString());
                jSONObject.put("value", Base64.encodeToString(bluetoothGattCharacteristic.getValue(), 2));
                ((WVApiPlugin) wVBluetooth).mWebView.fireEvent("WV.Event.WVBluetooth.characteristicValueChanged", jSONObject.toString());
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public final void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i10) {
            n.f();
            WVBluetooth wVBluetooth = WVBluetooth.this;
            if (wVBluetooth.mReadValueCallback != null) {
                WVResult wVResult = new WVResult();
                if (i10 == 0) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("value", Base64.encodeToString(bluetoothGattCharacteristic.getValue(), 2));
                        wVResult.addData("value", jSONObject);
                        wVBluetooth.mReadValueCallback.success(wVResult);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                        wVBluetooth.mReadValueCallback.error();
                    }
                } else {
                    wVResult.addData("msg", "FAILED_TO_READ: " + i10);
                    wVBluetooth.mReadValueCallback.error(wVResult);
                }
                wVBluetooth.mReadValueCallback = null;
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public final void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i10) {
            n.f();
            WVBluetooth wVBluetooth = WVBluetooth.this;
            if (wVBluetooth.mWriteValueCallback != null) {
                WVResult wVResult = new WVResult();
                if (i10 == 0) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("value", Base64.encodeToString(bluetoothGattCharacteristic.getValue(), 2));
                        wVResult.addData("value", jSONObject);
                        wVBluetooth.mWriteValueCallback.success(wVResult);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                        wVBluetooth.mWriteValueCallback.error(th2.getMessage());
                    }
                } else {
                    wVResult.addData("msg", "FAILED_TO_WRITE: " + i10);
                    wVBluetooth.mWriteValueCallback.error(wVResult);
                }
            }
            wVBluetooth.mWriteValueCallback = null;
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public final void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i10, int i11) {
            WVBluetooth wVBluetooth = WVBluetooth.this;
            wVBluetooth.mCurrentConnectionState = i11;
            n.f();
            if (wVBluetooth.mConnectCallback != null) {
                if (i11 == 2) {
                    wVBluetooth.mConnectCallback.success();
                } else {
                    wVBluetooth.mConnectCallback.error();
                }
                wVBluetooth.mConnectCallback = null;
            }
            if (wVBluetooth.mBluetoothGatt == null || i11 != 0) {
                return;
            }
            try {
                new JSONObject().put("deviceId", wVBluetooth.mBluetoothGatt.getDevice().getAddress());
                ((WVApiPlugin) wVBluetooth).mWebView.fireEvent("WV.Event.WVBluetooth.GATTServerDisconnected", CodeInputView.EMPTY_TEXT);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public final void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i10) {
            Objects.toString(bluetoothGattDescriptor.getCharacteristic().getUuid());
            n.f();
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public final void onReadRemoteRssi(BluetoothGatt bluetoothGatt, int i10, int i11) {
            n.f();
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public final void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i10) {
            n.f();
            WVBluetooth wVBluetooth = WVBluetooth.this;
            if (wVBluetooth.mGetServiceCallback != null) {
                Iterator<BluetoothGattService> it = bluetoothGatt.getServices().iterator();
                JSONArray jSONArray = new JSONArray();
                while (it.hasNext()) {
                    try {
                        jSONArray.put(new JSONObject().put("serviceId", it.next().getUuid()));
                    } catch (JSONException e10) {
                        e10.printStackTrace();
                    }
                }
                WVResult wVResult = new WVResult();
                wVResult.addData("services", jSONArray);
                wVBluetooth.mGetServiceCallback.success(wVResult);
                wVBluetooth.mGetServiceCallback = null;
            }
        }
    }

    public boolean connect(String str) {
        BluetoothAdapter bluetoothAdapter = this.mBTAdapter;
        if (bluetoothAdapter == null || str == null) {
            n.h();
            return false;
        }
        BluetoothDevice remoteDevice = bluetoothAdapter.getRemoteDevice(str);
        if (remoteDevice == null) {
            n.h();
            return false;
        }
        this.mBluetoothGatt = remoteDevice.connectGatt(this.mContext, false, this.mGattCallback);
        n.a();
        return true;
    }

    public void connectDevice(String str, WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        BluetoothAdapter bluetoothAdapter = this.mBTAdapter;
        if (bluetoothAdapter == null) {
            wVResult.addData("msg", "DEVICE_NOT_SUPPORT");
            wVCallBackContext.error(wVResult);
            return;
        }
        if (!bluetoothAdapter.isEnabled()) {
            wVResult.addData("msg", "BLUETOOTH_DISABLED");
            wVCallBackContext.error(wVResult);
            return;
        }
        try {
            String strOptString = new JSONObject(str).optString("deviceId", CodeInputView.EMPTY_TEXT);
            if (!TextUtils.isEmpty(strOptString)) {
                connect(strOptString);
                this.mConnectCallback = wVCallBackContext;
                return;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
            wVCallBackContext.error();
        }
        wVResult.addData("msg", "FAILED_TO_CONNECT");
        wVCallBackContext.error(wVResult);
    }

    public void disconnect(String str, WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        BluetoothAdapter bluetoothAdapter = this.mBTAdapter;
        if (bluetoothAdapter == null) {
            wVResult.addData("msg", "DEVICE_NOT_SUPPORT");
            wVCallBackContext.error(wVResult);
            return;
        }
        if (!bluetoothAdapter.isEnabled()) {
            wVResult.addData("msg", "BLUETOOTH_DISABLED");
            wVCallBackContext.error(wVResult);
            return;
        }
        try {
            this.mBluetoothGatt.disconnect();
            this.mBluetoothGatt = null;
            wVCallBackContext.success();
        } catch (Throwable th2) {
            th2.printStackTrace();
            wVCallBackContext.error();
            wVResult.addData("msg", "FAILED_TO_CONNECT");
            wVCallBackContext.error(wVResult);
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("requestAuthorization".equals(str)) {
            requestAuthorization(str2, wVCallBackContext);
            return true;
        }
        if ("scan".equals(str)) {
            findDevices(str2, wVCallBackContext);
            return true;
        }
        if ("stopScan".equals(str)) {
            stopScan(str2, wVCallBackContext);
        } else {
            if ("connect".equals(str)) {
                connectDevice(str2, wVCallBackContext);
                return true;
            }
            if ("disconnect".equals(str)) {
                disconnect(str2, wVCallBackContext);
                return true;
            }
            if ("getServices".equals(str)) {
                getServices(str2, wVCallBackContext);
                return true;
            }
            if ("getCharacteristics".equals(str)) {
                getCharacteristics(str2, wVCallBackContext);
                return true;
            }
            if ("writeValue".equals(str)) {
                writeValue(str2, wVCallBackContext);
                return true;
            }
            if ("readValue".equals(str)) {
                readValue(str2, wVCallBackContext);
                return true;
            }
            if ("startNotifications".equals(str)) {
                setNotifications(str2, true, wVCallBackContext);
                return true;
            }
            if ("stopNotifications".equals(str)) {
                setNotifications(str2, false, wVCallBackContext);
                return true;
            }
        }
        return false;
    }

    public void findDevices(String str, WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        BluetoothAdapter bluetoothAdapter = this.mBTAdapter;
        if (bluetoothAdapter == null) {
            wVResult.addData("msg", "DEVICE_NOT_SUPPORT");
            wVCallBackContext.error(wVResult);
        } else {
            if (!bluetoothAdapter.isEnabled()) {
                wVResult.addData("msg", "BLUETOOTH_DISABLED");
                wVCallBackContext.error(wVResult);
                return;
            }
            if (this.mLeScanCallback == null) {
                this.mLeScanCallback = new c();
            }
            this.mKnownDevices.clear();
            this.mBTAdapter.startLeScan(this.mLeScanCallback);
            wVCallBackContext.success();
        }
    }

    public void getCharacteristics(String str, WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        BluetoothAdapter bluetoothAdapter = this.mBTAdapter;
        if (bluetoothAdapter == null) {
            wVResult.addData("msg", "DEVICE_NOT_SUPPORT");
            wVCallBackContext.error(wVResult);
            return;
        }
        if (bluetoothAdapter.isEnabled()) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString("deviceId", CodeInputView.EMPTY_TEXT);
                String strOptString2 = jSONObject.optString("serviceId", CodeInputView.EMPTY_TEXT);
                BluetoothGatt bluetoothGatt = this.mBluetoothGatt;
                if (bluetoothGatt != null && strOptString.equals(bluetoothGatt.getDevice().getAddress())) {
                    BluetoothGattService service = this.mBluetoothGatt.getService(UUID.fromString(strOptString2));
                    JSONArray jSONArray = new JSONArray();
                    Iterator<BluetoothGattCharacteristic> it = service.getCharacteristics().iterator();
                    while (it.hasNext()) {
                        jSONArray.put(new JSONObject().put("characteristicId", it.next().getUuid()));
                    }
                    wVResult.addData("characteristics", jSONArray);
                    wVCallBackContext.success(wVResult);
                }
                wVResult.addData("msg", "DEVICE_NOT_CONNECT");
                wVCallBackContext.error();
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                wVCallBackContext.error(th2.getMessage());
            }
        }
        wVCallBackContext.error();
    }

    public void getServices(String str, WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        BluetoothAdapter bluetoothAdapter = this.mBTAdapter;
        if (bluetoothAdapter == null) {
            wVResult.addData("msg", "DEVICE_NOT_SUPPORT");
            wVCallBackContext.error(wVResult);
            return;
        }
        if (!bluetoothAdapter.isEnabled()) {
            wVCallBackContext.error();
            return;
        }
        try {
            String strOptString = new JSONObject(str).optString("deviceId", CodeInputView.EMPTY_TEXT);
            BluetoothGatt bluetoothGatt = this.mBluetoothGatt;
            if (bluetoothGatt != null) {
                if (!strOptString.equals(bluetoothGatt.getDevice().getAddress())) {
                }
                BluetoothGatt bluetoothGatt2 = this.mBluetoothGatt;
                if (bluetoothGatt2 != null) {
                    this.mGetServiceCallback = wVCallBackContext;
                    bluetoothGatt2.discoverServices();
                    n.f();
                    return;
                }
                return;
            }
            wVResult.addData("msg", "DEVICE_NOT_CONNECT");
            wVCallBackContext.error(wVResult);
        } catch (Throwable th2) {
            wVResult.addData("msg", th2.getCause());
            wVCallBackContext.error(wVResult);
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public void initialize(Context context, h hVar) {
        this.mBTAdapter = BluetoothAdapter.getDefaultAdapter();
        super.initialize(context, hVar);
    }

    public void readValue(String str, WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        BluetoothAdapter bluetoothAdapter = this.mBTAdapter;
        if (bluetoothAdapter == null) {
            wVResult.addData("msg", "DEVICE_NOT_SUPPORT");
            wVCallBackContext.error(wVResult);
            return;
        }
        if (!bluetoothAdapter.isEnabled()) {
            wVResult.addData("msg", "BLUETOOTH_DISABLED");
            wVCallBackContext.error(wVResult);
            return;
        }
        if (this.mCurrentConnectionState != 2) {
            wVResult.addData("msg", "BLUETOOTH_NOT_ACTIVE: " + this.mCurrentConnectionState);
            wVCallBackContext.error(wVResult);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("deviceId", CodeInputView.EMPTY_TEXT);
            String strOptString2 = jSONObject.optString("serviceId", CodeInputView.EMPTY_TEXT);
            String strOptString3 = jSONObject.optString("characteristicId", CodeInputView.EMPTY_TEXT);
            jSONObject.optString("value", CodeInputView.EMPTY_TEXT);
            BluetoothGatt bluetoothGatt = this.mBluetoothGatt;
            if (bluetoothGatt != null && strOptString.equals(bluetoothGatt.getDevice().getAddress())) {
                BluetoothGattCharacteristic characteristic = this.mBluetoothGatt.getService(UUID.fromString(strOptString2)).getCharacteristic(UUID.fromString(strOptString3));
                if (characteristic != null) {
                    if (this.mBluetoothGatt.readCharacteristic(characteristic)) {
                        this.mReadValueCallback = wVCallBackContext;
                    } else {
                        wVResult.addData("msg", "FAILED_TO_READ_CHARACTERISTIC: " + characteristic.getProperties());
                        wVCallBackContext.error(wVResult);
                    }
                }
                wVResult.addData("msg", "FAILED_TO_READ");
                wVCallBackContext.error(wVResult);
                return;
            }
            wVResult.addData("msg", "DEVICE_NOT_CONNECT");
            wVCallBackContext.error(wVResult);
        } catch (Throwable th2) {
            wVCallBackContext.error(th2.getMessage());
        }
    }

    public void requestAuthorization(String str, WVCallBackContext wVCallBackContext) {
        try {
            x0.b.a aVarA = x0.b.a(this.mContext, Build.VERSION.SDK_INT >= 31 ? new String[]{"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_ADVERTISE", "android.permission.BLUETOOTH_CONNECT", "android.permission.ACCESS_FINE_LOCATION"} : new String[]{"android.permission.BLUETOOTH", "android.permission.BLUETOOTH_ADMIN", "android.permission.ACCESS_FINE_LOCATION"});
            aVarA.f16844c = new b(wVCallBackContext);
            aVarA.f16845d = new a(wVCallBackContext);
            aVarA.a();
        } catch (Exception e10) {
            e10.printStackTrace();
            wVCallBackContext.error(e10.getMessage());
        }
    }

    public void setNotifications(String str, boolean z10, WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        BluetoothAdapter bluetoothAdapter = this.mBTAdapter;
        if (bluetoothAdapter == null) {
            wVResult.addData("msg", "DEVICE_NOT_SUPPORT");
            wVCallBackContext.error(wVResult);
            return;
        }
        if (!bluetoothAdapter.isEnabled()) {
            wVResult.addData("msg", "BLUETOOTH_DISABLED");
            wVCallBackContext.error(wVResult);
            return;
        }
        if (this.mCurrentConnectionState != 2) {
            wVResult.addData("msg", "BLUETOOTH_NOT_ACTIVE: " + this.mCurrentConnectionState);
            wVCallBackContext.error(wVResult);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("deviceId", CodeInputView.EMPTY_TEXT);
            String strOptString2 = jSONObject.optString("serviceId", CodeInputView.EMPTY_TEXT);
            String strOptString3 = jSONObject.optString("characteristicId", CodeInputView.EMPTY_TEXT);
            jSONObject.optString("value", CodeInputView.EMPTY_TEXT);
            BluetoothGatt bluetoothGatt = this.mBluetoothGatt;
            if (bluetoothGatt != null && strOptString.equals(bluetoothGatt.getDevice().getAddress())) {
                BluetoothGattCharacteristic characteristic = this.mBluetoothGatt.getService(UUID.fromString(strOptString2)).getCharacteristic(UUID.fromString(strOptString3));
                if (characteristic != null) {
                    if (!this.mBluetoothGatt.setCharacteristicNotification(characteristic, z10)) {
                        wVResult.addData("msg", "FAILED_TO_SET_NOTIFICATION");
                        wVCallBackContext.error(wVResult);
                        return;
                    }
                    List<BluetoothGattDescriptor> descriptors = characteristic.getDescriptors();
                    if (descriptors != null && descriptors.size() > 0) {
                        for (BluetoothGattDescriptor bluetoothGattDescriptor : descriptors) {
                            if (z10) {
                                bluetoothGattDescriptor.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
                            } else {
                                bluetoothGattDescriptor.setValue(BluetoothGattDescriptor.DISABLE_NOTIFICATION_VALUE);
                            }
                            this.mBluetoothGatt.writeDescriptor(bluetoothGattDescriptor);
                        }
                    }
                    wVCallBackContext.success();
                    return;
                }
                return;
            }
            wVResult.addData("msg", "DEVICE_NOT_CONNECT");
            wVCallBackContext.error(wVResult);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public void stopScan(String str, WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        BluetoothAdapter bluetoothAdapter = this.mBTAdapter;
        if (bluetoothAdapter == null) {
            wVResult.addData("msg", "DEVICE_NOT_SUPPORT");
            wVCallBackContext.error(wVResult);
        } else if (bluetoothAdapter.isEnabled()) {
            this.mBTAdapter.stopLeScan(this.mLeScanCallback);
            wVCallBackContext.success();
        } else {
            wVResult.addData("msg", "BLUETOOTH_DISABLED");
            wVCallBackContext.error(wVResult);
        }
    }

    public void writeValue(String str, WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        BluetoothAdapter bluetoothAdapter = this.mBTAdapter;
        if (bluetoothAdapter == null) {
            wVResult.addData("msg", "DEVICE_NOT_SUPPORT");
            wVCallBackContext.error(wVResult);
            return;
        }
        if (!bluetoothAdapter.isEnabled()) {
            wVResult.addData("msg", "BLUETOOTH_DISABLED");
            wVCallBackContext.error(wVResult);
            return;
        }
        if (this.mCurrentConnectionState != 2) {
            wVResult.addData("msg", "BLUETOOTH_NOT_ACTIVE: " + this.mCurrentConnectionState);
            wVCallBackContext.error(wVResult);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("deviceId", CodeInputView.EMPTY_TEXT);
            String strOptString2 = jSONObject.optString("serviceId", CodeInputView.EMPTY_TEXT);
            String strOptString3 = jSONObject.optString("characteristicId", CodeInputView.EMPTY_TEXT);
            String strOptString4 = jSONObject.optString("value", CodeInputView.EMPTY_TEXT);
            BluetoothGatt bluetoothGatt = this.mBluetoothGatt;
            if (bluetoothGatt != null && strOptString.equals(bluetoothGatt.getDevice().getAddress())) {
                BluetoothGattCharacteristic characteristic = this.mBluetoothGatt.getService(UUID.fromString(strOptString2)).getCharacteristic(UUID.fromString(strOptString3));
                n.a();
                if (characteristic != null) {
                    characteristic.setValue(Base64.decode(strOptString4, 2));
                    if (this.mBluetoothGatt.writeCharacteristic(characteristic)) {
                        this.mWriteValueCallback = wVCallBackContext;
                        return;
                    }
                    wVResult.addData("msg", "FAILED_TO_WRITE_CHARACTERISTIC: " + characteristic.getProperties());
                    wVCallBackContext.error(wVResult);
                    return;
                }
                wVResult.addData("msg", "FAILED_TO_WRITE");
                wVCallBackContext.error(wVResult);
                return;
            }
            wVResult.addData("msg", "DEVICE_NOT_CONNECT");
            wVCallBackContext.error(wVResult);
        } catch (Throwable th2) {
            th2.printStackTrace();
            wVResult.addData("msg", th2.getCause());
        }
    }
}
