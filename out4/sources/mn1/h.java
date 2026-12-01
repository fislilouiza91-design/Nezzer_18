package mn1;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import aq0.a0;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.ahe.AHEMsgCardConfig;
import com.lazada.msg.ui.component.messageflow.message.ahe.MsgCardTemplateData;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.FileUtil;
import com.taobao.message.kit.util.MessageLog;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static AHEMsgCardConfig d(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-231449315")) {
            return (AHEMsgCardConfig) iSurgeon.surgeon$dispatch("-231449315", new Object[]{str});
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return (AHEMsgCardConfig) JSON.parseObject(str, AHEMsgCardConfig.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final AHEMsgCardConfig a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-456893530")) {
            return (AHEMsgCardConfig) iSurgeon.surgeon$dispatch("-456893530", new Object[]{this});
        }
        String strB = b();
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        MessageLog.i("AHEMsgCardTemplateStorageHelper", "restoreTemplateDataFromFile, filePath=" + strB);
        return d(FileUtil.readTextFile(strB));
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1445340707")) {
            return (String) iSurgeon.surgeon$dispatch("1445340707", new Object[]{this});
        }
        Application application = Env.getApplication();
        if (application == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(application.getFilesDir().getAbsolutePath());
        return a0.b(sb, File.separator, "msg_card_ahe_temp_data");
    }

    @Nullable
    public final Map<String, MsgCardTemplateData> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1188592795")) {
            return (Map) iSurgeon.surgeon$dispatch("1188592795", new Object[]{this});
        }
        AHEMsgCardConfig aHEMsgCardConfigA = a();
        if (aHEMsgCardConfigA != null) {
            return aHEMsgCardConfigA.list;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0062  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a6 A[EXC_TOP_SPLITTER, PHI: r5
      0x00a6: PHI (r5v8 java.io.FileWriter) = (r5v7 java.io.FileWriter), (r5v9 java.io.FileWriter) binds: [B:36:0x00a4, B:41:0x00ba] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    public final boolean e(String str) throws Throwable {
        FileWriter fileWriter;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "159625420")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("159625420", new Object[]{this, str})).booleanValue();
        }
        String strB = b();
        if (!TextUtils.isEmpty(strB)) {
            MessageLog.i("AHEMsgCardTemplateStorageHelper", "saveTemplateDataToFile, filePath=" + strB);
            File file = new File(strB);
            if (file.exists()) {
                FileWriter fileWriter2 = null;
                MessageLog.i("AHEMsgCardTemplateStorageHelper", "file exist=" + file.exists());
                fileWriter = new FileWriter(file, false);
                fileWriter.write(str);
                fileWriter.flush();
                fileWriter.close();
                return true;
            }
            try {
                if (file.createNewFile()) {
                    FileWriter fileWriter3 = null;
                    try {
                        try {
                            MessageLog.i("AHEMsgCardTemplateStorageHelper", "file exist=" + file.exists());
                            fileWriter = new FileWriter(file, false);
                            try {
                                fileWriter.write(str);
                                fileWriter.flush();
                                try {
                                    fileWriter.close();
                                } catch (IOException unused) {
                                    MessageLog.e("AHEMsgCardTemplateStorageHelper", "saveTemplateDataToFile, oos close failed!");
                                }
                                return true;
                            } catch (FileNotFoundException e) {
                                e = e;
                                fileWriter3 = fileWriter;
                                MessageLog.e("AHEMsgCardTemplateStorageHelper", new Object[]{"saveTemplateDataToFile", e});
                                if (fileWriter3 != null) {
                                    try {
                                        fileWriter3.close();
                                    } catch (IOException unused2) {
                                        MessageLog.e("AHEMsgCardTemplateStorageHelper", "saveTemplateDataToFile, oos close failed!");
                                    }
                                }
                                return false;
                            } catch (IOException e2) {
                                e = e2;
                                fileWriter3 = fileWriter;
                                MessageLog.e("AHEMsgCardTemplateStorageHelper", new Object[]{"saveTemplateDataToFile， ObjectOutputStream cause IOException", e});
                                if (fileWriter3 != null) {
                                    fileWriter3.close();
                                }
                                return false;
                            } catch (Throwable th) {
                                th = th;
                                fileWriter3 = fileWriter;
                                if (fileWriter3 != null) {
                                    try {
                                        fileWriter3.close();
                                    } catch (IOException unused3) {
                                        MessageLog.e("AHEMsgCardTemplateStorageHelper", "saveTemplateDataToFile, oos close failed!");
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (FileNotFoundException e3) {
                        e = e3;
                    } catch (IOException e4) {
                        e = e4;
                    }
                }
            } catch (IOException e5) {
                MessageLog.e("AHEMsgCardTemplateStorageHelper", new Object[]{"createNewFile", e5});
            }
        }
        return false;
    }
}
