package com.huawei.hms.common.internal;

import com.huawei.hms.utils.StringUtil;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TransactionIdCreater {
    public static String getId(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(StringUtil.addByteForNum(str, 9, '0'));
        sb2.append(StringUtil.addByteForNum(str2, 6, '0'));
        Locale locale = Locale.ENGLISH;
        sb2.append(new SimpleDateFormat("yyyyMMddHHmmssSSS", locale).format(new Date()));
        sb2.append(String.format(locale, "%06d", Integer.valueOf(new Random().nextInt(1000000))));
        return sb2.toString();
    }
}
