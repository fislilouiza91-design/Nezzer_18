package u;

import com.alibaba.wireless.security.SecExceptionCode;
import com.taobao.aranger.exception.ErrorCodes;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f70139a = Pattern.compile("([0-9]{1,2})[- ]([A-Za-z]{3,9})[- ]([0-9]{2,4})[ ]([0-9]{1,2}:[0-9][0-9]:[0-9][0-9])");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f70140b = Pattern.compile("[ ]([A-Za-z]{3,9})[ ]+([0-9]{1,2})[ ]([0-9]{1,2}:[0-9][0-9]:[0-9][0-9])[ ]([0-9]{2,4})");

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f70141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f70142b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f70143c;
    }

    public static int a(String str) {
        if (str.length() != 2) {
            return str.charAt(0) - '0';
        }
        return (str.charAt(1) - '0') + ((str.charAt(0) - '0') * 10);
    }

    public static int b(String str) {
        int lowerCase = (Character.toLowerCase(str.charAt(2)) + (Character.toLowerCase(str.charAt(1)) + Character.toLowerCase(str.charAt(0)))) - 291;
        if (lowerCase == 9) {
            return 11;
        }
        if (lowerCase == 10) {
            return 1;
        }
        if (lowerCase == 22) {
            return 0;
        }
        if (lowerCase == 26) {
            return 7;
        }
        if (lowerCase == 29) {
            return 2;
        }
        if (lowerCase == 32) {
            return 3;
        }
        if (lowerCase == 40) {
            return 6;
        }
        if (lowerCase == 42) {
            return 5;
        }
        if (lowerCase == 48) {
            return 10;
        }
        switch (lowerCase) {
            case ErrorCodes.TOO_MANY_MATCHING_METHODS_FOR_GETTING_INSTANCE /* 35 */:
                return 9;
            case 36:
                return 4;
            case 37:
                return 8;
            default:
                throw new IllegalArgumentException();
        }
    }

    public static a c(String str) {
        int iCharAt = str.charAt(0) - '0';
        int i12 = 1;
        if (str.charAt(1) != ':') {
            iCharAt = (iCharAt * 10) + (str.charAt(1) - '0');
            i12 = 2;
        }
        int iCharAt2 = (str.charAt(i12 + 2) - '0') + ((str.charAt(i12 + 1) - '0') * 10);
        int iCharAt3 = (str.charAt(i12 + 5) - '0') + ((str.charAt(i12 + 4) - '0') * 10);
        a aVar = new a();
        aVar.f70141a = iCharAt;
        aVar.f70142b = iCharAt2;
        aVar.f70143c = iCharAt3;
        return aVar;
    }

    public static int d(String str) {
        if (str.length() == 2) {
            int iCharAt = (str.charAt(1) - '0') + ((str.charAt(0) - '0') * 10);
            return iCharAt >= 70 ? iCharAt + SecExceptionCode.SEC_ERROR_AVMP : iCharAt + 2000;
        }
        if (str.length() == 3) {
            return (str.charAt(2) - '0') + ((str.charAt(1) - '0') * 10) + ((str.charAt(0) - '0') * 100) + SecExceptionCode.SEC_ERROR_AVMP;
        }
        if (str.length() == 4) {
            return (str.charAt(3) - '0') + ((str.charAt(2) - '0') * 10) + ((str.charAt(1) - '0') * 100) + ((str.charAt(0) - '0') * 1000);
        }
        return 1970;
    }
}
