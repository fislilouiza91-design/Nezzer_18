package com.aliexpress.android.aeflash.reach;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import av.f;
import av.g;
import com.alibaba.aliexpress.android.search.core.ahe.holder.b;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.utils.e;
import com.aliexpress.android.aeflash.utils.h;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0003J\u0015\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/aliexpress/android/aeflash/reach/TRTriggerController;", InitSecurityBridge.BLANK_STRING, "<init>", "()V", "Lkotlin/l;", "init", "x", "onApplicationForground", "(Ljava/lang/Object;)V", "onApplicationBackground", "onAppStart", InitSecurityBridge.BLANK_STRING, "scene", "onAppScene", "(Ljava/lang/String;)V", "Landroid/os/Handler;", "mMainHandler", "Landroid/os/Handler;", "getMMainHandler", "()Landroid/os/Handler;", "ae-sre-flash_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class TRTriggerController {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final TRTriggerController INSTANCE = new TRTriggerController();

    @NotNull
    private static final Handler mMainHandler = new Handler(Looper.getMainLooper());

    private TRTriggerController() {
    }

    @NotNull
    public final Handler getMMainHandler() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-184970961") ? (Handler) iSurgeon.surgeon$dispatch("-184970961", new Object[]{this}) : mMainHandler;
    }

    public final void init() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "65018825")) {
            iSurgeon.surgeon$dispatch("65018825", new Object[]{this});
        } else {
            TRRuleRepo.INSTANCE.getRemoteService().fetchRulesFromOrangeAsync();
        }
    }

    public final void onAppScene(@NotNull final String scene) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1173602887")) {
            iSurgeon.surgeon$dispatch("-1173602887", new Object[]{this, scene});
            return;
        }
        i.f(scene, "scene");
        if (TextUtils.isEmpty(scene)) {
            return;
        }
        h.a.d(new a<l>() { // from class: com.aliexpress.android.aeflash.reach.TRTriggerController.onAppScene.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: invoke$lambda-1$lambda-0, reason: not valid java name */
            public static final void m197invoke$lambda1$lambda0(Ref.ObjectRef objectRef) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-2057097289")) {
                    iSurgeon2.surgeon$dispatch("-2057097289", new Object[]{objectRef});
                    return;
                }
                i.f(objectRef, "$selectedItem");
                try {
                    f fVar = f.a;
                    String str = ((TRRule) objectRef.element).commandObj.commandName;
                    i.e(str, "selectedItem.commandObj.commandName");
                    g gVarA = fVar.a(str, ((TRRule) objectRef.element).commandObj.args);
                    if (gVarA == null) {
                        return;
                    }
                    gVarA.execute();
                } catch (Exception e) {
                    e.a.a("TRTriggerController", i.l(((TRRule) objectRef.element).commandObj, " on execute command "), e);
                }
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m198invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m198invoke() {
                e eVar;
                TRRuleDAO trRuleDAO;
                e eVar2;
                e eVar3 = e.a;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1260723612")) {
                    iSurgeon2.surgeon$dispatch("1260723612", new Object[]{this});
                    return;
                }
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    TRDatabase tRDatabase = TRDatabase.getInstance();
                    TRRuleConsumedTimeDAO tRRuleConsumedTimeDAOConsumedTimeDAO = null;
                    List<TRRule> listQuery = (tRDatabase == null || (trRuleDAO = tRDatabase.trRuleDAO()) == null) ? null : trRuleDAO.query(jCurrentTimeMillis, scene);
                    TRDatabase tRDatabase2 = TRDatabase.getInstance();
                    if (tRDatabase2 != null) {
                        tRRuleConsumedTimeDAOConsumedTimeDAO = tRDatabase2.consumedTimeDAO();
                    }
                    if (listQuery == null || !(!listQuery.isEmpty()) || tRRuleConsumedTimeDAOConsumedTimeDAO == null) {
                        return;
                    }
                    Iterator<TRRule> it = listQuery.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            try {
                                TRRule next = it.next();
                                List<TRRuleConsumedTime> listQuery2 = tRRuleConsumedTimeDAOConsumedTimeDAO.query(next.activityId);
                                if (listQuery2 != null) {
                                    try {
                                        if (listQuery2.size() != 0) {
                                            long j = jCurrentTimeMillis - listQuery2.get(0).consumedTime;
                                            TRRuleFatigue tRRuleFatigue = next.fatigueRule;
                                            eVar2 = eVar3;
                                            try {
                                                if (j <= tRRuleFatigue.interval || tRRuleFatigue.times < listQuery2.get(0).consumedFreq) {
                                                    eVar3 = eVar2;
                                                } else {
                                                    tRRuleConsumedTimeDAOConsumedTimeDAO.addItem(new TRRuleConsumedTime(next.activityId, listQuery2.get(0).consumedFreq + 1, jCurrentTimeMillis));
                                                    objectRef.element = next;
                                                }
                                            } catch (Exception e) {
                                                e = e;
                                                eVar = eVar2;
                                            }
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        eVar2 = eVar3;
                                        eVar = eVar2;
                                    }
                                }
                                eVar2 = eVar3;
                                tRRuleConsumedTimeDAOConsumedTimeDAO.addItem(new TRRuleConsumedTime(next.activityId, 1, jCurrentTimeMillis));
                                objectRef.element = next;
                            } catch (Exception e3) {
                                e = e3;
                                eVar2 = eVar3;
                            }
                        } else {
                            eVar2 = eVar3;
                        }
                        TRRule tRRule = (TRRule) objectRef.element;
                        if (tRRule == null) {
                            return;
                        }
                        Object[] objArr = {i.l(tRRule.activityId, "execute Item ")};
                        eVar = eVar2;
                        try {
                            eVar.a("TRTriggerController", objArr);
                            TRTriggerController.INSTANCE.getMMainHandler().post(new b(objectRef, 2));
                            return;
                        } catch (Exception e4) {
                            e = e4;
                        }
                    }
                } catch (Exception e5) {
                    e = e5;
                    eVar = eVar3;
                }
                eVar.a("TRRuleTrigger", i.l(scene, " on App Scene: "), e);
            }
        });
    }

    public final void onAppStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1941815783")) {
            iSurgeon.surgeon$dispatch("-1941815783", new Object[]{this});
        } else {
            onAppScene("startup");
        }
    }

    public final void onApplicationBackground(@NotNull Object x) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1837663886")) {
            iSurgeon.surgeon$dispatch("1837663886", new Object[]{this, x});
        } else {
            i.f(x, "x");
            TRRuleRepo.INSTANCE.getRemoteService().fetchRulesFromOrangeAsync();
        }
    }

    public final void onApplicationForground(@NotNull Object x) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-57073098")) {
            iSurgeon.surgeon$dispatch("-57073098", new Object[]{this, x});
        } else {
            i.f(x, "x");
        }
    }
}
