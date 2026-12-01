package vl;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.LoginConfigs;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
import com.google.android.gms.common.h;
import com.google.android.gms.common.i;
import com.huawei.hms.api.HuaweiApiAvailability;
import dm.j;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class c extends GdmOceanNetScene<LoginConfigs> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public c() {
        boolean zBooleanValue;
        super("loginConfigs.get", "mtop.aliexpress.account.login.loginConfigs.get", "1.0", NetType.POST);
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        if (baseInitApplication != null) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1080315991")) {
                zBooleanValue = ((Boolean) iSurgeon.surgeon$dispatch("1080315991", new Object[]{this, baseInitApplication})).booleanValue();
            } else {
                try {
                    zBooleanValue = HuaweiApiAvailability.getInstance().isHuaweiMobileServicesAvailable(baseInitApplication) == 0;
                } catch (Exception e) {
                    j.a("NSLoginConfig_checkHMSUsability", e);
                }
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            boolean zBooleanValue2 = InstrumentAPI.support(iSurgeon2, "-381264008") ? ((Boolean) iSurgeon2.surgeon$dispatch("-381264008", new Object[]{this, baseInitApplication})).booleanValue() : h.d.b(i.a, baseInitApplication) == 0;
            ArrayList arrayList = new ArrayList(2);
            if (zBooleanValue) {
                arrayList.add("hms");
            }
            if (zBooleanValue2) {
                arrayList.add("gms");
            }
            if (arrayList.size() > 0) {
                try {
                    putRequest("availableMobileService", x.i(arrayList));
                } catch (Exception e2) {
                    j.a("NSLoginConfig_availableMobileService", e2);
                    l.a("NSLoginConfig", "on Checkout XMS: ", new Object[]{e2});
                }
            }
        }
    }
}
