package com.taobao.message.opensdk.aus;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.util.MessageLog;
import hu1.b;
import hu1.c;
import hu1.e;
import hu1.g;
import hu1.h;
import hu1.i;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class AusManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String TAG = "AusManager";

    public static class FileUploadTask implements g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String bizType;
        private String filePath;
        private String fileType;

        public FileUploadTask(@NonNull String str, @NonNull String str2, @NonNull String str3) {
            this.filePath = str;
            this.fileType = str2;
            this.bizType = str3;
        }

        @Override // hu1.g
        @NonNull
        public String getBizType() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2065515748") ? (String) iSurgeon.surgeon$dispatch("2065515748", new Object[]{this}) : this.bizType;
        }

        @Override // hu1.g
        @NonNull
        public String getFilePath() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "296730592") ? (String) iSurgeon.surgeon$dispatch("296730592", new Object[]{this}) : this.filePath;
        }

        @Override // hu1.g
        @NonNull
        public String getFileType() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1233482123") ? (String) iSurgeon.surgeon$dispatch("-1233482123", new Object[]{this}) : this.fileType;
        }

        @Override // hu1.g
        @Nullable
        public Map<String, String> getMetaInfo() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-499593053")) {
                return (Map) iSurgeon.surgeon$dispatch("-499593053", new Object[]{this});
            }
            return null;
        }
    }

    public static AusBindImageViewBuilder createImageBindBuilder() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-733870488") ? (AusBindImageViewBuilder) iSurgeon.surgeon$dispatch("-733870488", new Object[0]) : new AusBindImageViewBuilder();
    }

    public static void uploadFile(@NonNull String str, @NonNull String str2, @NonNull final GetResultListener<String, Object> getResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-845531341")) {
            iSurgeon.surgeon$dispatch("-845531341", new Object[]{str, str2, getResultListener});
        } else {
            final e eVarA = i.a();
            eVarA.d(new FileUploadTask(str, str2, ConfigManager.getInstance().getEnvParamsProvider().getAusBizType()), new b() { // from class: com.taobao.message.opensdk.aus.AusManager.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // hu1.b
                public void onCancel(g gVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1222969284")) {
                        iSurgeon2.surgeon$dispatch("1222969284", new Object[]{this, gVar});
                    } else {
                        getResultListener.onError("onCancel", "onCancel", (Object) null);
                    }
                }

                @Override // hu1.b
                public void onFailure(g gVar, h hVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "175862326")) {
                        iSurgeon2.surgeon$dispatch("175862326", new Object[]{this, gVar, hVar});
                    } else {
                        getResultListener.onError(hVar.a, hVar.c, (Object) null);
                    }
                }

                @Override // hu1.b
                public void onPause(g gVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1178961508")) {
                        iSurgeon2.surgeon$dispatch("-1178961508", new Object[]{this, gVar});
                    } else {
                        eVarA.c(gVar);
                    }
                }

                @Override // hu1.b
                public void onProgress(g gVar, int i) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-305147604")) {
                        iSurgeon2.surgeon$dispatch("-305147604", new Object[]{this, gVar, Integer.valueOf(i)});
                    }
                }

                @Override // hu1.b
                public void onResume(g gVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1947548873")) {
                        iSurgeon2.surgeon$dispatch("-1947548873", new Object[]{this, gVar});
                    }
                }

                @Override // hu1.b
                public void onStart(g gVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1768875784")) {
                        iSurgeon2.surgeon$dispatch("1768875784", new Object[]{this, gVar});
                    }
                }

                @Override // hu1.b
                public void onSuccess(g gVar, c cVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "737195157")) {
                        iSurgeon2.surgeon$dispatch("737195157", new Object[]{this, gVar, cVar});
                        return;
                    }
                    try {
                        getResultListener.onSuccess(Uri.parse(cVar.a()).getLastPathSegment(), (Object) null);
                    } catch (Exception e) {
                        MessageLog.e(AusManager.TAG, e, new Object[0]);
                        getResultListener.onError(e.toString(), e.toString(), (Object) null);
                    }
                }

                @Override // hu1.b
                public void onWait(g gVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-200213761")) {
                        iSurgeon2.surgeon$dispatch("-200213761", new Object[]{this, gVar});
                    }
                }
            }, null);
        }
    }
}
