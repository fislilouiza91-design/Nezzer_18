package y20;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.page.s;
import com.aliexpress.android.globalhouyi.IPopAidlInterface;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.info.frequency.FrequencyManager;
import com.aliexpress.android.globalhouyi.layermanager.config.BizConfig;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyi.trigger.Event;
import com.aliexpress.android.globalhouyi.trigger.FutureEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import t30.f;
import t30.j;
import t30.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile CountDownLatch f73691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public IPopAidlInterface f73692d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile AtomicInteger f73689a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile AtomicBoolean f73690b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ServiceConnectionC1077a f73693e = new ServiceConnectionC1077a();

    /* JADX INFO: renamed from: y20.a$a, reason: collision with other inner class name */
    public class ServiceConnectionC1077a implements ServiceConnection {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public ServiceConnectionC1077a() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1588872098")) {
                iSurgeon.surgeon$dispatch("1588872098", new Object[]{this, componentName, iBinder});
                return;
            }
            f.f("PopAidlInfoManager.onServiceConnected.", new Object[0]);
            a.this.f73692d = IPopAidlInterface.Stub.asInterface(iBinder);
            if (a.this.f73691c != null) {
                a.this.f73691c.countDown();
            }
            a.this.f73690b.set(false);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-525644483")) {
                iSurgeon.surgeon$dispatch("-525644483", new Object[]{this, componentName});
                return;
            }
            f.f("PopAidlInfoManager.onServiceDisconnected.", new Object[0]);
            a aVar = a.this;
            aVar.f73692d = null;
            if (aVar.f73691c != null) {
                a.this.f73691c.countDown();
            }
            a.this.f73690b.set(false);
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f73695a = new a();
    }

    public static a X() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-223784195") ? (a) iSurgeon.surgeon$dispatch("-223784195", new Object[0]) : b.f73695a;
    }

    public final List<String> A() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1830786084")) {
            return (List) iSurgeon.surgeon$dispatch("1830786084", new Object[]{this});
        }
        try {
            return w0() ? new ArrayList() : this.f73692d.getDirectlyBlackList();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_getDirectlyBlackList", th2);
            return new ArrayList();
        }
    }

    public final void A0(boolean z12, String str, boolean z13, boolean z14, long j12, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "43646682")) {
            iSurgeon.surgeon$dispatch("43646682", new Object[]{this, Boolean.valueOf(z12), str, Boolean.valueOf(z13), Boolean.valueOf(z14), Long.valueOf(j12), str2});
            return;
        }
        try {
            if (w0()) {
                return;
            }
            this.f73692d.setMock(z12, str, z13, z14, j12, str2);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_setMock", th2);
        }
    }

    public final FrequencyManager.FrequencyInfo B(BaseConfigItem baseConfigItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2108433700")) {
            return (FrequencyManager.FrequencyInfo) iSurgeon.surgeon$dispatch("-2108433700", new Object[]{this, baseConfigItem});
        }
        try {
            if (w0()) {
                return null;
            }
            return this.f73692d.getFrequencyInfo(baseConfigItem);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_getFrequencyInfo", th2);
            return null;
        }
    }

    public final void B0(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1869646419")) {
            iSurgeon.surgeon$dispatch("1869646419", new Object[]{this, str});
            return;
        }
        try {
            if (w0()) {
                return;
            }
            this.f73692d.setMockParamData(str);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_setMockParamData", th2);
        }
    }

    public final List<String> C() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1796517229")) {
            return (List) iSurgeon.surgeon$dispatch("-1796517229", new Object[]{this});
        }
        try {
            return w0() ? new ArrayList() : this.f73692d.getIncrementCurrentConfigSet();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_getIncrementCurrentConfigSet", th2);
            return new ArrayList();
        }
    }

    public final void C0(long j12, boolean z12, boolean z13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-361483570")) {
            iSurgeon.surgeon$dispatch("-361483570", new Object[]{this, Boolean.valueOf(z12), Boolean.valueOf(z13), Long.valueOf(j12)});
            return;
        }
        try {
            if (w0()) {
                return;
            }
            this.f73692d.setMockTimeTravelSec(z12, j12, z13);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_setMockTimeTravelSec", th2);
        }
    }

    public final long D() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1747881473")) {
            return ((Long) iSurgeon.surgeon$dispatch("1747881473", new Object[]{this})).longValue();
        }
        try {
            if (w0()) {
                return 15552000L;
            }
            return this.f73692d.getIncrementMaxEffectTime();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_getIncrementMaxEffectTime", th2);
            return 15552000L;
        }
    }

    public final void D0(BaseConfigItem baseConfigItem, Event event, String str, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "867108111")) {
            iSurgeon.surgeon$dispatch("867108111", new Object[]{this, baseConfigItem, event, str, Integer.valueOf(i12)});
            return;
        }
        try {
            if (w0()) {
                return;
            }
            this.f73692d.startJump(baseConfigItem, event, str, i12);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_startJump", th2);
        }
    }

    public final BizConfig E(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1762516979")) {
            return (BizConfig) iSurgeon.surgeon$dispatch("-1762516979", new Object[]{this, str});
        }
        try {
            if (w0()) {
                return null;
            }
            return this.f73692d.getLMBizConfig(str);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_getLMBizConfig", th2);
            return null;
        }
    }

    public final boolean E0(BaseConfigItem baseConfigItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2078502034")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2078502034", new Object[]{this, baseConfigItem})).booleanValue();
        }
        try {
            if (w0()) {
                return false;
            }
            return this.f73692d.updateConfigFrequencyInfo(baseConfigItem);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_updateConfigFrequencyInfo", th2);
            return false;
        }
    }

    public final List<String> F() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-176712128")) {
            return (List) iSurgeon.surgeon$dispatch("-176712128", new Object[]{this});
        }
        try {
            return w0() ? new ArrayList() : this.f73692d.getMockCheckedIndexIDs();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_getMockCheckedIndexIDs", th2);
            return new ArrayList();
        }
    }

    public final void F0(String str, String str2, String str3, String str4, String str5, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1652575712")) {
            iSurgeon.surgeon$dispatch("-1652575712", new Object[]{this, str, str2, str3, str4, str5, Boolean.valueOf(z12)});
            return;
        }
        try {
            if (w0()) {
                return;
            }
            this.f73692d.updateCurPageInfo(str, str2, str3, str4, str5, z12);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_updateCurPageInfo", th2);
        }
    }

    public final String G() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1629656908")) {
            return (String) iSurgeon.surgeon$dispatch("1629656908", new Object[]{this});
        }
        try {
            return w0() ? "" : this.f73692d.getMockConfig();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_getMockConfig", th2);
            return "";
        }
    }

    public final void G0(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1687579398")) {
            iSurgeon.surgeon$dispatch("-1687579398", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        try {
            if (w0()) {
                return;
            }
            this.f73692d.updateIsCurActivityMainProcess(z12);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_updateIsCurActivityMainProcess", th2);
        }
    }

    public final String H() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1016955948")) {
            return (String) iSurgeon.surgeon$dispatch("-1016955948", new Object[]{this});
        }
        try {
            return w0() ? "" : this.f73692d.getMockConfigJson();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_getMockConfigJson", th2);
            return "";
        }
    }

    public final void H0(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1234299184")) {
            iSurgeon.surgeon$dispatch("1234299184", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        try {
            if (w0()) {
                return;
            }
            this.f73692d.updateIsPreActivityFinishing(z12);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_updateIsPreActivityFinishing", th2);
        }
    }

    public final String I() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1680524669")) {
            return (String) iSurgeon.surgeon$dispatch("-1680524669", new Object[]{this});
        }
        try {
            return w0() ? "" : this.f73692d.getMockParamData();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_getMockParamData", th2);
            return "";
        }
    }

    public final void I0(String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "541639469")) {
            iSurgeon.surgeon$dispatch("541639469", new Object[]{this, str, str2, str3});
            return;
        }
        try {
            if (w0()) {
                return;
            }
            this.f73692d.updateJumpInfo(str, str2, str3);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_updateJumpInfo", th2);
        }
    }

    public final String J() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-196699416")) {
            return (String) iSurgeon.surgeon$dispatch("-196699416", new Object[]{this});
        }
        try {
            return w0() ? "" : this.f73692d.getObserveCurConfigVersion();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_getObserveCurConfigVersion", th2);
            return "";
        }
    }

    public final void J0(BaseConfigItem baseConfigItem, Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1165196756")) {
            iSurgeon.surgeon$dispatch("-1165196756", new Object[]{this, baseConfigItem, event});
            return;
        }
        try {
            if (w0()) {
                return;
            }
            this.f73692d.updatePageFreq(baseConfigItem, event);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_updatePageFreq", th2);
        }
    }

    public final List<String> K() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-742118915")) {
            return (List) iSurgeon.surgeon$dispatch("-742118915", new Object[]{this});
        }
        try {
            return w0() ? new ArrayList() : this.f73692d.getObserveCurrentBlackList();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_getObserveCurrentBlackList", th2);
            return new ArrayList();
        }
    }

    public final List<String> L() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1731038272")) {
            return (List) iSurgeon.surgeon$dispatch("-1731038272", new Object[]{this});
        }
        try {
            return w0() ? new ArrayList() : this.f73692d.getObserveCurrentConfigSet();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_getObserveCurrentConfigSet", th2);
            return new ArrayList();
        }
    }

    public final List<BaseConfigItem> M() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2044234466")) {
            return (List) iSurgeon.surgeon$dispatch("2044234466", new Object[]{this});
        }
        try {
            return w0() ? new ArrayList() : this.f73692d.getPageIncrementCurrentConfigItems();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_getPageIncrementCurrentConfigItems", th2);
            return new ArrayList();
        }
    }

    public final List<BaseConfigItem> N() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-394040049")) {
            return (List) iSurgeon.surgeon$dispatch("-394040049", new Object[]{this});
        }
        try {
            return w0() ? new ArrayList() : this.f73692d.getPageObserveCurrentConfigItems();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_getPageObserveCurrentConfigItems", th2);
            return new ArrayList();
        }
    }

    public final Map<String, Boolean> O() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "699669577")) {
            return (Map) iSurgeon.surgeon$dispatch("699669577", new Object[]{this});
        }
        HashMap map = new HashMap();
        try {
            return w0() ? map : this.f73692d.getPercentEnableInfo();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_getPercentEnableInfo", th2);
            return map;
        }
    }

    public final long P() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1071321621")) {
            return ((Long) iSurgeon.surgeon$dispatch("-1071321621", new Object[]{this})).longValue();
        }
        try {
            if (w0()) {
                return 0L;
            }
            return this.f73692d.getPersistentTimeTravelSec();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_getPersistentTimeTravelSec", th2);
            return 0L;
        }
    }

    public final int Q(String str, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "20670208")) {
            return ((Integer) iSurgeon.surgeon$dispatch("20670208", new Object[]{this, str, Integer.valueOf(i12)})).intValue();
        }
        try {
            if (w0()) {
                return 0;
            }
            return this.f73692d.getPopCountsFor(str, i12);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_getPopCountsFor", th2);
            return 0;
        }
    }

    public final Map R(List<BaseConfigItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "133055821")) {
            return (Map) iSurgeon.surgeon$dispatch("133055821", new Object[]{this, list});
        }
        try {
            return w0() ? new HashMap() : this.f73692d.getPopCountsInfo(list);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_getPopCountsInfo", th2);
            return new HashMap();
        }
    }

    public final String S(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1662553206")) {
            return (String) iSurgeon.surgeon$dispatch("-1662553206", new Object[]{this, str});
        }
        try {
            return w0() ? "" : this.f73692d.getPreFragmentName(str);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_getPreFragmentName", th2);
            return "";
        }
    }

    public final long T() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1445785460")) {
            return ((Long) iSurgeon.surgeon$dispatch("1445785460", new Object[]{this})).longValue();
        }
        try {
            if (w0()) {
                return 0L;
            }
            return this.f73692d.getTimeTravelSec();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_getTimeTravelSec", th2);
            return 0L;
        }
    }

    public final List<Event> U() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "466244065")) {
            return (List) iSurgeon.surgeon$dispatch("466244065", new Object[]{this});
        }
        try {
            return w0() ? new ArrayList() : this.f73692d.getPageTriggerCurrentEvents();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_getTriggerCurrentEvents", th2);
            return new ArrayList();
        }
    }

    public final List<FutureEvent> V() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1105700881")) {
            return (List) iSurgeon.surgeon$dispatch("1105700881", new Object[]{this});
        }
        try {
            return w0() ? new ArrayList() : this.f73692d.getPageTriggerFutureEvents();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_getTriggerFutureEvents", th2);
            return new ArrayList();
        }
    }

    public final int W(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-187241664")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-187241664", new Object[]{this, str})).intValue();
        }
        try {
            if (w0()) {
                return -1;
            }
            return this.f73692d.increasePopCounts(str);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_increasePopCounts", th2);
            return -1;
        }
    }

    public final boolean Y() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-961619799")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-961619799", new Object[]{this})).booleanValue();
        }
        try {
            if (w0()) {
                return false;
            }
            return this.f73692d.isConstraintMocking();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_isConstraintMocking", th2);
            return false;
        }
    }

    public final boolean Z() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-289772089")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-289772089", new Object[]{this})).booleanValue();
        }
        try {
            if (w0()) {
                return false;
            }
            return this.f73692d.isConstraintMockingDone();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_isConstraintMockingDone", th2);
            return false;
        }
    }

    public final void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-331710993")) {
            iSurgeon.surgeon$dispatch("-331710993", new Object[]{this, str});
            return;
        }
        try {
            if (w0()) {
                return;
            }
            this.f73692d.addMockCheckedIndexID(str);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_addMockCheckedIndexID", th2);
        }
    }

    public final boolean a0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1630846604")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1630846604", new Object[]{this})).booleanValue();
        }
        try {
            if (w0()) {
                return false;
            }
            return this.f73692d.isConstraintMockingForceCheck();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_isConstraintMockingForceCheck", th2);
            return false;
        }
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1513739575")) {
            iSurgeon.surgeon$dispatch("-1513739575", new Object[]{this, str});
            return;
        }
        try {
            if (w0()) {
                return;
            }
            this.f73692d.addPageIncrementCurrentConfigId(str);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_addPageIncrementCurrentConfigId", th2);
        }
    }

    public final boolean b0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1744647449")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1744647449", new Object[]{this})).booleanValue();
        }
        try {
            if (w0()) {
                return true;
            }
            return this.f73692d.isCurActivityMainProcess();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_isCurActivityMainProcess", th2);
            return true;
        }
    }

    public final void c(BaseConfigItem baseConfigItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-815909126")) {
            iSurgeon.surgeon$dispatch("-815909126", new Object[]{this, baseConfigItem});
            return;
        }
        try {
            if (w0()) {
                return;
            }
            this.f73692d.addPageIncrementCurrentConfigItem(baseConfigItem);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_addPageIncrementCurrentConfigItem", th2);
        }
    }

    public final boolean c0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-18033077")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-18033077", new Object[]{this})).booleanValue();
        }
        try {
            if (w0()) {
                return false;
            }
            return this.f73692d.isIncrementDirty();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_isIncrementDirty", th2);
            return false;
        }
    }

    public final void d(Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1162635637")) {
            iSurgeon.surgeon$dispatch("-1162635637", new Object[]{this, event});
            return;
        }
        try {
            if (w0()) {
                return;
            }
            this.f73692d.addPageTriggerCurrentEvents(event);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_addTriggerCurrentEvent", th2);
        }
    }

    public final boolean d0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-675571790")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-675571790", new Object[]{this})).booleanValue();
        }
        try {
            if (w0()) {
                return true;
            }
            return this.f73692d.isIncrementEnable();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_isIncrementEnable", th2);
            return true;
        }
    }

    public final void e(FutureEvent futureEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-774045592")) {
            iSurgeon.surgeon$dispatch("-774045592", new Object[]{this, futureEvent});
            return;
        }
        try {
            if (w0()) {
                return;
            }
            this.f73692d.addPageTriggerFutureEvent(futureEvent);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_addTriggerFutureEvent", th2);
        }
    }

    public final boolean e0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1261916252")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1261916252", new Object[]{this})).booleanValue();
        }
        try {
            if (w0()) {
                return true;
            }
            return this.f73692d.isIncrementInitedConfig();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_isIncrementInitedConfig", th2);
            return true;
        }
    }

    public final void f() {
        int i12 = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "534238199")) {
            iSurgeon.surgeon$dispatch("534238199", new Object[]{this});
        } else if (this.f73692d == null && PopLayer.m().A() && this.f73689a.getAndIncrement() <= 2 && this.f73690b.compareAndSet(false, true)) {
            k.p(new s(this, i12));
        }
    }

    public final boolean f0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-169854739")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-169854739", new Object[]{this})).booleanValue();
        }
        try {
            if (w0()) {
                return false;
            }
            return this.f73692d.isIncrementUpdatingConfig();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_isIncrementUpdatingConfig", th2);
            return false;
        }
    }

    public final int g(BaseConfigItem baseConfigItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1558776480")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1558776480", new Object[]{this, baseConfigItem})).intValue();
        }
        try {
            if (w0()) {
                return -1;
            }
            return this.f73692d.checkConfigFrequencyInfo(baseConfigItem);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_checkConfigFrequencyInfo", th2);
            return -1;
        }
    }

    public final boolean g0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-512564091")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-512564091", new Object[]{this})).booleanValue();
        }
        try {
            if (w0()) {
                return false;
            }
            return this.f73692d.isLMConfigUpdating();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_isLMConfigUpdating", th2);
            return false;
        }
    }

    public final boolean h(BaseConfigItem baseConfigItem, Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1847479603")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1847479603", new Object[]{this, baseConfigItem, event})).booleanValue();
        }
        try {
            if (w0()) {
                return true;
            }
            return this.f73692d.checkPageFreq(baseConfigItem, event);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_checkPageFreq", th2);
            return true;
        }
    }

    public final boolean h0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2051082068")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2051082068", new Object[]{this})).booleanValue();
        }
        try {
            if (w0()) {
                return false;
            }
            return this.f73692d.isMocking();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_isMocking", th2);
            return false;
        }
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-707143184")) {
            iSurgeon.surgeon$dispatch("-707143184", new Object[]{this});
            return;
        }
        try {
            if (w0()) {
                return;
            }
            this.f73692d.clearConfigPercentInfo();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_clearConfigPercentInfo", th2);
        }
    }

    public final boolean i0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "694349880")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("694349880", new Object[]{this})).booleanValue();
        }
        try {
            if (w0()) {
                return false;
            }
            return this.f73692d.isObserveDirty();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_isObserveDirty", th2);
            return false;
        }
    }

    public final void j(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1239387555")) {
            iSurgeon.surgeon$dispatch("1239387555", new Object[]{this, str});
            return;
        }
        try {
            if (w0()) {
                return;
            }
            this.f73692d.clearKeyCodeMap(str);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_clearKeyCodeMap", th2);
        }
    }

    public final boolean j0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2076968544")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2076968544", new Object[]{this})).booleanValue();
        }
        try {
            if (w0()) {
                return false;
            }
            return this.f73692d.isObserveUpdatingConfig();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_isObserveUpdatingConfig", th2);
            return false;
        }
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "895387797")) {
            iSurgeon.surgeon$dispatch("895387797", new Object[]{this});
            return;
        }
        try {
            if (w0()) {
                return;
            }
            this.f73692d.clearMockCheckInfo();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_clearMockCheckInfo", th2);
        }
    }

    public final boolean k0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1166487779")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1166487779", new Object[]{this})).booleanValue();
        }
        try {
            if (w0()) {
                return false;
            }
            return this.f73692d.isPersistentMocking();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_isPersistentMocking", th2);
            return false;
        }
    }

    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1044478460")) {
            iSurgeon.surgeon$dispatch("-1044478460", new Object[]{this});
            return;
        }
        try {
            if (w0()) {
                return;
            }
            this.f73692d.clearPageIncrementCurrentConfigIds();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_clearPageIncrementCurrentConfigIds", th2);
        }
    }

    public final boolean l0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2084702671")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2084702671", new Object[]{this})).booleanValue();
        }
        try {
            if (w0()) {
                return false;
            }
            return this.f73692d.isPreActivityFinishing();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_isPreActivityFinishing", th2);
            return false;
        }
    }

    public final void m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2036186564")) {
            iSurgeon.surgeon$dispatch("-2036186564", new Object[]{this});
            return;
        }
        try {
            if (w0()) {
                return;
            }
            this.f73692d.clearPageIncrementCurrentConfigItems();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_clearPageIncrementCurrentConfigItems", th2);
        }
    }

    public final void m0(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1768970170")) {
            iSurgeon.surgeon$dispatch("-1768970170", new Object[]{this, str});
            return;
        }
        try {
            if (w0()) {
                return;
            }
            this.f73692d.onJumpPagePause(str);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_onJumpPagePause", th2);
        }
    }

    public final void n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "513548908")) {
            iSurgeon.surgeon$dispatch("513548908", new Object[]{this});
            return;
        }
        try {
            if (w0()) {
                return;
            }
            this.f73692d.clearPopCounts();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_clearPopCounts", th2);
        }
    }

    public final void n0(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "76538133")) {
            iSurgeon.surgeon$dispatch("76538133", new Object[]{this, str});
            return;
        }
        try {
            if (w0()) {
                return;
            }
            this.f73692d.onJumpPageResume(str);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_onJumpPageResume", th2);
        }
    }

    public final void o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1366980977")) {
            iSurgeon.surgeon$dispatch("-1366980977", new Object[]{this});
            return;
        }
        try {
            if (w0()) {
                return;
            }
            this.f73692d.clearPageTriggerCurrentEvents();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_clearTriggerCurrentEvents", th2);
        }
    }

    public final void o0(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1687312059")) {
            iSurgeon.surgeon$dispatch("1687312059", new Object[]{this, str});
            return;
        }
        try {
            if (w0()) {
                return;
            }
            this.f73692d.putConfigMockData(str);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_putConfigMockData", th2);
        }
    }

    public final void p(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1764714306")) {
            iSurgeon.surgeon$dispatch("1764714306", new Object[]{this, str});
            return;
        }
        try {
            if (w0()) {
                return;
            }
            this.f73692d.finishPop(str);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_finishPop", th2);
        }
    }

    public final void p0(List<BaseConfigItem> list, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1160395167")) {
            iSurgeon.surgeon$dispatch("1160395167", new Object[]{this, list, Boolean.valueOf(z12)});
            return;
        }
        try {
            if (w0()) {
                return;
            }
            this.f73692d.putConfigPercentEnableFor(list, z12);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_putConfigPercentEnableFor", th2);
        }
    }

    public final Map q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1467533699")) {
            return (Map) iSurgeon.surgeon$dispatch("-1467533699", new Object[]{this});
        }
        try {
            return w0() ? new HashMap() : this.f73692d.getAllCurrentConfigMap();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_getAllCurrentConfigMap", th2);
            return new HashMap();
        }
    }

    public final void q0(List<BaseConfigItem> list, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-525863611")) {
            iSurgeon.surgeon$dispatch("-525863611", new Object[]{this, list, Boolean.valueOf(z12)});
            return;
        }
        try {
            if (w0()) {
                return;
            }
            this.f73692d.putFrequencyInfos(list, z12);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_putFrequencyInfos", th2);
        }
    }

    public final Map r() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-12464182")) {
            return (Map) iSurgeon.surgeon$dispatch("-12464182", new Object[]{this});
        }
        try {
            return w0() ? new HashMap() : this.f73692d.getAllMockData();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_getAllMockData", th2);
            return new HashMap();
        }
    }

    public final void r0(List<BaseConfigItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1874694401")) {
            iSurgeon.surgeon$dispatch("1874694401", new Object[]{this, list});
            return;
        }
        try {
            if (w0()) {
                return;
            }
            this.f73692d.putIncrementalConfigs(list);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_putIncrementalConfigs", th2);
        }
    }

    public final Map s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-647778666")) {
            return (Map) iSurgeon.surgeon$dispatch("-647778666", new Object[]{this});
        }
        try {
            return w0() ? new HashMap() : this.f73692d.getAllPopCountData();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_getAllPopCountData", th2);
            return new HashMap();
        }
    }

    public final void s0(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-544630700")) {
            iSurgeon.surgeon$dispatch("-544630700", new Object[]{this, Long.valueOf(j12)});
            return;
        }
        try {
            if (w0()) {
                return;
            }
            this.f73692d.putPersistentTimeTravelSec(j12);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_putPersistentTimeTravelSec89", th2);
        }
    }

    public final String t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2091970582")) {
            return (String) iSurgeon.surgeon$dispatch("2091970582", new Object[]{this});
        }
        try {
            return w0() ? "" : this.f73692d.getPersistentMockData();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_getConfigMockData", th2);
            return "";
        }
    }

    public final void t0(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1172194468")) {
            iSurgeon.surgeon$dispatch("1172194468", new Object[]{this, str});
            return;
        }
        try {
            if (w0()) {
                return;
            }
            this.f73692d.removePageIncrementCurrentConfigId(str);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_removePageIncrementCurrentConfigId", th2);
        }
    }

    public final boolean u(String str, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "932957920")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("932957920", new Object[]{this, str, Integer.valueOf(i12)})).booleanValue();
        }
        try {
            if (w0()) {
                return true;
            }
            return this.f73692d.getConfigPercentEnableFor(str, i12);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_getConfigPercentEnableFor", th2);
            return true;
        }
    }

    public final void u0(BaseConfigItem baseConfigItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-422665665")) {
            iSurgeon.surgeon$dispatch("-422665665", new Object[]{this, baseConfigItem});
            return;
        }
        try {
            if (w0()) {
                return;
            }
            this.f73692d.removePageIncrementCurrentConfigItem(baseConfigItem);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_removePageIncrementCurrentConfigItem", th2);
        }
    }

    public final String v() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1681645331")) {
            return (String) iSurgeon.surgeon$dispatch("1681645331", new Object[]{this});
        }
        try {
            return w0() ? "" : this.f73692d.getCurActivityInfo();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_getCurActivityInfo", th2);
            return "";
        }
    }

    public final void v0(FutureEvent futureEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "43914179")) {
            iSurgeon.surgeon$dispatch("43914179", new Object[]{this, futureEvent});
            return;
        }
        try {
            if (w0()) {
                return;
            }
            this.f73692d.removePageTriggerFutureEvent(futureEvent);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_removeTriggerFutureEvent", th2);
        }
    }

    public final String w() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1969589539")) {
            return (String) iSurgeon.surgeon$dispatch("-1969589539", new Object[]{this});
        }
        try {
            return w0() ? "" : this.f73692d.getCurActivityKeyCode();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_getCurActivityKeyCode", th2);
            return "";
        }
    }

    public final boolean w0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "250776533")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("250776533", new Object[]{this})).booleanValue();
        }
        if (this.f73692d != null) {
            return false;
        }
        f();
        return this.f73692d == null;
    }

    public final String x() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1105911985")) {
            return (String) iSurgeon.surgeon$dispatch("1105911985", new Object[]{this});
        }
        try {
            return w0() ? "" : this.f73692d.getCurFragmentName();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_getCurFragmentName", th2);
            return "";
        }
    }

    public final void x0(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2014854586")) {
            iSurgeon.surgeon$dispatch("-2014854586", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        try {
            if (w0()) {
                return;
            }
            this.f73692d.setIsPageIncrementDirty(z12);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_setIsDirty", th2);
        }
    }

    public final String y() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "986543212")) {
            return (String) iSurgeon.surgeon$dispatch("986543212", new Object[]{this});
        }
        try {
            return w0() ? "" : this.f73692d.getCurKeyCode();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_getCurKeyCode", th2);
            return "";
        }
    }

    public final void y0(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1074547673")) {
            iSurgeon.surgeon$dispatch("-1074547673", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        try {
            if (w0()) {
                return;
            }
            this.f73692d.setIsPageIncrementInitConfigTaskUpdating(z12);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_setIsInitConfigTaskUpdating", th2);
        }
    }

    public final String z() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "214999916")) {
            return (String) iSurgeon.surgeon$dispatch("214999916", new Object[]{this});
        }
        try {
            return w0() ? "" : this.f73692d.getCurUri();
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_getCurUri", th2);
            return "";
        }
    }

    public final void z0(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-819665922")) {
            iSurgeon.surgeon$dispatch("-819665922", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        try {
            if (w0()) {
                return;
            }
            this.f73692d.setIsPageIncrementInitConfigTaskUpdating(z12);
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopAidlInfoManager_setIsUpdateTaskUpdating", th2);
        }
    }
}
