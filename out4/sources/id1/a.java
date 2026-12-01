package id1;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.bonus.fragment.BaseBonusListFragment;
import com.aliexpress.w.library.page.bonus.fragment.BonusHistoryFragment;
import com.aliexpress.w.library.page.bonus.rep.BonusListRepository;
import com.aliexpress.w.library.page.home.fragment2.WalletHomeBonusFragment;
import com.aliexpress.w.library.page.home.fragment2.WalletHomeMyCardFragment;
import com.aliexpress.w.library.page.home.fragment2.WalletHomePADFragment;
import com.aliexpress.w.library.page.home.rep.WalletHomeBonusRepository;
import com.aliexpress.w.library.page.home.rep.WalletHomeCardRepository;
import com.aliexpress.w.library.page.home.rep.WalletHomePADRepository;
import com.aliexpress.w.library.page.home.rep.WalletHomeRepository;
import com.aliexpress.w.library.page.home.source.WalletHomeBonusDataSource;
import com.aliexpress.w.library.page.home.source.WalletHomeCardDatSource;
import com.aliexpress.w.library.page.home.source.WalletHomeDataSource;
import com.aliexpress.w.library.page.home.source.WalletHomePADDataSource;
import com.aliexpress.w.library.page.home.vm2.AStoreWalletHomeMyCardModel;
import com.aliexpress.w.library.page.home.vm2.GopWalletHomeBonusModel;
import com.aliexpress.w.library.page.home.vm2.GopWalletHomePADModel;
import com.aliexpress.w.library.page.open.fragment.OpenWalletResultFragment;
import com.aliexpress.w.library.page.open.fragment.OpenWalletValueFragment;
import com.aliexpress.w.library.page.open.rep.OpenWalletResultRepository;
import com.aliexpress.w.library.page.open.rep.OpenWalletValuePageRepository;
import com.aliexpress.w.library.page.open.source.OpenWalletResultDataSource;
import com.aliexpress.w.library.page.open.source.OpenWalletValuePageDataSource;
import com.aliexpress.w.library.page.open.vm.p;
import com.aliexpress.w.library.page.open.vm.r;
import com.aliexpress.w.library.page.setting.fragment.WalletSettingFragment;
import com.aliexpress.w.library.page.setting.rep.SettingRepository;
import com.aliexpress.w.library.page.setting.source.SettingDataSource;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ph.e;
import sd1.d;
import sd1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ext.kt\ncom/aliexpress/w/library/ext/ExtKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,149:1\n1855#2,2:150\n*S KotlinDebug\n*F\n+ 1 Ext.kt\ncom/aliexpress/w/library/ext/ExtKt\n*L\n144#1:150,2\n*E\n"})
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static final Drawable a(@NotNull Context context, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "109453519")) {
            return (Drawable) iSurgeon.surgeon$dispatch("109453519", new Object[]{context, str});
        }
        i.f(str, "idName");
        try {
            int identifier = context.getResources().getIdentifier(str, "drawable", context.getPackageName());
            Resources resources = context.getResources();
            ThreadLocal threadLocal = androidx.core.content.res.a.a;
            return androidx.core.content.res.a.a.a(resources, identifier, (Resources.Theme) null);
        } catch (Exception unused) {
            StringBuilder sbA = androidx.appcompat.view.a.a("Ext:getDrawableFormName  not found idName: ", str, " packageName is ");
            sbA.append(context.getPackageName());
            e.i("AliExpress-W", new Object[]{sbA.toString()});
            return null;
        }
    }

    @NotNull
    public static final d b(@NotNull FragmentActivity fragmentActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "783377441") ? (d) iSurgeon.surgeon$dispatch("783377441", new Object[]{fragmentActivity}) : (d) d1.b(fragmentActivity, new nd1.a(BonusListRepository.b.a())).a(d.class);
    }

    @NotNull
    public static final sd1.c c(@NotNull BonusHistoryFragment bonusHistoryFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1144784518") ? (sd1.c) iSurgeon.surgeon$dispatch("-1144784518", new Object[]{bonusHistoryFragment}) : (sd1.c) d1.a(bonusHistoryFragment, new nd1.b(new com.aliexpress.w.library.page.bonus.rep.a(new com.aliexpress.w.library.page.bonus.source.b()))).a(sd1.c.class);
    }

    @NotNull
    public static final g d(@NotNull BaseBonusListFragment baseBonusListFragment, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-24297108")) {
            return (g) iSurgeon.surgeon$dispatch("-24297108", new Object[]{baseBonusListFragment, str});
        }
        i.f(str, "type");
        return (g) d1.a(baseBonusListFragment, new nd1.c(str, BonusListRepository.b.a())).a(g.class);
    }

    @NotNull
    public static final p e(@NotNull OpenWalletResultFragment openWalletResultFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1227331823") ? (p) iSurgeon.surgeon$dispatch("-1227331823", new Object[]{openWalletResultFragment}) : (p) d1.a(openWalletResultFragment, new le1.d(new OpenWalletResultRepository(new OpenWalletResultDataSource()))).a(p.class);
    }

    @NotNull
    public static final r f(@NotNull OpenWalletValueFragment openWalletValueFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1735571583") ? (r) iSurgeon.surgeon$dispatch("-1735571583", new Object[]{openWalletValueFragment}) : (r) d1.a(openWalletValueFragment, new le1.e(new OpenWalletValuePageRepository(new OpenWalletValuePageDataSource()))).a(r.class);
    }

    @NotNull
    public static final ue1.b g(@NotNull WalletSettingFragment walletSettingFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1920171721") ? (ue1.b) iSurgeon.surgeon$dispatch("-1920171721", new Object[]{walletSettingFragment}) : (ue1.b) d1.a(walletSettingFragment, new te1.a(new SettingRepository(new SettingDataSource()))).a(ue1.b.class);
    }

    @NotNull
    public static final GopWalletHomeBonusModel h(@NotNull WalletHomeBonusFragment walletHomeBonusFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-385185225") ? (GopWalletHomeBonusModel) iSurgeon.surgeon$dispatch("-385185225", new Object[]{walletHomeBonusFragment}) : (GopWalletHomeBonusModel) d1.a(walletHomeBonusFragment, new ce1.a(new WalletHomeBonusRepository(WalletHomeBonusDataSource.d.a()))).a(GopWalletHomeBonusModel.class);
    }

    @NotNull
    public static final AStoreWalletHomeMyCardModel i(@NotNull WalletHomeMyCardFragment walletHomeMyCardFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1762750619") ? (AStoreWalletHomeMyCardModel) iSurgeon.surgeon$dispatch("-1762750619", new Object[]{walletHomeMyCardFragment}) : (AStoreWalletHomeMyCardModel) d1.a(walletHomeMyCardFragment, new ce1.b(new WalletHomeCardRepository(WalletHomeCardDatSource.d.a()))).a(AStoreWalletHomeMyCardModel.class);
    }

    @NotNull
    public static final GopWalletHomePADModel j(@NotNull WalletHomePADFragment walletHomePADFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1611722977") ? (GopWalletHomePADModel) iSurgeon.surgeon$dispatch("-1611722977", new Object[]{walletHomePADFragment}) : (GopWalletHomePADModel) d1.a(walletHomePADFragment, new ce1.c(new WalletHomePADRepository(WalletHomePADDataSource.d.a()))).a(GopWalletHomePADModel.class);
    }

    @NotNull
    public static final ee1.b k(@NotNull FragmentActivity fragmentActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "136078251") ? (ee1.b) iSurgeon.surgeon$dispatch("136078251", new Object[]{fragmentActivity}) : (ee1.b) d1.b(fragmentActivity, new ce1.d(new WalletHomeRepository(new WalletHomeDataSource()))).a(ee1.b.class);
    }
}
