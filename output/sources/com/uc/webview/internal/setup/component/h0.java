package com.uc.webview.internal.setup.component;

import com.uc.webview.base.cyclone.BSError;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashSet f49506a;

    static {
        HashSet hashSet = new HashSet();
        f49506a = hashSet;
        g0.a(0, hashSet, -1, -7, -8);
        g0.a(-11, hashSet, -12, -13, -14);
        g0.a(-16, hashSet, -21, -22, -23);
        g0.a(-26, hashSet, -27, -28, -101);
        g0.a(BSError.BSDIFF_INPUT_PATH_ATTR_NOT_SAME, hashSet, -105, -106, -107);
        g0.a(-108, hashSet, BSError.BSDIFF_OOM, BSError.BSDIFF_OLD_FILE_MD5_MISMATCH, BSError.BSDIFF_OLD_FILE_DEC_FAILED);
        g0.a(-119, hashSet, BSError.BSDIFF_NEW_FILE_WRITE_FAILED, BSError.BSDIFF_NEW_FILE_CLOSE_FAILED, BSError.BSDIFF_NEW_FILE_INVALID_SIZE);
        g0.a(BSError.BSDIFF_NEW_FILE_SIZE_MISMATC, hashSet, -126, -127, -128);
        g0.a(BSError.BSDIFF_PATCH_FAILED, hashSet, BSError.BSDIFF_PATCH_FILE_INVALID, BSError.BSDIFF_PATCH_FILE_LOAD_FAILED, BSError.BSDIFF_PATCH_FILE_INVALID_MAGIC);
        g0.a(BSError.BSDIFF_PATCH_FILE_INVALID_VER, hashSet, BSError.BSDIFF_PATCH_FILE_INVALID_FMT, BSError.BSDIFF_PATCH_FILE_LZMA_DECODE_FAILED, BSError.BSDIFF_PATCH_FILE_INVALID_DIFF_SIZE);
        g0.a(BSError.BSDIFF_PATCH_DATA_INVALID_CTRLA, hashSet, BSError.BSDIFF_PATCH_DATA_INVALID_CTRLB, BSError.BSDIFF_PATCH_DATA_INVALID_CTRLC, BSError.BSDIFF_PATCH_FILE_INVALID_CHECKSUM);
        g0.a(BSError.BSDIFF_PATCH_WORKDIR_NOT_PROVIDED, hashSet, BSError.BSDIFF_PATCH_FILE_DEC_FAILED, BSError.BSDIFF_PATCH_UNZIP_FAILED, -147);
        g0.a(-148, hashSet, -149, -150, -151);
        g0.a(-152, hashSet, -153, -160, -161);
        g0.a(-162, hashSet, -199, -200, -201);
        g0.a(-250, hashSet, -251, -256, -257);
        g0.a(-258, hashSet, -259, -260, -261);
        g0.a(-262, hashSet, -263, -264, -265);
        g0.a(-269, hashSet, -270, -271, -272);
        g0.a(-277, hashSet, -278, -279, -280);
        g0.a(-300, hashSet, -301, -302, -303);
        g0.a(-401, hashSet, -404, -405, -406);
        g0.a(-407, hashSet, -408, -450, -451);
        g0.a(-452, hashSet, -454, -455, -9999);
    }
}
