package com.huawei.hms.common.internal;

import com.huawei.hms.utils.StringUtil;
import com.lazada.msg.ui.data.model.CardType;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TransactionIdCreater {
    public static String getId(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(StringUtil.addByteForNum(str, 9, '0'));
        sb.append(StringUtil.addByteForNum(str2, 6, '0'));
        Locale locale = Locale.ENGLISH;
        sb.append(new SimpleDateFormat("yyyyMMddHHmmssSSS", locale).format(new Date()));
        sb.append(String.format(locale, "%06d", Integer.valueOf(new Random().nextInt(CardType.OFFICIAL_MESSAGE_SYSTEM_TEXT))));
        return sb.toString();
    }
}
