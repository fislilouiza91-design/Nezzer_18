package com.alibaba.global.payment.cards;

import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.util.u;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import hk.n;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class BindCardResultActionViewModel extends n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public static final b f10981m = new b();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public static final a f10982n = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final IDMComponent f10983f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final String f10984g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final String f10985h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final String f10986i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final Map<String, String> f10987j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final String f10988k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public final ToastDTO f10989l;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR(\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\b¨\u0006!"}, d2 = {"Lcom/alibaba/global/payment/cards/BindCardResultActionViewModel$Data;", "Ljava/io/Serializable;", "()V", "actionCode", CodeInputView.EMPTY_TEXT, "getActionCode", "()Ljava/lang/String;", "setActionCode", "(Ljava/lang/String;)V", AHESnapshotModel.KEY_ERROR_MSG, "getErrorMsg", "setErrorMsg", "redirectParams", CodeInputView.EMPTY_TEXT, "getRedirectParams", "()Ljava/util/Map;", "setRedirectParams", "(Ljava/util/Map;)V", "redirectType", "getRedirectType", "setRedirectType", "redirectUrl", "getRedirectUrl", "setRedirectUrl", "toastDTO", "Lcom/alibaba/global/payment/cards/BindCardResultActionViewModel$ToastDTO;", "getToastDTO", "()Lcom/alibaba/global/payment/cards/BindCardResultActionViewModel$ToastDTO;", "setToastDTO", "(Lcom/alibaba/global/payment/cards/BindCardResultActionViewModel$ToastDTO;)V", "transactionId", "getTransactionId", "setTransactionId", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Data implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private String actionCode;

        @Nullable
        private String errorMsg;

        @Nullable
        private Map<String, String> redirectParams;

        @Nullable
        private String redirectType;

        @Nullable
        private String redirectUrl;

        @Nullable
        private ToastDTO toastDTO;

        @Nullable
        private String transactionId;

        @Nullable
        public final String getActionCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2128822870") ? (String) iSurgeon.surgeon$dispatch("-2128822870", new Object[]{this}) : this.actionCode;
        }

        @Nullable
        public final String getErrorMsg() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "116545728") ? (String) iSurgeon.surgeon$dispatch("116545728", new Object[]{this}) : this.errorMsg;
        }

        @Nullable
        public final Map<String, String> getRedirectParams() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "863286796") ? (Map) iSurgeon.surgeon$dispatch("863286796", new Object[]{this}) : this.redirectParams;
        }

        @Nullable
        public final String getRedirectType() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "200492829") ? (String) iSurgeon.surgeon$dispatch("200492829", new Object[]{this}) : this.redirectType;
        }

        @Nullable
        public final String getRedirectUrl() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1177419870") ? (String) iSurgeon.surgeon$dispatch("-1177419870", new Object[]{this}) : this.redirectUrl;
        }

        @Nullable
        public final ToastDTO getToastDTO() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1422348006") ? (ToastDTO) iSurgeon.surgeon$dispatch("-1422348006", new Object[]{this}) : this.toastDTO;
        }

        @Nullable
        public final String getTransactionId() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1851257784") ? (String) iSurgeon.surgeon$dispatch("-1851257784", new Object[]{this}) : this.transactionId;
        }

        public final void setActionCode(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "616084340")) {
                iSurgeon.surgeon$dispatch("616084340", new Object[]{this, str});
            } else {
                this.actionCode = str;
            }
        }

        public final void setErrorMsg(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-564377570")) {
                iSurgeon.surgeon$dispatch("-564377570", new Object[]{this, str});
            } else {
                this.errorMsg = str;
            }
        }

        public final void setRedirectParams(@Nullable Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "84717466")) {
                iSurgeon.surgeon$dispatch("84717466", new Object[]{this, map});
            } else {
                this.redirectParams = map;
            }
        }

        public final void setRedirectType(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1976775839")) {
                iSurgeon.surgeon$dispatch("-1976775839", new Object[]{this, str});
            } else {
                this.redirectType = str;
            }
        }

        public final void setRedirectUrl(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-145261548")) {
                iSurgeon.surgeon$dispatch("-145261548", new Object[]{this, str});
            } else {
                this.redirectUrl = str;
            }
        }

        public final void setToastDTO(@Nullable ToastDTO toastDTO) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-462237292")) {
                iSurgeon.surgeon$dispatch("-462237292", new Object[]{this, toastDTO});
            } else {
                this.toastDTO = toastDTO;
            }
        }

        public final void setTransactionId(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "871887150")) {
                iSurgeon.surgeon$dispatch("871887150", new Object[]{this, str});
            } else {
                this.transactionId = str;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/alibaba/global/payment/cards/BindCardResultActionViewModel$ToastDTO;", "Ljava/io/Serializable;", "()V", "confirmBtnText", CodeInputView.EMPTY_TEXT, "getConfirmBtnText", "()Ljava/lang/String;", "setConfirmBtnText", "(Ljava/lang/String;)V", "text", "getText", "setText", "title", "getTitle", "setTitle", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class ToastDTO implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private String confirmBtnText;

        @Nullable
        private String text;

        @Nullable
        private String title;

        @Nullable
        public final String getConfirmBtnText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1052336994") ? (String) iSurgeon.surgeon$dispatch("1052336994", new Object[]{this}) : this.confirmBtnText;
        }

        @Nullable
        public final String getText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1867052358") ? (String) iSurgeon.surgeon$dispatch("1867052358", new Object[]{this}) : this.text;
        }

        @Nullable
        public final String getTitle() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1929149205") ? (String) iSurgeon.surgeon$dispatch("1929149205", new Object[]{this}) : this.title;
        }

        public final void setConfirmBtnText(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-854398276")) {
                iSurgeon.surgeon$dispatch("-854398276", new Object[]{this, str});
            } else {
                this.confirmBtnText = str;
            }
        }

        public final void setText(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1751291480")) {
                iSurgeon.surgeon$dispatch("1751291480", new Object[]{this, str});
            } else {
                this.text = str;
            }
        }

        public final void setTitle(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2129516543")) {
                iSurgeon.surgeon$dispatch("-2129516543", new Object[]{this, str});
            } else {
                this.title = str;
            }
        }
    }

    public static final class a implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        public final hk.a b(IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2120232963")) {
                return (BindCardResultActionViewModel) iSurgeon.surgeon$dispatch("2120232963", new Object[]{this, iDMComponent});
            }
            i.f(iDMComponent, "component");
            if (i.a(u.a(iDMComponent), "bind_result_action")) {
                return new BindCardResultActionViewModel(iDMComponent);
            }
            return null;
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final UltronParser.b a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-427511024") ? (UltronParser.b) iSurgeon.surgeon$dispatch("-427511024", new Object[]{this}) : BindCardResultActionViewModel.f10982n;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindCardResultActionViewModel(@NotNull IDMComponent iDMComponent) {
        super(iDMComponent, "bind_result_action");
        i.f(iDMComponent, "component");
        this.f10983f = iDMComponent;
        Data data = (Data) JSON.parseObject(iDMComponent.getFields().toJSONString(), Data.class);
        this.f10984g = data != null ? data.getActionCode() : null;
        this.f10985h = data != null ? data.getRedirectUrl() : null;
        this.f10986i = data != null ? data.getRedirectType() : null;
        this.f10987j = data != null ? data.getRedirectParams() : null;
        this.f10988k = data != null ? data.getErrorMsg() : null;
        this.f10989l = data != null ? data.getToastDTO() : null;
    }

    @Nullable
    public final String d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1831810962") ? (String) iSurgeon.surgeon$dispatch("-1831810962", new Object[]{this}) : this.f10984g;
    }

    @Nullable
    public final String e1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1728953212") ? (String) iSurgeon.surgeon$dispatch("-1728953212", new Object[]{this}) : this.f10988k;
    }

    @Nullable
    public final Map<String, String> f1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1480721352") ? (Map) iSurgeon.surgeon$dispatch("1480721352", new Object[]{this}) : this.f10987j;
    }

    @Nullable
    public final String g1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2133872415") ? (String) iSurgeon.surgeon$dispatch("-2133872415", new Object[]{this}) : this.f10986i;
    }

    @Nullable
    public final String h1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-559985314") ? (String) iSurgeon.surgeon$dispatch("-559985314", new Object[]{this}) : this.f10985h;
    }

    @Nullable
    public final ToastDTO i1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1375983830") ? (ToastDTO) iSurgeon.surgeon$dispatch("1375983830", new Object[]{this}) : this.f10989l;
    }
}
