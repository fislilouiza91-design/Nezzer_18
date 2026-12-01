package com.taobao.android.tcrash.core.anr;

import android.content.Context;
import android.os.FileObserver;
import aq0.a0;
import com.aliexpress.android.moduleaidetail.ui.bottombar.m;
import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import com.taobao.android.tcrash.common.Global;
import com.taobao.android.tcrash.common.Switcher;
import com.taobao.android.tcrash.log.Logger;
import java.io.File;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AnrFileObserver {
    private static final String TAG = "AnrFileObserver";
    private final Context mContext;
    private final String mDir;
    private final FileObserver mFileObserver;
    private final OnAnrListener mListener;

    public interface OnAnrListener {
        void onAnr(String str);
    }

    private AnrFileObserver(Context context, String str, OnAnrListener onAnrListener) {
        this.mContext = context;
        this.mListener = onAnrListener;
        this.mDir = str;
        this.mFileObserver = new FileObserver(str, 8) { // from class: com.taobao.android.tcrash.core.anr.AnrFileObserver.1
            @Override // android.os.FileObserver
            public void onEvent(int i12, String str2) {
                if (str2 != null) {
                    try {
                        Logger.e(AnrFileObserver.TAG, str2, "anr happened");
                        AnrFileObserver.this.handleAnr(AnrFileObserver.this.mDir + MMYYInputEditText.Separator + str2);
                    } catch (Throwable th2) {
                        Logger.printThrowable(th2);
                    }
                }
            }
        };
    }

    public static AnrFileObserver create(Context context, OnAnrListener onAnrListener) {
        return new AnrFileObserver(context, "/data/anr", onAnrListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleAnr(String str) {
        OnAnrListener onAnrListener = this.mListener;
        if (onAnrListener != null) {
            synchronized (onAnrListener) {
                try {
                    if (str.contains(AgooConstants.MESSAGE_TRACE) && isSelfAnr(str)) {
                        this.mListener.onAnr(str);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    private boolean isSelfAnr(String str) {
        File file = new File(str);
        if (file.exists()) {
            return new TracesFinder(this.mContext, file).found();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$start$0() {
        handleAnr(a0.b(new StringBuilder(), this.mDir, "/traces.txt"));
    }

    public void start() {
        Global.instance().executor().execute(new m(this, 2));
        if (Switcher.value("useFileObserve", false)) {
            this.mFileObserver.startWatching();
        }
    }

    public void stop() {
        this.mFileObserver.stopWatching();
    }
}
