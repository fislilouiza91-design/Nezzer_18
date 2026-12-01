package an1;

import android.content.DialogInterface;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.view.im.ImConversationDetailActivity;
import com.aliexpress.service.nav.Nav;
import com.lazada.msg.ui.component.messageflow.cmd.content.action.ReqInfo;
import com.lazada.msg.ui.mtop.pojo.Action;
import com.lazada.msg.ui.util.ActionType;
import java.util.Map;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nDialogActionClickListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DialogActionClickListener.kt\ncom/lazada/msg/ui/component/messageflow/action/DialogActionClickListener\n+ 2 Action.kt\ncom/lazada/msg/ui/component/messageflow/action/ActionKt\n*L\n1#1,26:1\n25#2,36:27\n*S KotlinDebug\n*F\n+ 1 DialogActionClickListener.kt\ncom/lazada/msg/ui/component/messageflow/action/DialogActionClickListener\n*L\n20#1:27,36\n*E\n"})
public final class c implements DialogInterface.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ImConversationDetailActivity a;

    @NotNull
    public final Action b;

    @NotNull
    public final b c;

    @Nullable
    public final Map<String, Object> d;

    @Nullable
    public final oo1.b e;

    @JvmOverloads
    public c(@NotNull ImConversationDetailActivity imConversationDetailActivity, @NotNull Action action, @NotNull b bVar, @Nullable Map map, @Nullable oo1.b bVar2) {
        i.f(action, "mAction");
        i.f(bVar, "mActionPresenter");
        this.a = imConversationDetailActivity;
        this.b = action;
        this.c = bVar;
        this.d = map;
        this.e = bVar2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(@Nullable DialogInterface dialogInterface, int i) {
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "262395407")) {
            iSurgeon.surgeon$dispatch("262395407", new Object[]{this, dialogInterface, Integer.valueOf(i)});
            return;
        }
        Action action = this.b;
        String str = action.actionType;
        String str2 = action.actionUrl;
        if (str == null || str.length() == 0) {
            if (dialogInterface != null) {
                dialogInterface.dismiss();
                return;
            }
            return;
        }
        boolean zEquals = ActionType.MTOP_JUMP.equals(str);
        boolean zEquals2 = "CLOSE_PAGE".equals(str2);
        if ("mtop".equals(str) || zEquals) {
            ReqInfo reqInfo = action.reqInfo;
            if (reqInfo != null) {
                this.c.a(reqInfo, this.d, this.e, (zEquals2 || dialogInterface == null) ? null : new d(dialogInterface));
                z = false;
            } else if (dialogInterface != null) {
                dialogInterface.dismiss();
            }
        } else {
            z = false;
        }
        if (zEquals || ActionType.JUMP.equals(str)) {
            if (!zEquals2) {
                Nav.d(this.a).z(str2);
            } else {
                if (z || dialogInterface == null) {
                    return;
                }
                dialogInterface.dismiss();
            }
        }
    }
}
