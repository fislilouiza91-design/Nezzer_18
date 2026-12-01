package lib.android.paypal.com.magnessdk;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.hardware.SensorManager;
import android.location.Location;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.PowerManager;
import android.os.StatFs;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.ServiceState;
import android.telephony.TelephonyManager;
import android.util.Base64;
import com.taobao.metrickit.event.EventCenter;
import com.taobao.zcache.global.ZCacheGlobal;
import com.uc.crashsdk.export.CrashStatKey;
import java.io.File;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.security.MessageDigest;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class v extends g {
    public String A;
    public String B;
    public String C;
    public String D;
    public String E;
    public String F;
    public ArrayList G;
    public ArrayList H;
    public ArrayList I;
    public long J;
    public long K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public NetworkInfo X;
    public WifiInfo Y;
    public long Z;
    public int a0;
    public int b0;
    public int c;
    public int c0;
    public long d;
    public int d0;
    public int e;
    public TelephonyManager e0;
    public int f;
    public WifiManager f0;
    public int g;
    public ConnectivityManager g0;
    public int h;
    public BatteryManager h0;
    public String i;
    public LocationManager i0;
    public String j;
    public PowerManager j0;
    public String k;
    public PackageManager k0;
    public String l;
    public Location l0;
    public String m;
    public JSONObject m0;
    public String n;
    public JSONObject n0;
    public String o;
    public JSONObject o0;
    public String p;
    public JSONObject p0;
    public String q;
    public JSONObject q0;
    public String r;
    public boolean r0;
    public String s;
    public f s0;
    public String t;
    public x t0;
    public String u;
    public String v;
    public String w;
    public String x;
    public String y;
    public String z;

    @SuppressLint({"MissingPermission"})
    public static Location i(LocationManager locationManager) {
        Location lastKnownLocation = null;
        if (locationManager == null) {
            return null;
        }
        try {
            List<String> providers = locationManager.getProviders(true);
            for (int size = providers.size() - 1; size >= 0; size--) {
                lastKnownLocation = locationManager.getLastKnownLocation(providers.get(size));
                if (lastKnownLocation != null) {
                    return lastKnownLocation;
                }
            }
            return lastKnownLocation;
        } catch (Exception e) {
            lib.android.paypal.com.magnessdk.log.a.a(v.class, e);
            return null;
        }
    }

    public static String j(long j, String str, String str2, String str3) throws Exception {
        String strB;
        if (h.h(str) && h.h(str2) && h.h(Long.valueOf(j))) {
            strB = "invalid_input";
        } else {
            if (h.h(str)) {
                str = "";
            }
            if (h.h(str2)) {
                str2 = "";
            }
            strB = h.h(Long.valueOf(j)) ? android.taobao.windvane.jsbridge.api.d.b(str, str2) : str + j + str2;
        }
        String str4 = new String(Base64.decode("SG1hY1NIQTI1Ng==", 2), "UTF-8");
        String str5 = h.h(Long.valueOf(j)) ? new String(Base64.decode(str3, 2), "UTF-8") : new String(Base64.decode(str3, 2), "UTF-8") + j;
        Mac mac = Mac.getInstance(str4);
        mac.init(new SecretKeySpec(str5.getBytes(), str4));
        byte[] bArrDoFinal = mac.doFinal(strB.getBytes());
        StringBuilder sb = new StringBuilder();
        for (byte b : bArrDoFinal) {
            sb.append(Integer.toString((b & 255) + 256, 16).substring(1));
        }
        return sb.toString().substring(0, 32);
    }

    @SuppressLint({"MissingPermission"})
    public static ArrayList k(WifiManager wifiManager) {
        String bssid;
        int i;
        if (wifiManager == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        List<ScanResult> scanResults = wifiManager.getScanResults();
        if (scanResults == null || scanResults.size() == 0 || (bssid = wifiManager.getConnectionInfo().getBSSID()) == null || bssid.equals("00:00:00:00:00:00")) {
            return null;
        }
        int i2 = Integer.MIN_VALUE;
        int i3 = -1;
        for (int i4 = 0; i4 < scanResults.size(); i4++) {
            if (!bssid.equals(scanResults.get(i4).BSSID) && i2 < (i = scanResults.get(i4).level)) {
                i3 = i4;
                i2 = i;
            }
        }
        arrayList.add(bssid);
        if (i3 != -1) {
            arrayList.add(scanResults.get(i3).BSSID);
        }
        return arrayList;
    }

    public static ArrayList l(boolean z) {
        ArrayList arrayList = new ArrayList();
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            while (networkInterfaces != null && networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses != null && inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress() && (z || !inetAddressNextElement.isLinkLocalAddress())) {
                        String hostAddress = inetAddressNextElement.getHostAddress();
                        if (inetAddressNextElement instanceof Inet6Address) {
                            arrayList3.add(hostAddress);
                        } else {
                            arrayList2.add(hostAddress);
                        }
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList.addAll(arrayList2);
            }
            if (!arrayList3.isEmpty()) {
                arrayList.addAll(arrayList3);
            }
        } catch (Exception e) {
            lib.android.paypal.com.magnessdk.log.a.a(v.class, e);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public static JSONObject m(Context context, BatteryManager batteryManager, PowerManager powerManager) {
        int intExtra;
        int intExtra2;
        int intExtra3;
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        JSONObject jSONObject = new JSONObject();
        int i = 12345;
        double d = 12345.0d;
        if (intentRegisterReceiver != null) {
            double intExtra4 = intentRegisterReceiver.getIntExtra("level", 12345);
            int intExtra5 = intentRegisterReceiver.getIntExtra("scale", 12345);
            intExtra2 = intentRegisterReceiver.getIntExtra("temperature", 12345);
            int intExtra6 = intentRegisterReceiver.getIntExtra("voltage", 12345);
            intExtra3 = intentRegisterReceiver.getIntExtra("status", 12345);
            intExtra = intentRegisterReceiver.getIntExtra("plugged", 12345);
            d = (intExtra4 == 12345.0d || intExtra5 == 12345) ? intExtra4 : intExtra4 / ((double) intExtra5);
            i = intExtra6;
        } else {
            intExtra = 12345;
            intExtra2 = 12345;
            intExtra3 = 12345;
        }
        int intProperty = batteryManager.getIntProperty(2);
        boolean zIsPowerSaveMode = powerManager.isPowerSaveMode();
        try {
            jSONObject.put(c.e.a.CURRENT.toString(), g.b(Integer.valueOf(intProperty)));
            jSONObject.put(c.e.a.LEVEL.toString(), new DecimalFormat(".##").format(g.b(Double.valueOf(d))));
            jSONObject.put(c.e.a.METHOD.toString(), g.b(Integer.valueOf(intExtra)));
            jSONObject.put(c.e.a.LOW_POWER.toString(), g.b(Integer.valueOf(zIsPowerSaveMode ? 1 : 0)));
            jSONObject.put(c.e.a.STATE.toString(), g.b(Integer.valueOf(intExtra3)));
            jSONObject.put(c.e.a.TEMP.toString(), g.b(Integer.valueOf(intExtra2)));
            jSONObject.put(c.e.a.VOLTAGE.toString(), g.b(Integer.valueOf(i)));
            return jSONObject;
        } catch (JSONException e) {
            lib.android.paypal.com.magnessdk.log.a.a(v.class, e);
            return jSONObject;
        }
    }

    public static JSONObject n(Location location) {
        if (location != null) {
            try {
                return new JSONObject("{\"lat\":" + location.getLatitude() + ",\"lng\":" + location.getLongitude() + ",\"acc\":" + location.getAccuracy() + ",\"timestamp\":" + location.getTime() + "}");
            } catch (Exception e) {
                lib.android.paypal.com.magnessdk.log.a.a(v.class, e);
            }
        }
        return null;
    }

    public static String p(String str) throws Exception {
        if (str == null || str.isEmpty()) {
            str = "invalid input in dc method";
        }
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.update(str.getBytes());
        byte[] bArrDigest = messageDigest.digest();
        StringBuilder sb = new StringBuilder();
        for (byte b : bArrDigest) {
            sb.append(Integer.toString((b & 255) + 256, 16).substring(1));
        }
        return sb.toString().substring(0, 32);
    }

    public static String s(Context context) {
        return context.getSharedPreferences("RiskManagerCT", 0).getInt("RiskManagerCT", 0) + "";
    }

    public static JSONObject v(Context context) {
        long j;
        long j2;
        JSONObject jSONObject = new JSONObject();
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        Runtime runtime = Runtime.getRuntime();
        long jMaxMemory = runtime.maxMemory();
        long j3 = runtime.totalMemory();
        long jFreeMemory = runtime.freeMemory();
        if (activityManager != null) {
            activityManager.getMemoryInfo(memoryInfo);
            j = memoryInfo.availMem;
            j2 = memoryInfo.totalMem;
        } else {
            j = 12345;
            j2 = 12345;
        }
        try {
            jSONObject.put(c.e.EnumC0120c.FREE.toString(), g.b(Long.valueOf(j)));
            jSONObject.put(c.e.EnumC0120c.TOTAL.toString(), g.b(Long.valueOf(j2)));
            jSONObject.put(c.e.EnumC0120c.FREE_RUNTIME.toString(), g.b(Long.valueOf(jFreeMemory)));
            jSONObject.put(c.e.EnumC0120c.TOTAL_RUNTIME.toString(), g.b(Long.valueOf(j3)));
            jSONObject.put(c.e.EnumC0120c.MAX_RUNTIME.toString(), g.b(Long.valueOf(jMaxMemory)));
            return jSONObject;
        } catch (Exception e) {
            lib.android.paypal.com.magnessdk.log.a.a(v.class, e);
            return jSONObject;
        }
    }

    public static String w() {
        String property;
        String property2 = System.getProperty("http.proxyHost");
        if (property2 == null || (property = System.getProperty("http.proxyPort")) == null) {
            return null;
        }
        return com.facebook.m.c("host=", property2, ",port=", property);
    }

    public static String x() {
        try {
            for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                if (networkInterface.isUp() && !networkInterface.getInterfaceAddresses().isEmpty()) {
                    String name = networkInterface.getName();
                    String[] strArr = {"ppp", "tun", "tap", "ipsec", "utun"};
                    for (int i = 0; i < 5; i++) {
                        if (name.toLowerCase().startsWith(strArr[i])) {
                            return name;
                        }
                    }
                }
            }
            return null;
        } catch (Exception e) {
            lib.android.paypal.com.magnessdk.log.a.a(v.class, e);
            return null;
        }
    }

    public static JSONObject y(Context context) {
        int i;
        JSONObject jSONObject = new JSONObject();
        try {
            i = Settings.System.getInt(context.getContentResolver(), "screen_brightness");
        } catch (Settings.SettingNotFoundException e) {
            lib.android.paypal.com.magnessdk.log.a.a(v.class, e);
            i = -403;
        }
        try {
            jSONObject.put("brightness", g.b(Integer.valueOf(i)));
        } catch (JSONException e2) {
            lib.android.paypal.com.magnessdk.log.a.a(v.class, e2);
        }
        return jSONObject;
    }

    public static JSONObject z(Context context) {
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        JSONObject jSONObject = new JSONObject();
        try {
            boolean z = false;
            jSONObject.put(c.l.AC.toString(), (sensorManager == null || sensorManager.getDefaultSensor(1) == null) ? false : true);
            jSONObject.put(c.l.GY.toString(), (sensorManager == null || sensorManager.getDefaultSensor(4) == null) ? false : true);
            String string = c.l.MG.toString();
            if (sensorManager != null && sensorManager.getDefaultSensor(2) != null) {
                z = true;
            }
            jSONObject.put(string, z);
            return jSONObject;
        } catch (JSONException e) {
            lib.android.paypal.com.magnessdk.log.a.a(v.class, e);
            return jSONObject;
        }
    }

    public final boolean A() {
        return this.T && this.P;
    }

    @SuppressLint({"MissingPermission,HardwareIds"})
    public final void o(int i, i20.f fVar) {
        WifiInfo wifiInfo;
        TelephonyManager telephonyManager;
        WifiInfo wifiInfo2;
        TelephonyManager telephonyManager2;
        TelephonyManager telephonyManager3;
        String deviceId;
        String strA;
        try {
            try {
                Context context = (Context) fVar.d;
                if (i == 4) {
                    this.s0.getClass();
                    if (f.e(i)) {
                        this.c = this.b0;
                        return;
                    }
                    return;
                }
                boolean z = false;
                int i2 = 1;
                String bssid = null;
                simOperatorName = null;
                String networkOperator = null;
                ArrayList arrayList = null;
                String str = null;
                ssid = null;
                ssid = null;
                String ssid = null;
                String simOperatorName = null;
                bssid = null;
                bssid = null;
                if (i == 5) {
                    this.s0.getClass();
                    if (f.e(i)) {
                        if (Build.VERSION.SDK_INT >= 27) {
                            if (this.T && this.O) {
                                z = true;
                            }
                            if (z && (wifiInfo = this.Y) != null) {
                                bssid = wifiInfo.getBSSID();
                            }
                        } else {
                            wifiInfo = this.Y;
                            if (wifiInfo != null) {
                                bssid = wifiInfo.getBSSID();
                            }
                        }
                        this.i = bssid;
                        return;
                    }
                    return;
                }
                if (i == 6) {
                    this.s0.getClass();
                    if (f.e(i)) {
                        this.d = this.Z;
                        return;
                    }
                    return;
                }
                if (i == 42) {
                    this.s0.getClass();
                    if (f.b.get(i)) {
                        this.x = h.b(true);
                        return;
                    }
                    return;
                }
                if (i == 43) {
                    this.s0.getClass();
                    if (f.b.get(i)) {
                        this.L = new ServiceState().getRoaming();
                        return;
                    }
                    return;
                }
                if (i == 45) {
                    this.s0.getClass();
                    if (f.b.get(i)) {
                        TelephonyManager telephonyManager4 = this.e0;
                        if (telephonyManager4 != null) {
                            try {
                                simOperatorName = telephonyManager4.getSimOperatorName();
                            } catch (Exception e) {
                                lib.android.paypal.com.magnessdk.log.a.a(v.class, e);
                            }
                        }
                        this.D = simOperatorName;
                        return;
                    }
                    return;
                }
                if (i == 46) {
                    this.s0.getClass();
                    if (f.b.get(i) && this.Q && (telephonyManager = this.e0) != null) {
                        if (Build.VERSION.SDK_INT < 29 || this.N) {
                            this.y = telephonyManager.getSimSerialNumber();
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i == 48) {
                    this.s0.getClass();
                    if (f.b.get(i)) {
                        if (Build.VERSION.SDK_INT >= 27) {
                            if (this.T && this.O) {
                                z = true;
                            }
                            if (z && (wifiInfo2 = this.Y) != null) {
                                ssid = wifiInfo2.getSSID();
                            }
                        } else {
                            wifiInfo2 = this.Y;
                            if (wifiInfo2 != null) {
                                ssid = wifiInfo2.getSSID();
                            }
                        }
                        this.z = ssid;
                        return;
                    }
                    return;
                }
                if (i == 49) {
                    this.s0.getClass();
                    if (f.b.get(i) && this.Q && (telephonyManager2 = this.e0) != null) {
                        if (Build.VERSION.SDK_INT < 29 || this.N) {
                            this.A = telephonyManager2.getSubscriberId();
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i == 71) {
                    this.s0.getClass();
                    if (f.b.get(i)) {
                        this.n = x();
                        return;
                    }
                    return;
                }
                if (i == 72) {
                    this.s0.getClass();
                    if (f.b.get(i)) {
                        this.m = w();
                        return;
                    }
                    return;
                }
                if (i == 84) {
                    this.s0.getClass();
                    if (f.b.get(i)) {
                        this.I = A() ? k(this.f0) : null;
                        return;
                    }
                    return;
                }
                if (i == 85) {
                    this.C = j(this.J, this.F, this.k, this.s0.a.optString(c.j.MG_ID.toString(), "QW5kcm9pZE1hZ25lcw=="));
                    return;
                }
                if (i == 11) {
                    this.s0.getClass();
                    if (f.e(i)) {
                        this.q = r();
                        return;
                    }
                    return;
                }
                if (i == 13) {
                    this.s0.getClass();
                    if (f.e(i) && this.Q && (telephonyManager3 = this.e0) != null) {
                        int i3 = Build.VERSION.SDK_INT;
                        if (i3 < 26) {
                            deviceId = telephonyManager3.getDeviceId();
                        } else {
                            if (i3 >= 29 && !this.N) {
                                return;
                            }
                            if (telephonyManager3.getPhoneType() == 1) {
                                deviceId = com.aliexpress.framework.widget.f.c(this.e0);
                            } else if (this.e0.getPhoneType() != 2) {
                                return;
                            } else {
                                deviceId = this.e0.getMeid();
                            }
                        }
                        this.r = deviceId;
                        return;
                    }
                    return;
                }
                if (i == 16) {
                    this.s0.getClass();
                    if (f.e(i)) {
                        this.K = SystemClock.uptimeMillis();
                        return;
                    }
                    return;
                }
                if (i == 21) {
                    this.s0.getClass();
                    if (f.b.get(i)) {
                        ArrayList arrayListL = l(false);
                        if (arrayListL != null) {
                            str = (String) arrayListL.get(0);
                        }
                        this.s = str;
                        return;
                    }
                    return;
                }
                if (i == 23) {
                    this.s0.getClass();
                    if (f.b.get(i)) {
                        ArrayList arrayListQ = q();
                        if (!arrayListQ.isEmpty()) {
                            arrayList = arrayListQ;
                        }
                        this.H = arrayList;
                        return;
                    }
                    return;
                }
                if (i == 53) {
                    this.s0.getClass();
                    if (f.b.get(i)) {
                        this.t = TimeZone.getDefault().getDisplayName(TimeZone.getDefault().inDaylightTime(new Date()), 1, Locale.ENGLISH);
                        return;
                    }
                    return;
                }
                if (i == 68) {
                    this.s0.getClass();
                    if (f.b.get(i) && this.Q && this.e0 != null) {
                        int i4 = Build.VERSION.SDK_INT;
                        if (i4 < 26) {
                            strA = Build.SERIAL;
                        } else if (i4 >= 29 && !this.N) {
                            return;
                        } else {
                            strA = d.c.a();
                        }
                        this.l = strA;
                        return;
                    }
                    return;
                }
                if (i == 75) {
                    this.s0.getClass();
                    if (f.b.get(i)) {
                        this.G = l(true);
                        return;
                    }
                    return;
                }
                if (i == 87) {
                    this.E = u();
                    return;
                }
                if (i == 89) {
                    this.s0.getClass();
                    if (f.b.get(i)) {
                        this.m0 = m(context, this.h0, this.j0);
                        return;
                    }
                    return;
                }
                if (i == 98) {
                    this.s0.getClass();
                    if (f.b.get(i)) {
                        this.q0 = z(context);
                        return;
                    }
                    return;
                }
                if (i == 99) {
                    this.s0.getClass();
                    if (f.b.get(i)) {
                        this.W = Settings.Global.getInt(context.getContentResolver(), "development_settings_enabled", 0) != 0;
                        return;
                    }
                    return;
                }
                switch (i) {
                    case 27:
                        this.s0.getClass();
                        if (f.b.get(i)) {
                            this.u = Locale.getDefault().getCountry();
                        }
                        break;
                    case 28:
                        this.s0.getClass();
                        if (f.b.get(i)) {
                            this.v = Locale.getDefault().getLanguage();
                        }
                        break;
                    case 29:
                        this.s0.getClass();
                        if (f.b.get(i)) {
                            if (this.T && this.O) {
                                z = true;
                            }
                            this.l0 = z ? i(this.i0) : null;
                        }
                        break;
                    case 30:
                        this.s0.getClass();
                        if (f.b.get(i)) {
                            this.h = this.a0;
                        }
                        break;
                    default:
                        switch (i) {
                            case CrashStatKey.UNEXP_USER_REQUESTED_TIMES /* 56 */:
                                this.s0.getClass();
                                if (f.b.get(i)) {
                                    TelephonyManager telephonyManager5 = this.e0;
                                    if (telephonyManager5 != null) {
                                        networkOperator = telephonyManager5.getNetworkOperator();
                                    }
                                    this.j = networkOperator;
                                }
                                break;
                            case CrashStatKey.UNEXP_USER_STOPPED_TIMES /* 57 */:
                                this.s0.getClass();
                                if (f.b.get(i)) {
                                    this.g = this.d0;
                                }
                                break;
                            case 58:
                                this.s0.getClass();
                                if (f.b.get(i)) {
                                    this.f = this.c0;
                                }
                                break;
                            default:
                                switch (i) {
                                    case 79:
                                        this.s0.getClass();
                                        if (f.b.get(i)) {
                                            this.M = TimeZone.getDefault().inDaylightTime(new Date());
                                        }
                                        break;
                                    case EventCenter.EVENT_CPU_HIGH_LOAD /* 80 */:
                                        this.s0.getClass();
                                        if (f.b.get(i)) {
                                            this.e = TimeZone.getDefault().getOffset(new Date().getTime());
                                        }
                                        break;
                                    case EventCenter.EVENT_CPU_LOAD /* 81 */:
                                        this.p = p(this.F + this.J);
                                        break;
                                    case 82:
                                        this.s0.getClass();
                                        if (f.b.get(i) && b.b().b.a == MagnesSource.PAYPAL.getVersion()) {
                                            SharedPreferences sharedPreferences = context.getSharedPreferences("RiskManagerCT", 0);
                                            int i5 = sharedPreferences.getInt("RiskManagerCT", 0);
                                            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                                            if (i5 > 0 && i5 < Integer.MAX_VALUE) {
                                                i2 = 1 + i5;
                                            }
                                            editorEdit.putInt("RiskManagerCT", i2);
                                            editorEdit.apply();
                                            this.o = s(context);
                                            break;
                                        }
                                        break;
                                    default:
                                        switch (i) {
                                            case EventCenter.EVENT_POWER_DISCONNECTED /* 91 */:
                                                this.s0.getClass();
                                                if (f.b.get(i)) {
                                                    this.p0 = y(context);
                                                }
                                                break;
                                            case 92:
                                                this.s0.getClass();
                                                if (f.b.get(i)) {
                                                    this.n0 = v(context);
                                                }
                                                break;
                                            case 93:
                                                this.s0.getClass();
                                                if (f.b.get(i)) {
                                                    this.o0 = t(context);
                                                }
                                                break;
                                            default:
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
            } catch (Exception e2) {
                e = e2;
                lib.android.paypal.com.magnessdk.log.a.a(v.class, e);
            }
        } catch (AssertionError e3) {
            e = e3;
            lib.android.paypal.com.magnessdk.log.a.a(v.class, e);
        }
    }

    public final ArrayList q() {
        ArrayList arrayList = new ArrayList();
        try {
            f fVar = this.s0;
            fVar.getClass();
            ArrayList<String> arrayList2 = new ArrayList();
            JSONArray jSONArrayOptJSONArray = fVar.a.optJSONArray(c.j.ANDROID_APPS_TO_CHECK.toString());
            for (int i = 0; jSONArrayOptJSONArray != null && i < jSONArrayOptJSONArray.length(); i++) {
                arrayList2.add(jSONArrayOptJSONArray.getString(i));
            }
            for (String str : arrayList2) {
                List<ResolveInfo> listQueryIntentActivities = this.k0.queryIntentActivities(new Intent().setComponent(ComponentName.unflattenFromString(str)), ZCacheGlobal.ZCacheFeatureDisableIncrement);
                if (listQueryIntentActivities != null && listQueryIntentActivities.size() > 0) {
                    arrayList.add(str);
                }
            }
        } catch (Exception e) {
            lib.android.paypal.com.magnessdk.log.a.a(v.class, e);
        }
        return arrayList;
    }

    @SuppressLint({"MissingPermission"})
    public final String r() {
        c.EnumC0167a enumC0167a;
        if (Build.VERSION.SDK_INT >= 29) {
            ConnectivityManager connectivityManager = this.g0;
            if (connectivityManager != null) {
                NetworkCapabilities networkCapabilities = this.V ? connectivityManager.getNetworkCapabilities(androidx.work.impl.constraints.trackers.a.a(connectivityManager)) : null;
                if (networkCapabilities != null) {
                    if (networkCapabilities.hasTransport(0)) {
                        enumC0167a = c.EnumC0167a.MOBILE;
                    } else if (networkCapabilities.hasTransport(1)) {
                        enumC0167a = c.EnumC0167a.WIFI;
                    } else if (networkCapabilities.hasTransport(3)) {
                        enumC0167a = c.EnumC0167a.ETHERNET;
                    } else if (networkCapabilities.hasTransport(4)) {
                        enumC0167a = c.EnumC0167a.VPN;
                    } else if (networkCapabilities.hasTransport(2)) {
                        enumC0167a = c.EnumC0167a.BLUETOOTH;
                    } else if (networkCapabilities.hasTransport(5)) {
                        enumC0167a = c.EnumC0167a.WIFI_AWARE;
                    } else if (networkCapabilities.hasTransport(6)) {
                        enumC0167a = c.EnumC0167a.LOWPAN;
                    }
                    return enumC0167a.toString();
                }
            }
        } else {
            NetworkInfo networkInfo = this.X;
            if (networkInfo != null) {
                return networkInfo.getTypeName();
            }
        }
        return null;
    }

    public final JSONObject t(Context context) {
        File file;
        JSONObject jSONObject = new JSONObject();
        boolean zEquals = android.os.Environment.getExternalStorageState().equals("mounted");
        File[] externalFilesDirs = context.getExternalFilesDirs("");
        boolean z = false;
        if (externalFilesDirs != null && externalFilesDirs.length > 1 && externalFilesDirs[0] != null && (file = externalFilesDirs[1]) != null && zEquals && android.os.Environment.isExternalStorageRemovable(file)) {
            z = true;
        }
        StatFs statFs = new StatFs(android.os.Environment.getDataDirectory().getPath());
        long blockSize = ((long) statFs.getBlockSize()) * ((long) statFs.getAvailableBlocks());
        long jA = a(600);
        try {
            jSONObject.put(c.e.b.MOUNTED.toString(), z);
            jSONObject.put(c.e.b.FREE_SD.toString(), g.b(Long.valueOf(jA)));
            jSONObject.put(c.e.b.FREE_UD.toString(), g.b(Long.valueOf(blockSize)));
            return jSONObject;
        } catch (Exception e) {
            lib.android.paypal.com.magnessdk.log.a.a(v.class, e);
            return jSONObject;
        }
    }

    public final String u() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.O ? 1 : 0);
        sb.append(this.Q ? 1 : 0);
        sb.append(this.U ? 1 : 0);
        sb.append(this.V ? 1 : 0);
        sb.append(this.R ? 1 : 0);
        sb.append(this.S ? 1 : 0);
        return sb.toString();
    }
}
