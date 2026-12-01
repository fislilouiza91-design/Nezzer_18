package zm1;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.util.m;
import com.taobao.accs.connection.ConnectionServiceManager;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.kit.util.Env;
import com.taobao.message.platform.dataprovider.IRecallCallback;
import com.taobao.message.uicommon.model.Event;
import com.taobao.message.uicommon.model.OperationResultModel;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g implements DialogInterface.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ HashMap a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ MessageDO c;
    public final /* synthetic */ go1.b d;
    public final /* synthetic */ Event e;
    public final /* synthetic */ h f;

    public class a implements IRecallCallback {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: zm1.g$a$a, reason: collision with other inner class name */
        public class RunnableC0153a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public RunnableC0153a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-648522880")) {
                    iSurgeon.surgeon$dispatch("-648522880", new Object[]{this});
                    return;
                }
                FragmentActivity fragmentActivity = g.this.f.a;
                if (fragmentActivity != null) {
                    lm1.c.a(fragmentActivity, 2131888122);
                }
            }
        }

        public a() {
        }

        public final void onFailed() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2055024560")) {
                iSurgeon.surgeon$dispatch("2055024560", new Object[]{this});
            } else {
                new Handler(Looper.getMainLooper()).post(new RunnableC0153a());
            }
        }

        public final void onSuccess() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2016248326")) {
                iSurgeon.surgeon$dispatch("-2016248326", new Object[]{this});
            }
        }
    }

    public class b implements DialogInterface.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ StringBuilder a;

        public b(StringBuilder sb) {
            this.a = sb;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-538656077")) {
                iSurgeon.surgeon$dispatch("-538656077", new Object[]{this, dialogInterface, Integer.valueOf(i)});
            } else {
                m.a(Env.getApplication(), this.a.toString());
            }
        }
    }

    public g(h hVar, HashMap map, ArrayList arrayList, MessageDO messageDO, go1.b bVar, Event event) {
        this.f = hVar;
        this.a = map;
        this.b = arrayList;
        this.c = messageDO;
        this.d = bVar;
        this.e = event;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1493013861")) {
            iSurgeon.surgeon$dispatch("1493013861", new Object[]{this, dialogInterface, Integer.valueOf(i)});
            return;
        }
        Integer numValueOf = Integer.valueOf(i);
        HashMap map = this.a;
        if (map.get(numValueOf) == null || (str = (String) this.b.get(((Integer) map.get(Integer.valueOf(i))).intValue())) == null) {
            return;
        }
        MessageDO messageDO = this.c;
        kp1.a.l(messageDO, str);
        if (str.startsWith("custem_")) {
            OperationResultModel<String, Object> operationResultModel = new OperationResultModel<>();
            operationResultModel.success = true;
            operationResultModel.data = str;
            this.d.onOperationSuccess(operationResultModel);
            return;
        }
        boolean zEquals = str.equals("delete");
        h hVar = this.f;
        if (zEquals) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(messageDO.messageCode);
            hVar.b.removeMessages(arrayList);
            return;
        }
        if (str.equals(BaseMonitor.COUNT_POINT_RESEND)) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(messageDO);
            hVar.b.sendMessage(arrayList2, 1);
            return;
        }
        if (str.equals("translate")) {
            if (messageDO.localData == null) {
                messageDO.localData = new HashMap();
            }
            messageDO.localData.put("item_need_translate", "1");
            hVar.c.onEvent(new Event("event_long_click_translation"));
            return;
        }
        if (str.equals("original")) {
            if (messageDO.localData == null) {
                messageDO.localData = new HashMap();
            }
            messageDO.localData.put("item_need_translate", ConnectionServiceManager.TYPE_NONE);
            hVar.c.onEvent(new Event("event_long_click_translation"));
            return;
        }
        if (str.equals("recall")) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(messageDO.messageCode);
            hVar.b.recallMessages(arrayList3, new a());
            return;
        }
        if ("internal_debug_info".equals(str)) {
            AlertDialog.Builder builder = new AlertDialog.Builder(hVar.a);
            StringBuilder sbA = m0.b.a("Engine: ");
            Event event = this.e;
            sbA.append(String.valueOf(event.arg1).toUpperCase());
            sbA.append("\n\nView: ");
            sbA.append(event.getView());
            sbA.append("\n\nMessage: \n");
            sbA.append(JSON.toJSONString(messageDO, true));
            builder.setMessage(sbA);
            builder.setTitle("Debug Info");
            builder.setPositiveButton("copy", new b(sbA));
            builder.setNegativeButton("got it", (DialogInterface.OnClickListener) null);
            builder.show();
        }
    }
}
