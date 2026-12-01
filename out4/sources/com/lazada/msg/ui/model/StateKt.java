package com.lazada.msg.ui.model;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.facebook.AuthenticationTokenClaims;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0088\u0001\u0010\u0014\u001a\u00020\r*\u00020\t2!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0001\u0012\u0004\u0012\u00020\r0\n2#\u0010\u0010\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\r0\n2!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\r0\nH\u0087\bø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a@\u0010\u000e\u001a\u00020\t*\u00020\t2!\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0001\u0012\u0004\u0012\u00020\r0\nH\u0086\bø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a@\u0010\u0011\u001a\u00020\t*\u00020\t2!\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\r0\nH\u0086\bø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0018\u0010\u0017\u001aB\u0010\u0010\u001a\u00020\t*\u00020\t2#\u0010\u0015\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\r0\nH\u0086\bø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0019\u0010\u0017\u0082\u0002\u0012\n\u0005\b\u009920\u0001\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u001a"}, d2 = {"", "cancelable", "", "createLoading", "(Z)Ljava/lang/Object;", "", "exception", "createFailure", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "Lcom/lazada/msg/ui/model/State;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", AuthenticationTokenClaims.JSON_KEY_NAME, "Lkotlin/l;", "onLoading", "value", "onSuccess", "onFailure", "fold-U9M6AVw", "(Ljava/lang/Object;Lkv1/l;Lkv1/l;Lkv1/l;)V", "fold", "action", "onLoading-oM9sxRQ", "(Ljava/lang/Object;Lkv1/l;)Ljava/lang/Object;", "onFailure-oM9sxRQ", "onSuccess-oM9sxRQ", "msg-ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 State.kt\ncom/lazada/msg/ui/model/StateKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,134:1\n1#2:135\n*E\n"})
public final class StateKt {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @PublishedApi
    @NotNull
    public static final Object createFailure(@NotNull Throwable th) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-801461947")) {
            return iSurgeon.surgeon$dispatch("-801461947", new Object[]{th});
        }
        i.f(th, "exception");
        return new State.Failure(th);
    }

    @PublishedApi
    @NotNull
    public static final Object createLoading(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-336940") ? iSurgeon.surgeon$dispatch("-336940", new Object[]{Boolean.valueOf(z)}) : new State.Loading(z);
    }

    @SinceKotlin(version = "1.3")
    /* JADX INFO: renamed from: fold-U9M6AVw, reason: not valid java name */
    public static final void m100foldU9M6AVw(@NotNull Object obj, @NotNull l<? super Boolean, kotlin.l> lVar, @NotNull l<Object, kotlin.l> lVar2, @NotNull l<? super Throwable, kotlin.l> lVar3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1662074727")) {
            iSurgeon.surgeon$dispatch("-1662074727", new Object[]{obj, lVar, lVar2, lVar3});
            return;
        }
        i.f(lVar, "onLoading");
        i.f(lVar2, "onSuccess");
        i.f(lVar3, "onFailure");
        if (obj instanceof State.Loading) {
            lVar.invoke(Boolean.valueOf(State.m87cancelableimpl(obj)));
        } else if (obj instanceof State.Failure) {
            lVar3.invoke(State.m92exceptionimpl(obj));
        } else {
            lVar2.invoke(obj);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: onFailure-oM9sxRQ, reason: not valid java name */
    public static final Object m101onFailureoM9sxRQ(@NotNull Object obj, @NotNull l<? super Throwable, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1413335881")) {
            return iSurgeon.surgeon$dispatch("-1413335881", new Object[]{obj, lVar});
        }
        i.f(lVar, "action");
        Throwable thM93exceptionOrNullimpl = State.m93exceptionOrNullimpl(obj);
        if (thM93exceptionOrNullimpl != null) {
            lVar.invoke(thM93exceptionOrNullimpl);
        }
        return obj;
    }

    @NotNull
    /* JADX INFO: renamed from: onLoading-oM9sxRQ, reason: not valid java name */
    public static final Object m102onLoadingoM9sxRQ(@NotNull Object obj, @NotNull l<? super Boolean, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1252914409")) {
            return iSurgeon.surgeon$dispatch("1252914409", new Object[]{obj, lVar});
        }
        i.f(lVar, "action");
        Boolean boolM88cancelableOrNullimpl = State.m88cancelableOrNullimpl(obj);
        if (boolM88cancelableOrNullimpl != null) {
            lVar.invoke(boolM88cancelableOrNullimpl);
        }
        return obj;
    }

    @NotNull
    /* JADX INFO: renamed from: onSuccess-oM9sxRQ, reason: not valid java name */
    public static final Object m103onSuccessoM9sxRQ(@NotNull Object obj, @NotNull l<Object, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1278063472")) {
            return iSurgeon.surgeon$dispatch("1278063472", new Object[]{obj, lVar});
        }
        i.f(lVar, "action");
        if (State.m97isSuccessimpl(obj)) {
            lVar.invoke(obj);
        }
        return obj;
    }
}
