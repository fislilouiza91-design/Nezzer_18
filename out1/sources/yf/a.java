package yf;

import android.content.Intent;
import android.text.TextUtils;
import com.alibaba.aliexpresshd.data.model.AgooPushMessage;
import com.alibaba.aliexpresshd.data.model.AgooPushMessageBody;
import com.alibaba.aliexpresshd.data.model.AgooPushMessageBodyExts;
import com.alibaba.aliexpresshd.notification.PushMessageExt;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.api.pojo.PushMessage;
import eu0.i;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f17318a = new a();

    @Nullable
    public final AgooPushMessage a(@NotNull Intent intent, @NotNull PushMessageExt pushMessageExt) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1526009536")) {
            return (AgooPushMessage) iSurgeon.surgeon$dispatch("1526009536", new Object[]{this, intent, pushMessageExt});
        }
        try {
            String stringExtra = intent.getStringExtra("id");
            if (stringExtra == null) {
                stringExtra = CodeInputView.EMPTY_TEXT;
            }
            AgooPushMessage agooPushMessageB = b(stringExtra, pushMessageExt);
            String stringExtra2 = intent.getStringExtra("notifyContentTargetUrl");
            agooPushMessageB.setNotifyContentTargetUrl(stringExtra2);
            if (TextUtils.isEmpty(stringExtra2)) {
                agooPushMessageB.setNotifyContentTargetUrl(((PushMessage) pushMessageExt).url);
            }
            agooPushMessageB.setCommand(intent.getStringExtra("command"));
            agooPushMessageB.setMessageSource(intent.getStringExtra("message_source"));
            return agooPushMessageB;
        } catch (Exception e10) {
            i.a("DataTransform_parseAgooMessage", e10);
            return new AgooPushMessage();
        }
    }

    public final AgooPushMessage b(String str, PushMessageExt pushMessageExt) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1772584743")) {
            return (AgooPushMessage) iSurgeon.surgeon$dispatch("1772584743", new Object[]{this, str, pushMessageExt});
        }
        AgooPushMessage agooPushMessage = new AgooPushMessage();
        agooPushMessage.setMessageId(str);
        agooPushMessage.setMessageType(((PushMessage) pushMessageExt).msgType);
        AgooPushMessageBody agooPushMessageBody = new AgooPushMessageBody();
        agooPushMessageBody.setTitle(((PushMessage) pushMessageExt).subject);
        agooPushMessageBody.setText(((PushMessage) pushMessageExt).detail);
        agooPushMessageBody.setImg(((PushMessage) pushMessageExt).img);
        Map<String, String> map = pushMessageExt.exts;
        if (!(map instanceof Map)) {
            map = null;
        }
        agooPushMessageBody.setExts(new AgooPushMessageBodyExts(map));
        agooPushMessage.setBody(agooPushMessageBody);
        return agooPushMessage;
    }
}
