package jr1;

import com.alibaba.emas.publish.EmasPublishRequest;
import com.alibaba.emas.publish.EmasPublishService;
import com.alibaba.emas.publish.channel.mtop.PublishMtopResponse;
import com.alibaba.emas.publish.channel.mtop.PublishMtopUpdateInfo;
import com.alibaba.fastjson.JSON;
import dr1.h;
import dr1.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import or1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public b a;
    public ArrayList b;
    public i.b c;
    public ir1.a d;

    public final void a(i iVar) {
        synchronized (this.b) {
            this.b.add(iVar);
        }
    }

    public final void b(boolean z) throws Exception {
        EmasPublishRequest emasPublishRequest = new EmasPublishRequest();
        emasPublishRequest.bizName = "main";
        emasPublishRequest.currentVersion = c.b();
        HashMap map = new HashMap();
        map.put("cpuArch", String.valueOf(or1.a.a()));
        emasPublishRequest.args = map;
        PublishMtopResponse publishMtopResponseSendActiveMtop = EmasPublishService.getInstance().sendActiveMtop(emasPublishRequest);
        if (publishMtopResponseSendActiveMtop == null || !publishMtopResponseSendActiveMtop.hasUpdate || publishMtopResponseSendActiveMtop.updateInfo == null) {
            i.b bVar = this.c;
            if (bVar != null) {
                i.this.e.b("invoke mtop no update!");
                return;
            }
            return;
        }
        for (PublishMtopUpdateInfo publishMtopUpdateInfo : publishMtopResponseSendActiveMtop.updateInfo) {
            this.d.b("dispatch mtop response:" + JSON.toJSONString(publishMtopUpdateInfo));
            if (this.c != null) {
                JSON.toJSONString(publishMtopUpdateInfo);
            }
            String str = h.a;
            String jSONString = JSON.toJSONString(publishMtopUpdateInfo);
            String[] strArr = new String[0];
            Iterator it = new ArrayList(this.b).iterator();
            while (it.hasNext()) {
                ((fr1.a) it.next()).a("EmasPublish", null, z, jSONString, strArr);
            }
        }
    }
}
