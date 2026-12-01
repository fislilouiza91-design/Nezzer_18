package com.taobao.android.tcrash;

import com.taobao.android.tcrash.launch.FileTask;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class j implements FileTask.FileAction {
    @Override // com.taobao.android.tcrash.launch.FileTask.FileAction
    public final void accept(File file) {
        TCrashAdapter.LocalFileTask.lambda$run$1(file);
    }
}
