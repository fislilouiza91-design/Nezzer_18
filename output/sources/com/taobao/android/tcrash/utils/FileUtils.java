package com.taobao.android.tcrash.utils;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import com.taobao.android.tcrash.log.Logger;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOError;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class FileUtils {
    private static final long BYTE_16KB = 16384;
    private static final long BYTE_1MB = 1048576;

    private static boolean channelFastCopy(FileInputStream fileInputStream, FileOutputStream fileOutputStream) throws IOException {
        FileChannel channel = fileInputStream.getChannel();
        FileChannel channel2 = fileOutputStream.getChannel();
        for (long size = channel.size(); size > 0; size -= channel.transferTo(channel.position(), size, channel2)) {
        }
        return true;
    }

    public static boolean checkValidAbsPath(Context context) {
        String absolutePath = context.getCacheDir().getAbsolutePath();
        for (String str : absolutePath.split(MMYYInputEditText.Separator)) {
            if (!TextUtils.isEmpty(str)) {
                if (Pattern.matches("(([a-zA-Z0-9]{1,})\\.)+[a-zA-Z0-9]+", str) && !str.contains(context.getPackageName())) {
                    Logger.e("BlackDevice", absolutePath);
                    return false;
                }
                if (str.contains(context.getPackageName())) {
                    return true;
                }
            }
        }
        return true;
    }

    public static void close(@Nullable Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e12) {
                Logger.printThrowable(e12);
            }
        }
    }

    public static void deleteAll(File[] fileArr) {
        if (fileArr == null) {
            return;
        }
        for (File file : fileArr) {
            tryDelete(file);
        }
    }

    public static File ensureDirExist(File file) {
        if (!file.isDirectory()) {
            try {
                forceDelete(file);
                file.mkdirs();
                return file;
            } catch (Exception e12) {
                Logger.printThrowable(e12);
            }
        }
        return file;
    }

    public static boolean fastCopy(File file, File file2) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    boolean zChannelFastCopy = channelFastCopy(fileInputStream, fileOutputStream);
                    fileOutputStream.close();
                    fileInputStream.close();
                    return zChannelFastCopy;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th4) {
                            th2.addSuppressed(th4);
                        }
                        throw th3;
                    }
                }
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th7) {
                        th5.addSuppressed(th7);
                    }
                    throw th6;
                }
            }
        } catch (Throwable th8) {
            Logger.printThrowable(th8);
            return false;
        }
    }

    public static void forceDelete(File file) {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                forceDelete(file2);
            }
        }
        tryDelete(file);
    }

    @Nullable
    public static String readString(File file) {
        if (file.exists()) {
            return slowReadString(file);
        }
        return null;
    }

    private static String slowReadString(File file) {
        StringBuilder sb2 = new StringBuilder();
        try {
            FileReader fileReader = new FileReader(file);
            try {
                char[] cArr = new char[1024];
                while (true) {
                    int i12 = fileReader.read(cArr, 0, 1024);
                    if (i12 <= 0) {
                        break;
                    }
                    sb2.append(cArr, 0, i12);
                }
                fileReader.close();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    try {
                        fileReader.close();
                    } catch (Throwable th4) {
                        th2.addSuppressed(th4);
                    }
                    throw th3;
                }
            }
        } catch (IOError | IOException e12) {
            Logger.printThrowable(e12);
        }
        return sb2.toString();
    }

    public static boolean tryDelete(File file) {
        if (file == null) {
            return false;
        }
        try {
            if (file.exists()) {
                return file.delete();
            }
            return false;
        } catch (Exception e12) {
            Logger.printThrowable(e12);
            return false;
        }
    }

    public static boolean writeString(File file, String str) {
        try {
            FileWriter fileWriter = new FileWriter(file, false);
            try {
                fileWriter.write(str);
                fileWriter.close();
                return true;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    try {
                        fileWriter.close();
                    } catch (Throwable th4) {
                        th2.addSuppressed(th4);
                    }
                    throw th3;
                }
            }
        } catch (Exception e12) {
            Logger.printThrowable(e12);
            return false;
        }
    }
}
