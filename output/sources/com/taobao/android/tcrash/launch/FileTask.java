package com.taobao.android.tcrash.launch;

import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class FileTask {
    private final FileAction mAction;
    private final File[] mFiles;

    public interface FileAction {
        void accept(File file);
    }

    private FileTask(File[] fileArr, FileAction fileAction) {
        this.mFiles = fileArr;
        this.mAction = fileAction;
    }

    public static FileTask with(File[] fileArr, FileAction fileAction) {
        return new FileTask(fileArr, fileAction);
    }

    public void execute() {
        File[] fileArr = this.mFiles;
        if (fileArr == null || this.mAction == null) {
            return;
        }
        for (File file : fileArr) {
            this.mAction.accept(file);
        }
    }
}
