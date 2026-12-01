package b;

import android.app.ActivityManager;
import android.bluetooth.BluetoothAdapter;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.location.Location;
import android.net.Proxy;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Debug;
import android.os.Process;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.view.Display;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.io.File;
import java.lang.reflect.Modifier;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f4455a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4456a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f4457b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Class[] f4458c;

        public a(String str, String str2, Class[] clsArr) {
            this.f4456a = str;
            this.f4457b = str2;
            this.f4458c = clsArr;
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        f4455a = arrayList;
        arrayList.add(new a(Settings.System.class.getName(), "getString", new Class[]{ContentResolver.class, String.class}));
        arrayList.add(new a(SharedPreferences.Editor.class.getName(), "putString", new Class[]{String.class, String.class}));
        arrayList.add(new a("android.os.SystemProperties", "get", new Class[]{String.class, String.class}));
        arrayList.add(new a(TelephonyManager.class.getName(), "getSubscriberId", new Class[0]));
        arrayList.add(new a(TelephonyManager.class.getName(), "getDeviceId", new Class[0]));
        arrayList.add(new a(TelephonyManager.class.getName(), "getVoiceMailNumber", new Class[0]));
        arrayList.add(new a(TelephonyManager.class.getName(), "getSimSerialNumber", new Class[0]));
        arrayList.add(new a(TelephonyManager.class.getName(), "getNetworkCountryIso", new Class[0]));
        arrayList.add(new a(TelephonyManager.class.getName(), "getNetworkOperatorName", new Class[0]));
        arrayList.add(new a(TelephonyManager.class.getName(), "getSimOperatorName", new Class[0]));
        arrayList.add(new a(TelephonyManager.class.getName(), "getPhoneType", new Class[0]));
        arrayList.add(new a(TelephonyManager.class.getName(), "getNetworkType", new Class[0]));
        arrayList.add(new a(TelephonyManager.class.getName(), "getCellLocation", new Class[0]));
        arrayList.add(new a(TelephonyManager.class.getName(), "getDeviceSoftwareVersion", new Class[0]));
        arrayList.add(new a(WifiInfo.class.getName(), "getMacAddress", new Class[0]));
        arrayList.add(new a(WifiInfo.class.getName(), "getIpAddress", new Class[0]));
        arrayList.add(new a(WifiInfo.class.getName(), "getSSID", new Class[0]));
        arrayList.add(new a(WifiInfo.class.getName(), "getBSSID", new Class[0]));
        arrayList.add(new a(WifiManager.class.getName(), "getConnectionInfo", new Class[0]));
        arrayList.add(new a(WifiManager.class.getName(), "getDhcpInfo", new Class[0]));
        arrayList.add(new a(WifiManager.class.getName(), "getScanResults", new Class[0]));
        arrayList.add(new a(NetworkInterface.class.getName(), "getNetworkInterfaces", new Class[0]));
        arrayList.add(new a(Proxy.class.getName(), "getHost", new Class[]{Context.class}));
        arrayList.add(new a(Proxy.class.getName(), "getPort", new Class[]{Context.class}));
        arrayList.add(new a(System.class.getName(), "getProperty", new Class[]{String.class}));
        arrayList.add(new a(PackageManager.class.getName(), "getInstallerPackageName", new Class[]{String.class}));
        String name = PackageManager.class.getName();
        Class cls = Integer.TYPE;
        arrayList.add(new a(name, "getPackageInfo", new Class[]{String.class, cls}));
        arrayList.add(new a(PackageManager.class.getName(), "getInstalledPackages", new Class[]{cls}));
        arrayList.add(new a(File.class.getName(), "getAbsolutePath", new Class[0]));
        arrayList.add(new a(ActivityManager.class.getName(), "getRunningTasks", new Class[]{cls}));
        arrayList.add(new a(ComponentName.class.getName(), "getPackageName", new Class[0]));
        arrayList.add(new a(Modifier.class.getName(), "isNative", new Class[]{cls}));
        arrayList.add(new a(Debug.class.getName(), "isDebuggerConnected", new Class[0]));
        arrayList.add(new a(Process.class.getName(), "myPid", new Class[0]));
        arrayList.add(new a(TimeZone.class.getName(), "getRawOffset", new Class[0]));
        arrayList.add(new a(TimeZone.class.getName(), "getDSTSavings", new Class[0]));
        arrayList.add(new a(Locale.class.getName(), "getLanguage", new Class[0]));
        arrayList.add(new a(Intent.class.getName(), "getIntent", new Class[]{String.class}));
        arrayList.add(new a(Intent.class.getName(), "getExtra", new Class[]{String.class}));
        arrayList.add(new a(Intent.class.getName(), "getBooleanExtra", new Class[]{String.class, Boolean.TYPE}));
        arrayList.add(new a(Intent.class.getName(), "getByteExtra", new Class[]{String.class, Byte.TYPE}));
        arrayList.add(new a(Intent.class.getName(), "getShortExtra", new Class[]{String.class, Short.TYPE}));
        arrayList.add(new a(Intent.class.getName(), "getCharExtra", new Class[]{String.class, Character.TYPE}));
        arrayList.add(new a(Intent.class.getName(), "getIntExtra", new Class[]{String.class, cls}));
        arrayList.add(new a(Intent.class.getName(), "getLongExtra", new Class[]{String.class, Long.TYPE}));
        arrayList.add(new a(Intent.class.getName(), "getFloatExtra", new Class[]{String.class, Float.TYPE}));
        arrayList.add(new a(Intent.class.getName(), "getDoubleExtra", new Class[]{String.class, Double.TYPE}));
        arrayList.add(new a(Intent.class.getName(), "getStringExtra", new Class[]{String.class}));
        arrayList.add(new a(Display.class.getName(), "getWidth", new Class[0]));
        arrayList.add(new a(Display.class.getName(), "getHeight", new Class[0]));
        arrayList.add(new a(BluetoothAdapter.class.getName(), "getAddress", new Class[0]));
        arrayList.add(new a(Settings.Secure.class.getName(), "getString", new Class[]{ContentResolver.class, String.class}));
        arrayList.add(new a(ActivityManager.class.getName(), "getMemoryInfo", new Class[]{ActivityManager.MemoryInfo.class}));
        arrayList.add(new a(StatFs.class.getName(), "getBlockSize", new Class[0]));
        arrayList.add(new a(StatFs.class.getName(), "getBlockSizeLong", new Class[0]));
        arrayList.add(new a(StatFs.class.getName(), "getBlockCount", new Class[0]));
        arrayList.add(new a(StatFs.class.getName(), "getBlockCountLong", new Class[0]));
        arrayList.add(new a(StatFs.class.getName(), "getAvailableBlocks", new Class[0]));
        arrayList.add(new a(StatFs.class.getName(), "getAvailableBlocksLong", new Class[0]));
        arrayList.add(new a(Location.class.getName(), "getLatitude", new Class[0]));
        arrayList.add(new a(Location.class.getName(), "getLongitude", new Class[0]));
        arrayList.add(new a(InetAddress.class.getName(), "isLoopbackAddress", new Class[0]));
        arrayList.add(new a("android.os.SystemProperties", "get", new Class[]{String.class}));
    }

    public static String a(String str) {
        for (a aVar : f4455a) {
            if (str.contains(aVar.f4456a)) {
                String str2 = aVar.f4457b;
                if (str.contains(str2)) {
                    StringBuilder sb2 = new StringBuilder();
                    for (Class cls : aVar.f4458c) {
                        if (sb2.length() > 0) {
                            sb2.append(",");
                        }
                        sb2.append(cls.getName());
                    }
                    if (str.contains(sb2.toString())) {
                        return b.a(aVar.f4456a, Constants.Prefix.COLOR_PREFIX, str2, new StringBuilder());
                    }
                } else {
                    continue;
                }
            }
        }
        return CodeInputView.EMPTY_TEXT;
    }
}
