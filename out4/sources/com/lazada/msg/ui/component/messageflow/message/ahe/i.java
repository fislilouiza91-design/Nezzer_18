package com.lazada.msg.ui.component.messageflow.message.ahe;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i extends Handler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final WeakReference<x0> a;
    public final androidx.collection.c b;

    public i(x0 x0Var) {
        super(Looper.getMainLooper());
        this.b = new androidx.collection.c();
        this.a = new WeakReference<>(x0Var);
    }

    public final void a(@NonNull AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "642589180")) {
            iSurgeon.surgeon$dispatch("642589180", new Object[]{this, aHETemplateItem});
            return;
        }
        this.b.add(aHETemplateItem);
        removeMessages(0);
        sendEmptyMessageDelayed(0, 100L);
    }

    @Override // android.os.Handler
    public final void handleMessage(@NonNull Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-222633226")) {
            iSurgeon.surgeon$dispatch("-222633226", new Object[]{this, message});
            return;
        }
        if (message.what == 0) {
            x0 x0Var = this.a.get();
            androidx.collection.c cVar = this.b;
            if (cVar.isEmpty() || x0Var == null) {
                return;
            }
            if (Env.isDebug()) {
                StringBuilder sb = new StringBuilder(com.alibaba.fastjson.serializer.b.c(cVar.c, "]:\n", new StringBuilder("start download size[")));
                androidx.collection.g.a it = cVar.iterator();
                while (true) {
                    androidx.collection.g.a aVar = it;
                    if (!aVar.hasNext()) {
                        break;
                    }
                    AHETemplateItem aHETemplateItem = (AHETemplateItem) aVar.next();
                    sb.append(aHETemplateItem.name);
                    sb.append(AVFSCacheConstants.COMMA_SEP);
                    sb.append(aHETemplateItem.version);
                    sb.append(AVFSCacheConstants.COMMA_SEP);
                    sb.append(aHETemplateItem.templateUrl);
                    sb.append("\n");
                }
                sb.append("end download");
                MessageLog.d("DownloadHandler", sb.toString());
            }
            x0Var.e(new ArrayList((Collection) cVar));
            cVar.clear();
        }
    }
}
