package com.google.gson.internal.bind.util;

import androidx.room.j;
import com.facebook.m;
import com.taobao.analysis.v3.Constants;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ISO8601Utils {
    private static final String UTC_ID = "UTC";
    private static final TimeZone TIMEZONE_UTC = TimeZone.getTimeZone(UTC_ID);

    private static boolean checkOffset(String str, int i12, char c12) {
        return i12 < str.length() && str.charAt(i12) == c12;
    }

    public static String format(Date date) {
        return format(date, false, TIMEZONE_UTC);
    }

    private static int indexOfNonDigit(String str, int i12) {
        while (i12 < str.length()) {
            char cCharAt = str.charAt(i12);
            if (cCharAt < '0' || cCharAt > '9') {
                return i12;
            }
            i12++;
        }
        return str.length();
    }

    private static void padInt(StringBuilder sb2, int i12, int i13) {
        String string = Integer.toString(i12);
        for (int length = i13 - string.length(); length > 0; length--) {
            sb2.append('0');
        }
        sb2.append(string);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00e7 A[Catch: IllegalArgumentException -> 0x0052, NumberFormatException -> 0x0055, IndexOutOfBoundsException -> 0x0058, TryCatch #2 {IndexOutOfBoundsException -> 0x0058, NumberFormatException -> 0x0055, IllegalArgumentException -> 0x0052, blocks: (B:3:0x000c, B:5:0x001f, B:6:0x0021, B:8:0x002d, B:9:0x002f, B:11:0x003e, B:13:0x0044, B:23:0x0061, B:25:0x0071, B:26:0x0073, B:28:0x007f, B:29:0x0082, B:31:0x0088, B:35:0x0092, B:40:0x00a2, B:42:0x00aa, B:54:0x00e1, B:56:0x00e7, B:58:0x00ed, B:84:0x017e, B:64:0x00fe, B:65:0x0114, B:66:0x0115, B:70:0x0125, B:72:0x0132, B:75:0x013b, B:77:0x014d, B:80:0x015c, B:81:0x0179, B:83:0x017c, B:69:0x0121, B:86:0x01b0, B:87:0x01b7, B:47:0x00c4, B:48:0x00c7), top: B:98:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00ed A[Catch: IllegalArgumentException -> 0x0052, NumberFormatException -> 0x0055, IndexOutOfBoundsException -> 0x0058, TryCatch #2 {IndexOutOfBoundsException -> 0x0058, NumberFormatException -> 0x0055, IllegalArgumentException -> 0x0052, blocks: (B:3:0x000c, B:5:0x001f, B:6:0x0021, B:8:0x002d, B:9:0x002f, B:11:0x003e, B:13:0x0044, B:23:0x0061, B:25:0x0071, B:26:0x0073, B:28:0x007f, B:29:0x0082, B:31:0x0088, B:35:0x0092, B:40:0x00a2, B:42:0x00aa, B:54:0x00e1, B:56:0x00e7, B:58:0x00ed, B:84:0x017e, B:64:0x00fe, B:65:0x0114, B:66:0x0115, B:70:0x0125, B:72:0x0132, B:75:0x013b, B:77:0x014d, B:80:0x015c, B:81:0x0179, B:83:0x017c, B:69:0x0121, B:86:0x01b0, B:87:0x01b7, B:47:0x00c4, B:48:0x00c7), top: B:98:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:68:0x0120  */
    /* JADX WARN: Code duplicated, block: B:69:0x0121 A[Catch: IllegalArgumentException -> 0x0052, NumberFormatException -> 0x0055, IndexOutOfBoundsException -> 0x0058, TryCatch #2 {IndexOutOfBoundsException -> 0x0058, NumberFormatException -> 0x0055, IllegalArgumentException -> 0x0052, blocks: (B:3:0x000c, B:5:0x001f, B:6:0x0021, B:8:0x002d, B:9:0x002f, B:11:0x003e, B:13:0x0044, B:23:0x0061, B:25:0x0071, B:26:0x0073, B:28:0x007f, B:29:0x0082, B:31:0x0088, B:35:0x0092, B:40:0x00a2, B:42:0x00aa, B:54:0x00e1, B:56:0x00e7, B:58:0x00ed, B:84:0x017e, B:64:0x00fe, B:65:0x0114, B:66:0x0115, B:70:0x0125, B:72:0x0132, B:75:0x013b, B:77:0x014d, B:80:0x015c, B:81:0x0179, B:83:0x017c, B:69:0x0121, B:86:0x01b0, B:87:0x01b7, B:47:0x00c4, B:48:0x00c7), top: B:98:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:83:0x017c A[Catch: IllegalArgumentException -> 0x0052, NumberFormatException -> 0x0055, IndexOutOfBoundsException -> 0x0058, TryCatch #2 {IndexOutOfBoundsException -> 0x0058, NumberFormatException -> 0x0055, IllegalArgumentException -> 0x0052, blocks: (B:3:0x000c, B:5:0x001f, B:6:0x0021, B:8:0x002d, B:9:0x002f, B:11:0x003e, B:13:0x0044, B:23:0x0061, B:25:0x0071, B:26:0x0073, B:28:0x007f, B:29:0x0082, B:31:0x0088, B:35:0x0092, B:40:0x00a2, B:42:0x00aa, B:54:0x00e1, B:56:0x00e7, B:58:0x00ed, B:84:0x017e, B:64:0x00fe, B:65:0x0114, B:66:0x0115, B:70:0x0125, B:72:0x0132, B:75:0x013b, B:77:0x014d, B:80:0x015c, B:81:0x0179, B:83:0x017c, B:69:0x0121, B:86:0x01b0, B:87:0x01b7, B:47:0x00c4, B:48:0x00c7), top: B:98:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01b0 A[Catch: IllegalArgumentException -> 0x0052, NumberFormatException -> 0x0055, IndexOutOfBoundsException -> 0x0058, TryCatch #2 {IndexOutOfBoundsException -> 0x0058, NumberFormatException -> 0x0055, IllegalArgumentException -> 0x0052, blocks: (B:3:0x000c, B:5:0x001f, B:6:0x0021, B:8:0x002d, B:9:0x002f, B:11:0x003e, B:13:0x0044, B:23:0x0061, B:25:0x0071, B:26:0x0073, B:28:0x007f, B:29:0x0082, B:31:0x0088, B:35:0x0092, B:40:0x00a2, B:42:0x00aa, B:54:0x00e1, B:56:0x00e7, B:58:0x00ed, B:84:0x017e, B:64:0x00fe, B:65:0x0114, B:66:0x0115, B:70:0x0125, B:72:0x0132, B:75:0x013b, B:77:0x014d, B:80:0x015c, B:81:0x0179, B:83:0x017c, B:69:0x0121, B:86:0x01b0, B:87:0x01b7, B:47:0x00c4, B:48:0x00c7), top: B:98:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:90:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:95:0x01d0  */
    /* JADX WARN: Instruction removed from duplicated block: B:95:0x01d0, please report this as an issue */
    public static Date parse(String str, ParsePosition parsePosition) throws ParseException {
        String strC;
        String message;
        int i12;
        int i13;
        int i14;
        int i15;
        char cCharAt;
        String strSubstring;
        int length;
        TimeZone timeZone;
        char cCharAt2;
        try {
            int index = parsePosition.getIndex();
            int i16 = index + 4;
            int i17 = parseInt(str, index, i16);
            if (checkOffset(str, i16, '-')) {
                i16 = index + 5;
            }
            int i18 = i16 + 2;
            int i19 = parseInt(str, i16, i18);
            if (checkOffset(str, i18, '-')) {
                i18 = i16 + 3;
            }
            int i22 = i18 + 2;
            int i23 = parseInt(str, i18, i22);
            boolean zCheckOffset = checkOffset(str, i22, 'T');
            if (!zCheckOffset && str.length() <= i22) {
                GregorianCalendar gregorianCalendar = new GregorianCalendar(i17, i19 - 1, i23);
                parsePosition.setIndex(i22);
                return gregorianCalendar.getTime();
            }
            if (zCheckOffset) {
                int i24 = i18 + 5;
                int i25 = parseInt(str, i18 + 3, i24);
                if (checkOffset(str, i24, ':')) {
                    i24 = i18 + 6;
                }
                int i26 = i24 + 2;
                int i27 = parseInt(str, i24, i26);
                if (checkOffset(str, i26, ':')) {
                    i26 = i24 + 3;
                }
                if (str.length() <= i26 || (cCharAt2 = str.charAt(i26)) == 'Z' || cCharAt2 == '+' || cCharAt2 == '-') {
                    i22 = i26;
                    i12 = i25;
                    i13 = i27;
                } else {
                    int i28 = i26 + 2;
                    i15 = parseInt(str, i26, i28);
                    if (i15 > 59 && i15 < 63) {
                        i15 = 59;
                    }
                    if (checkOffset(str, i28, '.')) {
                        int i29 = i26 + 3;
                        int iIndexOfNonDigit = indexOfNonDigit(str, i26 + 4);
                        int iMin = Math.min(iIndexOfNonDigit, i26 + 6);
                        int i32 = parseInt(str, i29, iMin);
                        int i33 = iMin - i29;
                        if (i33 == 1) {
                            i32 *= 100;
                        } else if (i33 == 2) {
                            i32 *= 10;
                        }
                        i12 = i25;
                        i22 = iIndexOfNonDigit;
                        i13 = i27;
                        i14 = i32;
                    } else {
                        i12 = i25;
                        i22 = i28;
                        i13 = i27;
                        i14 = 0;
                    }
                }
                if (str.length() > i22) {
                    throw new IllegalArgumentException("No time zone indicator");
                }
                cCharAt = str.charAt(i22);
                if (cCharAt == 'Z') {
                    timeZone = TIMEZONE_UTC;
                    length = i22 + 1;
                } else {
                    if (cCharAt != '+' && cCharAt != '-') {
                        throw new IndexOutOfBoundsException("Invalid time zone indicator '" + cCharAt + "'");
                    }
                    strSubstring = str.substring(i22);
                    if (strSubstring.length() >= 5) {
                        strSubstring = strSubstring.concat("00");
                    }
                    length = i22 + strSubstring.length();
                    if (!"+0000".equals(strSubstring) || "+00:00".equals(strSubstring)) {
                        timeZone = TIMEZONE_UTC;
                    } else {
                        String strConcat = "GMT".concat(strSubstring);
                        TimeZone timeZone2 = TimeZone.getTimeZone(strConcat);
                        String id = timeZone2.getID();
                        if (!id.equals(strConcat) && !id.replace(Constants.Symbol.COLON, "").equals(strConcat)) {
                            throw new IndexOutOfBoundsException("Mismatching time zone indicator: " + strConcat + " given, resolves to " + timeZone2.getID());
                        }
                        timeZone = timeZone2;
                    }
                }
                GregorianCalendar gregorianCalendar2 = new GregorianCalendar(timeZone);
                gregorianCalendar2.setLenient(false);
                gregorianCalendar2.set(1, i17);
                gregorianCalendar2.set(2, i19 - 1);
                gregorianCalendar2.set(5, i23);
                gregorianCalendar2.set(11, i12);
                gregorianCalendar2.set(12, i13);
                gregorianCalendar2.set(13, i15);
                gregorianCalendar2.set(14, i14);
                parsePosition.setIndex(length);
                return gregorianCalendar2.getTime();
            }
            i12 = 0;
            i13 = 0;
            i14 = 0;
            i15 = 0;
            if (str.length() > i22) {
                throw new IllegalArgumentException("No time zone indicator");
            }
            cCharAt = str.charAt(i22);
            if (cCharAt == 'Z') {
                timeZone = TIMEZONE_UTC;
                length = i22 + 1;
            } else {
                if (cCharAt != '+') {
                    throw new IndexOutOfBoundsException("Invalid time zone indicator '" + cCharAt + "'");
                }
                strSubstring = str.substring(i22);
                if (strSubstring.length() >= 5) {
                    strSubstring = strSubstring.concat("00");
                }
                length = i22 + strSubstring.length();
                if ("+0000".equals(strSubstring)) {
                    timeZone = TIMEZONE_UTC;
                } else {
                    timeZone = TIMEZONE_UTC;
                }
            }
            GregorianCalendar gregorianCalendar3 = new GregorianCalendar(timeZone);
            gregorianCalendar3.setLenient(false);
            gregorianCalendar3.set(1, i17);
            gregorianCalendar3.set(2, i19 - 1);
            gregorianCalendar3.set(5, i23);
            gregorianCalendar3.set(11, i12);
            gregorianCalendar3.set(12, i13);
            gregorianCalendar3.set(13, i15);
            gregorianCalendar3.set(14, i14);
            parsePosition.setIndex(length);
            return gregorianCalendar3.getTime();
        } catch (IndexOutOfBoundsException e12) {
            e = e12;
            if (str == null) {
                strC = null;
            } else {
                strC = j.c('\"', "\"", str);
            }
            message = e.getMessage();
            if (message != null || message.isEmpty()) {
                message = "(" + e.getClass().getName() + ")";
            }
            ParseException parseException = new ParseException(m.c("Failed to parse date [", strC, "]: ", message), parsePosition.getIndex());
            parseException.initCause(e);
            throw parseException;
        } catch (NumberFormatException e13) {
            e = e13;
            if (str == null) {
                strC = null;
            } else {
                strC = j.c('\"', "\"", str);
            }
            message = e.getMessage();
            if (message != null) {
                message = "(" + e.getClass().getName() + ")";
            } else {
                message = "(" + e.getClass().getName() + ")";
            }
            ParseException parseException2 = new ParseException(m.c("Failed to parse date [", strC, "]: ", message), parsePosition.getIndex());
            parseException2.initCause(e);
            throw parseException2;
        } catch (IllegalArgumentException e14) {
            e = e14;
            if (str == null) {
                strC = null;
            } else {
                strC = j.c('\"', "\"", str);
            }
            message = e.getMessage();
            if (message != null) {
                message = "(" + e.getClass().getName() + ")";
            } else {
                message = "(" + e.getClass().getName() + ")";
            }
            ParseException parseException3 = new ParseException(m.c("Failed to parse date [", strC, "]: ", message), parsePosition.getIndex());
            parseException3.initCause(e);
            throw parseException3;
        }
    }

    private static int parseInt(String str, int i12, int i13) throws NumberFormatException {
        int i14;
        int i15;
        if (i12 < 0 || i13 > str.length() || i12 > i13) {
            throw new NumberFormatException(str);
        }
        if (i12 < i13) {
            i15 = i12 + 1;
            int iDigit = Character.digit(str.charAt(i12), 10);
            if (iDigit < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i12, i13));
            }
            i14 = -iDigit;
        } else {
            i14 = 0;
            i15 = i12;
        }
        while (i15 < i13) {
            int i16 = i15 + 1;
            int iDigit2 = Character.digit(str.charAt(i15), 10);
            if (iDigit2 < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i12, i13));
            }
            i14 = (i14 * 10) - iDigit2;
            i15 = i16;
        }
        return -i14;
    }

    public static String format(Date date, boolean z12) {
        return format(date, z12, TIMEZONE_UTC);
    }

    public static String format(Date date, boolean z12, TimeZone timeZone) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(timeZone, Locale.US);
        gregorianCalendar.setTime(date);
        StringBuilder sb2 = new StringBuilder(19 + (z12 ? 4 : 0) + (timeZone.getRawOffset() == 0 ? 1 : 6));
        padInt(sb2, gregorianCalendar.get(1), 4);
        sb2.append('-');
        padInt(sb2, gregorianCalendar.get(2) + 1, 2);
        sb2.append('-');
        padInt(sb2, gregorianCalendar.get(5), 2);
        sb2.append('T');
        padInt(sb2, gregorianCalendar.get(11), 2);
        sb2.append(':');
        padInt(sb2, gregorianCalendar.get(12), 2);
        sb2.append(':');
        padInt(sb2, gregorianCalendar.get(13), 2);
        if (z12) {
            sb2.append('.');
            padInt(sb2, gregorianCalendar.get(14), 3);
        }
        int offset = timeZone.getOffset(gregorianCalendar.getTimeInMillis());
        if (offset != 0) {
            int i12 = offset / 60000;
            int iAbs = Math.abs(i12 / 60);
            int iAbs2 = Math.abs(i12 % 60);
            sb2.append(offset >= 0 ? '+' : '-');
            padInt(sb2, iAbs, 2);
            sb2.append(':');
            padInt(sb2, iAbs2, 2);
        } else {
            sb2.append('Z');
        }
        return sb2.toString();
    }
}
