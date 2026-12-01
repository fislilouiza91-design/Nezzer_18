package com.taobao.android.tcrash.core.anr;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.taobao.android.tcrash.config.Constants;
import com.taobao.android.tcrash.log.Logger;
import com.taobao.android.tcrash.utils.RuntimeUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class TracesFinder {
    private static final String TAG = "TracesFinder";
    private final File mAnrFile;
    private final Context mContext;

    public static class AnrDiskUtils {
        private static final String LAST_ANR_TIME = "LAST_ANR_TIME";

        private AnrDiskUtils() {
        }

        private static SharedPreferences getSP(Context context) {
            return context.getSharedPreferences(Constants.SHARED_PREFERENCES.SP_NAME, 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static String readLastTime(Context context) {
            return getSP(context).getString(LAST_ANR_TIME, "");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void writeLastTime(Context context, String str) {
            getSP(context).edit().putString(LAST_ANR_TIME, str).apply();
        }
    }

    public TracesFinder(Context context, File file) {
        this.mContext = context;
        this.mAnrFile = file;
    }

    public boolean found() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(this.mAnrFile));
            try {
                Pattern patternCompile = Pattern.compile("-----\\spid\\s(\\d+?)\\sat\\s(.+?)\\s-----");
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    if (!TextUtils.isEmpty(line)) {
                        Matcher matcher = patternCompile.matcher(line);
                        if (matcher.find()) {
                            matcher.group(1);
                            String strGroup = matcher.group(2);
                            String line2 = bufferedReader.readLine();
                            if (line2 != null) {
                                Matcher matcher2 = Pattern.compile("Cmd\\sline:\\s(.+)").matcher(line2);
                                if (!matcher2.find() || !matcher2.group(1).equals(RuntimeUtils.processName(this.mContext))) {
                                    break;
                                }
                                String lastTime = AnrDiskUtils.readLastTime(this.mContext);
                                if (strGroup.equals(lastTime)) {
                                    break;
                                }
                                AnrDiskUtils.writeLastTime(this.mContext, lastTime);
                                bufferedReader.close();
                                return true;
                            }
                            break;
                        }
                        e.printStackTrace();
                        Logger.e(TAG, "this is not my anr");
                        return false;
                    }
                }
                bufferedReader.close();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th4) {
                        th2.addSuppressed(th4);
                    }
                    throw th3;
                }
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        Logger.e(TAG, "this is not my anr");
        return false;
    }
}
