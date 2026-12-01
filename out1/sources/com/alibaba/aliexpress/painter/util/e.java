package com.alibaba.aliexpress.painter.util;

import android.content.ContentValues;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import androidx.annotation.RequiresApi;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean a(Context context, File file, File file2) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-491066575")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-491066575", new Object[]{context, file, file2})).booleanValue();
        }
        if (!file.exists()) {
            throw new NullPointerException("No source file!");
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        if (Build.VERSION.SDK_INT < 29) {
            return b(fileInputStream, file2);
        }
        String absolutePath = context.getFilesDir().getAbsolutePath();
        String absolutePath2 = context.getCacheDir().getAbsolutePath();
        OutputStream outputStreamI = null;
        String absolutePath3 = context.getExternalFilesDir(null).getAbsolutePath();
        String absolutePath4 = context.getExternalCacheDir().getAbsolutePath();
        String absolutePath5 = file2.getAbsolutePath();
        if (absolutePath5.startsWith(absolutePath) || absolutePath5.startsWith(absolutePath2) || absolutePath5.startsWith(absolutePath3) || absolutePath5.startsWith(absolutePath4)) {
            return b(fileInputStream, file2);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        try {
            if (InstrumentAPI.support(iSurgeon2, "-1399295368")) {
                return ((Boolean) iSurgeon2.surgeon$dispatch("-1399295368", new Object[]{context, fileInputStream, file2})).booleanValue();
            }
            try {
                outputStreamI = i(context, file2);
                byte[] bArr = new byte[4096];
                while (true) {
                    int i10 = fileInputStream.read(bArr);
                    if (i10 == -1) {
                        break;
                    }
                    outputStreamI.write(bArr, 0, i10);
                }
                outputStreamI.flush();
                try {
                    outputStreamI.close();
                } catch (IOException unused) {
                }
                try {
                    fileInputStream.close();
                    return true;
                } catch (IOException unused2) {
                    return true;
                }
            } catch (Exception e10) {
                com.aliexpress.service.utils.l.d("Painter.FileUtil", e10, new Object[0]);
                if (outputStreamI != null) {
                    try {
                        outputStreamI.close();
                    } catch (IOException unused3) {
                    }
                }
                try {
                    fileInputStream.close();
                } catch (IOException unused4) {
                }
                return false;
            }
        } catch (Throwable th2) {
            if (outputStreamI != null) {
                try {
                    outputStreamI.close();
                } catch (IOException unused5) {
                }
            }
            try {
                fileInputStream.close();
                throw th2;
            } catch (IOException unused6) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:66:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x00a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:? A[SYNTHETIC] */
    public static boolean b(FileInputStream fileInputStream, File file) throws Throwable {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1638697797")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1638697797", new Object[]{fileInputStream, file})).booleanValue();
        }
        File file2 = new File(file.getPath() + ".tmp");
        BufferedOutputStream bufferedOutputStream = null;
        try {
            try {
                BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file2), AHEWidgetNode.AHE_WIDGET_NODE_IS_PRE_RENDERED);
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i10 = fileInputStream.read(bArr);
                        if (i10 == -1) {
                            break;
                        }
                        bufferedOutputStream2.write(bArr, 0, i10);
                    }
                    bufferedOutputStream2.flush();
                    if (!file2.renameTo(file)) {
                        try {
                            bufferedOutputStream2.close();
                        } catch (Exception e10) {
                            e10.printStackTrace();
                        }
                        fileInputStream.close();
                        return false;
                    }
                    try {
                        bufferedOutputStream2.close();
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    try {
                        fileInputStream.close();
                    } catch (Exception e12) {
                        e12.printStackTrace();
                    }
                    return true;
                } catch (Exception e13) {
                    e = e13;
                    bufferedOutputStream = bufferedOutputStream2;
                    try {
                        e.printStackTrace();
                        if (bufferedOutputStream != null) {
                            try {
                                bufferedOutputStream.close();
                            } catch (Exception e14) {
                                e14.printStackTrace();
                            }
                        }
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        return false;
                    } catch (Throwable th2) {
                        th = th2;
                        if (bufferedOutputStream != null) {
                            try {
                                bufferedOutputStream.close();
                            } catch (Exception e15) {
                                e15.printStackTrace();
                            }
                        }
                        if (fileInputStream != null) {
                            throw th;
                        }
                        try {
                            fileInputStream.close();
                            throw th;
                        } catch (Exception e16) {
                            e16.printStackTrace();
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bufferedOutputStream = bufferedOutputStream2;
                    if (bufferedOutputStream != null) {
                        bufferedOutputStream.close();
                    }
                    if (fileInputStream != null) {
                        throw th;
                    }
                    fileInputStream.close();
                    throw th;
                }
            } catch (Exception e17) {
                e17.printStackTrace();
            }
        } catch (Exception e18) {
            e = e18;
            fileInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = null;
        }
    }

    public static void c(File file) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1184831675")) {
            iSurgeon.surgeon$dispatch("-1184831675", new Object[]{file});
            return;
        }
        if (file != null && file.exists() && file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                if (file2.isFile()) {
                    file2.delete();
                } else {
                    c(file2);
                }
            }
            file.delete();
        }
    }

    public static void d(File file) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1223894556")) {
            iSurgeon.surgeon$dispatch("-1223894556", new Object[]{file});
            return;
        }
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isFile()) {
            file.delete();
        } else {
            c(file);
        }
    }

    public static long e(File file) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "306652776")) {
            return ((Long) iSurgeon.surgeon$dispatch("306652776", new Object[]{file})).longValue();
        }
        long jE = 0;
        if (file == null) {
            return 0L;
        }
        if (!file.isDirectory()) {
            return file.length();
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return 0L;
        }
        for (int i10 = 0; i10 < fileArrListFiles.length; i10++) {
            jE = (fileArrListFiles[i10].isDirectory() ? e(fileArrListFiles[i10]) : fileArrListFiles[i10].length()) + jE;
        }
        return jE;
    }

    public static double f(File file) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-129326101")) {
            return ((Double) iSurgeon.surgeon$dispatch("-129326101", new Object[]{file})).doubleValue();
        }
        try {
            return Double.parseDouble(l.a(e(file) / 1024.0d));
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    public static double g(File file) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1818269843")) {
            return ((Double) iSurgeon.surgeon$dispatch("-1818269843", new Object[]{file})).doubleValue();
        }
        try {
            return Double.parseDouble(l.a((e(file) / 1024.0d) / 1024.0d));
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    public static OutputStream h(Context context, File file) throws FileNotFoundException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1516438114")) {
            return (OutputStream) iSurgeon.surgeon$dispatch("1516438114", new Object[]{context, file});
        }
        if (Build.VERSION.SDK_INT < 29) {
            return new FileOutputStream(file);
        }
        String absolutePath = context.getFilesDir().getAbsolutePath();
        String absolutePath2 = context.getCacheDir().getAbsolutePath();
        String absolutePath3 = context.getExternalFilesDir(null).getAbsolutePath();
        String absolutePath4 = context.getExternalCacheDir().getAbsolutePath();
        String absolutePath5 = file.getAbsolutePath();
        return (absolutePath5.startsWith(absolutePath) || absolutePath5.startsWith(absolutePath2) || absolutePath5.startsWith(absolutePath3) || absolutePath5.startsWith(absolutePath4)) ? new FileOutputStream(file) : i(context, file);
    }

    @RequiresApi(api = 29)
    public static OutputStream i(Context context, File file) throws FileNotFoundException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1989169841")) {
            return (OutputStream) iSurgeon.surgeon$dispatch("-1989169841", new Object[]{context, file});
        }
        String absolutePath = file.getAbsolutePath();
        String name = file.getName();
        String strSubstring = absolutePath.substring(0, absolutePath.lastIndexOf(name)).replace(Environment.getExternalStorageDirectory().getAbsolutePath(), CodeInputView.EMPTY_TEXT).substring(1);
        String strSubstring2 = name.substring(name.lastIndexOf(".") + 1);
        String strSubstring3 = name.substring(0, name.lastIndexOf("." + strSubstring2));
        String str = "jpeg";
        if (!strSubstring2.equalsIgnoreCase("jpg") && !strSubstring2.equalsIgnoreCase("jpeg")) {
            str = strSubstring2;
        }
        String strConcat = "image/".concat(str);
        StringBuilder sbC = ag0.i.c("dstPath: ", absolutePath, ", dstDirPath: ", strSubstring, ", dstFileName: ");
        com.lazada.msg.ui.component.translationpanel.i.b(sbC, name, ", fileSuffix: ", strSubstring2, ", displayName: ");
        com.aliexpress.service.utils.l.a("Painter.FileUtil", b.b.a(strSubstring3, ", mimeType: ", strConcat, sbC), new Object[0]);
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", strSubstring3);
        contentValues.put("mime_type", strConcat);
        contentValues.put("relative_path", strSubstring);
        return context.getContentResolver().openOutputStream(context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues));
    }

    public static String j(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-390486595")) {
            return (String) iSurgeon.surgeon$dispatch("-390486595", new Object[]{context});
        }
        return Environment.getExternalStorageDirectory() + "/Android/data/" + context.getPackageName() + "/cache/temp";
    }
}
