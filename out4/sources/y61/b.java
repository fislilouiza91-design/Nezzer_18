package y61;

import android.os.Handler;
import com.alibaba.sky.auth.user.pojo.CheckIfAccountExistResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment;
import com.aliexpress.sky.user.util.c0;
import com.taobao.android.abilitykit.ability.pop.model.AKPopBackgroundMode;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.Nullable;
import zl.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements j<CheckIfAccountExistResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ c a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Ref.BooleanRef c;
    public final /* synthetic */ Ref.ObjectRef<String> d;

    public b(c cVar, String str, Ref.BooleanRef booleanRef, Ref.ObjectRef<String> objectRef) {
        this.a = cVar;
        this.b = str;
        this.c = booleanRef;
        this.d = objectRef;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void a(String str, c cVar, CheckIfAccountExistResult checkIfAccountExistResult, Ref.BooleanRef booleanRef, Ref.ObjectRef objectRef) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "196678444")) {
            iSurgeon.surgeon$dispatch("196678444", new Object[]{str, cVar, checkIfAccountExistResult, booleanRef, objectRef});
        }
        i.f(str, "$page");
        i.f(cVar, "this$0");
        c0.e(str, "AEMember_register_signin_continue_success", null);
        if (cVar.h()) {
            SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = cVar.b;
            if (skyLoginOrRegisterFragment != null) {
                skyLoginOrRegisterFragment.W3();
            }
            String returnObject = checkIfAccountExistResult != null ? checkIfAccountExistResult.getReturnObject() : null;
            if (returnObject != null) {
                switch (returnObject.hashCode()) {
                    case -2032827176:
                        if (returnObject.equals("LOGIN_NO_PSWD")) {
                            SkyLoginOrRegisterFragment skyLoginOrRegisterFragment2 = cVar.b;
                            if (skyLoginOrRegisterFragment2 != null) {
                                skyLoginOrRegisterFragment2.U3(false);
                            }
                            SkyLoginOrRegisterFragment skyLoginOrRegisterFragment3 = cVar.b;
                            if (skyLoginOrRegisterFragment3 != null) {
                                skyLoginOrRegisterFragment3.N3();
                            }
                            c.c(cVar, (String) objectRef.element);
                            break;
                        }
                        break;
                    case 72611657:
                        if (returnObject.equals("LOGIN")) {
                            SkyLoginOrRegisterFragment skyLoginOrRegisterFragment4 = cVar.b;
                            if (skyLoginOrRegisterFragment4 != null) {
                                skyLoginOrRegisterFragment4.U3(false);
                            }
                            SkyLoginOrRegisterFragment skyLoginOrRegisterFragment5 = cVar.b;
                            if (skyLoginOrRegisterFragment5 != null) {
                                skyLoginOrRegisterFragment5.L3(true);
                            }
                            c.c(cVar, (String) objectRef.element);
                            break;
                        }
                        break;
                    case 92413603:
                        if (returnObject.equals("REGISTER")) {
                            SkyLoginOrRegisterFragment skyLoginOrRegisterFragment6 = cVar.b;
                            if (skyLoginOrRegisterFragment6 == null || !skyLoginOrRegisterFragment6.I3(AKPopBackgroundMode.NORMAL)) {
                                SkyLoginOrRegisterFragment skyLoginOrRegisterFragment7 = cVar.b;
                                if (skyLoginOrRegisterFragment7 != null) {
                                    skyLoginOrRegisterFragment7.P3();
                                }
                                if (!booleanRef.element) {
                                    SkyLoginOrRegisterFragment skyLoginOrRegisterFragment8 = cVar.b;
                                    if (skyLoginOrRegisterFragment8 != null) {
                                        skyLoginOrRegisterFragment8.e4();
                                    }
                                } else {
                                    SkyLoginOrRegisterFragment skyLoginOrRegisterFragment9 = cVar.b;
                                    if (skyLoginOrRegisterFragment9 != null) {
                                        skyLoginOrRegisterFragment9.f4();
                                    }
                                }
                            }
                            break;
                        }
                        break;
                    case 381466626:
                        if (returnObject.equals("LOGIN_OR_PSK")) {
                            SkyLoginOrRegisterFragment skyLoginOrRegisterFragment10 = cVar.b;
                            if (skyLoginOrRegisterFragment10 != null) {
                                skyLoginOrRegisterFragment10.U3(true);
                            }
                            SkyLoginOrRegisterFragment skyLoginOrRegisterFragment11 = cVar.b;
                            if (skyLoginOrRegisterFragment11 != null) {
                                skyLoginOrRegisterFragment11.L3(true);
                            }
                            c.c(cVar, (String) objectRef.element);
                            break;
                        }
                        break;
                    case 703757457:
                        if (returnObject.equals("LOGIN_OR_PSK_NO_PSWD")) {
                            SkyLoginOrRegisterFragment skyLoginOrRegisterFragment12 = cVar.b;
                            if (skyLoginOrRegisterFragment12 != null) {
                                skyLoginOrRegisterFragment12.U3(true);
                            }
                            SkyLoginOrRegisterFragment skyLoginOrRegisterFragment13 = cVar.b;
                            if (skyLoginOrRegisterFragment13 != null) {
                                skyLoginOrRegisterFragment13.N3();
                            }
                            c.c(cVar, (String) objectRef.element);
                            break;
                        }
                        break;
                }
            }
        }
    }

    public static void b(c cVar, int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1330022165")) {
            iSurgeon.surgeon$dispatch("1330022165", new Object[]{cVar, Integer.valueOf(i), str});
            return;
        }
        i.f(cVar, "this$0");
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = cVar.b;
        if (skyLoginOrRegisterFragment != null) {
            skyLoginOrRegisterFragment.u3(i, str);
        }
    }

    public final void onFailed(final int i, @Nullable final String str) {
        Handler handlerP3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1983468677")) {
            iSurgeon.surgeon$dispatch("1983468677", new Object[]{this, Integer.valueOf(i), str});
            return;
        }
        final c cVar = this.a;
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = cVar.b;
        if (skyLoginOrRegisterFragment == null || (handlerP3 = skyLoginOrRegisterFragment.p3()) == null) {
            return;
        }
        handlerP3.post(new Runnable() { // from class: y61.a
            @Override // java.lang.Runnable
            public final void run() {
                b.b(cVar, i, str);
            }
        });
    }

    public final void onSuccess(Object obj) {
        Handler handlerP3;
        CheckIfAccountExistResult checkIfAccountExistResult = (CheckIfAccountExistResult) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1319328764")) {
            iSurgeon.surgeon$dispatch("-1319328764", new Object[]{this, checkIfAccountExistResult});
            return;
        }
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = this.a.b;
        if (skyLoginOrRegisterFragment == null || (handlerP3 = skyLoginOrRegisterFragment.p3()) == null) {
            return;
        }
        handlerP3.post(new com.aliexpress.module.cart.dynamic_island.j(this.b, this.a, checkIfAccountExistResult, this.c, this.d, 1));
    }
}
