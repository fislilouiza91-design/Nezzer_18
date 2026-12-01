package com.ta.audid.utils;

import android.taobao.windvane.jsbridge.api.d;
import android.text.TextUtils;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class FileUtils {
    private static final String TAG = "FileUtils";

    public static boolean checkFileExistOnly(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return new File(str).exists();
        } catch (Exception e12) {
            UtdidLogger.se(TAG, e12, new Object[0]);
            return false;
        }
    }

    public static boolean delete(String str) {
        File file = new File(str);
        if (file.exists()) {
            return file.isFile() ? deleteFile(str) : deleteDirectory(str);
        }
        return false;
    }

    private static boolean deleteDirectory(String str) {
        String str2 = File.separator;
        if (!str.endsWith(str2)) {
            str = d.b(str, str2);
        }
        File file = new File(str);
        if (!file.exists() || !file.isDirectory()) {
            return false;
        }
        File[] fileArrListFiles = file.listFiles();
        boolean zDeleteDirectory = true;
        for (int i12 = 0; i12 < fileArrListFiles.length; i12++) {
            if (!fileArrListFiles[i12].isFile()) {
                if (fileArrListFiles[i12].isDirectory() && !(zDeleteDirectory = deleteDirectory(fileArrListFiles[i12].getAbsolutePath()))) {
                    break;
                }
            } else {
                zDeleteDirectory = deleteFile(fileArrListFiles[i12].getAbsolutePath());
                if (!zDeleteDirectory) {
                    break;
                }
            }
        }
        if (zDeleteDirectory) {
            return file.delete();
        }
        return false;
    }

    private static boolean deleteFile(String str) {
        File file = new File(str);
        if (file.exists() && file.isFile()) {
            return file.delete();
        }
        return false;
    }

    public static void isDirExist(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            File file = new File(str);
            if (file.exists()) {
                UtdidLogger.sd(TAG, "path exists", str);
            } else {
                UtdidLogger.sd(TAG, "mkdirs path", str, InsAccessToken.CREATED, Boolean.valueOf(file.mkdirs()));
            }
        } catch (Exception e12) {
            UtdidLogger.se(TAG, e12, new Object[0]);
        }
    }

    public static String readFile(String str) throws Throwable {
        InputStreamReader inputStreamReader = null;
        try {
            try {
                InputStreamReader inputStreamReader2 = new InputStreamReader(new FileInputStream(str));
                try {
                    char[] cArr = new char[100];
                    StringBuilder sb2 = new StringBuilder("");
                    while (true) {
                        int i12 = inputStreamReader2.read(cArr);
                        if (i12 == -1) {
                            String string = sb2.toString();
                            try {
                                inputStreamReader2.close();
                                return string;
                            } catch (Exception e12) {
                                UtdidLogger.se(TAG, e12, new Object[0]);
                                return string;
                            }
                        }
                        sb2.append(cArr, 0, i12);
                    }
                } catch (Exception e13) {
                    e = e13;
                    inputStreamReader = inputStreamReader2;
                    UtdidLogger.se(TAG, e, new Object[0]);
                    if (inputStreamReader != null) {
                        try {
                            inputStreamReader.close();
                        } catch (Exception e14) {
                            UtdidLogger.se(TAG, e14, new Object[0]);
                        }
                    }
                    return "";
                } catch (Throwable th2) {
                    th = th2;
                    inputStreamReader = inputStreamReader2;
                    if (inputStreamReader != null) {
                        try {
                            inputStreamReader.close();
                        } catch (Exception e15) {
                            UtdidLogger.se(TAG, e15, new Object[0]);
                        }
                    }
                    throw th;
                }
            } catch (Exception e16) {
                e = e16;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x006c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0060 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:? A[SYNTHETIC] */
    public static String readFileLine(String str) throws Throwable {
        FileReader fileReader;
        Throwable th2;
        BufferedReader bufferedReader;
        Exception e12;
        try {
            fileReader = new FileReader(str);
            try {
                bufferedReader = new BufferedReader(fileReader);
                try {
                    try {
                        String line = bufferedReader.readLine();
                        try {
                            bufferedReader.close();
                        } catch (Exception e13) {
                            UtdidLogger.se(TAG, e13, new Object[0]);
                        }
                        try {
                            fileReader.close();
                        } catch (Exception e14) {
                            UtdidLogger.se(TAG, e14, new Object[0]);
                        }
                        return line;
                    } catch (Exception e15) {
                        e12 = e15;
                        UtdidLogger.se(TAG, e12, new Object[0]);
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Exception e16) {
                                UtdidLogger.se(TAG, e16, new Object[0]);
                            }
                        }
                        if (fileReader == null) {
                            return "";
                        }
                        try {
                            fileReader.close();
                            return "";
                        } catch (Exception e17) {
                            UtdidLogger.se(TAG, e17, new Object[0]);
                            return "";
                        }
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Exception e18) {
                            UtdidLogger.se(TAG, e18, new Object[0]);
                        }
                    }
                    if (fileReader != null) {
                        throw th2;
                    }
                    try {
                        fileReader.close();
                        throw th2;
                    } catch (Exception e19) {
                        UtdidLogger.se(TAG, e19, new Object[0]);
                        throw th2;
                    }
                }
            } catch (Exception e22) {
                e12 = e22;
                bufferedReader = null;
            } catch (Throwable th4) {
                th2 = th4;
                bufferedReader = null;
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                if (fileReader != null) {
                    throw th2;
                }
                fileReader.close();
                throw th2;
            }
        } catch (Exception e23) {
            fileReader = null;
            e12 = e23;
            bufferedReader = null;
        } catch (Throwable th5) {
            fileReader = null;
            th2 = th5;
            bufferedReader = null;
        }
    }

    public static boolean saveFile(String str, String str2) throws Throwable {
        FileWriter fileWriter;
        BufferedWriter bufferedWriter = null;
        try {
            try {
                fileWriter = new FileWriter(new File(str));
                try {
                    BufferedWriter bufferedWriter2 = new BufferedWriter(fileWriter);
                    try {
                        bufferedWriter2.write(str2);
                        bufferedWriter2.flush();
                        try {
                            bufferedWriter2.close();
                        } catch (Exception e12) {
                            UtdidLogger.se(TAG, e12, new Object[0]);
                        }
                        try {
                            fileWriter.close();
                            return true;
                        } catch (Exception e13) {
                            UtdidLogger.se(TAG, e13, new Object[0]);
                            return true;
                        }
                    } catch (Exception e14) {
                        e = e14;
                        bufferedWriter = bufferedWriter2;
                        UtdidLogger.se(TAG, e, new Object[0]);
                        if (bufferedWriter != null) {
                            try {
                                bufferedWriter.close();
                            } catch (Exception e15) {
                                UtdidLogger.se(TAG, e15, new Object[0]);
                            }
                        }
                        if (fileWriter != null) {
                            try {
                                fileWriter.close();
                            } catch (Exception e16) {
                                UtdidLogger.se(TAG, e16, new Object[0]);
                            }
                        }
                        return false;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedWriter = bufferedWriter2;
                        if (bufferedWriter != null) {
                            try {
                                bufferedWriter.close();
                            } catch (Exception e17) {
                                UtdidLogger.se(TAG, e17, new Object[0]);
                            }
                        }
                        if (fileWriter == null) {
                            throw th;
                        }
                        try {
                            fileWriter.close();
                            throw th;
                        } catch (Exception e18) {
                            UtdidLogger.se(TAG, e18, new Object[0]);
                            throw th;
                        }
                    }
                } catch (Exception e19) {
                    e = e19;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e22) {
            e = e22;
            fileWriter = null;
        } catch (Throwable th4) {
            th = th4;
            fileWriter = null;
        }
    }
}
