package com.iap.ac.android.common.utils;

import android.content.Context;
import android.taobao.windvane.jsbridge.api.d;
import android.text.TextUtils;
import com.iap.ac.android.common.log.ACLog;
import com.taobao.accs.data.Message;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.regex.Pattern;
import m0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class DeviceUtils {
    public static final int DEVICEINFO_NO_INIT = -100;
    public static final int DEVICEINFO_UNKNOWN = -1;
    private static final String SHARED_PREFERENCE_DEVICE_ID = "SHARE_PREFERENCE_DEVICE_ID";
    private static final String SHARED_PREFERENCE_DEVICE_ID_UUID = "SHARED_PREFERENCE_DEVICE_ID_UUID";
    private static final String TAG = "DeviceUtils";
    private static String sClientKey;
    private static String sTerminalIdentifier;
    private static final FileFilter CPU_FILTER = new FileFilter() { // from class: com.iap.ac.android.common.utils.DeviceUtils.1
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            String name = file.getName();
            if (!name.startsWith("cpu")) {
                return false;
            }
            for (int i = 3; i < name.length(); i++) {
                if (!Character.isDigit(name.charAt(i))) {
                    return false;
                }
            }
            return true;
        }
    };
    static int sCoreNum = -100;

    private DeviceUtils() {
    }

    public static String generateClientKey(Context context, String str) {
        if (sClientKey == null) {
            if (TextUtils.isEmpty(str) || context == null) {
                ACLog.e(TAG, "can not generate terminal identifier cause of the input deviceId is empty.");
            } else {
                String strB = d.b(str, context.getPackageName());
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                    messageDigest.reset();
                    byte[] bArrDigest = messageDigest.digest(strB.getBytes());
                    sClientKey = String.format("%0" + (bArrDigest.length * 2) + "X", new BigInteger(1, bArrDigest));
                } catch (NoSuchAlgorithmException e) {
                    ACLog.e(TAG, "can not generate terminal identifier cause of sha-256 algorithm not found.", e);
                }
            }
        }
        return sClientKey;
    }

    public static String generateTerminalIdentifier(Context context, String str) {
        if (sTerminalIdentifier == null) {
            if (TextUtils.isEmpty(str) || context == null) {
                ACLog.e(TAG, "can not generate terminal identifier cause of the input deviceId is empty.");
            } else {
                StringBuilder sbA = b.a(str);
                sbA.append(context.getPackageName());
                String string = sbA.toString();
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                    messageDigest.reset();
                    byte[] bArrDigest = messageDigest.digest(string.getBytes());
                    sTerminalIdentifier = String.format("%0" + (bArrDigest.length * 2) + "X", new BigInteger(1, bArrDigest));
                } catch (NoSuchAlgorithmException e) {
                    ACLog.e(TAG, "can not generate terminal identifier cause of sha-256 algorithm not found.", e);
                }
            }
        }
        return sTerminalIdentifier;
    }

    private static int getCoresFromCPUFileList() {
        return new File("/sys/devices/system/cpu/").listFiles(CPU_FILTER).length;
    }

    private static int getCoresFromFileInfo(String str) throws Throwable {
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                int coresFromFileString = getCoresFromFileString(new BufferedReader(new InputStreamReader(fileInputStream2)).readLine());
                try {
                    fileInputStream2.close();
                } catch (Throwable unused) {
                }
                return coresFromFileString;
            } catch (IOException unused2) {
                fileInputStream = fileInputStream2;
                if (fileInputStream == null) {
                    return -1;
                }
                try {
                    fileInputStream.close();
                    return -1;
                } catch (Throwable unused3) {
                    return -1;
                }
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable unused4) {
                    }
                }
                throw th;
            }
        } catch (IOException unused5) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static int getCoresFromFileString(String str) {
        if (str == null || !str.matches("0-[\\d]+$")) {
            return -1;
        }
        return Integer.valueOf(str.substring(2)).intValue() + 1;
    }

    @Deprecated
    public static String getIMEI(Context context) {
        ACLog.e(TAG, "getIMEI interface is deprecated, please use the other interface instead, it will return null");
        return null;
    }

    public static int getNumberOfCPUCores() {
        int i = sCoreNum;
        if (i == -1) {
            return i;
        }
        if (i == -100) {
            synchronized (DeviceUtils.class) {
                try {
                    int coresFromFileInfo = getCoresFromFileInfo("/sys/devices/system/cpu/possible");
                    sCoreNum = coresFromFileInfo;
                    if (coresFromFileInfo == -1) {
                        sCoreNum = getCoresFromFileInfo("/sys/devices/system/cpu/present");
                    }
                    if (sCoreNum == -1) {
                        sCoreNum = getCoresFromCPUFileList();
                    }
                } catch (Throwable unused) {
                    sCoreNum = -1;
                }
            }
        }
        return sCoreNum;
    }

    public static long getTotalMemory() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), Message.FLAG_REQ_BIT2);
            String strTrim = Pattern.compile("[^0-9]").matcher(bufferedReader.readLine()).replaceAll("").trim();
            bufferedReader.close();
            return Long.parseLong(strTrim);
        } catch (Exception e) {
            ACLog.w(TAG, e);
            return 0L;
        }
    }
}
