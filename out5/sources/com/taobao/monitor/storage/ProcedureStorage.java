package com.taobao.monitor.storage;

import androidx.annotation.NonNull;
import b.b;
import com.taobao.monitor.ProcedureGlobal;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.network.ProcedureLifecycleImpl;
import com.taobao.monitor.procedure.ProcedureImpl;
import com.taobao.monitor.procedure.Value;
import com.taobao.monitor.procedure.model.Event;
import com.taobao.monitor.procedure.model.Stage;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ProcedureStorage implements ProcedureImpl.IProcedureLifeCycle {
    public static final String DEFAULT_SAVE_DIR = "apm";
    private static final int MAX_FILE_SIZE = 10;
    private static final String TAG = "ProcedureStorage";

    private void ensureDirCacheSize(File file) {
        File[] fileArrListFiles;
        if (file == null || !file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length < 10) {
            return;
        }
        quickSort(fileArrListFiles, 0, fileArrListFiles.length - 1);
        for (int i = 0; i < fileArrListFiles.length - 9; i++) {
            fileArrListFiles[i].delete();
        }
    }

    private void ensureFileExit(File file) {
        if (file.exists()) {
            return;
        }
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        try {
            file.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private String getPageName(Value value) {
        Object obj = value.properties().get("pageName");
        return obj == null ? "null" : (String) obj;
    }

    @NonNull
    public static File getSaveDir() {
        StringBuilder sb = new StringBuilder();
        sb.append(ProcedureGlobal.instance().context().getCacheDir());
        String str = File.separator;
        return new File(b.a(str, DEFAULT_SAVE_DIR, str, sb));
    }

    public static void quickSort(File[] fileArr, int i, int i2) {
        if (i >= i2) {
            return;
        }
        File file = fileArr[i];
        int i3 = i;
        int i4 = i2;
        while (i3 < i4) {
            while (fileArr[i4].lastModified() >= file.lastModified() && i3 < i4) {
                i4--;
            }
            while (fileArr[i3].lastModified() <= file.lastModified() && i3 < i4) {
                i3++;
            }
            File file2 = fileArr[i4];
            fileArr[i4] = fileArr[i3];
            fileArr[i3] = file2;
        }
        fileArr[i] = fileArr[i3];
        fileArr[i3] = file;
        quickSort(fileArr, i, i4 - 1);
        quickSort(fileArr, i4 + 1, i2);
    }

    private void save(Value value) throws Throwable {
        if (value.topic() == null) {
            return;
        }
        if ("pageLoad".equals(value.simpleTopic()) || "startup".equals(value.simpleTopic())) {
            File saveDir = getSaveDir();
            String str = value.simpleTopic() + "_" + getPageName(value) + "_" + value.session() + ".json";
            ensureDirCacheSize(saveDir);
            saveToFile(saveDir, str, ProcedureLifecycleImpl.doSendData(value));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002f, code lost:
    
        r12 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
    
        r12.printStackTrace();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void saveToFile(java.io.File r10, java.lang.String r11, java.lang.String r12) throws java.lang.Throwable {
        /*
            r9 = this;
            r0 = 2
            r1 = 1
            r2 = 0
            r3 = 3
            java.lang.String r4 = "存储成功"
            java.lang.String r5 = "ProcedureStorage"
            java.io.File r6 = new java.io.File
            r6.<init>(r10, r11)
            r9.ensureFileExit(r6)
            r7 = 0
            java.io.FileOutputStream r8 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L4c java.io.IOException -> L4e java.io.FileNotFoundException -> L50
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L4c java.io.IOException -> L4e java.io.FileNotFoundException -> L50
            java.nio.channels.FileChannel r6 = r8.getChannel()     // Catch: java.lang.Throwable -> L43 java.io.IOException -> L46 java.io.FileNotFoundException -> L49
            java.lang.String r7 = "utf8"
            java.nio.charset.Charset r7 = java.nio.charset.Charset.forName(r7)     // Catch: java.lang.Throwable -> L43 java.io.IOException -> L46 java.io.FileNotFoundException -> L49
            java.nio.ByteBuffer r12 = r7.encode(r12)     // Catch: java.lang.Throwable -> L43 java.io.IOException -> L46 java.io.FileNotFoundException -> L49
        L24:
            int r7 = r6.write(r12)     // Catch: java.lang.Throwable -> L43 java.io.IOException -> L46 java.io.FileNotFoundException -> L49
            if (r7 == 0) goto L2b
            goto L24
        L2b:
            r8.close()     // Catch: java.io.IOException -> L2f
            goto L33
        L2f:
            r12 = move-exception
            r12.printStackTrace()
        L33:
            java.lang.String r10 = r10.getPath()
            java.lang.Object[] r12 = new java.lang.Object[r3]
            r12[r2] = r4
            r12[r1] = r10
            r12[r0] = r11
            com.taobao.monitor.logger.Logger.d(r5, r12)
            goto L8b
        L43:
            r12 = move-exception
            r7 = r8
            goto L8c
        L46:
            r12 = move-exception
            r7 = r8
            goto L52
        L49:
            r12 = move-exception
            r7 = r8
            goto L6f
        L4c:
            r12 = move-exception
            goto L8c
        L4e:
            r12 = move-exception
            goto L52
        L50:
            r12 = move-exception
            goto L6f
        L52:
            r12.printStackTrace()     // Catch: java.lang.Throwable -> L4c
            if (r7 == 0) goto L5f
            r7.close()     // Catch: java.io.IOException -> L5b
            goto L5f
        L5b:
            r12 = move-exception
            r12.printStackTrace()
        L5f:
            java.lang.String r10 = r10.getPath()
            java.lang.Object[] r12 = new java.lang.Object[r3]
            r12[r2] = r4
            r12[r1] = r10
            r12[r0] = r11
            com.taobao.monitor.logger.Logger.d(r5, r12)
            goto L8b
        L6f:
            r12.printStackTrace()     // Catch: java.lang.Throwable -> L4c
            if (r7 == 0) goto L7c
            r7.close()     // Catch: java.io.IOException -> L78
            goto L7c
        L78:
            r12 = move-exception
            r12.printStackTrace()
        L7c:
            java.lang.String r10 = r10.getPath()
            java.lang.Object[] r12 = new java.lang.Object[r3]
            r12[r2] = r4
            r12[r1] = r10
            r12[r0] = r11
            com.taobao.monitor.logger.Logger.d(r5, r12)
        L8b:
            return
        L8c:
            if (r7 == 0) goto L96
            r7.close()     // Catch: java.io.IOException -> L92
            goto L96
        L92:
            r6 = move-exception
            r6.printStackTrace()
        L96:
            java.lang.String r10 = r10.getPath()
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r3[r2] = r4
            r3[r1] = r10
            r3[r0] = r11
            com.taobao.monitor.logger.Logger.d(r5, r3)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.monitor.storage.ProcedureStorage.saveToFile(java.io.File, java.lang.String, java.lang.String):void");
    }

    @Override // com.taobao.monitor.procedure.ProcedureImpl.IProcedureLifeCycle
    public void begin(Value value) {
    }

    @Override // com.taobao.monitor.procedure.ProcedureImpl.IProcedureLifeCycle
    public void end(Value value) throws Throwable {
        try {
            save(value);
        } catch (Exception e) {
            DataLoggerUtils.log(TAG, e);
        }
    }

    @Override // com.taobao.monitor.procedure.ProcedureImpl.IProcedureLifeCycle
    public void event(Value value, Event event) {
    }

    @Override // com.taobao.monitor.procedure.ProcedureImpl.IProcedureLifeCycle
    public void stage(Value value, Stage stage) {
    }
}
