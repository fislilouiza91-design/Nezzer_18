package com.taobao.tao.log.uploader.service;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.aliexpress.module.navigation.service.pojo.WeexUrlConvertRule;
import com.taobao.tao.log.TLogUtils;
import com.taobao.tao.log.statistics.ErrorCode;
import com.taobao.tao.log.uploader.service.CommonUDFUploader;
import com.taobao.tao.log.utils.TLogThreadPool;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CommonUDFUploader implements TLogFileUploader {
    public static final String BIZ_CODE = "common_file_upload";
    private static final String DATA_APP_FOLDER = "$data_app/";
    private static final String EXTERNAL_FOLDER = "$external/";
    private static final String INTERNAL_FOLDER = "$internal/";
    private static final String SYSTEM_FOLDER = "$system/";
    private static final String ZIP_FILE_NAME = "udf.zip";

    private static void execute(Context context, TLogUploadMsg tLogUploadMsg, TLogFileUploaderCallBack tLogFileUploaderCallBack) {
        Map<String, String> map;
        TLogUploadFileModel tLogUploadFileModel = new TLogUploadFileModel();
        tLogUploadFileModel.bizCode = BIZ_CODE;
        if (tLogUploadMsg == null || (map = tLogUploadMsg.extInfo) == null) {
            onFailedCallback(tLogUploadFileModel, tLogFileUploaderCallBack, ErrorCode.DATA_EMPTY, "uploadMsg is null");
            return;
        }
        tLogUploadFileModel.extraInfos = map;
        try {
            List<File> listFindFile = findFile(context, map.get("path"));
            if (listFindFile == null || listFindFile.isEmpty()) {
                onFailedCallback(tLogUploadFileModel, tLogFileUploaderCallBack, ErrorCode.UPLOAD_NO_FILE, "can't find files!");
                return;
            }
            tLogUploadFileModel.fileList = new ArrayList();
            File file = new File(context.getCacheDir(), "udf");
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, System.currentTimeMillis() + "_udf.zip");
            if (!TLogUtils.zipFile(listFindFile, file2) || !file2.exists()) {
                onFailedCallback(tLogUploadFileModel, tLogFileUploaderCallBack, ErrorCode.FILE_ZIP_ERROR, "failed to zip files");
                return;
            }
            if (file2.length() > 99614720) {
                file2.delete();
                onFailedCallback(tLogUploadFileModel, tLogFileUploaderCallBack, ErrorCode.UDF_FILE_LARGE, "file is large than 95M");
            } else {
                tLogUploadFileModel.fileList.add(file2.getAbsolutePath());
                tLogUploadFileModel.deleteFile = true;
                tLogFileUploaderCallBack.onFileUpload(tLogUploadFileModel);
            }
        } catch (Exception e12) {
            onFailedCallback(tLogUploadFileModel, tLogFileUploaderCallBack, ErrorCode.CODE_EXC, e12.getMessage());
        }
    }

    private static List<File> findFile(Context context, String str) {
        File rootDirectory;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File parentFile = context.getFilesDir().getParentFile();
        File parentFile2 = "mounted".equals(Environment.getExternalStorageState()) ? context.getExternalCacheDir().getParentFile() : null;
        ArrayList arrayList = new ArrayList();
        for (String str2 : str.split(",")) {
            int i12 = 10;
            if (str2.toLowerCase().startsWith(INTERNAL_FOLDER)) {
                rootDirectory = parentFile;
            } else if (str2.startsWith(EXTERNAL_FOLDER) && parentFile2 != null) {
                rootDirectory = parentFile2;
            } else if (str2.startsWith(DATA_APP_FOLDER)) {
                rootDirectory = new File(context.getPackageCodePath()).getParentFile();
            } else {
                if (str2.startsWith(SYSTEM_FOLDER)) {
                    rootDirectory = Environment.getRootDirectory();
                    i12 = 8;
                } else {
                    continue;
                }
            }
            if (rootDirectory == null) {
                return null;
            }
            File file = new File(rootDirectory, str2.substring(i12));
            String name = file.getName();
            if (name.endsWith(WeexUrlConvertRule.KEY_QUERY_PATH_VALUE)) {
                List<File> listSearchFilesByRegex = TLogUtils.searchFilesByRegex(file.getParentFile(), name.substring(0, name.length() - 1));
                if (listSearchFilesByRegex != null) {
                    arrayList.addAll(listSearchFilesByRegex);
                }
            } else if (file.exists() && file.length() > 0) {
                arrayList.add(file);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$executeUploadTask$0(Context context, TLogUploadMsg tLogUploadMsg, TLogFileUploaderCallBack tLogFileUploaderCallBack) {
        try {
            execute(context, tLogUploadMsg, tLogFileUploaderCallBack);
        } catch (Exception unused) {
            tLogFileUploaderCallBack.onFileUpload(null);
        }
    }

    private static void onFailedCallback(TLogUploadFileModel tLogUploadFileModel, TLogFileUploaderCallBack tLogFileUploaderCallBack, ErrorCode errorCode, String str) {
        tLogUploadFileModel.errCode = errorCode.getValue();
        tLogUploadFileModel.errInfo = str;
        tLogFileUploaderCallBack.onFileUpload(tLogUploadFileModel);
    }

    @Override // com.taobao.tao.log.uploader.service.TLogFileUploader
    public void executeUploadTask(final Context context, final TLogUploadMsg tLogUploadMsg, final TLogFileUploaderCallBack tLogFileUploaderCallBack) {
        TLogThreadPool.getInstance().execute(new Runnable() { // from class: as1.a
            @Override // java.lang.Runnable
            public final void run() {
                CommonUDFUploader.lambda$executeUploadTask$0(context, tLogUploadMsg, tLogFileUploaderCallBack);
            }
        });
    }

    @Override // com.taobao.tao.log.uploader.service.TLogFileUploader
    public String getBizCode() {
        return BIZ_CODE;
    }

    @Override // com.taobao.tao.log.uploader.service.TLogFileUploader
    public void onUploadDone(boolean z12, String str) {
    }
}
