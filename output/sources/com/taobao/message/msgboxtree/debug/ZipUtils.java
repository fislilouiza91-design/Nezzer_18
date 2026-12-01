package com.taobao.message.msgboxtree.debug;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.zip.CRC32;
import java.util.zip.CheckedOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ZipUtils {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    static final int BUFFER = 8192;

    /* JADX WARN: Code duplicated, block: B:41:0x0090  */
    /* JADX WARN: Code duplicated, block: B:42:0x0094  */
    /* JADX WARN: Code duplicated, block: B:44:0x0097  */
    public static void compress(List<String> list, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        ZipOutputStream zipOutputStream;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-322161946")) {
            iSurgeon.surgeon$dispatch("-322161946", new Object[]{list, str});
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            File file = new File(it.next());
            if (file.exists()) {
                arrayList.add(file);
            }
        }
        File file2 = new File(str);
        if (file2.exists()) {
            file2.delete();
        }
        if (!file2.createNewFile()) {
            return;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            fileOutputStream = new FileOutputStream(file2);
            try {
                zipOutputStream = new ZipOutputStream(new CheckedOutputStream(fileOutputStream, new CRC32()));
                try {
                    try {
                        compress(arrayList, zipOutputStream, "");
                        zipOutputStream.close();
                    } catch (Exception e12) {
                        e = e12;
                        e.printStackTrace();
                        if (zipOutputStream != null) {
                            zipOutputStream.close();
                        } else {
                            fileOutputStream2 = fileOutputStream;
                        }
                        if (fileOutputStream2 != null) {
                            fileOutputStream2.close();
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (zipOutputStream != null) {
                        zipOutputStream.close();
                    } else {
                        fileOutputStream2 = fileOutputStream;
                    }
                    if (fileOutputStream2 != null) {
                        fileOutputStream2.close();
                    }
                    throw th;
                }
            } catch (Exception e13) {
                e = e13;
                zipOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                zipOutputStream = null;
                if (zipOutputStream != null) {
                    zipOutputStream.close();
                } else {
                    fileOutputStream2 = fileOutputStream;
                }
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                }
                throw th;
            }
        } catch (Exception e14) {
            e = e14;
            fileOutputStream = null;
            zipOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
            zipOutputStream = null;
        }
    }

    public static void decompress(String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "838470686")) {
            iSurgeon.surgeon$dispatch("838470686", new Object[]{str, str2});
            return;
        }
        File file = new File(str2);
        if (!file.exists()) {
            file.mkdirs();
        }
        ZipFile zipFile = new ZipFile(str);
        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
        while (enumerationEntries.hasMoreElements()) {
            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
            String name = zipEntryNextElement.getName();
            InputStream inputStream = null;
            try {
                InputStream inputStream2 = zipFile.getInputStream(zipEntryNextElement);
                try {
                    String strReplaceAll = (str2 + MMYYInputEditText.Separator + name).replaceAll("\\*", MMYYInputEditText.Separator);
                    File file2 = new File(strReplaceAll.substring(0, strReplaceAll.lastIndexOf(47)));
                    if (!file2.exists()) {
                        file2.mkdirs();
                    }
                    if (!new File(strReplaceAll).isDirectory()) {
                        fileOutputStream = new FileOutputStream(strReplaceAll);
                        try {
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int i12 = inputStream2.read(bArr);
                                if (i12 <= 0) {
                                    break;
                                } else {
                                    fileOutputStream.write(bArr, 0, i12);
                                }
                            }
                            inputStream2.close();
                            fileOutputStream.close();
                        } catch (Throwable th2) {
                            th = th2;
                            inputStream = inputStream2;
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            throw th;
                        }
                    } else if (inputStream2 != null) {
                        inputStream2.close();
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream = null;
                }
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream = null;
            }
        }
    }

    private static void compress(File file, ZipOutputStream zipOutputStream, String str) throws Throwable {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-911340907")) {
            iSurgeon.surgeon$dispatch("-911340907", new Object[]{file, zipOutputStream, str});
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(file);
        compress(arrayList, zipOutputStream, str);
    }

    private static void compress(List<File> list, ZipOutputStream zipOutputStream, String str) throws Throwable {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1149536539")) {
            iSurgeon.surgeon$dispatch("1149536539", new Object[]{list, zipOutputStream, str});
            return;
        }
        for (File file : list) {
            if (file.exists()) {
                BufferedInputStream bufferedInputStream = null;
                try {
                    try {
                        BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
                        try {
                            zipOutputStream.putNextEntry(new ZipEntry(str + file.getName()));
                            byte[] bArr = new byte[8192];
                            while (true) {
                                int i12 = bufferedInputStream2.read(bArr, 0, 8192);
                                if (i12 == -1) {
                                    break;
                                } else {
                                    zipOutputStream.write(bArr, 0, i12);
                                }
                            }
                            bufferedInputStream2.close();
                        } catch (Exception e12) {
                            e = e12;
                            bufferedInputStream = bufferedInputStream2;
                            e.printStackTrace();
                            if (bufferedInputStream != null) {
                                bufferedInputStream.close();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedInputStream = bufferedInputStream2;
                            if (bufferedInputStream != null) {
                                bufferedInputStream.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Exception e13) {
                    e = e13;
                }
            }
        }
    }
}
