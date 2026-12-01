package com.aliexpress.w.service;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import com.taobao.agoo.control.data.BaseDO;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0002\u0011\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/aliexpress/w/service/WalletSchemaBridgeActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "", "requestCode", BaseDO.JSON_ERRORCODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Companion", "a", "b", "module-w-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class WalletSchemaBridgeActivity extends AppCompatActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int REQUEST_KYC = 100;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41052a = -1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f41051b = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final LinkedHashMap f41054b = new LinkedHashMap();

        public final int a(@NotNull we1.a.InterfaceC1036a interfaceC1036a) {
            int i12;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1002288699")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1002288699", new Object[]{this, interfaceC1036a})).intValue();
            }
            synchronized (this) {
                i12 = this.f41053a;
                this.f41053a = 1 + i12;
                this.f41054b.put(Integer.valueOf(i12), interfaceC1036a);
            }
            return i12;
        }

        @Nullable
        public final we1.a.InterfaceC1036a b(int i12) {
            we1.a.InterfaceC1036a interfaceC1036a;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1989528200")) {
                return (we1.a.InterfaceC1036a) iSurgeon.surgeon$dispatch("1989528200", new Object[]{this, Integer.valueOf(i12)});
            }
            synchronized (this) {
                interfaceC1036a = (we1.a.InterfaceC1036a) this.f41054b.remove(Integer.valueOf(i12));
            }
            return interfaceC1036a;
        }
    }

    /* JADX INFO: renamed from: com.aliexpress.w.service.WalletSchemaBridgeActivity$b, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(@NotNull Context context, @Nullable Map map, @Nullable we1.a.InterfaceC1036a interfaceC1036a) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1894114537")) {
                iSurgeon.surgeon$dispatch("1894114537", new Object[]{this, context, 100, map, interfaceC1036a});
                return;
            }
            i.g(context, "context");
            Intent intent = new Intent(context, (Class<?>) WalletSchemaBridgeActivity.class);
            for (Map.Entry entry : map.entrySet()) {
                intent.putExtra((String) entry.getKey(), (String) entry.getValue());
            }
            intent.putExtra("request@key", 100);
            intent.putExtra("callback@key", WalletSchemaBridgeActivity.f41051b.a(interfaceC1036a));
            l lVar = l.f58020a;
            context.startActivity(intent);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.p003activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        we1.a.InterfaceC1036a interfaceC1036aB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "286102565")) {
            iSurgeon.surgeon$dispatch("286102565", new Object[]{this, Integer.valueOf(requestCode), Integer.valueOf(resultCode), data});
            return;
        }
        if (this.f41052a >= 0) {
            a aVar = f41051b;
            synchronized (aVar) {
                interfaceC1036aB = aVar.b(this.f41052a);
            }
        } else {
            interfaceC1036aB = null;
        }
        if (interfaceC1036aB != null) {
            if (requestCode == 100) {
                Serializable serializableExtra = data == null ? null : data.getSerializableExtra("data");
                interfaceC1036aB.onResult(resultCode, serializableExtra instanceof HashMap ? (HashMap) serializableExtra : null);
            } else {
                super.onActivityResult(requestCode, resultCode, data);
            }
        }
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.p003activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1050275908")) {
            iSurgeon.surgeon$dispatch("-1050275908", new Object[]{this, savedInstanceState});
            return;
        }
        Intent intent = getIntent();
        if (intent != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1289229658")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1289229658", new Object[]{this, intent})).booleanValue();
            } else if (intent.getIntExtra("request@key", -1) != -1) {
                this.f41052a = intent.getIntExtra("callback@key", this.f41052a);
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1992086193")) {
                    iSurgeon3.surgeon$dispatch("1992086193", new Object[]{this, intent});
                } else if (intent.getIntExtra("request@key", -1) == 100) {
                    Nav.d(this).C(intent.getExtras()).c(100).z("https://m.aliexpress.com/app/w/kyc.htm");
                }
                zBooleanValue = false;
            }
        }
        super.onCreate(savedInstanceState);
        if (zBooleanValue) {
            finish();
        }
    }
}
