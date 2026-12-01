package com.taobao.monitor.adapter.network;

import com.taobao.monitor.impl.common.Global;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class SenderLiteDb implements ILiteDb {
    private static final String FILE_NAME = "apm_db.db";
    private static final long KB_4 = 4194304;
    private File file;

    private void createSafeFile() throws Exception {
        lazyInitFileIfNeed();
        if (!this.file.exists()) {
            this.file.createNewFile();
        } else if (this.file.isDirectory()) {
            this.file.delete();
            this.file.createNewFile();
        }
    }

    private void lazyInitFileIfNeed() {
        if (this.file == null) {
            this.file = new File(Global.instance().context().getCacheDir() + "/apm_db.db");
        }
    }

    @Override // com.taobao.monitor.adapter.network.ILiteDb
    public void delete() {
        lazyInitFileIfNeed();
        if (this.file.exists()) {
            this.file.delete();
        }
    }

    @Override // com.taobao.monitor.adapter.network.ILiteDb
    public void insert(String str) throws Throwable {
        try {
            createSafeFile();
            if (this.file.length() >= 4194304) {
                return;
            }
            FileWriter fileWriter = null;
            try {
                FileWriter fileWriter2 = new FileWriter(this.file, true);
                try {
                    fileWriter2.append((CharSequence) str).append((CharSequence) "\n");
                    fileWriter2.close();
                } catch (Throwable th2) {
                    th = th2;
                    fileWriter = fileWriter2;
                    if (fileWriter != null) {
                        fileWriter.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    @Override // com.taobao.monitor.adapter.network.ILiteDb
    public List<String> select() throws Throwable {
        BufferedReader bufferedReader;
        try {
            createSafeFile();
            if (this.file.length() > 0) {
                try {
                    bufferedReader = new BufferedReader(new FileReader(this.file));
                    try {
                        ArrayList arrayList = new ArrayList();
                        for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                            arrayList.add(line);
                        }
                        bufferedReader.close();
                        return arrayList;
                    } catch (Throwable th2) {
                        th = th2;
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bufferedReader = null;
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
