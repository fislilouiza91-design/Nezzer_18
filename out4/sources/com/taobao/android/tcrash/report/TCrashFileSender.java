package com.taobao.android.tcrash.report;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.play.core.splitinstall.internal.f0;
import com.taobao.android.tcrash.annotation.FileType;
import com.taobao.android.tcrash.common.Global;
import com.taobao.android.tcrash.config.Configuration;
import com.taobao.android.tcrash.log.Logger;
import com.taobao.android.tcrash.monitor.TCrashMonitor;
import com.taobao.android.tcrash.tbrest.TBRestProxy;
import com.taobao.android.tcrash.utils.FileUtils;
import hl.b;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class TCrashFileSender implements FileSender {
    private static final String COMPRESS = "MOTU_REPORTER_SDK_3.0.0_PRIVATE_COMPRESS";
    private static final int INVALID_TYPE = -1;
    private static final String PRIVATE = "MOTU_REPORTER_SDK_3.0.0_PRIVATE";
    private static final String TAG = "TCrashFileSender";

    private void innerSend(File file, int i, FileSender.Callback callback) {
        boolean z = callback instanceof FileSender.Lifecycle;
        if (z) {
            ((FileSender.Lifecycle) callback).beforeSend();
        }
        try {
            boolean server = toServer(i, file);
            if (z) {
                ((FileSender.Lifecycle) callback).afterSend(server);
            }
            callback.onCompleted(file, server);
        } catch (Throwable th) {
            try {
                Logger.printThrowable(th);
            } finally {
                if (z) {
                    ((FileSender.Lifecycle) callback).afterSend(false);
                }
                callback.onCompleted(file, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$send$0(String str, File file, FileSender.Callback callback) {
        innerSend(file, transferId(str), callback);
    }

    @VisibleForTesting
    private boolean toServer(int i, File file) {
        String string = FileUtils.readString(file);
        if (TextUtils.isEmpty(string)) {
            Logger.e(TAG, "file content is empty");
            TCrashMonitor.instance().commit("EMPTY_FILE", "TCrash", FileType.ANR);
            return false;
        }
        Configuration configurationInstance = Configuration.instance();
        String string2 = configurationInstance.getString(Configuration.adashxServerHost, "h-adashx.ut.taobao.com");
        boolean z = configurationInstance.getBoolean(Configuration.enableReportContentCompress, true);
        String str = z ? COMPRESS : PRIVATE;
        if (z) {
            string = b.b(f0.c(string.getBytes()));
        }
        return tbRestSend(string2, i, str, string);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x000d  */
    private static int transferId(String str) {
        str.getClass();
        switch (str) {
            case "native":
            case "anr":
                return 61006;
            case "java":
                return 1;
            default:
                Logger.e("Not Support Type", str);
                return -1;
        }
    }

    @Override // com.taobao.android.tcrash.report.FileSender
    public void send(@NonNull final File file, final String str, @NonNull final FileSender.Callback callback) {
        Global.instance().executor().execute(new Runnable() { // from class: com.taobao.android.tcrash.report.a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$send$0(str, file, callback);
            }
        });
    }

    public boolean tbRestSend(String str, int i, String str2, String str3) {
        return TBRestProxy.send(str, i, str2, str3);
    }
}
