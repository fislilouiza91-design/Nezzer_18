package com.taobao.android.tcrash;

import com.taobao.android.tcrash.annotation.FileType;
import com.taobao.android.tcrash.build.TCrashContentBuilder;
import com.taobao.android.tcrash.config.Constants;
import com.taobao.android.tcrash.config.TCrashEnv;
import com.taobao.android.tcrash.core.TCrashJvmFileBuilder;
import com.taobao.android.tcrash.report.TCrashReport;
import com.taobao.android.tcrash.storage.TbFileManager;
import com.taobao.android.tcrash.utils.FileUtils;
import com.taobao.android.tcrash.utils.ThrowableUtils;
import java.io.File;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TCrashFileBuilder implements TCrashJvmFileBuilder {
    private final TCrashEnv mEnv;

    public TCrashFileBuilder(TCrashEnv tCrashEnv) {
        this.mEnv = tCrashEnv;
    }

    private String makeCrashContent(String str, Thread thread, Throwable th, Map<String, Object> map) {
        TCrashContentBuilder tCrashContentBuilder = new TCrashContentBuilder();
        tCrashContentBuilder.appendBanner(this.mEnv, str, FileType.CRASH_JAVA).appendThrowable(this.mEnv.processName(), th, thread).appendDumpThread(thread).appendExtraInfo(map).appendStatus().appendStorageInfo(this.mEnv.context()).appendFileDescriptor().appendApplicationMemInfo(this.mEnv.context(), ThrowableUtils.getCause(th) instanceof OutOfMemoryError).appendLogcat().done();
        return tCrashContentBuilder.toString();
    }

    private File makeJvmCrashFile(Thread thread, Throwable th, Map<String, Object> map) {
        String strBuildReportName = TCrashReport.Helper.buildReportName(this.mEnv, FileType.CRASH_JAVA, "true".equals(map.get(Constants.REPORT_IGNORE)) ? "ignore" : "catch");
        File file = new File(new TbFileManager(this.mEnv.context(), this.mEnv.processName()).tombstoneDir(), strBuildReportName);
        FileUtils.writeString(file, makeCrashContent(strBuildReportName, thread, th, map));
        return file;
    }

    @Override // com.taobao.android.tcrash.core.TCrashJvmFileBuilder
    public File build(Thread thread, Throwable th, Map<String, Object> map) {
        return makeJvmCrashFile(thread, th, map);
    }
}
