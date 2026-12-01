package com.aliexpress.android.aehome.page.repo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/aliexpress/android/aehome/page/repo/o;", "invoke", "()Lcom/aliexpress/android/aehome/page/repo/o;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class RemoteHomeDataSource$streamMerger$2 extends Lambda implements kv1.a<o> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ RemoteHomeDataSource this$0;

    /* JADX INFO: renamed from: com.aliexpress.android.aehome.page.repo.RemoteHomeDataSource$streamMerger$2$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Function0;", InitSecurityBridge.BLANK_STRING, "message", "Lkotlin/l;", "invoke", "(Lkv1/a;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class AnonymousClass2 extends Lambda implements kv1.l<kv1.a<? extends String>, kotlin.l> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((kv1.a<String>) obj);
            return kotlin.l.a;
        }

        public final void invoke(@NotNull kv1.a<String> aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "117025533")) {
                iSurgeon.surgeon$dispatch("117025533", new Object[]{this, aVar});
                return;
            }
            kotlin.jvm.internal.i.f(aVar, "message");
            vw.e eVar = vw.e.a;
            if (eVar.f()) {
                String str = (String) aVar.invoke();
                System.out.println((Object) ("HomeFlowLog_New: " + ((String) aVar.invoke())));
                if (eVar.g()) {
                    eVar.a().add(str);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.aliexpress.android.aehome.page.repo.RemoteHomeDataSource$streamMerger$2$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Function0;", InitSecurityBridge.BLANK_STRING, "message", "Lkotlin/l;", "invoke", "(Lkv1/a;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class AnonymousClass3 extends Lambda implements kv1.l<kv1.a<? extends String>, kotlin.l> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        public AnonymousClass3() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((kv1.a<String>) obj);
            return kotlin.l.a;
        }

        public final void invoke(@NotNull kv1.a<String> aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-907668388")) {
                iSurgeon.surgeon$dispatch("-907668388", new Object[]{this, aVar});
                return;
            }
            kotlin.jvm.internal.i.f(aVar, "message");
            if (vw.e.a.f()) {
                System.out.println((Object) ("HomeFlowLog_New: " + ((String) aVar.invoke())));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteHomeDataSource$streamMerger$2(RemoteHomeDataSource remoteHomeDataSource) {
        super(0);
        this.this$0 = remoteHomeDataSource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
    public static final void m297invoke$lambda0(RemoteHomeDataSource remoteHomeDataSource, f fVar, HomeStreamMergeSession homeStreamMergeSession) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "861087616")) {
            iSurgeon.surgeon$dispatch("861087616", new Object[]{remoteHomeDataSource, fVar, homeStreamMergeSession});
            return;
        }
        kotlin.jvm.internal.i.f(remoteHomeDataSource, "this$0");
        kotlin.jvm.internal.i.f(fVar, "request");
        kotlin.jvm.internal.i.f(homeStreamMergeSession, "session");
        RemoteHomeDataSource.e(remoteHomeDataSource, fVar, homeStreamMergeSession);
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [com.aliexpress.android.aehome.page.repo.RemoteHomeDataSource$streamMerger$2$4] */
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final o m298invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2082423566")) {
            return (o) iSurgeon.surgeon$dispatch("2082423566", new Object[]{this});
        }
        final RemoteHomeDataSource remoteHomeDataSource = this.this$0;
        return new o(new w(remoteHomeDataSource), AnonymousClass2.INSTANCE, AnonymousClass3.INSTANCE, new kv1.a<k>() { // from class: com.aliexpress.android.aehome.page.repo.RemoteHomeDataSource$streamMerger$2.4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final k m299invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "-878663837") ? (k) iSurgeon2.surgeon$dispatch("-878663837", new Object[]{this}) : RemoteHomeDataSource.d(remoteHomeDataSource);
            }
        });
    }
}
