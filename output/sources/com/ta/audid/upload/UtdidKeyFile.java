package com.ta.audid.upload;

import android.content.Context;
import android.os.Environment;
import android.provider.Settings;
import android.taobao.windvane.embed.a;
import android.text.TextUtils;
import aq0.a0;
import com.ta.audid.Variables;
import com.ta.audid.permission.PermissionUtils;
import com.ta.audid.utils.FileUtils;
import com.ta.audid.utils.UtdidLogger;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class UtdidKeyFile {
    private static final String AUDID_FILE_DIR = a0.b(new StringBuilder(".UTSystemConfig"), File.separator, "Global");
    private static final String AUDID_FILE_NAME = "cec06585501c9775";
    private static final String AUDID_NOT_UPLOAD = "3c9b584e65e6c983";
    private static final String UTDID_FILE_APPUTDID = "4635b664f789000d";
    private static final String UTDID_FILE_DIR = ".7934039a7252be16";
    private static final String UTDID_FILE_ECDID_UTDID = "d48d3759078396c6";
    private static final String UTDID_FILE_LOCK = "9983c160aa044115";
    private static final String UTDID_FILE_SYNCUTDIDLOCK = "a325712a39bd320a";
    private static final String UTDID_FILE_UTDID = "7934039a7252be16";

    public static boolean enableUpload(Context context) {
        try {
            return !context.getFileStreamPath(AUDID_NOT_UPLOAD).exists();
        } catch (Exception unused) {
            return true;
        }
    }

    private static String getAppUtdidFilePath() {
        Context context = Variables.getInstance().getContext();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getUtdidAppRootFileDir(context));
        String strB = a0.b(sb2, File.separator, UTDID_FILE_APPUTDID);
        UtdidLogger.sd("", strB);
        return strB;
    }

    private static String getAudidFilePath() {
        if (!PermissionUtils.checkStoragePermissionGranted(Variables.getInstance().getContext())) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getUtdidSdcardRootFileDir());
        return a0.b(sb2, File.separator, AUDID_FILE_NAME);
    }

    public static String getEcdidUtdidPath() {
        Context context = Variables.getInstance().getContext();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getUtdidAppRootFileDir(context));
        return a0.b(sb2, File.separator, UTDID_FILE_ECDID_UTDID);
    }

    public static String getFileLockPath() {
        Context context = Variables.getInstance().getContext();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getUtdidAppRootFileDir(context));
        return a0.b(sb2, File.separator, UTDID_FILE_LOCK);
    }

    private static String getSdcardUtdidFilePath() {
        if (!PermissionUtils.checkStoragePermissionGranted(Variables.getInstance().getContext())) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getUtdidSdcardRootFileDir());
        return a0.b(sb2, File.separator, UTDID_FILE_UTDID);
    }

    public static String getSyncUtdidFileLockPath() {
        Context context = Variables.getInstance().getContext();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getUtdidAppRootFileDir(context));
        return a0.b(sb2, File.separator, UTDID_FILE_SYNCUTDIDLOCK);
    }

    private static String getUtdidAppRootFileDir(Context context) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(context.getFilesDir().getAbsolutePath());
        String strB = a0.b(sb2, File.separator, UTDID_FILE_DIR);
        UtdidLogger.sd("", a.c("UtdidAppRoot dir:", strB));
        FileUtils.isDirExist(strB);
        return strB;
    }

    public static String getUtdidFromSettings(Context context) {
        try {
            return Settings.System.getString(context.getContentResolver(), UTDID_FILE_UTDID);
        } catch (Exception unused) {
            return null;
        }
    }

    private static String getUtdidSdcardRootFileDir() {
        String str = Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + AUDID_FILE_DIR;
        UtdidLogger.sd("", a.c("SdcardRoot dir:", str));
        FileUtils.isDirExist(str);
        return str;
    }

    public static String readAppUtdidFile() {
        try {
            return FileUtils.readFile(getAppUtdidFilePath());
        } catch (Exception unused) {
            return null;
        }
    }

    public static String readAudidFile() throws Throwable {
        try {
            String audidFilePath = getAudidFilePath();
            if (!TextUtils.isEmpty(audidFilePath)) {
                String file = FileUtils.readFile(audidFilePath);
                if (TextUtils.isEmpty(file) || file.length() == 32 || file.length() == 36) {
                    return file;
                }
                return null;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static String readSdcardUtdidFile() {
        try {
            String sdcardUtdidFilePath = getSdcardUtdidFilePath();
            if (TextUtils.isEmpty(sdcardUtdidFilePath)) {
                return null;
            }
            return FileUtils.readFile(sdcardUtdidFilePath);
        } catch (Exception unused) {
            return null;
        }
    }

    public static void writeAppUtdidFile(String str) {
        try {
            UtdidLogger.d();
            FileUtils.saveFile(getAppUtdidFilePath(), str);
        } catch (Throwable unused) {
        }
    }

    public static void writeAudidFile(String str) throws Throwable {
        try {
            UtdidLogger.sd("", "audid:" + str);
            String audidFilePath = getAudidFilePath();
            if (TextUtils.isEmpty(audidFilePath)) {
                return;
            }
            if (TextUtils.isEmpty(str) || str.length() == 32 || str.length() == 36) {
                FileUtils.saveFile(audidFilePath, str);
            }
        } catch (Exception unused) {
        }
    }

    public static void writeSdcardUtdidFile(String str) {
        try {
            String sdcardUtdidFilePath = getSdcardUtdidFilePath();
            if (TextUtils.isEmpty(sdcardUtdidFilePath)) {
                return;
            }
            FileUtils.saveFile(sdcardUtdidFilePath, str);
        } catch (Exception unused) {
        }
    }

    public static void writeUtdidToSettings(Context context, String str) {
        String string;
        try {
            string = Settings.System.getString(context.getContentResolver(), UTDID_FILE_UTDID);
        } catch (Exception unused) {
            string = null;
        }
        if (str.equals(string)) {
            return;
        }
        try {
            Settings.System.putString(context.getContentResolver(), UTDID_FILE_UTDID, str);
        } catch (Exception unused2) {
        }
    }
}
