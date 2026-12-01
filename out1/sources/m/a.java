package m;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import androidx.credentials.e;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import d.d;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Collections;
import java.util.Enumeration;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f14630a;

    /* JADX INFO: renamed from: m.a$a, reason: collision with other inner class name */
    public class C0156a implements FileFilter {
        @Override // java.io.FileFilter
        public final boolean accept(File file) {
            return Pattern.matches("cpu[0-9]+", file.getName());
        }
    }

    public static String a(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Exception e10) {
            o.b.e("SEC_SDK-tool", e10);
            return str2;
        }
    }

    public static String b() {
        String str;
        Exception e10;
        try {
            File file = new File("/sys/class/net/wlan0", "address");
            if (file.exists() && file.isFile() && file.canRead()) {
                FileInputStream fileInputStream = new FileInputStream(file);
                int iAvailable = fileInputStream.available();
                byte[] bArr = new byte[iAvailable];
                fileInputStream.read(bArr, 0, iAvailable);
                str = new String(bArr);
                try {
                    str = str.substring(0, 17).toUpperCase();
                    if (Pattern.matches("[0-9a-fA-F]{2}(:[0-9a-fA-F]{2}){5}", str) || Pattern.matches("[0-9a-fA-F]{2}(-[0-9a-fA-F]{2}){5}", str)) {
                        return str;
                    }
                } catch (Exception e11) {
                    e10 = e11;
                    o.b.e("SEC_SDK-tool", e10);
                    return str;
                }
            }
            return CodeInputView.EMPTY_TEXT;
        } catch (Exception e12) {
            str = CodeInputView.EMPTY_TEXT;
            e10 = e12;
        }
    }

    public static String c() {
        long blockSize;
        File externalStorageDirectory;
        try {
            if (!"mounted".equals(Environment.getExternalStorageState()) || (externalStorageDirectory = Environment.getExternalStorageDirectory()) == null) {
                blockSize = 0;
            } else {
                StatFs statFs = new StatFs(externalStorageDirectory.getPath());
                blockSize = ((long) statFs.getBlockSize()) * ((long) statFs.getAvailableBlocks());
            }
        } catch (Throwable th2) {
            o.b.e("SEC_SDK-tool", th2);
        }
        return e.b(blockSize, CodeInputView.EMPTY_TEXT);
    }

    @SuppressLint({"HardwareIds", "MissingPermission"})
    public static String d(Context context) {
        String deviceId;
        if (!d.v(context, "android.permission.READ_PHONE_STATE")) {
            return CodeInputView.EMPTY_TEXT;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            deviceId = telephonyManager != null ? telephonyManager.getDeviceId() : CodeInputView.EMPTY_TEXT;
        } catch (Throwable th2) {
            o.b.e("SEC_SDK-tool", th2);
        }
        return deviceId == null ? CodeInputView.EMPTY_TEXT : deviceId;
    }

    public static String e() {
        String str = CodeInputView.EMPTY_TEXT;
        try {
            while (true) {
                String string = CodeInputView.EMPTY_TEXT;
                for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                    try {
                        if (networkInterface != null && networkInterface.getName() != null && "wlan0".equalsIgnoreCase(networkInterface.getName())) {
                            byte[] hardwareAddress = networkInterface.getHardwareAddress();
                            if (hardwareAddress != null) {
                                StringBuilder sb2 = new StringBuilder();
                                for (byte b10 : hardwareAddress) {
                                    sb2.append(String.format("%02X:", Integer.valueOf(b10 & 255)));
                                }
                                if (sb2.length() > 0) {
                                    sb2.deleteCharAt(sb2.length() - 1);
                                }
                                string = sb2.toString();
                            }
                        }
                    } catch (Exception e10) {
                        e = e10;
                        str = string;
                        o.b.e("SEC_SDK-tool", e);
                        return str;
                    }
                }
                return string;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    public static String f() {
        InputStreamReader inputStreamReader;
        FileInputStream fileInputStream;
        String strTrim = "-1";
        LineNumberReader lineNumberReader = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(new File("/proc/cpuinfo"));
                try {
                    inputStreamReader = new InputStreamReader(fileInputStream2);
                    try {
                        LineNumberReader lineNumberReader2 = new LineNumberReader(inputStreamReader);
                        for (int i10 = 1; i10 < 100; i10++) {
                            try {
                                String line = lineNumberReader2.readLine();
                                if (line == null) {
                                    break;
                                }
                                if (line.contains("Hardware")) {
                                    strTrim = line.substring(line.indexOf(":") + 1, line.length()).trim();
                                    break;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                lineNumberReader = lineNumberReader2;
                                fileInputStream = fileInputStream2;
                                try {
                                    o.b.e("SEC_SDK-tool", th);
                                    if (lineNumberReader != null) {
                                        try {
                                            lineNumberReader.close();
                                        } catch (Throwable unused) {
                                        }
                                    }
                                    if (inputStreamReader != null) {
                                        try {
                                            inputStreamReader.close();
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                    if (fileInputStream != null) {
                                    }
                                    return strTrim;
                                } finally {
                                    if (lineNumberReader != null) {
                                        try {
                                            lineNumberReader.close();
                                        } catch (Throwable unused3) {
                                        }
                                    }
                                    if (inputStreamReader != null) {
                                        try {
                                            inputStreamReader.close();
                                        } catch (Throwable unused4) {
                                        }
                                    }
                                    if (fileInputStream != null) {
                                        try {
                                            fileInputStream.close();
                                        } catch (Throwable unused5) {
                                        }
                                    }
                                }
                            }
                        }
                        try {
                            lineNumberReader2.close();
                        } catch (Throwable unused6) {
                        }
                        try {
                            inputStreamReader.close();
                        } catch (Throwable unused7) {
                        }
                        fileInputStream2.close();
                    } catch (Throwable th3) {
                        fileInputStream = fileInputStream2;
                        th = th3;
                    }
                } catch (Throwable th4) {
                    fileInputStream = fileInputStream2;
                    th = th4;
                    inputStreamReader = null;
                }
            } catch (Throwable unused8) {
            }
        } catch (Throwable th5) {
            th = th5;
            inputStreamReader = null;
            fileInputStream = null;
        }
        return strTrim;
    }

    @SuppressLint({"MissingPermission", "HardwareIds"})
    public static String g(Context context) {
        String subscriberId;
        if (!d.v(context, "android.permission.READ_PHONE_STATE")) {
            return CodeInputView.EMPTY_TEXT;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            subscriberId = telephonyManager != null ? telephonyManager.getSubscriberId() : CodeInputView.EMPTY_TEXT;
        } catch (Throwable th2) {
            o.b.e("SEC_SDK-tool", th2);
        }
        return subscriberId == null ? CodeInputView.EMPTY_TEXT : subscriberId;
    }

    public static String h() {
        try {
            return String.valueOf(new File("/sys/devices/system/cpu/").listFiles(new C0156a()).length);
        } catch (Throwable th2) {
            o.b.e("SEC_SDK-tool", th2);
            return "1";
        }
    }

    @SuppressLint({"HardwareIds"})
    public static String i(Context context) {
        String macAddress;
        if (!d.v(context, "android.permission.ACCESS_WIFI_STATE")) {
            return CodeInputView.EMPTY_TEXT;
        }
        try {
            WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
            if (wifiManager != null) {
                macAddress = wifiManager.getConnectionInfo().getMacAddress();
                try {
                    if (d.y(macAddress) || "02:00:00:00:00:00".equals(macAddress)) {
                        macAddress = e();
                    }
                    if (d.y(macAddress) || "02:00:00:00:00:00".equals(macAddress)) {
                        macAddress = b();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    o.b.e("SEC_SDK-tool", th);
                }
            } else {
                macAddress = CodeInputView.EMPTY_TEXT;
            }
        } catch (Throwable th3) {
            th = th3;
            macAddress = CodeInputView.EMPTY_TEXT;
        }
        return "02:00:00:00:00:00".equals(macAddress) ? CodeInputView.EMPTY_TEXT : macAddress;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x005d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x0050 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x0051  */
    /* JADX WARN: Code duplicated, block: B:38:0x0063 A[Catch: all -> 0x0085, TryCatch #5 {all -> 0x0085, blocks: (B:36:0x005d, B:38:0x0063, B:40:0x0069, B:42:0x0073, B:44:0x007e), top: B:96:0x005d }] */
    public static String j() {
        Throwable th2;
        BufferedReader bufferedReader;
        FileReader fileReader;
        String strTrim;
        Throwable th3;
        BufferedReader bufferedReader2;
        FileReader fileReader2;
        String line;
        String[] strArrSplit;
        String strTrim2 = CodeInputView.EMPTY_TEXT;
        FileReader fileReader3 = null;
        try {
            fileReader = new FileReader("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq");
            try {
                bufferedReader = new BufferedReader(fileReader, AHEWidgetNode.AHE_WIDGET_NODE_IS_PRE_RENDERED);
                try {
                    String line2 = bufferedReader.readLine();
                    if (d.y(line2)) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable unused) {
                        }
                        try {
                            fileReader.close();
                        } catch (Throwable unused2) {
                        }
                        strTrim = CodeInputView.EMPTY_TEXT;
                    } else {
                        strTrim = line2.trim();
                        try {
                            bufferedReader.close();
                        } catch (Throwable unused3) {
                        }
                        try {
                            fileReader.close();
                        } catch (Throwable unused4) {
                        }
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    try {
                        o.b.e("SEC_SDK-tool", th2);
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable unused5) {
                            }
                        }
                        if (fileReader != null) {
                        }
                        strTrim = CodeInputView.EMPTY_TEXT;
                        if (!d.y(strTrim)) {
                            return strTrim;
                        }
                        try {
                            try {
                                fileReader2 = new FileReader("/proc/cpuinfo");
                                try {
                                    bufferedReader2 = new BufferedReader(fileReader2, AHEWidgetNode.AHE_WIDGET_NODE_IS_PRE_RENDERED);
                                    while (true) {
                                        try {
                                            line = bufferedReader2.readLine();
                                            if (line != null) {
                                                break;
                                            }
                                            if (!d.y(line)) {
                                                strArrSplit = line.split(":");
                                                if (strArrSplit.length > 1) {
                                                    continue;
                                                }
                                            }
                                        } catch (Throwable th5) {
                                            th3 = th5;
                                            fileReader3 = fileReader2;
                                            try {
                                                o.b.e("SEC_SDK-tool", th3);
                                                if (fileReader3 != null) {
                                                    try {
                                                        fileReader3.close();
                                                    } catch (Throwable unused6) {
                                                    }
                                                }
                                                if (bufferedReader2 != null) {
                                                }
                                                return strTrim2;
                                            } finally {
                                                if (fileReader3 != null) {
                                                    try {
                                                        fileReader3.close();
                                                    } catch (Throwable unused7) {
                                                    }
                                                }
                                                if (bufferedReader2 != null) {
                                                    try {
                                                        bufferedReader2.close();
                                                    } catch (Throwable unused8) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    try {
                                        fileReader2.close();
                                    } catch (Throwable unused9) {
                                    }
                                    bufferedReader2.close();
                                } catch (Throwable th6) {
                                    th3 = th6;
                                    bufferedReader2 = null;
                                }
                            } catch (Throwable unused10) {
                            }
                        } catch (Throwable th7) {
                            th3 = th7;
                            bufferedReader2 = null;
                        }
                        return strTrim2;
                    } catch (Throwable th8) {
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable unused11) {
                            }
                        }
                        if (fileReader == null) {
                            throw th8;
                        }
                        try {
                            fileReader.close();
                            throw th8;
                        } catch (Throwable unused12) {
                            throw th8;
                        }
                    }
                }
            } catch (Throwable th9) {
                th2 = th9;
                bufferedReader = null;
            }
        } catch (Throwable th10) {
            th2 = th10;
            bufferedReader = null;
            fileReader = null;
        }
        if (!d.y(strTrim)) {
            return strTrim;
        }
        fileReader2 = new FileReader("/proc/cpuinfo");
        bufferedReader2 = new BufferedReader(fileReader2, AHEWidgetNode.AHE_WIDGET_NODE_IS_PRE_RENDERED);
        while (true) {
            line = bufferedReader2.readLine();
            if (line != null) {
                break;
            }
            if (!d.y(line)) {
                strArrSplit = line.split(":");
                if (strArrSplit.length > 1 && strArrSplit[0].contains("BogoMIPS")) {
                    strTrim2 = strArrSplit[1].trim();
                    break;
                }
            }
        }
        fileReader2.close();
        bufferedReader2.close();
        return strTrim2;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x007c  */
    public static String k(Context context) {
        String str;
        try {
            if (d.v(context, "android.permission.ACCESS_NETWORK_STATE")) {
                try {
                    ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                    str = null;
                    NetworkInfo activeNetworkInfo = connectivityManager == null ? null : connectivityManager.getActiveNetworkInfo();
                    if (activeNetworkInfo != null) {
                        if (activeNetworkInfo.getType() == 1) {
                            str = "WIFI";
                        } else if (activeNetworkInfo.getType() == 0) {
                            int subtype = activeNetworkInfo.getSubtype();
                            if (subtype == 4 || subtype == 1 || subtype == 2 || subtype == 7 || subtype == 11) {
                                str = "2G";
                            } else if (subtype == 3 || subtype == 5 || subtype == 6 || subtype == 8 || subtype == 9 || subtype == 10 || subtype == 12 || subtype == 14 || subtype == 15) {
                                str = "3G";
                            } else {
                                str = subtype == 13 ? "4G" : "UNKNOW";
                            }
                        } else {
                            str = CodeInputView.EMPTY_TEXT;
                        }
                    }
                } catch (Throwable th2) {
                    o.b.e("SEC_SDK-tool", th2);
                }
            } else {
                str = CodeInputView.EMPTY_TEXT;
            }
            String strN = n();
            if (!d.A(str) || !d.A(strN)) {
                return CodeInputView.EMPTY_TEXT;
            }
            return str + ":" + n();
        } catch (Throwable th3) {
            o.b.e("SEC_SDK-tool", th3);
            return CodeInputView.EMPTY_TEXT;
        }
    }

    public static String l(Context context) {
        try {
            return CodeInputView.EMPTY_TEXT + context.getResources().getDisplayMetrics().heightPixels;
        } catch (Throwable th2) {
            o.b.e("SEC_SDK-tool", th2);
            return CodeInputView.EMPTY_TEXT;
        }
    }

    public static String m(Context context) {
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            return Integer.toString(displayMetrics.widthPixels) + "*" + Integer.toString(displayMetrics.heightPixels);
        } catch (Throwable th2) {
            o.b.e("SEC_SDK-tool", th2);
            return CodeInputView.EMPTY_TEXT;
        }
    }

    public static String n() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet4Address)) {
                        return inetAddressNextElement.getHostAddress();
                    }
                }
            }
            return CodeInputView.EMPTY_TEXT;
        } catch (Throwable th2) {
            o.b.e("SEC_SDK-tool", th2);
            return CodeInputView.EMPTY_TEXT;
        }
    }

    public static String o(Context context) {
        try {
            return CodeInputView.EMPTY_TEXT + context.getResources().getDisplayMetrics().widthPixels;
        } catch (Throwable th2) {
            o.b.e("SEC_SDK-tool", th2);
            return CodeInputView.EMPTY_TEXT;
        }
    }

    public static long p() {
        try {
            if (f14630a == 0) {
                f14630a = System.currentTimeMillis() - SystemClock.elapsedRealtime();
            }
        } catch (Throwable unused) {
        }
        return f14630a;
    }

    public static String q(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager != null) {
                int i10 = audioManager.getRingerMode() == 0 ? 1 : 0;
                int streamVolume = audioManager.getStreamVolume(0);
                int streamVolume2 = audioManager.getStreamVolume(1);
                int streamVolume3 = audioManager.getStreamVolume(2);
                int streamVolume4 = audioManager.getStreamVolume(3);
                int streamVolume5 = audioManager.getStreamVolume(4);
                jSONObject.put("ringermode", CodeInputView.EMPTY_TEXT + i10);
                jSONObject.put("call", CodeInputView.EMPTY_TEXT + streamVolume);
                jSONObject.put("system", CodeInputView.EMPTY_TEXT + streamVolume2);
                jSONObject.put("ring", CodeInputView.EMPTY_TEXT + streamVolume3);
                jSONObject.put("music", CodeInputView.EMPTY_TEXT + streamVolume4);
                jSONObject.put("alarm", CodeInputView.EMPTY_TEXT + streamVolume5);
            }
        } catch (Throwable th2) {
            o.b.e("SEC_SDK-tool", th2);
        }
        return jSONObject.toString();
    }

    public static String r(Context context) {
        String bssid;
        if (!d.v(context, "android.permission.ACCESS_FINE_LOCATION") && (!d.v(context, "android.permission.ACCESS_COARSE_LOCATION") || Build.VERSION.SDK_INT <= 27)) {
            return CodeInputView.EMPTY_TEXT;
        }
        try {
            WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
            bssid = (wifiManager == null || !wifiManager.isWifiEnabled()) ? CodeInputView.EMPTY_TEXT : wifiManager.getConnectionInfo().getBSSID();
        } catch (Throwable th2) {
            o.b.e("SEC_SDK-tool", th2);
        }
        return bssid == null ? CodeInputView.EMPTY_TEXT : bssid;
    }
}
