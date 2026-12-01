package com.uc.webview.internal.setup.component;

import com.uc.webview.base.cyclone.BSError;
import com.uc.webview.base.cyclone.Z7Error;
import com.uc.webview.export.WebViewClient;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class e0 {
    public static void a(StringBuilder sb, l1 l1Var) {
        sb.append(l1Var.a.a);
        if (l1Var.c != null) {
            sb.append('(');
            sb.append(l1Var.c.b());
            int[] iArr = {1, 2};
            int i = 0;
            while (true) {
                if (i >= 2) {
                    sb.append('.');
                    sb.append(l1Var.c.g);
                    break;
                } else {
                    if (l1Var.a.b == iArr[i]) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            if (l1Var.c.c != null) {
                sb.append("↓");
            }
            sb.append(')');
        }
        sb.append(", ");
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0049  */
    /* JADX WARN: Code duplicated, block: B:39:0x004c  */
    /* JADX WARN: Code duplicated, block: B:40:0x004e  */
    public static void a(String str, int i, x xVar) {
        int i2;
        Object obj;
        if (i == 0 || i == -1) {
            i2 = 4;
        } else if (i == -5) {
            i2 = 6;
        } else if (i == -7 || i == -8) {
            i2 = 4;
        } else if (i == -455) {
            i2 = 99;
        } else if (i == -454) {
            i2 = 4;
        } else if (i == -451) {
            i2 = 6;
        } else if (i == -450) {
            i2 = 99;
        } else if (i == -251 || i == -250 || i == -201 || i == -200) {
            i2 = 6;
        } else if (i == -162) {
            i2 = 4;
        } else if (i != -161) {
            switch (i) {
                case -9999:
                case -266:
                case -148:
                case -147:
                case BSError.BSDIFF_PATCH_FILE_DEC_FAILED /* -145 */:
                case BSError.BSDIFF_PATCH_FILE_INVALID_CHECKSUM /* -143 */:
                case BSError.BSDIFF_PATCH_FILE_NOT_EXISTS /* -142 */:
                case BSError.BSDIFF_PATCH_OPEN_DIR_FAILED /* -141 */:
                case BSError.BSDIFF_PATCH_DATA_INVALID_CTRLC /* -140 */:
                case BSError.BSDIFF_PATCH_DATA_INVALID_CTRLB /* -139 */:
                case BSError.BSDIFF_PATCH_DATA_INVALID_CTRLA /* -138 */:
                case BSError.BSDIFF_PATCH_FILE_INVALID_DIFF_SIZE /* -137 */:
                case BSError.BSDIFF_PATCH_FILE_LZMA_DECODE_FAILED /* -136 */:
                case BSError.BSDIFF_PATCH_FILE_INVALID_FMT /* -134 */:
                case BSError.BSDIFF_PATCH_FILE_INVALID_VER /* -133 */:
                case BSError.BSDIFF_PATCH_FILE_INVALID_MAGIC /* -132 */:
                case BSError.BSDIFF_PATCH_FILE_LOAD_FAILED /* -131 */:
                case BSError.BSDIFF_PATCH_FILE_INVALID /* -130 */:
                case BSError.BSDIFF_PATCH_FAILED /* -129 */:
                case -128:
                case -127:
                case -126:
                case BSError.BSDIFF_NEW_FILE_SIZE_MISMATC /* -125 */:
                case BSError.BSDIFF_NEW_FILE_INVALID_SIZE /* -124 */:
                case BSError.BSDIFF_NEW_FILE_CLOSE_FAILED /* -122 */:
                case BSError.BSDIFF_NEW_FILE_WRITE_FAILED /* -121 */:
                case -119:
                case BSError.BSDIFF_OOM /* -109 */:
                case -108:
                case -107:
                case -106:
                case -105:
                case BSError.BSDIFF_INPUT_PATH_ATTR_NOT_SAME /* -103 */:
                case BSError.BSDIFF_UNSUPPORT_CMD /* -101 */:
                case -9:
                case 0:
                    i2 = 4;
                    break;
                case -265:
                case -264:
                case -263:
                case -262:
                case -261:
                case -260:
                case -259:
                case -258:
                case -257:
                case -256:
                case -153:
                case -152:
                case -151:
                case -150:
                case -149:
                case BSError.BSDIFF_PATCH_UNZIP_FAILED /* -146 */:
                case BSError.BSDIFF_PATCH_WORKDIR_NOT_PROVIDED /* -144 */:
                case BSError.BSDIFF_OLD_FILE_DEC_FAILED /* -116 */:
                case BSError.BSDIFF_OLD_FILE_MD5_MISMATCH /* -115 */:
                case BSError.BSDIFF_OLD_FILE_LOAD_FAILEDA /* -111 */:
                case BSError.BSDIFF_OLD_FILE_INVALID /* -110 */:
                case -28:
                case -27:
                case -26:
                case -23:
                case -22:
                case -21:
                case Z7Error.SZ_ERROR_ARCHIVE /* -16 */:
                case WebViewClient.ERROR_TOO_MANY_REQUESTS /* -15 */:
                case -14:
                case -13:
                case -12:
                case -11:
                case -10:
                    i2 = 6;
                    break;
                default:
                    switch (i) {
                        default:
                            switch (i) {
                                default:
                                    switch (i) {
                                        default:
                                            switch (i) {
                                                case -272:
                                                case -271:
                                                    break;
                                                case -270:
                                                    break;
                                                case -269:
                                                    i2 = 99;
                                                    break;
                                                default:
                                                    i2 = 2;
                                                    break;
                                            }
                                        case -280:
                                        case -279:
                                        case -278:
                                        case -277:
                                            i2 = 4;
                                            break;
                                    }
                                case -303:
                                case -302:
                                case -301:
                                case -300:
                                    i2 = 4;
                                    break;
                            }
                        case -408:
                        case -407:
                        case -406:
                        case -405:
                        case -404:
                        case -403:
                        case -402:
                        case -401:
                            i2 = 6;
                            break;
                    }
                    break;
            }
        } else {
            i2 = 99;
        }
        if (n0.a(i2)) {
            return;
        }
        String strA = f0.a(i);
        if (xVar == null) {
            obj = xVar;
            obj = "";
        }
        obj = xVar;
        Object[] objArr = {"", strA, obj, null};
        if (n0.a(i2)) {
            return;
        }
        n0.a(i2, str, String.format(Locale.getDefault(), "%s[%s] %s", objArr), n0.a(objArr));
    }
}
