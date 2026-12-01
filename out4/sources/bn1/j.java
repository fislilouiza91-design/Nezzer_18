package bn1;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import cn1.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.cmd.content.CMDMessageContent;
import com.lazada.msg.ui.component.messageflow.cmd.content.MetaData;
import com.lazada.msg.ui.component.messageflow.cmd.content.action.ReqInfo;
import com.lazada.msg.ui.fragment.MessageListFragment;
import com.taobao.message.kit.network.Cancelable;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.kit.network.IBaseConnectionAdapter;
import com.taobao.message.uicommon.model.MessageVO;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j extends an1.f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final zm1.f b;
    public final f c;
    public final HashMap d = new HashMap();
    public final a e = new a();

    public class a implements h.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // bn1.h.c
        public final void a(ArrayList arrayList) {
            f fVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1192696553")) {
                iSurgeon.surgeon$dispatch("1192696553", new Object[]{this, arrayList});
                return;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                MessageVO<CMDMessageContent<?, ?>> messageVO = (MessageVO) it.next();
                CMDMessageContent cMDMessageContent = (CMDMessageContent) messageVO.content;
                if (cMDMessageContent != null) {
                    MetaData metaData = cMDMessageContent.metaData;
                    j jVar = j.this;
                    if (metaData == null || (fVar = jVar.c) == null || fVar.a(cMDMessageContent.cmdType, cMDMessageContent.cmdLevel, metaData)) {
                        cn1.c cVar = (cn1.c) jVar.d.get(cMDMessageContent.cmdType);
                        if (cVar != null) {
                            cVar.a(messageVO, cMDMessageContent.cmdType, cMDMessageContent.commandData, cMDMessageContent.action, metaData);
                        }
                    }
                }
            }
        }
    }

    public static class b<T> implements an1.b.a<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final WeakReference<cn1.a<T, ?>> a;

        @NonNull
        public final MessageVO<CMDMessageContent<?, ?>> b;

        @NonNull
        public final String c;

        public b(cn1.a<T, ?> aVar, @NonNull MessageVO<CMDMessageContent<?, ?>> messageVO, @NonNull String str) {
            this.a = new WeakReference<>(aVar);
            this.b = messageVO;
            this.c = str;
        }

        @Override // an1.b.a
        public final void a(@NonNull Exception exc, @Nullable oo1.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1219443113")) {
                iSurgeon.surgeon$dispatch("-1219443113", new Object[]{this, exc, bVar});
                return;
            }
            cn1.a<T, ?> aVar = this.a.get();
            if (aVar == null) {
                return;
            }
            aVar.g(this.b, this.c, exc);
        }

        @Override // an1.b.a
        public final void b(@Nullable Object obj, @Nullable oo1.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-885121257")) {
                iSurgeon.surgeon$dispatch("-885121257", new Object[]{this, obj, bVar});
                return;
            }
            cn1.a<T, ?> aVar = this.a.get();
            if (aVar == null) {
                return;
            }
            aVar.h(this.b, this.c, obj);
        }
    }

    public j(zm1.f fVar, MessageListFragment messageListFragment, f fVar2) {
        this.b = fVar;
        this.c = fVar2;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1883672792")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1883672792", new Object[]{this})).booleanValue();
        }
        k kVar = (k) this.d.get(CMDMessageContent.CMD_TYPE_REFRESH_TOP_FLOAT);
        if (kVar == null) {
            return false;
        }
        return kVar.l();
    }

    public final void g(String str, @NonNull cn1.c<?, ?> cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "904137135")) {
            iSurgeon.surgeon$dispatch("904137135", new Object[]{this, str, cVar});
            return;
        }
        if (cVar instanceof cn1.a) {
            ((cn1.a) cVar).i(this);
        }
        this.d.put(str, cVar);
    }

    public final void h(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "45646947")) {
            iSurgeon.surgeon$dispatch("45646947", new Object[]{this, Long.valueOf(j)});
        } else {
            this.b.setCMDStartTime(j);
        }
    }

    public final <T> Cancelable i(@NonNull cn1.a<T, ?> aVar, @NonNull MessageVO<CMDMessageContent<?, ?>> messageVO, @NonNull String str, @Nullable Class<T> cls, @NonNull ReqInfo reqInfo, @Nullable Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "6280665")) {
            return (Cancelable) iSurgeon.surgeon$dispatch("6280665", new Object[]{this, aVar, messageVO, str, cls, reqInfo, map});
        }
        String str2 = reqInfo.apiName;
        if (!TextUtils.isEmpty(str2)) {
            String str3 = reqInfo.apiVersion;
            if (TextUtils.isEmpty(str3)) {
                str3 = "1.0";
            }
            IBaseConnectionAdapter connection = ConnectionAdapterManager.instance().getConnection(1);
            if (connection != null) {
                if (cls == null) {
                    cls = (Class<T>) Object.class;
                }
                wo1.a aVar2 = new wo1.a(str2, cls, str3);
                Map<String, Object> map2 = reqInfo.params;
                if (map2 != null && !map2.isEmpty()) {
                    for (Map.Entry<String, Object> entry : map2.entrySet()) {
                        Object value = entry.getValue();
                        if (value != null) {
                            aVar2.addParam(entry.getKey(), value.toString());
                        }
                    }
                }
                if (map != null && !map.isEmpty()) {
                    for (Map.Entry<String, Object> entry2 : map.entrySet()) {
                        Object value2 = entry2.getValue();
                        if (value2 != null) {
                            aVar2.addParam(entry2.getKey(), value2.toString());
                        }
                    }
                }
                return connection.asyncRequest(aVar2, new an1.e(new b(aVar, messageVO, str), this, null, true));
            }
        }
        return null;
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1838594230")) {
            iSurgeon.surgeon$dispatch("-1838594230", new Object[]{this});
        } else {
            this.d.clear();
        }
    }

    @Override // an1.f
    public final void start() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-606669386")) {
            iSurgeon.surgeon$dispatch("-606669386", new Object[]{this});
        } else {
            super.start();
            this.b.registerCMDCallback(this.e);
        }
    }

    @Override // an1.f
    public final void stop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1115151888")) {
            iSurgeon.surgeon$dispatch("-1115151888", new Object[]{this});
        } else {
            super.stop();
            this.b.unregisterCMDCallback(this.e);
        }
    }
}
