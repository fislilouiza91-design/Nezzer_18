package wo1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set<String> f72271a = Collections.unmodifiableSet(new HashSet(Arrays.asList("mtop.ae.taobao.wireless.lz.buyer.sync", "mtop.ae.messagebox.app.buyer.inboxview.querytreeinfo", "mtop.ae.messagebox.app.buyer.inboxview.initnode", "mtop.ae.messagebox.app.buyer.inboxview.querynodelist", "mtop.ae.im.use.app.buyer.mtopimsessionviewservice.opensession", "mtop.ae.im.app.buyer.messagebox.querysessionlist", "mtop.ae.im.buyer.messagebox.queryallmessagelistbysessionid", "mtop.ae.im.buyer.messagebox.querymessagelistbysessionid", "mtop.ae.im.receiver.app.buyer.immessage.sendimmessage", "mtop.ae.im.receiver.app.buyer.immessage.batchsendimmessage", "mtop.ae.im.receiver.app.buyer.usermessage.putrangereadoffset", "mtop.ae.im.receiver.buyer.msg.recall", "mtop.global.message.box.mark.read", "mtop.ae.imba.app.buyer.messagebox.querysessionlist", "mtop.ae.imba.receiver.app.buyer.usermessage.putrangereadoffset", "mtop.ae.imba.app.buyer.messagebox.querymessagelistbysessionid", "mtop.ae.imba.receiver.app.buyer.usermessage.readmessage", "mtop.ae.imba.use.app.buyer.pubaccount.querypublicaccountschema", "mtop.ae.im.biz.session.enter", "mtop.ae.im.biz.session.leave", "mtop.im.ae.receiver.buyer.sessionview.unpush", "mtop.global.im.app.buyer.action", "mtop.global.im.app.buyer.button.get", "mtop.global.im.app.buyer.button.menu", "mtop.global.im.buyer.top.bar.get", "mtop.global.im.app.buyer.campaignconfig.get")));

    public static boolean a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1817081307")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1817081307", new Object[]{str})).booleanValue();
        }
        return str != null && f72271a.contains(str.toLowerCase(Locale.US));
    }
}
