package com.ut.mini.crashhandler;

import android.text.TextUtils;
import com.taobao.analysis.v3.Constants;
import java.io.PrintWriter;
import java.io.StringWriter;
import ph.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UTExceptionParser {

    public static class UTExceptionItem {
        String mExpName = null;
        String mMd5 = null;
        String mCrashDetail = null;
        boolean mCrashedByUT = false;

        public String getCrashDetail() {
            return this.mCrashDetail;
        }

        public String getExpName() {
            return this.mExpName;
        }

        public String getMd5() {
            return this.mMd5;
        }

        public boolean isCrashedByUT() {
            return this.mCrashedByUT;
        }

        public void setCrashDetail(String str) {
            this.mCrashDetail = str;
        }

        public void setExpName(String str) {
            this.mExpName = str;
        }

        public void setMd5(String str) {
            this.mMd5 = str;
        }

        public void setmCrashedByUT(boolean z12) {
            this.mCrashedByUT = z12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0050  */
    /* JADX WARN: Code duplicated, block: B:23:0x005b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0063  */
    /* JADX WARN: Code duplicated, block: B:28:0x0070  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a3  */
    public static UTExceptionItem parse(Throwable th2) {
        String strReplaceAll;
        int iIndexOf;
        int iIndexOf2;
        if (th2 == null) {
            return null;
        }
        UTExceptionItem uTExceptionItem = new UTExceptionItem();
        Throwable cause = th2.getCause();
        if (cause == null) {
            cause = th2;
        }
        StackTraceElement[] stackTrace = cause.getStackTrace();
        if (stackTrace.length > 0 && stackTrace[0] != null) {
            String string = cause.toString();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            try {
                try {
                    th2.printStackTrace(printWriter);
                    strReplaceAll = stringWriter.toString();
                    try {
                        printWriter.close();
                        stringWriter.close();
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                    strReplaceAll = "";
                }
            } catch (Exception unused3) {
                printWriter.close();
                stringWriter.close();
                strReplaceAll = "";
                iIndexOf = string.indexOf("}:");
                if (iIndexOf > 0) {
                    string = string.substring(iIndexOf + 2).trim();
                } else {
                    iIndexOf2 = string.indexOf(Constants.Symbol.COLON);
                    if (iIndexOf2 > 0) {
                        string = string.substring(0, iIndexOf2);
                    }
                }
                uTExceptionItem.setExpName(string);
                if (!TextUtils.isEmpty(strReplaceAll)) {
                    strReplaceAll = strReplaceAll.replaceAll("\n", "++");
                }
                uTExceptionItem.setCrashDetail(strReplaceAll);
                uTExceptionItem.setMd5(f.a(strReplaceAll.getBytes()));
                if (strReplaceAll.contains("com.taobao.statistic")) {
                    uTExceptionItem.setmCrashedByUT(true);
                } else {
                    uTExceptionItem.setmCrashedByUT(true);
                }
                return uTExceptionItem;
            } catch (Throwable th3) {
                try {
                    printWriter.close();
                    stringWriter.close();
                } catch (Exception unused4) {
                }
                throw th3;
            }
            iIndexOf = string.indexOf("}:");
            if (iIndexOf > 0) {
                string = string.substring(iIndexOf + 2).trim();
            } else {
                iIndexOf2 = string.indexOf(Constants.Symbol.COLON);
                if (iIndexOf2 > 0) {
                    string = string.substring(0, iIndexOf2);
                }
            }
            uTExceptionItem.setExpName(string);
            if (!TextUtils.isEmpty(strReplaceAll)) {
                strReplaceAll = strReplaceAll.replaceAll("\n", "++");
            }
            uTExceptionItem.setCrashDetail(strReplaceAll);
            uTExceptionItem.setMd5(f.a(strReplaceAll.getBytes()));
            if (strReplaceAll.contains("com.taobao.statistic") || strReplaceAll.contains("com.ut") || strReplaceAll.contains("org.usertrack")) {
                uTExceptionItem.setmCrashedByUT(true);
            } else {
                uTExceptionItem.setmCrashedByUT(false);
            }
        }
        return uTExceptionItem;
    }
}
