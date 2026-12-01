package com.aliexpress.android.aeflash.monitor.ui;

import android.view.View;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e extends g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String h = "TextViewAnalyzer";

    @Override // com.aliexpress.android.aeflash.monitor.ui.g
    public final void p(@NotNull final View view) {
        final CharSequence string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1219182456")) {
            iSurgeon.surgeon$dispatch("1219182456", new Object[]{this, view});
            return;
        }
        i.f(view, "view");
        super.p(view);
        if (view instanceof TextView) {
            com.aliexpress.android.aeflash.utils.b.c(new kv1.a<l>() { // from class: com.aliexpress.android.aeflash.monitor.ui.TextViewAnalyzer$analysis$text$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m193invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m193invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1762982112")) {
                        iSurgeon2.surgeon$dispatch("1762982112", new Object[]{this});
                    } else {
                        com.aliexpress.android.aeflash.utils.e.a.a("SREFlash", i.l(((TextView) view).getText(), "TextViewAnalyzer is Working and Text is "));
                    }
                }
            });
            string = ((TextView) view).getText();
        } else if ("WXTextView".equals(view.getClass().getSimpleName())) {
            try {
                final Object objInvoke = view.getClass().getMethod("getText", new Class[0]).invoke(view, new Object[0]);
                if (objInvoke == null) {
                    objInvoke = InitSecurityBridge.BLANK_STRING;
                }
                com.aliexpress.android.aeflash.utils.b.c(new kv1.a<l>() { // from class: com.aliexpress.android.aeflash.monitor.ui.TextViewAnalyzer$analysis$text$2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m194invoke();
                        return l.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m194invoke() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1892064831")) {
                            iSurgeon2.surgeon$dispatch("1892064831", new Object[]{this});
                        } else {
                            com.aliexpress.android.aeflash.utils.e.a.a(this.this$0.h, i.l(objInvoke, "TextViewAnalyzer is Working and WXText is "));
                        }
                    }
                });
                string = objInvoke.toString();
            } catch (Throwable th) {
                th.printStackTrace();
                string = InitSecurityBridge.BLANK_STRING;
            }
        } else {
            string = InitSecurityBridge.BLANK_STRING;
        }
        String string2 = string.toString();
        if (!com.aliexpress.android.aeflash.config.d.a.a(string2)) {
            m(e() + 1);
            return;
        }
        j(true);
        o(true);
        i(a() + 1);
        d().add(UIAnalyzerError.DEFAULT_ERROR_PAGE);
        k(i.l(string2, "df_e: "));
        com.aliexpress.android.aeflash.utils.b.c(new kv1.a<l>() { // from class: com.aliexpress.android.aeflash.monitor.ui.TextViewAnalyzer$analysis$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m192invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m192invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1459203667")) {
                    iSurgeon2.surgeon$dispatch("-1459203667", new Object[]{this});
                } else {
                    com.aliexpress.android.aeflash.utils.e.a.a("TextView", i.l(string, "HasError "));
                }
            }
        });
    }

    @Override // com.aliexpress.android.aeflash.monitor.ui.g
    public final boolean q(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1542751014")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1542751014", new Object[]{this, view})).booleanValue();
        }
        i.f(view, "view");
        return (view instanceof TextView) || "WXTextView".equals(view.getClass().getSimpleName());
    }

    @Override // com.aliexpress.android.aeflash.monitor.ui.g
    @NotNull
    public final f r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1830674342") ? (f) iSurgeon.surgeon$dispatch("-1830674342", new Object[]{this}) : this;
    }
}
