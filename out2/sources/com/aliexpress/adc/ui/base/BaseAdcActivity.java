package com.aliexpress.adc.ui.base;

import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.module.webview.PageLayerManager;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.l;
import kotlin.text.t;
import l2.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\u0003J)\u0010\u0010\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/aliexpress/adc/ui/base/BaseAdcActivity;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "needMaxStackSizeControl", "()Z", InitSecurityBridge.BLANK_STRING, "getMaxStackSize", "()I", "Lkotlin/l;", "onDestroy", "requestCode", "resultCode", "Landroid/content/Intent;", AHEWrapperView.DATA, "onActivityResult", "(IILandroid/content/Intent;)V", "Companion", "a", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseAdcActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseAdcActivity.kt\ncom/aliexpress/adc/ui/base/BaseAdcActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,68:1\n1747#2,3:69\n*S KotlinDebug\n*F\n+ 1 BaseAdcActivity.kt\ncom/aliexpress/adc/ui/base/BaseAdcActivity\n*L\n53#1:69,3\n*E\n"})
public class BaseAdcActivity extends AEBasicActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String EXTRA_DESTROY_PAGE_URI = "extra_destroy_page_uri";

    @NotNull
    public static final String H5_PAGE_ON_DESTROY_BROADCAST_ACTION = "H5_PAGE_ON_DESTROY_BROADCAST_ACTION";

    public int getMaxStackSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-314506788")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-314506788", new Object[]{this})).intValue();
        }
        AdcConfigManager adcConfigManager = AdcConfigManager.a;
        return (adcConfigManager.e("enable_temp_page_layer_stack", true) && PageLayerManager.f()) ? PageLayerManager.h() + 2 : adcConfigManager.f(2, "maxStackSize");
    }

    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public boolean needMaxStackSizeControl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2036645414") ? ((Boolean) iSurgeon.surgeon$dispatch("2036645414", new Object[]{this})).booleanValue() : AdcConfigManager.a.e("enableAdcMMControl", true);
    }

    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1092493928")) {
            iSurgeon.surgeon$dispatch("-1092493928", new Object[]{this, Integer.valueOf(requestCode), Integer.valueOf(resultCode), data});
            return;
        }
        super.onActivityResult(requestCode, resultCode, data);
        Fragment fragmentA = getSupportFragmentManager().A(2131361951);
        if (fragmentA == null) {
            return;
        }
        fragmentA.onActivityResult(requestCode, resultCode, data);
    }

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
    public void onDestroy() {
        String host;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1390211113")) {
            iSurgeon.surgeon$dispatch("1390211113", new Object[]{this});
            return;
        }
        super.onDestroy();
        try {
            Intent intent = getIntent();
            Uri data = intent != null ? intent.getData() : null;
            if (data == null) {
                return;
            }
            List<String> listJ = AdcConfigManager.a.j("send_destroy_event_page_list", r.g(new String[]{"www.aliexpress.com/p/minor-protection/index.html", "pre-fn.aliexpress.com/fetch/dd-render/index"}));
            if (!listJ.isEmpty() && (host = data.getHost()) != null) {
                String path = data.getPath();
                if (path == null) {
                    path = InitSecurityBridge.BLANK_STRING;
                }
                String strConcat = host.concat(path);
                List<String> list = listJ;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (t.t(strConcat, (String) it.next(), false)) {
                            Intent intent2 = new Intent(H5_PAGE_ON_DESTROY_BROADCAST_ACTION);
                            intent2.putExtra(EXTRA_DESTROY_PAGE_URI, data.toString());
                            a.b(com.aidc.immortal.a.a).d(intent2);
                            break;
                        }
                    }
                }
                Result.constructor-impl(l.a);
            }
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
