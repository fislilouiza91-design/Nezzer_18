package cn1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.cmd.content.CMDMessageContent;
import com.lazada.msg.ui.component.messageflow.cmd.content.MetaData;
import com.lazada.msg.ui.component.messageflow.cmd.content.action.ReqInfo;
import com.taobao.message.kit.network.Cancelable;
import com.taobao.message.uicommon.model.MessageVO;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class a<T, R> extends c<R, ReqInfo> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public bn1.j a = null;
    public Cancelable b;

    public final void c(@NonNull ReqInfo reqInfo, @Nullable Map<String, Object> map) {
        bn1.j jVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1307752294")) {
            iSurgeon.surgeon$dispatch("-1307752294", new Object[]{this, reqInfo, map});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-90044824")) {
            iSurgeon2.surgeon$dispatch("-90044824", new Object[]{this, reqInfo, map, null});
        } else {
            if (reqInfo == null || (jVar = this.a) == null) {
                return;
            }
            jVar.b(reqInfo, map);
        }
    }

    @Nullable
    public Map<String, Object> d(@NonNull MessageVO<CMDMessageContent<?, ?>> messageVO, @NonNull ReqInfo reqInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-153555623")) {
            return (Map) iSurgeon.surgeon$dispatch("-153555623", new Object[]{this, messageVO, reqInfo});
        }
        return null;
    }

    @NonNull
    public abstract Class<T> e();

    @Override // cn1.c
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void b(@NonNull MessageVO<CMDMessageContent<?, ?>> messageVO, @NonNull String str, @Nullable R r, @Nullable ReqInfo reqInfo, @Nullable MetaData metaData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1442143763")) {
            iSurgeon.surgeon$dispatch("-1442143763", new Object[]{this, messageVO, str, r, reqInfo, metaData});
            return;
        }
        if (reqInfo == null) {
            g(messageVO, str, new NullPointerException("action is null"));
            return;
        }
        if (this.a == null) {
            g(messageVO, str, new NullPointerException("apiPresenter is null"));
            return;
        }
        Cancelable cancelable = this.b;
        if (cancelable != null && !cancelable.isCanceled()) {
            this.b.cancel();
        }
        this.b = this.a.i(this, messageVO, str, e(), reqInfo, d(messageVO, reqInfo));
    }

    public abstract void g(@NonNull MessageVO messageVO, @NonNull String str, @NonNull Exception exc);

    public abstract void h(@NonNull MessageVO<CMDMessageContent<?, ?>> messageVO, @NonNull String str, @Nullable T t);

    public final void i(@Nullable bn1.j jVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1458717873")) {
            iSurgeon.surgeon$dispatch("-1458717873", new Object[]{this, jVar});
        } else {
            this.a = jVar;
        }
    }
}
