package com.taobao.tao.log.statistics;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.taobao.tao.log.TLogConfig;
import com.taobao.tao.log.TLogConstant;
import com.taobao.tao.log.TLogUtils;
import com.taobao.tao.log.utils.TLogFileManager;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TLogStatisticsManager {
    private static final String SP_KEY_FILE_DATE = "tlog_file_statistics_timestamp";
    private static final String TAG = "TLogStatistics";
    private static boolean isEnable = false;
    private static boolean isFileSizeEnable = false;

    public static void init(Context context, int i, int i2) {
        if (i > 10000 || i < 0) {
            i = TLogConstant.DEFAULT_STATISTICS_RATE;
        }
        if (i2 > 10000 || i2 < 0) {
            i2 = 2000;
        }
        try {
            int iNextInt = new Random().nextInt(10000);
            boolean z = iNextInt < i;
            isEnable = z;
            isFileSizeEnable = iNextInt < i2;
            String.format("TLog statistic ut_enable=%b, file_enable=%b, randomRate=%d, configRate=%d，fileRate=%d", Boolean.valueOf(z), Boolean.valueOf(isFileSizeEnable), Integer.valueOf(iNextInt), Integer.valueOf(i), Integer.valueOf(i2));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean isIsEnable() {
        return isEnable;
    }

    public static void statisticsFile(Context context) {
        SharedPreferences sharedPreferences;
        try {
            if (TLogConfig.isInnerUser() || (isEnable && isFileSizeEnable)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                String day = TLogUtils.getDay(jCurrentTimeMillis);
                SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                String string = defaultSharedPreferences.getString(SP_KEY_FILE_DATE, "");
                if (!TextUtils.isEmpty(day) && !day.equals(string)) {
                    String day2 = TLogUtils.getDay(jCurrentTimeMillis - 86400000);
                    ArrayList arrayList = new ArrayList();
                    Iterator<String> it = TLogFileManager.getAllLogs().iterator();
                    long length = 0;
                    long length2 = 0;
                    int i = 0;
                    int i2 = 0;
                    while (it.hasNext()) {
                        File file = new File(it.next());
                        if (file.exists() && file.isFile()) {
                            i++;
                            length += file.length();
                            String name = file.getName();
                            int iIndexOf = name.indexOf("_");
                            int iIndexOf2 = name.indexOf(TLogFileManager.LOG_SUFFIX_DATA);
                            sharedPreferences = defaultSharedPreferences;
                            if (iIndexOf2 == -1) {
                                iIndexOf2 = name.indexOf(TLogFileManager.LOG_SUFFIX_TLOG);
                            }
                            if (iIndexOf != -1 && iIndexOf2 != -1) {
                                String strSubstring = name.substring(iIndexOf + 1, iIndexOf2);
                                if (!arrayList.contains(strSubstring)) {
                                    arrayList.add(strSubstring);
                                }
                                if (strSubstring.equals(day2)) {
                                    i2++;
                                    length2 += file.length();
                                }
                            }
                        } else {
                            sharedPreferences = defaultSharedPreferences;
                        }
                        defaultSharedPreferences = sharedPreferences;
                    }
                    TLogEventHelper.fileSizeEvent(i, length, arrayList.size(), i2, length2);
                    defaultSharedPreferences.edit().putString(SP_KEY_FILE_DATE, day).apply();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
