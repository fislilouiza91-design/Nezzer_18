package oo1;

import an1.d;
import an1.f;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.g0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.lazada.msg.ui.component.quickreplypanel.QuickReplyPanel;
import com.lazada.msg.ui.component.quickreplypanel.beans.QuickReplyInfo;
import com.lazada.msg.ui.data.model.ActionResult;
import com.lazada.msg.ui.data.model.ActionResultMsg;
import com.lazada.msg.ui.data.model.req.ButtonsReq;
import com.lazada.msg.ui.data.repository.IMCloudRepository;
import com.taobao.message.kit.util.I18NUtil;
import com.taobao.message.sync.MessageSyncFacade;
import com.taobao.message.uicommon.model.DialogInfo;
import com.taobao.message.uicommon.model.PageHandler;
import com.taobao.message.uicommon.model.PageInfo;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends f implements no1.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public QuickReplyPanel b;
    public final Context c;
    public final IMCloudRepository d = IMCloudRepository.b();

    /* JADX INFO: renamed from: oo1.a$a, reason: collision with other inner class name */
    public class C0107a extends nm1.a<List<QuickReplyInfo>> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public C0107a() {
        }

        @Override // nm1.a, nm1.e
        public final void onError(@Nullable String str, @Nullable String str2, @Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "873431871")) {
                iSurgeon.surgeon$dispatch("873431871", new Object[]{this, str, str2, obj});
            } else {
                super.onError(str, str2, obj);
            }
        }

        @Override // nm1.a, nm1.e
        public final void onSuccess(@Nullable Object obj) {
            List<QuickReplyInfo> list = (List) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1883245861")) {
                iSurgeon.surgeon$dispatch("1883245861", new Object[]{this, list});
                return;
            }
            super.onSuccess(list);
            a aVar = a.this;
            if (list == null || list.isEmpty()) {
                aVar.b.refreshListView(null);
            } else {
                aVar.b.refreshListView(list);
            }
        }
    }

    public static class b implements an1.b.a<ActionResult> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final d a;

        @NonNull
        public final WeakReference<Context> b;

        public b(d dVar, Context context) {
            this.a = dVar;
            this.b = new WeakReference<>(context);
        }

        @Override // an1.b.a
        public final void a(@NonNull Exception exc, @Nullable oo1.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1317422330")) {
                iSurgeon.surgeon$dispatch("1317422330", new Object[]{this, exc, bVar});
                return;
            }
            d dVar = this.a;
            if (dVar != null) {
                dVar.a(exc, bVar);
            }
        }

        @Override // an1.b.a
        public final void b(@Nullable Object obj, @Nullable oo1.b bVar) {
            ActionResultMsg actionResultMsg;
            ActionResult actionResult = (ActionResult) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1403411304")) {
                iSurgeon.surgeon$dispatch("1403411304", new Object[]{this, actionResult, bVar});
                return;
            }
            String str = g0.b(bVar) ? bVar.a : null;
            if (!TextUtils.isEmpty(str)) {
                MessageSyncFacade.getInstance().syncByIdentifier(str, 0);
            }
            if (actionResult == null || (actionResultMsg = actionResult.result) == null || TextUtils.isEmpty(actionResultMsg.toastMsg)) {
                String str2 = actionResult != null ? actionResult.successMessage : null;
                Context context = this.b.get();
                if (context == null) {
                    return;
                }
                if (TextUtils.isEmpty(str2)) {
                    Toast.makeText(context, context.getString(2131888040), 1).show();
                    return;
                }
                Toast.makeText(context, str2, 1).show();
            }
            d dVar = this.a;
            if (dVar != null) {
                dVar.b(actionResult, bVar);
            }
        }
    }

    public a(Context context) {
        this.c = context;
    }

    @Override // an1.f
    public final void c(@NonNull String str, @Nullable String str2, @Nullable Map map, @Nullable oo1.b bVar, @Nullable an1.b.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-694564738")) {
            iSurgeon.surgeon$dispatch("-694564738", new Object[]{this, str, str2, map, bVar, aVar});
        } else {
            super.c(str, str2, map, bVar, new b((d) aVar, this.c));
        }
    }

    public final void f(String str, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "665872734")) {
            iSurgeon.surgeon$dispatch("665872734", new Object[]{this, str, map});
            return;
        }
        map.put("targetAccountId", str);
        map.put(CommonConstant.ReqAccessTokenParam.LANGUAGE_LABEL, I18NUtil.getCurrentLanguage().getCode());
        if (km1.a.b().h()) {
            map.put("loginAccountType", 2);
        } else {
            map.put("loginAccountType", 1);
        }
        if (km1.a.b().h()) {
            map.put("targetAccountType", 1);
        } else {
            map.put("targetAccountType", 2);
        }
    }

    public final void g(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-675277286")) {
            iSurgeon.surgeon$dispatch("-675277286", new Object[]{this, str, str2});
        } else {
            this.d.a(new ButtonsReq(str2, str)).a(new C0107a());
        }
    }

    public final void h(String str, PageHandler pageHandler, QuickReplyInfo quickReplyInfo, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1488442284")) {
            iSurgeon.surgeon$dispatch("-1488442284", new Object[]{this, str, pageHandler, quickReplyInfo, str2});
            return;
        }
        if (quickReplyInfo != null) {
            String actionType = quickReplyInfo.getActionType();
            if (QuickReplyInfo.ACTION_TYPE_HREF.equalsIgnoreCase(actionType)) {
                if (pageHandler != null && !TextUtils.isEmpty(quickReplyInfo.getHref())) {
                    pageHandler.open(new PageInfo(quickReplyInfo.getHref(), (Bundle) null), (String) null);
                }
            } else {
                if (!QuickReplyInfo.ACTION_TYPE_DIALOG.equalsIgnoreCase(actionType)) {
                    String actionCode = quickReplyInfo.getActionCode();
                    HashMap map = new HashMap();
                    map.put("actionCode", actionCode);
                    f(str2, map);
                    d(map, new oo1.b(str, pageHandler, quickReplyInfo));
                    return;
                }
                JSONObject ext = quickReplyInfo.getExt();
                if (ext != null) {
                    DialogInfo dialogInfo = (DialogInfo) JSON.parseObject(ext.toString(), DialogInfo.class);
                    if (pageHandler != null && dialogInfo != null) {
                        HashMap map2 = new HashMap();
                        f(str2, map2);
                        pageHandler.showDialog(dialogInfo, this, map2, new oo1.b(str, pageHandler, quickReplyInfo), (String) null);
                    }
                }
            }
        }
    }

    public final void i(QuickReplyPanel quickReplyPanel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "731391289")) {
            iSurgeon.surgeon$dispatch("731391289", new Object[]{this, quickReplyPanel});
        } else {
            this.b = quickReplyPanel;
        }
    }
}
