package m0;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.taobao.windvane.extra.uc.v;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import anet.channel.session.h;
import aq0.a0;
import c1.n;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.uc.crashsdk.export.CrashApi;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.Objects;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import y.f;
import y.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    /* JADX WARN: Code duplicated, block: B:77:0x008f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0099 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:? A[SYNTHETIC] */
    public static boolean a(File file, File file2, byte[] bArr) throws Throwable {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream = null;
        try {
            if (!file.exists()) {
                if (n.e()) {
                    Objects.toString(file.getAbsoluteFile());
                    n.h();
                    return false;
                }
                return false;
            }
            if (!file2.exists()) {
                file2.createNewFile();
            }
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                if (bArr != null) {
                    try {
                        if (bArr.length < 10) {
                            bArr = new byte[2048];
                        }
                    } catch (Exception e10) {
                        fileOutputStream = fileOutputStream2;
                        e = e10;
                        fileInputStream = fileInputStream2;
                        try {
                            e.printStackTrace();
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e11) {
                                    e11.printStackTrace();
                                }
                            }
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e12) {
                                    e12.printStackTrace();
                                }
                            }
                            return false;
                        } catch (Throwable th2) {
                            th = th2;
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e13) {
                                    e13.printStackTrace();
                                }
                            }
                            if (fileOutputStream != null) {
                                throw th;
                            }
                            try {
                                fileOutputStream.close();
                                throw th;
                            } catch (IOException e14) {
                                e14.printStackTrace();
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        fileOutputStream = fileOutputStream2;
                        th = th3;
                        fileInputStream = fileInputStream2;
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        if (fileOutputStream != null) {
                            throw th;
                        }
                        fileOutputStream.close();
                        throw th;
                    }
                } else {
                    bArr = new byte[2048];
                }
                while (true) {
                    int i10 = fileInputStream2.read(bArr);
                    if (i10 == -1) {
                        break;
                    }
                    fileOutputStream2.write(bArr, 0, i10);
                }
                fileOutputStream2.flush();
                try {
                    fileInputStream2.close();
                } catch (IOException e15) {
                    e15.printStackTrace();
                }
                try {
                    fileOutputStream2.close();
                    return true;
                } catch (IOException e16) {
                    e16.printStackTrace();
                    return true;
                }
            } catch (Exception e17) {
                e = e17;
                fileOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream = null;
            }
        } catch (Exception e18) {
            e = e18;
            fileOutputStream = null;
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0077  */
    /* JADX WARN: Code duplicated, block: B:21:0x007f  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x00ad A[SYNTHETIC] */
    public static boolean b(String str, String str2) {
        String string;
        StringBuilder sbB;
        String strReplaceAll = str.replaceAll(WVUtils.URL_SEPARATOR, "/");
        if (strReplaceAll.endsWith("/")) {
            strReplaceAll = h.b(1, 0, strReplaceAll);
        }
        String strReplaceAll2 = str2.replaceAll(WVUtils.URL_SEPARATOR, "/");
        if (strReplaceAll2.endsWith("/")) {
            strReplaceAll2 = h.b(1, 0, strReplaceAll2);
        }
        new File(strReplaceAll2).mkdirs();
        File[] fileArrListFiles = new File(strReplaceAll).listFiles();
        byte[] bArr = new byte[2048];
        if (fileArrListFiles != null) {
            for (int i10 = 0; i10 < fileArrListFiles.length; i10++) {
                if (fileArrListFiles[i10].isFile()) {
                    if (a(fileArrListFiles[i10], new File(new File(strReplaceAll2).getAbsolutePath() + File.separator + fileArrListFiles[i10].getName()), bArr)) {
                        if (fileArrListFiles[i10].isDirectory()) {
                            StringBuilder sbA = b.a(strReplaceAll);
                            String str3 = File.separator;
                            sbA.append(str3);
                            sbA.append(fileArrListFiles[i10].getName());
                            string = sbA.toString();
                            sbB = v.b(strReplaceAll2, str3);
                            sbB.append(fileArrListFiles[i10].getName());
                            if (!b(string, sbB.toString())) {
                            }
                        }
                    }
                } else {
                    if (fileArrListFiles[i10].isDirectory()) {
                        StringBuilder sbA2 = b.a(strReplaceAll);
                        String str4 = File.separator;
                        sbA2.append(str4);
                        sbA2.append(fileArrListFiles[i10].getName());
                        string = sbA2.toString();
                        sbB = v.b(strReplaceAll2, str4);
                        sbB.append(fileArrListFiles[i10].getName());
                        if (!b(string, sbB.toString())) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0072 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x007c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:? A[SYNTHETIC] */
    public static boolean c(Context context, Uri uri, File file) throws Throwable {
        FileOutputStream fileOutputStream;
        InputStream inputStream = null;
        try {
            if (!file.exists()) {
                file.createNewFile();
            }
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            try {
                fileOutputStream = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[2048];
                    while (true) {
                        int i10 = inputStreamOpenInputStream.read(bArr);
                        if (i10 == -1) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, i10);
                    }
                    fileOutputStream.flush();
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException e10) {
                        e10.printStackTrace();
                    }
                    try {
                        fileOutputStream.close();
                        return true;
                    } catch (IOException e11) {
                        e11.printStackTrace();
                        return true;
                    }
                } catch (Exception e12) {
                    inputStream = inputStreamOpenInputStream;
                    e = e12;
                    try {
                        e.printStackTrace();
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException e13) {
                                e13.printStackTrace();
                            }
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e14) {
                                e14.printStackTrace();
                            }
                        }
                        return false;
                    } catch (Throwable th2) {
                        th = th2;
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException e15) {
                                e15.printStackTrace();
                            }
                        }
                        if (fileOutputStream != null) {
                            throw th;
                        }
                        try {
                            fileOutputStream.close();
                            throw th;
                        } catch (IOException e16) {
                            e16.printStackTrace();
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    inputStream = inputStreamOpenInputStream;
                    th = th3;
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (fileOutputStream != null) {
                        throw th;
                    }
                    fileOutputStream.close();
                    throw th;
                }
            } catch (Exception e17) {
                inputStream = inputStreamOpenInputStream;
                e = e17;
                fileOutputStream = null;
            } catch (Throwable th4) {
                inputStream = inputStreamOpenInputStream;
                th = th4;
                fileOutputStream = null;
            }
        } catch (Exception e18) {
            e = e18;
            fileOutputStream = null;
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream = null;
        }
    }

    public static File d(Application application, String str) {
        String absolutePath = application.getFilesDir().getAbsolutePath();
        if (!TextUtils.isEmpty(str)) {
            absolutePath = a0.b(b.a(absolutePath), File.separator, str);
        }
        File file = new File(absolutePath);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static String e(String str, String str2) throws Throwable {
        System.currentTimeMillis();
        try {
            CrashApi.getInstance().addHeaderInfo("wv_zip_url", str);
            CrashApi.getInstance().addHeaderInfo("device_identifier", Build.BRAND + "@" + Build.VERSION.RELEASE);
            CrashApi crashApi = CrashApi.getInstance();
            g gVar = f.f16985a;
            crashApi.addHeaderInfo("config_version", gVar.f16987a);
            CrashApi.getInstance().addHeaderInfo("zip_degrade_config", gVar.f16999m + " / " + gVar.f17000n);
        } catch (Throwable unused) {
        }
        ZipFile zipFile = null;
        try {
            try {
                File file = new File(str2);
                if (!file.exists()) {
                    file.mkdirs();
                }
                ZipFile zipFile2 = new ZipFile(str);
                try {
                    Enumeration<? extends ZipEntry> enumerationEntries = zipFile2.entries();
                    FileOutputStream fileOutputStream = null;
                    InputStream inputStream = null;
                    while (enumerationEntries.hasMoreElements()) {
                        ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                        String name = zipEntryNextElement.getName();
                        if (name != null && !name.contains("../")) {
                            String str3 = str2 + "/" + name;
                            File file2 = new File(str3);
                            if (zipEntryNextElement.isDirectory()) {
                                file2.mkdirs();
                            } else if (!file2.exists()) {
                                file2.getParentFile().mkdirs();
                                file2.createNewFile();
                            }
                            try {
                                inputStream = zipFile2.getInputStream(zipEntryNextElement);
                                FileOutputStream fileOutputStream2 = new FileOutputStream(str3);
                                try {
                                    byte[] bArr = new byte[1024];
                                    while (true) {
                                        int i10 = inputStream.read(bArr);
                                        if (i10 != -1) {
                                            fileOutputStream2.write(bArr, 0, i10);
                                        } else {
                                            try {
                                                break;
                                            } catch (IOException e10) {
                                                e10.getMessage();
                                                n.g();
                                                fileOutputStream = fileOutputStream2;
                                            }
                                        }
                                    }
                                    fileOutputStream2.close();
                                    fileOutputStream = null;
                                    try {
                                        inputStream.close();
                                        inputStream = null;
                                    } catch (IOException e11) {
                                        e11.getMessage();
                                        n.g();
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    fileOutputStream = fileOutputStream2;
                                    if (fileOutputStream != null) {
                                        try {
                                            fileOutputStream.close();
                                        } catch (IOException e12) {
                                            e12.getMessage();
                                            n.g();
                                        }
                                    }
                                    if (inputStream == null) {
                                        throw th;
                                    }
                                    try {
                                        inputStream.close();
                                        throw th;
                                    } catch (IOException e13) {
                                        e13.getMessage();
                                        n.g();
                                        throw th;
                                    }
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                    }
                    try {
                        zipFile2.close();
                    } catch (IOException e14) {
                        e14.getMessage();
                        n.g();
                    }
                    try {
                        CrashApi.getInstance().addHeaderInfo("wv_zip_url", CodeInputView.EMPTY_TEXT);
                        CrashApi.getInstance().addHeaderInfo("device_identifier", CodeInputView.EMPTY_TEXT);
                        CrashApi.getInstance().addHeaderInfo("config_version", CodeInputView.EMPTY_TEXT);
                        CrashApi.getInstance().addHeaderInfo("zip_degrade_config", CodeInputView.EMPTY_TEXT);
                    } catch (Throwable unused2) {
                    }
                    if (!n.e()) {
                        return "success";
                    }
                    System.currentTimeMillis();
                    n.a();
                    return "success";
                } catch (Exception e15) {
                    e = e15;
                    zipFile = zipFile2;
                    e.getMessage();
                    n.g();
                    String message = e.getMessage();
                    if (zipFile != null) {
                        try {
                            zipFile.close();
                        } catch (IOException e16) {
                            e16.getMessage();
                            n.g();
                        }
                        try {
                            CrashApi.getInstance().addHeaderInfo("wv_zip_url", CodeInputView.EMPTY_TEXT);
                            CrashApi.getInstance().addHeaderInfo("device_identifier", CodeInputView.EMPTY_TEXT);
                            CrashApi.getInstance().addHeaderInfo("config_version", CodeInputView.EMPTY_TEXT);
                            CrashApi.getInstance().addHeaderInfo("zip_degrade_config", CodeInputView.EMPTY_TEXT);
                        } catch (Throwable unused3) {
                        }
                    }
                    return message;
                } catch (Throwable th4) {
                    th = th4;
                    zipFile = zipFile2;
                    if (zipFile != null) {
                        try {
                            zipFile.close();
                        } catch (IOException e17) {
                            e17.getMessage();
                            n.g();
                        }
                        try {
                            CrashApi.getInstance().addHeaderInfo("wv_zip_url", CodeInputView.EMPTY_TEXT);
                            CrashApi.getInstance().addHeaderInfo("device_identifier", CodeInputView.EMPTY_TEXT);
                            CrashApi.getInstance().addHeaderInfo("config_version", CodeInputView.EMPTY_TEXT);
                            CrashApi.getInstance().addHeaderInfo("zip_degrade_config", CodeInputView.EMPTY_TEXT);
                        } catch (Throwable unused4) {
                        }
                    }
                    throw th;
                }
            } catch (Exception e18) {
                e = e18;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public static boolean f(InputStream inputStream, String str) throws Throwable {
        ZipInputStream zipInputStream;
        if (inputStream != null && str != null) {
            if (!str.endsWith("/")) {
                str = str.concat("/");
            }
            FileOutputStream fileOutputStream = null;
            try {
                zipInputStream = new ZipInputStream(inputStream);
                try {
                    try {
                        byte[] bArr = new byte[1024];
                        StringBuffer stringBuffer = new StringBuffer(200);
                        while (true) {
                            ZipEntry nextEntry = zipInputStream.getNextEntry();
                            if (nextEntry == null) {
                                break;
                            }
                            stringBuffer.append(nextEntry.getName());
                            if (!stringBuffer.toString().contains("../")) {
                                File file = new File(str + stringBuffer.toString());
                                stringBuffer.delete(0, stringBuffer.length());
                                if (nextEntry.isDirectory()) {
                                    file.mkdirs();
                                } else {
                                    if (!file.getParentFile().exists()) {
                                        file.getParentFile().mkdirs();
                                    }
                                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                                    while (true) {
                                        try {
                                            int i10 = zipInputStream.read(bArr, 0, 1024);
                                            if (i10 <= 0) {
                                                break;
                                            }
                                            fileOutputStream2.write(bArr, 0, i10);
                                        } catch (Exception e10) {
                                            e = e10;
                                            fileOutputStream = fileOutputStream2;
                                            e.getMessage();
                                            n.g();
                                            if (fileOutputStream != null) {
                                                try {
                                                    fileOutputStream.close();
                                                } catch (IOException e11) {
                                                    e11.getMessage();
                                                    n.g();
                                                }
                                            }
                                            if (zipInputStream != null) {
                                                zipInputStream.close();
                                            }
                                            inputStream.close();
                                            return false;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            fileOutputStream = fileOutputStream2;
                                            if (fileOutputStream != null) {
                                                try {
                                                    fileOutputStream.close();
                                                } catch (IOException e12) {
                                                    e12.getMessage();
                                                    n.g();
                                                    throw th;
                                                }
                                            }
                                            if (zipInputStream != null) {
                                                zipInputStream.close();
                                            }
                                            inputStream.close();
                                            throw th;
                                        }
                                    }
                                    fileOutputStream2.close();
                                    fileOutputStream = fileOutputStream2;
                                }
                            }
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e13) {
                                e13.getMessage();
                                n.g();
                                return true;
                            }
                        }
                        zipInputStream.close();
                        inputStream.close();
                        return true;
                    } catch (Exception e14) {
                        e = e14;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e15) {
                e = e15;
                zipInputStream = null;
            } catch (Throwable th4) {
                th = th4;
                zipInputStream = null;
            }
        }
        return false;
    }
}
