package com.taobao.tao.log;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.aliexpress.framework.pojo.MailingAddress;
import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import com.alipay.android.phone.mobilesdk.socketcraft.monitor.MonitorItemConstants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import m0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TLogUtils {
    public static String DATE_TO_STRING_SHORT_PATTERN = "yyyyMMdd";

    public static boolean checkNetworkIsWifi(Context context) {
        return ((ConnectivityManager) context.getSystemService("connectivity")).getNetworkInfo(1).getState() == NetworkInfo.State.CONNECTED;
    }

    public static boolean cleanDir(File file) {
        if (!file.exists()) {
            return false;
        }
        if (!file.isDirectory()) {
            return file.delete();
        }
        File[] fileArrListFiles = file.listFiles();
        boolean zCleanDir = true;
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            for (File file2 : fileArrListFiles) {
                zCleanDir &= cleanDir(file2);
            }
        }
        file.delete();
        return zCleanDir;
    }

    public static LogLevel convertLogLevel(String str) {
        LogLevel logLevel = LogLevel.L;
        if (MailingAddress.ADDRESS_STATUS_ERROR.equalsIgnoreCase(str)) {
            return LogLevel.E;
        }
        if ("WARN".equalsIgnoreCase(str)) {
            return LogLevel.W;
        }
        if (MonitorItemConstants.LEVEL_INFO.equalsIgnoreCase(str)) {
            return LogLevel.I;
        }
        if ("DEBUG".equalsIgnoreCase(str)) {
            return LogLevel.D;
        }
        return "VERBOSE".equalsIgnoreCase(str) ? LogLevel.V : logLevel;
    }

    public static boolean deleteDir(File file) {
        if (cleanDir(file) && file.exists()) {
            return file.delete();
        }
        return false;
    }

    public static String getDay(long j12) {
        return new SimpleDateFormat(DATE_TO_STRING_SHORT_PATTERN).format(new Date(j12));
    }

    @Nullable
    public static String[] getDays(int i12) {
        if (i12 == 0) {
            return null;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long[] jArr = new long[i12];
            String[] strArr = new String[i12];
            for (int i13 = 0; i13 < i12; i13++) {
                jArr[i13] = jCurrentTimeMillis - (((long) i13) * 86400000);
            }
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DATE_TO_STRING_SHORT_PATTERN);
            for (int i14 = 0; i14 < i12; i14++) {
                strArr[i14] = simpleDateFormat.format(new Date(jArr[i14]));
            }
            return strArr;
        } catch (Exception e12) {
            e12.printStackTrace();
            return null;
        }
    }

    public static String getNetWorkType(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return "NOT_NETWORK";
        }
        int type = activeNetworkInfo.getType();
        if (type == 1) {
            return "WIFI";
        }
        if (type != 0) {
            return null;
        }
        switch (activeNetworkInfo.getSubtype()) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return "2G";
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return "3G";
            case 13:
                return "4G";
            default:
                return null;
        }
    }

    public static boolean isAPKDebug(Context context) {
        try {
            return (context.getApplicationInfo().flags & 2) != 0;
        } catch (Exception unused) {
        }
    }

    public static boolean isInnerUser(Context context) {
        SharedPreferences sharedPreferences;
        if (context == null || (sharedPreferences = context.getSharedPreferences("DiagnoseSP", 0)) == null) {
            return false;
        }
        return sharedPreferences.getBoolean("is_inner_user", false);
    }

    public static Map<String, LogLevel> makeModule(String str) {
        String[] strArrSplit;
        if (TextUtils.isEmpty(str) || str.equalsIgnoreCase(TLogConstant.TLOG_MODULE_OFF) || (strArrSplit = str.split(",")) == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (String str2 : strArrSplit) {
            String[] strArrSplit2 = str2.split("@");
            if (strArrSplit2 != null && strArrSplit2.length > 0) {
                if (strArrSplit2.length == 1) {
                    map.put(strArrSplit2[0], LogLevel.N);
                } else if (strArrSplit2.length == 2) {
                    map.put(strArrSplit2[0], convertLogLevel(strArrSplit2[1]));
                }
            }
        }
        return map;
    }

    public static String read(String str) {
        File file = new File(str);
        if (!file.exists()) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            String string = sb2.toString();
                            bufferedReader.close();
                            fileInputStream.close();
                            return string;
                        }
                        sb2.append(line);
                    } catch (Throwable th2) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                    try {
                        fileInputStream.close();
                    } catch (Throwable th4) {
                        th.addSuppressed(th4);
                    }
                    throw th;
                }
            } catch (Throwable th5) {
                fileInputStream.close();
                throw th5;
            }
        } catch (Exception e12) {
            e12.printStackTrace();
            return null;
        }
    }

    public static boolean realCleanDir(@NonNull File file) {
        if (!file.exists() || !file.isDirectory()) {
            return false;
        }
        File[] fileArrListFiles = file.listFiles();
        boolean zCleanDir = true;
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            for (File file2 : fileArrListFiles) {
                zCleanDir &= cleanDir(file2);
            }
        }
        return zCleanDir;
    }

    @Nullable
    public static List<File> searchFilesByRegex(File file, String str) {
        ArrayList arrayList = null;
        if (file != null && file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return null;
            }
            arrayList = new ArrayList();
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    List<File> listSearchFilesByRegex = searchFilesByRegex(file2, str);
                    if (listSearchFilesByRegex != null && !listSearchFilesByRegex.isEmpty()) {
                        arrayList.addAll(listSearchFilesByRegex);
                    }
                } else if (file2.exists() && file2.getName().matches(str)) {
                    arrayList.add(file2);
                }
            }
        }
        return arrayList;
    }

    public static void write(String str, String str2) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(str);
            try {
                FileChannel channel = fileOutputStream.getChannel();
                try {
                    channel.write(Charset.forName("utf8").encode(str2));
                    channel.close();
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th5) {
                    th4.addSuppressed(th5);
                }
                throw th4;
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    public static boolean zipFile(List<File> list, File file) {
        if (file == null) {
            return false;
        }
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(file));
            try {
                WritableByteChannel writableByteChannelNewChannel = Channels.newChannel(zipOutputStream);
                try {
                    Iterator<File> it = list.iterator();
                    while (it.hasNext()) {
                        zipToStream(it.next(), null, zipOutputStream, writableByteChannelNewChannel);
                    }
                    if (writableByteChannelNewChannel != null) {
                        writableByteChannelNewChannel.close();
                    }
                    zipOutputStream.close();
                    return true;
                } catch (Throwable th2) {
                    if (writableByteChannelNewChannel != null) {
                        try {
                            writableByteChannelNewChannel.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                try {
                    zipOutputStream.close();
                } catch (Throwable th5) {
                    th4.addSuppressed(th5);
                }
                throw th4;
            }
        } catch (Exception e12) {
            e12.printStackTrace();
            if (file.exists()) {
                file.delete();
            }
            return false;
        }
    }

    private static void zipToStream(File file, String str, ZipOutputStream zipOutputStream, WritableByteChannel writableByteChannel) {
        String string;
        if (file == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            string = file.getName();
        } else {
            StringBuilder sbA = b.a(str);
            sbA.append(file.getName());
            string = sbA.toString();
        }
        try {
            if (file.isDirectory()) {
                String str2 = string + MMYYInputEditText.Separator;
                zipOutputStream.putNextEntry(new ZipEntry(str2));
                zipOutputStream.closeEntry();
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    for (File file2 : fileArrListFiles) {
                        zipToStream(file2, str2, zipOutputStream, writableByteChannel);
                    }
                    return;
                }
                return;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    try {
                        zipOutputStream.putNextEntry(new ZipEntry(string));
                        channel.transferTo(0L, file.length(), writableByteChannel);
                        zipOutputStream.closeEntry();
                        channel.close();
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        if (channel == null) {
                            throw th2;
                        }
                        try {
                            channel.close();
                            throw th2;
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                            throw th2;
                        }
                        e.printStackTrace();
                    }
                } catch (Throwable th4) {
                    try {
                        fileInputStream.close();
                        throw th4;
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                        throw th4;
                    }
                }
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        } catch (Exception e13) {
            e13.printStackTrace();
        }
    }
}
