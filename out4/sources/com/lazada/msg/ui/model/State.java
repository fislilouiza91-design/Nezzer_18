package com.lazada.msg.ui.model;

import androidx.recyclerview.widget.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.abilitykit.AKBaseAbility;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmInline;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087@\u0018\u0000 '2\u00020\u0001:\u0003'()B\u0016\b\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\tJ\u000f\u0010\u0012\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001e\u0010\u001cJ\u0010\u0010\u001f\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u0088\u0001\u0002\u0092\u0001\u0004\u0018\u00010\u0003ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006*"}, d2 = {"Lcom/lazada/msg/ui/model/State;", "Ljava/io/Serializable;", "value", "", "constructor-impl", "(Ljava/lang/Object;)Ljava/lang/Object;", "isFailure", "", "isFailure-impl", "(Ljava/lang/Object;)Z", "isLoading", "isLoading-impl", "isSuccess", "isSuccess-impl", "getValue$annotations", "()V", "cancelable", "cancelable-impl", "cancelableOrNull", "cancelableOrNull-impl", "(Ljava/lang/Object;)Ljava/lang/Boolean;", "equals", "other", "equals-impl", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "exception", "", "exception-impl", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "exceptionOrNull", "exceptionOrNull-impl", "hashCode", "", "hashCode-impl", "(Ljava/lang/Object;)I", "toString", "", "toString-impl", "(Ljava/lang/Object;)Ljava/lang/String;", "Companion", "Failure", "Loading", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class State implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final long serialVersionUID = -6591292780437518418L;

    @Nullable
    private final Object value;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0087\bø\u0001\u0000¢\u0006\u0002\u0010\tJ\u001d\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0087\bø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\r\u001a\u00020\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0087\bø\u0001\u0000¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"Lcom/lazada/msg/ui/model/State$Companion;", "", "()V", "serialVersionUID", "", AKBaseAbility.CALLBACK_FAILURE, "Lcom/lazada/msg/ui/model/State;", "exception", "", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "loading", "cancelable", "", "success", "(Z)Ljava/lang/Object;", "value", "(Ljava/lang/Object;)Ljava/lang/Object;", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Object success$default(Companion companion, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = true;
            }
            return State.m89constructorimpl(StateKt.createLoading(z));
        }

        @JvmName(name = AKBaseAbility.CALLBACK_FAILURE)
        @NotNull
        public final Object failure(@NotNull Throwable exception) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1068295656")) {
                return iSurgeon.surgeon$dispatch("1068295656", new Object[]{this, exception});
            }
            i.f(exception, "exception");
            return State.m89constructorimpl(StateKt.createFailure(exception));
        }

        @JvmName(name = "success")
        @NotNull
        public final Object success(boolean cancelable) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1458043792") ? iSurgeon.surgeon$dispatch("1458043792", new Object[]{this, Boolean.valueOf(cancelable)}) : State.m89constructorimpl(StateKt.createLoading(cancelable));
        }

        private Companion() {
        }

        public static /* synthetic */ Object success$default(Companion companion, Object obj, int i, Object obj2) {
            if ((i & 1) != 0) {
                obj = null;
            }
            return State.m89constructorimpl(obj);
        }

        @JvmName(name = "success")
        @NotNull
        public final Object success(@Nullable Object value) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "918487140") ? iSurgeon.surgeon$dispatch("918487140", new Object[]{this, value}) : State.m89constructorimpl(value);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0001\rB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0096\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/lazada/msg/ui/model/State$Failure;", "Ljava/io/Serializable;", "exception", "", "(Ljava/lang/Throwable;)V", "equals", "", "other", "", "hashCode", "", "toString", "", "Companion", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Failure implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = 521745218886844319L;

        @JvmField
        @NotNull
        public final Throwable exception;

        public Failure(@NotNull Throwable th) {
            i.f(th, "exception");
            this.exception = th;
        }

        public boolean equals(@Nullable Object other) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "324303512")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("324303512", new Object[]{this, other})).booleanValue();
            }
            return (other instanceof Failure) && i.a(this.exception, ((Failure) other).exception);
        }

        public int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2053595569") ? ((Integer) iSurgeon.surgeon$dispatch("-2053595569", new Object[]{this})).intValue() : this.exception.hashCode();
        }

        @NotNull
        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1719816811")) {
                return (String) iSurgeon.surgeon$dispatch("-1719816811", new Object[]{this});
            }
            return "Failure(" + this.exception + ')';
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0001\fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0096\u0002J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/lazada/msg/ui/model/State$Loading;", "Ljava/io/Serializable;", "cancelable", "", "(Z)V", "equals", "other", "", "hashCode", "", "toString", "", "Companion", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Loading implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = 635955521215741843L;

        @JvmField
        public final boolean cancelable;

        public Loading(boolean z) {
            this.cancelable = z;
        }

        public boolean equals(@Nullable Object other) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-530481114")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-530481114", new Object[]{this, other})).booleanValue();
            }
            return (other instanceof Loading) && this.cancelable == ((Loading) other).cancelable;
        }

        public int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1380876253")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1380876253", new Object[]{this})).intValue();
            }
            return this.cancelable ? 1231 : 1237;
        }

        @NotNull
        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1846630855") ? (String) iSurgeon.surgeon$dispatch("1846630855", new Object[]{this}) : c.c(new StringBuilder("Loading("), this.cancelable, ')');
        }
    }

    @PublishedApi
    private /* synthetic */ State(Object obj) {
        this.value = obj;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ State m86boximpl(Object obj) {
        return new State(obj);
    }

    /* JADX INFO: renamed from: cancelable-impl, reason: not valid java name */
    public static final boolean m87cancelableimpl(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2090559404")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2090559404", new Object[]{obj})).booleanValue();
        }
        if (obj instanceof Loading) {
            return ((Loading) obj).cancelable;
        }
        throw new IllegalStateException("State is not a Loading");
    }

    @Nullable
    /* JADX INFO: renamed from: cancelableOrNull-impl, reason: not valid java name */
    public static final Boolean m88cancelableOrNullimpl(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1398654967")) {
            return (Boolean) iSurgeon.surgeon$dispatch("1398654967", new Object[]{obj});
        }
        if (obj instanceof Loading) {
            return Boolean.valueOf(((Loading) obj).cancelable);
        }
        return null;
    }

    @PublishedApi
    @NotNull
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static Object m89constructorimpl(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "16628524") ? iSurgeon.surgeon$dispatch("16628524", new Object[]{obj}) : obj;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m90equalsimpl(Object obj, Object obj2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1291777179")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1291777179", new Object[]{obj, obj2})).booleanValue();
        }
        return (obj2 instanceof State) && i.a(obj, ((State) obj2).getValue());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m91equalsimpl0(Object obj, Object obj2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-237904425") ? ((Boolean) iSurgeon.surgeon$dispatch("-237904425", new Object[]{obj, obj2})).booleanValue() : i.a(obj, obj2);
    }

    @NotNull
    /* JADX INFO: renamed from: exception-impl, reason: not valid java name */
    public static final Throwable m92exceptionimpl(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1690287168")) {
            return (Throwable) iSurgeon.surgeon$dispatch("1690287168", new Object[]{obj});
        }
        if (obj instanceof Failure) {
            return ((Failure) obj).exception;
        }
        throw new IllegalStateException("State is not a Failure");
    }

    @Nullable
    /* JADX INFO: renamed from: exceptionOrNull-impl, reason: not valid java name */
    public static final Throwable m93exceptionOrNullimpl(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-462243926")) {
            return (Throwable) iSurgeon.surgeon$dispatch("-462243926", new Object[]{obj});
        }
        if (obj instanceof Failure) {
            return ((Failure) obj).exception;
        }
        return null;
    }

    @PublishedApi
    public static /* synthetic */ void getValue$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m94hashCodeimpl(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1919801546")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1919801546", new Object[]{obj})).intValue();
        }
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    /* JADX INFO: renamed from: isFailure-impl, reason: not valid java name */
    public static final boolean m95isFailureimpl(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-685465520") ? ((Boolean) iSurgeon.surgeon$dispatch("-685465520", new Object[]{obj})).booleanValue() : obj instanceof Failure;
    }

    /* JADX INFO: renamed from: isLoading-impl, reason: not valid java name */
    public static final boolean m96isLoadingimpl(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1338652034") ? ((Boolean) iSurgeon.surgeon$dispatch("1338652034", new Object[]{obj})).booleanValue() : obj instanceof Loading;
    }

    /* JADX INFO: renamed from: isSuccess-impl, reason: not valid java name */
    public static final boolean m97isSuccessimpl(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-644277879")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-644277879", new Object[]{obj})).booleanValue();
        }
        return ((obj instanceof Failure) || (obj instanceof Loading)) ? false : true;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m98toStringimpl(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2056582584")) {
            return (String) iSurgeon.surgeon$dispatch("2056582584", new Object[]{obj});
        }
        if (obj instanceof Loading) {
            return ((Loading) obj).toString();
        }
        if (obj instanceof Failure) {
            return ((Failure) obj).toString();
        }
        return "Success(" + obj + ')';
    }

    public boolean equals(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1298653538") ? ((Boolean) iSurgeon.surgeon$dispatch("-1298653538", new Object[]{this, obj})).booleanValue() : m90equalsimpl(this.value, obj);
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1069616725") ? ((Integer) iSurgeon.surgeon$dispatch("1069616725", new Object[]{this})).intValue() : m94hashCodeimpl(this.value);
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-491877809") ? (String) iSurgeon.surgeon$dispatch("-491877809", new Object[]{this}) : m98toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name and from getter */
    public final /* synthetic */ Object getValue() {
        return this.value;
    }
}
