package com.alibaba.sdk.android.media.utils;

import android.annotation.SuppressLint;
import com.aliexpress.module.shippingaddress.view.AutoFindAddressActivity;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public enum FileTypeEnum {
    TYPE_JPG(0, "jpg", "FFD8"),
    TYPE_GIF(1, "gif", "47494638"),
    TYPE_PNG(2, "png", "89504E47"),
    TYPE_BMP(3, "bmp", "424D"),
    TYPE_WEBP(35, "webp", "5249464634500100"),
    TYPE_JS(4, "js", "FFFFFFFF"),
    TYPE_CSS(5, "css", "FFFFFFFF"),
    TYPE_DOC(6, "doc", "D0CF11E0"),
    TYPE_DOCX(7, "docx", "504B0304"),
    TYPE_XLS(8, "xls", "D0CF11E0"),
    TYPE_XLSX(9, "xlsx", "504B0304"),
    TYPE_PPT(10, "ppt", "D0CF11E0"),
    TYPE_PPTX(11, "pptx", "504B0304"),
    TYPE_HTML(12, "html", "FFFFFFFF"),
    TYPE_MP3(15, "mp3", "FFFFFFFF"),
    TYPE_AMR(28, "amr", "FFFFFFFF"),
    TYPE_MEDIA(14, "flv", "FFFFFFFF"),
    TYPE_OTHER(30, AutoFindAddressActivity.INTENTEXTRA_ZIP, "FFFFFFFF"),
    TYPE_ZIP(16, AutoFindAddressActivity.INTENTEXTRA_ZIP, "FFFFFFFF"),
    TYPE_RAR(17, "rar", "FFFFFFFF"),
    TYPE_PSD(18, "psd", "FFFFFFFF"),
    TYPE_AI(19, "ai", "FFFFFFFF"),
    TYPE_FLA(20, "fla", "FFFFFFFF"),
    TYPE_TXT(21, "txt", "FFFFFFFF"),
    TYPE_MAX(22, "max", "FFFFFFFF"),
    TYPE_WMV(27, "wmv", "FFFFFFFF"),
    TYPE_AVI(23, "avi", "FFFFFFFF"),
    TYPE_MP4(24, "mp4", "FFFFFFFF"),
    TYPE_APK(33, "apk", "FFFFFFFF"),
    TYPE_IPA(24, "ipa", "FFFFFFFF"),
    TYPE_RMVB(26, "rmvb", "FFFFFFFF"),
    TYPE_SWF(29, "swf", "4657"),
    TYPE_SWF_CMS(29, "swf", "4357"),
    TYPE_EXE(32, "exe", "FFFFFFFF"),
    TYPE_MP3_CHECK(15, "mp3", "4944"),
    TYPE_PDF(13, "pdf", "255044462D312E");

    private String format;
    private String headInfo;
    private int type;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14862a;

        static {
            int[] iArr = new int[FileTypeEnum.values().length];
            f14862a = iArr;
            try {
                iArr[FileTypeEnum.TYPE_JPG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14862a[FileTypeEnum.TYPE_GIF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14862a[FileTypeEnum.TYPE_PNG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14862a[FileTypeEnum.TYPE_BMP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    FileTypeEnum(int i12, String str, String str2) {
        this.type = i12;
        this.format = str;
        this.headInfo = str2;
    }

    public static List<FileTypeEnum> getByFormat(String str) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (FileTypeEnum fileTypeEnum : values()) {
            if (fileTypeEnum.getFormat().equalsIgnoreCase(str)) {
                arrayList.add(fileTypeEnum);
            }
        }
        return arrayList;
    }

    public static List<FileTypeEnum> getByHeadInfo(String str) {
        if (str == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        for (FileTypeEnum fileTypeEnum : values()) {
            if (str.startsWith(fileTypeEnum.headInfo)) {
                arrayList.add(fileTypeEnum);
            }
        }
        return arrayList;
    }

    public static FileTypeEnum getByType(int i12) {
        for (FileTypeEnum fileTypeEnum : values()) {
            if (fileTypeEnum.getType() == i12) {
                return fileTypeEnum;
            }
        }
        return null;
    }

    @SuppressLint({"DefaultLocale"})
    public static String getFileHeadInfo(byte[] bArr) {
        byte[] bArr2 = bArr.length >= 8 ? new byte[8] : new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        StringBuilder sb2 = new StringBuilder();
        for (byte b12 : bArr2) {
            String hexString = Integer.toHexString(b12 & Draft_75.END_OF_FRAME);
            if (hexString.length() < 2) {
                sb2.append(0);
            }
            sb2.append(hexString);
        }
        return sb2.toString().toUpperCase();
    }

    public static FileTypeEnum getFileTypeByHeadInfo(String str) {
        if (str == null) {
            return null;
        }
        for (FileTypeEnum fileTypeEnum : values()) {
            if (str.startsWith(fileTypeEnum.headInfo)) {
                return fileTypeEnum;
            }
        }
        return null;
    }

    public static FileTypeEnum getFileTypeEnum(File file) throws Throwable {
        FileInputStream fileInputStream;
        FileTypeEnum fileTypeByHeadInfo = null;
        fileTypeByHeadInfo = null;
        fileTypeByHeadInfo = null;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        byte[] bArr = new byte[8];
                        fileInputStream.read(bArr);
                        fileTypeByHeadInfo = getFileTypeByHeadInfo(getFileHeadInfo(bArr));
                        fileInputStream.close();
                    } catch (Exception e12) {
                        e = e12;
                        e.getMessage();
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        return fileTypeByHeadInfo;
                    }
                } catch (IOException e13) {
                    e13.printStackTrace();
                }
            } catch (Exception e14) {
                e = e14;
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (IOException e15) {
                        e15.printStackTrace();
                    }
                }
                throw th;
            }
            return fileTypeByHeadInfo;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream2 = fileInputStream;
        }
    }

    public static boolean isImg(String str) {
        List<FileTypeEnum> byHeadInfo = getByHeadInfo(str);
        if (byHeadInfo == null) {
            return false;
        }
        Iterator<FileTypeEnum> it = byHeadInfo.iterator();
        while (it.hasNext()) {
            int i12 = a.f14862a[it.next().ordinal()];
            if (i12 == 1 || i12 == 2 || i12 == 3 || i12 == 4) {
                return true;
            }
        }
        return false;
    }

    public String getFormat() {
        return this.format;
    }

    public Map<String, String> getFormatMap() {
        HashMap map = new HashMap();
        map.put(this.format, this.headInfo);
        return map;
    }

    public String getHeadInfo() {
        return this.headInfo;
    }

    public int getType() {
        return this.type;
    }

    public boolean isPlainTxt() {
        return this.headInfo.equals("FFFFFFFF");
    }

    public void setFormat(String str) {
        this.format = str;
    }

    public void setHeadInfo(String str) {
        this.headInfo = str;
    }

    public void setType(int i12) {
        this.type = i12;
    }

    public static boolean isImg(int i12) {
        FileTypeEnum byType = getByType(i12);
        if (byType == null) {
            return false;
        }
        int i13 = a.f14862a[byType.ordinal()];
        return i13 == 1 || i13 == 2 || i13 == 3 || i13 == 4;
    }
}
