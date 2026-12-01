package com.taobao.monitor.network;

import android.text.TextUtils;
import aq0.a0;
import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import com.taobao.ju.track.param.BaseParamBuilder;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.logger.Logger;
import com.taobao.monitor.storage.ProcedureStorage;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UploadStorage {
    private static final String TAG = "UploadStorage";
    private static volatile UploadStorage singleton;
    private String namespace;
    private UploadLifecycle uploadLifecycle;

    public interface UploadLifecycle {
        String onDataLoaded(File file, String str);

        void onEnd();

        void onSend(String str, String str2);

        void onStart(boolean z12);
    }

    private UploadStorage() {
    }

    public static UploadStorage getInstance() {
        if (singleton == null) {
            synchronized (UploadStorage.class) {
                try {
                    if (singleton == null) {
                        singleton = new UploadStorage();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return singleton;
    }

    private String getTopic(File file) {
        String name = file.getName();
        if (TextUtils.isEmpty(name)) {
            return a0.b(new StringBuilder(), this.namespace, "/error");
        }
        return this.namespace + MMYYInputEditText.Separator + name.split(BaseParamBuilder.DIVIDER)[0];
    }

    private String readFileContent(File file) throws Exception {
        StringBuilder sb2 = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                break;
                            }
                            if (sb2.length() > 0) {
                                sb2.append("\n");
                            }
                            sb2.append(line);
                        } catch (IOException e12) {
                            e = e12;
                            bufferedReader = bufferedReader2;
                            e.printStackTrace();
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            return sb2.toString();
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e13) {
                                    e13.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    }
                    bufferedReader2.close();
                } catch (IOException e14) {
                    e = e14;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e15) {
            e15.printStackTrace();
        }
        return sb2.toString();
    }

    public void setNamespace(String str) {
        this.namespace = str;
    }

    public void setUploadLifecycle(UploadLifecycle uploadLifecycle) {
        this.uploadLifecycle = uploadLifecycle;
    }

    public void upload(boolean z12) {
        UploadLifecycle uploadLifecycle = this.uploadLifecycle;
        if (uploadLifecycle != null) {
            uploadLifecycle.onStart(z12);
        }
        File saveDir = ProcedureStorage.getSaveDir();
        if (!saveDir.exists() || !saveDir.isDirectory()) {
            UploadLifecycle uploadLifecycle2 = this.uploadLifecycle;
            if (uploadLifecycle2 != null) {
                uploadLifecycle2.onEnd();
                return;
            }
            return;
        }
        File[] fileArrListFiles = saveDir.listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            UploadLifecycle uploadLifecycle3 = this.uploadLifecycle;
            if (uploadLifecycle3 != null) {
                uploadLifecycle3.onEnd();
                return;
            }
            return;
        }
        for (File file : fileArrListFiles) {
            Logger.d(TAG, "开始上传文件：", file.getName());
            try {
                String fileContent = readFileContent(file);
                file.delete();
                UploadLifecycle uploadLifecycle4 = this.uploadLifecycle;
                if (uploadLifecycle4 != null) {
                    fileContent = uploadLifecycle4.onDataLoaded(file, fileContent);
                }
                String topic = getTopic(file);
                NetworkSenderProxy.instance().send(topic, fileContent, false);
                UploadLifecycle uploadLifecycle5 = this.uploadLifecycle;
                if (uploadLifecycle5 != null) {
                    uploadLifecycle5.onSend(topic, fileContent);
                }
            } catch (Exception e12) {
                e12.printStackTrace();
                if (z12) {
                    file.delete();
                    DataLoggerUtils.log(TAG, "上传文件失败：", file.getName());
                }
            }
        }
        UploadLifecycle uploadLifecycle6 = this.uploadLifecycle;
        if (uploadLifecycle6 != null) {
            uploadLifecycle6.onEnd();
        }
    }
}
