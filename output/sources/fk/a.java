package fk;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import sj.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f52859a = new a();

    @NotNull
    public final String A() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1436333098")) {
            return (String) iSurgeon.surgeon$dispatch("1436333098", new Object[]{this});
        }
        String str = f.f68317c;
        if (str == null) {
            return "null";
        }
        switch (str.hashCode()) {
            case -785512584:
                return !str.equals("AEPayCashierDesk") ? "null" : "PrePaymentValidatePopoverSuccess";
            case -323998121:
                return str.equals("AEPayCashierDeskSubPage") ? "PrePaymentValidatePopoverSuccess" : "null";
            case 963821607:
                return !str.equals("SecondPaymentConfirmation") ? "null" : "PaymentValidatePopoverSuccess";
            case 1260004040:
                return !str.equals("SecondPaymentConfirmationSubPage") ? "null" : "PaymentValidatePopoverSuccess";
            default:
                return "null";
        }
    }

    @NotNull
    public final String B() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1356624719")) {
            return (String) iSurgeon.surgeon$dispatch("-1356624719", new Object[]{this});
        }
        String str = f.f68317c;
        return i.a(str, "AEPayCashierDesk") ? true : i.a(str, "AEPayCashierDeskSubPage") ? "PreClickConfirmButton" : "null";
    }

    @NotNull
    public final String C() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1444611224") ? (String) iSurgeon.surgeon$dispatch("1444611224", new Object[]{this}) : "LaunchUltronPageRequest";
    }

    @NotNull
    public final String D() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-534915391") ? (String) iSurgeon.surgeon$dispatch("-534915391", new Object[]{this}) : "LaunchUltronPageRequestSuccess";
    }

    @NotNull
    public final String E() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2074231003")) {
            return (String) iSurgeon.surgeon$dispatch("2074231003", new Object[]{this});
        }
        String str = f.f68317c;
        if (str == null) {
            return "null";
        }
        switch (str.hashCode()) {
            case -785512584:
                return !str.equals("AEPayCashierDesk") ? "null" : "PreClickPaymentMethod";
            case -323998121:
                return str.equals("AEPayCashierDeskSubPage") ? "PreClickPaymentMethod" : "null";
            case 963821607:
                return !str.equals("SecondPaymentConfirmation") ? "null" : "SecondClickPaymentMethod";
            case 1260004040:
                return !str.equals("SecondPaymentConfirmationSubPage") ? "null" : "SecondClickPaymentMethod";
            default:
                return "null";
        }
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2118724475")) {
            return (String) iSurgeon.surgeon$dispatch("2118724475", new Object[]{this});
        }
        String str = f.f68317c;
        if (str == null) {
            return "null";
        }
        switch (str.hashCode()) {
            case -785512584:
                return !str.equals("AEPayCashierDesk") ? "null" : "PrePaymentLaunchSubmitPayRequest";
            case -323998121:
                return str.equals("AEPayCashierDeskSubPage") ? "PrePaymentLaunchSubmitPayRequest" : "null";
            case 963821607:
                return !str.equals("SecondPaymentConfirmation") ? "null" : "PaymentLaunchSubmitPayRequest";
            case 1260004040:
                return !str.equals("SecondPaymentConfirmationSubPage") ? "null" : "PaymentLaunchSubmitPayRequest";
            default:
                return "null";
        }
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1646390343")) {
            return (String) iSurgeon.surgeon$dispatch("-1646390343", new Object[]{this});
        }
        String str = f.f68317c;
        if (str == null) {
            return "null";
        }
        switch (str.hashCode()) {
            case -785512584:
                return !str.equals("AEPayCashierDesk") ? "null" : "PrePaymentSubmitPayRequestFail";
            case -323998121:
                return str.equals("AEPayCashierDeskSubPage") ? "PrePaymentSubmitPayRequestFail" : "null";
            case 963821607:
                return !str.equals("SecondPaymentConfirmation") ? "null" : "PaymentSubmitPayRequestFail";
            case 1260004040:
                return !str.equals("SecondPaymentConfirmationSubPage") ? "null" : "PaymentSubmitPayRequestFail";
            default:
                return "null";
        }
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1367587454")) {
            return (String) iSurgeon.surgeon$dispatch("1367587454", new Object[]{this});
        }
        String str = f.f68317c;
        if (str == null) {
            return "null";
        }
        switch (str.hashCode()) {
            case -785512584:
                return !str.equals("AEPayCashierDesk") ? "null" : "PrePaymentSubmitPayRequestSuccess";
            case -323998121:
                return str.equals("AEPayCashierDeskSubPage") ? "PrePaymentSubmitPayRequestSuccess" : "null";
            case 963821607:
                return !str.equals("SecondPaymentConfirmation") ? "null" : "PaymentSubmitPayRequestSuccess";
            case 1260004040:
                return !str.equals("SecondPaymentConfirmationSubPage") ? "null" : "PaymentSubmitPayRequestSuccess";
            default:
                return "null";
        }
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1922842577")) {
            return (String) iSurgeon.surgeon$dispatch("1922842577", new Object[]{this});
        }
        String str = f.f68317c;
        if (str == null) {
            return "null";
        }
        switch (str.hashCode()) {
            case -785512584:
                return !str.equals("AEPayCashierDesk") ? "null" : "PreClosePaymentValidatePopover";
            case -323998121:
                return str.equals("AEPayCashierDeskSubPage") ? "PreClosePaymentValidatePopover" : "null";
            case 963821607:
                return !str.equals("SecondPaymentConfirmation") ? "null" : "ClosePaymentValidatePopover";
            case 1260004040:
                return !str.equals("SecondPaymentConfirmationSubPage") ? "null" : "ClosePaymentValidatePopover";
            default:
                return "null";
        }
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1125880182") ? (String) iSurgeon.surgeon$dispatch("-1125880182", new Object[]{this}) : "payNowDataPoint";
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1282084132")) {
            return (String) iSurgeon.surgeon$dispatch("-1282084132", new Object[]{this});
        }
        String str = f.f68317c;
        if (str == null) {
            return "null";
        }
        switch (str.hashCode()) {
            case -785512584:
                return !str.equals("AEPayCashierDesk") ? "null" : "PrePaymentTriggerAsyncRequest";
            case -323998121:
                return str.equals("AEPayCashierDeskSubPage") ? "PrePaymentTriggerAsyncRequest" : "null";
            case 963821607:
                return !str.equals("SecondPaymentConfirmation") ? "null" : "PaymentTriggerAsyncRequest";
            case 1260004040:
                return !str.equals("SecondPaymentConfirmationSubPage") ? "null" : "PaymentTriggerAsyncRequest";
            default:
                return "null";
        }
    }

    @NotNull
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "793068186")) {
            return (String) iSurgeon.surgeon$dispatch("793068186", new Object[]{this});
        }
        String str = f.f68317c;
        if (str == null) {
            return "null";
        }
        switch (str.hashCode()) {
            case -785512584:
                return !str.equals("AEPayCashierDesk") ? "null" : "PrePaymentAsyncRequestFail";
            case -323998121:
                return str.equals("AEPayCashierDeskSubPage") ? "PrePaymentAsyncRequestFail" : "null";
            case 963821607:
                return !str.equals("SecondPaymentConfirmation") ? "null" : "PaymentAsyncRequestFail";
            case 1260004040:
                return !str.equals("SecondPaymentConfirmationSubPage") ? "null" : "PaymentAsyncRequestFail";
            default:
                return "null";
        }
    }

    @NotNull
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "315215805") ? (String) iSurgeon.surgeon$dispatch("315215805", new Object[]{this}) : "UltronAsyncResponse";
    }

    @NotNull
    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1210311990") ? (String) iSurgeon.surgeon$dispatch("-1210311990", new Object[]{this}) : "UltronAsyncSubPageResponse";
    }

    @NotNull
    public final String j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "135009277")) {
            return (String) iSurgeon.surgeon$dispatch("135009277", new Object[]{this});
        }
        String str = f.f68317c;
        if (str == null) {
            return "null";
        }
        switch (str.hashCode()) {
            case -785512584:
                return !str.equals("AEPayCashierDesk") ? "null" : "PrePaymentAsyncRequestSuccess";
            case -323998121:
                return str.equals("AEPayCashierDeskSubPage") ? "PrePaymentAsyncRequestSuccess" : "null";
            case 963821607:
                return !str.equals("SecondPaymentConfirmation") ? "null" : "PaymentAsyncRequestSuccess";
            case 1260004040:
                return !str.equals("SecondPaymentConfirmationSubPage") ? "null" : "PaymentAsyncRequestSuccess";
            default:
                return "null";
        }
    }

    @NotNull
    public final String k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2043326796") ? (String) iSurgeon.surgeon$dispatch("2043326796", new Object[]{this}) : "CacheCardError";
    }

    @NotNull
    public final String l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-726083193") ? (String) iSurgeon.surgeon$dispatch("-726083193", new Object[]{this}) : "CacheCardSuccess";
    }

    @NotNull
    public final String m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1171001332")) {
            return (String) iSurgeon.surgeon$dispatch("-1171001332", new Object[]{this});
        }
        String str = f.f68317c;
        if (str == null) {
            return "null";
        }
        switch (str.hashCode()) {
            case -785512584:
                return !str.equals("AEPayCashierDesk") ? "null" : "PaymentDidCloseFrontPayWithAlert";
            case -323998121:
                return str.equals("AEPayCashierDeskSubPage") ? "PaymentDidCloseFrontPayWithAlert" : "null";
            case 963821607:
                return !str.equals("SecondPaymentConfirmation") ? "null" : "PaymentDidClosePageWithAlert";
            case 1260004040:
                return !str.equals("SecondPaymentConfirmationSubPage") ? "null" : "PaymentDidClosePageWithAlert";
            default:
                return "null";
        }
    }

    @NotNull
    public final String n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-319610732")) {
            return (String) iSurgeon.surgeon$dispatch("-319610732", new Object[]{this});
        }
        String str = f.f68317c;
        if (str == null) {
            return "null";
        }
        switch (str.hashCode()) {
            case -785512584:
                return !str.equals("AEPayCashierDesk") ? "null" : "PrePaymentSubmitCollectDataResult";
            case -323998121:
                return str.equals("AEPayCashierDeskSubPage") ? "PrePaymentSubmitCollectDataResult" : "null";
            case 963821607:
                return !str.equals("SecondPaymentConfirmation") ? "null" : "PaymentSubmitCollectDataResult";
            case 1260004040:
                return !str.equals("SecondPaymentConfirmationSubPage") ? "null" : "PaymentSubmitCollectDataResult";
            default:
                return "null";
        }
    }

    @NotNull
    public final String o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1236374914") ? (String) iSurgeon.surgeon$dispatch("-1236374914", new Object[]{this}) : "DidClosePaymentPage";
    }

    @NotNull
    public final String p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1386253714")) {
            return (String) iSurgeon.surgeon$dispatch("1386253714", new Object[]{this});
        }
        String str = f.f68317c;
        if (str == null) {
            return "null";
        }
        switch (str.hashCode()) {
            case -785512584:
                return !str.equals("AEPayCashierDesk") ? "null" : "PrePaymentMethodFormActionDone";
            case -323998121:
                return str.equals("AEPayCashierDeskSubPage") ? "PrePaymentMethodFormActionDone" : "null";
            case 963821607:
                return !str.equals("SecondPaymentConfirmation") ? "null" : "SecondPaymentMethodFormActionDone";
            case 1260004040:
                return !str.equals("SecondPaymentConfirmationSubPage") ? "null" : "SecondPaymentMethodFormActionDone";
            default:
                return "null";
        }
    }

    @NotNull
    public final String q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "757349359")) {
            return (String) iSurgeon.surgeon$dispatch("757349359", new Object[]{this});
        }
        String str = f.f68317c;
        if (str == null) {
            return "null";
        }
        switch (str.hashCode()) {
            case -785512584:
                return !str.equals("AEPayCashierDesk") ? "null" : "frontCashier";
            case -323998121:
                return str.equals("AEPayCashierDeskSubPage") ? "frontCashier" : "null";
            case 963821607:
                return !str.equals("SecondPaymentConfirmation") ? "null" : "cashier";
            case 1260004040:
                return !str.equals("SecondPaymentConfirmationSubPage") ? "null" : "cashier";
            default:
                return "null";
        }
    }

    @NotNull
    public final String r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-970746035") ? (String) iSurgeon.surgeon$dispatch("-970746035", new Object[]{this}) : "UltronRenderResponse";
    }

    @NotNull
    public final String s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "141445679") ? (String) iSurgeon.surgeon$dispatch("141445679", new Object[]{this}) : "paymentRequest";
    }

    @NotNull
    public final String t() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-126003761") ? (String) iSurgeon.surgeon$dispatch("-126003761", new Object[]{this}) : "paymentRequestError";
    }

    @NotNull
    public final String u() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "441260095")) {
            return (String) iSurgeon.surgeon$dispatch("441260095", new Object[]{this});
        }
        String str = f.f68317c;
        if (str == null) {
            return "null";
        }
        switch (str.hashCode()) {
            case -785512584:
                return !str.equals("AEPayCashierDesk") ? "null" : "PrePaymentSDKAuthShow";
            case -323998121:
                return str.equals("AEPayCashierDeskSubPage") ? "PrePaymentSDKAuthShow" : "null";
            case 963821607:
                return !str.equals("SecondPaymentConfirmation") ? "null" : "PaymentSDKAuthShow";
            case 1260004040:
                return !str.equals("SecondPaymentConfirmationSubPage") ? "null" : "PaymentSDKAuthShow";
            default:
                return "null";
        }
    }

    @NotNull
    public final String v() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-377417993")) {
            return (String) iSurgeon.surgeon$dispatch("-377417993", new Object[]{this});
        }
        String str = f.f68317c;
        if (str == null) {
            return "null";
        }
        switch (str.hashCode()) {
            case -785512584:
                return !str.equals("AEPayCashierDesk") ? "null" : "PrePaymentSDKAuthSuccess";
            case -323998121:
                return str.equals("AEPayCashierDeskSubPage") ? "PrePaymentSDKAuthSuccess" : "null";
            case 963821607:
                return !str.equals("SecondPaymentConfirmation") ? "null" : "PaymentSDKAuthSuccess";
            case 1260004040:
                return !str.equals("SecondPaymentConfirmationSubPage") ? "null" : "PaymentSDKAuthSuccess";
            default:
                return "null";
        }
    }

    @NotNull
    public final String w() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-969978514")) {
            return (String) iSurgeon.surgeon$dispatch("-969978514", new Object[]{this});
        }
        String str = f.f68317c;
        if (str == null) {
            return "null";
        }
        switch (str.hashCode()) {
            case -785512584:
                return !str.equals("AEPayCashierDesk") ? "null" : "PrePaymentSDKCollectDataError";
            case -323998121:
                return str.equals("AEPayCashierDeskSubPage") ? "PrePaymentSDKCollectDataError" : "null";
            case 963821607:
                return !str.equals("SecondPaymentConfirmation") ? "null" : "PaymentSDKCollectDataError";
            case 1260004040:
                return !str.equals("SecondPaymentConfirmationSubPage") ? "null" : "PaymentSDKCollectDataError";
            default:
                return "null";
        }
    }

    @NotNull
    public final String x() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "133164178")) {
            return (String) iSurgeon.surgeon$dispatch("133164178", new Object[]{this});
        }
        String str = f.f68317c;
        if (str == null) {
            return "null";
        }
        switch (str.hashCode()) {
            case -785512584:
                return !str.equals("AEPayCashierDesk") ? "null" : "PrePaymentShowValidatePopover";
            case -323998121:
                return str.equals("AEPayCashierDeskSubPage") ? "PrePaymentShowValidatePopover" : "null";
            case 963821607:
                return !str.equals("SecondPaymentConfirmation") ? "null" : "PaymentShowValidatePopover";
            case 1260004040:
                return !str.equals("SecondPaymentConfirmationSubPage") ? "null" : "PaymentShowValidatePopover";
            default:
                return "null";
        }
    }

    @NotNull
    public final String y() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1879204145") ? (String) iSurgeon.surgeon$dispatch("-1879204145", new Object[]{this}) : "UltronSubmitResponse";
    }

    @NotNull
    public final String z() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-630256852")) {
            return (String) iSurgeon.surgeon$dispatch("-630256852", new Object[]{this});
        }
        String str = f.f68317c;
        if (str == null) {
            return "BindCardSubmitValidateResult";
        }
        switch (str.hashCode()) {
            case -785512584:
                return !str.equals("AEPayCashierDesk") ? "BindCardSubmitValidateResult" : "PrePaymentSubmitValidateResult";
            case -323998121:
                return str.equals("AEPayCashierDeskSubPage") ? "PrePaymentSubmitValidateResult" : "BindCardSubmitValidateResult";
            case 963821607:
                return !str.equals("SecondPaymentConfirmation") ? "BindCardSubmitValidateResult" : "PaymentSubmitValidateResult";
            case 1260004040:
                return !str.equals("SecondPaymentConfirmationSubPage") ? "BindCardSubmitValidateResult" : "PaymentSubmitValidateResult";
            default:
                return "BindCardSubmitValidateResult";
        }
    }
}
