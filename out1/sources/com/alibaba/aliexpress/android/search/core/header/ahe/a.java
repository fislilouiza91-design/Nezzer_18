package com.alibaba.aliexpress.android.search.core.header.ahe;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import d5.g;
import java.util.ArrayList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f6975a = new a();

    /* JADX INFO: renamed from: com.alibaba.aliexpress.android.search.core.header.ahe.a$a, reason: collision with other inner class name */
    @SourceDebugExtension({"SMAP\nAHERenderUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AHERenderUtil.kt\ncom/alibaba/aliexpress/android/search/core/header/ahe/AHERenderUtil$downloadTemplate$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,61:1\n1855#2,2:62\n*S KotlinDebug\n*F\n+ 1 AHERenderUtil.kt\ncom/alibaba/aliexpress/android/search/core/header/ahe/AHERenderUtil$downloadTemplate$1\n*L\n43#1:62,2\n*E\n"})
    public static final class C0063a implements g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ l<AHETemplateItem, kotlin.l> f6976a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ x0 f6977b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AHETemplateItem f6978c;

        public C0063a(x0 x0Var, AHETemplateItem aHETemplateItem, l lVar) {
            this.f6976a = lVar;
            this.f6977b = x0Var;
            this.f6978c = aHETemplateItem;
        }

        @Override // d5.g
        public final void onNotificationListener(@Nullable d5.c cVar) {
            boolean z10 = false;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1549088880")) {
                iSurgeon.surgeon$dispatch("1549088880", new Object[]{this, cVar});
                return;
            }
            ArrayList<AHETemplateItem> arrayList = cVar.f12778a;
            l<AHETemplateItem, kotlin.l> lVar = this.f6976a;
            if (arrayList == null || arrayList.size() <= 0) {
                lVar.invoke((Object) null);
            } else {
                for (AHETemplateItem aHETemplateItem : arrayList) {
                    if (i.a(aHETemplateItem.name, this.f6978c.name)) {
                        lVar.invoke(aHETemplateItem);
                        z10 = true;
                    }
                }
                if (!z10) {
                    lVar.invoke((Object) null);
                }
            }
            this.f6977b.w(this);
        }
    }

    public final void a(x0 x0Var, AHETemplateItem aHETemplateItem, l<? super AHETemplateItem, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-471711885")) {
            iSurgeon.surgeon$dispatch("-471711885", new Object[]{this, x0Var, aHETemplateItem, lVar});
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(aHETemplateItem);
        x0Var.o(new C0063a(x0Var, aHETemplateItem, lVar));
        x0Var.e(arrayList);
    }

    public final void b(@NotNull x0 x0Var, @Nullable AHETemplateItem aHETemplateItem, @NotNull l<? super AHETemplateItem, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1246785390")) {
            iSurgeon.surgeon$dispatch("-1246785390", new Object[]{this, x0Var, aHETemplateItem, lVar});
            return;
        }
        i.f(x0Var, "engineRouter");
        if (aHETemplateItem.name == null || aHETemplateItem.templateUrl == null || aHETemplateItem.version == 0) {
            return;
        }
        AHETemplateItem aHETemplateItemF = x0Var.f(aHETemplateItem);
        if (aHETemplateItemF == null) {
            a(x0Var, aHETemplateItem, lVar);
        } else if (aHETemplateItemF.version != aHETemplateItem.version) {
            a(x0Var, aHETemplateItem, lVar);
        } else {
            lVar.invoke(aHETemplateItemF);
        }
    }
}
