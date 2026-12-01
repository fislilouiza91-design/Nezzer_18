package com.aliexpress.w.library.page.open.fragment;

import android.view.View;
import androidx.lifecycle.e0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.core.common.ContentLoadingFrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.w.library.page.open.bean.ButtonItem;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.bean.OpenWalletResultPageData;
import com.aliexpress.w.library.page.open.vm.p;
import com.aliexpress.w.library.widget.OpenWalletPageBar;
import hd1.z;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/w/library/page/open/fragment/OpenWalletResultFragment;", "Lcom/aliexpress/w/library/page/open/fragment/OpenWalletCommonPageFragment;", "<init>", "()V", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class OpenWalletResultFragment extends OpenWalletCommonPageFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a r = new a();
    public z n;
    public p o;

    @NotNull
    public final LinkedHashMap p = new LinkedHashMap();

    @Nullable
    public OpenWalletResultPageData q;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final OpenWalletResultFragment a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1705412141") ? (OpenWalletResultFragment) iSurgeon.surgeon$dispatch("1705412141", new Object[]{this}) : new OpenWalletResultFragment();
        }
    }

    public static void n3(OpenWalletResultFragment openWalletResultFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2040344125")) {
            iSurgeon.surgeon$dispatch("2040344125", new Object[]{openWalletResultFragment, view});
            return;
        }
        kotlin.jvm.internal.i.f(openWalletResultFragment, "this$0");
        kotlin.jvm.internal.i.e(view, "it");
        openWalletResultFragment.m3(view);
        p pVar = openWalletResultFragment.o;
        if (pVar == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        e0<Map<String, String>> e0VarO0 = pVar.O0();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("currentPage", openWalletResultFragment.f3());
        e0VarO0.m(linkedHashMap);
        gd1.a.a(openWalletResultFragment.getPage(), "retry_click", ke.i.j(openWalletResultFragment, openWalletResultFragment.getSPM_B(), "page_cpf_validate_result_retry", "cpf_validate_result_retry_click"), openWalletResultFragment.p);
    }

    public static void o3(OpenWalletResultFragment openWalletResultFragment, com.alibaba.arch.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-270254104")) {
            iSurgeon.surgeon$dispatch("-270254104", new Object[]{openWalletResultFragment, iVar});
            return;
        }
        kotlin.jvm.internal.i.f(openWalletResultFragment, "this$0");
        boolean zA = iVar.a.a();
        com.alibaba.arch.h hVar = iVar.a;
        if (zA) {
            String message = hVar.b;
            if (message == null) {
                Throwable th = hVar.c;
                message = th != null ? th.getMessage() : null;
            }
            openWalletResultFragment.R2(message, null);
            openWalletResultFragment.showLoading(false);
            return;
        }
        if (kotlin.jvm.internal.i.a(hVar, com.alibaba.arch.h.e)) {
            openWalletResultFragment.showLoading(true);
            return;
        }
        if (kotlin.jvm.internal.i.a(hVar, com.alibaba.arch.h.d)) {
            openWalletResultFragment.showLoading(false);
            OpenWalletData openWalletData = (OpenWalletData) iVar.b;
            if (openWalletData != null) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-124977184")) {
                    iSurgeon2.surgeon$dispatch("-124977184", new Object[]{openWalletResultFragment, openWalletData});
                    return;
                }
                openWalletResultFragment.M2(openWalletData);
                int status = openWalletData.getStatus();
                if (status == 1) {
                    openWalletResultFragment.P2(openWalletData.getMessage(), openWalletData.getEvent() == 1);
                } else if (status != 2) {
                    openWalletResultFragment.K2().O0().j(openWalletData);
                } else {
                    openWalletResultFragment.R2(openWalletData.getMessage(), null);
                }
            }
        }
    }

    public static void p3(OpenWalletResultFragment openWalletResultFragment, View view) {
        ButtonItem goToButton;
        String url;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "273326145")) {
            iSurgeon.surgeon$dispatch("273326145", new Object[]{openWalletResultFragment, view});
            return;
        }
        kotlin.jvm.internal.i.f(openWalletResultFragment, "this$0");
        gd1.a.a(openWalletResultFragment.getPage(), "back_click", ke.i.j(openWalletResultFragment, openWalletResultFragment.getSPM_B(), "page_cpf_validate_result_back", "cpf_validate_result_back_click"), openWalletResultFragment.p);
        OpenWalletResultPageData openWalletResultPageData = openWalletResultFragment.q;
        if (openWalletResultPageData != null && (goToButton = openWalletResultPageData.getGoToButton()) != null && (url = goToButton.getUrl()) != null) {
            Nav.d(openWalletResultFragment.getContext()).z(url);
        }
        openWalletResultFragment.finishActivity();
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final void E2(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1023857568")) {
            iSurgeon.surgeon$dispatch("-1023857568", new Object[]{this, view});
            return;
        }
        z zVarA = z.a(view);
        kotlin.jvm.internal.i.e(zVarA, "bind(root)");
        this.n = zVarA;
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final int F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1634308686")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1634308686", new Object[]{this})).intValue();
        }
        return 2131560059;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0134  */
    /* JADX WARN: Code duplicated, block: B:103:0x013d  */
    /* JADX WARN: Code duplicated, block: B:134:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:136:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00de  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:80:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:81:0x0101  */
    /* JADX WARN: Code duplicated, block: B:83:0x0105  */
    /* JADX WARN: Code duplicated, block: B:85:0x0109  */
    /* JADX WARN: Code duplicated, block: B:87:0x010d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0112  */
    /* JADX WARN: Code duplicated, block: B:90:0x0115  */
    /* JADX WARN: Code duplicated, block: B:92:0x0119  */
    /* JADX WARN: Code duplicated, block: B:94:0x0122  */
    /* JADX WARN: Code duplicated, block: B:95:0x0128  */
    /* JADX WARN: Code duplicated, block: B:97:0x012c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0130  */
    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment, com.aliexpress.w.library.page.open.fragment.OpenWalletBaseFragment, com.aliexpress.w.library.page.base.BaseFragment
    public final void H2() {
        OpenWalletResultPageData openWalletResultPageData;
        ButtonItem goToButton;
        OpenWalletResultPageData openWalletResultPageData2;
        ButtonItem goToButton2;
        z zVar;
        z zVar2;
        z zVar3;
        z zVar4;
        OpenWalletResultPageData openWalletResultPageData3;
        ButtonItem tryAgainButton;
        z zVar5;
        z zVar6;
        ButtonItem tryAgainButton2;
        String buttonText;
        ButtonItem goToButton3;
        String buttonText2;
        String iconUrl;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1345931302")) {
            iSurgeon.surgeon$dispatch("-1345931302", new Object[]{this});
            return;
        }
        super.H2();
        this.o = id1.a.e(this);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "467900709")) {
            iSurgeon2.surgeon$dispatch("467900709", new Object[]{this});
        } else if (this.q != null) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-226878574")) {
                iSurgeon3.surgeon$dispatch("-226878574", new Object[]{this});
            } else {
                OpenWalletResultPageData openWalletResultPageData4 = this.q;
                if (openWalletResultPageData4 != null && (iconUrl = openWalletResultPageData4.getIconUrl()) != null) {
                    z zVar7 = this.n;
                    if (zVar7 == null) {
                        kotlin.jvm.internal.i.o("mBinding");
                        throw null;
                    }
                    zVar7.a.load(iconUrl);
                }
                OpenWalletResultPageData openWalletResultPageData5 = this.q;
                if (openWalletResultPageData5 != null && (goToButton3 = openWalletResultPageData5.getGoToButton()) != null && (buttonText2 = goToButton3.getButtonText()) != null) {
                    z zVar8 = this.n;
                    if (zVar8 == null) {
                        kotlin.jvm.internal.i.o("mBinding");
                        throw null;
                    }
                    zVar8.d.setText(buttonText2);
                }
                OpenWalletResultPageData openWalletResultPageData6 = this.q;
                if (openWalletResultPageData6 != null && (tryAgainButton2 = openWalletResultPageData6.getTryAgainButton()) != null && (buttonText = tryAgainButton2.getButtonText()) != null) {
                    z zVar9 = this.n;
                    if (zVar9 == null) {
                        kotlin.jvm.internal.i.o("mBinding");
                        throw null;
                    }
                    zVar9.g.setText(buttonText);
                }
                OpenWalletResultPageData openWalletResultPageData7 = this.q;
                if ((openWalletResultPageData7 != null ? openWalletResultPageData7.getGoToButton() : null) == null) {
                    openWalletResultPageData = this.q;
                    if (openWalletResultPageData != null) {
                        goToButton = openWalletResultPageData.getGoToButton();
                    } else {
                        goToButton = null;
                    }
                    if (goToButton != null) {
                        openWalletResultPageData2 = this.q;
                        if (openWalletResultPageData2 != null) {
                            goToButton2 = openWalletResultPageData2.getGoToButton();
                        } else {
                            goToButton2 = null;
                        }
                        if (goToButton2 == null) {
                            zVar3 = this.n;
                            if (zVar3 != null) {
                                kotlin.jvm.internal.i.o("mBinding");
                                throw null;
                            }
                            zVar3.d.setVisibility(4);
                            zVar4 = this.n;
                            if (zVar4 != null) {
                                kotlin.jvm.internal.i.o("mBinding");
                                throw null;
                            }
                            zVar4.g.setVisibility(0);
                        } else {
                            zVar = this.n;
                            if (zVar != null) {
                                kotlin.jvm.internal.i.o("mBinding");
                                throw null;
                            }
                            zVar.d.setVisibility(0);
                            zVar2 = this.n;
                            if (zVar2 != null) {
                                kotlin.jvm.internal.i.o("mBinding");
                                throw null;
                            }
                            zVar2.g.setVisibility(4);
                        }
                    } else {
                        openWalletResultPageData3 = this.q;
                        if (openWalletResultPageData3 != null) {
                            tryAgainButton = openWalletResultPageData3.getTryAgainButton();
                        } else {
                            tryAgainButton = null;
                        }
                        if (tryAgainButton == null) {
                            zVar5 = this.n;
                            if (zVar5 != null) {
                                kotlin.jvm.internal.i.o("mBinding");
                                throw null;
                            }
                            zVar5.d.setVisibility(4);
                            zVar6 = this.n;
                            if (zVar6 != null) {
                                kotlin.jvm.internal.i.o("mBinding");
                                throw null;
                            }
                            zVar6.g.setVisibility(4);
                        } else {
                            openWalletResultPageData2 = this.q;
                            if (openWalletResultPageData2 != null) {
                                goToButton2 = openWalletResultPageData2.getGoToButton();
                            } else {
                                goToButton2 = null;
                            }
                            if (goToButton2 == null) {
                                zVar3 = this.n;
                                if (zVar3 != null) {
                                    kotlin.jvm.internal.i.o("mBinding");
                                    throw null;
                                }
                                zVar3.d.setVisibility(4);
                                zVar4 = this.n;
                                if (zVar4 != null) {
                                    kotlin.jvm.internal.i.o("mBinding");
                                    throw null;
                                }
                                zVar4.g.setVisibility(0);
                            } else {
                                zVar = this.n;
                                if (zVar != null) {
                                    kotlin.jvm.internal.i.o("mBinding");
                                    throw null;
                                }
                                zVar.d.setVisibility(0);
                                zVar2 = this.n;
                                if (zVar2 != null) {
                                    kotlin.jvm.internal.i.o("mBinding");
                                    throw null;
                                }
                                zVar2.g.setVisibility(4);
                            }
                        }
                    }
                } else {
                    OpenWalletResultPageData openWalletResultPageData8 = this.q;
                    if ((openWalletResultPageData8 != null ? openWalletResultPageData8.getTryAgainButton() : null) != null) {
                        z zVar10 = this.n;
                        if (zVar10 == null) {
                            kotlin.jvm.internal.i.o("mBinding");
                            throw null;
                        }
                        zVar10.d.setVisibility(0);
                        z zVar11 = this.n;
                        if (zVar11 == null) {
                            kotlin.jvm.internal.i.o("mBinding");
                            throw null;
                        }
                        zVar11.g.setVisibility(0);
                    } else {
                        openWalletResultPageData = this.q;
                        if (openWalletResultPageData != null) {
                            goToButton = openWalletResultPageData.getGoToButton();
                        } else {
                            goToButton = null;
                        }
                        if (goToButton != null) {
                            openWalletResultPageData2 = this.q;
                            if (openWalletResultPageData2 != null) {
                                goToButton2 = openWalletResultPageData2.getGoToButton();
                            } else {
                                goToButton2 = null;
                            }
                            if (goToButton2 == null) {
                                zVar3 = this.n;
                                if (zVar3 != null) {
                                    kotlin.jvm.internal.i.o("mBinding");
                                    throw null;
                                }
                                zVar3.d.setVisibility(4);
                                zVar4 = this.n;
                                if (zVar4 != null) {
                                    kotlin.jvm.internal.i.o("mBinding");
                                    throw null;
                                }
                                zVar4.g.setVisibility(0);
                            } else {
                                zVar = this.n;
                                if (zVar != null) {
                                    kotlin.jvm.internal.i.o("mBinding");
                                    throw null;
                                }
                                zVar.d.setVisibility(0);
                                zVar2 = this.n;
                                if (zVar2 != null) {
                                    kotlin.jvm.internal.i.o("mBinding");
                                    throw null;
                                }
                                zVar2.g.setVisibility(4);
                            }
                        } else {
                            openWalletResultPageData3 = this.q;
                            if (openWalletResultPageData3 != null) {
                                tryAgainButton = openWalletResultPageData3.getTryAgainButton();
                            } else {
                                tryAgainButton = null;
                            }
                            if (tryAgainButton == null) {
                                zVar5 = this.n;
                                if (zVar5 != null) {
                                    kotlin.jvm.internal.i.o("mBinding");
                                    throw null;
                                }
                                zVar5.d.setVisibility(4);
                                zVar6 = this.n;
                                if (zVar6 != null) {
                                    kotlin.jvm.internal.i.o("mBinding");
                                    throw null;
                                }
                                zVar6.g.setVisibility(4);
                            } else {
                                openWalletResultPageData2 = this.q;
                                if (openWalletResultPageData2 != null) {
                                    goToButton2 = openWalletResultPageData2.getGoToButton();
                                } else {
                                    goToButton2 = null;
                                }
                                if (goToButton2 == null) {
                                    zVar3 = this.n;
                                    if (zVar3 != null) {
                                        kotlin.jvm.internal.i.o("mBinding");
                                        throw null;
                                    }
                                    zVar3.d.setVisibility(4);
                                    zVar4 = this.n;
                                    if (zVar4 != null) {
                                        kotlin.jvm.internal.i.o("mBinding");
                                        throw null;
                                    }
                                    zVar4.g.setVisibility(0);
                                } else {
                                    zVar = this.n;
                                    if (zVar != null) {
                                        kotlin.jvm.internal.i.o("mBinding");
                                        throw null;
                                    }
                                    zVar.d.setVisibility(0);
                                    zVar2 = this.n;
                                    if (zVar2 != null) {
                                        kotlin.jvm.internal.i.o("mBinding");
                                        throw null;
                                    }
                                    zVar2.g.setVisibility(4);
                                }
                            }
                        }
                    }
                }
            }
            z zVar12 = this.n;
            if (zVar12 == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            OpenWalletResultPageData openWalletResultPageData9 = this.q;
            kotlin.jvm.internal.i.c(openWalletResultPageData9);
            zVar12.e.setText(openWalletResultPageData9.getTitle());
            z zVar13 = this.n;
            if (zVar13 == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            OpenWalletResultPageData openWalletResultPageData10 = this.q;
            kotlin.jvm.internal.i.c(openWalletResultPageData10);
            String description = openWalletResultPageData10.getDescription();
            if (description == null) {
                description = "";
            }
            zVar13.f.setText(u1.b.a(description));
            z zVar14 = this.n;
            if (zVar14 == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            id1.b.a(zVar14.f, null, 60);
        }
        z zVar15 = this.n;
        if (zVar15 == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        zVar15.g.setOnClickListener(new com.alibaba.global.payment.ui.widgets.z(this, 3));
        p pVar = this.o;
        if (pVar == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        pVar.P0().f(this, new com.alibaba.global.payment.cards.c(this, 3));
        z zVar16 = this.n;
        if (zVar16 != null) {
            zVar16.d.setOnClickListener(new com.aliexpress.android.moduleaidetail.ui.sku.widget.a(this, 3));
        } else {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final Map<String, String> Z2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1929961096") ? (Map) iSurgeon.surgeon$dispatch("1929961096", new Object[]{this}) : this.p;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String a3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1092342239") ? (String) iSurgeon.surgeon$dispatch("-1092342239", new Object[]{this}) : "cpf_validate_result_exp";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final ContentLoadingFrameLayout b3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-192597128")) {
            return (ContentLoadingFrameLayout) iSurgeon.surgeon$dispatch("-192597128", new Object[]{this});
        }
        z zVar = this.n;
        if (zVar == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        ContentLoadingFrameLayout contentLoadingFrameLayout = zVar.b;
        kotlin.jvm.internal.i.e(contentLoadingFrameLayout, "mBinding.llLoading");
        return contentLoadingFrameLayout;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String d3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-67731198") ? (String) iSurgeon.surgeon$dispatch("-67731198", new Object[]{this}) : "page_cpf_validate_result";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final OpenWalletPageBar e3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-667599995")) {
            return (OpenWalletPageBar) iSurgeon.surgeon$dispatch("-667599995", new Object[]{this});
        }
        z zVar = this.n;
        if (zVar == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        OpenWalletPageBar openWalletPageBar = zVar.c;
        kotlin.jvm.internal.i.e(openWalletPageBar, "mBinding.titleBar");
        return openWalletPageBar;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public String f3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1504758022") ? (String) iSurgeon.surgeon$dispatch("-1504758022", new Object[]{this}) : "register_check_page";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public String g3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1408970579") ? (String) iSurgeon.surgeon$dispatch("1408970579", new Object[]{this}) : "";
    }

    @NotNull
    public String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "116329935") ? (String) iSurgeon.surgeon$dispatch("116329935", new Object[]{this}) : "cpf_validate_result";
    }

    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1536664727") ? (String) iSurgeon.surgeon$dispatch("-1536664727", new Object[]{this}) : "cpf_validate_result";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final boolean i3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-24961381")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-24961381", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void j3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-892358258")) {
            iSurgeon.surgeon$dispatch("-892358258", new Object[]{this});
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void k3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1374866973")) {
            iSurgeon.surgeon$dispatch("1374866973", new Object[]{this});
        } else {
            gd1.a.a(getPage(), "exit_click", ke.i.j(this, getSPM_B(), "page_cpf_validate_result_exit", "cpf_validate_result_exit_click"), this.p);
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void l3(@NotNull JSONObject jSONObject) {
        String errorCode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "772049983")) {
            iSurgeon.surgeon$dispatch("772049983", new Object[]{this, jSONObject});
            return;
        }
        try {
            OpenWalletResultPageData openWalletResultPageData = (OpenWalletResultPageData) JSON.toJavaObject(jSONObject, OpenWalletResultPageData.class);
            if (openWalletResultPageData != null) {
                this.q = openWalletResultPageData;
                if (openWalletResultPageData.getRegisterStatus() == 2) {
                    N2(true);
                }
                OpenWalletResultPageData openWalletResultPageData2 = this.q;
                LinkedHashMap linkedHashMap = this.p;
                if (openWalletResultPageData2 != null) {
                    linkedHashMap.put("walletState", String.valueOf(openWalletResultPageData2.getRegisterStatus()));
                }
                OpenWalletResultPageData openWalletResultPageData3 = this.q;
                if (openWalletResultPageData3 != null && (errorCode = openWalletResultPageData3.getErrorCode()) != null) {
                    linkedHashMap.put("errorCode", errorCode);
                }
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
