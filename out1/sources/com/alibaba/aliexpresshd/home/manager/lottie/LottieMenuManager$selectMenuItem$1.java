package com.alibaba.aliexpresshd.home.manager.lottie;

import android.view.MenuItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.Lambda;
import kotlin.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/l;", "<anonymous>", "()V"}, k = 3, mv = {1, 5, 1})
public final class LottieMenuManager$selectMenuItem$1 extends Lambda implements kv1.a<l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ MenuItem $item;
    final /* synthetic */ LottieMenuManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LottieMenuManager$selectMenuItem$1(LottieMenuManager lottieMenuManager, MenuItem menuItem) {
        super(0);
        this.this$0 = lottieMenuManager;
        this.$item = menuItem;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m185invoke();
        return l.a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m185invoke() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "377797884")) {
            iSurgeon.surgeon$dispatch("377797884", new Object[]{this});
            return;
        }
        LottieMenuManager lottieMenuManager = this.this$0;
        MenuItem menuItem = this.$item;
        try {
            LottieMenuManager.b(lottieMenuManager, menuItem);
            lottieMenuManager.e(menuItem);
            lottieMenuManager.f8242c = menuItem.getItemId();
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            th3.printStackTrace();
        }
    }
}
