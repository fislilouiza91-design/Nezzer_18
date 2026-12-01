package mn1;

import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.ahe.MsgCardTemplateData;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k extends i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final x0 b;

    @Nullable
    public final Collection<MsgCardTemplateData> c;

    public static class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NonNull
        public final x0 a;

        @NonNull
        public final ArrayList b;

        public a(@NonNull x0 x0Var, @NonNull ArrayList arrayList) {
            this.a = x0Var;
            this.b = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-462337873")) {
                iSurgeon.surgeon$dispatch("-462337873", new Object[]{this});
            } else {
                this.a.e(this.b);
            }
        }
    }

    public k(@NonNull Handler handler, @NonNull x0 x0Var, @NonNull HashMap map) {
        super(handler);
        this.b = x0Var;
        this.c = map.values();
    }

    public final void execute() {
        x0 x0Var;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1916720838")) {
            iSurgeon.surgeon$dispatch("1916720838", new Object[]{this});
            return;
        }
        Collection<MsgCardTemplateData> collection = this.c;
        if (collection == null || collection.isEmpty()) {
            MessageLog.d("DownloadTemplateTask", "handle preDownload templates empty, return");
            return;
        }
        List<AHETemplateItem> listF = com.lazada.msg.ui.component.messageflow.message.ahe.b.f(collection);
        if (listF.isEmpty()) {
            return;
        }
        ArrayList<AHETemplateItem> arrayList = new ArrayList(listF.size());
        Iterator<AHETemplateItem> it = listF.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            x0Var = this.b;
            if (!zHasNext) {
                break;
            }
            AHETemplateItem next = it.next();
            AHETemplateItem aHETemplateItemF = x0Var.f(next);
            if (aHETemplateItemF == null) {
                arrayList.add(next);
            } else if (aHETemplateItemF.version < next.version) {
                arrayList.add(next);
            }
        }
        if (Env.isDebug()) {
            StringBuilder sb = new StringBuilder("templates needPreDownloadList size[");
            sb.append(arrayList.size());
            sb.append("]:\n");
            for (AHETemplateItem aHETemplateItem : arrayList) {
                sb.append(aHETemplateItem.name);
                sb.append(" ");
                sb.append(aHETemplateItem.version);
                sb.append(" ");
                sb.append(aHETemplateItem.templateUrl);
                sb.append("\n");
            }
            sb.append("templates needPreDownloadList end");
            MessageLog.d("DownloadTemplateTask", sb.toString());
        }
        if (arrayList.isEmpty()) {
            return;
        }
        a(new a(x0Var, arrayList));
    }
}
